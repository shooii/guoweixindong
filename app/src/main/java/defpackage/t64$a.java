package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t64$a {
    public /* synthetic */ t64$a(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ t64 c(t64$a t64_a, lf4 lf4Var, w40 w40Var, ki1 ki1Var, int i, Object obj) {
        if ((i & 2) != 0) {
            ki1Var = new nt0(w40Var);
        }
        return t64_a.b(lf4Var, w40Var, ki1Var);
    }

    public final t64 a(lf4 lf4Var, w40 w40Var) {
        lf4Var.getClass();
        w40Var.getClass();
        return c(this, lf4Var, w40Var, null, 2, null);
    }

    public final t64 b(lf4 lf4Var, w40 w40Var, ki1 ki1Var) {
        lf4Var.getClass();
        w40Var.getClass();
        ki1Var.getClass();
        wn2.a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + lf4Var + ", lensFacing = " + w40Var.i());
        if (lf4Var.g().isEmpty() && lf4Var.f().isEmpty()) {
            return null;
        }
        ji1 ji1VarA = ki1Var.a(lf4Var);
        if (ji1VarA instanceof ji1$a) {
            t64 t64VarA = ((ji1$a) ji1VarA).a();
            wn2.a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + t64VarA);
            return t64VarA;
        }
        if (ji1VarA instanceof ji1$b) {
            xm5.a("Feature group is not supported");
            return null;
        }
        if (ji1VarA instanceof ji1$c) {
            throw new IllegalArgumentException(((ji1$c) ji1VarA).a() + " is not supported");
        }
        if (!(ji1VarA instanceof ji1$d)) {
            throw new a53();
        }
        ji1$d ji1_d = (ji1$d) ji1VarA;
        throw new IllegalArgumentException(ji1_d.b() + " must be added for " + ji1_d.a());
    }

    public t64$a() {
    }
}
