package com.google.android.material.tabs;

import android.R$attr;
import android.animation.Animator$AnimatorListener;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout$LayoutParams;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout$LayoutParams;
import defpackage.bp3;
import defpackage.i04;
import defpackage.jh1;
import defpackage.m24;
import defpackage.o24;
import defpackage.py4;
import defpackage.s04;
import defpackage.ss2;
import defpackage.tb5;
import defpackage.ts2;
import defpackage.us2;
import defpackage.w61;
import defpackage.xm5;
import defpackage.zz2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TabLayout extends HorizontalScrollView {
    public static final int S = m24.f;
    public static final rv3 T = new vv3(16);
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public a J;
    public final TimeInterpolator K;
    public TabLayout$b L;
    public final ArrayList M;
    public TabLayout$b N;
    public ValueAnimator O;
    public boolean P;
    public int Q;
    public final rv3 R;
    public int a;
    public final ArrayList b;
    public TabLayout$e c;
    public final TabLayout$d d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public int k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public Drawable o;
    public int p;
    public PorterDuff$Mode q;
    public float r;
    public float s;
    public float t;
    public final int u;
    public int v;
    public final int w;
    public final int x;
    public final int y;
    public int z;

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        int i2 = S;
        super(ws2.c(context, attributeSet, i, i2), attributeSet, i);
        this.a = -1;
        this.b = new ArrayList();
        this.k = -1;
        this.p = 0;
        this.v = Integer.MAX_VALUE;
        this.G = -1;
        this.M = new ArrayList();
        this.R = new tv3(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        TabLayout$d tabLayout$d = new TabLayout$d(this, context2);
        this.d = tabLayout$d;
        super.addView(tabLayout$d, 0, new FrameLayout$LayoutParams(-2, -1));
        TypedArray typedArrayI = py4.i(context2, attributeSet, o24.p1, i, i2, o24.O1);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            ts2 ts2Var = new ts2();
            ts2Var.O(ColorStateList.valueOf(colorDrawable.getColor()));
            ts2Var.E(context2);
            ts2Var.N(va5.t(this));
            va5.f0(this, ts2Var);
        }
        setSelectedTabIndicator(ss2.d(context2, typedArrayI, o24.v1));
        setSelectedTabIndicatorColor(typedArrayI.getColor(o24.y1, 0));
        tabLayout$d.i(typedArrayI.getDimensionPixelSize(o24.B1, -1));
        setSelectedTabIndicatorGravity(typedArrayI.getInt(o24.A1, 0));
        setTabIndicatorAnimationMode(typedArrayI.getInt(o24.x1, 0));
        setTabIndicatorFullWidth(typedArrayI.getBoolean(o24.z1, true));
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(o24.G1, 0);
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.e = dimensionPixelSize;
        this.e = typedArrayI.getDimensionPixelSize(o24.J1, dimensionPixelSize);
        this.f = typedArrayI.getDimensionPixelSize(o24.K1, this.f);
        this.g = typedArrayI.getDimensionPixelSize(o24.I1, this.g);
        this.h = typedArrayI.getDimensionPixelSize(o24.H1, this.h);
        if (py4.g(context2)) {
            this.i = i04.C;
        } else {
            this.i = i04.A;
        }
        int resourceId = typedArrayI.getResourceId(o24.O1, m24.b);
        this.j = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a34.x2);
        try {
            this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(a34.y2, 0);
            this.l = ss2.b(context2, typedArrayObtainStyledAttributes, a34.B2);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayI.hasValue(o24.M1)) {
                this.k = typedArrayI.getResourceId(o24.M1, resourceId);
            }
            int i3 = this.k;
            if (i3 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i3, a34.x2);
                try {
                    this.s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(a34.y2, (int) this.r);
                    ColorStateList colorStateListB = ss2.b(context2, typedArrayObtainStyledAttributes2, a34.B2);
                    if (colorStateListB != null) {
                        this.l = s(this.l.getDefaultColor(), colorStateListB.getColorForState(new int[]{R$attr.state_selected}, colorStateListB.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayI.hasValue(o24.P1)) {
                this.l = ss2.b(context2, typedArrayI, o24.P1);
            }
            if (typedArrayI.hasValue(o24.N1)) {
                this.l = s(this.l.getDefaultColor(), typedArrayI.getColor(o24.N1, 0));
            }
            this.m = ss2.b(context2, typedArrayI, o24.t1);
            this.q = lc5.d(typedArrayI.getInt(o24.u1, -1), (PorterDuff$Mode) null);
            this.n = ss2.b(context2, typedArrayI, o24.L1);
            this.B = typedArrayI.getInt(o24.w1, zz2.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            this.K = y13.f(context2, i04.v, ga.b);
            this.w = typedArrayI.getDimensionPixelSize(o24.E1, -1);
            this.x = typedArrayI.getDimensionPixelSize(o24.D1, -1);
            this.u = typedArrayI.getResourceId(o24.q1, 0);
            this.z = typedArrayI.getDimensionPixelSize(o24.r1, 0);
            this.D = typedArrayI.getInt(o24.F1, 1);
            this.A = typedArrayI.getInt(o24.s1, 0);
            this.E = typedArrayI.getBoolean(o24.C1, false);
            this.I = typedArrayI.getBoolean(o24.Q1, false);
            typedArrayI.recycle();
            Resources resources = getResources();
            this.t = resources.getDimensionPixelSize(s04.b);
            this.y = resources.getDimensionPixelSize(s04.a);
            p();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static /* synthetic */ int a(TabLayout tabLayout) {
        return tabLayout.i;
    }

    public static /* synthetic */ int b(TabLayout tabLayout) {
        return tabLayout.k;
    }

    public static /* synthetic */ int c(TabLayout tabLayout) {
        return tabLayout.j;
    }

    public static /* synthetic */ int d(TabLayout tabLayout) {
        return tabLayout.Q;
    }

    public static /* synthetic */ a e(TabLayout tabLayout) {
        return tabLayout.J;
    }

    public static /* synthetic */ TimeInterpolator f(TabLayout tabLayout) {
        return tabLayout.K;
    }

    private int getDefaultHeight() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            TabLayout$e tabLayout$e = (TabLayout$e) this.b.get(i);
            if (tabLayout$e != null && tabLayout$e.f() != null && !TextUtils.isEmpty(tabLayout$e.i())) {
                return !this.E ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.w;
        if (i != -1) {
            return i;
        }
        int i2 = this.D;
        if (i2 == 0 || i2 == 2) {
            return this.y;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    public static ColorStateList s(int i, int i2) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private void setSelectedTabView(int i) {
        int childCount = this.d.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.d.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof TabLayout$f) {
                        ((TabLayout$f) childAt).u();
                    }
                }
                i2++;
            }
        }
    }

    public TabLayout$e A(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (TabLayout$e) this.b.get(i);
    }

    public final boolean B() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    public boolean C() {
        return this.F;
    }

    public TabLayout$e D() {
        TabLayout$e tabLayout$eU = u();
        tabLayout$eU.h = this;
        tabLayout$eU.i = v(tabLayout$eU);
        if (TabLayout$e.a(tabLayout$eU) != -1) {
            tabLayout$eU.i.setId(TabLayout$e.a(tabLayout$eU));
        }
        return tabLayout$eU;
    }

    public void E() {
        G();
    }

    public boolean F(TabLayout$e tabLayout$e) {
        return T.a(tabLayout$e);
    }

    public void G() {
        for (int childCount = this.d.getChildCount() - 1; childCount >= 0; childCount--) {
            I(childCount);
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            TabLayout$e tabLayout$e = (TabLayout$e) it.next();
            it.remove();
            tabLayout$e.k();
            F(tabLayout$e);
        }
        this.c = null;
    }

    public void H(TabLayout$b tabLayout$b) {
        this.M.remove(tabLayout$b);
    }

    public final void I(int i) {
        TabLayout$f tabLayout$f = (TabLayout$f) this.d.getChildAt(i);
        this.d.removeViewAt(i);
        if (tabLayout$f != null) {
            tabLayout$f.m();
            this.R.a(tabLayout$f);
        }
        requestLayout();
    }

    public void J(TabLayout$e tabLayout$e) {
        K(tabLayout$e, true);
    }

    public void K(TabLayout$e tabLayout$e, boolean z) {
        TabLayout$e tabLayout$e2 = this.c;
        if (tabLayout$e2 == tabLayout$e) {
            if (tabLayout$e2 != null) {
                w(tabLayout$e);
                n(tabLayout$e.g());
                return;
            }
            return;
        }
        int iG = tabLayout$e != null ? tabLayout$e.g() : -1;
        if (z) {
            if ((tabLayout$e2 == null || tabLayout$e2.g() == -1) && iG != -1) {
                M(iG, 0.0f, true);
            } else {
                n(iG);
            }
            if (iG != -1) {
                setSelectedTabView(iG);
            }
        }
        this.c = tabLayout$e;
        if (tabLayout$e2 != null && tabLayout$e2.h != null) {
            y(tabLayout$e2);
        }
        if (tabLayout$e != null) {
            x(tabLayout$e);
        }
    }

    public void L(bp3 bp3Var, boolean z) {
        E();
    }

    public void M(int i, float f, boolean z) {
        N(i, f, z, true);
    }

    public void N(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound < 0 || iRound >= this.d.getChildCount()) {
            return;
        }
        if (z2) {
            this.d.h(i, f);
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.O.cancel();
        }
        scrollTo(i < 0 ? 0 : q(i, f), 0);
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    public void O(tb5 tb5Var, boolean z) {
        P(tb5Var, z, false);
    }

    public final void P(tb5 tb5Var, boolean z, boolean z2) {
        TabLayout$b tabLayout$b = this.N;
        if (tabLayout$b != null) {
            H(tabLayout$b);
            this.N = null;
        }
        L(null, false);
        this.P = z2;
    }

    public final void Q() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            ((TabLayout$e) this.b.get(i)).o();
        }
    }

    public final void R(LinearLayout$LayoutParams linearLayout$LayoutParams) {
        if (this.D == 1 && this.A == 0) {
            linearLayout$LayoutParams.width = 0;
            linearLayout$LayoutParams.weight = 1.0f;
        } else {
            linearLayout$LayoutParams.width = -2;
            linearLayout$LayoutParams.weight = 0.0f;
        }
    }

    public void S(boolean z) {
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            R((LinearLayout$LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    public void T(int i) {
        this.Q = i;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m(view);
    }

    public void g(TabLayout$b tabLayout$b) {
        if (this.M.contains(tabLayout$b)) {
            return;
        }
        this.M.add(tabLayout$b);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateLayoutParams(attributeSet);
    }

    public int getSelectedTabPosition() {
        TabLayout$e tabLayout$e = this.c;
        if (tabLayout$e != null) {
            return tabLayout$e.g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.A;
    }

    public ColorStateList getTabIconTint() {
        return this.m;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.C;
    }

    public int getTabMaxWidth() {
        return this.v;
    }

    public int getTabMode() {
        return this.D;
    }

    public ColorStateList getTabRippleColor() {
        return this.n;
    }

    public Drawable getTabSelectedIndicator() {
        return this.o;
    }

    public ColorStateList getTabTextColors() {
        return this.l;
    }

    public void h(TabLayout$c tabLayout$c) {
        g(tabLayout$c);
    }

    public void i(TabLayout$e tabLayout$e) {
        k(tabLayout$e, this.b.isEmpty());
    }

    public void j(TabLayout$e tabLayout$e, int i, boolean z) {
        if (tabLayout$e.h != this) {
            xm5.a("Tab belongs to a different TabLayout.");
            return;
        }
        r(tabLayout$e, i);
        l(tabLayout$e);
        if (z) {
            tabLayout$e.l();
        }
    }

    public void k(TabLayout$e tabLayout$e, boolean z) {
        j(tabLayout$e, this.b.size(), z);
    }

    public final void l(TabLayout$e tabLayout$e) {
        TabLayout$f tabLayout$f = tabLayout$e.i;
        tabLayout$f.setSelected(false);
        tabLayout$f.setActivated(false);
        this.d.addView(tabLayout$f, tabLayout$e.g(), t());
    }

    public final void m(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void n(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !va5.O(this) || this.d.d()) {
            M(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iQ = q(i, 0.0f);
        if (scrollX != iQ) {
            z();
            this.O.setIntValues(scrollX, iQ);
            this.O.start();
        }
        this.d.c(i, this.B);
    }

    public final void o(int i) {
        if (i == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i == 1) {
            this.d.setGravity(1);
            return;
        } else if (i != 2) {
            return;
        }
        this.d.setGravity(8388611);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        us2.e(this);
        getParent();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P) {
            setupWithViewPager(null);
            this.P = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof TabLayout$f) {
                TabLayout$f.c((TabLayout$f) childAt, canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f2.b0(accessibilityNodeInfo).S(f2$e.a(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return B() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iRound = Math.round(lc5.a(getContext(), getDefaultHeight()));
        int mode = View$MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View$MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View$MeasureSpec.getSize(i2) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View$MeasureSpec.getSize(i);
        if (View$MeasureSpec.getMode(i) != 0) {
            int iA = this.x;
            if (iA <= 0) {
                iA = (int) (size - lc5.a(getContext(), 56));
            }
            this.v = iA;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.D;
            if (i3 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View$MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || B()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void p() {
        int i = this.D;
        va5.p0(this.d, (i == 0 || i == 2) ? Math.max(0, this.z - this.e) : 0, 0, 0, 0);
        int i2 = this.D;
        if (i2 == 0) {
            o(this.A);
        } else if (i2 == 1 || i2 == 2) {
            if (this.A == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.d.setGravity(1);
        }
        S(true);
    }

    public final int q(int i, float f) {
        View childAt;
        int i2 = this.D;
        if ((i2 != 0 && i2 != 2) || (childAt = this.d.getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < this.d.getChildCount() ? this.d.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        return va5.x(this) == 0 ? left + i4 : left - i4;
    }

    public final void r(TabLayout$e tabLayout$e, int i) {
        tabLayout$e.n(i);
        this.b.add(i, tabLayout$e);
        int size = this.b.size();
        int i2 = -1;
        for (int i3 = i + 1; i3 < size; i3++) {
            if (((TabLayout$e) this.b.get(i3)).g() == this.a) {
                i2 = i3;
            }
            ((TabLayout$e) this.b.get(i3)).n(i3);
        }
        this.a = i2;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        us2.d(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.E != z) {
            this.E = z;
            for (int i = 0; i < this.d.getChildCount(); i++) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof TabLayout$f) {
                    ((TabLayout$f) childAt).t();
                }
            }
            p();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(TabLayout$b tabLayout$b) {
        TabLayout$b tabLayout$b2 = this.L;
        if (tabLayout$b2 != null) {
            H(tabLayout$b2);
        }
        this.L = tabLayout$b;
        if (tabLayout$b != null) {
            g(tabLayout$b);
        }
    }

    public void setScrollAnimatorListener(Animator$AnimatorListener animator$AnimatorListener) {
        z();
        this.O.addListener(animator$AnimatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = n31.p(drawable).mutate();
        this.o = drawableMutate;
        t31.g(drawableMutate, this.p);
        int intrinsicHeight = this.G;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.o.getIntrinsicHeight();
        }
        this.d.i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.p = i;
        t31.g(this.o, i);
        S(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.C != i) {
            this.C = i;
            va5.U(this.d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.G = i;
        this.d.i(i);
    }

    public void setTabGravity(int i) {
        if (this.A != i) {
            this.A = i;
            p();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            Q();
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(ic.a(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.H = i;
        if (i == 0) {
            this.J = new a();
            return;
        }
        if (i == 1) {
            this.J = new w61();
        } else {
            if (i == 2) {
                this.J = new jh1();
                return;
            }
            throw new IllegalArgumentException(i + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.F = z;
        TabLayout$d.a(this.d);
        va5.U(this.d);
    }

    public void setTabMode(int i) {
        if (i != this.D) {
            this.D = i;
            p();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            for (int i = 0; i < this.d.getChildCount(); i++) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof TabLayout$f) {
                    TabLayout$f.b((TabLayout$f) childAt, getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(ic.a(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            Q();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(bp3 bp3Var) {
        L(bp3Var, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.I != z) {
            this.I = z;
            for (int i = 0; i < this.d.getChildCount(); i++) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof TabLayout$f) {
                    TabLayout$f.b((TabLayout$f) childAt, getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(tb5 tb5Var) {
        O(tb5Var, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public final LinearLayout$LayoutParams t() {
        LinearLayout$LayoutParams linearLayout$LayoutParams = new LinearLayout$LayoutParams(-2, -1);
        R(linearLayout$LayoutParams);
        return linearLayout$LayoutParams;
    }

    public TabLayout$e u() {
        TabLayout$e tabLayout$e = (TabLayout$e) T.acquire();
        return tabLayout$e == null ? new TabLayout$e() : tabLayout$e;
    }

    public final TabLayout$f v(TabLayout$e tabLayout$e) {
        rv3 rv3Var = this.R;
        TabLayout$f tabLayout$f = rv3Var != null ? (TabLayout$f) rv3Var.acquire() : null;
        if (tabLayout$f == null) {
            tabLayout$f = new TabLayout$f(this, getContext());
        }
        tabLayout$f.setTab(tabLayout$e);
        tabLayout$f.setFocusable(true);
        tabLayout$f.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(TabLayout$e.c(tabLayout$e))) {
            tabLayout$f.setContentDescription(TabLayout$e.d(tabLayout$e));
            return tabLayout$f;
        }
        tabLayout$f.setContentDescription(TabLayout$e.c(tabLayout$e));
        return tabLayout$f;
    }

    public final void w(TabLayout$e tabLayout$e) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            ((TabLayout$b) this.M.get(size)).c(tabLayout$e);
        }
    }

    public final void x(TabLayout$e tabLayout$e) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            ((TabLayout$b) this.M.get(size)).a(tabLayout$e);
        }
    }

    public final void y(TabLayout$e tabLayout$e) {
        for (int size = this.M.size() - 1; size >= 0; size--) {
            ((TabLayout$b) this.M.get(size)).b(tabLayout$e);
        }
    }

    public final void z() {
        if (this.O == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.O = valueAnimator;
            valueAnimator.setInterpolator(this.K);
            this.O.setDuration(this.B);
            this.O.addUpdateListener(new TabLayout$a(this));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        m(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        m(view);
    }

    @Deprecated
    public void setOnTabSelectedListener(TabLayout$c tabLayout$c) {
        setOnTabSelectedListener((TabLayout$b) tabLayout$c);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(ic.b(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i04.z);
    }

    public TabLayout(Context context) {
        this(context, null);
    }
}
