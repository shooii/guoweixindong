package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ nr1 a;
    public final /* synthetic */ long b;

    public /* synthetic */ cr1(nr1 nr1Var, long j) {
        this.a = nr1Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nr1.m(this.a, this.b);
    }
}
