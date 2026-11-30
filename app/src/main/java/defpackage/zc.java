package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class zc implements Runnable {
    public final /* synthetic */ ad$a a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ zc(ad$a ad_a, Runnable runnable) {
        this.a = ad_a;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ad$a.b(this.a, this.b);
    }
}
