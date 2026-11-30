package defpackage;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e41$a {
    public final int a;
    public final cv2$b b;
    public final CopyOnWriteArrayList c;

    public e41$a() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public static /* synthetic */ void a(e41$a e41_a, e41 e41Var) {
        e41Var.K(e41_a.a, e41_a.b);
    }

    public static /* synthetic */ void b(e41$a e41_a, e41 e41Var) {
        e41Var.m0(e41_a.a, e41_a.b);
    }

    public static /* synthetic */ void c(e41$a e41_a, e41 e41Var, int i) {
        e41Var.E(e41_a.a, e41_a.b, i);
    }

    public static /* synthetic */ void d(e41$a e41_a, e41 e41Var, Exception exc) {
        e41Var.D(e41_a.a, e41_a.b, exc);
    }

    public static /* synthetic */ void e(e41$a e41_a, e41 e41Var) {
        e41Var.N(e41_a.a, e41_a.b);
    }

    public static /* synthetic */ void f(e41$a e41_a, e41 e41Var, ii2 ii2Var) {
        e41Var.O(e41_a.a, e41_a.b);
        e41Var.p0(e41_a.a, e41_a.b, ii2Var);
    }

    public void g(Handler handler, e41 e41Var) {
        fw3.n(handler);
        fw3.n(e41Var);
        this.c.add(new e41$a$a(handler, e41Var));
    }

    public void h(ii2 ii2Var) {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new d41(this, e41_a_a.b, ii2Var));
        }
    }

    public void i() {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new b41(this, e41_a_a.b));
        }
    }

    public void j() {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new c41(this, e41_a_a.b));
        }
    }

    public void k(int i) {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new z31(this, e41_a_a.b, i));
        }
    }

    public void l(Exception exc) {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new y31(this, e41_a_a.b, exc));
        }
    }

    public void m() {
        for (e41$a$a e41_a_a : this.c) {
            f85.V0(e41_a_a.a, new a41(this, e41_a_a.b));
        }
    }

    public void n(e41 e41Var) {
        for (e41$a$a e41_a_a : this.c) {
            if (e41_a_a.b == e41Var) {
                this.c.remove(e41_a_a);
            }
        }
    }

    public e41$a o(int i, cv2$b cv2_b) {
        return new e41$a(this.c, i, cv2_b);
    }

    public e41$a(CopyOnWriteArrayList copyOnWriteArrayList, int i, cv2$b cv2_b) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = cv2_b;
    }
}
