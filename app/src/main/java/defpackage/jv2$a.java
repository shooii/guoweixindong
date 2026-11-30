package defpackage;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jv2$a {
    public final int a;
    public final cv2$b b;
    public final CopyOnWriteArrayList c;

    public jv2$a() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public static /* synthetic */ void a(wj0 wj0Var, jv2 jv2Var) {
        wj0Var.accept(jv2Var);
    }

    public static /* synthetic */ void b(jv2$a jv2_a, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z, jv2 jv2Var) {
        jv2Var.J(jv2_a.a, jv2_a.b, om2Var, gu2Var, iOException, z);
    }

    public static /* synthetic */ void c(jv2$a jv2_a, om2 om2Var, gu2 gu2Var, int i, jv2 jv2Var) {
        jv2Var.V(jv2_a.a, jv2_a.b, om2Var, gu2Var, i);
    }

    public static /* synthetic */ void d(jv2$a jv2_a, gu2 gu2Var, jv2 jv2Var) {
        jv2Var.Y(jv2_a.a, jv2_a.b, gu2Var);
    }

    public static /* synthetic */ void e(jv2$a jv2_a, om2 om2Var, gu2 gu2Var, jv2 jv2Var) {
        jv2Var.c0(jv2_a.a, jv2_a.b, om2Var, gu2Var);
    }

    public static /* synthetic */ void f(jv2$a jv2_a, om2 om2Var, gu2 gu2Var, jv2 jv2Var) {
        jv2Var.b0(jv2_a.a, jv2_a.b, om2Var, gu2Var);
    }

    public void g(Handler handler, jv2 jv2Var) {
        fw3.n(handler);
        fw3.n(jv2Var);
        this.c.add(new jv2$a$a(handler, jv2Var));
    }

    public void h(wj0 wj0Var) {
        for (jv2$a$a jv2_a_a : this.c) {
            f85.V0(jv2_a_a.a, new iv2(wj0Var, jv2_a_a.b));
        }
    }

    public void i(int i, zr1 zr1Var, int i2, Object obj, long j) {
        j(new gu2(1, i, zr1Var, i2, obj, f85.r1(j), -9223372036854775807L));
    }

    public void j(gu2 gu2Var) {
        h(new dv2(this, gu2Var));
    }

    public void k(om2 om2Var, int i, int i2, zr1 zr1Var, int i3, Object obj, long j, long j2) {
        l(om2Var, new gu2(i, i2, zr1Var, i3, obj, f85.r1(j), f85.r1(j2)));
    }

    public void l(om2 om2Var, gu2 gu2Var) {
        h(new hv2(this, om2Var, gu2Var));
    }

    public void m(om2 om2Var, int i, int i2, zr1 zr1Var, int i3, Object obj, long j, long j2) {
        n(om2Var, new gu2(i, i2, zr1Var, i3, obj, f85.r1(j), f85.r1(j2)));
    }

    public void n(om2 om2Var, gu2 gu2Var) {
        h(new fv2(this, om2Var, gu2Var));
    }

    public void o(om2 om2Var, int i, int i2, zr1 zr1Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        p(om2Var, new gu2(i, i2, zr1Var, i3, obj, f85.r1(j), f85.r1(j2)), iOException, z);
    }

    public void p(om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        h(new gv2(this, om2Var, gu2Var, iOException, z));
    }

    public void q(om2 om2Var, int i, int i2, zr1 zr1Var, int i3, Object obj, long j, long j2, int i4) {
        r(om2Var, new gu2(i, i2, zr1Var, i3, obj, f85.r1(j), f85.r1(j2)), i4);
    }

    public void r(om2 om2Var, gu2 gu2Var, int i) {
        h(new ev2(this, om2Var, gu2Var, i));
    }

    public void s(jv2 jv2Var) {
        for (jv2$a$a jv2_a_a : this.c) {
            if (jv2_a_a.b == jv2Var) {
                this.c.remove(jv2_a_a);
            }
        }
    }

    public jv2$a t(int i, cv2$b cv2_b) {
        return new jv2$a(this.c, i, cv2_b);
    }

    public jv2$a(CopyOnWriteArrayList copyOnWriteArrayList, int i, cv2$b cv2_b) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = cv2_b;
    }
}
