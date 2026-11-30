package com.google.android.material.tabs;

import android.R$id;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.h24;
import defpackage.p84;
import defpackage.tm;
import defpackage.uk5;
import defpackage.v14;
import defpackage.vm;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TabLayout$f extends LinearLayout {
    public TabLayout$e a;
    public TextView b;
    public ImageView c;
    public View d;
    public tm e;
    public View f;
    public TextView g;
    public ImageView h;
    public Drawable i;
    public int j;
    public final /* synthetic */ TabLayout k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayout$f(TabLayout tabLayout, Context context) {
        super(context);
        this.k = tabLayout;
        this.j = 2;
        s(context);
        va5.p0(this, tabLayout.e, tabLayout.f, tabLayout.g, tabLayout.h);
        setGravity(17);
        setOrientation(!tabLayout.E ? 1 : 0);
        setClickable(true);
        va5.q0(this, mv3.b(getContext(), 1002));
    }

    public static /* synthetic */ void a(TabLayout$f tabLayout$f, View view) {
        tabLayout$f.q(view);
    }

    public static /* synthetic */ void b(TabLayout$f tabLayout$f, Context context) {
        tabLayout$f.s(context);
    }

    public static /* synthetic */ void c(TabLayout$f tabLayout$f, Canvas canvas) {
        tabLayout$f.h(canvas);
    }

    private tm getBadge() {
        return this.e;
    }

    private tm getOrCreateBadge() {
        if (this.e == null) {
            this.e = tm.c(getContext());
        }
        p();
        tm tmVar = this.e;
        if (tmVar != null) {
            return tmVar;
        }
        uk5.a("Unable to create badge");
        return null;
    }

    public final void d(View view) {
        if (view == null) {
            return;
        }
        view.addOnLayoutChangeListener(new TabLayout$f$a(this, view));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.i;
        if ((drawable == null || !drawable.isStateful()) ? false : this.i.setState(drawableState)) {
            invalidate();
            this.k.invalidate();
        }
    }

    public final float e(Layout layout, int i, float f) {
        return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
    }

    public final void f(boolean z) {
        setClipChildren(z);
        setClipToPadding(z);
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(z);
            viewGroup.setClipToPadding(z);
        }
    }

    public final FrameLayout g() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout$LayoutParams(-2, -2));
        return frameLayout;
    }

    public int getContentHeight() {
        View[] viewArr = {this.b, this.c, this.f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.b, this.c, this.f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public TabLayout$e getTab() {
        return this.a;
    }

    public final void h(Canvas canvas) {
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
            this.i.draw(canvas);
        }
    }

    public final FrameLayout i(View view) {
        if ((view == this.c || view == this.b) && vm.a) {
            return (FrameLayout) view.getParent();
        }
        return null;
    }

    public final boolean j() {
        return this.e != null;
    }

    public final void k() {
        ViewGroup viewGroup;
        if (vm.a) {
            FrameLayout frameLayoutG = g();
            addView(frameLayoutG, 0);
            viewGroup = frameLayoutG;
        } else {
            viewGroup = this;
        }
        ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(v14.a, viewGroup, false);
        this.c = imageView;
        viewGroup.addView(imageView, 0);
    }

    public final void l() {
        ViewGroup viewGroup;
        if (vm.a) {
            FrameLayout frameLayoutG = g();
            addView(frameLayoutG);
            viewGroup = frameLayoutG;
        } else {
            viewGroup = this;
        }
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(v14.b, viewGroup, false);
        this.b = textView;
        viewGroup.addView(textView);
    }

    public void m() {
        setTab(null);
        setSelected(false);
    }

    public final void n(View view) {
        if (j() && view != null) {
            f(false);
            vm.a(this.e, view, i(view));
            this.d = view;
        }
    }

    public final void o() {
        if (j()) {
            f(true);
            View view = this.d;
            if (view != null) {
                vm.b(this.e, view);
                this.d = null;
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        tm tmVar = this.e;
        if (tmVar != null && tmVar.isVisible()) {
            accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.e.f()));
        }
        f2 f2VarB0 = f2.b0(accessibilityNodeInfo);
        f2VarB0.T(f2$f.a(0, 1, this.a.g(), 1, false, isSelected()));
        if (isSelected()) {
            f2VarB0.R(false);
            f2VarB0.P(f2$a.i);
        }
        f2VarB0.W(getResources().getString(h24.b));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        Layout layout;
        int size = View$MeasureSpec.getSize(i);
        int mode = View$MeasureSpec.getMode(i);
        int tabMaxWidth = this.k.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View$MeasureSpec.makeMeasureSpec(this.k.v, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.b != null) {
            float f = this.k.r;
            int i3 = this.j;
            ImageView imageView = this.c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.b;
                if (textView != null && textView.getLineCount() > 1) {
                    f = this.k.t;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.b.getTextSize();
            int lineCount = this.b.getLineCount();
            int iD = dy4.d(this.b);
            if (f != textSize || (iD >= 0 && i3 != iD)) {
                if (this.k.D != 1 || f <= textSize || lineCount != 1 || ((layout = this.b.getLayout()) != null && e(layout, 0, f) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                    this.b.setTextSize(0, f);
                    this.b.setMaxLines(i3);
                    super.onMeasure(i, i2);
                }
            }
        }
    }

    public final void p() {
        TabLayout$e tabLayout$e;
        TabLayout$e tabLayout$e2;
        if (j()) {
            if (this.f != null) {
                o();
                return;
            }
            if (this.c != null && (tabLayout$e2 = this.a) != null && tabLayout$e2.f() != null) {
                View view = this.d;
                ImageView imageView = this.c;
                if (view == imageView) {
                    q(imageView);
                    return;
                } else {
                    o();
                    n(this.c);
                    return;
                }
            }
            if (this.b == null || (tabLayout$e = this.a) == null || tabLayout$e.h() != 1) {
                o();
                return;
            }
            View view2 = this.d;
            TextView textView = this.b;
            if (view2 == textView) {
                q(textView);
            } else {
                o();
                n(this.b);
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.a.l();
        return true;
    }

    public final void q(View view) {
        if (j() && view == this.d) {
            vm.c(this.e, view, i(view));
        }
    }

    public final void r() {
        u();
        TabLayout$e tabLayout$e = this.a;
        setSelected(tabLayout$e != null && tabLayout$e.j());
    }

    public final void s(Context context) {
        int i = this.k.u;
        if (i != 0) {
            Drawable drawableB = ic.b(context, i);
            this.i = drawableB;
            if (drawableB != null && drawableB.isStateful()) {
                this.i.setState(getDrawableState());
            }
        } else {
            this.i = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (this.k.n != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateListA = p84.a(this.k.n);
            boolean z = this.k.I;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, z ? null : gradientDrawable2);
        }
        va5.f0(this, rippleDrawable);
        this.k.invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.b;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.f;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(TabLayout$e tabLayout$e) {
        if (tabLayout$e != this.a) {
            this.a = tabLayout$e;
            r();
        }
    }

    public final void t() {
        setOrientation(!this.k.E ? 1 : 0);
        TextView textView = this.g;
        if (textView == null && this.h == null) {
            v(this.b, this.c, true);
        } else {
            v(textView, this.h, false);
        }
    }

    public final void u() {
        ViewParent parent;
        TabLayout$e tabLayout$e = this.a;
        View viewE = tabLayout$e != null ? tabLayout$e.e() : null;
        if (viewE != null) {
            ViewParent parent2 = viewE.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(viewE);
                }
                View view = this.f;
                if (view != null && (parent = view.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f);
                }
                addView(viewE);
            }
            this.f = viewE;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) viewE.findViewById(R$id.text1);
            this.g = textView2;
            if (textView2 != null) {
                this.j = dy4.d(textView2);
            }
            this.h = (ImageView) viewE.findViewById(R$id.icon);
        } else {
            View view2 = this.f;
            if (view2 != null) {
                removeView(view2);
                this.f = null;
            }
            this.g = null;
            this.h = null;
        }
        if (this.f == null) {
            if (this.c == null) {
                k();
            }
            if (this.b == null) {
                l();
                this.j = dy4.d(this.b);
            }
            dy4.n(this.b, TabLayout.a(this.k));
            if (!isSelected() || TabLayout.b(this.k) == -1) {
                dy4.n(this.b, TabLayout.c(this.k));
            } else {
                dy4.n(this.b, TabLayout.b(this.k));
            }
            ColorStateList colorStateList = this.k.l;
            if (colorStateList != null) {
                this.b.setTextColor(colorStateList);
            }
            v(this.b, this.c, true);
            p();
            d(this.c);
            d(this.b);
        } else {
            TextView textView3 = this.g;
            if (textView3 != null || this.h != null) {
                v(textView3, this.h, false);
            }
        }
        if (tabLayout$e == null || TextUtils.isEmpty(TabLayout$e.c(tabLayout$e))) {
            return;
        }
        setContentDescription(TabLayout$e.c(tabLayout$e));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final void v(TextView textView, ImageView imageView, boolean z) {
        boolean z2;
        TabLayout$e tabLayout$e = this.a;
        Drawable drawableMutate = (tabLayout$e == null || tabLayout$e.f() == null) ? null : n31.p(this.a.f()).mutate();
        if (drawableMutate != null) {
            n31.n(drawableMutate, this.k.m);
            PorterDuff$Mode porterDuff$Mode = this.k.q;
            if (porterDuff$Mode != null) {
                n31.o(drawableMutate, porterDuff$Mode);
            }
        }
        TabLayout$e tabLayout$e2 = this.a;
        CharSequence charSequenceI = tabLayout$e2 != null ? tabLayout$e2.i() : null;
        if (imageView != null) {
            if (drawableMutate != null) {
                imageView.setImageDrawable(drawableMutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequenceI);
        if (textView != null) {
            if (!zIsEmpty) {
                z2 = TabLayout$e.b(this.a) == 1;
            }
            textView.setText(!zIsEmpty ? charSequenceI : null);
            textView.setVisibility(z2 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
        } else {
            z2 = false;
        }
        if (z && imageView != null) {
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) imageView.getLayoutParams();
            int iA = (z2 && imageView.getVisibility() == 0) ? (int) lc5.a(getContext(), 8) : 0;
            if (this.k.E) {
                if (iA != mr2.a(viewGroup$MarginLayoutParams)) {
                    mr2.c(viewGroup$MarginLayoutParams, iA);
                    viewGroup$MarginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(viewGroup$MarginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iA != viewGroup$MarginLayoutParams.bottomMargin) {
                viewGroup$MarginLayoutParams.bottomMargin = iA;
                mr2.c(viewGroup$MarginLayoutParams, 0);
                imageView.setLayoutParams(viewGroup$MarginLayoutParams);
                imageView.requestLayout();
            }
        }
        TabLayout$e tabLayout$e3 = this.a;
        CharSequence charSequenceC = tabLayout$e3 != null ? TabLayout$e.c(tabLayout$e3) : null;
        if (zIsEmpty) {
            charSequenceI = charSequenceC;
        }
        w05.a(this, charSequenceI);
    }
}
