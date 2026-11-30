package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bc extends ImageView {
    public final fb a;
    public final ac b;
    public boolean c;

    public bc(Context context, AttributeSet attributeSet, int i) {
        super(qz4.b(context), attributeSet, i);
        this.c = false;
        qy4.a(this, getContext());
        fb fbVar = new fb(this);
        this.a = fbVar;
        fbVar.e(attributeSet, i);
        ac acVar = new ac(this);
        this.b = acVar;
        acVar.g(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.b();
        }
        ac acVar = this.b;
        if (acVar != null) {
            acVar.c();
        }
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

    public ColorStateList getSupportImageTintList() {
        ac acVar = this.b;
        if (acVar != null) {
            return acVar.d();
        }
        return null;
    }

    public PorterDuff$Mode getSupportImageTintMode() {
        ac acVar = this.b;
        if (acVar != null) {
            return acVar.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.b.f() && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        ac acVar = this.b;
        if (acVar != null) {
            acVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ac acVar = this.b;
        if (acVar != null && drawable != null && !this.c) {
            acVar.h(drawable);
        }
        super.setImageDrawable(drawable);
        ac acVar2 = this.b;
        if (acVar2 != null) {
            acVar2.c();
            if (this.c) {
                return;
            }
            this.b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ac acVar = this.b;
        if (acVar != null) {
            acVar.i(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ac acVar = this.b;
        if (acVar != null) {
            acVar.c();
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        ac acVar = this.b;
        if (acVar != null) {
            acVar.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff$Mode porterDuff$Mode) {
        ac acVar = this.b;
        if (acVar != null) {
            acVar.k(porterDuff$Mode);
        }
    }

    public bc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bc(Context context) {
        this(context, null);
    }
}
