package defpackage;

import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q03 {
    public final List a;
    public final Executor b;

    public /* synthetic */ q03(List list, t92 t92Var, Executor executor, boolean z, ps5 ps5Var) {
        ew3.l(list, "APIs must not be null.");
        ew3.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            ew3.l(t92Var, "Listener must not be null when listener executor is set.");
        }
        this.a = list;
        this.b = executor;
    }

    public static q03$a d() {
        return new q03$a();
    }

    public List a() {
        return this.a;
    }

    public t92 b() {
        return null;
    }

    public Executor c() {
        return this.b;
    }
}
