package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode$Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jb extends CheckedTextView {
    public final kb a;
    public final fb b;
    public final nc c;
    public xb d;

    public jb(Context context, AttributeSet attributeSet, int i) {
        super(qz4.b(context), attributeSet, i);
        qy4.a(this, getContext());
        nc ncVar = new nc(this);
        this.c = ncVar;
        ncVar.m(attributeSet, i);
        ncVar.b();
        fb fbVar = new fb(this);
        this.b = fbVar;
        fbVar.e(attributeSet, i);
        kb kbVar = new kb(this);
        this.a = kbVar;
        kbVar.d(attributeSet, i);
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

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        nc ncVar = this.c;
        if (ncVar != null) {
            ncVar.b();
        }
        fb fbVar = this.b;
        if (fbVar != null) {
            fbVar.b();
        }
        kb kbVar = this.a;
        if (kbVar != null) {
            kbVar.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode$Callback getCustomSelectionActionModeCallback() {
        return dy4.p(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        kb kbVar = this.a;
        if (kbVar != null) {
            return kbVar.b();
        }
        return null;
    }

    public PorterDuff$Mode getSupportCheckMarkTintMode() {
        kb kbVar = this.a;
        if (kbVar != null) {
            return kbVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.j();
    }

    public PorterDuff$Mode getSupportCompoundDrawablesTintMode() {
        return this.c.k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return yb.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(ic.b(getContext(), i));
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode$Callback actionMode$Callback) {
        super.setCustomSelectionActionModeCallback(dy4.q(this, actionMode$Callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        kb kbVar = this.a;
        if (kbVar != null) {
            kbVar.f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff$Mode porterDuff$Mode) {
        kb kbVar = this.a;
        if (kbVar != null) {
            kbVar.g(porterDuff$Mode);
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

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        nc ncVar = this.c;
        if (ncVar != null) {
            ncVar.q(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        kb kbVar = this.a;
        if (kbVar != null) {
            kbVar.e();
        }
    }

    public jb(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k04.p);
    }
}
