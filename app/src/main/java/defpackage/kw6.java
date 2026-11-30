package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kw6 implements f57 {
    public final Executor a;
    public final Object b = new Object();
    public xl3 c;

    public kw6(Executor executor, xl3 xl3Var) {
        this.a = executor;
        this.c = xl3Var;
    }

    public static /* bridge */ /* synthetic */ xl3 b(kw6 kw6Var) {
        return kw6Var.c;
    }

    public static /* bridge */ /* synthetic */ Object c(kw6 kw6Var) {
        return kw6Var.b;
    }

    @Override // defpackage.f57
    public final void a(kw4 kw4Var) {
        if (kw4Var.l() || kw4Var.j()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new yt6(this, kw4Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
