import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Runs the ORIGINAL class files of Warrior Within (d = Game, a = Sprite, b = Pack, c = Actor,
 * cMIDlet) and prints a fingerprint of every static field, the canvas's fields and every game
 * object held in static fields after each tick. The native engine_check prints the same fingerprints
 * from the translated C++; tools/check_engine.py diffs them. Drawing is a no-op (engine_adapter).
 *
 * The game's own thread (Game.run) runs on a Java thread scheduled by oracle.OracleThread exactly
 * like the native fiber: a tick ends at each paint, or after 100 ms of game clock without one. Key
 * events are delivered between ticks, while the game thread waits.
 *
 * usage: EngineOracle <script|-> <ticks> <seed> <trace> [dumpTick dumpFile]
 */
public final class EngineOracle {
    static final long SEED = 1469598103934665603L, PRIME = 1099511628211L;
    static final List<String> GAME_CLASSES = Arrays.asList("d", "a", "b", "c", "cMIDlet");
    static long hash;
    static PrintWriter lines;
    static String prefix;

    static long mix(long h, long v) { return (h ^ v) * PRIME; }

    static long value(Object v) {
        if (v == null) return 0;
        if (v instanceof Integer) return (Integer) v;
        if (v instanceof Long) return (Long) v;
        if (v instanceof Short) return (Short) v;
        if (v instanceof Byte) return (Byte) v;
        if (v instanceof Character) return (Character) v;
        if (v instanceof Boolean) return ((Boolean) v) ? 1 : 0;
        if (v instanceof String) {
            String s = (String) v;
            long h = mix(SEED, s.length());
            for (int i = 0; i < s.length(); i++) h = mix(h, s.charAt(i));
            return h;
        }
        if (v.getClass().isArray()) {
            int n = Array.getLength(v);
            long h = mix(SEED, n);
            if (v instanceof int[]) { for (int x : (int[]) v) h = mix(h, x); }
            else if (v instanceof byte[]) { for (byte x : (byte[]) v) h = mix(h, x); }
            else if (v instanceof short[]) { for (short x : (short[]) v) h = mix(h, x); }
            else if (v instanceof boolean[]) { for (boolean x : (boolean[]) v) h = mix(h, x ? 1 : 0); }
            else if (v instanceof char[]) { for (char x : (char[]) v) h = mix(h, x); }
            else if (v instanceof long[]) { for (long x : (long[]) v) h = mix(h, x); }
            else for (int i = 0; i < n; i++) h = mix(h, value(Array.get(v, i)));
            return h;
        }
        return 1;
    }

    static String elements(Object v) {
        if (v == null || !v.getClass().isArray() || !v.getClass().getComponentType().isPrimitive() || Array.getLength(v) > 4096) return "";
        StringBuilder sb = new StringBuilder(" [");
        for (int i = 0; i < Array.getLength(v); i++) {
            if (i > 0) sb.append(',');
            Object e = Array.get(v, i);
            sb.append(e instanceof Boolean ? ((Boolean) e ? 1 : 0) : e instanceof Character ? (int) (Character) e : ((Number) e).longValue());
        }
        return sb.append(']').toString();
    }

    static void put(Field f, Object owner) throws Exception {
        long x = value(f.get(owner));
        hash = mix(hash, x);
        if (lines != null) lines.println(prefix + f.getName() + "=" + Long.toUnsignedString(x) + elements(f.get(owner)));
    }

    static List<Field> fields(Class<?> c, boolean statics) {
        List<Field> out = new ArrayList<>();
        for (Field f : c.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers()) != statics) continue;
            f.setAccessible(true);
            out.add(f);
        }
        return out;
    }

    static boolean gameClass(Class<?> c) { return c != null && GAME_CLASSES.contains(c.getName()); }

    static void putObject(Object o) throws Exception {
        List<Class<?>> chain = new ArrayList<>();
        for (Class<?> c = o.getClass(); gameClass(c); c = c.getSuperclass()) chain.add(0, c);
        for (Class<?> c : chain) for (Field x : fields(c, false)) put(x, o);
    }

    /** Game objects held in static fields of c (and 1-D arrays of them), as J2Cpp's portDumpObjects. */
    static void putObjects(Class<?> c) throws Exception {
        for (Field f : fields(c, true)) {
            Object v = f.get(null);
            if (v == null) continue;
            if (gameClass(f.getType())) {
                prefix = c.getName() + "." + f.getName() + ".";
                putObject(v);
            } else if (f.getType().isArray() && gameClass(f.getType().getComponentType())) {
                Object[] a = (Object[]) v;
                for (int i = 0; i < a.length; i++) {
                    if (a[i] == null) continue;
                    prefix = c.getName() + "." + f.getName() + "[" + i + "].";
                    putObject(a[i]);
                }
            }
        }
    }

    static Field field(Class<?> c, String name) throws Exception {
        Field f = c.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }

    public static void main(String[] args) throws Exception {
        String script = args[0];
        int ticks = Integer.parseInt(args[1]);
        long seed = Long.parseLong(args[2]);
        int dumpTick = args.length > 5 ? Integer.parseInt(args[4]) : -1;
        String dumpFile = args.length > 5 ? args[5] : null;

        List<int[]> events = new ArrayList<>();
        if (!script.equals("-"))
            for (String line : Files.readAllLines(Paths.get(script))) {
                String[] p = line.trim().split("\\s+");
                if (p.length == 3) events.add(new int[]{Integer.parseInt(p[0]), p[1].equals("+") ? 1 : 0, Integer.parseInt(p[2])});
            }

        ClassLoader boot = null;
        Class<?> scheduler = Class.forName("oracle.OracleThread", true, boot);
        Field graphicsField = field(scheduler, "graphics");
        graphicsField.set(null, new javax.microedition.lcdui.Graphics(352, 416));
        Class<?> midletClass = Class.forName("cMIDlet", true, boot);
        Object midlet = midletClass.getDeclaredConstructor().newInstance(); // a = this; a = new d();
        Class<?> game = Class.forName("d", true, boot);
        Object canvas = null;
        for (Field f : fields(midletClass, true)) if (f.getType() == game) canvas = f.get(null);
        for (Field f : fields(game, true)) if (f.getType() == Random.class) f.set(null, new Random(seed));
        field(scheduler, "canvas").set(null, canvas);
        Method startApp = midletClass.getDeclaredMethod("startApp");
        startApp.setAccessible(true);
        startApp.invoke(midlet);
        Method keyPressed = game.getDeclaredMethod("keyPressed", int.class), keyReleased = game.getDeclaredMethod("keyReleased", int.class);
        keyPressed.setAccessible(true);
        keyReleased.setAccessible(true);
        Class<?> sprite = Class.forName("a", true, boot), pack = Class.forName("b", true, boot), actor = Class.forName("c", true, boot);

        final Runnable target = (Runnable) field(scheduler, "target").get(null);
        final boolean[] done = {false};
        java.util.concurrent.Semaphore toGame = (java.util.concurrent.Semaphore) field(scheduler, "toGame").get(null);
        java.util.concurrent.Semaphore toHost = (java.util.concurrent.Semaphore) field(scheduler, "toHost").get(null);
        Thread thread = new Thread(() -> {
            toGame.acquireUninterruptibly();
            try {
                target.run();
            } catch (Throwable t) {
                System.err.println("game thread ended: " + t);
            }
            done[0] = true;
            toHost.release();
        });
        thread.setDaemon(true);
        thread.start();

        Field state = null; // Game.a:I, the state (several fields of d are named a)
        for (Field f : fields(game, true)) if (f.getName().equals("a") && f.getType() == int.class) state = f;
        List<Field> gameStatics = fields(game, true), gameFields = fields(game, false);
        List<Field> spriteStatics = fields(sprite, true), packStatics = fields(pack, true), actorStatics = fields(actor, true);
        try (PrintWriter trace = new PrintWriter(Files.newBufferedWriter(Paths.get(args[3]), StandardCharsets.UTF_8))) {
            for (int t = 0; t < ticks; t++) {
                for (int[] ev : events) if (ev[0] == t) (ev[1] == 1 ? keyPressed : keyReleased).invoke(canvas, ev[2]);
                if (!done[0]) {
                    toGame.release();
                    toHost.acquireUninterruptibly();
                }
                boolean dump = t == dumpTick;
                if (dump) lines = new PrintWriter(Files.newBufferedWriter(Paths.get(dumpFile), StandardCharsets.UTF_8));
                hash = SEED;
                prefix = "d.";
                for (Field x : gameStatics) put(x, null);
                for (Field x : gameFields) put(x, canvas);
                prefix = "a."; for (Field x : spriteStatics) put(x, null);
                prefix = "b."; for (Field x : packStatics) put(x, null);
                prefix = "c."; for (Field x : actorStatics) put(x, null);
                putObjects(game);
                putObjects(sprite);
                putObjects(pack);
                putObjects(actor);
                if (dump) { lines.close(); lines = null; }
                trace.println(t + " " + Long.toUnsignedString(hash) + " " + state.getInt(null));
                if (done[0]) break;
            }
        }
        System.exit(0);
    }
}
