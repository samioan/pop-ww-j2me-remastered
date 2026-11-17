import javax.microedition.midlet.MIDlet;

public class cMIDlet extends MIDlet {
   public static final long _id = -1L;
   // $VF: renamed from: a cMIDlet
   public static cMIDlet a_cMIDlet;
   // $VF: renamed from: a d
   public static Game a_d;

   public cMIDlet() {
      a_cMIDlet = this;
      a_d = new Game();
   }

   public final void startApp() {
      a_d.a_v();
   }

   public final void pauseApp() {
   }

   public final void destroyApp(boolean var1) {
      a_d.b();
      this.notifyDestroyed();
   }
}
