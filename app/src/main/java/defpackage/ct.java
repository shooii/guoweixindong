package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ct implements Runnable {
    public final /* synthetic */ kt a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ct(kt ktVar, byte[] bArr, Runnable runnable) {
        this.a = ktVar;
        this.b = bArr;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt.k(this.a, this.b, this.c);
    }
}
