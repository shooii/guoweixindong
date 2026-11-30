package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fb {
    public final View a;
    public rz4 d;
    public rz4 e;
    public rz4 f;
    public int c = -1;
    public final ub b = ub.b();

    public fb(View view) {
        this.a = view;
    }

    public final boolean a(Drawable drawable) {
        rz4 rz4Var = this.f;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.f = rz4Var;
        }
        rz4Var.a();
        ColorStateList colorStateListP = va5.p(this.a);
        if (colorStateListP != null) {
            rz4Var.d = true;
            rz4Var.a = colorStateListP;
        }
        PorterDuff$Mode porterDuff$ModeQ = va5.q(this.a);
        if (porterDuff$ModeQ != null) {
            rz4Var.c = true;
            rz4Var.b = porterDuff$ModeQ;
        }
        if (!rz4Var.d && !rz4Var.c) {
            return false;
        }
        ub.i(drawable, rz4Var, this.a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            rz4 rz4Var = this.e;
            if (rz4Var != null) {
                ub.i(background, rz4Var, this.a.getDrawableState());
                return;
            }
            rz4 rz4Var2 = this.d;
            if (rz4Var2 != null) {
                ub.i(background, rz4Var2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        rz4 rz4Var = this.e;
        if (rz4Var != null) {
            return rz4Var.a;
        }
        return null;
    }

    public PorterDuff$Mode d() {
        rz4 rz4Var = this.e;
        if (rz4Var != null) {
            return rz4Var.b;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i) {
        tz4 tz4VarU = tz4.u(this.a.getContext(), attributeSet, a34.p3, i, 0);
        View view = this.a;
        va5.b0(view, view.getContext(), a34.p3, attributeSet, tz4VarU.q(), i, 0);
        try {
            if (tz4VarU.r(a34.q3)) {
                this.c = tz4VarU.m(a34.q3, -1);
                ColorStateList colorStateListF = this.b.f(this.a.getContext(), this.c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (tz4VarU.r(a34.r3)) {
                va5.g0(this.a, tz4VarU.c(a34.r3));
            }
            if (tz4VarU.r(a34.s3)) {
                va5.h0(this.a, u31.d(tz4VarU.j(a34.s3, -1), null));
            }
        } finally {
            tz4VarU.v();
        }
    }

    public void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    public void g(int i) {
        this.c = i;
        ub ubVar = this.b;
        h(ubVar != null ? ubVar.f(this.a.getContext(), i) : null);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            rz4 rz4Var = this.d;
            if (rz4Var == null) {
                rz4Var = new rz4();
                this.d = rz4Var;
            }
            rz4Var.a = colorStateList;
            rz4Var.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        rz4 rz4Var = this.e;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.e = rz4Var;
        }
        rz4Var.a = colorStateList;
        rz4Var.d = true;
        b();
    }

    public void j(PorterDuff$Mode porterDuff$Mode) {
        rz4 rz4Var = this.e;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.e = rz4Var;
        }
        rz4Var.b = porterDuff$Mode;
        rz4Var.c = true;
        b();
    }

    public final boolean k() {
        return this.d != null;
    }
}
