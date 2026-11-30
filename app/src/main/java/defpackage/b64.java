package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class b64 implements Runnable {
    public final /* synthetic */ e64 a;
    public final /* synthetic */ e64$a b;
    public final /* synthetic */ yl2 c;

    public /* synthetic */ b64(e64 e64Var, e64$a e64_a, yl2 yl2Var) {
        this.a = e64Var;
        this.b = e64_a;
        this.c = yl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e64.a(this.a, this.b, this.c);
    }
}
