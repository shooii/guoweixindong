package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ve implements Runnable {
    public final /* synthetic */ we a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ ve(we weVar, Runnable runnable) {
        this.a = weVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        we.u(this.a, this.b);
    }
}
