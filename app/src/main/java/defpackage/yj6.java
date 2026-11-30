package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yj6 implements f57 {
    public final Executor a;
    public final Object b = new Object();
    public ql3 c;

    public yj6(Executor executor, ql3 ql3Var) {
        this.a = executor;
        this.c = ql3Var;
    }

    public static /* bridge */ /* synthetic */ ql3 b(yj6 yj6Var) {
        return yj6Var.c;
    }

    public static /* bridge */ /* synthetic */ Object c(yj6 yj6Var) {
        return yj6Var.b;
    }

    @Override // defpackage.f57
    public final void a(kw4 kw4Var) {
        if (kw4Var.j()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new pg6(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
