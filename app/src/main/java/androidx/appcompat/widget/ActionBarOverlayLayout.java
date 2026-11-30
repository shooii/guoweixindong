package androidx.appcompat.widget;

import android.R$attr;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.ViewPropertyAnimator;
import android.view.Window$Callback;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.i$a;
import defpackage.a43;
import defpackage.b43;
import defpackage.gh5;
import defpackage.gh5$b;
import defpackage.i14;
import defpackage.k04;
import defpackage.op0;
import defpackage.pp0;
import defpackage.s92;
import defpackage.va5;
import defpackage.z33;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements op0, z33, a43 {
    public static final int[] F = {k04.b, R$attr.windowContentOverlay};
    public ViewPropertyAnimator A;
    public final AnimatorListenerAdapter B;
    public final Runnable C;
    public final Runnable D;
    public final b43 E;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public pp0 e;
    public Drawable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public final Rect r;
    public final Rect s;
    public final Rect t;
    public gh5 u;
    public gh5 v;
    public gh5 w;
    public gh5 x;
    public ActionBarOverlayLayout$d y;
    public OverScroller z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        this.s = new Rect();
        this.t = new Rect();
        gh5 gh5Var = gh5.b;
        this.u = gh5Var;
        this.v = gh5Var;
        this.w = gh5Var;
        this.x = gh5Var;
        this.B = new ActionBarOverlayLayout$a(this);
        this.C = new ActionBarOverlayLayout$b(this);
        this.D = new ActionBarOverlayLayout$c(this);
        v(context);
        this.E = new b43(this);
    }

    public final void A() {
        u();
        this.C.run();
    }

    public final boolean B(float f) {
        this.z.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.z.getFinalY() > this.d.getHeight();
    }

    @Override // defpackage.op0
    public boolean a() {
        z();
        return this.e.a();
    }

    @Override // defpackage.op0
    public boolean b() {
        z();
        return this.e.b();
    }

    @Override // defpackage.op0
    public boolean c() {
        z();
        return this.e.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof ActionBarOverlayLayout$e;
    }

    @Override // defpackage.op0
    public void d(Menu menu, i$a i_a) {
        z();
        this.e.d(menu, i_a);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f == null || this.g) {
            return;
        }
        int bottom = this.d.getVisibility() == 0 ? (int) (this.d.getBottom() + this.d.getTranslationY() + 0.5f) : 0;
        this.f.setBounds(0, bottom, getWidth(), this.f.getIntrinsicHeight() + bottom);
        this.f.draw(canvas);
    }

    @Override // defpackage.op0
    public boolean e() {
        z();
        return this.e.e();
    }

    @Override // defpackage.op0
    public void f() {
        z();
        this.e.f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.op0
    public boolean g() {
        z();
        return this.e.g();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateDefaultLayoutParams() {
        return r();
    }

    @Override // android.view.ViewGroup
    public ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return new ActionBarOverlayLayout$e(viewGroup$LayoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        z();
        return this.e.getTitle();
    }

    @Override // defpackage.op0
    public void h(int i) {
        z();
        if (i == 2) {
            this.e.m();
        } else if (i == 5) {
            this.e.t();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // defpackage.z33
    public void i(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.z33
    public void j(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.z33
    public void k(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // defpackage.op0
    public void l() {
        z();
        this.e.o();
    }

    @Override // defpackage.a43
    public void m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        n(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.z33
    public void n(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.z33
    public boolean o(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        gh5 gh5VarU = gh5.u(windowInsets, this);
        boolean zQ = q(this.d, new Rect(gh5VarU.i(), gh5VarU.k(), gh5VarU.j(), gh5VarU.h()), true, true, false, true);
        va5.f(this, gh5VarU, this.n);
        Rect rect = this.n;
        gh5 gh5VarL = gh5VarU.l(rect.left, rect.top, rect.right, rect.bottom);
        this.u = gh5VarL;
        boolean z = true;
        if (!this.v.equals(gh5VarL)) {
            this.v = this.u;
            zQ = true;
        }
        if (this.o.equals(this.n)) {
            z = zQ;
        } else {
            this.o.set(this.n);
        }
        if (z) {
            requestLayout();
        }
        return gh5VarU.a().c().b().s();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        va5.a0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ActionBarOverlayLayout$e actionBarOverlayLayout$e = (ActionBarOverlayLayout$e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).leftMargin + paddingLeft;
                int i7 = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        z();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        ActionBarOverlayLayout$e actionBarOverlayLayout$e = (ActionBarOverlayLayout$e) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).leftMargin + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).topMargin + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        boolean z = (va5.H(this) & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.i && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        this.p.set(this.n);
        gh5 gh5Var = this.u;
        this.w = gh5Var;
        if (this.h || z) {
            this.w = new gh5$b(this.w).c(s92.b(gh5Var.i(), this.w.k() + measuredHeight, this.w.j(), this.w.h())).a();
        } else {
            Rect rect = this.p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.w = gh5Var.l(0, measuredHeight, 0, 0);
        }
        q(this.c, this.p, true, true, true, true);
        if (!this.x.equals(this.w)) {
            gh5 gh5Var2 = this.w;
            this.x = gh5Var2;
            va5.g(this.c, gh5Var2);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        ActionBarOverlayLayout$e actionBarOverlayLayout$e2 = (ActionBarOverlayLayout$e) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e2).leftMargin + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e2).topMargin + ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.j || !z) {
            return false;
        }
        if (B(f2)) {
            p();
        } else {
            A();
        }
        this.k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.l + i2;
        this.l = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.E.b(view, view2, i);
        this.l = getActionBarHideOffset();
        u();
        ActionBarOverlayLayout$d actionBarOverlayLayout$d = this.y;
        if (actionBarOverlayLayout$d != null) {
            actionBarOverlayLayout$d.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.j && !this.k) {
            if (this.l <= this.d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        ActionBarOverlayLayout$d actionBarOverlayLayout$d = this.y;
        if (actionBarOverlayLayout$d != null) {
            actionBarOverlayLayout$d.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        z();
        int i2 = this.m ^ i;
        this.m = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        ActionBarOverlayLayout$d actionBarOverlayLayout$d = this.y;
        if (actionBarOverlayLayout$d != null) {
            actionBarOverlayLayout$d.c(!z2);
            if (z || !z2) {
                this.y.a();
            } else {
                this.y.d();
            }
        }
        if ((i2 & 256) == 0 || this.y == null) {
            return;
        }
        va5.a0(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        ActionBarOverlayLayout$d actionBarOverlayLayout$d = this.y;
        if (actionBarOverlayLayout$d != null) {
            actionBarOverlayLayout$d.onWindowVisibilityChanged(i);
        }
    }

    public final void p() {
        u();
        this.D.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final boolean q(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        ActionBarOverlayLayout$e actionBarOverlayLayout$e = (ActionBarOverlayLayout$e) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).leftMargin = i2;
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (z2) {
            int i3 = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).topMargin;
            int i4 = rect.top;
            if (i3 != i4) {
                ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).topMargin = i4;
                z5 = true;
            }
        }
        if (z4) {
            int i5 = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).rightMargin;
            int i6 = rect.right;
            if (i5 != i6) {
                ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).rightMargin = i6;
                z5 = true;
            }
        }
        if (z3) {
            int i7 = ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup$MarginLayoutParams) actionBarOverlayLayout$e).bottomMargin = i8;
                return true;
            }
        }
        return z5;
    }

    public ActionBarOverlayLayout$e r() {
        return new ActionBarOverlayLayout$e(-1, -1);
    }

    public ActionBarOverlayLayout$e s(AttributeSet attributeSet) {
        return new ActionBarOverlayLayout$e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i) {
        u();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(ActionBarOverlayLayout$d actionBarOverlayLayout$d) {
        this.y = actionBarOverlayLayout$d;
        if (getWindowToken() != null) {
            this.y.onWindowVisibilityChanged(this.b);
            int i = this.m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                va5.a0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.i = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.j) {
            this.j = z;
            if (z) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        z();
        this.e.setIcon(i);
    }

    public void setLogo(int i) {
        z();
        this.e.q(i);
    }

    public void setOverlayMode(boolean z) {
        this.h = z;
        this.g = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    @Override // defpackage.op0
    public void setWindowCallback(Window$Callback window$Callback) {
        z();
        this.e.setWindowCallback(window$Callback);
    }

    @Override // defpackage.op0
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final pp0 t(View view) {
        if (view instanceof pp0) {
            return (pp0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        uk5.a("Can't make a decor toolbar out of ".concat(view.getClass().getSimpleName()));
        return null;
    }

    public void u() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void v(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.g = context.getApplicationInfo().targetSdkVersion < 19;
        this.z = new OverScroller(context);
    }

    public boolean w() {
        return this.h;
    }

    public final void x() {
        u();
        postDelayed(this.D, 600L);
    }

    public final void y() {
        u();
        postDelayed(this.C, 600L);
    }

    public void z() {
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(i14.b);
            this.d = (ActionBarContainer) findViewById(i14.c);
            this.e = t(findViewById(i14.a));
        }
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return s(attributeSet);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }
}
