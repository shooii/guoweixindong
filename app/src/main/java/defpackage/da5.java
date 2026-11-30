package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class da5 implements Runnable {
    public final /* synthetic */ fa5$a a;
    public final /* synthetic */ zr1 b;
    public final /* synthetic */ mp0 c;

    public /* synthetic */ da5(fa5$a fa5_a, zr1 zr1Var, mp0 mp0Var) {
        this.a = fa5_a;
        this.b = zr1Var;
        this.c = mp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fa5$a.h(this.a, this.b, this.c);
    }
}
