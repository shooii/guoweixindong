package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class et0 implements Runnable {
    public final /* synthetic */ dt0$f a;
    public final /* synthetic */ zr1 b;

    public /* synthetic */ et0(dt0$f dt0_f, zr1 zr1Var) {
        this.a = dt0_f;
        this.b = zr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dt0$f.b(this.a, this.b);
    }
}
