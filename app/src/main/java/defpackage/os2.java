package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton$OnCheckedChangeListener;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class os2 extends ib {
    public static final int[] A;
    public static final int[][] B;
    public static final int C;
    public static final int y = m24.j;
    public static final int[] z = {i04.y};
    public final LinkedHashSet e;
    public final LinkedHashSet f;
    public ColorStateList g;
    public boolean h;
    public boolean i;
    public boolean j;
    public CharSequence k;
    public Drawable l;
    public Drawable m;
    public boolean n;
    public ColorStateList o;
    public ColorStateList p;
    public PorterDuff$Mode q;
    public int r;
    public int[] s;
    public boolean t;
    public CharSequence u;
    public CompoundButton$OnCheckedChangeListener v;
    public final ea w;
    public final y9 x;

    static {
        int i = i04.x;
        A = new int[]{i};
        B = new int[][]{new int[]{R$attr.state_enabled, i}, new int[]{R$attr.state_enabled, R$attr.state_checked}, new int[]{R$attr.state_enabled, -16842912}, new int[]{-16842910, R$attr.state_checked}, new int[]{-16842910, -16842912}};
        C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public os2(Context context, AttributeSet attributeSet, int i) {
        int i2 = y;
        super(ws2.c(context, attributeSet, i, i2), attributeSet, i);
        this.e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        this.w = ea.a(getContext(), x04.b);
        this.x = new os2$a(this);
        Context context2 = getContext();
        this.l = vh0.a(this);
        this.o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        tz4 tz4VarJ = py4.j(context2, attributeSet, o24.x0, i, i2, new int[0]);
        this.m = tz4VarJ.f(o24.A0);
        if (this.l != null && py4.g(context2) && b(tz4VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.l = ic.b(context2, x04.a);
            this.n = true;
            if (this.m == null) {
                this.m = ic.b(context2, x04.c);
            }
        }
        this.p = ss2.a(context2, tz4VarJ, o24.B0);
        this.q = lc5.d(tz4VarJ.j(o24.C0, -1), PorterDuff$Mode.SRC_IN);
        this.h = tz4VarJ.a(o24.H0, false);
        this.i = tz4VarJ.a(o24.D0, true);
        this.j = tz4VarJ.a(o24.G0, false);
        this.k = tz4VarJ.o(o24.F0);
        if (tz4VarJ.r(o24.E0)) {
            setCheckedState(tz4VarJ.j(o24.E0, 0));
        }
        tz4VarJ.v();
        d();
    }

    public static /* synthetic */ int[] a(os2 os2Var) {
        return os2Var.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getButtonStateDescription() {
        int i = this.r;
        if (i == 1) {
            return getResources().getString(h24.d);
        }
        return i == 0 ? getResources().getString(h24.f) : getResources().getString(h24.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            return colorStateList;
        }
        int[][] iArr = B;
        int[] iArr2 = new int[iArr.length];
        int iC = ps2.c(this, i04.f);
        int iC2 = ps2.c(this, i04.g);
        int iC3 = ps2.c(this, i04.k);
        int iC4 = ps2.c(this, i04.h);
        iArr2[0] = ps2.e(iC3, iC2, 1.0f);
        iArr2[1] = ps2.e(iC3, iC, 1.0f);
        iArr2[2] = ps2.e(iC3, iC4, 0.54f);
        iArr2[3] = ps2.e(iC3, iC4, 0.38f);
        iArr2[4] = ps2.e(iC3, iC4, 0.38f);
        ColorStateList colorStateList2 = new ColorStateList(iArr, iArr2);
        this.g = colorStateList2;
        return colorStateList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super/*android.widget.CompoundButton*/.getButtonTintList() != null ? super/*android.widget.CompoundButton*/.getButtonTintList() : getSupportButtonTintList();
    }

    public final boolean b(tz4 tz4Var) {
        return tz4Var.m(o24.y0, 0) == C && tz4Var.m(o24.z0, 0) == 0;
    }

    public boolean c() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        this.l = t31.b(this.l, this.o, vh0.c(this));
        this.m = t31.b(this.m, this.p, this.q);
        f();
        g();
        super.setButtonDrawable(t31.a(this.l, this.m));
        refreshDrawableState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        if (Build$VERSION.SDK_INT < 30 || this.u != null) {
            return;
        }
        super/*android.widget.CheckBox*/.setStateDescription(getButtonStateDescription());
    }

    public final void f() {
        ea eaVar;
        if (this.n) {
            ea eaVar2 = this.w;
            if (eaVar2 != null) {
                eaVar2.f(this.x);
                this.w.b(this.x);
            }
            Drawable drawable = this.l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (eaVar = this.w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(f14.a, f14.d, eaVar, false);
            ((AnimatedStateListDrawable) this.l).addTransition(f14.b, f14.d, this.w, false);
        }
    }

    public final void g() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.l;
        if (drawable != null && (colorStateList2 = this.o) != null) {
            n31.n(drawable, colorStateList2);
        }
        Drawable drawable2 = this.m;
        if (drawable2 == null || (colorStateList = this.p) == null) {
            return;
        }
        n31.n(drawable2, colorStateList);
    }

    public Drawable getButtonDrawable() {
        return this.l;
    }

    public Drawable getButtonIconDrawable() {
        return this.m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.p;
    }

    public PorterDuff$Mode getButtonIconTintMode() {
        return this.q;
    }

    public ColorStateList getButtonTintList() {
        return this.o;
    }

    public int getCheckedState() {
        return this.r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.k;
    }

    public boolean isChecked() {
        return this.r == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.h && this.o == null && this.p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        if (c()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A);
        }
        this.s = t31.d(iArrOnCreateDrawableState);
        h();
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.i || !TextUtils.isEmpty(getText()) || (drawableA = vh0.a(this)) == null) {
            super/*android.view.View*/.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (lc5.c(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super/*android.view.View*/.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            n31.k(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && c()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.k));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof os2$b)) {
            super/*android.view.View*/.onRestoreInstanceState(parcelable);
            return;
        }
        os2$b os2_b = (os2$b) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(os2_b.getSuperState());
        setCheckedState(os2_b.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Parcelable onSaveInstanceState() {
        os2$b os2_b = new os2$b(super/*android.view.View*/.onSaveInstanceState());
        os2_b.a = getCheckedState();
        return os2_b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonDrawable(int i) {
        setButtonDrawable(ic.b(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.m = drawable;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(ic.b(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.p == colorStateList) {
            return;
        }
        this.p = colorStateList;
        d();
    }

    public void setButtonIconTintMode(PorterDuff$Mode porterDuff$Mode) {
        if (this.q == porterDuff$Mode) {
            return;
        }
        this.q = porterDuff$Mode;
        d();
    }

    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.o == colorStateList) {
            return;
        }
        this.o = colorStateList;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonTintMode(PorterDuff$Mode porterDuff$Mode) {
        setSupportButtonTintMode(porterDuff$Mode);
        d();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.i = z2;
    }

    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckedState(int i) {
        CompoundButton$OnCheckedChangeListener compoundButton$OnCheckedChangeListener;
        if (this.r != i) {
            this.r = i;
            super/*android.widget.CompoundButton*/.setChecked(i == 1);
            refreshDrawableState();
            e();
            if (this.t) {
                return;
            }
            this.t = true;
            LinkedHashSet linkedHashSet = this.f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    ch5.a(it.next());
                    throw null;
                }
            }
            if (this.r != 2 && (compoundButton$OnCheckedChangeListener = this.v) != null) {
                compoundButton$OnCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.t = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnabled(boolean z2) {
        super/*android.view.View*/.setEnabled(z2);
        h();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.k = charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setErrorShown(boolean z2) {
        if (this.j == z2) {
            return;
        }
        this.j = z2;
        refreshDrawableState();
        Iterator it = this.e.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
    }

    public void setOnCheckedChangeListener(CompoundButton$OnCheckedChangeListener compoundButton$OnCheckedChangeListener) {
        this.v = compoundButton$OnCheckedChangeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStateDescription(CharSequence charSequence) {
        this.u = charSequence;
        if (charSequence == null) {
            e();
        } else {
            super/*android.widget.CheckBox*/.setStateDescription(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z2) {
        this.h = z2;
        if (z2) {
            vh0.d(this, getMaterialThemeColorsTintList());
        } else {
            vh0.d(this, (ColorStateList) null);
        }
    }

    public void toggle() {
        setChecked(!isChecked());
    }

    public void setButtonDrawable(Drawable drawable) {
        this.l = drawable;
        this.n = false;
        d();
    }

    public final void h() {
    }

    public os2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i04.e);
    }
}
