package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class d17 implements f57 {
    public final Executor a;
    public final Object b = new Object();
    public km3 c;

    public d17(Executor executor, km3 km3Var) {
        this.a = executor;
        this.c = km3Var;
    }

    public static /* bridge */ /* synthetic */ km3 b(d17 d17Var) {
        return d17Var.c;
    }

    public static /* bridge */ /* synthetic */ Object c(d17 d17Var) {
        return d17Var.b;
    }

    @Override // defpackage.f57
    public final void a(kw4 kw4Var) {
        if (kw4Var.l()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new vy6(this, kw4Var));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
