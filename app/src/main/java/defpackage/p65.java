package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class p65 implements Runnable {
    public final u65 a;
    public final q35 b;
    public final int c;
    public final Runnable d;

    public p65(u65 u65Var, q35 q35Var, int i, Runnable runnable) {
        this.a = u65Var;
        this.b = q35Var;
        this.c = i;
        this.d = runnable;
    }

    public static Runnable a(u65 u65Var, q35 q35Var, int i, Runnable runnable) {
        return new p65(u65Var, q35Var, i, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        u65.e(this.a, this.b, this.c, this.d);
    }
}
