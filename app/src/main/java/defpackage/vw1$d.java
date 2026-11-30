package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vw1$d implements Runnable {
    public final /* synthetic */ yl2 a;

    public vw1$d(yl2 yl2Var) {
        this.a = yl2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.cancel(true);
    }
}
