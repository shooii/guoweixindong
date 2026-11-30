package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class aa5 implements Runnable {
    public final /* synthetic */ fa5$a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;

    public /* synthetic */ aa5(fa5$a fa5_a, int i, long j) {
        this.a = fa5_a;
        this.b = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fa5$a.c(this.a, this.b, this.c);
    }
}
