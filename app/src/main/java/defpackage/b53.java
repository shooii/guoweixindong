package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class b53 {
    public b53 a = null;
    public b53 b = null;
    public b53 c = null;
    public b53 d = null;
    public b53 e = null;

    public abstract void a(ed5 ed5Var);

    public void b(b53 b53Var) {
        b53Var.l();
        b53Var.j(this);
        b53 b53Var2 = this.c;
        if (b53Var2 == null) {
            this.b = b53Var;
            this.c = b53Var;
        } else {
            b53Var2.e = b53Var;
            b53Var.d = b53Var2;
            this.c = b53Var;
        }
    }

    public b53 c() {
        return this.b;
    }

    public b53 d() {
        return this.c;
    }

    public b53 e() {
        return this.e;
    }

    public b53 f() {
        return this.a;
    }

    public b53 g() {
        return this.d;
    }

    public void h(b53 b53Var) {
        b53Var.l();
        b53 b53Var2 = this.e;
        b53Var.e = b53Var2;
        if (b53Var2 != null) {
            b53Var2.d = b53Var;
        }
        b53Var.d = this;
        this.e = b53Var;
        b53 b53Var3 = this.a;
        b53Var.a = b53Var3;
        if (b53Var.e == null) {
            b53Var3.c = b53Var;
        }
    }

    public void i(b53 b53Var) {
        b53Var.l();
        b53 b53Var2 = this.d;
        b53Var.d = b53Var2;
        if (b53Var2 != null) {
            b53Var2.e = b53Var;
        }
        b53Var.e = this;
        this.d = b53Var;
        b53 b53Var3 = this.a;
        b53Var.a = b53Var3;
        if (b53Var.d == null) {
            b53Var3.b = b53Var;
        }
    }

    public void j(b53 b53Var) {
        this.a = b53Var;
    }

    public String k() {
        return "";
    }

    public void l() {
        b53 b53Var = this.d;
        if (b53Var != null) {
            b53Var.e = this.e;
        } else {
            b53 b53Var2 = this.a;
            if (b53Var2 != null) {
                b53Var2.b = this.e;
            }
        }
        b53 b53Var3 = this.e;
        if (b53Var3 != null) {
            b53Var3.d = b53Var;
        } else {
            b53 b53Var4 = this.a;
            if (b53Var4 != null) {
                b53Var4.c = b53Var;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + k() + "}";
    }
}
