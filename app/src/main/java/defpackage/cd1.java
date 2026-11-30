package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cd1 implements Runnable {
    public final /* synthetic */ ed1 a;
    public final /* synthetic */ iy$a b;
    public final /* synthetic */ int c;

    public /* synthetic */ cd1(ed1 ed1Var, iy$a iy_a, int i) {
        this.a = ed1Var;
        this.b = iy_a;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ed1.a(this.a, this.b, this.c);
    }
}
