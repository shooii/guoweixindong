package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class us4 implements Runnable {
    public final /* synthetic */ at4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ us4(at4 at4Var, int i, int i2) {
        this.a = at4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        at4.c(this.a, this.b, this.c);
    }
}
