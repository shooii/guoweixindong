package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class re4$a implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ re4 b;

    public re4$a(re4 re4Var, Runnable runnable) {
        this.b = re4Var;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.run();
    }
}
