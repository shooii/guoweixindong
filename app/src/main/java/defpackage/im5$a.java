package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class im5$a implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ im5 b;

    public im5$a(im5 im5Var, Runnable runnable) {
        this.b = im5Var;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable unused) {
        }
    }
}
