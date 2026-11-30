package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk$b extends ge4$a {
    public q35 a;
    public String b;
    public j91 c;
    public y25 d;
    public i81 e;

    @Override // defpackage.ge4$a
    public ge4 a() {
        String strConcat = this.a == null ? " transportContext" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" transportName");
        }
        if (this.c == null) {
            strConcat = strConcat.concat(" event");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" transformer");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" encoding");
        }
        if (strConcat.isEmpty()) {
            return new fk(this.a, this.b, this.c, this.d, this.e, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.ge4$a
    public ge4$a b(i81 i81Var) {
        if (i81Var != null) {
            this.e = i81Var;
            return this;
        }
        lj5.a("Null encoding");
        return null;
    }

    @Override // defpackage.ge4$a
    public ge4$a c(j91 j91Var) {
        if (j91Var != null) {
            this.c = j91Var;
            return this;
        }
        lj5.a("Null event");
        return null;
    }

    @Override // defpackage.ge4$a
    public ge4$a d(y25 y25Var) {
        if (y25Var != null) {
            this.d = y25Var;
            return this;
        }
        lj5.a("Null transformer");
        return null;
    }

    @Override // defpackage.ge4$a
    public ge4$a e(q35 q35Var) {
        if (q35Var != null) {
            this.a = q35Var;
            return this;
        }
        lj5.a("Null transportContext");
        return null;
    }

    @Override // defpackage.ge4$a
    public ge4$a f(String str) {
        if (str != null) {
            this.b = str;
            return this;
        }
        lj5.a("Null transportName");
        return null;
    }
}
