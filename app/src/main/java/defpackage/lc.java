package defpackage;

import android.R$attr;
import android.R$layout;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$MeasureSpec;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc extends Spinner {
    public static final int[] i = {R$attr.spinnerMode};
    public final fb a;
    public final Context b;
    public js1 c;
    public SpinnerAdapter d;
    public final boolean e;
    public lc$j f;
    public int g;
    public final Rect h;

    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    public lc(Context context, AttributeSet attributeSet, int i2, int i3, Resources$Theme resources$Theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrP;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i2);
        this.h = new Rect();
        qy4.a(this, getContext());
        tz4 tz4VarU = tz4.u(context, attributeSet, a34.r2, i2, 0);
        this.a = new fb(this);
        if (resources$Theme != null) {
            this.b = new ok0(context, resources$Theme);
        } else {
            int iM = tz4VarU.m(a34.w2, 0);
            if (iM != 0) {
                this.b = new ok0(context, iM);
            } else {
                this.b = context;
            }
        }
        TypedArray typedArray = null;
        if (i3 == -1) {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i, i2, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception unused) {
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i3 != 0) {
                        lc$f lc_f = new lc$f(this);
                        this.f = lc_f;
                        lc_f.g(tz4VarU.n(a34.u2));
                    } else if (i3 == 1) {
                        lc$h lc_h = new lc$h(this, this.b, attributeSet, i2);
                        tz4 tz4VarU2 = tz4.u(this.b, attributeSet, a34.r2, i2, 0);
                        this.g = tz4VarU2.l(a34.v2, -2);
                        lc_h.p(tz4VarU2.f(a34.t2));
                        lc_h.g(tz4VarU.n(a34.u2));
                        tz4VarU2.v();
                        this.f = lc_h;
                        this.c = new lc$a(this, this, lc_h);
                    }
                    charSequenceArrP = tz4VarU.p(a34.s2);
                    if (charSequenceArrP != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R$layout.simple_spinner_item, charSequenceArrP);
                        arrayAdapter.setDropDownViewResource(y14.s);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    tz4VarU.v();
                    this.e = true;
                    spinnerAdapter = this.d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.d = null;
                    }
                    this.a.e(attributeSet, i2);
                } catch (Throwable th) {
                    th = th;
                    typedArray = typedArrayObtainStyledAttributes;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                typedArrayObtainStyledAttributes = null;
            } catch (Throwable th2) {
                th = th2;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i3 != 0) {
            lc$f lc_f2 = new lc$f(this);
            this.f = lc_f2;
            lc_f2.g(tz4VarU.n(a34.u2));
        } else if (i3 == 1) {
            lc$h lc_h2 = new lc$h(this, this.b, attributeSet, i2);
            tz4 tz4VarU3 = tz4.u(this.b, attributeSet, a34.r2, i2, 0);
            this.g = tz4VarU3.l(a34.v2, -2);
            lc_h2.p(tz4VarU3.f(a34.t2));
            lc_h2.g(tz4VarU.n(a34.u2));
            tz4VarU3.v();
            this.f = lc_h2;
            this.c = new lc$a(this, this, lc_h2);
        }
        charSequenceArrP = tz4VarU.p(a34.s2);
        if (charSequenceArrP != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R$layout.simple_spinner_item, charSequenceArrP);
            arrayAdapter2.setDropDownViewResource(y14.s);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        tz4VarU.v();
        this.e = true;
        spinnerAdapter = this.d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.d = null;
        }
        this.a.e(attributeSet, i2);
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View$MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View$MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup$LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.h);
        Rect rect = this.h;
        return iMax2 + rect.left + rect.right;
    }

    public void b() {
        this.f.j(lc$d.b(this), lc$d.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        lc$j lc_j = this.f;
        return lc_j != null ? lc_j.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        lc$j lc_j = this.f;
        return lc_j != null ? lc_j.k() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f != null ? this.g : super.getDropDownWidth();
    }

    public final lc$j getInternalPopup() {
        return this.f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        lc$j lc_j = this.f;
        return lc_j != null ? lc_j.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        lc$j lc_j = this.f;
        return lc_j != null ? lc_j.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        fb fbVar = this.a;
        if (fbVar != null) {
            return fbVar.c();
        }
        return null;
    }

    public PorterDuff$Mode getSupportBackgroundTintMode() {
        fb fbVar = this.a;
        if (fbVar != null) {
            return fbVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc$j lc_j = this.f;
        if (lc_j == null || !lc_j.a()) {
            return;
        }
        this.f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f == null || View$MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View$MeasureSpec.getSize(i2)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        lc$i lc_i = (lc$i) parcelable;
        super.onRestoreInstanceState(lc_i.getSuperState());
        if (!lc_i.a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new lc$b(this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        lc$i lc_i = new lc$i(super.onSaveInstanceState());
        lc$j lc_j = this.f;
        lc_i.a = lc_j != null && lc_j.a();
        return lc_i;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        js1 js1Var = this.c;
        if (js1Var == null || !js1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        lc$j lc_j = this.f;
        if (lc_j == null) {
            return super.performClick();
        }
        if (lc_j.a()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.e) {
            this.d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f != null) {
            Context context = this.b;
            if (context == null) {
                context = getContext();
            }
            this.f.l(new lc$g(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.g(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        lc$j lc_j = this.f;
        if (lc_j == null) {
            super.setDropDownHorizontalOffset(i2);
        } else {
            lc_j.i(i2);
            this.f.d(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        lc$j lc_j = this.f;
        if (lc_j != null) {
            lc_j.h(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.f != null) {
            this.g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        lc$j lc_j = this.f;
        if (lc_j != null) {
            lc_j.p(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(ic.b(getPopupContext(), i2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        lc$j lc_j = this.f;
        if (lc_j != null) {
            lc_j.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff$Mode porterDuff$Mode) {
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.j(porterDuff$Mode);
        }
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter adapter) {
        setAdapter((SpinnerAdapter) adapter);
    }

    public lc(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, -1);
    }

    public lc(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, attributeSet, i2, i3, null);
    }

    public lc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k04.H);
    }
}
