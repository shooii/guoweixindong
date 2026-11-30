package defpackage;

import com.google.common.collect.v;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ud4 {
    public static final ud4 j = new ud4$b().i();
    public final v a;
    public final Double b;
    public final Double c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public ud4(ud4$b ud4_b) {
        this.a = ud4$b.a(ud4_b);
        this.b = ud4$b.b(ud4_b);
        this.c = ud4$b.c(ud4_b);
        this.d = ud4$b.d(ud4_b);
        this.e = !ud4$b.e(ud4_b);
        this.f = ud4$b.e(ud4_b);
        this.i = ud4$b.f(ud4_b);
        this.g = ud4$b.g(ud4_b);
        this.h = ud4$b.h(ud4_b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ud4)) {
            return false;
        }
        ud4 ud4Var = (ud4) obj;
        return this.a.equals(ud4Var.a) && this.f == ud4Var.f && this.i == ud4Var.i && Objects.equals(this.b, ud4Var.b) && Objects.equals(this.c, ud4Var.c) && this.d == ud4Var.d && this.g == ud4Var.g && this.h == ud4Var.h;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.f), Boolean.valueOf(this.i), Boolean.valueOf(this.g), Boolean.valueOf(this.h));
    }

    public /* synthetic */ ud4(ud4$b ud4_b, ud4$a ud4_a) {
        this(ud4_b);
    }
}
