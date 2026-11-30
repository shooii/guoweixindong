package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class y95 implements Runnable {
    public final /* synthetic */ fa5$a a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ y95(fa5$a fa5_a, Exception exc) {
        this.a = fa5_a;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fa5$a.b(this.a, this.b);
    }
}
