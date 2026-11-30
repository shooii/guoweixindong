package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class np0$b implements xw3 {
    public final /* synthetic */ np0 a;

    public np0$b(np0 np0Var) {
        this.a = np0Var;
    }

    @Override // defpackage.xw3
    public void a(ck4 ck4Var) {
        synchronized (np0.c(this.a)) {
            try {
                if (np0.d(this.a)) {
                    np0.e(this.a).obtainMessage(g14.e, ck4Var).sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xw3
    public void b(Exception exc) {
        synchronized (np0.c(this.a)) {
            try {
                if (np0.d(this.a)) {
                    np0.e(this.a).obtainMessage(g14.i).sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
