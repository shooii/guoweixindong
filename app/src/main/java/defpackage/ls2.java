package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View$MeasureSpec;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.Filterable;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ls2 extends eb {
    public final wl2 e;
    public final AccessibilityManager f;
    public final Rect g;
    public final int h;
    public final float i;
    public int j;
    public ColorStateList k;

    public ls2(Context context, AttributeSet attributeSet, int i) {
        super(ws2.c(context, attributeSet, i, 0), attributeSet, i);
        this.g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = py4.i(context2, attributeSet, o24.V, i, m24.d, new int[0]);
        if (typedArrayI.hasValue(o24.W) && typedArrayI.getInt(o24.W, 0) == 0) {
            setKeyListener(null);
        }
        this.h = typedArrayI.getResourceId(o24.Y, v14.c);
        this.i = typedArrayI.getDimensionPixelOffset(o24.X, s04.l);
        this.j = typedArrayI.getColor(o24.Z, 0);
        this.k = ss2.b(context2, typedArrayI, o24.a0);
        this.f = (AccessibilityManager) context2.getSystemService("accessibility");
        wl2 wl2Var = new wl2(context2);
        this.e = wl2Var;
        wl2Var.J(true);
        wl2Var.D(this);
        wl2Var.I(2);
        wl2Var.l(getAdapter());
        wl2Var.L(new ls2$a(this));
        if (typedArrayI.hasValue(o24.b0)) {
            setSimpleItems(typedArrayI.getResourceId(o24.b0, 0));
        }
        typedArrayI.recycle();
    }

    public static /* synthetic */ wl2 b(ls2 ls2Var) {
        return ls2Var.e;
    }

    public static /* synthetic */ void c(ls2 ls2Var, Object obj) {
        ls2Var.j(obj);
    }

    public static /* synthetic */ int d(ls2 ls2Var) {
        return ls2Var.j;
    }

    public static /* synthetic */ ColorStateList e(ls2 ls2Var) {
        return ls2Var.k;
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public final nx4 f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
        }
        return null;
    }

    public final boolean g() {
        AccessibilityManager accessibilityManager = this.f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        f();
        return super.getHint();
    }

    public float getPopupElevation() {
        return this.i;
    }

    public int getSimpleItemSelectedColor() {
        return this.j;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.k;
    }

    public final int h() {
        getAdapter();
        f();
        return 0;
    }

    public final void i() {
        f();
    }

    public final void j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f();
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View$MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), h()), View$MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.e.l(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        wl2 wl2Var = this.e;
        if (wl2Var != null) {
            wl2Var.p(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView$OnItemSelectedListener adapterView$OnItemSelectedListener) {
        super.setOnItemSelectedListener(adapterView$OnItemSelectedListener);
        this.e.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        i();
    }

    public void setSimpleItemSelectedColor(int i) {
        this.j = i;
        if (getAdapter() instanceof ls2$b) {
            ((ls2$b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.k = colorStateList;
        if (getAdapter() instanceof ls2$b) {
            ((ls2$b) getAdapter()).f();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new ls2$b(this, getContext(), this.h, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.e.m();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    public ls2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i04.b);
    }
}
