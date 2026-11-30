package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import defpackage.b62;
import defpackage.f2;
import defpackage.f2$e;
import defpackage.va5;
import defpackage.y24;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$p {
    public b a;
    public RecyclerView b;
    public final p$b c;
    public final p$b d;
    public p e;
    public p f;
    public RecyclerView$a0 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;

    public RecyclerView$p() {
        RecyclerView$p$a recyclerView$p$a = new RecyclerView$p$a(this);
        this.c = recyclerView$p$a;
        RecyclerView$p$b recyclerView$p$b = new RecyclerView$p$b(this);
        this.d = recyclerView$p$b;
        this.e = new p(recyclerView$p$a);
        this.f = new p(recyclerView$p$b);
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int K(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View$MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static RecyclerView$p$d i0(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView$p$d recyclerView$p$d = new RecyclerView$p$d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y24.a, i, i2);
        recyclerView$p$d.a = typedArrayObtainStyledAttributes.getInt(y24.b, 1);
        recyclerView$p$d.b = typedArrayObtainStyledAttributes.getInt(y24.l, 1);
        recyclerView$p$d.c = typedArrayObtainStyledAttributes.getBoolean(y24.k, false);
        recyclerView$p$d.d = typedArrayObtainStyledAttributes.getBoolean(y24.m, false);
        typedArrayObtainStyledAttributes.recycle();
        return recyclerView$p$d;
    }

    public static int n(int i, int i2, int i3) {
        int mode = View$MeasureSpec.getMode(i);
        int size = View$MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    public static boolean w0(int i, int i2, int i3) {
        int mode = View$MeasureSpec.getMode(i2);
        int size = View$MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public void A(RecyclerView recyclerView, RecyclerView$w recyclerView$w) {
        this.i = false;
        I0(recyclerView, recyclerView$w);
    }

    public void A0(View view, int i, int i2) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        Rect rectN0 = this.b.n0(view);
        int i3 = i + rectN0.left + rectN0.right;
        int i4 = i2 + rectN0.top + rectN0.bottom;
        int iK = K(o0(), p0(), e0() + f0() + ((ViewGroup$MarginLayoutParams) recyclerView$q).leftMargin + ((ViewGroup$MarginLayoutParams) recyclerView$q).rightMargin + i3, ((ViewGroup$MarginLayoutParams) recyclerView$q).width, k());
        int iK2 = K(W(), X(), g0() + d0() + ((ViewGroup$MarginLayoutParams) recyclerView$q).topMargin + ((ViewGroup$MarginLayoutParams) recyclerView$q).bottomMargin + i4, ((ViewGroup$MarginLayoutParams) recyclerView$q).height, l());
        if (F1(view, iK, iK2, recyclerView$q)) {
            view.measure(iK, iK2);
        }
    }

    public void A1(int i, int i2) {
        this.q = View$MeasureSpec.getSize(i);
        int mode = View$MeasureSpec.getMode(i);
        this.o = mode;
        if (mode == 0 && !RecyclerView.G0) {
            this.q = 0;
        }
        this.r = View$MeasureSpec.getSize(i2);
        int mode2 = View$MeasureSpec.getMode(i2);
        this.p = mode2;
        if (mode2 != 0 || RecyclerView.G0) {
            return;
        }
        this.r = 0;
    }

    public View B(View view) {
        View viewU;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (viewU = recyclerView.U(view)) == null || this.a.n(viewU)) {
            return null;
        }
        return viewU;
    }

    public void B0(int i, int i2) {
        View viewI = I(i);
        if (viewI != null) {
            x(i);
            h(viewI, i2);
        } else {
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.b.toString());
        }
    }

    public void B1(int i, int i2) {
        RecyclerView.e(this.b, i, i2);
    }

    public View C(int i) {
        int iJ = J();
        for (int i2 = 0; i2 < iJ; i2++) {
            View viewI = I(i2);
            RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(viewI);
            if (recyclerView$f0J0 != null && recyclerView$f0J0.n() == i && !recyclerView$f0J0.K() && (this.b.k0.e() || !recyclerView$f0J0.w())) {
                return viewI;
            }
        }
        return null;
    }

    public void C0(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.E0(i);
        }
    }

    public void C1(Rect rect, int i, int i2) {
        B1(n(i, rect.width() + e0() + f0(), c0()), n(i2, rect.height() + g0() + d0(), b0()));
    }

    public abstract RecyclerView$q D();

    public void D0(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.F0(i);
        }
    }

    public void D1(int i, int i2) {
        int iJ = J();
        if (iJ == 0) {
            this.b.z(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iJ; i7++) {
            View viewI = I(i7);
            Rect rect = this.b.j;
            P(viewI, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.j.set(i6, i4, i3, i5);
        C1(this.b.j, i, i2);
    }

    public RecyclerView$q E(Context context, AttributeSet attributeSet) {
        return new RecyclerView$q(context, attributeSet);
    }

    public void E1(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.q = 0;
            this.r = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.f;
            this.q = recyclerView.getWidth();
            this.r = recyclerView.getHeight();
        }
        this.o = 1073741824;
        this.p = 1073741824;
    }

    public RecyclerView$q F(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        if (viewGroup$LayoutParams instanceof RecyclerView$q) {
            return new RecyclerView$q((RecyclerView$q) viewGroup$LayoutParams);
        }
        return viewGroup$LayoutParams instanceof ViewGroup$MarginLayoutParams ? new RecyclerView$q((ViewGroup$MarginLayoutParams) viewGroup$LayoutParams) : new RecyclerView$q(viewGroup$LayoutParams);
    }

    public boolean F0(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
        return false;
    }

    public boolean F1(View view, int i, int i2, RecyclerView$q recyclerView$q) {
        return (!view.isLayoutRequested() && this.k && w0(view.getWidth(), i, ((ViewGroup$MarginLayoutParams) recyclerView$q).width) && w0(view.getHeight(), i2, ((ViewGroup$MarginLayoutParams) recyclerView$q).height)) ? false : true;
    }

    public int G() {
        return -1;
    }

    public boolean G1() {
        return false;
    }

    public int H(View view) {
        return ((RecyclerView$q) view.getLayoutParams()).b.bottom;
    }

    public boolean H1(View view, int i, int i2, RecyclerView$q recyclerView$q) {
        return (this.k && w0(view.getMeasuredWidth(), i, ((ViewGroup$MarginLayoutParams) recyclerView$q).width) && w0(view.getMeasuredHeight(), i2, ((ViewGroup$MarginLayoutParams) recyclerView$q).height)) ? false : true;
    }

    public View I(int i) {
        b bVar = this.a;
        if (bVar != null) {
            return bVar.f(i);
        }
        return null;
    }

    public void I0(RecyclerView recyclerView, RecyclerView$w recyclerView$w) {
        H0(recyclerView);
    }

    public abstract void I1(RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0, int i);

    public int J() {
        b bVar = this.a;
        if (bVar != null) {
            return bVar.g();
        }
        return 0;
    }

    public abstract View J0(View view, int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0);

    public void J1(RecyclerView$a0 recyclerView$a0) {
        RecyclerView$a0 recyclerView$a1 = this.g;
        if (recyclerView$a1 != null && recyclerView$a0 != recyclerView$a1 && recyclerView$a1.h()) {
            this.g.r();
        }
        this.g = recyclerView$a0;
        recyclerView$a0.q(this.b, this);
    }

    public void K0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        L0(recyclerView.c, recyclerView.k0, accessibilityEvent);
    }

    public void K1() {
        RecyclerView$a0 recyclerView$a0 = this.g;
        if (recyclerView$a0 != null) {
            recyclerView$a0.r();
        }
    }

    public final int[] L(View view, Rect rect) {
        int iE0 = e0();
        int iG0 = g0();
        int iO0 = o0() - f0();
        int iW = W() - d0();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iE0;
        int iMin = Math.min(0, i);
        int i2 = top - iG0;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iO0;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iW);
        if (Z() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        return new int[]{iMax, iMin2};
    }

    public void L0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        RecyclerView$h recyclerView$h = this.b.m;
        if (recyclerView$h != null) {
            accessibilityEvent.setItemCount(recyclerView$h.g());
        }
    }

    public abstract boolean L1();

    public boolean M() {
        RecyclerView recyclerView = this.b;
        return recyclerView != null && recyclerView.h;
    }

    public void M0(f2 f2Var) {
        RecyclerView recyclerView = this.b;
        N0(recyclerView.c, recyclerView.k0, f2Var);
    }

    public int N(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return -1;
    }

    public void N0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, f2 f2Var) {
        if (this.b.canScrollVertically(-1) || this.b.canScrollHorizontally(-1)) {
            f2Var.a(8192);
            f2Var.Y(true);
        }
        if (this.b.canScrollVertically(1) || this.b.canScrollHorizontally(1)) {
            f2Var.a(4096);
            f2Var.Y(true);
        }
        f2Var.S(f2$e.a(k0(recyclerView$w, recyclerView$b0), N(recyclerView$w, recyclerView$b0), v0(recyclerView$w, recyclerView$b0), l0(recyclerView$w, recyclerView$b0)));
    }

    public int O(View view) {
        return view.getBottom() + H(view);
    }

    public void O0(View view, f2 f2Var) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0 == null || recyclerView$f0J0.w() || this.a.n(recyclerView$f0J0.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        P0(recyclerView.c, recyclerView.k0, view, f2Var);
    }

    public void P(View view, Rect rect) {
        RecyclerView.k0(view, rect);
    }

    public int Q(View view) {
        return view.getLeft() - a0(view);
    }

    public View Q0(View view, int i) {
        return null;
    }

    public int R(View view) {
        Rect rect = ((RecyclerView$q) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int S(View view) {
        Rect rect = ((RecyclerView$q) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int T(View view) {
        return view.getRight() + j0(view);
    }

    public int U(View view) {
        return view.getTop() - m0(view);
    }

    public View V() {
        View focusedChild;
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.a.n(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public int W() {
        return this.r;
    }

    public void W0(RecyclerView recyclerView, int i, int i2, Object obj) {
        V0(recyclerView, i, i2);
    }

    public int X() {
        return this.p;
    }

    public abstract void X0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0);

    public int Y() {
        RecyclerView recyclerView = this.b;
        RecyclerView$h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.g();
        }
        return 0;
    }

    public int Z() {
        return va5.x(this.b);
    }

    public void Z0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i, int i2) {
        this.b.z(i, i2);
    }

    public int a0(View view) {
        return ((RecyclerView$q) view.getLayoutParams()).b.left;
    }

    public boolean a1(RecyclerView recyclerView, View view, View view2) {
        return x0() || recyclerView.y0();
    }

    public void b(View view) {
        c(view, -1);
    }

    public int b0() {
        return va5.y(this.b);
    }

    public boolean b1(RecyclerView recyclerView, RecyclerView$b0 recyclerView$b0, View view, View view2) {
        return a1(recyclerView, view, view2);
    }

    public void c(View view, int i) {
        f(view, i, true);
    }

    public int c0() {
        return va5.z(this.b);
    }

    public abstract void c1(Parcelable parcelable);

    public void d(View view) {
        e(view, -1);
    }

    public int d0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public abstract Parcelable d1();

    public void e(View view, int i) {
        f(view, i, false);
    }

    public int e0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final void f(View view, int i, boolean z) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (z || recyclerView$f0J0.w()) {
            this.b.g.b(recyclerView$f0J0);
        } else {
            this.b.g.p(recyclerView$f0J0);
        }
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        if (recyclerView$f0J0.M() || recyclerView$f0J0.x()) {
            if (recyclerView$f0J0.x()) {
                recyclerView$f0J0.L();
            } else {
                recyclerView$f0J0.e();
            }
            this.a.c(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            b bVar = this.a;
            if (parent == recyclerView) {
                int iM = bVar.m(view);
                if (i == -1) {
                    i = this.a.g();
                }
                if (iM == -1) {
                    b62.a("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:", this.b.indexOfChild(view), this.b.S());
                    return;
                } else if (iM != i) {
                    this.b.n.B0(iM, i);
                }
            } else {
                bVar.a(view, i, false);
                recyclerView$q.c = true;
                RecyclerView$a0 recyclerView$a0 = this.g;
                if (recyclerView$a0 != null && recyclerView$a0.h()) {
                    this.g.k(view);
                }
            }
        }
        if (recyclerView$q.d) {
            recyclerView$f0J0.a.invalidate();
            recyclerView$q.d = false;
        }
    }

    public int f0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public void f1(RecyclerView$a0 recyclerView$a0) {
        if (this.g == recyclerView$a0) {
            this.g = null;
        }
    }

    public void g(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.o(str);
        }
    }

    public int g0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public boolean g1(int i, Bundle bundle) {
        RecyclerView recyclerView = this.b;
        return h1(recyclerView.c, recyclerView.k0, i, bundle);
    }

    public void h(View view, int i) {
        i(view, i, (RecyclerView$q) view.getLayoutParams());
    }

    public int h0(View view) {
        return ((RecyclerView$q) view.getLayoutParams()).a();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
  0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean h1(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, int i, Bundle bundle) {
        int iG0;
        int iE0;
        int i2;
        int i3;
        if (this.b == null) {
            return false;
        }
        int iW = W();
        int iO0 = o0();
        Rect rect = new Rect();
        if (this.b.getMatrix().isIdentity() && this.b.getGlobalVisibleRect(rect)) {
            iW = rect.height();
            iO0 = rect.width();
        }
        if (i == 4096) {
            iG0 = this.b.canScrollVertically(1) ? (iW - g0()) - d0() : 0;
            if (this.b.canScrollHorizontally(1)) {
                iE0 = (iO0 - e0()) - f0();
                i2 = iG0;
                i3 = iE0;
            } else {
                i2 = iG0;
                i3 = 0;
            }
        } else if (i != 8192) {
            i3 = 0;
            i2 = 0;
        } else {
            iG0 = this.b.canScrollVertically(-1) ? -((iW - g0()) - d0()) : 0;
            if (this.b.canScrollHorizontally(-1)) {
                iE0 = -((iO0 - e0()) - f0());
                i2 = iG0;
                i3 = iE0;
            } else {
                i2 = iG0;
                i3 = 0;
            }
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        this.b.w1(i3, i2, null, Integer.MIN_VALUE, true);
        return true;
    }

    public void i(View view, int i, RecyclerView$q recyclerView$q) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        boolean zW = recyclerView$f0J0.w();
        RecyclerView recyclerView = this.b;
        if (zW) {
            recyclerView.g.b(recyclerView$f0J0);
        } else {
            recyclerView.g.p(recyclerView$f0J0);
        }
        this.a.c(view, i, recyclerView$q, recyclerView$f0J0.w());
    }

    public boolean i1(View view, int i, Bundle bundle) {
        RecyclerView recyclerView = this.b;
        return j1(recyclerView.c, recyclerView.k0, view, i, bundle);
    }

    public void j(View view, Rect rect) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.n0(view));
        }
    }

    public int j0(View view) {
        return ((RecyclerView$q) view.getLayoutParams()).b.right;
    }

    public boolean j1(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, View view, int i, Bundle bundle) {
        return false;
    }

    public abstract boolean k();

    public int k0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return -1;
    }

    public void k1(RecyclerView$w recyclerView$w) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            if (!RecyclerView.j0(I(iJ)).K()) {
                n1(iJ, recyclerView$w);
            }
        }
    }

    public abstract boolean l();

    public int l0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return 0;
    }

    public void l1(RecyclerView$w recyclerView$w) {
        int iJ = recyclerView$w.j();
        for (int i = iJ - 1; i >= 0; i--) {
            View viewN = recyclerView$w.n(i);
            RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(viewN);
            if (!recyclerView$f0J0.K()) {
                recyclerView$f0J0.H(false);
                if (recyclerView$f0J0.y()) {
                    this.b.removeDetachedView(viewN, false);
                }
                RecyclerView$m recyclerView$m = this.b.N;
                if (recyclerView$m != null) {
                    recyclerView$m.j(recyclerView$f0J0);
                }
                recyclerView$f0J0.H(true);
                recyclerView$w.D(viewN);
            }
        }
        recyclerView$w.e();
        if (iJ > 0) {
            this.b.invalidate();
        }
    }

    public boolean m(RecyclerView$q recyclerView$q) {
        return recyclerView$q != null;
    }

    public int m0(View view) {
        return ((RecyclerView$q) view.getLayoutParams()).b.top;
    }

    public void m1(View view, RecyclerView$w recyclerView$w) {
        p1(view);
        recyclerView$w.G(view);
    }

    public void n0(View view, boolean z, Rect rect) {
        Matrix matrix;
        if (z) {
            Rect rect2 = ((RecyclerView$q) view.getLayoutParams()).b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public void n1(int i, RecyclerView$w recyclerView$w) {
        View viewI = I(i);
        q1(i);
        recyclerView$w.G(viewI);
    }

    public abstract void o(int i, int i2, RecyclerView$b0 recyclerView$b0, RecyclerView$p$c recyclerView$p$c);

    public int o0() {
        return this.q;
    }

    public boolean o1(Runnable runnable) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.removeCallbacks(runnable);
        }
        return false;
    }

    public int p0() {
        return this.o;
    }

    public void p1(View view) {
        this.a.p(view);
    }

    public abstract int q(RecyclerView$b0 recyclerView$b0);

    public boolean q0() {
        int iJ = J();
        for (int i = 0; i < iJ; i++) {
            ViewGroup$LayoutParams layoutParams = I(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public void q1(int i) {
        if (I(i) != null) {
            this.a.q(i);
        }
    }

    public abstract int r(RecyclerView$b0 recyclerView$b0);

    public boolean r0() {
        return this.i;
    }

    public boolean r1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return s1(recyclerView, view, rect, z, false);
    }

    public abstract int s(RecyclerView$b0 recyclerView$b0);

    public abstract boolean s0();

    public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int[] iArrL = L(view, rect);
        int i = iArrL[0];
        int i2 = iArrL[1];
        if ((z2 && !t0(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
            return false;
        }
        if (z) {
            recyclerView.scrollBy(i, i2);
        } else {
            recyclerView.t1(i, i2);
        }
        return true;
    }

    public abstract int t(RecyclerView$b0 recyclerView$b0);

    public final boolean t0(RecyclerView recyclerView, int i, int i2) {
        View focusedChild = recyclerView.getFocusedChild();
        if (focusedChild == null) {
            return false;
        }
        int iE0 = e0();
        int iG0 = g0();
        int iO0 = o0() - f0();
        int iW = W() - d0();
        Rect rect = this.b.j;
        P(focusedChild, rect);
        return rect.left - i < iO0 && rect.right - i > iE0 && rect.top - i2 < iW && rect.bottom - i2 > iG0;
    }

    public void t1() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int u(RecyclerView$b0 recyclerView$b0);

    public final boolean u0() {
        return this.l;
    }

    public void u1() {
        this.h = true;
    }

    public abstract int v(RecyclerView$b0 recyclerView$b0);

    public boolean v0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0) {
        return false;
    }

    public final void v1(RecyclerView$w recyclerView$w, int i, View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0.K()) {
            return;
        }
        if (recyclerView$f0J0.u() && !recyclerView$f0J0.w() && !this.b.m.k()) {
            q1(i);
            recyclerView$w.H(recyclerView$f0J0);
        } else {
            x(i);
            recyclerView$w.I(view);
            this.b.g.k(recyclerView$f0J0);
        }
    }

    public void w(RecyclerView$w recyclerView$w) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            v1(recyclerView$w, iJ, I(iJ));
        }
    }

    public abstract int w1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0);

    public void x(int i) {
        y(i, I(i));
    }

    public boolean x0() {
        RecyclerView$a0 recyclerView$a0 = this.g;
        return recyclerView$a0 != null && recyclerView$a0.h();
    }

    public abstract void x1(int i);

    public final void y(int i, View view) {
        this.a.d(i);
    }

    public boolean y0(View view, boolean z, boolean z2) {
        boolean z3 = this.e.b(view, 24579) && this.f.b(view, 24579);
        return z ? z3 : !z3;
    }

    public abstract int y1(int i, RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0);

    public void z(RecyclerView recyclerView) {
        this.i = true;
        G0(recyclerView);
    }

    public void z0(View view, int i, int i2, int i3, int i4) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        Rect rect = recyclerView$q.b;
        view.layout(i + rect.left + ((ViewGroup$MarginLayoutParams) recyclerView$q).leftMargin, i2 + rect.top + ((ViewGroup$MarginLayoutParams) recyclerView$q).topMargin, (i3 - rect.right) - ((ViewGroup$MarginLayoutParams) recyclerView$q).rightMargin, (i4 - rect.bottom) - ((ViewGroup$MarginLayoutParams) recyclerView$q).bottomMargin);
    }

    public void z1(RecyclerView recyclerView) {
        A1(View$MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View$MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public void G0(RecyclerView recyclerView) {
    }

    public void H0(RecyclerView recyclerView) {
    }

    public void S0(RecyclerView recyclerView) {
    }

    public void Y0(RecyclerView$b0 recyclerView$b0) {
    }

    public void e1(int i) {
    }

    public void E0(RecyclerView$h recyclerView$h, RecyclerView$h recyclerView$h2) {
    }

    public void p(int i, RecyclerView$p$c recyclerView$p$c) {
    }

    public void R0(RecyclerView recyclerView, int i, int i2) {
    }

    public void U0(RecyclerView recyclerView, int i, int i2) {
    }

    public void V0(RecyclerView recyclerView, int i, int i2) {
    }

    public void P0(RecyclerView$w recyclerView$w, RecyclerView$b0 recyclerView$b0, View view, f2 f2Var) {
    }

    public void T0(RecyclerView recyclerView, int i, int i2, int i3) {
    }
}
