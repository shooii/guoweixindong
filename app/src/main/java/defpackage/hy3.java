package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hy3 {
    public final int a;
    public cw4 b;
    public final Rect c;
    public final int d;
    public final int e;
    public final Matrix f;
    public final rv4 g;
    public final String h;
    public final List i;
    public final yl2 j;
    public int k = -1;

    public hy3(j70 j70Var, cw4 cw4Var, rv4 rv4Var, yl2 yl2Var, int i) {
        this.a = i;
        this.b = cw4Var;
        cw4Var.m();
        cw4Var.o();
        this.e = cw4Var.k();
        this.d = cw4Var.n();
        this.c = cw4Var.i();
        this.f = cw4Var.p();
        this.g = rv4Var;
        this.h = String.valueOf(j70Var.hashCode());
        this.i = new ArrayList();
        List listA = j70Var.a();
        Objects.requireNonNull(listA);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            this.i.add(Integer.valueOf(((u80) it.next()).getId()));
        }
        this.j = yl2Var;
    }

    public yl2 a() {
        return this.j;
    }

    public Rect b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public i62$g d() {
        return null;
    }

    public int e() {
        return this.a;
    }

    public int f() {
        return this.d;
    }

    public i62$g g() {
        return null;
    }

    public Matrix h() {
        return this.f;
    }

    public List i() {
        return this.i;
    }

    public String j() {
        return this.h;
    }

    public cw4 k() {
        return this.b;
    }

    public boolean l() {
        return this.g.isAborted();
    }

    public boolean m() {
        d();
        g();
        return true;
    }

    public void n(m62 m62Var) {
        this.g.a(m62Var);
    }

    public void o(int i) {
        if (this.k != i) {
            this.k = i;
            this.g.e(i);
        }
    }

    public void p() {
        this.g.h();
    }

    public void q(i62$h i62_h) {
        this.g.b(i62_h);
    }

    public void r(c cVar) {
        this.g.c(cVar);
    }

    public void s() {
        if (this.k != -1) {
            o(100);
        }
        this.g.f();
    }

    public void t(Bitmap bitmap) {
        this.g.g(bitmap);
    }

    public void u(m62 m62Var) {
        this.g.d(m62Var);
    }
}
