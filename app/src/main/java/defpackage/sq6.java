package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sq6 implements f57 {
    public final Executor a;
    public final Object b = new Object();
    public rl3 c;

    public sq6(Executor executor, rl3 rl3Var) {
        this.a = executor;
        this.c = rl3Var;
    }

    public static /* bridge */ /* synthetic */ rl3 b(sq6 sq6Var) {
        return sq6Var.c;
    }

    public static /* bridge */ /* synthetic */ Object c(sq6 sq6Var) {
        return sq6Var.b;
    }

    @Override // defpackage.f57
    public final void a(kw4 kw4Var) {
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new jn6(this, kw4Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
