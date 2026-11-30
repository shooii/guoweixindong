package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint$Cap;
import android.graphics.Paint$Join;
import android.graphics.Paint$Style;
import android.graphics.Path;
import android.graphics.Path$FillType;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$g {
    public static final Matrix q = new Matrix();
    public final Path a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public int g;
    public final q85$d h;
    public float i;
    public float j;
    public float k;
    public float l;
    public int m;
    public String n;
    public Boolean o;
    public final nd p;

    public q85$g(q85$g q85_g) {
        this.c = new Matrix();
        this.i = BitmapDescriptorFactory.HUE_RED;
        this.j = BitmapDescriptorFactory.HUE_RED;
        this.k = BitmapDescriptorFactory.HUE_RED;
        this.l = BitmapDescriptorFactory.HUE_RED;
        this.m = BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        this.n = null;
        this.o = null;
        nd ndVar = new nd();
        this.p = ndVar;
        this.h = new q85$d(q85_g.h, ndVar);
        this.a = new Path(q85_g.a);
        this.b = new Path(q85_g.b);
        this.i = q85_g.i;
        this.j = q85_g.j;
        this.k = q85_g.k;
        this.l = q85_g.l;
        this.g = q85_g.g;
        this.m = q85_g.m;
        this.n = q85_g.n;
        String str = q85_g.n;
        if (str != null) {
            ndVar.put(str, this);
        }
        this.o = q85_g.o;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    public void b(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        c(this.h, q, canvas, i, i2, colorFilter);
    }

    public final void c(q85$d q85_d, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        q85$d q85_d2 = q85_d;
        q85_d2.a.set(matrix);
        q85_d2.a.preConcat(q85_d2.j);
        canvas.save();
        int i3 = 0;
        while (i3 < q85_d2.b.size()) {
            q85$e q85_e = (q85$e) q85_d2.b.get(i3);
            if (q85_e instanceof q85$d) {
                c((q85$d) q85_e, q85_d2.a, canvas, i, i2, colorFilter);
            } else if (q85_e instanceof q85$f) {
                d(q85_d2, (q85$f) q85_e, canvas, i, i2, colorFilter);
            }
            i3++;
            q85_d2 = q85_d;
        }
        canvas.restore();
    }

    public final void d(q85$d q85_d, q85$f q85_f, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        float f = i / this.k;
        float f2 = i2 / this.l;
        float fMin = Math.min(f, f2);
        Matrix matrix = q85_d.a;
        this.c.set(matrix);
        this.c.postScale(f, f2);
        float fE = e(matrix);
        if (fE == BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        q85_f.d(this.a);
        Path path = this.a;
        this.b.reset();
        if (q85_f.c()) {
            this.b.setFillType(q85_f.c == 0 ? Path$FillType.WINDING : Path$FillType.EVEN_ODD);
            this.b.addPath(path, this.c);
            canvas.clipPath(this.b);
            return;
        }
        q85$c q85_c = (q85$c) q85_f;
        float f3 = q85_c.k;
        if (f3 != BitmapDescriptorFactory.HUE_RED || q85_c.l != 1.0f) {
            float f4 = q85_c.m;
            float f5 = (f3 + f4) % 1.0f;
            float f6 = (q85_c.l + f4) % 1.0f;
            PathMeasure pathMeasure = this.f;
            if (pathMeasure == null) {
                pathMeasure = new PathMeasure();
                this.f = pathMeasure;
            }
            pathMeasure.setPath(this.a, false);
            float length = this.f.getLength();
            float f7 = f5 * length;
            float f8 = f6 * length;
            path.reset();
            PathMeasure pathMeasure2 = this.f;
            if (f7 > f8) {
                pathMeasure2.getSegment(f7, length, path, true);
                this.f.getSegment(BitmapDescriptorFactory.HUE_RED, f8, path, true);
            } else {
                pathMeasure2.getSegment(f7, f8, path, true);
            }
            path.rLineTo(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        }
        this.b.addPath(path, this.c);
        if (q85_c.h.l()) {
            og0 og0Var = q85_c.h;
            if (this.e == null) {
                Paint paint = new Paint(1);
                this.e = paint;
                paint.setStyle(Paint$Style.FILL);
            }
            Paint paint2 = this.e;
            if (og0Var.h()) {
                Shader shaderF = og0Var.f();
                shaderF.setLocalMatrix(this.c);
                paint2.setShader(shaderF);
                paint2.setAlpha(Math.round(q85_c.j * 255.0f));
            } else {
                paint2.setShader(null);
                paint2.setAlpha(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                paint2.setColor(q85.a(og0Var.e(), q85_c.j));
            }
            paint2.setColorFilter(colorFilter);
            this.b.setFillType(q85_c.c == 0 ? Path$FillType.WINDING : Path$FillType.EVEN_ODD);
            canvas.drawPath(this.b, paint2);
        }
        if (q85_c.f.l()) {
            og0 og0Var2 = q85_c.f;
            if (this.d == null) {
                Paint paint3 = new Paint(1);
                this.d = paint3;
                paint3.setStyle(Paint$Style.STROKE);
            }
            Paint paint4 = this.d;
            Paint$Join paint$Join = q85_c.o;
            if (paint$Join != null) {
                paint4.setStrokeJoin(paint$Join);
            }
            Paint$Cap paint$Cap = q85_c.n;
            if (paint$Cap != null) {
                paint4.setStrokeCap(paint$Cap);
            }
            paint4.setStrokeMiter(q85_c.p);
            if (og0Var2.h()) {
                Shader shaderF2 = og0Var2.f();
                shaderF2.setLocalMatrix(this.c);
                paint4.setShader(shaderF2);
                paint4.setAlpha(Math.round(q85_c.i * 255.0f));
            } else {
                paint4.setShader(null);
                paint4.setAlpha(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                paint4.setColor(q85.a(og0Var2.e(), q85_c.i));
            }
            paint4.setColorFilter(colorFilter);
            paint4.setStrokeWidth(q85_c.g * fMin * fE);
            canvas.drawPath(this.b, paint4);
        }
    }

    public final float e(Matrix matrix) {
        float[] fArr = {BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED};
        matrix.mapVectors(fArr);
        float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
        float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
        float fMax = Math.max(fHypot, fHypot2);
        return fMax > BitmapDescriptorFactory.HUE_RED ? Math.abs(fA) / fMax : BitmapDescriptorFactory.HUE_RED;
    }

    public boolean f() {
        Boolean boolValueOf = this.o;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(this.h.a());
            this.o = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public boolean g(int[] iArr) {
        return this.h.b(iArr);
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.m;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.m = i;
    }

    public q85$g() {
        this.c = new Matrix();
        this.i = BitmapDescriptorFactory.HUE_RED;
        this.j = BitmapDescriptorFactory.HUE_RED;
        this.k = BitmapDescriptorFactory.HUE_RED;
        this.l = BitmapDescriptorFactory.HUE_RED;
        this.m = BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        this.n = null;
        this.o = null;
        this.p = new nd();
        this.h = new q85$d();
        this.a = new Path();
        this.b = new Path();
    }
}
