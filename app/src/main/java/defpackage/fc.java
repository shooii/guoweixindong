package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fc extends RadioButton implements uz4 {
    public final lb a;
    public final fb b;
    public final nc c;
    public xb d;

    public fc(Context context, AttributeSet attributeSet, int i) {
        super(qz4.b(context), attributeSet, i);
        qy4.a(this, getContext());
        lb lbVar = new lb(this);
        this.a = lbVar;
        lbVar.e(attributeSet, i);
        fb fbVar = new fb(this);
        this.b = fbVar;
        fbVar.e(attributeSet, i);
        nc ncVar = new nc(this);
        this.c = ncVar;
        ncVar.m(attributeSet, i);
        getEmojiTextViewHelper().b(attributeSet, i);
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

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.b();
        }
        nc ncVar = this.c;
        if (ncVar != null) {
            ncVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        lb lbVar = this.a;
        return lbVar != null ? lbVar.b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        fb fbVar = this.b;
        if (fbVar != null) {
            return fbVar.c();
        }
        return null;
    }

    public PorterDuff$Mode getSupportBackgroundTintMode() {
        fb fbVar = this.b;
        if (fbVar != null) {
            return fbVar.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        lb lbVar = this.a;
        if (lbVar != null) {
            return lbVar.c();
        }
        return null;
    }

    public PorterDuff$Mode getSupportButtonTintMode() {
        lb lbVar = this.a;
        if (lbVar != null) {
            return lbVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.j();
    }

    public PorterDuff$Mode getSupportCompoundDrawablesTintMode() {
        return this.c.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(ic.b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.c;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        nc ncVar = this.c;
        if (ncVar != null) {
            ncVar.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff$Mode porterDuff$Mode) {
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.j(porterDuff$Mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        lb lbVar = this.a;
        if (lbVar != null) {
            lbVar.g(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff$Mode porterDuff$Mode) {
        lb lbVar = this.a;
        if (lbVar != null) {
            lbVar.h(porterDuff$Mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.c.w(colorStateList);
        this.c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff$Mode porterDuff$Mode) {
        this.c.x(porterDuff$Mode);
        this.c.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        lb lbVar = this.a;
        if (lbVar != null) {
            lbVar.f();
        }
    }

    public fc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k04.D);
    }
}
