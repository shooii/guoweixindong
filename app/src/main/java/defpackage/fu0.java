package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class fu0 implements Runnable {
    public final hu0 a;
    public final q35 b;
    public final z35 c;
    public final q91 d;

    public fu0(hu0 hu0Var, q35 q35Var, z35 z35Var, q91 q91Var) {
        this.a = hu0Var;
        this.b = q35Var;
        this.c = z35Var;
        this.d = q91Var;
    }

    public static Runnable a(hu0 hu0Var, q35 q35Var, z35 z35Var, q91 q91Var) {
        return new fu0(hu0Var, q35Var, z35Var, q91Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        hu0.c(this.a, this.b, this.c, this.d);
    }
}
