package defpackage;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uz6 implements cz6 {
    public final eq6 a;
    public aw6 b = new aw6();

    public uz6(eq6 eq6Var, int i) {
        this.a = eq6Var;
        s07.a();
    }

    public static cz6 d(eq6 eq6Var) {
        return new uz6(eq6Var, 0);
    }

    @Override // defpackage.cz6
    public final cz6 a(bq6 bq6Var) {
        this.a.c(bq6Var);
        return this;
    }

    @Override // defpackage.cz6
    public final byte[] b(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.e(this.b.m());
        try {
            s07.a();
            eq6 eq6Var = this.a;
            if (i == 0) {
                return new mh2().g(sk6.a).h(true).f().b(eq6Var.f()).getBytes("utf-8");
            }
            kq6 kq6VarF = eq6Var.f();
            xy5 xy5Var = new xy5();
            sk6.a.a(xy5Var);
            return xy5Var.b().a(kq6VarF);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.cz6
    public final cz6 c(aw6 aw6Var) {
        this.b = aw6Var;
        return this;
    }

    @Override // defpackage.cz6
    public final String e() {
        pw6 pw6VarC = this.a.f().c();
        return (pw6VarC == null || og6.b(pw6VarC.k())) ? "NA" : (String) ew3.k(pw6VarC.k());
    }
}
