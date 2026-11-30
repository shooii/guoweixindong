package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gk$b extends mf4$f$a {
    public zw0 a;
    public List b;
    public String c;
    public Integer d;
    public Integer e;
    public l51 f;

    @Override // defpackage.mf4$f$a
    public mf4$f a() {
        String strConcat = this.a == null ? " surface" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" sharedSurfaces");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" mirrorMode");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" surfaceGroupId");
        }
        if (this.f == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (strConcat.isEmpty()) {
            return new gk(this.a, this.b, this.c, this.d.intValue(), this.e.intValue(), this.f, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.mf4$f$a
    public mf4$f$a b(l51 l51Var) {
        if (l51Var != null) {
            this.f = l51Var;
            return this;
        }
        lj5.a("Null dynamicRange");
        return null;
    }

    @Override // defpackage.mf4$f$a
    public mf4$f$a c(int i) {
        this.d = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.mf4$f$a
    public mf4$f$a d(String str) {
        this.c = str;
        return this;
    }

    @Override // defpackage.mf4$f$a
    public mf4$f$a e(List list) {
        if (list != null) {
            this.b = list;
            return this;
        }
        lj5.a("Null sharedSurfaces");
        return null;
    }

    @Override // defpackage.mf4$f$a
    public mf4$f$a f(int i) {
        this.e = Integer.valueOf(i);
        return this;
    }

    public mf4$f$a g(zw0 zw0Var) {
        if (zw0Var != null) {
            this.a = zw0Var;
            return this;
        }
        lj5.a("Null surface");
        return null;
    }
}
