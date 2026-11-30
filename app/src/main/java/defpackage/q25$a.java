package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q25$a implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ q25 b;

    public q25$a(q25 q25Var, Runnable runnable) {
        this.b = q25Var;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.run();
        } finally {
            this.b.b();
        }
    }
}
