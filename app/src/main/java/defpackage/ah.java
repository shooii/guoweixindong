package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ah implements Runnable {
    public final /* synthetic */ dh$a a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ ah(dh$a dh_a, boolean z) {
        this.a = dh_a;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dh$a.a(this.a, this.b);
    }
}
