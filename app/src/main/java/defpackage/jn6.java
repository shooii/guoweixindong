package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jn6 implements Runnable {
    public final /* synthetic */ kw4 a;
    public final /* synthetic */ sq6 b;

    public jn6(sq6 sq6Var, kw4 kw4Var) {
        this.b = sq6Var;
        this.a = kw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (sq6.c(this.b)) {
            try {
                sq6 sq6Var = this.b;
                if (sq6.b(sq6Var) != null) {
                    sq6.b(sq6Var).a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
