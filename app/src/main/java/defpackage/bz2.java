package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class bz2 implements Runnable {
    public final /* synthetic */ rz2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ bz2(rz2 rz2Var, String str, int i, String str2, boolean z) {
        this.a = rz2Var;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rz2.s(this.a, this.b, this.c, this.d, this.e);
    }
}
