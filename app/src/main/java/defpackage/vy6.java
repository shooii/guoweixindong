package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vy6 implements Runnable {
    public final /* synthetic */ kw4 a;
    public final /* synthetic */ d17 b;

    public vy6(d17 d17Var, kw4 kw4Var) {
        this.b = d17Var;
        this.a = kw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (d17.c(this.b)) {
            try {
                d17 d17Var = this.b;
                if (d17.b(d17Var) != null) {
                    d17.b(d17Var).onSuccess(this.a.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
