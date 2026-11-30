package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent$Callback;
import android.view.Menu;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout$LayoutParams;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;
import androidx.appcompat.view.menu.e$b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i$a;
import androidx.appcompat.view.menu.j;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.mc5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionMenuView extends b implements e$b, j {
    public ActionMenuView$e A;
    public e p;
    public Context q;
    public int r;
    public boolean s;
    public a t;
    public i$a u;
    public e$a v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.y = (int) (56.0f * f);
        this.z = (int) (f * 4.0f);
        this.q = context;
        this.r = 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    public static int H(View view, int i, int i2, int i3, int i4) {
        int i5;
        ActionMenuView$c actionMenuView$c = (ActionMenuView$c) view.getLayoutParams();
        int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(View$MeasureSpec.getSize(i3) - i4, View$MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = false;
        boolean z2 = actionMenuItemView != null && actionMenuItemView.r();
        if (i2 > 0) {
            i5 = 2;
            if (!z2 || i2 >= 2) {
                view.measure(View$MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i6 = measuredWidth / i;
                if (measuredWidth % i != 0) {
                    i6++;
                }
                if (!z2 || i6 >= 2) {
                    i5 = i6;
                }
            } else {
                i5 = 0;
            }
        } else {
            i5 = 0;
        }
        if (!actionMenuView$c.a && z2) {
            z = true;
        }
        actionMenuView$c.d = z;
        actionMenuView$c.b = i5;
        view.measure(View$MeasureSpec.makeMeasureSpec(i * i5, 1073741824), iMakeMeasureSpec);
        return i5;
    }

    public ActionMenuView$c A(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        if (viewGroup$LayoutParams == null) {
            return y();
        }
        ActionMenuView$c actionMenuView$c = viewGroup$LayoutParams instanceof ActionMenuView$c ? new ActionMenuView$c((ActionMenuView$c) viewGroup$LayoutParams) : new ActionMenuView$c(viewGroup$LayoutParams);
        if (((LinearLayout$LayoutParams) actionMenuView$c).gravity <= 0) {
            ((LinearLayout$LayoutParams) actionMenuView$c).gravity = 16;
        }
        return actionMenuView$c;
    }

    public ActionMenuView$c B() {
        ActionMenuView$c actionMenuView$cY = y();
        actionMenuView$cY.a = true;
        return actionMenuView$cY;
    }

    public boolean C(int i) {
        boolean zA = false;
        if (i == 0) {
            return false;
        }
        KeyEvent$Callback childAt = getChildAt(i - 1);
        KeyEvent$Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof ActionMenuView$a)) {
            zA = ((ActionMenuView$a) childAt).a();
        }
        return (i <= 0 || !(childAt2 instanceof ActionMenuView$a)) ? zA : ((ActionMenuView$a) childAt2).b() | zA;
    }

    public boolean D() {
        a aVar = this.t;
        return aVar != null && aVar.B();
    }

    public boolean E() {
        a aVar = this.t;
        return aVar != null && aVar.D();
    }

    public boolean F() {
        a aVar = this.t;
        return aVar != null && aVar.E();
    }

    public boolean G() {
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    public final void I(int i, int i2) {
        long j;
        int i3;
        boolean z;
        ?? r3;
        int i4;
        int mode = View$MeasureSpec.getMode(i2);
        int size = View$MeasureSpec.getSize(i);
        int size2 = View$MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int i5 = size - paddingLeft;
        int i6 = this.y;
        int i7 = i5 / i6;
        int i8 = i5 % i6;
        if (i7 == 0) {
            setMeasuredDimension(i5, 0);
            return;
        }
        int i9 = i6 + (i8 / i7);
        int childCount = getChildCount();
        int iMax = 0;
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        int iMax2 = 0;
        int i12 = 0;
        long j2 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            int i13 = size2;
            if (childAt.getVisibility() == 8) {
                i4 = i9;
            } else {
                boolean z3 = childAt instanceof ActionMenuItemView;
                i11++;
                if (z3) {
                    int i14 = this.z;
                    r3 = 0;
                    childAt.setPadding(i14, 0, i14, 0);
                } else {
                    r3 = 0;
                }
                ActionMenuView$c actionMenuView$c = (ActionMenuView$c) childAt.getLayoutParams();
                actionMenuView$c.f = r3;
                actionMenuView$c.c = r3;
                actionMenuView$c.b = r3;
                actionMenuView$c.d = r3;
                ((LinearLayout$LayoutParams) actionMenuView$c).leftMargin = r3;
                ((LinearLayout$LayoutParams) actionMenuView$c).rightMargin = r3;
                actionMenuView$c.e = z3 && ((ActionMenuItemView) childAt).r();
                int iH = H(childAt, i9, actionMenuView$c.a ? 1 : i7, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iH);
                i4 = i9;
                if (actionMenuView$c.d) {
                    i12++;
                }
                if (actionMenuView$c.a) {
                    z2 = true;
                }
                i7 -= iH;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iH == 1) {
                    j2 |= (long) (1 << i10);
                }
            }
            i10++;
            size2 = i13;
            i9 = i4;
        }
        int i15 = size2;
        int i16 = i9;
        char c = 2;
        boolean z4 = z2 && i11 == 2;
        boolean z5 = false;
        while (true) {
            if (i12 <= 0 || i7 <= 0) {
                j = 1;
                break;
            }
            int i17 = Integer.MAX_VALUE;
            long j3 = 0;
            char c2 = c;
            int i18 = 0;
            int i19 = 0;
            j = 1;
            while (i19 < childCount) {
                ActionMenuView$c actionMenuView$c2 = (ActionMenuView$c) getChildAt(i19).getLayoutParams();
                boolean z6 = z4;
                if (actionMenuView$c2.d) {
                    int i20 = actionMenuView$c2.b;
                    if (i20 < i17) {
                        j3 = 1 << i19;
                        i17 = i20;
                        i18 = 1;
                    } else if (i20 == i17) {
                        j3 |= 1 << i19;
                        i18++;
                    }
                }
                i19++;
                z4 = z6;
            }
            boolean z7 = z4;
            j2 |= j3;
            if (i18 > i7) {
                break;
            }
            int i21 = i17 + 1;
            int i22 = 0;
            while (i22 < childCount) {
                View childAt2 = getChildAt(i22);
                ActionMenuView$c actionMenuView$c3 = (ActionMenuView$c) childAt2.getLayoutParams();
                long j4 = 1 << i22;
                if ((j3 & j4) == 0) {
                    if (actionMenuView$c3.b == i21) {
                        j2 |= j4;
                    }
                    i22 = i22;
                } else {
                    if (!z7 || !actionMenuView$c3.e) {
                        z = true;
                    } else if (i7 == 1) {
                        int i23 = this.z;
                        z = true;
                        childAt2.setPadding(i23 + i16, 0, i23, 0);
                    } else {
                        z = true;
                    }
                    actionMenuView$c3.b++;
                    actionMenuView$c3.f = z;
                    i7--;
                }
                i22++;
            }
            c = c2;
            z4 = z7;
            z5 = true;
        }
        boolean z8 = !z2 && i11 == 1;
        if (i7 <= 0 || j2 == 0 || (i7 >= i11 - 1 && !z8 && iMax2 <= 1)) {
            i3 = 0;
        } else {
            float fBitCount = Long.bitCount(j2);
            if (z8) {
                i3 = 0;
            } else {
                if ((j2 & j) != 0) {
                    i3 = 0;
                    if (!((ActionMenuView$c) getChildAt(0).getLayoutParams()).e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i3 = 0;
                }
                int i24 = childCount - 1;
                if ((j2 & ((long) (1 << i24))) != 0 && !((ActionMenuView$c) getChildAt(i24).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i25 = fBitCount > BitmapDescriptorFactory.HUE_RED ? (int) ((i7 * i16) / fBitCount) : i3;
            boolean z9 = z5;
            for (int i26 = i3; i26 < childCount; i26++) {
                if ((j2 & ((long) (1 << i26))) != 0) {
                    View childAt3 = getChildAt(i26);
                    ActionMenuView$c actionMenuView$c4 = (ActionMenuView$c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        actionMenuView$c4.c = i25;
                        actionMenuView$c4.f = true;
                        if (i26 == 0 && !actionMenuView$c4.e) {
                            ((LinearLayout$LayoutParams) actionMenuView$c4).leftMargin = (-i25) / 2;
                        }
                        z9 = true;
                    } else if (actionMenuView$c4.a) {
                        actionMenuView$c4.c = i25;
                        actionMenuView$c4.f = true;
                        ((LinearLayout$LayoutParams) actionMenuView$c4).rightMargin = (-i25) / 2;
                        z9 = true;
                    } else {
                        if (i26 != 0) {
                            ((LinearLayout$LayoutParams) actionMenuView$c4).leftMargin = i25 / 2;
                        }
                        if (i26 != childCount - 1) {
                            ((LinearLayout$LayoutParams) actionMenuView$c4).rightMargin = i25 / 2;
                        }
                    }
                }
            }
            z5 = z9;
        }
        if (z5) {
            for (int i27 = i3; i27 < childCount; i27++) {
                View childAt4 = getChildAt(i27);
                ActionMenuView$c actionMenuView$c5 = (ActionMenuView$c) childAt4.getLayoutParams();
                if (actionMenuView$c5.f) {
                    childAt4.measure(View$MeasureSpec.makeMeasureSpec((actionMenuView$c5.b * i16) + actionMenuView$c5.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i5, mode != 1073741824 ? iMax : i15);
    }

    public e J() {
        return this.p;
    }

    public void K(i$a i_a, e$a e_a) {
        this.u = i_a;
        this.v = e_a;
    }

    public boolean L() {
        a aVar = this.t;
        return aVar != null && aVar.K();
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar) {
        this.p = eVar;
    }

    @Override // androidx.appcompat.view.menu.e$b
    public boolean b(g gVar) {
        return this.p.L(gVar, 0);
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof ActionMenuView$c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateDefaultLayoutParams() {
        return y();
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return z(attributeSet);
    }

    public Menu getMenu() {
        if (this.p == null) {
            Context context = getContext();
            e eVar = new e(context);
            this.p = eVar;
            eVar.R(new ActionMenuView$d(this));
            a aVar = new a(context);
            this.t = aVar;
            aVar.J(true);
            a aVar2 = this.t;
            i$a actionMenuView$b = this.u;
            if (actionMenuView$b == null) {
                actionMenuView$b = new ActionMenuView$b();
            }
            aVar2.d(actionMenuView$b);
            this.p.c(this.t, this.q);
            this.t.H(this);
        }
        return this.p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.t.A();
    }

    public int getPopupTheme() {
        return this.r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ b$a i() {
        return y();
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ b$a j(AttributeSet attributeSet) {
        return z(attributeSet);
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ b$a k(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return A(viewGroup$LayoutParams);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a aVar = this.t;
        if (aVar != null) {
            aVar.f(false);
            if (this.t.E()) {
                this.t.B();
                this.t.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x();
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean zB = mc5.b(this);
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                ActionMenuView$c actionMenuView$c = (ActionMenuView$c) childAt.getLayoutParams();
                if (actionMenuView$c.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (C(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout$LayoutParams) actionMenuView$c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout$LayoutParams) actionMenuView$c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout$LayoutParams) actionMenuView$c).leftMargin) + ((LinearLayout$LayoutParams) actionMenuView$c).rightMargin;
                    C(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                ActionMenuView$c actionMenuView$c2 = (ActionMenuView$c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !actionMenuView$c2.a) {
                    int i15 = width2 - ((LinearLayout$LayoutParams) actionMenuView$c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout$LayoutParams) actionMenuView$c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            ActionMenuView$c actionMenuView$c3 = (ActionMenuView$c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !actionMenuView$c3.a) {
                int i18 = paddingLeft2 + ((LinearLayout$LayoutParams) actionMenuView$c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth4 + ((LinearLayout$LayoutParams) actionMenuView$c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public void onMeasure(int i, int i2) {
        e eVar;
        boolean z = this.w;
        boolean z2 = View$MeasureSpec.getMode(i) == 1073741824;
        this.w = z2;
        if (z != z2) {
            this.x = 0;
        }
        int size = View$MeasureSpec.getSize(i);
        if (this.w && (eVar = this.p) != null && size != this.x) {
            this.x = size;
            eVar.K(true);
        }
        int childCount = getChildCount();
        if (this.w && childCount > 0) {
            I(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ActionMenuView$c actionMenuView$c = (ActionMenuView$c) getChildAt(i3).getLayoutParams();
            ((LinearLayout$LayoutParams) actionMenuView$c).rightMargin = 0;
            ((LinearLayout$LayoutParams) actionMenuView$c).leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.t.G(z);
    }

    public void setOnMenuItemClickListener(ActionMenuView$e actionMenuView$e) {
        this.A = actionMenuView$e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.t.I(drawable);
    }

    public void setOverflowReserved(boolean z) {
        this.s = z;
    }

    public void setPopupTheme(int i) {
        if (this.r != i) {
            this.r = i;
            if (i == 0) {
                this.q = getContext();
            } else {
                this.q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(a aVar) {
        this.t = aVar;
        aVar.H(this);
    }

    public void x() {
        a aVar = this.t;
        if (aVar != null) {
            aVar.y();
        }
    }

    public ActionMenuView$c y() {
        ActionMenuView$c actionMenuView$c = new ActionMenuView$c(-2, -2);
        ((LinearLayout$LayoutParams) actionMenuView$c).gravity = 16;
        return actionMenuView$c;
    }

    public ActionMenuView$c z(AttributeSet attributeSet) {
        return new ActionMenuView$c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return A(viewGroup$LayoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
