package defpackage;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ve7 implements he7 {
    public final x67 a;
    public vc7 b = new vc7();
    public final int c;

    public ve7(x67 x67Var, int i) {
        this.a = x67Var;
        lf7.a();
        this.c = i;
    }

    public static he7 d(x67 x67Var) {
        return new ve7(x67Var, 0);
    }

    public static he7 e(x67 x67Var, int i) {
        return new ve7(x67Var, 1);
    }

    @Override // defpackage.he7
    public final he7 a(w67 w67Var) {
        this.a.f(w67Var);
        return this;
    }

    @Override // defpackage.he7
    public final byte[] b(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.i(this.b.m());
        try {
            lf7.a();
            x67 x67Var = this.a;
            if (i == 0) {
                return new mh2().g(o37.a).h(true).f().b(x67Var.j()).getBytes("utf-8");
            }
            z67 z67VarJ = x67Var.j();
            ne6 ne6Var = new ne6();
            o37.a.a(ne6Var);
            return ne6Var.b().a(z67VarJ);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.he7
    public final he7 c(vc7 vc7Var) {
        this.b = vc7Var;
        return this;
    }

    @Override // defpackage.he7
    public final String o() {
        xc7 xc7VarG = this.a.j().g();
        return (xc7VarG == null || k16.b(xc7VarG.k())) ? "NA" : (String) ew3.k(xc7VarG.k());
    }

    @Override // defpackage.he7
    public final int zza() {
        return this.c;
    }
}
