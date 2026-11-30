package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.View$MeasureSpec;
import android.widget.LinearLayout;
import android.widget.LinearLayout$LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TabLayout$d extends LinearLayout {
    public ValueAnimator a;
    public int b;
    public final /* synthetic */ TabLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayout$d(TabLayout tabLayout, Context context) {
        super(context);
        this.c = tabLayout;
        this.b = -1;
        setWillNotDraw(false);
    }

    public static /* synthetic */ void a(TabLayout$d tabLayout$d) {
        tabLayout$d.g();
    }

    public static /* synthetic */ void b(TabLayout$d tabLayout$d, View view, View view2, float f) {
        tabLayout$d.j(view, view2, f);
    }

    public void c(int i, int i2) {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null && valueAnimator.isRunning() && this.c.a != i) {
            this.a.cancel();
        }
        k(true, i, i2);
    }

    public boolean d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).getWidth() <= 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int height;
        int iHeight = this.c.o.getBounds().height();
        if (iHeight < 0) {
            iHeight = this.c.o.getIntrinsicHeight();
        }
        int i = this.c.C;
        if (i == 0) {
            height = getHeight() - iHeight;
            iHeight = getHeight();
        } else if (i != 1) {
            height = 0;
            if (i != 2) {
                iHeight = i != 3 ? 0 : getHeight();
            }
        } else {
            height = (getHeight() - iHeight) / 2;
            iHeight = (getHeight() + iHeight) / 2;
        }
        if (this.c.o.getBounds().width() > 0) {
            Rect bounds = this.c.o.getBounds();
            this.c.o.setBounds(bounds.left, height, bounds.right, iHeight);
            this.c.o.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e() {
        TabLayout tabLayout = this.c;
        if (tabLayout.a == -1) {
            tabLayout.a = tabLayout.getSelectedTabPosition();
        }
        f(this.c.a);
    }

    public final void f(int i) {
        if (TabLayout.d(this.c) != 0) {
            return;
        }
        View childAt = getChildAt(i);
        a aVarE = TabLayout.e(this.c);
        TabLayout tabLayout = this.c;
        aVarE.c(tabLayout, childAt, tabLayout.o);
        this.c.a = i;
    }

    public final void g() {
        f(this.c.getSelectedTabPosition());
    }

    public void h(int i, float f) {
        this.c.a = Math.round(i + f);
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.a.cancel();
        }
        j(getChildAt(i), getChildAt(i + 1), f);
    }

    public void i(int i) {
        Rect bounds = this.c.o.getBounds();
        this.c.o.setBounds(bounds.left, 0, bounds.right, i);
        requestLayout();
    }

    public final void j(View view, View view2, float f) {
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = this.c.o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, this.c.o.getBounds().bottom);
        } else {
            a aVarE = TabLayout.e(this.c);
            TabLayout tabLayout = this.c;
            aVarE.d(tabLayout, view, view2, f, tabLayout.o);
        }
        va5.U(this);
    }

    public final void k(boolean z, int i, int i2) {
        TabLayout tabLayout = this.c;
        if (tabLayout.a == i) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i);
        if (childAt2 == null) {
            g();
            return;
        }
        this.c.a = i;
        TabLayout$d$a tabLayout$d$a = new TabLayout$d$a(this, childAt, childAt2);
        if (!z) {
            this.a.removeAllUpdateListeners();
            this.a.addUpdateListener(tabLayout$d$a);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.a = valueAnimator;
        valueAnimator.setInterpolator(TabLayout.f(this.c));
        valueAnimator.setDuration(i2);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(tabLayout$d$a);
        valueAnimator.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            e();
        } else {
            k(false, this.c.getSelectedTabPosition(), -1);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View$MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.c;
        boolean z = true;
        if (tabLayout.A == 1 || tabLayout.D == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) lc5.a(getContext(), 16)) * 2)) {
                boolean z2 = false;
                for (int i4 = 0; i4 < childCount; i4++) {
                    LinearLayout$LayoutParams linearLayout$LayoutParams = (LinearLayout$LayoutParams) getChildAt(i4).getLayoutParams();
                    if (linearLayout$LayoutParams.width != iMax || linearLayout$LayoutParams.weight != 0.0f) {
                        linearLayout$LayoutParams.width = iMax;
                        linearLayout$LayoutParams.weight = 0.0f;
                        z2 = true;
                    }
                }
                z = z2;
            } else {
                TabLayout tabLayout2 = this.c;
                tabLayout2.A = 0;
                tabLayout2.S(false);
            }
            if (z) {
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }
}
