package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources$NotFoundException;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kb {
    public final CheckedTextView a;
    public ColorStateList b = null;
    public PorterDuff$Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;

    public kb(CheckedTextView checkedTextView) {
        this.a = checkedTextView;
    }

    public void a() {
        Drawable drawableA = ea0.a(this.a);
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
                this.a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.b;
    }

    public PorterDuff$Mode c() {
        return this.c;
    }

    public void d(AttributeSet attributeSet, int i) {
        int iM;
        int iM2;
        tz4 tz4VarU = tz4.u(this.a.getContext(), attributeSet, a34.M0, i, 0);
        CheckedTextView checkedTextView = this.a;
        va5.b0(checkedTextView, checkedTextView.getContext(), a34.M0, attributeSet, tz4VarU.q(), i, 0);
        try {
            if (tz4VarU.r(a34.O0) && (iM2 = tz4VarU.m(a34.O0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.a;
                    checkedTextView2.setCheckMarkDrawable(ic.b(checkedTextView2.getContext(), iM2));
                } catch (Resources$NotFoundException unused) {
                    if (tz4VarU.r(a34.N0)) {
                        CheckedTextView checkedTextView3 = this.a;
                        checkedTextView3.setCheckMarkDrawable(ic.b(checkedTextView3.getContext(), iM));
                    }
                }
            } else if (tz4VarU.r(a34.N0) && (iM = tz4VarU.m(a34.N0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.a;
                checkedTextView4.setCheckMarkDrawable(ic.b(checkedTextView4.getContext(), iM));
            }
            if (tz4VarU.r(a34.P0)) {
                ea0.b(this.a, tz4VarU.c(a34.P0));
            }
            if (tz4VarU.r(a34.Q0)) {
                ea0.c(this.a, u31.d(tz4VarU.j(a34.Q0, -1), null));
            }
        } finally {
            tz4VarU.v();
        }
    }

    public void e() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        a();
    }

    public void g(PorterDuff$Mode porterDuff$Mode) {
        this.c = porterDuff$Mode;
        this.e = true;
        a();
    }
}
