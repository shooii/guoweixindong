package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint$Align;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tm extends Drawable implements jx4$b {
    public static final int n = m24.h;
    public static final int o = i04.c;
    public final WeakReference a;
    public final ts2 b;
    public final jx4 c;
    public final Rect d;
    public final um e;
    public float f;
    public float g;
    public int h;
    public float i;
    public float j;
    public float k;
    public WeakReference l;
    public WeakReference m;

    public tm(Context context, int i, int i2, int i3, um$a um_a) {
        this.a = new WeakReference(context);
        py4.c(context);
        this.d = new Rect();
        this.b = new ts2();
        jx4 jx4Var = new jx4(this);
        this.c = jx4Var;
        jx4Var.e().setTextAlign(Paint$Align.CENTER);
        v(m24.c);
        this.e = new um(context, i, i2, i3, um_a);
        t();
    }

    public static tm c(Context context) {
        return new tm(context, 0, o, n, null);
    }

    public static void x(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    public final void A() {
        this.h = ((int) Math.pow(10.0d, ((double) h()) - 1.0d)) - 1;
    }

    @Override // defpackage.jx4$b
    public void a() {
        invalidateSelf();
    }

    public final void b(Context context, Rect rect, View view) {
        int iK = k();
        int iF = this.e.f();
        if (iF == 8388691 || iF == 8388693) {
            this.g = rect.bottom - iK;
        } else {
            this.g = rect.top + iK;
        }
        if (i() <= 9) {
            boolean zL = l();
            um umVar = this.e;
            float f = !zL ? umVar.c : umVar.d;
            this.i = f;
            this.k = f;
            this.j = f;
        } else {
            float f2 = this.e.d;
            this.i = f2;
            this.k = f2;
            this.j = (this.c.f(e()) / 2.0f) + this.e.e;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(l() ? s04.j : s04.g);
        int iJ = j();
        int iF2 = this.e.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            this.f = va5.x(view) == 0 ? (rect.left - this.j) + dimensionPixelSize + iJ : ((rect.right + this.j) - dimensionPixelSize) - iJ;
        } else {
            this.f = va5.x(view) == 0 ? ((rect.right + this.j) - dimensionPixelSize) - iJ : (rect.left - this.j) + dimensionPixelSize + iJ;
        }
    }

    public final void d(Canvas canvas) {
        Rect rect = new Rect();
        String strE = e();
        this.c.e().getTextBounds(strE, 0, strE.length(), rect);
        canvas.drawText(strE, this.f, this.g + (rect.height() / 2), this.c.e());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (l()) {
            d(canvas);
        }
    }

    public final String e() {
        if (i() <= this.h) {
            return NumberFormat.getInstance(this.e.o()).format(i());
        }
        Context context = (Context) this.a.get();
        return context == null ? "" : String.format(this.e.o(), context.getString(h24.h), Integer.valueOf(this.h), "+");
    }

    public CharSequence f() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        boolean zL = l();
        um umVar = this.e;
        if (!zL) {
            return umVar.i();
        }
        if (umVar.j() == 0 || (context = (Context) this.a.get()) == null) {
            return null;
        }
        return i() <= this.h ? context.getResources().getQuantityString(this.e.j(), i(), Integer.valueOf(i())) : context.getString(this.e.h(), Integer.valueOf(this.h));
    }

    public FrameLayout g() {
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int h() {
        return this.e.m();
    }

    public int i() {
        if (l()) {
            return this.e.n();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public final int j() {
        boolean zL = l();
        um umVar = this.e;
        return (zL ? umVar.k() : umVar.l()) + this.e.b();
    }

    public final int k() {
        boolean zL = l();
        um umVar = this.e;
        return (zL ? umVar.p() : umVar.q()) + this.e.c();
    }

    public boolean l() {
        return this.e.r();
    }

    public final void m() {
        this.c.e().setAlpha(getAlpha());
        invalidateSelf();
    }

    public final void n() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.e.e());
        if (this.b.s() != colorStateListValueOf) {
            this.b.O(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public final void o() {
        WeakReference weakReference = this.l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.l.get();
        WeakReference weakReference2 = this.m;
        y(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.jx4$b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final void p() {
        this.c.e().setColor(this.e.g());
        invalidateSelf();
    }

    public final void q() {
        A();
        this.c.i(true);
        z();
        invalidateSelf();
    }

    public final void r() {
        this.c.i(true);
        z();
        invalidateSelf();
    }

    public final void s() {
        boolean zS = this.e.s();
        setVisible(zS, false);
        if (!vm.a || g() == null || zS) {
            return;
        }
        ((ViewGroup) g().getParent()).invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.e.u(i);
        m();
    }

    public final void t() {
        q();
        r();
        m();
        n();
        p();
        o();
        z();
        s();
    }

    public final void u(gx4 gx4Var) {
        Context context;
        if (this.c.d() == gx4Var || (context = (Context) this.a.get()) == null) {
            return;
        }
        this.c.h(gx4Var, context);
        z();
    }

    public final void v(int i) {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        u(new gx4(context, i));
    }

    public final void w(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != f14.c) {
            WeakReference weakReference = this.m;
            if (weakReference == null || weakReference.get() != viewGroup) {
                x(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(f14.c);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout$LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.m = new WeakReference(frameLayout);
                frameLayout.post(new tm$a(this, view, frameLayout));
            }
        }
    }

    public void y(View view, FrameLayout frameLayout) {
        this.l = new WeakReference(view);
        boolean z = vm.a;
        if (z && frameLayout == null) {
            w(view);
        } else {
            this.m = new WeakReference(frameLayout);
        }
        if (!z) {
            x(view);
        }
        z();
        invalidateSelf();
    }

    public final void z() {
        Context context = (Context) this.a.get();
        WeakReference weakReference = this.l;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.m;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null || vm.a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        vm.d(this.d, this.f, this.g, this.j, this.k);
        this.b.M(this.i);
        if (rect.equals(this.d)) {
            return;
        }
        this.b.setBounds(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
