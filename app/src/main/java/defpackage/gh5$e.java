package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$e {
    public final gh5 a;
    public s92[] b;

    public gh5$e() {
        this(new gh5((gh5) null));
    }

    public final void a() {
        s92[] s92VarArr = this.b;
        if (s92VarArr != null) {
            s92 s92VarF = s92VarArr[gh5$l.b(1)];
            s92 s92VarF2 = this.b[gh5$l.b(2)];
            if (s92VarF2 == null) {
                s92VarF2 = this.a.f(2);
            }
            if (s92VarF == null) {
                s92VarF = this.a.f(1);
            }
            f(s92.a(s92VarF, s92VarF2));
            s92 s92Var = this.b[gh5$l.b(16)];
            if (s92Var != null) {
                e(s92Var);
            }
            s92 s92Var2 = this.b[gh5$l.b(32)];
            if (s92Var2 != null) {
                c(s92Var2);
            }
            s92 s92Var3 = this.b[gh5$l.b(64)];
            if (s92Var3 != null) {
                g(s92Var3);
            }
        }
    }

    public abstract gh5 b();

    public abstract void c(s92 s92Var);

    public abstract void d(s92 s92Var);

    public abstract void e(s92 s92Var);

    public abstract void f(s92 s92Var);

    public abstract void g(s92 s92Var);

    public gh5$e(gh5 gh5Var) {
        this.a = gh5Var;
    }
}
