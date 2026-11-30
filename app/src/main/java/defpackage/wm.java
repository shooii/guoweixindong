package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class wm implements Runnable {
    public final /* synthetic */ xm$a$a$a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ wm(xm$a$a$a xm_a_a_a, int i, long j, long j2) {
        this.a = xm_a_a_a;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm$a$a.a(this.a, this.b, this.c, this.d);
    }
}
