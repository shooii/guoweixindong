package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class fr1 implements Runnable {
    public final /* synthetic */ nr1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ iy$a c;

    public /* synthetic */ fr1(nr1 nr1Var, boolean z, iy$a iy_a) {
        this.a = nr1Var;
        this.b = z;
        this.c = iy_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nr1.b(this.a, this.b, this.c);
    }
}
