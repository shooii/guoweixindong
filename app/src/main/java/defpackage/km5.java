package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class km5 implements Runnable {
    public km5$a a;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        km5$a km5_a;
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (km5_a = this.a) == null) {
                return;
            }
            km5_a.a(this);
        } catch (Throwable th) {
            ak5.l(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
