package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class fa7 implements Runnable {
    public final /* synthetic */ pw4 a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ fa7(pw4 pw4Var, Runnable runnable) {
        this.a = pw4Var;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hf7 hf7Var = new hf7(this.a, null);
        try {
            this.b.run();
            hf7Var.close();
        } catch (Throwable th) {
            try {
                hf7Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
