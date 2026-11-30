package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ps4$a {
    public /* synthetic */ ps4$a(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ ps4 c(ps4$a ps4_a, ps4$d ps4_d, ps4$b ps4_b, rn4 rn4Var, int i, Object obj) {
        if ((i & 4) != 0) {
            rn4Var = ps4.f;
        }
        return ps4_a.b(ps4_d, ps4_b, rn4Var);
    }

    public static /* synthetic */ ps4 g(ps4$a ps4_a, int i, Size size, xt4 xt4Var, int i2, ps4$c ps4_c, rn4 rn4Var, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            ps4_c = ps4$c.CAPTURE_SESSION_TABLES;
        }
        ps4$c ps4_c2 = ps4_c;
        if ((i3 & 32) != 0) {
            rn4Var = ps4.f;
        }
        return ps4_a.f(i, size, xt4Var, i4, ps4_c2, rn4Var);
    }

    public final ps4 a(ps4$d ps4_d, ps4$b ps4_b) {
        ps4_d.getClass();
        ps4_b.getClass();
        return c(this, ps4_d, ps4_b, null, 4, null);
    }

    public final ps4 b(ps4$d ps4_d, ps4$b ps4_b, rn4 rn4Var) {
        ps4_d.getClass();
        ps4_b.getClass();
        rn4Var.getClass();
        return new ps4(ps4_d, ps4_b, rn4Var);
    }

    public final ps4$d d(int i) {
        ps4$d ps4_d = (ps4$d) ps4.a().get(Integer.valueOf(i));
        return ps4_d == null ? ps4$d.PRIV : ps4_d;
    }

    public final ps4 e(int i, Size size, xt4 xt4Var) {
        size.getClass();
        xt4Var.getClass();
        return g(this, i, size, xt4Var, 0, null, null, 56, null);
    }

    public final ps4 f(int i, Size size, xt4 xt4Var, int i2, ps4$c ps4_c, rn4 rn4Var) {
        size.getClass();
        xt4Var.getClass();
        ps4_c.getClass();
        rn4Var.getClass();
        ps4$d ps4_dD = d(i);
        ps4$b ps4_b = ps4$b.NOT_SUPPORT;
        int iB = bj4.b(size);
        if (i2 == 1) {
            if (iB <= bj4.b(xt4Var.m(i))) {
                ps4_b = ps4$b.S720P_16_9;
            } else if (iB <= bj4.b(xt4Var.k(i))) {
                ps4_b = ps4$b.S1440P_4_3;
            }
        } else if (ps4_c == ps4$c.FEATURE_COMBINATION_TABLE) {
            Size sizeG = xt4Var.g(i);
            for (ps4$b ps4_b2 : ps4.b()) {
                if (nc2.a(size, ps4_b2.getRelatedFixedSize())) {
                    ps4_b = ps4_b2;
                    break;
                }
            }
            if (ps4_b == ps4$b.NOT_SUPPORT && nc2.a(size, sizeG)) {
                ps4_b = ps4$b.MAXIMUM;
            }
        } else if (iB <= bj4.b(xt4Var.b())) {
            ps4_b = ps4$b.VGA;
        } else if (iB <= bj4.b(xt4Var.i())) {
            ps4_b = ps4$b.PREVIEW;
        } else if (iB <= bj4.b(xt4Var.j())) {
            ps4_b = ps4$b.RECORD;
        } else {
            Size sizeG2 = xt4Var.g(i);
            Size sizeO = xt4Var.o(i);
            if ((sizeG2 == null || iB <= bj4.b(sizeG2)) && i2 != 2) {
                ps4_b = ps4$b.MAXIMUM;
            } else if (sizeO != null && iB <= bj4.b(sizeO)) {
                ps4_b = ps4$b.ULTRA_MAXIMUM;
            }
        }
        return b(ps4_dD, ps4_b, rn4Var);
    }

    public ps4$a() {
    }
}
