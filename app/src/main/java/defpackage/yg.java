package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class yg implements Runnable {
    public final /* synthetic */ dh$a a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ yg(dh$a dh_a, Exception exc) {
        this.a = dh_a;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dh$a.l(this.a, this.b);
    }
}
