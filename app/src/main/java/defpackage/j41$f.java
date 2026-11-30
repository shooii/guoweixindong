package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j41$f implements Runnable {
    public final /* synthetic */ j41 a;

    public j41$f(j41 j41Var) {
        this.a = j41Var;
    }

    public void a() {
        j41 j41Var = this.a;
        j41Var.m = null;
        j41Var.removeCallbacks(this);
    }

    public void b() {
        this.a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        j41 j41Var = this.a;
        j41Var.m = null;
        j41Var.drawableStateChanged();
    }
}
