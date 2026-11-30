package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gm2 implements Runnable {
    public final /* synthetic */ km2 a;
    public final /* synthetic */ km2$a b;
    public final /* synthetic */ km2$a c;

    public /* synthetic */ gm2(km2 km2Var, km2$a km2_a, km2$a km2_a2) {
        this.a = km2Var;
        this.b = km2_a;
        this.c = km2_a2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        km2.g(this.a, this.b, this.c);
    }
}
