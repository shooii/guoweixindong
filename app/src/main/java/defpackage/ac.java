package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ac {
    public final ImageView a;
    public rz4 b;
    public rz4 c;
    public rz4 d;
    public int e = 0;

    public ac(ImageView imageView) {
        this.a = imageView;
    }

    public final boolean a(Drawable drawable) {
        rz4 rz4Var = this.d;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.d = rz4Var;
        }
        rz4Var.a();
        ColorStateList colorStateListA = v72.a(this.a);
        if (colorStateListA != null) {
            rz4Var.d = true;
            rz4Var.a = colorStateListA;
        }
        PorterDuff$Mode porterDuff$ModeB = v72.b(this.a);
        if (porterDuff$ModeB != null) {
            rz4Var.c = true;
            rz4Var.b = porterDuff$ModeB;
        }
        if (!rz4Var.d && !rz4Var.c) {
            return false;
        }
        ub.i(drawable, rz4Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.e);
        }
    }

    public void c() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            u31.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            rz4 rz4Var = this.c;
            if (rz4Var != null) {
                ub.i(drawable, rz4Var, this.a.getDrawableState());
                return;
            }
            rz4 rz4Var2 = this.b;
            if (rz4Var2 != null) {
                ub.i(drawable, rz4Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList d() {
        rz4 rz4Var = this.c;
        if (rz4Var != null) {
            return rz4Var.a;
        }
        return null;
    }

    public PorterDuff$Mode e() {
        rz4 rz4Var = this.c;
        if (rz4Var != null) {
            return rz4Var.b;
        }
        return null;
    }

    public boolean f() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i) {
        int iM;
        tz4 tz4VarU = tz4.u(this.a.getContext(), attributeSet, a34.M, i, 0);
        ImageView imageView = this.a;
        va5.b0(imageView, imageView.getContext(), a34.M, attributeSet, tz4VarU.q(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (iM = tz4VarU.m(a34.N, -1)) != -1 && (drawable = ic.b(this.a.getContext(), iM)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                u31.b(drawable);
            }
            if (tz4VarU.r(a34.O)) {
                v72.c(this.a, tz4VarU.c(a34.O));
            }
            if (tz4VarU.r(a34.P)) {
                v72.d(this.a, u31.d(tz4VarU.j(a34.P, -1), null));
            }
        } finally {
            tz4VarU.v();
        }
    }

    public void h(Drawable drawable) {
        this.e = drawable.getLevel();
    }

    public void i(int i) {
        ImageView imageView = this.a;
        if (i != 0) {
            Drawable drawableB = ic.b(imageView.getContext(), i);
            if (drawableB != null) {
                u31.b(drawableB);
            }
            this.a.setImageDrawable(drawableB);
        } else {
            imageView.setImageDrawable(null);
        }
        c();
    }

    public void j(ColorStateList colorStateList) {
        rz4 rz4Var = this.c;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.c = rz4Var;
        }
        rz4Var.a = colorStateList;
        rz4Var.d = true;
        c();
    }

    public void k(PorterDuff$Mode porterDuff$Mode) {
        rz4 rz4Var = this.c;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.c = rz4Var;
        }
        rz4Var.b = porterDuff$Mode;
        rz4Var.c = true;
        c();
    }

    public final boolean l() {
        return this.b != null;
    }
}
