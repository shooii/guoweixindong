package com.tbuonomo.viewpagerdotsindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.widget.FrameLayout$LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout$LayoutParams;
import defpackage.h14;
import defpackage.jd1;
import defpackage.lj5;
import defpackage.oh5;
import defpackage.q24;
import defpackage.rn;
import defpackage.rn$b;
import defpackage.rn$c;
import defpackage.x14;
import defpackage.y04;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class WormDotsIndicator extends rn {
    public ImageView i;
    public View j;
    public float k;
    public int l;
    public int m;
    public xl4 n;
    public xl4 o;
    public final LinearLayout p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WormDotsIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        LinearLayout linearLayout = new LinearLayout(context);
        this.p = linearLayout;
        FrameLayout$LayoutParams frameLayout$LayoutParams = new FrameLayout$LayoutParams(-2, -2);
        int iH = h(24);
        setPadding(iH, 0, iH, 0);
        setClipToPadding(false);
        linearLayout.setLayoutParams(frameLayout$LayoutParams);
        linearLayout.setOrientation(0);
        addView(linearLayout);
        this.k = i(2.0f);
        int iA = jd1.a(context);
        this.l = iA;
        this.m = iA;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q24.l);
            typedArrayObtainStyledAttributes.getClass();
            int color = typedArrayObtainStyledAttributes.getColor(q24.m, this.l);
            this.l = color;
            this.m = typedArrayObtainStyledAttributes.getColor(q24.q, color);
            this.k = typedArrayObtainStyledAttributes.getDimension(q24.r, this.k);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (isInEditMode()) {
            e(5);
            addView(z(false));
        }
        B();
    }

    public static /* synthetic */ void u(WormDotsIndicator wormDotsIndicator, int i, View view) {
        y(wormDotsIndicator, i, view);
    }

    public static final /* synthetic */ ImageView v(WormDotsIndicator wormDotsIndicator) {
        return wormDotsIndicator.i;
    }

    public static final /* synthetic */ xl4 w(WormDotsIndicator wormDotsIndicator) {
        return wormDotsIndicator.o;
    }

    public static final /* synthetic */ xl4 x(WormDotsIndicator wormDotsIndicator) {
        return wormDotsIndicator.n;
    }

    public static final void y(WormDotsIndicator wormDotsIndicator, int i, View view) {
        wormDotsIndicator.getClass();
        if (wormDotsIndicator.getDotsClickable()) {
            rn$b pager = wormDotsIndicator.getPager();
            if (i < (pager != null ? pager.getCount() : 0)) {
                rn$b pager2 = wormDotsIndicator.getPager();
                pager2.getClass();
                pager2.a(i, true);
            }
        }
    }

    public final void A(boolean z, View view) {
        Drawable background = view.getBackground();
        if (background == null) {
            lj5.a("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            return;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        if (z) {
            gradientDrawable.setStroke((int) this.k, this.m);
        } else {
            gradientDrawable.setColor(this.l);
        }
        gradientDrawable.setCornerRadius(getDotsCornerRadius());
    }

    public final void B() {
        rn$b pager = getPager();
        if (pager == null || !pager.isEmpty()) {
            ImageView imageView = this.i;
            if (imageView != null && indexOfChild(imageView) != -1) {
                removeView(this.i);
            }
            ViewGroup viewGroupZ = z(false);
            this.j = viewGroupZ;
            viewGroupZ.getClass();
            this.i = (ImageView) viewGroupZ.findViewById(h14.a);
            addView(this.j);
            this.n = new xl4(this.j, i51.m);
            yl4 yl4Var = new yl4(0.0f);
            yl4Var.d(1.0f);
            yl4Var.f(300.0f);
            xl4 xl4Var = this.n;
            xl4Var.getClass();
            xl4Var.n(yl4Var);
            this.o = new xl4(this.j, new WormDotsIndicator$b(this));
            yl4 yl4Var2 = new yl4(0.0f);
            yl4Var2.d(1.0f);
            yl4Var2.f(300.0f);
            xl4 xl4Var2 = this.o;
            xl4Var2.getClass();
            xl4Var2.n(yl4Var2);
        }
    }

    @Override // defpackage.rn
    public void d(int i) {
        ViewGroup viewGroupZ = z(true);
        viewGroupZ.setOnClickListener(new oh5(this, i));
        ArrayList arrayList = this.a;
        View viewFindViewById = viewGroupZ.findViewById(h14.a);
        if (viewFindViewById == null) {
            lj5.a("null cannot be cast to non-null type android.widget.ImageView");
        } else {
            arrayList.add((ImageView) viewFindViewById);
            this.p.addView(viewGroupZ);
        }
    }

    @Override // defpackage.rn
    public cm3 g() {
        return new WormDotsIndicator$a(this);
    }

    @Override // defpackage.rn
    public rn$c getType() {
        return rn$c.WORM;
    }

    @Override // defpackage.rn
    public void l(int i) {
        Object obj = this.a.get(i);
        obj.getClass();
        A(true, (View) obj);
    }

    @Override // defpackage.rn
    public void s() {
        LinearLayout linearLayout = this.p;
        linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
        ArrayList arrayList = this.a;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void setDotIndicatorColor(int i) {
        ImageView imageView = this.i;
        if (imageView != null) {
            this.l = i;
            imageView.getClass();
            A(false, imageView);
        }
    }

    public final void setDotsStrokeWidth(float f) {
        this.k = f;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ImageView imageView = (ImageView) obj;
            imageView.getClass();
            A(true, imageView);
        }
    }

    public final void setStrokeDotsIndicatorColor(int i) {
        this.m = i;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ImageView imageView = (ImageView) obj;
            imageView.getClass();
            A(true, imageView);
        }
    }

    public final ViewGroup z(boolean z) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(x14.a, (ViewGroup) this, false);
        if (viewInflate == null) {
            lj5.a("null cannot be cast to non-null type android.view.ViewGroup");
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.setLayoutDirection(0);
        View viewFindViewById = viewGroup.findViewById(h14.a);
        viewFindViewById.setBackgroundResource(z ? y04.b : y04.a);
        ViewGroup$LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams == null) {
            lj5.a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            return null;
        }
        RelativeLayout$LayoutParams relativeLayout$LayoutParams = (RelativeLayout$LayoutParams) layoutParams;
        int dotsSize = (int) getDotsSize();
        relativeLayout$LayoutParams.height = dotsSize;
        relativeLayout$LayoutParams.width = dotsSize;
        relativeLayout$LayoutParams.addRule(15, -1);
        relativeLayout$LayoutParams.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        A(z, viewFindViewById);
        return viewGroup;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WormDotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ WormDotsIndicator(Context context, AttributeSet attributeSet, int i, int i2, ts0 ts0Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WormDotsIndicator(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
