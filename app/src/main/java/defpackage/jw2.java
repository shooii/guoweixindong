package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class jw2 implements Runnable {
    public final /* synthetic */ kw2$a a;
    public final /* synthetic */ int b;

    public /* synthetic */ jw2(kw2$a kw2_a, int i) {
        this.a = kw2_a;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kw2$a.a(this.a, this.b);
    }
}
