package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class q74 implements Runnable {
    public final /* synthetic */ r74 a;
    public final /* synthetic */ byte[] b;

    public /* synthetic */ q74(r74 r74Var, byte[] bArr) {
        this.a = r74Var;
        this.b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r74.a(this.a, this.b);
    }
}
