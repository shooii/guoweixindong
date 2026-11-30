package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cs2$a extends qs1 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public cs2$a(iz4 iz4Var, Object obj, Object obj2) {
        super(iz4Var);
        this.f = obj;
        this.g = obj2;
    }

    public static /* synthetic */ Object s(cs2$a cs2_a) {
        return cs2_a.g;
    }

    public static cs2$a u(eu2 eu2Var) {
        return new cs2$a(new cs2$b(eu2Var), iz4$c.q, h);
    }

    public static cs2$a v(iz4 iz4Var, Object obj, Object obj2) {
        return new cs2$a(iz4Var, obj, obj2);
    }

    @Override // defpackage.qs1, defpackage.iz4
    public int b(Object obj) {
        Object obj2;
        iz4 iz4Var = this.e;
        if (h.equals(obj) && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return iz4Var.b(obj);
    }

    @Override // defpackage.qs1, defpackage.iz4
    public iz4$b g(int i, iz4$b iz4_b, boolean z) {
        this.e.g(i, iz4_b, z);
        if (Objects.equals(iz4_b.b, this.g) && z) {
            iz4_b.b = h;
        }
        return iz4_b;
    }

    @Override // defpackage.qs1, defpackage.iz4
    public Object m(int i) {
        Object objM = this.e.m(i);
        return Objects.equals(objM, this.g) ? h : objM;
    }

    @Override // defpackage.qs1, defpackage.iz4
    public iz4$c o(int i, iz4$c iz4_c, long j) {
        this.e.o(i, iz4_c, j);
        if (Objects.equals(iz4_c.a, this.f)) {
            iz4_c.a = iz4$c.q;
        }
        return iz4_c;
    }

    public cs2$a t(iz4 iz4Var) {
        return new cs2$a(iz4Var, this.f, this.g);
    }
}
