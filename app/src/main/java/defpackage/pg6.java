package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pg6 implements Runnable {
    public final /* synthetic */ yj6 a;

    public pg6(yj6 yj6Var) {
        this.a = yj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (yj6.c(this.a)) {
            try {
                yj6 yj6Var = this.a;
                if (yj6.b(yj6Var) != null) {
                    yj6.b(yj6Var).onCanceled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
