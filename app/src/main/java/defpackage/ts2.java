package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Path;
import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Region$Op;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ts2 extends Drawable implements rg4 {
    public static final String x = "ts2";
    public static final Paint y;
    public ts2$c a;
    public final qg4$g[] b;
    public final qg4$g[] c;
    public final BitSet d;
    public boolean e;
    public final Matrix f;
    public final Path g;
    public final Path h;
    public final RectF i;
    public final RectF j;
    public final Region k;
    public final Region l;
    public og4 m;
    public final Paint n;
    public final Paint o;
    public final ng4 p;
    public final pg4$b q;
    public final pg4 r;
    public PorterDuffColorFilter s;
    public PorterDuffColorFilter t;
    public int u;
    public final RectF v;
    public boolean w;

    static {
        Paint paint = new Paint(1);
        y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff$Mode.DST_OUT));
    }

    public ts2(ts2$c ts2_c) {
        this.b = new qg4$g[4];
        this.c = new qg4$g[4];
        this.d = new BitSet(8);
        this.f = new Matrix();
        this.g = new Path();
        this.h = new Path();
        this.i = new RectF();
        this.j = new RectF();
        this.k = new Region();
        this.l = new Region();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.o = paint2;
        this.p = new ng4();
        this.r = Looper.getMainLooper().getThread() == Thread.currentThread() ? pg4.k() : new pg4();
        this.v = new RectF();
        this.w = true;
        this.a = ts2_c;
        paint2.setStyle(Paint$Style.STROKE);
        paint.setStyle(Paint$Style.FILL);
        W();
        V(getState());
        this.q = new ts2$a(this);
    }

    public static int J(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    public static /* synthetic */ BitSet a(ts2 ts2Var) {
        return ts2Var.d;
    }

    public static /* synthetic */ qg4$g[] b(ts2 ts2Var) {
        return ts2Var.b;
    }

    public static /* synthetic */ qg4$g[] c(ts2 ts2Var) {
        return ts2Var.c;
    }

    public static /* synthetic */ boolean d(ts2 ts2Var, boolean z) {
        ts2Var.e = z;
        return z;
    }

    public float A() {
        return r() + z();
    }

    public final boolean B() {
        ts2$c ts2_c = this.a;
        int i = ts2_c.q;
        if (i == 1 || ts2_c.r <= 0) {
            return false;
        }
        return i == 2 || L();
    }

    public final boolean C() {
        Paint$Style paint$Style = this.a.v;
        return paint$Style == Paint$Style.FILL_AND_STROKE || paint$Style == Paint$Style.FILL;
    }

    public final boolean D() {
        Paint$Style paint$Style = this.a.v;
        return (paint$Style == Paint$Style.FILL_AND_STROKE || paint$Style == Paint$Style.STROKE) && this.o.getStrokeWidth() > 0.0f;
    }

    public void E(Context context) {
        this.a.b = new y61(context);
        X();
    }

    public final void F() {
        super.invalidateSelf();
    }

    public boolean G() {
        y61 y61Var = this.a.b;
        return y61Var != null && y61Var.d();
    }

    public boolean H() {
        return this.a.a.r(p());
    }

    public final void I(Canvas canvas) {
        if (B()) {
            canvas.save();
            K(canvas);
            if (!this.w) {
                l(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.v.width() - getBounds().width());
            int iHeight = (int) (this.v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                uk5.a("Invalid shadow bounds. Check that the treatments result in a valid path.");
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.v.width()) + (this.a.r * 2) + iWidth, ((int) this.v.height()) + (this.a.r * 2) + iHeight, Bitmap$Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.a.r) - iWidth;
            float f2 = (getBounds().top - this.a.r) - iHeight;
            canvas2.translate(-f, -f2);
            l(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    public final void K(Canvas canvas) {
        canvas.translate(u(), v());
    }

    public boolean L() {
        if (H()) {
            return false;
        }
        this.g.isConvex();
        return false;
    }

    public void M(float f) {
        setShapeAppearanceModel(this.a.a.t(f));
    }

    public void N(float f) {
        ts2$c ts2_c = this.a;
        if (ts2_c.o != f) {
            ts2_c.o = f;
            X();
        }
    }

    public void O(ColorStateList colorStateList) {
        ts2$c ts2_c = this.a;
        if (ts2_c.d != colorStateList) {
            ts2_c.d = colorStateList;
            onStateChange(getState());
        }
    }

    public void P(float f) {
        ts2$c ts2_c = this.a;
        if (ts2_c.k != f) {
            ts2_c.k = f;
            this.e = true;
            invalidateSelf();
        }
    }

    public void Q(float f) {
        ts2$c ts2_c = this.a;
        if (ts2_c.n != f) {
            ts2_c.n = f;
            X();
        }
    }

    public void R(float f, int i) {
        U(f);
        T(ColorStateList.valueOf(i));
    }

    public void S(float f, ColorStateList colorStateList) {
        U(f);
        T(colorStateList);
    }

    public void T(ColorStateList colorStateList) {
        ts2$c ts2_c = this.a;
        if (ts2_c.e != colorStateList) {
            ts2_c.e = colorStateList;
            onStateChange(getState());
        }
    }

    public void U(float f) {
        this.a.l = f;
        invalidateSelf();
    }

    public final boolean V(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.a.d == null || color2 == (colorForState2 = this.a.d.getColorForState(iArr, (color2 = this.n.getColor())))) {
            z = false;
        } else {
            this.n.setColor(colorForState2);
            z = true;
        }
        if (this.a.e == null || color == (colorForState = this.a.e.getColorForState(iArr, (color = this.o.getColor())))) {
            return z;
        }
        this.o.setColor(colorForState);
        return true;
    }

    public final boolean W() {
        PorterDuffColorFilter porterDuffColorFilter = this.s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        ts2$c ts2_c = this.a;
        this.s = j(ts2_c.g, ts2_c.h, this.n, true);
        ts2$c ts2_c2 = this.a;
        this.t = j(ts2_c2.f, ts2_c2.h, this.o, false);
        ts2$c ts2_c3 = this.a;
        if (ts2_c3.u) {
            this.p.d(ts2_c3.g.getColorForState(getState(), 0));
        }
        return (di3.a(porterDuffColorFilter, this.s) && di3.a(porterDuffColorFilter2, this.t)) ? false : true;
    }

    public final void X() {
        float fA = A();
        this.a.r = (int) Math.ceil(0.75f * fA);
        this.a.s = (int) Math.ceil(fA * 0.25f);
        W();
        F();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.n.setColorFilter(this.s);
        int alpha = this.n.getAlpha();
        this.n.setAlpha(J(alpha, this.a.m));
        this.o.setColorFilter(this.t);
        this.o.setStrokeWidth(this.a.l);
        int alpha2 = this.o.getAlpha();
        this.o.setAlpha(J(alpha2, this.a.m));
        if (this.e) {
            h();
            f(p(), this.g);
            this.e = false;
        }
        I(canvas);
        if (C()) {
            m(canvas);
        }
        if (D()) {
            o(canvas);
        }
        this.n.setAlpha(alpha);
        this.o.setAlpha(alpha2);
    }

    public final PorterDuffColorFilter e(Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iK = k(color);
        this.u = iK;
        if (iK != color) {
            return new PorterDuffColorFilter(iK, PorterDuff$Mode.SRC_IN);
        }
        return null;
    }

    public final void f(RectF rectF, Path path) {
        g(rectF, path);
        if (this.a.j != 1.0f) {
            this.f.reset();
            Matrix matrix = this.f;
            float f = this.a.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f);
        }
        path.computeBounds(this.v, true);
    }

    public final void g(RectF rectF, Path path) {
        pg4 pg4Var = this.r;
        ts2$c ts2_c = this.a;
        pg4Var.d(ts2_c.a, ts2_c.k, rectF, this.q, path);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable$ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.a.q == 2) {
            return;
        }
        if (H()) {
            outline.setRoundRect(getBounds(), y() * this.a.k);
        } else {
            f(p(), this.g);
            t31.f(outline, this.g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.a.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.k.set(getBounds());
        f(p(), this.g);
        this.l.setPath(this.g, this.k);
        this.k.op(this.l, Region$Op.DIFFERENCE);
        return this.k;
    }

    public final void h() {
        og4 og4VarU = w().u(new ts2$b(this, -x()));
        this.m = og4VarU;
        this.r.e(og4VarU, this.a.k, q(), this.h);
    }

    public final PorterDuffColorFilter i(ColorStateList colorStateList, PorterDuff$Mode porterDuff$Mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = k(colorForState);
        }
        this.u = colorForState;
        return new PorterDuffColorFilter(colorForState, porterDuff$Mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.a.g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.a.f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.a.e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.a.d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    public final PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff$Mode porterDuff$Mode, Paint paint, boolean z) {
        return (colorStateList == null || porterDuff$Mode == null) ? e(paint, z) : i(colorStateList, porterDuff$Mode, z);
    }

    public int k(int i) {
        float fA = A() + t();
        y61 y61Var = this.a.b;
        return y61Var != null ? y61Var.c(i, fA) : i;
    }

    public final void l(Canvas canvas) {
        if (this.d.cardinality() > 0) {
            Log.w(x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.a.s != 0) {
            canvas.drawPath(this.g, this.p.c());
        }
        for (int i = 0; i < 4; i++) {
            this.b[i].a(this.p, this.a.r, canvas);
            this.c[i].a(this.p, this.a.r, canvas);
        }
        if (this.w) {
            int iU = u();
            int iV = v();
            canvas.translate(-iU, -iV);
            canvas.drawPath(this.g, y);
            canvas.translate(iU, iV);
        }
    }

    public final void m(Canvas canvas) {
        n(canvas, this.n, this.g, this.a.a, p());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.a = new ts2$c(this.a);
        return this;
    }

    public final void n(Canvas canvas, Paint paint, Path path, og4 og4Var, RectF rectF) {
        if (!og4Var.r(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = og4Var.q().a(rectF) * this.a.k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void o(Canvas canvas) {
        n(canvas, this.o, this.h, this.m, q());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = V(iArr) || W();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public RectF p() {
        this.i.set(getBounds());
        return this.i;
    }

    public final RectF q() {
        this.j.set(p());
        float fX = x();
        this.j.inset(fX, fX);
        return this.j;
    }

    public float r() {
        return this.a.o;
    }

    public ColorStateList s() {
        return this.a.d;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        ts2$c ts2_c = this.a;
        if (ts2_c.m != i) {
            ts2_c.m = i;
            F();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.c = colorFilter;
        F();
    }

    @Override // defpackage.rg4
    public void setShapeAppearanceModel(og4 og4Var) {
        this.a.a = og4Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.a.g = colorStateList;
        W();
        F();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff$Mode porterDuff$Mode) {
        ts2$c ts2_c = this.a;
        if (ts2_c.h != porterDuff$Mode) {
            ts2_c.h = porterDuff$Mode;
            W();
            F();
        }
    }

    public float t() {
        return this.a.n;
    }

    public int u() {
        ts2$c ts2_c = this.a;
        return (int) (((double) ts2_c.s) * Math.sin(Math.toRadians(ts2_c.t)));
    }

    public int v() {
        ts2$c ts2_c = this.a;
        return (int) (((double) ts2_c.s) * Math.cos(Math.toRadians(ts2_c.t)));
    }

    public og4 w() {
        return this.a.a;
    }

    public final float x() {
        if (D()) {
            return this.o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float y() {
        return this.a.a.o().a(p());
    }

    public float z() {
        return this.a.p;
    }

    public ts2() {
        this(new og4());
    }

    public ts2(Context context, AttributeSet attributeSet, int i, int i2) {
        this(og4.b(context, attributeSet, i, i2).m());
    }

    public ts2(og4 og4Var) {
        this(new ts2$c(og4Var, null));
    }

    public /* synthetic */ ts2(ts2$c ts2_c, ts2$a ts2_a) {
        this(ts2_c);
    }
}
