package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class xr2 {
    public static final float[] x = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};
    public final int a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final Typeface n;
    public final Typeface o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final Typeface t;
    public final float[] u;
    public final int v;
    public final int w;

    public xr2(xr2$a xr2_a) {
        this.a = xr2$a.a(xr2_a);
        this.b = xr2$a.b(xr2_a);
        this.c = xr2$a.m(xr2_a);
        this.d = xr2$a.q(xr2_a);
        this.e = xr2$a.r(xr2_a);
        this.f = xr2$a.s(xr2_a);
        this.g = xr2$a.t(xr2_a);
        this.h = xr2$a.u(xr2_a);
        this.i = xr2$a.v(xr2_a);
        this.j = xr2$a.w(xr2_a);
        this.k = xr2$a.c(xr2_a);
        this.l = xr2$a.d(xr2_a);
        this.m = xr2$a.e(xr2_a);
        this.n = xr2$a.f(xr2_a);
        this.o = xr2$a.g(xr2_a);
        this.p = xr2$a.h(xr2_a);
        this.q = xr2$a.i(xr2_a);
        this.r = xr2$a.j(xr2_a);
        this.s = xr2$a.k(xr2_a);
        this.t = xr2$a.l(xr2_a);
        this.u = xr2$a.n(xr2_a);
        this.v = xr2$a.o(xr2_a);
        this.w = xr2$a.p(xr2_a);
    }

    public static xr2$a i(Context context) {
        x11 x11VarA = x11.a(context);
        return new xr2$a().B(x11VarA.b(8)).x(x11VarA.b(24)).y(x11VarA.b(4)).A(x11VarA.b(1)).C(x11VarA.b(1)).D(x11VarA.b(4));
    }

    public void a(Paint paint) {
        int iA = this.e;
        if (iA == 0) {
            iA = uf0.a(paint.getColor(), 25);
        }
        paint.setStyle(Paint$Style.FILL);
        paint.setColor(iA);
    }

    public void b(Paint paint) {
        int i = this.j;
        if (i == 0) {
            i = this.i;
        }
        if (i != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.o;
        if (typeface == null) {
            typeface = this.n;
        }
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.q;
            if (i2 <= 0) {
                i2 = this.p;
            }
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.q;
        if (i3 <= 0) {
            i3 = this.p;
        }
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void c(Paint paint) {
        int i = this.i;
        if (i != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.n;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.p;
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.p;
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public void d(Paint paint) {
        int iA = this.s;
        if (iA == 0) {
            iA = uf0.a(paint.getColor(), 75);
        }
        paint.setColor(iA);
        paint.setStyle(Paint$Style.FILL);
        int i = this.r;
        if (i >= 0) {
            paint.setStrokeWidth(i);
        }
    }

    public void e(Paint paint, int i) {
        Typeface typeface = this.t;
        if (typeface == null) {
            paint.setFakeBoldText(true);
        } else {
            paint.setTypeface(typeface);
        }
        float[] fArr = this.u;
        if (fArr == null) {
            fArr = x;
        }
        if (fArr == null || fArr.length < i) {
            uk5.a(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", Integer.valueOf(i), Arrays.toString(fArr)));
        } else {
            paint.setTextSize(paint.getTextSize() * fArr[i - 1]);
        }
    }

    public void f(TextPaint textPaint) {
        textPaint.setUnderlineText(this.b);
        int i = this.a;
        if (i != 0) {
            textPaint.setColor(i);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    public void g(Paint paint) {
        int color = this.f;
        if (color == 0) {
            color = paint.getColor();
        }
        paint.setColor(color);
        int i = this.g;
        if (i != 0) {
            paint.setStrokeWidth(i);
        }
    }

    public void h(Paint paint) {
        int iA = this.v;
        if (iA == 0) {
            iA = uf0.a(paint.getColor(), 25);
        }
        paint.setColor(iA);
        paint.setStyle(Paint$Style.FILL);
        int i = this.w;
        if (i >= 0) {
            paint.setStrokeWidth(i);
        }
    }

    public int j() {
        return this.c;
    }

    public int k() {
        int i = this.d;
        return i == 0 ? (int) ((this.c * 0.25f) + 0.5f) : i;
    }

    public int l(int i) {
        int iMin = Math.min(this.c, i) / 2;
        int i2 = this.h;
        return (i2 == 0 || i2 > iMin) ? iMin : i2;
    }

    public int m(Paint paint) {
        int i = this.k;
        return i != 0 ? i : uf0.a(paint.getColor(), 25);
    }

    public int n(Paint paint) {
        int i = this.l;
        if (i == 0) {
            i = this.k;
        }
        return i != 0 ? i : uf0.a(paint.getColor(), 25);
    }

    public int o() {
        return this.m;
    }
}
