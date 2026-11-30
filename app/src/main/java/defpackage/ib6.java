package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ib6 extends l66 {
    public final tb6 a;
    public tb6 b;

    public ib6(tb6 tb6Var) {
        this.a = tb6Var;
        if (tb6Var.B()) {
            xm5.a("Default instance must be immutable.");
            throw null;
        }
        this.b = tb6Var.n();
    }

    public static void g(Object obj, Object obj2) {
        uf6.a().b(obj.getClass()).f(obj, obj2);
    }

    @Override // defpackage.ue6
    public /* bridge */ /* synthetic */ xe6 S() {
        return j();
    }

    @Override // defpackage.ue6
    public /* bridge */ /* synthetic */ xe6 T() {
        return k();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return h();
    }

    @Override // defpackage.af6
    public final boolean e() {
        return tb6.A(this.b, false);
    }

    public final ib6 h() {
        ib6 ib6Var = (ib6) this.a.E(5, null, null);
        ib6Var.b = k();
        return ib6Var;
    }

    public final ib6 i(tb6 tb6Var) {
        if (!this.a.equals(tb6Var)) {
            if (!this.b.B()) {
                m();
            }
            g(this.b, tb6Var);
        }
        return this;
    }

    public final tb6 j() {
        tb6 tb6VarK = k();
        if (tb6.A(tb6VarK, true)) {
            return tb6VarK;
        }
        throw new ui6(tb6VarK);
    }

    public tb6 k() {
        boolean zB = this.b.B();
        tb6 tb6Var = this.b;
        if (!zB) {
            return tb6Var;
        }
        tb6Var.w();
        return this.b;
    }

    public final void l() {
        if (this.b.B()) {
            return;
        }
        m();
    }

    public void m() {
        tb6 tb6VarN = this.a.n();
        g(tb6VarN, this.b);
        this.b = tb6VarN;
    }
}
