package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yt6 implements Runnable {
    public final /* synthetic */ kw4 a;
    public final /* synthetic */ kw6 b;

    public yt6(kw6 kw6Var, kw4 kw4Var) {
        this.b = kw6Var;
        this.a = kw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (kw6.c(this.b)) {
            try {
                kw6 kw6Var = this.b;
                if (kw6.b(kw6Var) != null) {
                    kw6.b(kw6Var).onFailure((Exception) ew3.k(this.a.h()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
