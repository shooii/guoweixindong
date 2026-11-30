package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4$d extends qg4$f {
    public static final RectF h = new RectF();
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;

    public qg4$d(float f, float f2, float f3, float f4) {
        q(f);
        u(f2);
        r(f3);
        p(f4);
    }

    public static /* synthetic */ float b(qg4$d qg4_d) {
        return qg4_d.k();
    }

    public static /* synthetic */ float c(qg4$d qg4_d) {
        return qg4_d.o();
    }

    public static /* synthetic */ float d(qg4$d qg4_d) {
        return qg4_d.l();
    }

    public static /* synthetic */ float e(qg4$d qg4_d) {
        return qg4_d.j();
    }

    public static /* synthetic */ void f(qg4$d qg4_d, float f) {
        qg4_d.s(f);
    }

    public static /* synthetic */ void g(qg4$d qg4_d, float f) {
        qg4_d.t(f);
    }

    public static /* synthetic */ float h(qg4$d qg4_d) {
        return qg4_d.m();
    }

    public static /* synthetic */ float i(qg4$d qg4_d) {
        return qg4_d.n();
    }

    @Override // defpackage.qg4$f
    public void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = h;
        rectF.set(k(), o(), l(), j());
        path.arcTo(rectF, m(), n(), false);
        path.transform(matrix);
    }

    public final float j() {
        return this.e;
    }

    public final float k() {
        return this.b;
    }

    public final float l() {
        return this.d;
    }

    public final float m() {
        return this.f;
    }

    public final float n() {
        return this.g;
    }

    public final float o() {
        return this.c;
    }

    public final void p(float f) {
        this.e = f;
    }

    public final void q(float f) {
        this.b = f;
    }

    public final void r(float f) {
        this.d = f;
    }

    public final void s(float f) {
        this.f = f;
    }

    public final void t(float f) {
        this.g = f;
    }

    public final void u(float f) {
        this.c = f;
    }
}
