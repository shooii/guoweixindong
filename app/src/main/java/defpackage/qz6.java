package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class qz6 implements Runnable {
    public final /* synthetic */ sz6 a;
    public final /* synthetic */ cz6 b;
    public final /* synthetic */ bq6 c;
    public final /* synthetic */ String d;

    public /* synthetic */ qz6(sz6 sz6Var, cz6 cz6Var, bq6 bq6Var, String str) {
        this.a = sz6Var;
        this.b = cz6Var;
        this.c = bq6Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.c, this.d);
    }
}
