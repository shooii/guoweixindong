package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0$c extends qu0$b {
    public final Object c;
    public final boolean d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0$c(sk4$c sk4_c, d70 d70Var, boolean z, boolean z2) {
        Object objR;
        super(sk4_c, d70Var);
        sk4_c.getClass();
        d70Var.getClass();
        sk4$c$b sk4_c_bF = sk4_c.f();
        sk4$c$b sk4_c_b = sk4$c$b.VISIBLE;
        if (sk4_c_bF == sk4_c_b) {
            ws1 ws1VarG = sk4_c.g();
            objR = z ? ws1VarG.P() : ws1VarG.x();
        } else {
            ws1 ws1VarG2 = sk4_c.g();
            objR = z ? ws1VarG2.R() : ws1VarG2.A();
        }
        this.c = objR;
        this.d = sk4_c.f() == sk4_c_b ? z ? sk4_c.g().o() : sk4_c.g().n() : true;
        this.e = z2 ? z ? sk4_c.g().T() : sk4_c.g().S() : null;
    }

    public final gu1 e() {
        gu1 gu1VarF = f(this.c);
        gu1 gu1VarF2 = f(this.e);
        if (gu1VarF == null || gu1VarF2 == null || gu1VarF == gu1VarF2) {
            return gu1VarF == null ? gu1VarF2 : gu1VarF;
        }
        StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
        sb.append(b().g());
        sb.append(" returned Transition ");
        sb.append(this.c);
        Object obj = this.e;
        sb.append(" which uses a different Transition  type than its shared element transition ");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final gu1 f(Object obj) {
        if (obj == null) {
            return null;
        }
        gu1 gu1Var = eu1.b;
        if (gu1Var != null && gu1Var.e(obj)) {
            return gu1Var;
        }
        gu1 gu1Var2 = eu1.c;
        if (gu1Var2 != null && gu1Var2.e(obj)) {
            return gu1Var2;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        ws1 ws1VarG = b().g();
        sb.append(" for fragment ");
        sb.append(ws1VarG);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }

    public final Object g() {
        return this.e;
    }

    public final Object h() {
        return this.c;
    }

    public final boolean i() {
        return this.e != null;
    }

    public final boolean j() {
        return this.d;
    }
}
