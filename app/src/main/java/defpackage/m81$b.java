package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m81$b implements Runnable {
    public final y64 a;
    public final /* synthetic */ m81 b;

    public m81$b(m81 m81Var, y64 y64Var) {
        this.b = m81Var;
        this.a = y64Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.f()) {
            synchronized (this.b) {
                try {
                    if (this.b.a.c(this.a)) {
                        this.b.v.a();
                        this.b.g(this.a);
                        this.b.r(this.a);
                    }
                    this.b.i();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
