package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rl2$c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yl2 b;
    public final /* synthetic */ rl2 c;

    public rl2$c(rl2 rl2Var, int i, yl2 yl2Var) {
        this.c = rl2Var;
        this.a = i;
        this.b = yl2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.f(this.a, this.b);
    }
}
