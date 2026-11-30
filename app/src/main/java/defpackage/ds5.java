package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ds5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gs5 b;

    public ds5(gs5 gs5Var, int i) {
        this.b = gs5Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gs5.z(this.b, this.a);
    }
}
