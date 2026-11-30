package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nw1 implements Runnable {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yl2 d;

    public /* synthetic */ nw1(iy$a iy_a, Object obj, boolean z, yl2 yl2Var) {
        this.a = iy_a;
        this.b = obj;
        this.c = z;
        this.d = yl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vw1.h(this.a, this.b, this.c, this.d);
    }
}
