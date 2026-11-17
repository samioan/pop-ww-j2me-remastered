package oracle;

import java.util.concurrent.Semaphore;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

/**
 * Stands in for java.lang.Thread inside the original class files (tools/check_engine.py rewrites the
 * class reference) and schedules the game thread exactly like ww/port/engine/engine_glue.cpp:
 * yield() advances the clock 1 ms, sleep(n) max(n, 1) ms; serviceRepaints() paints and ends the
 * tick, a pending repaint() is painted (and ends the tick) at the next yield/sleep, and 100 ms of
 * clock without a paint ends a tick too. Between ticks the game thread waits for the driver.
 */
public class OracleThread {
    public static Runnable target;
    public static Canvas canvas;
    public static Graphics graphics;
    public static boolean repaintPending;
    public static long boundary = OracleSyst.now;
    public static final Semaphore toGame = new Semaphore(0), toHost = new Semaphore(0);
    private Runnable runnable;

    public OracleThread() {}
    public OracleThread(Runnable r) { runnable = r; }
    public void start() { target = runnable; }
    public void setPriority(int p) {}
    public boolean isAlive() { return true; }
    public void join() {}
    public static OracleThread currentThread() { return new OracleThread(); }

    public static void yield() {
        OracleSyst.now += 1;
        afterBlock();
    }

    public static void sleep(long ms) throws InterruptedException {
        OracleSyst.now += Math.max(ms, 1);
        afterBlock();
    }

    static void afterBlock() {
        if (repaintPending && canvas != null) {
            paintNow(canvas);
            endTick();
        } else if (OracleSyst.now - boundary >= 100) {
            endTick();
        }
    }

    public static void service(Canvas c) {
        paintNow(c);
        endTick();
    }

    static void paintNow(Canvas c) {
        repaintPending = false;
        try {
            c.oraclePaint(graphics);
        } catch (RuntimeException e) {
            // paint runs on the event thread on the phone; its exceptions do not reach the game thread
        }
    }

    public static void endTick() {
        boundary = OracleSyst.now;
        toHost.release();
        toGame.acquireUninterruptibly();
    }
}
