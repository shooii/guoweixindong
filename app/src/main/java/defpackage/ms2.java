package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Layout$Alignment;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ms2 extends gb implements Checkable, rg4 {
    public static final int[] p = {R$attr.state_checkable};
    public static final int[] q = {R$attr.state_checked};
    public static final int r = m24.i;
    public final ns2 d;
    public final LinkedHashSet e;
    public PorterDuff$Mode f;
    public ColorStateList g;
    public Drawable h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public ms2(Context context, AttributeSet attributeSet, int i) {
        int i2 = r;
        super(ws2.c(context, attributeSet, i, i2), attributeSet, i);
        this.e = new LinkedHashSet();
        this.m = false;
        this.n = false;
        Context context2 = getContext();
        TypedArray typedArrayI = py4.i(context2, attributeSet, o24.c0, i, i2, new int[0]);
        this.l = typedArrayI.getDimensionPixelSize(o24.p0, 0);
        this.f = lc5.d(typedArrayI.getInt(o24.s0, -1), PorterDuff$Mode.SRC_IN);
        this.g = ss2.b(getContext(), typedArrayI, o24.r0);
        this.h = ss2.d(getContext(), typedArrayI, o24.n0);
        this.o = typedArrayI.getInteger(o24.o0, 1);
        this.i = typedArrayI.getDimensionPixelSize(o24.q0, 0);
        ns2 ns2Var = new ns2(this, og4.b(context2, attributeSet, i, i2).m());
        this.d = ns2Var;
        ns2Var.r(typedArrayI);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.l);
        h(this.h != null);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Layout$Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout$Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout$Alignment.ALIGN_NORMAL : Layout$Alignment.ALIGN_CENTER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Layout$Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout$Alignment.ALIGN_OPPOSITE : Layout$Alignment.ALIGN_NORMAL;
        }
        return Layout$Alignment.ALIGN_CENTER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public boolean a() {
        ns2 ns2Var = this.d;
        return ns2Var != null && ns2Var.p();
    }

    public final boolean b() {
        int i = this.o;
        return i == 3 || i == 4;
    }

    public final boolean c() {
        int i = this.o;
        return i == 1 || i == 2;
    }

    public final boolean d() {
        int i = this.o;
        return i == 16 || i == 32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e() {
        return va5.x(this) == 1;
    }

    public final boolean f() {
        ns2 ns2Var = this.d;
        return (ns2Var == null || ns2Var.o()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        if (c()) {
            dy4.i(this, this.h, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (b()) {
            dy4.i(this, (Drawable) null, (Drawable) null, this.h, (Drawable) null);
        } else if (d()) {
            dy4.i(this, (Drawable) null, this.h, (Drawable) null, (Drawable) null);
        }
    }

    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    public PorterDuff$Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.h;
    }

    public int getIconGravity() {
        return this.o;
    }

    public int getIconPadding() {
        return this.l;
    }

    public int getIconSize() {
        return this.i;
    }

    public ColorStateList getIconTint() {
        return this.g;
    }

    public PorterDuff$Mode getIconTintMode() {
        return this.f;
    }

    public int getInsetBottom() {
        return this.d.c();
    }

    public int getInsetTop() {
        return this.d.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.d.h();
        }
        return null;
    }

    public og4 getShapeAppearanceModel() {
        if (f()) {
            return this.d.i();
        }
        uk5.a("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.d.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.d.k();
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.d.l() : super.getSupportBackgroundTintList();
    }

    public PorterDuff$Mode getSupportBackgroundTintMode() {
        return f() ? this.d.m() : super.getSupportBackgroundTintMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(boolean z) {
        Drawable drawable = this.h;
        if (drawable != null) {
            Drawable drawableMutate = n31.p(drawable).mutate();
            this.h = drawableMutate;
            n31.n(drawableMutate, this.g);
            PorterDuff$Mode porterDuff$Mode = this.f;
            if (porterDuff$Mode != null) {
                n31.o(this.h, porterDuff$Mode);
            }
            int intrinsicWidth = this.i;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.h.getIntrinsicWidth();
            }
            int intrinsicHeight = this.i;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.h.getIntrinsicHeight();
            }
            Drawable drawable2 = this.h;
            int i = this.j;
            int i2 = this.k;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.h.setVisible(true, z);
        }
        if (z) {
            g();
            return;
        }
        Drawable[] drawableArrA = dy4.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((!c() || drawable3 == this.h) && ((!b() || drawable5 == this.h) && (!d() || drawable4 == this.h))) {
            return;
        }
        g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i, int i2) {
        if (this.h == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.j = 0;
                if (this.o == 16) {
                    this.k = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.i;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.h.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.l) - getPaddingBottom()) / 2);
                if (this.k != iMax) {
                    this.k = iMax;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.k = 0;
        Layout$Alignment actualTextAlignment = getActualTextAlignment();
        int i3 = this.o;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && actualTextAlignment == Layout$Alignment.ALIGN_NORMAL) || (i3 == 4 && actualTextAlignment == Layout$Alignment.ALIGN_OPPOSITE))) {
            this.j = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.i;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.h.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - va5.B(this)) - intrinsicWidth) - this.l) - va5.C(this);
        if (actualTextAlignment == Layout$Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.o == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.j != textLayoutWidth) {
            this.j = textLayoutWidth;
            h(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (f()) {
            us2.f(this, this.d.f());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.View*/.onCreateDrawableState(i + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        return iArrOnCreateDrawableState;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ms2$b)) {
            super/*android.view.View*/.onRestoreInstanceState(parcelable);
            return;
        }
        ms2$b ms2_b = (ms2$b) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(ms2_b.a());
        setChecked(ms2_b.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, ms2$b] */
    public Parcelable onSaveInstanceState() {
        ?? ms2_b = new ms2$b(super/*android.view.View*/.onSaveInstanceState());
        ms2_b.c = this.m;
        return ms2_b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean performClick() {
        if (this.d.q()) {
            toggle();
        }
        return super/*android.view.View*/.performClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void refreshDrawableState() {
        super/*android.view.View*/.refreshDrawableState();
        if (this.h != null) {
            if (this.h.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundColor(int i) {
        if (f()) {
            this.d.s(i);
        } else {
            super/*android.view.View*/.setBackgroundColor(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundDrawable(Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.d.t();
            super.setBackgroundDrawable(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? ic.b(getContext(), i) : null);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(PorterDuff$Mode porterDuff$Mode) {
        setSupportBackgroundTintMode(porterDuff$Mode);
    }

    public void setCheckable(boolean z) {
        if (f()) {
            this.d.u(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.m != z) {
            this.m = z;
            refreshDrawableState();
            getParent();
            if (this.n) {
                return;
            }
            this.n = true;
            Iterator it = this.e.iterator();
            if (it.hasNext()) {
                ch5.a(it.next());
                throw null;
            }
            this.n = false;
        }
    }

    public void setCornerRadius(int i) {
        if (f()) {
            this.d.v(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCornerRadiusResource(int i) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(float f) {
        super/*android.view.View*/.setElevation(f);
        if (f()) {
            this.d.f().N(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIcon(Drawable drawable) {
        if (this.h != drawable) {
            this.h = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconGravity(int i) {
        if (this.o != i) {
            this.o = i;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconPadding(int i) {
        if (this.l != i) {
            this.l = i;
            setCompoundDrawablePadding(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconResource(int i) {
        setIcon(i != 0 ? ic.b(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            xm5.a("iconSize cannot be less than 0");
        } else if (this.i != i) {
            this.i = i;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff$Mode porterDuff$Mode) {
        if (this.f != porterDuff$Mode) {
            this.f = porterDuff$Mode;
            h(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconTintResource(int i) {
        setIconTint(ic.a(getContext(), i));
    }

    public void setInsetBottom(int i) {
        this.d.w(i);
    }

    public void setInsetTop(int i) {
        this.d.x(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPressed(boolean z) {
        super/*android.view.View*/.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.d.y(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRippleColorResource(int i) {
        if (f()) {
            setRippleColor(ic.a(getContext(), i));
        }
    }

    @Override // defpackage.rg4
    public void setShapeAppearanceModel(og4 og4Var) {
        if (f()) {
            this.d.z(og4Var);
        } else {
            uk5.a("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (f()) {
            this.d.A(z);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.d.B(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeColorResource(int i) {
        if (f()) {
            setStrokeColor(ic.a(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (f()) {
            this.d.C(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidthResource(int i) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.d.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff$Mode porterDuff$Mode) {
        if (f()) {
            this.d.E(porterDuff$Mode);
        } else {
            super.setSupportBackgroundTintMode(porterDuff$Mode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextAlignment(int i) {
        super/*android.view.View*/.setTextAlignment(i);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.d.F(z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.m);
    }

    public void setOnPressedChangeListenerInternal(ms2$a ms2_a) {
    }

    public ms2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i04.r);
    }
}
