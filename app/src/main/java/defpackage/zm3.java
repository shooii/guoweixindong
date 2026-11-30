package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class zm3 implements Runnable {
    public final /* synthetic */ jm3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ zm3(jm3 jm3Var, int i, String str) {
        this.a = jm3Var;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        an3.a(this.a, this.b, this.c);
    }
}
