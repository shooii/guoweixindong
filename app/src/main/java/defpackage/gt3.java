package defpackage;

import android.graphics.Matrix;
import android.graphics.Matrix$ScaleToFit;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.GestureDetector$OnDoubleTapListener;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.View$OnLayoutChangeListener;
import android.view.View$OnLongClickListener;
import android.view.View$OnTouchListener;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.ImageView$ScaleType;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3 implements View$OnTouchListener, View$OnLayoutChangeListener {
    public static float A = 1.0f;
    public static int B = 200;
    public static float y = 3.0f;
    public static float z = 1.75f;
    public ImageView h;
    public GestureDetector i;
    public nm0 j;
    public View$OnClickListener p;
    public View$OnLongClickListener q;
    public gt3$f r;
    public float u;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = B;
    public float c = A;
    public float d = z;
    public float e = y;
    public boolean f = true;
    public boolean g = false;
    public final Matrix k = new Matrix();
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final RectF n = new RectF();
    public final float[] o = new float[9];
    public int s = 2;
    public int t = 2;
    public boolean v = true;
    public ImageView$ScaleType w = ImageView$ScaleType.FIT_CENTER;
    public yl3 x = new gt3$a(this);

    public gt3(ImageView imageView) {
        this.h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.u = BitmapDescriptorFactory.HUE_RED;
        this.j = new nm0(imageView.getContext(), this.x);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new gt3$b(this));
        this.i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new gt3$c(this));
    }

    public static /* synthetic */ nm0 a(gt3 gt3Var) {
        return gt3Var.j;
    }

    public static /* synthetic */ om3 b(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ int c(gt3 gt3Var, ImageView imageView) {
        return gt3Var.G(imageView);
    }

    public static /* synthetic */ int d(gt3 gt3Var, ImageView imageView) {
        return gt3Var.F(imageView);
    }

    public static /* synthetic */ float e(gt3 gt3Var) {
        return gt3Var.e;
    }

    public static /* synthetic */ hm3 f(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ View$OnLongClickListener g(gt3 gt3Var) {
        return gt3Var.q;
    }

    public static /* synthetic */ im3 h(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ View$OnClickListener i(gt3 gt3Var) {
        return gt3Var.p;
    }

    public static /* synthetic */ pm3 j(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ Matrix k(gt3 gt3Var) {
        return gt3Var.m;
    }

    public static /* synthetic */ dm3 l(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ bm3 m(gt3 gt3Var) {
        gt3Var.getClass();
        return null;
    }

    public static /* synthetic */ yl3 n(gt3 gt3Var) {
        return gt3Var.x;
    }

    public static /* synthetic */ int o(gt3 gt3Var) {
        return gt3Var.b;
    }

    public static /* synthetic */ Interpolator p(gt3 gt3Var) {
        return gt3Var.a;
    }

    public static /* synthetic */ void q(gt3 gt3Var) {
        gt3Var.z();
    }

    public static /* synthetic */ ImageView r(gt3 gt3Var) {
        return gt3Var.h;
    }

    public static /* synthetic */ boolean s(gt3 gt3Var) {
        return gt3Var.f;
    }

    public static /* synthetic */ boolean t(gt3 gt3Var) {
        return gt3Var.g;
    }

    public static /* synthetic */ int u(gt3 gt3Var) {
        return gt3Var.s;
    }

    public static /* synthetic */ int v(gt3 gt3Var) {
        return gt3Var.t;
    }

    public static /* synthetic */ gt3$f w(gt3 gt3Var) {
        return gt3Var.r;
    }

    public static /* synthetic */ gt3$f x(gt3 gt3Var, gt3$f gt3_f) {
        gt3Var.r = gt3_f;
        return gt3_f;
    }

    public final boolean A() {
        float f;
        RectF rectFC = C(D());
        if (rectFC == null) {
            return false;
        }
        float fHeight = rectFC.height();
        float fWidth = rectFC.width();
        float F = F(this.h);
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (fHeight <= F) {
            int i = gt3$d.a[this.w.ordinal()];
            if (i != 2) {
                f = (i != 3 ? (F - fHeight) / 2.0f : F - fHeight) - rectFC.top;
            } else {
                f = -rectFC.top;
            }
            this.t = 2;
        } else {
            float f3 = rectFC.top;
            if (f3 > BitmapDescriptorFactory.HUE_RED) {
                this.t = 0;
                f = -f3;
            } else {
                float f4 = rectFC.bottom;
                if (f4 < F) {
                    this.t = 1;
                    f = F - f4;
                } else {
                    this.t = -1;
                    f = 0.0f;
                }
            }
        }
        float fG = G(this.h);
        if (fWidth <= fG) {
            int i2 = gt3$d.a[this.w.ordinal()];
            if (i2 != 2) {
                f2 = (i2 != 3 ? (fG - fWidth) / 2.0f : fG - fWidth) - rectFC.left;
            } else {
                f2 = -rectFC.left;
            }
            this.s = 2;
        } else {
            float f5 = rectFC.left;
            if (f5 > BitmapDescriptorFactory.HUE_RED) {
                this.s = 0;
                f2 = -f5;
            } else {
                float f6 = rectFC.right;
                if (f6 < fG) {
                    f2 = fG - f6;
                    this.s = 1;
                } else {
                    this.s = -1;
                }
            }
        }
        this.m.postTranslate(f2, f);
        return true;
    }

    public RectF B() {
        A();
        return C(D());
    }

    public final RectF C(Matrix matrix) {
        Drawable drawable = this.h.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.n.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.n);
        return this.n;
    }

    public final Matrix D() {
        this.l.set(this.k);
        this.l.postConcat(this.m);
        return this.l;
    }

    public Matrix E() {
        return this.l;
    }

    public final int F(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int G(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public float H() {
        return this.e;
    }

    public float I() {
        return this.d;
    }

    public float J() {
        return this.c;
    }

    public float K() {
        return (float) Math.sqrt(((float) Math.pow(M(this.m, 0), 2.0d)) + ((float) Math.pow(M(this.m, 3), 2.0d)));
    }

    public ImageView$ScaleType L() {
        return this.w;
    }

    public final float M(Matrix matrix, int i) {
        matrix.getValues(this.o);
        return this.o[i];
    }

    public final void N() {
        this.m.reset();
        d0(this.u);
        P(D());
        A();
    }

    public void O(boolean z2) {
        this.f = z2;
    }

    public final void P(Matrix matrix) {
        this.h.setImageMatrix(matrix);
    }

    public void Q(float f) {
        c85.a(this.c, this.d, f);
        this.e = f;
    }

    public void R(float f) {
        c85.a(this.c, f, this.e);
        this.d = f;
    }

    public void S(float f) {
        c85.a(f, this.d, this.e);
        this.c = f;
    }

    public void T(View$OnClickListener view$OnClickListener) {
        this.p = view$OnClickListener;
    }

    public void U(GestureDetector$OnDoubleTapListener gestureDetector$OnDoubleTapListener) {
        this.i.setOnDoubleTapListener(gestureDetector$OnDoubleTapListener);
    }

    public void V(View$OnLongClickListener view$OnLongClickListener) {
        this.q = view$OnLongClickListener;
    }

    public void d0(float f) {
        this.m.postRotate(f % 360.0f);
        z();
    }

    public void e0(float f) {
        this.m.setRotate(f % 360.0f);
        z();
    }

    public void f0(float f) {
        h0(f, false);
    }

    public void g0(float f, float f2, float f3, boolean z2) {
        if (f < this.c || f > this.e) {
            xm5.a("Scale must be within the range of minScale and maxScale");
        } else if (z2) {
            this.h.post(new gt3$e(this, K(), f, f2, f3));
        } else {
            this.m.setScale(f, f, f2, f3);
            z();
        }
    }

    public void h0(float f, boolean z2) {
        g0(f, this.h.getRight() / 2, this.h.getBottom() / 2, z2);
    }

    public void i0(ImageView$ScaleType imageView$ScaleType) {
        if (!c85.d(imageView$ScaleType) || imageView$ScaleType == this.w) {
            return;
        }
        this.w = imageView$ScaleType;
        l0();
    }

    public void j0(int i) {
        this.b = i;
    }

    public void k0(boolean z2) {
        this.v = z2;
        l0();
    }

    public void l0() {
        if (this.v) {
            m0(this.h.getDrawable());
        } else {
            N();
        }
    }

    public final void m0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fG = G(this.h);
        float F = F(this.h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.k.reset();
        float f = intrinsicWidth;
        float f2 = fG / f;
        float f3 = intrinsicHeight;
        float f4 = F / f3;
        ImageView$ScaleType imageView$ScaleType = this.w;
        if (imageView$ScaleType == ImageView$ScaleType.CENTER) {
            this.k.postTranslate((fG - f) / 2.0f, (F - f3) / 2.0f);
        } else if (imageView$ScaleType == ImageView$ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.k.postScale(fMax, fMax);
            this.k.postTranslate((fG - (f * fMax)) / 2.0f, (F - (f3 * fMax)) / 2.0f);
        } else if (imageView$ScaleType == ImageView$ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.k.postScale(fMin, fMin);
            this.k.postTranslate((fG - (f * fMin)) / 2.0f, (F - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f3);
            RectF rectF2 = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, fG, F);
            if (((int) this.u) % 180 != 0) {
                rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f3, f);
            }
            int i = gt3$d.a[this.w.ordinal()];
            if (i == 1) {
                this.k.setRectToRect(rectF, rectF2, Matrix$ScaleToFit.CENTER);
            } else if (i == 2) {
                this.k.setRectToRect(rectF, rectF2, Matrix$ScaleToFit.START);
            } else if (i == 3) {
                this.k.setRectToRect(rectF, rectF2, Matrix$ScaleToFit.END);
            } else if (i == 4) {
                this.k.setRectToRect(rectF, rectF2, Matrix$ScaleToFit.FILL);
            }
        }
        N();
    }

    @Override // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m0(this.h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        nm0 nm0Var;
        GestureDetector gestureDetector;
        boolean zE;
        boolean zD;
        boolean z3;
        boolean z4;
        RectF rectFB;
        boolean z5 = false;
        if (!this.v || !c85.c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (K() < this.c) {
                    RectF rectFB2 = B();
                    if (rectFB2 != null) {
                        view.post(new gt3$e(this, K(), this.c, rectFB2.centerX(), rectFB2.centerY()));
                        z2 = true;
                    }
                } else if (K() > this.e && (rectFB = B()) != null) {
                    view.post(new gt3$e(this, K(), this.e, rectFB.centerX(), rectFB.centerY()));
                    z2 = true;
                }
            }
            nm0Var = this.j;
            if (nm0Var != null) {
                zE = nm0Var.e();
                zD = this.j.d();
                boolean zF = this.j.f(motionEvent);
                if (!zE || this.j.e()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!zD || this.j.d()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 && z4) {
                    z5 = true;
                }
                this.g = z5;
                z2 = zF;
            }
            gestureDetector = this.i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z2;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        y();
        z2 = false;
        nm0Var = this.j;
        if (nm0Var != null) {
            zE = nm0Var.e();
            zD = this.j.d();
            boolean zF2 = this.j.f(motionEvent);
            if (zE) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (zD) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.g = z5;
            z2 = zF2;
        }
        gestureDetector = this.i;
        if (gestureDetector == null) {
        }
        return z2;
    }

    public final void y() {
        gt3$f gt3_f = this.r;
        if (gt3_f != null) {
            gt3_f.a();
            this.r = null;
        }
    }

    public final void z() {
        if (A()) {
            P(D());
        }
    }

    public void W(zl3 zl3Var) {
    }

    public void X(bm3 bm3Var) {
    }

    public void Y(dm3 dm3Var) {
    }

    public void Z(hm3 hm3Var) {
    }

    public void a0(im3 im3Var) {
    }

    public void b0(om3 om3Var) {
    }

    public void c0(pm3 pm3Var) {
    }
}
