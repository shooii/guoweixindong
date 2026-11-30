package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout$LayoutParams;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.a34;
import defpackage.f44;
import defpackage.mc5;
import defpackage.tl5;
import defpackage.ty1;
import defpackage.tz4;
import defpackage.va5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b extends ViewGroup {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public boolean h;
    public int[] i;
    public int[] j;
    public Drawable k;
    public int l;
    public int m;
    public int n;
    public int o;

    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = -1;
        this.c = 0;
        this.e = 8388659;
        tz4 tz4VarU = tz4.u(context, attributeSet, a34.W0, i, 0);
        va5.b0(this, context, a34.W0, attributeSet, tz4VarU.q(), i, 0);
        int iJ = tz4VarU.j(a34.Y0, -1);
        if (iJ >= 0) {
            setOrientation(iJ);
        }
        int iJ2 = tz4VarU.j(a34.X0, -1);
        if (iJ2 >= 0) {
            setGravity(iJ2);
        }
        boolean zA = tz4VarU.a(a34.Z0, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.g = tz4VarU.h(a34.b1, -1.0f);
        this.b = tz4VarU.j(a34.a1, -1);
        this.h = tz4VarU.a(a34.e1, false);
        setDividerDrawable(tz4VarU.f(a34.c1));
        this.n = tz4VarU.j(a34.f1, 0);
        this.o = tz4VarU.e(a34.d1, 0);
        tz4VarU.v();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void h(int i, int i2) {
        b bVar;
        int i3;
        int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewO = this.o(i4);
            if (viewO.getVisibility() != 8) {
                b$a b_a = (b$a) viewO.getLayoutParams();
                if (((LinearLayout$LayoutParams) b_a).width == -1) {
                    int i5 = ((LinearLayout$LayoutParams) b_a).height;
                    ((LinearLayout$LayoutParams) b_a).height = viewO.getMeasuredHeight();
                    bVar = this;
                    i3 = i2;
                    bVar.measureChildWithMargins(viewO, iMakeMeasureSpec, 0, i3, 0);
                    ((LinearLayout$LayoutParams) b_a).height = i5;
                } else {
                    bVar = this;
                    i3 = i2;
                }
            } else {
                bVar = this;
                i3 = i2;
            }
            i4++;
            this = bVar;
            i2 = i3;
        }
    }

    private void w(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void c(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = mc5.b(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewO = o(i2);
            if (viewO != null && viewO.getVisibility() != 8 && p(i2)) {
                b$a b_a = (b$a) viewO.getLayoutParams();
                f(canvas, zB ? viewO.getRight() + ((LinearLayout$LayoutParams) b_a).rightMargin : (viewO.getLeft() - ((LinearLayout$LayoutParams) b_a).leftMargin) - this.l);
            }
        }
        if (p(virtualChildCount)) {
            View viewO2 = o(virtualChildCount - 1);
            if (viewO2 != null) {
                b$a b_a2 = (b$a) viewO2.getLayoutParams();
                if (zB) {
                    left = viewO2.getLeft() - ((LinearLayout$LayoutParams) b_a2).leftMargin;
                    i = this.l;
                    right = left - i;
                } else {
                    right = viewO2.getRight() + ((LinearLayout$LayoutParams) b_a2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.l;
                right = left - i;
            }
            f(canvas, right);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return viewGroup$LayoutParams instanceof b$a;
    }

    public void d(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewO = o(i);
            if (viewO != null && viewO.getVisibility() != 8 && p(i)) {
                e(canvas, (viewO.getTop() - ((LinearLayout$LayoutParams) ((b$a) viewO.getLayoutParams())).topMargin) - this.m);
            }
        }
        if (p(virtualChildCount)) {
            View viewO2 = o(virtualChildCount - 1);
            e(canvas, viewO2 == null ? (getHeight() - getPaddingBottom()) - this.m : viewO2.getBottom() + ((LinearLayout$LayoutParams) ((b$a) viewO2.getLayoutParams())).bottomMargin);
        }
    }

    public void e(Canvas canvas, int i) {
        this.k.setBounds(getPaddingLeft() + this.o, i, (getWidth() - getPaddingRight()) - this.o, this.m + i);
        this.k.draw(canvas);
    }

    public void f(Canvas canvas, int i) {
        this.k.setBounds(i, getPaddingTop() + this.o, this.l + i, (getHeight() - getPaddingBottom()) - this.o);
        this.k.draw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    public final void g(int i, int i2) {
        b bVar;
        int i3;
        int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View viewO = this.o(i4);
            if (viewO.getVisibility() != 8) {
                b$a b_a = (b$a) viewO.getLayoutParams();
                if (((LinearLayout$LayoutParams) b_a).height == -1) {
                    int i5 = ((LinearLayout$LayoutParams) b_a).width;
                    ((LinearLayout$LayoutParams) b_a).width = viewO.getMeasuredWidth();
                    bVar = this;
                    i3 = i2;
                    bVar.measureChildWithMargins(viewO, i3, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout$LayoutParams) b_a).width = i5;
                } else {
                    bVar = this;
                    i3 = i2;
                }
            } else {
                bVar = this;
                i3 = i2;
            }
            i4++;
            this = bVar;
            i2 = i3;
        }
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return j(attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.b;
        if (childCount <= i2) {
            tl5.a("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
            return 0;
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.b == 0) {
                return -1;
            }
            tl5.a("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            return 0;
        }
        int bottom = this.c;
        if (this.d == 1 && (i = this.e & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f;
            }
        }
        return bottom + ((LinearLayout$LayoutParams) ((b$a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.b;
    }

    public Drawable getDividerDrawable() {
        return this.k;
    }

    public int getDividerPadding() {
        return this.o;
    }

    public int getDividerWidth() {
        return this.l;
    }

    public int getGravity() {
        return this.e;
    }

    public int getOrientation() {
        return this.d;
    }

    public int getShowDividers() {
        return this.n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.g;
    }

    public b$a i() {
        int i = this.d;
        if (i == 0) {
            return new b$a(-2, -2);
        }
        if (i == 1) {
            return new b$a(-1, -2);
        }
        return null;
    }

    public b$a j(AttributeSet attributeSet) {
        return new b$a(getContext(), attributeSet);
    }

    public b$a k(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return new b$a(viewGroup$LayoutParams);
    }

    public int l(View view, int i) {
        return 0;
    }

    public int m(View view) {
        return 0;
    }

    public int n(View view) {
        return 0;
    }

    public View o(int i) {
        return getChildAt(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.k == null) {
            return;
        }
        if (this.d == 1) {
            d(canvas);
        } else {
            c(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.d == 1) {
            r(i, i2, i3, i4);
        } else {
            q(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.d == 1) {
            v(i, i2);
        } else {
            t(i, i2);
        }
    }

    public boolean p(int i) {
        if (i == 0) {
            return (this.n & 1) != 0;
        }
        int childCount = getChildCount();
        int i2 = this.n;
        if (i == childCount) {
            return (i2 & 4) != 0;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    public void q(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        char c;
        char c2;
        int i7;
        int iL;
        int i8;
        int baseline;
        int i9;
        int i10;
        int i11;
        int measuredHeight;
        int i12;
        boolean zB = mc5.b(this);
        int paddingTop = getPaddingTop();
        int i13 = i4 - i2;
        int paddingBottom = i13 - getPaddingBottom();
        int paddingBottom2 = (i13 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.e;
        int i15 = i14 & 112;
        boolean z = this.a;
        int[] iArr = this.i;
        int[] iArr2 = this.j;
        int iA = ty1.a(8388615 & i14, va5.x(this));
        char c3 = 2;
        char c4 = 1;
        if (iA != 1) {
            paddingLeft = iA != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.f) / 2);
        }
        if (zB) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i16 = 0;
        while (i16 < virtualChildCount) {
            int i17 = i5 + (i6 * i16);
            int i18 = i16;
            View viewO = o(i17);
            if (viewO == null) {
                paddingLeft += u(i17);
                iL = i18;
                i7 = paddingTop;
                c = c3;
                c2 = c4;
            } else {
                c = c3;
                c2 = c4;
                if (viewO.getVisibility() != 8) {
                    int measuredWidth = viewO.getMeasuredWidth();
                    int measuredHeight2 = viewO.getMeasuredHeight();
                    b$a b_a = (b$a) viewO.getLayoutParams();
                    int i19 = paddingLeft;
                    if (z) {
                        i8 = measuredHeight2;
                        baseline = ((LinearLayout$LayoutParams) b_a).height != -1 ? viewO.getBaseline() : -1;
                        i9 = ((LinearLayout$LayoutParams) b_a).gravity;
                        if (i9 < 0) {
                            i9 = i15;
                        }
                        i10 = i9 & 112;
                        i7 = paddingTop;
                        if (i10 != 16) {
                            if (i10 != 48) {
                                i11 = i7 + ((LinearLayout$LayoutParams) b_a).topMargin;
                                if (baseline != -1) {
                                    i11 += iArr[c2] - baseline;
                                }
                            } else if (i10 != 80) {
                                i11 = i7;
                            } else {
                                i11 = (paddingBottom - i8) - ((LinearLayout$LayoutParams) b_a).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c] - (viewO.getMeasuredHeight() - baseline);
                                }
                            }
                            if (p(i17)) {
                                i12 = i19 + this.l;
                            } else {
                                i12 = i19;
                            }
                            int i20 = ((LinearLayout$LayoutParams) b_a).leftMargin + i12;
                            w(viewO, m(viewO) + i20, i11, measuredWidth, i8);
                            int iN = i20 + ((LinearLayout$LayoutParams) b_a).rightMargin + measuredWidth + n(viewO);
                            iL = l(viewO, i17) + i18;
                            paddingLeft = iN;
                        } else {
                            i11 = i7 + ((paddingBottom2 - i8) / 2) + ((LinearLayout$LayoutParams) b_a).topMargin;
                            measuredHeight = ((LinearLayout$LayoutParams) b_a).bottomMargin;
                        }
                        i11 -= measuredHeight;
                        if (p(i17)) {
                            i12 = i19 + this.l;
                        } else {
                            i12 = i19;
                        }
                        int i21 = ((LinearLayout$LayoutParams) b_a).leftMargin + i12;
                        w(viewO, m(viewO) + i21, i11, measuredWidth, i8);
                        int iN2 = i21 + ((LinearLayout$LayoutParams) b_a).rightMargin + measuredWidth + n(viewO);
                        iL = l(viewO, i17) + i18;
                        paddingLeft = iN2;
                    } else {
                        i8 = measuredHeight2;
                    }
                    i9 = ((LinearLayout$LayoutParams) b_a).gravity;
                    if (i9 < 0) {
                        i9 = i15;
                    }
                    i10 = i9 & 112;
                    i7 = paddingTop;
                    if (i10 != 16) {
                        if (i10 != 48) {
                            i11 = i7 + ((LinearLayout$LayoutParams) b_a).topMargin;
                            if (baseline != -1) {
                                i11 += iArr[c2] - baseline;
                            }
                        } else if (i10 != 80) {
                            i11 = i7;
                        } else {
                            i11 = (paddingBottom - i8) - ((LinearLayout$LayoutParams) b_a).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c] - (viewO.getMeasuredHeight() - baseline);
                            }
                        }
                        if (p(i17)) {
                            i12 = i19 + this.l;
                        } else {
                            i12 = i19;
                        }
                        int i22 = ((LinearLayout$LayoutParams) b_a).leftMargin + i12;
                        w(viewO, m(viewO) + i22, i11, measuredWidth, i8);
                        int iN3 = i22 + ((LinearLayout$LayoutParams) b_a).rightMargin + measuredWidth + n(viewO);
                        iL = l(viewO, i17) + i18;
                        paddingLeft = iN3;
                    } else {
                        i11 = i7 + ((paddingBottom2 - i8) / 2) + ((LinearLayout$LayoutParams) b_a).topMargin;
                        measuredHeight = ((LinearLayout$LayoutParams) b_a).bottomMargin;
                    }
                    i11 -= measuredHeight;
                    if (p(i17)) {
                        i12 = i19 + this.l;
                    } else {
                        i12 = i19;
                    }
                    int i23 = ((LinearLayout$LayoutParams) b_a).leftMargin + i12;
                    w(viewO, m(viewO) + i23, i11, measuredWidth, i8);
                    int iN4 = i23 + ((LinearLayout$LayoutParams) b_a).rightMargin + measuredWidth + n(viewO);
                    iL = l(viewO, i17) + i18;
                    paddingLeft = iN4;
                } else {
                    i7 = paddingTop;
                    iL = i18;
                }
            }
            i16 = iL + 1;
            c3 = c;
            c4 = c2;
            paddingTop = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    public void r(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int i7;
        b bVar;
        int paddingLeft = getPaddingLeft();
        int i8 = i3 - i;
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.e;
        int i10 = i9 & 112;
        int i11 = i9 & 8388615;
        if (i10 != 16) {
            paddingTop = i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f;
        } else {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.f) / 2);
        }
        int iL = 0;
        while (iL < virtualChildCount) {
            View viewO = this.o(iL);
            if (viewO == null) {
                paddingTop += this.u(iL);
            } else {
                if (viewO.getVisibility() != 8) {
                    int measuredWidth = viewO.getMeasuredWidth();
                    int measuredHeight = viewO.getMeasuredHeight();
                    b$a b_a = (b$a) viewO.getLayoutParams();
                    int i12 = ((LinearLayout$LayoutParams) b_a).gravity;
                    if (i12 < 0) {
                        i12 = i11;
                    }
                    int iA = ty1.a(i12, va5.x(this)) & 7;
                    if (iA != 1) {
                        if (iA != 5) {
                            i7 = ((LinearLayout$LayoutParams) b_a).leftMargin + paddingLeft;
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = ((LinearLayout$LayoutParams) b_a).rightMargin;
                        }
                        int i13 = i7;
                        if (this.p(iL)) {
                            paddingTop += this.m;
                        }
                        int i14 = paddingTop + ((LinearLayout$LayoutParams) b_a).topMargin;
                        bVar = this;
                        bVar.w(viewO, i13, i14 + this.m(viewO), measuredWidth, measuredHeight);
                        paddingTop = i14 + measuredHeight + ((LinearLayout$LayoutParams) b_a).bottomMargin + bVar.n(viewO);
                        iL += bVar.l(viewO, iL);
                    } else {
                        i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout$LayoutParams) b_a).leftMargin;
                        i6 = ((LinearLayout$LayoutParams) b_a).rightMargin;
                    }
                    i7 = i5 - i6;
                    int i15 = i7;
                    if (this.p(iL)) {
                        paddingTop += this.m;
                    }
                    int i16 = paddingTop + ((LinearLayout$LayoutParams) b_a).topMargin;
                    bVar = this;
                    bVar.w(viewO, i15, i16 + this.m(viewO), measuredWidth, measuredHeight);
                    paddingTop = i16 + measuredHeight + ((LinearLayout$LayoutParams) b_a).bottomMargin + bVar.n(viewO);
                    iL += bVar.l(viewO, iL);
                }
                iL++;
                this = bVar;
            }
            bVar = this;
            iL++;
            this = bVar;
        }
    }

    public void s(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public void setBaselineAligned(boolean z) {
        this.a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i < 0 || i >= getChildCount()) {
            f44.a("base aligned child index out of range (0, ", getChildCount(), ")");
        } else {
            this.b = i;
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.k) {
            return;
        }
        this.k = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicWidth();
            this.m = drawable.getIntrinsicHeight();
        } else {
            this.l = 0;
            this.m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.o = i;
    }

    public void setGravity(int i) {
        if (this.e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.e;
        if ((8388615 & i3) != i2) {
            this.e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.h = z;
    }

    public void setOrientation(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.n) {
            requestLayout();
        }
        this.n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.e;
        if ((i3 & 112) != i2) {
            this.e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.g = Math.max(BitmapDescriptorFactory.HUE_RED, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0452  */
    public void t(int i, int i2) {
        int[] iArr;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int iMax;
        int i8;
        int baseline;
        int i9;
        int i10;
        byte b;
        int i11;
        int i12;
        int i13;
        boolean z;
        View view;
        boolean z2;
        int baseline2;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View$MeasureSpec.getMode(i);
        int mode2 = View$MeasureSpec.getMode(i2);
        int[] iArr2 = this.i;
        if (iArr2 == null || (iArr = this.j) == null) {
            iArr2 = new int[4];
            this.i = iArr2;
            iArr = new int[4];
            this.j = iArr;
        }
        int[] iArr3 = iArr2;
        int[] iArr4 = iArr;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z3 = this.a;
        boolean z4 = this.h;
        int i14 = 1073741824;
        boolean z5 = mode == 1073741824;
        boolean z6 = z4;
        int iL = 0;
        int i15 = 0;
        int iMax2 = 0;
        boolean z7 = false;
        int iCombineMeasuredStates = 0;
        boolean z8 = false;
        boolean z9 = true;
        float f2 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i3 = i15;
            if (iL >= virtualChildCount) {
                break;
            }
            boolean z10 = z3;
            View viewO = o(iL);
            if (viewO == null) {
                this.f += u(iL);
            } else {
                if (viewO.getVisibility() == 8) {
                    iL += l(viewO, iL);
                } else {
                    if (p(iL)) {
                        this.f += this.l;
                    }
                    b$a b_a = (b$a) viewO.getLayoutParams();
                    float f3 = ((LinearLayout$LayoutParams) b_a).weight;
                    float f4 = f2 + f3;
                    if (mode == i14 && ((LinearLayout$LayoutParams) b_a).width == 0 && f3 > BitmapDescriptorFactory.HUE_RED) {
                        int i16 = this.f;
                        if (z5) {
                            this.f = i16 + ((LinearLayout$LayoutParams) b_a).leftMargin + ((LinearLayout$LayoutParams) b_a).rightMargin;
                        } else {
                            this.f = Math.max(i16, ((LinearLayout$LayoutParams) b_a).leftMargin + i16 + ((LinearLayout$LayoutParams) b_a).rightMargin);
                        }
                        if (z10) {
                            int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(0, 0);
                            viewO.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z7 = true;
                        }
                        i12 = i3;
                        i13 = 1073741824;
                        z = z6;
                        view = viewO;
                    } else {
                        if (((LinearLayout$LayoutParams) b_a).width != 0 || f3 <= BitmapDescriptorFactory.HUE_RED) {
                            b = -2;
                            i11 = Integer.MIN_VALUE;
                        } else {
                            b = -2;
                            ((LinearLayout$LayoutParams) b_a).width = -2;
                            i11 = 0;
                        }
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr3 = iArr3;
                        i12 = i3;
                        i13 = 1073741824;
                        z = z6;
                        iArr4 = iArr4;
                        int i17 = i11;
                        s(viewO, iL, i, f4 == BitmapDescriptorFactory.HUE_RED ? this.f : 0, i2, 0);
                        view = viewO;
                        if (i17 != Integer.MIN_VALUE) {
                            ((LinearLayout$LayoutParams) b_a).width = i17;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        int i18 = this.f;
                        if (z5) {
                            this.f = i18 + ((LinearLayout$LayoutParams) b_a).leftMargin + measuredWidth + ((LinearLayout$LayoutParams) b_a).rightMargin + n(view);
                        } else {
                            this.f = Math.max(i18, i18 + measuredWidth + ((LinearLayout$LayoutParams) b_a).leftMargin + ((LinearLayout$LayoutParams) b_a).rightMargin + n(view));
                        }
                        if (z) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i13 || ((LinearLayout$LayoutParams) b_a).height != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z8 = true;
                    }
                    int i19 = ((LinearLayout$LayoutParams) b_a).topMargin + ((LinearLayout$LayoutParams) b_a).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i19;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z10 && (baseline2 = view.getBaseline()) != -1) {
                        int i20 = ((LinearLayout$LayoutParams) b_a).gravity;
                        if (i20 < 0) {
                            i20 = this.e;
                        }
                        int i21 = (((i20 & 112) >> 4) & (-2)) >> 1;
                        iArr3[i21] = Math.max(iArr3[i21], baseline2);
                        iArr4[i21] = Math.max(iArr4[i21], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i12, measuredHeight);
                    z9 = z9 && ((LinearLayout$LayoutParams) b_a).height == -1;
                    if (((LinearLayout$LayoutParams) b_a).weight > BitmapDescriptorFactory.HUE_RED) {
                        if (!z2) {
                            i19 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i19);
                    } else {
                        if (z2 == 0) {
                            i19 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i19);
                    }
                    iL += l(view, iL);
                    i15 = iMax5;
                    f2 = f4;
                }
                iL++;
                z6 = z;
                iArr4 = iArr4;
                z3 = z10;
                mode = mode;
                iArr3 = iArr3;
                virtualChildCount = virtualChildCount;
                i14 = 1073741824;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr3 = iArr3;
            iArr4 = iArr4;
            i15 = i3;
            z = z6;
            iL++;
            z6 = z;
            iArr4 = iArr4;
            z3 = z10;
            mode = mode;
            iArr3 = iArr3;
            virtualChildCount = virtualChildCount;
            i14 = 1073741824;
        }
        boolean z11 = z3;
        int i22 = virtualChildCount;
        int i23 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int iCombineMeasuredStates2 = iCombineMeasuredStates;
        boolean z12 = z6;
        if (this.f > 0) {
            i4 = i22;
            if (p(i4)) {
                this.f += this.l;
            }
        } else {
            i4 = i22;
        }
        int i24 = iArr5[1];
        int iMax6 = (i24 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i3 : Math.max(i3, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i24, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        if (z12) {
            i5 = i23;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                this.f = 0;
                int iL2 = 0;
                while (iL2 < i4) {
                    View viewO2 = o(iL2);
                    if (viewO2 == null) {
                        this.f += u(iL2);
                    } else {
                        if (viewO2.getVisibility() == 8) {
                            iL2 += l(viewO2, iL2);
                        } else {
                            b$a b_a2 = (b$a) viewO2.getLayoutParams();
                            int i25 = this.f;
                            if (z5) {
                                this.f = i25 + ((LinearLayout$LayoutParams) b_a2).leftMargin + iMax2 + ((LinearLayout$LayoutParams) b_a2).rightMargin + n(viewO2);
                            } else {
                                this.f = Math.max(i25, i25 + iMax2 + ((LinearLayout$LayoutParams) b_a2).leftMargin + ((LinearLayout$LayoutParams) b_a2).rightMargin + n(viewO2));
                            }
                        }
                        iL2++;
                        f2 = f2;
                    }
                    iL2++;
                    f2 = f2;
                }
            }
            f = f2;
        } else {
            f = f2;
            i5 = i23;
        }
        int paddingLeft = this.f + getPaddingLeft() + getPaddingRight();
        this.f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i26 = (16777215 & iResolveSizeAndState) - this.f;
        if (z7 || (i26 != 0 && f > BitmapDescriptorFactory.HUE_RED)) {
            float f5 = this.g;
            if (f5 > BitmapDescriptorFactory.HUE_RED) {
                f = f5;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.f = 0;
            iMax6 = -1;
            int i27 = 0;
            while (i27 < i4) {
                View viewO3 = o(i27);
                if (viewO3 == null || viewO3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    b$a b_a3 = (b$a) viewO3.getLayoutParams();
                    float f6 = ((LinearLayout$LayoutParams) b_a3).weight;
                    if (f6 > BitmapDescriptorFactory.HUE_RED) {
                        int i28 = (int) ((i26 * f6) / f);
                        f -= f6;
                        i26 -= i28;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout$LayoutParams) b_a3).topMargin + ((LinearLayout$LayoutParams) b_a3).bottomMargin, ((LinearLayout$LayoutParams) b_a3).height);
                        if (((LinearLayout$LayoutParams) b_a3).width == 0) {
                            i10 = 1073741824;
                            if (i5 == 1073741824) {
                                if (i28 <= 0) {
                                    i28 = 0;
                                }
                                viewO3.measure(View$MeasureSpec.makeMeasureSpec(i28, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewO3.getMeasuredState() & (-16777216));
                        } else {
                            i10 = 1073741824;
                        }
                        int measuredWidth2 = viewO3.getMeasuredWidth() + i28;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewO3.measure(View$MeasureSpec.makeMeasureSpec(measuredWidth2, i10), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewO3.getMeasuredState() & (-16777216));
                    }
                    int i29 = this.f;
                    if (z5) {
                        this.f = i29 + viewO3.getMeasuredWidth() + ((LinearLayout$LayoutParams) b_a3).leftMargin + ((LinearLayout$LayoutParams) b_a3).rightMargin + n(viewO3);
                    } else {
                        this.f = Math.max(i29, viewO3.getMeasuredWidth() + i29 + ((LinearLayout$LayoutParams) b_a3).leftMargin + ((LinearLayout$LayoutParams) b_a3).rightMargin + n(viewO3));
                    }
                    boolean z13 = mode2 != 1073741824 && ((LinearLayout$LayoutParams) b_a3).height == -1;
                    int i30 = ((LinearLayout$LayoutParams) b_a3).topMargin + ((LinearLayout$LayoutParams) b_a3).bottomMargin;
                    int measuredHeight2 = viewO3.getMeasuredHeight() + i30;
                    iMax6 = Math.max(iMax6, measuredHeight2);
                    if (!z13) {
                        i30 = measuredHeight2;
                    }
                    int iMax7 = Math.max(iMax3, i30);
                    if (z9) {
                        i8 = -1;
                        boolean z14 = ((LinearLayout$LayoutParams) b_a3).height == -1;
                        if (z11 && (baseline = viewO3.getBaseline()) != i8) {
                            i9 = ((LinearLayout$LayoutParams) b_a3).gravity;
                            if (i9 < 0) {
                                i9 = this.e;
                            }
                            int i31 = (((i9 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i31] = Math.max(iArr5[i31], baseline);
                            iArr6[i31] = Math.max(iArr6[i31], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax7;
                        z9 = z14;
                    } else {
                        i8 = -1;
                    }
                    if (z11) {
                        i9 = ((LinearLayout$LayoutParams) b_a3).gravity;
                        if (i9 < 0) {
                            i9 = this.e;
                        }
                        int i32 = (((i9 & 112) >> 4) & (-2)) >> 1;
                        iArr5[i32] = Math.max(iArr5[i32], baseline);
                        iArr6[i32] = Math.max(iArr6[i32], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax7;
                    z9 = z14;
                }
                i27++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i6 = iResolveSizeAndState;
            i7 = -16777216;
            this.f += getPaddingLeft() + getPaddingRight();
            int i33 = iArr5[1];
            if (i33 != -1 || iArr5[0] != -1 || iArr5[2] != -1 || iArr5[3] != -1) {
                iMax6 = Math.max(iMax6, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i33, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            }
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z12 && i5 != 1073741824) {
                for (int i34 = 0; i34 < i4; i34++) {
                    View viewO4 = o(i34);
                    if (viewO4 != null && viewO4.getVisibility() != 8 && ((LinearLayout$LayoutParams) ((b$a) viewO4.getLayoutParams())).weight > BitmapDescriptorFactory.HUE_RED) {
                        viewO4.measure(View$MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View$MeasureSpec.makeMeasureSpec(viewO4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = iResolveSizeAndState;
            i7 = -16777216;
        }
        int i35 = iCombineMeasuredStates2;
        if (!z9 && mode2 != 1073741824) {
            iMax6 = iMax;
        }
        setMeasuredDimension(i6 | (i35 & i7), View.resolveSizeAndState(Math.max(iMax6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, i35 << 16));
        if (z8) {
            g(i4, i);
        }
    }

    public int u(int i) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0161  */
    public void v(int i, int i2) {
        int i3;
        int iMax;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View view;
        boolean z;
        int iMax2;
        boolean z2;
        int iMax3;
        int i13;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View$MeasureSpec.getMode(i);
        int mode2 = View$MeasureSpec.getMode(i2);
        int i14 = this.b;
        boolean z3 = this.h;
        int iL = 0;
        int i15 = 0;
        int iMax4 = 0;
        int i16 = 0;
        int i17 = 0;
        int iMax5 = 0;
        boolean z4 = false;
        boolean z5 = false;
        float f = BitmapDescriptorFactory.HUE_RED;
        boolean z6 = true;
        while (true) {
            int i18 = 8;
            if (iL >= virtualChildCount) {
                float f2 = f;
                int i19 = i15;
                int i20 = virtualChildCount;
                int i21 = mode2;
                boolean z7 = z3;
                int i22 = iMax4;
                int iMax6 = i16;
                int iCombineMeasuredStates = i17;
                if (this.f > 0) {
                    i3 = i20;
                    if (p(i3)) {
                        this.f += this.m;
                    }
                } else {
                    i3 = i20;
                }
                int i23 = i21;
                if (z7 && (i23 == Integer.MIN_VALUE || i23 == 0)) {
                    this.f = 0;
                    int iL2 = 0;
                    while (iL2 < i3) {
                        View viewO = o(iL2);
                        if (viewO == null) {
                            this.f += u(iL2);
                        } else if (viewO.getVisibility() == i18) {
                            iL2 += l(viewO, iL2);
                        } else {
                            b$a b_a = (b$a) viewO.getLayoutParams();
                            int i24 = this.f;
                            this.f = Math.max(i24, i24 + i22 + ((LinearLayout$LayoutParams) b_a).topMargin + ((LinearLayout$LayoutParams) b_a).bottomMargin + n(viewO));
                        }
                        iL2++;
                        i18 = 8;
                    }
                }
                int paddingTop = this.f + getPaddingTop() + getPaddingBottom();
                this.f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i25 = (16777215 & iResolveSizeAndState) - this.f;
                if (z4 || (i25 != 0 && f2 > BitmapDescriptorFactory.HUE_RED)) {
                    float f3 = this.g;
                    if (f3 <= BitmapDescriptorFactory.HUE_RED) {
                        f3 = f2;
                    }
                    this.f = 0;
                    float f4 = f3;
                    int i26 = i25;
                    int i27 = 0;
                    while (i27 < i3) {
                        View viewO2 = o(i27);
                        if (viewO2.getVisibility() == 8) {
                            i23 = i23;
                            i27 = i27;
                        } else {
                            b$a b_a2 = (b$a) viewO2.getLayoutParams();
                            float f5 = ((LinearLayout$LayoutParams) b_a2).weight;
                            if (f5 > BitmapDescriptorFactory.HUE_RED) {
                                int i28 = (int) ((i26 * f5) / f4);
                                f4 -= f5;
                                i26 -= i28;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout$LayoutParams) b_a2).leftMargin + ((LinearLayout$LayoutParams) b_a2).rightMargin, ((LinearLayout$LayoutParams) b_a2).width);
                                if (((LinearLayout$LayoutParams) b_a2).height == 0) {
                                    i5 = 1073741824;
                                    if (i23 == 1073741824) {
                                        viewO2.measure(childMeasureSpec, View$MeasureSpec.makeMeasureSpec(i28 > 0 ? i28 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewO2.getMeasuredState() & (-256));
                                } else {
                                    i5 = 1073741824;
                                }
                                int measuredHeight = viewO2.getMeasuredHeight() + i28;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewO2.measure(childMeasureSpec, View$MeasureSpec.makeMeasureSpec(measuredHeight, i5));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewO2.getMeasuredState() & (-256));
                            } else {
                                i23 = i23;
                            }
                            int i29 = ((LinearLayout$LayoutParams) b_a2).leftMargin + ((LinearLayout$LayoutParams) b_a2).rightMargin;
                            int measuredWidth = viewO2.getMeasuredWidth() + i29;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i4 = -1;
                                if (((LinearLayout$LayoutParams) b_a2).width == -1) {
                                    measuredWidth = i29;
                                }
                            } else {
                                i4 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z8 = z6 && ((LinearLayout$LayoutParams) b_a2).width == i4;
                            int i30 = this.f;
                            this.f = Math.max(i30, i30 + viewO2.getMeasuredHeight() + ((LinearLayout$LayoutParams) b_a2).topMargin + ((LinearLayout$LayoutParams) b_a2).bottomMargin + n(viewO2));
                            iMax5 = iMax7;
                            z6 = z8;
                        }
                        i27++;
                        i23 = i23;
                    }
                    this.f += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i19);
                    if (z7 && i23 != 1073741824) {
                        for (int i31 = 0; i31 < i3; i31++) {
                            View viewO3 = o(i31);
                            if (viewO3 != null && viewO3.getVisibility() != 8 && ((LinearLayout$LayoutParams) ((b$a) viewO3.getLayoutParams())).weight > BitmapDescriptorFactory.HUE_RED) {
                                viewO3.measure(View$MeasureSpec.makeMeasureSpec(viewO3.getMeasuredWidth(), 1073741824), View$MeasureSpec.makeMeasureSpec(i22, 1073741824));
                            }
                        }
                    }
                }
                if (!z6 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z5) {
                    h(i3, i2);
                    return;
                }
                return;
            }
            float f6 = f;
            View viewO4 = o(iL);
            if (viewO4 == null) {
                this.f += u(iL);
            } else {
                if (viewO4.getVisibility() == 8) {
                    iL += l(viewO4, iL);
                } else {
                    if (p(iL)) {
                        this.f += this.m;
                    }
                    b$a b_a3 = (b$a) viewO4.getLayoutParams();
                    float f7 = ((LinearLayout$LayoutParams) b_a3).weight;
                    float f8 = f6 + f7;
                    if (mode2 == 1073741824 && ((LinearLayout$LayoutParams) b_a3).height == 0 && f7 > BitmapDescriptorFactory.HUE_RED) {
                        int i32 = this.f;
                        this.f = Math.max(i32, ((LinearLayout$LayoutParams) b_a3).topMargin + i32 + ((LinearLayout$LayoutParams) b_a3).bottomMargin);
                        iMax2 = i15;
                        i9 = virtualChildCount;
                        i10 = mode2;
                        z4 = true;
                        view = viewO4;
                        i12 = i16;
                        i11 = i17;
                        z = z3;
                    } else {
                        if (((LinearLayout$LayoutParams) b_a3).height != 0 || f7 <= BitmapDescriptorFactory.HUE_RED) {
                            i6 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout$LayoutParams) b_a3).height = -2;
                            i6 = 0;
                        }
                        if (f8 == BitmapDescriptorFactory.HUE_RED) {
                            int i33 = i17;
                            i8 = this.f;
                            i7 = i33;
                        } else {
                            i7 = i17;
                            i8 = 0;
                        }
                        int i34 = iMax4;
                        i9 = virtualChildCount;
                        i10 = mode2;
                        i11 = i7;
                        i12 = i16;
                        view = viewO4;
                        z = z3;
                        iMax2 = i15;
                        s(view, iL, i, 0, i2, i8);
                        if (i6 != Integer.MIN_VALUE) {
                            ((LinearLayout$LayoutParams) b_a3).height = i6;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i35 = this.f;
                        this.f = Math.max(i35, i35 + measuredHeight2 + ((LinearLayout$LayoutParams) b_a3).topMargin + ((LinearLayout$LayoutParams) b_a3).bottomMargin + n(view));
                        iMax4 = z ? Math.max(measuredHeight2, i34) : i34;
                    }
                    if (i14 >= 0 && i14 == iL + 1) {
                        this.c = this.f;
                    }
                    if (iL < i14 && ((LinearLayout$LayoutParams) b_a3).weight > BitmapDescriptorFactory.HUE_RED) {
                        tl5.a("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        return;
                    }
                    if (mode == 1073741824 || ((LinearLayout$LayoutParams) b_a3).width != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z5 = true;
                    }
                    int i36 = ((LinearLayout$LayoutParams) b_a3).leftMargin + ((LinearLayout$LayoutParams) b_a3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i36;
                    iMax3 = Math.max(i12, measuredWidth2);
                    int i37 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i11, view.getMeasuredState());
                    if (z6) {
                        i13 = iCombineMeasuredStates2;
                        z6 = ((LinearLayout$LayoutParams) b_a3).width == -1;
                        if (((LinearLayout$LayoutParams) b_a3).weight > BitmapDescriptorFactory.HUE_RED) {
                            if (!z2) {
                                i36 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i36);
                        } else {
                            if (!z2) {
                                i36 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i36);
                        }
                        iL += l(view, iL);
                        f = f8;
                        iMax4 = i37;
                        i17 = i13;
                    } else {
                        i13 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout$LayoutParams) b_a3).weight > BitmapDescriptorFactory.HUE_RED) {
                        if (!z2) {
                            i36 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i36);
                    } else {
                        if (!z2) {
                            i36 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i36);
                    }
                    iL += l(view, iL);
                    f = f8;
                    iMax4 = i37;
                    i17 = i13;
                }
                iL++;
                i16 = iMax3;
                i15 = iMax2;
                z3 = z;
                mode2 = i10;
                virtualChildCount = i9;
            }
            iMax2 = i15;
            i9 = virtualChildCount;
            i10 = mode2;
            z = z3;
            f = f6;
            iMax3 = i16;
            iL++;
            i16 = iMax3;
            i15 = iMax2;
            z3 = z;
            mode2 = i10;
            virtualChildCount = i9;
        }
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup$LayoutParams generateLayoutParams(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        return k(viewGroup$LayoutParams);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context) {
        this(context, null);
    }
}
