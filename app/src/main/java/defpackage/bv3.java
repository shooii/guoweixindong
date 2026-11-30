package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.View$OnLayoutChangeListener;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.animation.LinearInterpolator;
import androidx.media3.ui.b;
import androidx.media3.ui.c;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bv3 {
    public boolean B;
    public boolean C;
    public final c a;
    public final View b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final ViewGroup g;
    public final ViewGroup h;
    public final ViewGroup i;
    public final ViewGroup j;
    public final View k;
    public final View l;
    public final AnimatorSet m;
    public final AnimatorSet n;
    public final AnimatorSet o;
    public final AnimatorSet p;
    public final AnimatorSet q;
    public final ValueAnimator r;
    public final ValueAnimator s;
    public final Runnable t = new ou3(this);
    public final Runnable u = new uu3(this);
    public final Runnable v = new vu3(this);
    public final Runnable w = new wu3(this);
    public final Runnable x = new xu3(this);
    public final View$OnLayoutChangeListener y = new yu3(this);
    public boolean D = true;
    public int A = 0;
    public final List z = new ArrayList();

    public bv3(c cVar) {
        this.a = cVar;
        this.c = (ViewGroup) cVar.findViewById(q14.U);
        this.b = cVar.findViewById(q14.l);
        this.d = (ViewGroup) cVar.findViewById(q14.g);
        this.f = (ViewGroup) cVar.findViewById(q14.x);
        ViewGroup viewGroup = (ViewGroup) cVar.findViewById(q14.e);
        this.e = viewGroup;
        this.j = (ViewGroup) cVar.findViewById(q14.T);
        View viewFindViewById = cVar.findViewById(q14.H);
        this.k = viewFindViewById;
        this.g = (ViewGroup) cVar.findViewById(q14.d);
        this.h = (ViewGroup) cVar.findViewById(q14.o);
        this.i = (ViewGroup) cVar.findViewById(q14.p);
        View viewFindViewById2 = cVar.findViewById(q14.B);
        this.l = viewFindViewById2;
        View viewFindViewById3 = cVar.findViewById(q14.A);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new zu3(this));
            viewFindViewById3.setOnClickListener(new zu3(this));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new av3(this));
        valueAnimatorOfFloat.addListener(new bv3$a(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new pu3(this));
        valueAnimatorOfFloat2.addListener(new bv3$b(this));
        Resources resources = cVar.getResources();
        float dimension = resources.getDimension(q04.b) - resources.getDimension(q04.c);
        float dimension2 = resources.getDimension(q04.b);
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new bv3$c(this, cVar));
        animatorSet.play(valueAnimatorOfFloat).with(K(BitmapDescriptorFactory.HUE_RED, dimension, viewFindViewById)).with(K(BitmapDescriptorFactory.HUE_RED, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new bv3$d(this, cVar));
        animatorSet2.play(K(dimension, dimension2, viewFindViewById)).with(K(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.o = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new bv3$e(this, cVar));
        animatorSet3.play(valueAnimatorOfFloat).with(K(BitmapDescriptorFactory.HUE_RED, dimension2, viewFindViewById)).with(K(BitmapDescriptorFactory.HUE_RED, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.p = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new bv3$f(this));
        animatorSet4.play(valueAnimatorOfFloat2).with(K(dimension, BitmapDescriptorFactory.HUE_RED, viewFindViewById)).with(K(dimension, BitmapDescriptorFactory.HUE_RED, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.q = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new bv3$g(this));
        animatorSet5.play(valueAnimatorOfFloat2).with(K(dimension2, BitmapDescriptorFactory.HUE_RED, viewFindViewById)).with(K(dimension2, BitmapDescriptorFactory.HUE_RED, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.r = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new su3(this));
        valueAnimatorOfFloat3.addListener(new bv3$h(this));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        this.s = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new tu3(this));
        valueAnimatorOfFloat4.addListener(new bv3$i(this));
    }

    public static int A(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup$MarginLayoutParams)) {
            return height;
        }
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) layoutParams;
        return height + viewGroup$MarginLayoutParams.topMargin + viewGroup$MarginLayoutParams.bottomMargin;
    }

    public static int C(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup$MarginLayoutParams)) {
            return width;
        }
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) layoutParams;
        return width + viewGroup$MarginLayoutParams.leftMargin + viewGroup$MarginLayoutParams.rightMargin;
    }

    public static ObjectAnimator K(float f, float f2, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    public static /* synthetic */ void a(bv3 bv3Var, ValueAnimator valueAnimator) {
        bv3Var.getClass();
        bv3Var.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void b(bv3 bv3Var) {
        bv3Var.a0();
    }

    public static /* synthetic */ void c(bv3 bv3Var) {
        bv3Var.Z();
    }

    public static /* synthetic */ void d(bv3 bv3Var, ValueAnimator valueAnimator) {
        bv3Var.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = bv3Var.b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = bv3Var.c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = bv3Var.d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = bv3Var.f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void e(bv3 bv3Var) {
        bv3Var.I();
    }

    public static /* synthetic */ void f(bv3 bv3Var, ValueAnimator valueAnimator) {
        bv3Var.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = bv3Var.b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = bv3Var.c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = bv3Var.d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = bv3Var.f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void g(bv3 bv3Var) {
        bv3Var.H();
    }

    public static /* synthetic */ void h(bv3 bv3Var) {
        bv3Var.F();
    }

    public static /* synthetic */ void i(bv3 bv3Var) {
        bv3Var.P();
    }

    public static /* synthetic */ void j(bv3 bv3Var) {
        bv3Var.E();
    }

    public static /* synthetic */ void k(bv3 bv3Var, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        bv3Var.O(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public static /* synthetic */ void l(bv3 bv3Var, ValueAnimator valueAnimator) {
        bv3Var.getClass();
        bv3Var.z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void m(bv3 bv3Var, View view) {
        bv3Var.Q(view);
    }

    public static /* synthetic */ View n(bv3 bv3Var) {
        return bv3Var.k;
    }

    public static /* synthetic */ boolean o(bv3 bv3Var) {
        return bv3Var.B;
    }

    public static /* synthetic */ ViewGroup p(bv3 bv3Var) {
        return bv3Var.g;
    }

    public static /* synthetic */ View q(bv3 bv3Var) {
        return bv3Var.b;
    }

    public static /* synthetic */ ViewGroup r(bv3 bv3Var) {
        return bv3Var.c;
    }

    public static /* synthetic */ ViewGroup s(bv3 bv3Var) {
        return bv3Var.d;
    }

    public static /* synthetic */ ViewGroup t(bv3 bv3Var) {
        return bv3Var.f;
    }

    public static /* synthetic */ void u(bv3 bv3Var, int i) {
        bv3Var.W(i);
    }

    public static /* synthetic */ boolean v(bv3 bv3Var) {
        return bv3Var.C;
    }

    public static /* synthetic */ boolean w(bv3 bv3Var, boolean z) {
        bv3Var.C = z;
        return z;
    }

    public static /* synthetic */ Runnable x(bv3 bv3Var) {
        return bv3Var.t;
    }

    public static /* synthetic */ ViewGroup y(bv3 bv3Var) {
        return bv3Var.i;
    }

    public boolean B(View view) {
        return view != null && this.z.contains(view);
    }

    public void D() {
        int i = this.A;
        if (i == 3 || i == 2) {
            return;
        }
        S();
        if (!this.D) {
            F();
        } else if (this.A == 1) {
            I();
        } else {
            E();
        }
    }

    public final void E() {
        this.o.start();
    }

    public final void F() {
        W(2);
    }

    public void G() {
        int i = this.A;
        if (i == 3 || i == 2) {
            return;
        }
        S();
        F();
    }

    public final void H() {
        this.m.start();
        R(this.v, 2000L);
    }

    public final void I() {
        this.n.start();
    }

    public boolean J() {
        return this.A == 0 && this.a.n0();
    }

    public void L() {
        this.a.addOnLayoutChangeListener(this.y);
    }

    public void M() {
        this.a.removeOnLayoutChangeListener(this.y);
    }

    public void N(boolean z, int i, int i2, int i3, int i4) {
        View view = this.b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void O(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean zB0 = b0();
        if (this.B != zB0) {
            this.B = zB0;
            view.post(new qu3(this));
        }
        boolean z = i3 - i != i7 - i5;
        if (this.B || !z) {
            return;
        }
        view.post(new ru3(this));
    }

    public final void P() {
        int i;
        if (this.g == null || this.h == null) {
            return;
        }
        int width = (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        while (true) {
            if (this.h.getChildCount() <= 1) {
                break;
            }
            int childCount = this.h.getChildCount() - 2;
            View childAt = this.h.getChildAt(childCount);
            this.h.removeViewAt(childCount);
            this.g.addView(childAt, 0);
        }
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
        int iC = C(this.j);
        int childCount2 = this.g.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount2; i2++) {
            iC += C(this.g.getChildAt(i2));
        }
        if (iC <= width) {
            ViewGroup viewGroup = this.i;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.s.isStarted()) {
                return;
            }
            this.r.cancel();
            this.s.start();
            return;
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(0);
            iC += C(this.l);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = this.g.getChildAt(i3);
            iC -= C(childAt2);
            arrayList.add(childAt2);
            if (iC <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.g.removeViews(0, arrayList.size());
        for (i = 0; i < arrayList.size(); i++) {
            this.h.addView((View) arrayList.get(i), this.h.getChildCount() - 1);
        }
    }

    public final void Q(View view) {
        T();
        if (view.getId() == q14.B) {
            this.r.start();
        } else if (view.getId() == q14.A) {
            this.s.start();
        }
    }

    public final void R(Runnable runnable, long j) {
        if (j >= 0) {
            this.a.postDelayed(runnable, j);
        }
    }

    public void S() {
        this.a.removeCallbacks(this.x);
        this.a.removeCallbacks(this.u);
        this.a.removeCallbacks(this.w);
        this.a.removeCallbacks(this.v);
    }

    public void T() {
        if (this.A == 3) {
            return;
        }
        S();
        int showTimeoutMs = this.a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.D) {
                R(this.x, showTimeoutMs);
            } else if (this.A == 1) {
                R(this.v, 2000L);
            } else {
                R(this.w, showTimeoutMs);
            }
        }
    }

    public void U(boolean z) {
        this.D = z;
    }

    public void V(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setVisibility(8);
            this.z.remove(view);
            return;
        }
        if (this.B && X(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.z.add(view);
    }

    public final void W(int i) {
        int i2 = this.A;
        this.A = i;
        if (i == 2) {
            this.a.setVisibility(8);
        } else if (i2 == 2) {
            this.a.setVisibility(0);
        }
        if (i2 != i) {
            this.a.o0();
        }
    }

    public final boolean X(View view) {
        int id = view.getId();
        return id == q14.e || id == q14.w || id == q14.G || id == q14.z || id == q14.K || id == q14.L || id == q14.q || id == q14.r;
    }

    public void Y() {
        if (!this.a.n0()) {
            this.a.setVisibility(0);
            this.a.w0();
            this.a.t0();
        }
        Z();
    }

    public final void Z() {
        if (!this.D) {
            W(0);
            T();
            return;
        }
        int i = this.A;
        if (i == 1) {
            this.p.start();
        } else if (i == 2) {
            this.q.start();
        } else if (i == 3) {
            this.C = true;
        } else if (i == 4) {
            return;
        }
        T();
    }

    public final void a0() {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.B ? 0 : 4);
        }
        if (this.k != null) {
            int dimensionPixelSize = this.a.getResources().getDimensionPixelSize(q04.d);
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) this.k.getLayoutParams();
            if (viewGroup$MarginLayoutParams != null) {
                if (this.B) {
                    dimensionPixelSize = 0;
                }
                viewGroup$MarginLayoutParams.bottomMargin = dimensionPixelSize;
                this.k.setLayoutParams(viewGroup$MarginLayoutParams);
            }
            View view = this.k;
            if (view instanceof b) {
                b bVar = (b) view;
                if (this.B) {
                    bVar.i(true);
                } else {
                    int i = this.A;
                    if (i == 1) {
                        bVar.i(false);
                    } else if (i != 3) {
                        bVar.p();
                    }
                }
            }
        }
        for (View view2 : this.z) {
            view2.setVisibility((this.B && X(view2)) ? 4 : 0);
        }
    }

    public final boolean b0() {
        int width = (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        int height = (this.a.getHeight() - this.a.getPaddingBottom()) - this.a.getPaddingTop();
        int iC = C(this.d);
        ViewGroup viewGroup = this.d;
        int paddingLeft = iC - (viewGroup != null ? viewGroup.getPaddingLeft() + this.d.getPaddingRight() : 0);
        int iA = A(this.d);
        ViewGroup viewGroup2 = this.d;
        return width <= Math.max(paddingLeft, C(this.j) + C(this.l)) || height <= (iA - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.d.getPaddingBottom() : 0)) + (A(this.e) * 2);
    }

    public final void z(float f) {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            this.i.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f)));
        }
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f);
        }
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f);
        }
    }
}
