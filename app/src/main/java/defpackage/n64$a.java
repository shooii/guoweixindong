package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n64$a {
    public je a;
    public p64 b;
    public int c;

    public n64$a(n64 n64Var) {
        this.a = je.c;
        this.b = null;
        this.c = 0;
        this.a = n64Var.b();
        this.b = n64Var.d();
        n64Var.c();
        this.c = n64Var.a();
    }

    public static n64$a b(n64 n64Var) {
        return new n64$a(n64Var);
    }

    public n64 a() {
        return new n64(this.a, this.b, null, this.c);
    }

    public n64$a c(int i) {
        this.c = i;
        return this;
    }

    public n64$a d(je jeVar) {
        this.a = jeVar;
        return this;
    }

    public n64$a e(p64 p64Var) {
        this.b = p64Var;
        return this;
    }

    public n64$a() {
        this.a = je.c;
        this.b = null;
        this.c = 0;
    }
}
