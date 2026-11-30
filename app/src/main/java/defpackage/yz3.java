package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class yz3 implements Runnable {
    public final /* synthetic */ zz3 a;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ zz3$a c;

    public /* synthetic */ yz3(zz3 zz3Var, float[] fArr, zz3$a zz3_a) {
        this.a = zz3Var;
        this.b = fArr;
        this.c = zz3_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zz3.a(this.a, this.b, this.c);
    }
}
