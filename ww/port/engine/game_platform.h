// Classes of Prince of Persia: Warrior Within that are written by hand instead of translated: the
// MIDlet (its two static fields share the name "a" in the bytecode; build_reference.py names them by
// type, a_cMIDlet and a_d).
#pragma once

namespace pop {

struct Game;

struct cMIDlet : MIDlet {
    static inline Ref<cMIDlet> a_cMIDlet{};
    static inline Ref<Game> a_d{};
    void destroyApp(jboolean unconditional); // engine_glue.cpp: Game.b() (stop sounds), notifyDestroyed
};

} // namespace pop
