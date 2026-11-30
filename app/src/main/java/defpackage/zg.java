package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class zg implements Runnable {
    public final /* synthetic */ dh$a a;
    public final /* synthetic */ zr1 b;
    public final /* synthetic */ mp0 c;

    public /* synthetic */ zg(dh$a dh_a, zr1 zr1Var, mp0 mp0Var) {
        this.a = dh_a;
        this.b = zr1Var;
        this.c = mp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dh$a.i(this.a, this.b, this.c);
    }
}
