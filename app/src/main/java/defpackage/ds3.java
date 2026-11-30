package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ds3 implements Runnable {
    public final /* synthetic */ es3 a;
    public final /* synthetic */ String b;

    public /* synthetic */ ds3(es3 es3Var, String str) {
        this.a = es3Var;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        es3.a(this.a, this.b);
    }
}
