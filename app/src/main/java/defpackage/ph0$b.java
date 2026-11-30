package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ph0$b {
    public final Executor a;
    public final List b = new ArrayList();
    public final List c = new ArrayList();

    public ph0$b(Executor executor) {
        this.a = executor;
    }

    public ph0$b a(qg0 qg0Var) {
        this.c.add(qg0Var);
        return this;
    }

    public ph0$b b(Collection collection) {
        this.b.addAll(collection);
        return this;
    }

    public ph0 c() {
        return new ph0(this.a, this.b, this.c, null);
    }
}
