package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final List g = new ArrayList();
    public final List h = new ArrayList();
    public boolean i;

    public qg4() {
        n(0.0f, 0.0f);
    }

    public void a(float f, float f2, float f3, float f4, float f5, float f6) {
        qg4$d qg4_d = new qg4$d(f, f2, f3, f4);
        qg4$d.f(qg4_d, f5);
        qg4$d.g(qg4_d, f6);
        this.g.add(qg4_d);
        qg4$b qg4_b = new qg4$b(qg4_d);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        c(qg4_b, f5, z ? (180.0f + f7) % 360.0f : f7);
        double d = f7;
        r(((f + f3) * 0.5f) + (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))));
        s(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))));
    }

    public final void b(float f) {
        if (g() == f) {
            return;
        }
        float fG = ((f - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        qg4$d qg4_d = new qg4$d(i(), j(), i(), j());
        qg4$d.f(qg4_d, g());
        qg4$d.g(qg4_d, fG);
        this.h.add(new qg4$b(qg4_d));
        p(f);
    }

    public final void c(qg4$g qg4_g, float f, float f2) {
        b(f);
        this.h.add(qg4_g);
        p(f2);
    }

    public void d(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            ((qg4$f) this.g.get(i)).a(matrix, path);
        }
    }

    public boolean e() {
        return this.i;
    }

    public qg4$g f(Matrix matrix) {
        b(h());
        return new qg4$a(this, new ArrayList(this.h), new Matrix(matrix));
    }

    public final float g() {
        return this.e;
    }

    public final float h() {
        return this.f;
    }

    public float i() {
        return this.c;
    }

    public float j() {
        return this.d;
    }

    public float k() {
        return this.a;
    }

    public float l() {
        return this.b;
    }

    public void m(float f, float f2) {
        qg4$e qg4_e = new qg4$e();
        qg4$e.c(qg4_e, f);
        qg4$e.e(qg4_e, f2);
        this.g.add(qg4_e);
        qg4$c qg4_c = new qg4$c(qg4_e, i(), j());
        c(qg4_c, qg4_c.c() + 270.0f, qg4_c.c() + 270.0f);
        r(f);
        s(f2);
    }

    public void n(float f, float f2) {
        o(f, f2, 270.0f, 0.0f);
    }

    public void o(float f, float f2, float f3, float f4) {
        t(f);
        u(f2);
        r(f);
        s(f2);
        p(f3);
        q((f3 + f4) % 360.0f);
        this.g.clear();
        this.h.clear();
        this.i = false;
    }

    public final void p(float f) {
        this.e = f;
    }

    public final void q(float f) {
        this.f = f;
    }

    public final void r(float f) {
        this.c = f;
    }

    public final void s(float f) {
        this.d = f;
    }

    public final void t(float f) {
        this.a = f;
    }

    public final void u(float f) {
        this.b = f;
    }
}
