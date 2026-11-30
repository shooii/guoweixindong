package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class mh0 implements Runnable {
    public final in3 a;
    public final gz3 b;

    public mh0(in3 in3Var, gz3 gz3Var) {
        this.a = in3Var;
        this.b = gz3Var;
    }

    public static Runnable a(in3 in3Var, gz3 gz3Var) {
        return new mh0(in3Var, gz3Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        ph0.j(this.a, this.b);
    }
}
