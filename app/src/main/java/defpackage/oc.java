package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode$Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oc extends TextView {
    public final fb a;
    public final nc b;
    public final mc c;
    public xb d;
    public boolean e;
    public oc$a f;
    public Future g;

    public oc(Context context, AttributeSet attributeSet, int i) {
        super(qz4.b(context), attributeSet, i);
        this.e = false;
        this.f = null;
        qy4.a(this, getContext());
        fb fbVar = new fb(this);
        this.a = fbVar;
        fbVar.e(attributeSet, i);
        nc ncVar = new nc(this);
        this.b = ncVar;
        ncVar.m(attributeSet, i);
        ncVar.b();
        this.c = new mc(this);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    public static /* synthetic */ int e(oc ocVar) {
        return super.getAutoSizeMaxTextSize();
    }

    public static /* synthetic */ void f(oc ocVar, int i) {
        super.setFirstBaselineToTopHeight(i);
    }

    public static /* synthetic */ int g(oc ocVar) {
        return super.getAutoSizeMinTextSize();
    }

    private xb getEmojiTextViewHelper() {
        xb xbVar = this.d;
        if (xbVar != null) {
            return xbVar;
        }
        xb xbVar2 = new xb(this);
        this.d = xbVar2;
        return xbVar2;
    }

    public static /* synthetic */ void h(oc ocVar, int i) {
        super.setLastBaselineToBottomHeight(i);
    }

    public static /* synthetic */ int i(oc ocVar) {
        return super.getAutoSizeStepGranularity();
    }

    public static /* synthetic */ int[] j(oc ocVar) {
        return super.getAutoSizeTextAvailableSizes();
    }

    public static /* synthetic */ int k(oc ocVar) {
        return super.getAutoSizeTextType();
    }

    public static /* synthetic */ TextClassifier l(oc ocVar) {
        return super.getTextClassifier();
    }

    public static /* synthetic */ void m(oc ocVar, int i, int i2, int i3, int i4) {
        super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    public static /* synthetic */ void n(oc ocVar, int[] iArr, int i) {
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    public static /* synthetic */ void o(oc ocVar, int i) {
        super.setAutoSizeTextTypeWithDefaults(i);
    }

    public static /* synthetic */ void p(oc ocVar, TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.b();
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (mc5.b) {
            return getSuperCaller().g();
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            return ncVar.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (mc5.b) {
            return getSuperCaller().d();
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            return ncVar.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (mc5.b) {
            return getSuperCaller().k();
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            return ncVar.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (mc5.b) {
            return getSuperCaller().e();
        }
        nc ncVar = this.b;
        return ncVar != null ? ncVar.h() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (mc5.b) {
            return getSuperCaller().c() == 1 ? 1 : 0;
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            return ncVar.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode$Callback getCustomSelectionActionModeCallback() {
        return dy4.p(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return dy4.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return dy4.c(this);
    }

    public oc$a getSuperCaller() {
        oc$a oc_a = this.f;
        if (oc_a != null) {
            return oc_a;
        }
        oc$c oc_c = new oc$c(this);
        this.f = oc_c;
        return oc_c;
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.j();
    }

    public PorterDuff$Mode getSupportCompoundDrawablesTintMode() {
        return this.b.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        q();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().f();
    }

    public aw3$a getTextMetricsParamsCompat() {
        return dy4.f(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return yb.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        q();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        nc ncVar = this.b;
        if (ncVar == null || mc5.b || !ncVar.l()) {
            return;
        }
        this.b.c();
    }

    public final void q() {
        Future future = this.g;
        if (future != null) {
            try {
                this.g = null;
                ch5.a(future.get());
                dy4.m(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (mc5.b) {
            getSuperCaller().i(i, i2, i3, i4);
            return;
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.t(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (mc5.b) {
            getSuperCaller().a(iArr, i);
            return;
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.u(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (mc5.b) {
            getSuperCaller().l(i);
            return;
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.v(i);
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
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? ic.b(context, i) : null, i2 != 0 ? ic.b(context, i2) : null, i3 != 0 ? ic.b(context, i3) : null, i4 != 0 ? ic.b(context, i4) : null);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? ic.b(context, i) : null, i2 != 0 ? ic.b(context, i2) : null, i3 != 0 ? ic.b(context, i3) : null, i4 != 0 ? ic.b(context, i4) : null);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode$Callback actionMode$Callback) {
        super.setCustomSelectionActionModeCallback(dy4.q(this, actionMode$Callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        getSuperCaller().j(i);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        getSuperCaller().b(i);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        dy4.l(this, i);
    }

    public void setPrecomputedText(aw3 aw3Var) {
        dy4.m(this, aw3Var);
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.b.w(colorStateList);
        this.b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff$Mode porterDuff$Mode) {
        this.b.x(porterDuff$Mode);
        this.b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().h(textClassifier);
    }

    public void setTextFuture(Future<aw3> future) {
        this.g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(aw3$a aw3_a) {
        dy4.o(this, aw3_a);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (mc5.b) {
            super.setTextSize(i, f);
            return;
        }
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.A(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.e) {
            return;
        }
        Typeface typefaceA = (typeface == null || i <= 0) ? null : f55.a(getContext(), typeface, i);
        this.e = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.e = false;
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.b;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    public oc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textViewStyle);
    }

    public oc(Context context) {
        this(context, null);
    }
}
