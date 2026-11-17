import javax.microedition.midlet.MIDlet;

public class cMIDlet extends MIDlet {
   public static final long _id = -1L;
   public static cMIDlet a;
   public static d a;

   public cMIDlet() {
      a = this;
      a = new d();
   }

   public final void startApp() {
      a.a();
   }

   public final void pauseApp() {
   }

   public final void destroyApp(boolean var1) {
      a.b();
      this.notifyDestroyed();
   }
}
