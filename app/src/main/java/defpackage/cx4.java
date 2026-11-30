package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cx4 implements Runnable {
    public final /* synthetic */ ex4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ex4$b f;

    public /* synthetic */ cx4(ex4 ex4Var, String str, String str2, String str3, int i, ex4$b ex4_b) {
        this.a = ex4Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = ex4_b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ex4.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
