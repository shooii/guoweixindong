package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class mu0 implements Runnable {
    public final /* synthetic */ sk4$c a;
    public final /* synthetic */ sk4$c b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nd d;

    public /* synthetic */ mu0(sk4$c sk4_c, sk4$c sk4_c2, boolean z, nd ndVar) {
        this.a = sk4_c;
        this.b = sk4_c2;
        this.c = z;
        this.d = ndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qu0.v(this.a, this.b, this.c, this.d);
    }
}
