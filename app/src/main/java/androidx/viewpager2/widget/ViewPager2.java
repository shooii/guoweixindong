package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$h;
import androidx.recyclerview.widget.RecyclerView$j;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.k;
import defpackage.kh1;
import defpackage.qm4;
import defpackage.va5;
import defpackage.z24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ViewPager2 extends ViewGroup {
    public static boolean u = true;
    public final Rect a;
    public final Rect b;
    public a c;
    public int d;
    public boolean e;
    public RecyclerView$j f;
    public LinearLayoutManager g;
    public int h;
    public Parcelable i;
    public RecyclerView j;
    public k k;
    public d l;
    public a m;
    public kh1 n;
    public c o;
    public RecyclerView$m p;
    public boolean q;
    public boolean r;
    public int s;
    public ViewPager2$e t;

    public ViewPager2(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new a(3);
        this.e = false;
        this.f = new ViewPager2$a(this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        b(context, null);
    }

    public final RecyclerView$r a() {
        return new ViewPager2$d(this);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        this.t = u ? new ViewPager2$j(this) : new ViewPager2$f(this);
        ViewPager2$m viewPager2$m = new ViewPager2$m(this, context);
        this.j = viewPager2$m;
        viewPager2$m.setId(va5.j());
        this.j.setDescendantFocusability(131072);
        ViewPager2$h viewPager2$h = new ViewPager2$h(this, context);
        this.g = viewPager2$h;
        this.j.setLayoutManager(viewPager2$h);
        this.j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.j.setLayoutParams(new ViewGroup$LayoutParams(-1, -1));
        this.j.i(a());
        d dVar = new d(this);
        this.l = dVar;
        this.n = new kh1(this, dVar, this.j);
        ViewPager2$l viewPager2$l = new ViewPager2$l(this);
        this.k = viewPager2$l;
        viewPager2$l.b(this.j);
        this.j.k(this.l);
        a aVar = new a(3);
        this.m = aVar;
        this.l.o(aVar);
        ViewPager2$b viewPager2$b = new ViewPager2$b(this);
        ViewPager2$c viewPager2$c = new ViewPager2$c(this);
        this.m.d(viewPager2$b);
        this.m.d(viewPager2$c);
        this.t.h(this.m, this.j);
        this.m.d(this.c);
        c cVar = new c(this.g);
        this.o = cVar;
        this.m.d(cVar);
        RecyclerView recyclerView = this.j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public boolean c() {
        return this.n.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.j.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.j.canScrollVertically(i);
    }

    public boolean d() {
        return this.g.Z() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof ViewPager2$n) {
            int i = ((ViewPager2$n) parcelable).a;
            sparseArray.put(this.j.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.r;
    }

    public final void f(RecyclerView$h recyclerView$h) {
        if (recyclerView$h != null) {
            recyclerView$h.w(this.f);
        }
    }

    public void g(ViewPager2$i viewPager2$i) {
        this.c.d(viewPager2$i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.t.a() ? this.t.g() : super.getAccessibilityClassName();
    }

    public RecyclerView$h getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.g.l2();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.l.h();
    }

    public void h() {
        if (this.o.d() == null) {
            return;
        }
        double dG = this.l.g();
        int i = (int) dG;
        float f = (float) (dG - ((double) i));
        this.o.b(i, f, Math.round(getPageSize() * f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        RecyclerView$h adapter;
        if (this.h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            if (adapter instanceof qm4) {
                ((qm4) adapter).b(parcelable);
            }
            this.i = null;
        }
        int iMax = Math.max(0, Math.min(this.h, adapter.g() - 1));
        this.d = iMax;
        this.h = -1;
        this.j.o1(iMax);
        this.t.m();
    }

    public void j(int i, boolean z) {
        if (c()) {
            uk5.a("Cannot change current item when ViewPager2 is fake dragging");
        } else {
            k(i, z);
        }
    }

    public void k(int i, boolean z) {
        RecyclerView$h adapter = getAdapter();
        if (adapter == null) {
            if (this.h != -1) {
                this.h = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.g() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.g() - 1);
        if (iMin == this.d && this.l.j()) {
            return;
        }
        int i2 = this.d;
        if (iMin == i2 && z) {
            return;
        }
        double dG = i2;
        this.d = iMin;
        this.t.q();
        if (!this.l.j()) {
            dG = this.l.g();
        }
        this.l.m(iMin, z);
        if (!z) {
            this.j.o1(iMin);
            return;
        }
        double d = iMin;
        double dAbs = Math.abs(d - dG);
        RecyclerView recyclerView = this.j;
        if (dAbs <= 3.0d) {
            recyclerView.x1(iMin);
            return;
        }
        recyclerView.o1(d > dG ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView2 = this.j;
        recyclerView2.post(new ViewPager2$o(iMin, recyclerView2));
    }

    public final void l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z24.a);
        saveAttributeDataForStyleable(context, z24.a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(z24.b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void m(RecyclerView$h recyclerView$h) {
        if (recyclerView$h != null) {
            recyclerView$h.y(this.f);
        }
    }

    public void n(ViewPager2$i viewPager2$i) {
        this.c.e(viewPager2$i);
    }

    public void o() {
        k kVar = this.k;
        if (kVar == null) {
            uk5.a("Design assumption violated.");
            return;
        }
        View viewF = kVar.f(this.g);
        if (viewF == null) {
            return;
        }
        int iH0 = this.g.h0(viewF);
        if (iH0 != this.d && getScrollState() == 0) {
            this.m.c(iH0);
        }
        this.e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        this.a.left = getPaddingLeft();
        this.a.right = (i3 - i) - getPaddingRight();
        this.a.top = getPaddingTop();
        this.a.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.a, this.b);
        RecyclerView recyclerView = this.j;
        Rect rect = this.b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.e) {
            o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.j, i, i2);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ViewPager2$n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ViewPager2$n viewPager2$n = (ViewPager2$n) parcelable;
        super.onRestoreInstanceState(viewPager2$n.getSuperState());
        this.h = viewPager2$n.b;
        this.i = viewPager2$n.c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ViewPager2$n viewPager2$n = new ViewPager2$n(super.onSaveInstanceState());
        viewPager2$n.a = this.j.getId();
        int i = this.h;
        if (i == -1) {
            i = this.d;
        }
        viewPager2$n.b = i;
        Parcelable parcelable = this.i;
        if (parcelable != null) {
            viewPager2$n.c = parcelable;
            return viewPager2$n;
        }
        Object adapter = this.j.getAdapter();
        if (adapter instanceof qm4) {
            viewPager2$n.c = ((qm4) adapter).a();
        }
        return viewPager2$n;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.t.c(i, bundle) ? this.t.l(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(RecyclerView$h recyclerView$h) {
        RecyclerView$h adapter = this.j.getAdapter();
        this.t.f(adapter);
        m(adapter);
        this.j.setAdapter(recyclerView$h);
        this.d = 0;
        i();
        this.t.e(recyclerView$h);
        f(recyclerView$h);
    }

    public void setCurrentItem(int i) {
        j(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.t.p();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            xm5.a("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.s = i;
            this.j.requestLayout();
        }
    }

    public void setOrientation(int i) {
        this.g.y2(i);
        this.t.r();
    }

    public void setPageTransformer(ViewPager2$k viewPager2$k) {
        boolean z = this.q;
        if (viewPager2$k != null) {
            if (!z) {
                this.p = this.j.getItemAnimator();
                this.q = true;
            }
            this.j.setItemAnimator(null);
        } else if (z) {
            this.j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        if (viewPager2$k == this.o.d()) {
            return;
        }
        this.o.e(viewPager2$k);
        h();
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.t.s();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new a(3);
        this.e = false;
        this.f = new ViewPager2$a(this);
        this.h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        b(context, attributeSet);
    }
}
