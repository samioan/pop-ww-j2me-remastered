// Connects the generated engine (pop_gen.h) to the host-facing API. This is the only hand-written
// file that sees the game's own identifiers.
//
// Warrior Within runs everything on its own thread (Game.run): it loads with splash screens timed by
// busy-waits, then loops "repaint + serviceRepaints, then Thread.yield() until 1000/14 ms have
// passed". All game logic is inside Game.paint. The port runs that thread as a fiber on a
// deterministic game clock (System.currentTimeMillis):
//
//   Thread.yield()       clock += 1 ms
//   Thread.sleep(n)      clock += max(n, 1) ms
//   serviceRepaints()    paint now, then end the tick
//   repaint()            paint at the next yield/sleep, then end the tick
//   100 ms of clock without a paint also ends a tick, so the host keeps delivering input.
//
// A tick is therefore one frame of the original (about 71 ms of game clock in play); the host shows
// it after that much real time. tools/reference_checks/EngineOracle.java runs the original class
// files under exactly these rules.
#include "engine_api.h"
#include "pop_gen.h"

#ifndef NOMINMAX
#define NOMINMAX
#endif
#ifndef WIN32_LEAN_AND_MEAN
#define WIN32_LEAN_AND_MEAN
#endif
#include <windows.h>

namespace pop {
namespace {
popapi::Options g_options;
Ref<Image> g_screen;
Ref<Graphics> g_graphics;
Ref<Image> g_interp;
std::vector<std::uint32_t> g_base;   // the screen before the recorded tick painted: its incremental parts
std::vector<std::uint32_t> g_nextBase;
bool g_showInterp = false;
bool g_quit = false;
bool g_started = false;
Ref<Object> g_runnable;          // what Game's constructor started with new Thread(this).start()
void* g_hostFiber = nullptr;
void* g_gameFiber = nullptr;
bool g_threadDone = false;
jlong g_clock = 0;
jlong g_boundary = 0;             // clock at the end of the previous tick
jlong g_lastTickMs = 71;
bool g_recording = false;
int g_recordedTicks = 0;           // consecutive recorded level frames (no in-betweens across a cut)
constexpr jlong kClockStart = 1000000;   // any value; the game only uses differences
constexpr jlong kIdleTickMs = 100;

void endTick() {
    g_lastTickMs = g_clock - g_boundary;
    g_boundary = g_clock;
    SwitchToFiber(g_hostFiber);
    System::virtualTime = g_clock;
}

void paintNow(Canvas* canvas) {
    Canvas::repaintPending = false;
    g_graphics->tx = g_graphics->ty = 0;
    g_graphics->setClip(0, 0, g_screen->width, g_screen->height);
    // Only the level redraws itself every frame; the game repaints other screens (and the HUD
    // bands) incrementally, so in-between frames start from the screen as it was before this paint.
    g_recording = g_options.interpolation && Game::a_i == 16;
    if (g_recording) {
        g_nextBase = g_screen->pixels;
        recorderStart(g_graphics.get());
    }
    try {
        canvas->paint(g_graphics);
    } catch (JavaThrow& e) {
        // On the phone paint runs on the event thread; an exception there does not reach the game thread.
        hostLog("uncaught in paint: " + jutf8(e.ex->toString()));
    }
    if (g_recording) {
        recorderFinish();
        g_base.swap(g_nextBase);
        ++g_recordedTicks;
    } else {
        recorderDrop();
        g_recordedTicks = 0;
    }
}

void afterBlock() {
    if (Canvas::repaintPending && cMIDlet::a_d != nullptr) {
        paintNow(cMIDlet::a_d.get());
        endTick();
    } else if (g_clock - g_boundary >= kIdleTickMs) {
        endTick();
    }
}

void onYield() {
    g_clock += 1;
    System::virtualTime = g_clock;
    afterBlock();
}

void onSleep(jlong ms) {
    g_clock += ms > 1 ? ms : 1;
    System::virtualTime = g_clock;
    afterBlock();
}

void onService(Canvas* canvas) {
    paintNow(canvas);
    endTick();
}

void onStart(const Ref<Object>& runnable) { g_runnable = runnable; }

void CALLBACK gameThread(void*) {
    try {
        Ref<Game> game = jcast<Ref<Game>>(g_runnable);
        if (game != nullptr) game->run();
    } catch (JavaThrow& e) {
        hostLog("game thread ended: " + jutf8(e.ex->toString()));
    }
    g_threadDone = true;
    for (;;) SwitchToFiber(g_hostFiber);
}
}

int hostCanvasWidth() { return popapi::kBaseWidth; }
int hostCanvasHeight() { return popapi::kBaseHeight; }
void hostQuit() { g_quit = true; }

void cMIDlet::destroyApp(jboolean) {
    if (a_d != nullptr) a_d->m_b_V();
    notifyDestroyed();
}

} // namespace pop

namespace popapi {
using namespace pop;

void configure(const Options& options) {
#ifdef POP_PORT_BUILD
    const bool widthChanged = g_started && PortConfig::screenWidth != options.screenWidth;
    PortConfig::screenWidth = options.screenWidth;
    PortConfig::directTiles = options.interpolation;
    PortConfig::inputBuffer = options.inputBuffer;
    if (widthChanged) PortConfig::widthChanged();
#endif
    if (!options.interpolation) recorderDrop();
    const bool menu = g_started ? g_options.optionsMenu : options.optionsMenu;
    g_options = options;
    g_options.optionsMenu = menu;
}

static void ensureScreen() {
    if (g_screen == nullptr || g_screen->width != g_options.screenWidth) {
        Ref<Image> old = g_screen;
        g_screen = Image::createImage(g_options.screenWidth, kBaseHeight);
        std::fill(g_screen->pixels.begin(), g_screen->pixels.end(), 0xff000000u);
        g_graphics = g_screen->getGraphics();
        if (old != nullptr) {
            const int dx = (g_screen->width - old->width) / 2;
            for (int y = 0; y < kBaseHeight; ++y)
                for (int x = 0; x < old->width; ++x)
                    if (x + dx >= 0 && x + dx < g_screen->width)
                        g_screen->pixels[static_cast<std::size_t>(y * g_screen->width + x + dx)] = old->pixels[static_cast<std::size_t>(y * old->width + x)];
        }
    }
}

void start(std::int64_t randomSeed, bool) {
    if (g_started) return;
    g_started = true;
    fontConfigure(14, 16, 20, "Tahoma");
    g_clock = g_boundary = kClockStart;
    System::virtualTime = g_clock;
    Thread::startHook = onStart;
    Thread::yieldHook = onYield;
    Thread::sleepHook = onSleep;
    Canvas::serviceHook = onService;
#ifdef POP_PORT_BUILD
    PortConfig::clinit();
    PortConfig::screenWidth = g_options.screenWidth;
    PortConfig::directTiles = g_options.interpolation;
    PortConfig::inputBuffer = g_options.inputBuffer;
    // before Game's static initializer, which sizes the tile buffer for the widest view
    if (g_options.optionsMenu) PortConfig::desktop = true;
#endif
    // The JVM initializes Game when the MIDlet's constructor creates it, the others on first use
    // inside the game thread; none of these static initializers reads another class's statics.
    Game::clinit();
    Sprite::clinit();
    Pack::clinit();
    Actor::clinit();
#ifdef POP_PORT_BUILD
    PortMenu::clinit();
    if (g_options.optionsMenu) PortConfig::desktopMenus();
#endif
    ensureScreen();
    // cMIDlet(): a = this; a = new d(); (the canvas constructor starts the game thread)
    cMIDlet::a_cMIDlet = jnew<cMIDlet>();
    cMIDlet::a_d = jnew<Game>();
    // Game.a is new Random() (seeded from the clock); one seed per run, fixed for the checks.
    Game::a_Random = jnew<Random>(static_cast<jlong>(randomSeed));
    // startApp(): a.a() -> repaint()
    cMIDlet::a_d->m_a_v_V();
    g_hostFiber = ConvertThreadToFiber(nullptr);
    if (!g_hostFiber) g_hostFiber = GetCurrentFiber();
    g_gameFiber = CreateFiber(8 * 1024 * 1024, gameThread, nullptr);
}

void tick() {
    if (!g_started || g_quit || !g_gameFiber) return;
    ensureScreen();
    g_showInterp = false;
    System::virtualTime = g_clock;
    if (!g_threadDone) SwitchToFiber(g_gameFiber);
    if (g_threadDone) g_quit = true;
}

bool renderInterpolated(double alpha) {
    if (!g_started || !g_options.interpolation || !recorderHasFrame() || g_screen == nullptr || g_recordedTicks < 2) return false;
    if (g_interp == nullptr || g_interp->width != g_screen->width) g_interp = Image::createImage(g_screen->width, g_screen->height);
    if (g_base.size() == g_interp->pixels.size()) g_interp->pixels = g_base;
    Ref<Graphics> g = g_interp->getGraphics();
    if (!recorderReplay(alpha, *g.get())) return false;
    g_showInterp = true;
    return true;
}

Frame frame() {
    Frame f;
    const Ref<Image>& image = (g_showInterp && g_interp != nullptr) ? g_interp : g_screen;
    if (image != nullptr) {
        f.pixels = image->pixels.data();
        f.width = image->width;
        f.height = image->height;
    }
    return f;
}

void keyPressed(int key) {
    if (!g_started || cMIDlet::a_d == nullptr) return;
    System::virtualTime = g_clock;
    try { cMIDlet::a_d->keyPressed(key); } catch (JavaThrow& e) { hostLog("uncaught in keyPressed: " + jutf8(e.ex->toString())); }
}
void keyReleased(int key) {
    if (!g_started || cMIDlet::a_d == nullptr) return;
    System::virtualTime = g_clock;
    try { cMIDlet::a_d->keyReleased(key); } catch (JavaThrow& e) { hostLog("uncaught in keyReleased: " + jutf8(e.ex->toString())); }
}
void hideNotify() { if (g_started && cMIDlet::a_d != nullptr) { try { cMIDlet::a_d->hideNotify(); } catch (JavaThrow&) {} } }
void showNotify() { if (g_started && cMIDlet::a_d != nullptr) { try { cMIDlet::a_d->showNotify(); } catch (JavaThrow&) {} } }
bool finished() { return g_quit; }

void shutdown() {
    if (!g_started || g_quit) return;
    try {
        cMIDlet::a_cMIDlet->destroyApp(true);
    } catch (JavaThrow&) {
    }
}

double tickSeconds() { return (g_lastTickMs > 0 ? g_lastTickMs : 1) / 1000.0; }

int gameState() { return g_started ? Game::a_i : -1; }
int levelIndex() { return g_started ? Game::I : -1; }
bool inGameplay() { return g_started && Game::a_i == 16 && !Game::h_z && !Game::o_z; }
// The death / arena-over prompt (d_i != 0) is drawn over play and answered with the softkeys.
int inputContext() { return g_started && Game::a_i == 16 && Game::d_i != 0 ? 2 : inGameplay() ? 1 : 0; }

static void capture(StateSink& sink) {
    sink.prefix = "d.";
    Game::portDumpStatics(sink);
    if (cMIDlet::a_d != nullptr) cMIDlet::a_d->portDumpFields(sink);
    sink.prefix = "a.";
    Sprite::portDumpStatics(sink);
    sink.prefix = "b.";
    Pack::portDumpStatics(sink);
    sink.prefix = "c.";
    Actor::portDumpStatics(sink);
    // the actors (and other game objects) held in static fields, in the same class order
    Game::portDumpObjects(sink);
    Sprite::portDumpObjects(sink);
    Pack::portDumpObjects(sink);
    Actor::portDumpObjects(sink);
}

std::uint64_t stateHash() {
    StateSink sink;
    capture(sink);
    return sink.hash;
}

void dumpState(std::vector<std::string>& lines) {
    StateSink sink;
    sink.lines = &lines;
    capture(sink);
}

std::string describeState() {
    if (!g_started) return "not started";
    std::string s = "state=" + std::to_string(Game::a_i) + " sub=" + std::to_string(Game::K) + " level=" + std::to_string(Game::I)
        + " clock=" + std::to_string(g_clock - kClockStart);
    if (Game::a_i == 16 && Game::b_c != nullptr) {
        Actor* p = Game::b_c.get();
        s += " prince=" + std::to_string(p->a_i) + "," + std::to_string(p->b_i) + " k=" + std::to_string(p->k) + " anim=" + std::to_string(p->n)
            + ((p->g & 524288) ? " fight" : "") + (Game::h_z ? " arena" : "") + (Game::aX != -1 ? " hint=" + std::to_string(Game::aX) + "/" + std::to_string(Game::aW) : "") + (Game::o_z ? " cine" : "") + " held=" + std::to_string(Game::bs) + " new=" + std::to_string(Game::bt);
    }
    return s;
}

std::string fontMetrics() { return pop::fontMetrics(); }

} // namespace popapi
