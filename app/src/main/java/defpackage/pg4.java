package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Path$Direction;
import android.graphics.Path$Op;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pg4 {
    public final qg4[] a = new qg4[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final qg4 g = new qg4();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    public pg4() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new qg4();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public static pg4 k() {
        return pg4$a.a;
    }

    public final float a(int i) {
        return ((i + 1) % 4) * 90;
    }

    public final void b(pg4$c pg4_c, int i) {
        this.h[0] = this.a[i].k();
        this.h[1] = this.a[i].l();
        this.b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = pg4_c.b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = pg4_c.b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].d(this.b[i], pg4_c.b);
        pg4$b pg4_b = pg4_c.d;
        if (pg4_b != null) {
            pg4_b.a(this.a[i], this.b[i], i);
        }
    }

    public final void c(pg4$c pg4_c, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        this.i[0] = this.a[i2].k();
        this.i[1] = this.a[i2].l();
        this.b[i2].mapPoints(this.i);
        float[] fArr = this.h;
        float f = fArr[0];
        float[] fArr2 = this.i;
        float fMax = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(pg4_c.c, i);
        this.g.n(0.0f, 0.0f);
        l61 l61VarJ = j(i, pg4_c.a);
        l61VarJ.b(fMax, fI, pg4_c.e, this.g);
        this.j.reset();
        this.g.d(this.c[i], this.j);
        if (this.l && (l61VarJ.a() || l(this.j, i) || l(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f, Path$Op.DIFFERENCE);
            this.h[0] = this.g.k();
            this.h[1] = this.g.l();
            this.c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr3 = this.h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.g.d(this.c[i], this.e);
        } else {
            this.g.d(this.c[i], pg4_c.b);
        }
        pg4$b pg4_b = pg4_c.d;
        if (pg4_b != null) {
            pg4_b.b(this.g, this.c[i], i);
        }
    }

    public void d(og4 og4Var, float f, RectF rectF, pg4$b pg4_b, Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path$Direction.CW);
        pg4$c pg4_c = new pg4$c(og4Var, f, rectF, pg4_b, path);
        for (int i = 0; i < 4; i++) {
            m(pg4_c, i);
            n(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(pg4_c, i2);
            c(pg4_c, i2);
        }
        path.close();
        this.e.close();
        if (this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path$Op.UNION);
    }

    public void e(og4 og4Var, float f, RectF rectF, Path path) {
        d(og4Var, f, rectF, null, path);
    }

    public final void f(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    public final bl0 g(int i, og4 og4Var) {
        if (i == 1) {
            return og4Var.i();
        }
        if (i != 2) {
            return i != 3 ? og4Var.q() : og4Var.o();
        }
        return og4Var.g();
    }

    public final cl0 h(int i, og4 og4Var) {
        if (i == 1) {
            return og4Var.h();
        }
        if (i != 2) {
            return i != 3 ? og4Var.p() : og4Var.n();
        }
        return og4Var.f();
    }

    public final float i(RectF rectF, int i) {
        float[] fArr = this.h;
        qg4 qg4Var = this.a[i];
        fArr[0] = qg4Var.c;
        fArr[1] = qg4Var.d;
        this.b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
    }

    public final l61 j(int i, og4 og4Var) {
        if (i == 1) {
            return og4Var.e();
        }
        if (i != 2) {
            return i != 3 ? og4Var.l() : og4Var.m();
        }
        return og4Var.k();
    }

    public final boolean l(Path path, int i) {
        this.k.reset();
        this.a[i].d(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path$Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public final void m(pg4$c pg4_c, int i) {
        h(i, pg4_c.a).b(this.a[i], 90.0f, pg4_c.e, pg4_c.c, g(i, pg4_c.a));
        float fA = a(i);
        this.b[i].reset();
        f(i, pg4_c.c, this.d);
        Matrix matrix = this.b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i].preRotate(fA);
    }

    public final void n(int i) {
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        float fA = a(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(fA);
    }
}
