package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class jh5 implements Runnable {
    public final lh5 a;

    public jh5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    public static Runnable a(lh5 lh5Var) {
        return new jh5(lh5Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        lh5.c(this.a);
    }
}
