package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ii2$b {
    public final p$a a = p.builder();
    public p b;

    public static /* synthetic */ p$a a(ii2$b ii2_b) {
        return ii2_b.a;
    }

    public static /* synthetic */ p b(ii2$b ii2_b) {
        return ii2_b.b;
    }

    public ii2$b c(om2 om2Var) {
        this.a.j(om2Var);
        return this;
    }

    public ii2 d() {
        return new ii2(this, null);
    }

    public ii2$b e(List list) {
        this.b = p.copyOf(list);
        return this;
    }
}
