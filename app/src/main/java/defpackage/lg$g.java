package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lg$g {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final gf g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public lg$g(lg$g$a lg_g_a) {
        this.a = lg$g$a.a(lg_g_a);
        this.b = lg$g$a.b(lg_g_a);
        this.c = lg$g$a.c(lg_g_a);
        this.d = lg$g$a.d(lg_g_a);
        this.e = lg$g$a.e(lg_g_a);
        this.f = lg$g$a.f(lg_g_a);
        this.g = lg$g$a.g(lg_g_a);
        this.h = lg$g$a.h(lg_g_a);
        this.i = lg$g$a.i(lg_g_a);
        this.j = lg$g$a.j(lg_g_a);
        this.k = lg$g$a.k(lg_g_a);
    }

    public lg$g$a a() {
        return new lg$g$a(this, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lg$g.class == obj.getClass()) {
            lg$g lg_g = (lg$g) obj;
            if (this.a == lg_g.a && this.b == lg_g.b && this.c == lg_g.c && this.d == lg_g.d && this.e == lg_g.e && this.f == lg_g.f && this.h == lg_g.h && this.i == lg_g.i && this.j == lg_g.j && this.k == lg_g.k && this.g.equals(lg_g.g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }

    public /* synthetic */ lg$g(lg$g$a lg_g_a, lg$a lg_a) {
        this(lg_g_a);
    }
}
