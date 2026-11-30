package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources$NotFoundException;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lb {
    public final CompoundButton a;
    public ColorStateList b = null;
    public PorterDuff$Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public lb(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    public void a() {
        Drawable drawableA = vh0.a(this.a);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = n31.p(drawableA).mutate();
                if (this.d) {
                    n31.n(drawableMutate, this.b);
                }
                if (this.e) {
                    n31.o(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList c() {
        return this.b;
    }

    public PorterDuff$Mode d() {
        return this.c;
    }

    public void e(AttributeSet attributeSet, int i) {
        int iM;
        int iM2;
        tz4 tz4VarU = tz4.u(this.a.getContext(), attributeSet, a34.R0, i, 0);
        CompoundButton compoundButton = this.a;
        va5.b0(compoundButton, compoundButton.getContext(), a34.R0, attributeSet, tz4VarU.q(), i, 0);
        try {
            if (tz4VarU.r(a34.T0) && (iM2 = tz4VarU.m(a34.T0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.a;
                    compoundButton2.setButtonDrawable(ic.b(compoundButton2.getContext(), iM2));
                } catch (Resources$NotFoundException unused) {
                    if (tz4VarU.r(a34.S0)) {
                        CompoundButton compoundButton3 = this.a;
                        compoundButton3.setButtonDrawable(ic.b(compoundButton3.getContext(), iM));
                    }
                }
            } else if (tz4VarU.r(a34.S0) && (iM = tz4VarU.m(a34.S0, 0)) != 0) {
                CompoundButton compoundButton4 = this.a;
                compoundButton4.setButtonDrawable(ic.b(compoundButton4.getContext(), iM));
            }
            if (tz4VarU.r(a34.U0)) {
                vh0.d(this.a, tz4VarU.c(a34.U0));
            }
            if (tz4VarU.r(a34.V0)) {
                vh0.e(this.a, u31.d(tz4VarU.j(a34.V0, -1), null));
            }
        } finally {
            tz4VarU.v();
        }
    }

    public void f() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void g(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void h(PorterDuff$Mode porterDuff$Mode) {
        this.c = porterDuff$Mode;
        this.e = true;
        a();
    }

    public int b(int i) {
        return i;
    }
}
