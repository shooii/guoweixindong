package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class nh0 implements Runnable {
    public final tj2 a;
    public final gz3 b;

    public nh0(tj2 tj2Var, gz3 gz3Var) {
        this.a = tj2Var;
        this.b = gz3Var;
    }

    public static Runnable a(tj2 tj2Var, gz3 gz3Var) {
        return new nh0(tj2Var, gz3Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        ph0.k(this.a, this.b);
    }
}
