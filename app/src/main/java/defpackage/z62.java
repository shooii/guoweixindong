package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.core.b$a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z62 {
    public static int f;
    public static final ta1 g = new ta1();
    public final k62 a;
    public final o70 b;
    public final e80 c;
    public final gy3 d;
    public final e80$c e;

    public z62(k62 k62Var, Size size, CameraCharacteristics cameraCharacteristics, n40 n40Var, boolean z, zv3 zv3Var) {
        wy4.b();
        this.a = k62Var;
        this.b = o70$a.i(k62Var).h();
        e80 e80Var = new e80();
        this.c = e80Var;
        Executor executorJ0 = k62Var.j0(b70.b());
        Objects.requireNonNull(executorJ0);
        gy3 gy3Var = new gy3(executorJ0, cameraCharacteristics, null);
        this.d = gy3Var;
        ArrayList arrayList = new ArrayList();
        if (k62Var.U() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            arrayList.add(Integer.valueOf(i()));
        }
        int iO = k62Var.o();
        k62Var.i0();
        e80$c e80_cN = e80$c.n(size, iO, arrayList, z, null, zv3Var);
        this.e = e80_cN;
        gy3Var.p(e80Var.s(e80_cN));
    }

    public void a() {
        wy4.b();
        this.c.n();
        this.d.n();
    }

    public final z50 b(int i, j70 j70Var, cw4 cw4Var, rv4 rv4Var) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(j70Var.hashCode());
        List<u80> listA = j70Var.a();
        Objects.requireNonNull(listA);
        for (u80 u80Var : listA) {
            o70$a o70_a = new o70$a();
            o70_a.t(this.b.k());
            o70_a.e(this.b.g());
            o70_a.a(cw4Var.q());
            o70_a.f(this.e.l());
            if (this.e.e().size() > 1 && this.e.j() != null) {
                o70_a.f(this.e.j());
            }
            boolean zL = l();
            if (zL) {
                zw0 zw0VarG = this.e.g();
                Objects.requireNonNull(zw0VarG);
                o70_a.f(zw0VarG);
            }
            o70_a.r(zL);
            if (t72.i(this.e.d()) || t72.j(this.e.d())) {
                if (g.a()) {
                    o70_a.d(o70.i, Integer.valueOf(cw4Var.n()));
                }
                o70_a.d(o70.j, Integer.valueOf(g(cw4Var)));
            }
            o70_a.e(u80Var.a().g());
            o70_a.g(strValueOf, Integer.valueOf(u80Var.getId()));
            o70_a.p(i);
            o70_a.c(this.e.a());
            if (this.e.e().size() > 1 && this.e.i() != null) {
                o70_a.c(this.e.i());
            }
            arrayList.add(o70_a.h());
        }
        return new z50(arrayList, rv4Var);
    }

    public final j70 c() {
        j70 j70VarE0 = this.a.e0(k70.b());
        Objects.requireNonNull(j70VarE0);
        return j70VarE0;
    }

    public final hy3 d(int i, j70 j70Var, cw4 cw4Var, rv4 rv4Var, yl2 yl2Var) {
        return new hy3(j70Var, cw4Var, rv4Var, yl2Var, i);
    }

    public fp3 e(cw4 cw4Var, rv4 rv4Var, yl2 yl2Var) {
        wy4.b();
        j70 j70VarC = c();
        int i = f;
        f = i + 1;
        return new fp3(b(i, j70VarC, cw4Var, rv4Var), d(i, j70VarC, cw4Var, rv4Var, yl2Var));
    }

    public mf4$b f(Size size) {
        mf4$b mf4_bQ = mf4$b.q(this.a, size);
        mf4_bQ.h(this.e.l());
        if (this.e.e().size() > 1 && this.e.j() != null) {
            mf4_bQ.h(this.e.j());
        }
        if (this.e.g() != null) {
            mf4_bQ.w(this.e.g());
        }
        return mf4_bQ;
    }

    public int g(cw4 cw4Var) {
        cw4Var.l();
        t25.h(cw4Var.i(), this.e.k());
        return cw4Var.k();
    }

    public int h() {
        wy4.b();
        return this.c.i();
    }

    public final int i() {
        Integer num = (Integer) this.a.b(k62.S, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.a.b(w62.j, null);
        if (num2 == null || num2.intValue() != 4101) {
            return (num2 == null || num2.intValue() != 32) ? 256 : 32;
        }
        return 4101;
    }

    public void j(sv4$a sv4_a) {
        wy4.b();
        this.e.b().accept(sv4_a);
    }

    public void k(b$a b_a) {
        wy4.b();
        this.c.r(b_a);
    }

    public final boolean l() {
        return this.e.g() != null;
    }

    public void m(hy3 hy3Var) {
        wy4.b();
        this.e.h().accept(hy3Var);
    }
}
