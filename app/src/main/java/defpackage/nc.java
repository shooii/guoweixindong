package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources$NotFoundException;
import android.graphics.PorterDuff$Mode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nc {
    public final TextView a;
    public rz4 b;
    public rz4 c;
    public rz4 d;
    public rz4 e;
    public rz4 f;
    public rz4 g;
    public rz4 h;
    public final pc i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public nc(TextView textView) {
        this.a = textView;
        this.i = new pc(textView);
    }

    public static rz4 d(Context context, ub ubVar, int i) {
        ColorStateList colorStateListF = ubVar.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        rz4 rz4Var = new rz4();
        rz4Var.d = true;
        rz4Var.a = colorStateListF;
        return rz4Var;
    }

    public void A(int i, float f) {
        if (mc5.b || l()) {
            return;
        }
        B(i, f);
    }

    public final void B(int i, float f) {
        this.i.t(i, f);
    }

    public final void C(Context context, tz4 tz4Var) {
        String strN;
        this.j = tz4Var.j(a34.A2, this.j);
        int iJ = tz4Var.j(a34.D2, -1);
        this.k = iJ;
        if (iJ != -1) {
            this.j &= 2;
        }
        if (!tz4Var.r(a34.C2) && !tz4Var.r(a34.E2)) {
            if (tz4Var.r(a34.z2)) {
                this.m = false;
                int iJ2 = tz4Var.j(a34.z2, 1);
                if (iJ2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (iJ2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (iJ2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i = tz4Var.r(a34.E2) ? a34.E2 : a34.C2;
        int i2 = this.k;
        int i3 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = tz4Var.i(i, this.j, new nc$a(this, i2, i3, new WeakReference(this.a)));
                if (typefaceI != null) {
                    if (this.k != -1) {
                        this.l = nc$f.a(Typeface.create(typefaceI, 0), this.k, (this.j & 2) != 0);
                    } else {
                        this.l = typefaceI;
                    }
                }
                this.m = this.l == null;
            } catch (Resources$NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strN = tz4Var.n(i)) == null) {
            return;
        }
        if (this.k != -1) {
            this.l = nc$f.a(Typeface.create(strN, 0), this.k, (this.j & 2) != 0);
        } else {
            this.l = Typeface.create(strN, this.j);
        }
    }

    public final void a(Drawable drawable, rz4 rz4Var) {
        if (drawable == null || rz4Var == null) {
            return;
        }
        ub.i(drawable, rz4Var, this.a.getDrawableState());
    }

    public void b() {
        if (this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] drawableArrA = nc$c.a(this.a);
        a(drawableArrA[0], this.f);
        a(drawableArrA[2], this.g);
    }

    public void c() {
        this.i.a();
    }

    public int e() {
        return this.i.f();
    }

    public int f() {
        return this.i.g();
    }

    public int g() {
        return this.i.h();
    }

    public int[] h() {
        return this.i.i();
    }

    public int i() {
        return this.i.j();
    }

    public ColorStateList j() {
        rz4 rz4Var = this.h;
        if (rz4Var != null) {
            return rz4Var.a;
        }
        return null;
    }

    public PorterDuff$Mode k() {
        rz4 rz4Var = this.h;
        if (rz4Var != null) {
            return rz4Var.b;
        }
        return null;
    }

    public boolean l() {
        return this.i.n();
    }

    public void m(AttributeSet attributeSet, int i) {
        boolean zA;
        boolean z;
        String strN;
        String strN2;
        Context context = this.a.getContext();
        ub ubVarB = ub.b();
        tz4 tz4VarU = tz4.u(context, attributeSet, a34.V, i, 0);
        TextView textView = this.a;
        va5.b0(textView, textView.getContext(), a34.V, attributeSet, tz4VarU.q(), i, 0);
        int iM = tz4VarU.m(a34.W, -1);
        if (tz4VarU.r(a34.Z)) {
            this.b = d(context, ubVarB, tz4VarU.m(a34.Z, 0));
        }
        if (tz4VarU.r(a34.X)) {
            this.c = d(context, ubVarB, tz4VarU.m(a34.X, 0));
        }
        if (tz4VarU.r(a34.a0)) {
            this.d = d(context, ubVarB, tz4VarU.m(a34.a0, 0));
        }
        if (tz4VarU.r(a34.Y)) {
            this.e = d(context, ubVarB, tz4VarU.m(a34.Y, 0));
        }
        if (tz4VarU.r(a34.b0)) {
            this.f = d(context, ubVarB, tz4VarU.m(a34.b0, 0));
        }
        if (tz4VarU.r(a34.c0)) {
            this.g = d(context, ubVarB, tz4VarU.m(a34.c0, 0));
        }
        tz4VarU.v();
        boolean z2 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z3 = true;
        if (iM != -1) {
            tz4 tz4VarS = tz4.s(context, iM, a34.x2);
            if (z2 || !tz4VarS.r(a34.G2)) {
                zA = false;
                z = false;
            } else {
                zA = tz4VarS.a(a34.G2, false);
                z = true;
            }
            C(context, tz4VarS);
            strN = tz4VarS.r(a34.H2) ? tz4VarS.n(a34.H2) : null;
            strN2 = tz4VarS.r(a34.F2) ? tz4VarS.n(a34.F2) : null;
            tz4VarS.v();
        } else {
            zA = false;
            z = false;
            strN = null;
            strN2 = null;
        }
        tz4 tz4VarU2 = tz4.u(context, attributeSet, a34.x2, i, 0);
        if (z2 || !tz4VarU2.r(a34.G2)) {
            z3 = z;
        } else {
            zA = tz4VarU2.a(a34.G2, false);
        }
        if (tz4VarU2.r(a34.H2)) {
            strN = tz4VarU2.n(a34.H2);
        }
        if (tz4VarU2.r(a34.F2)) {
            strN2 = tz4VarU2.n(a34.F2);
        }
        if (tz4VarU2.r(a34.y2) && tz4VarU2.e(a34.y2, -1) == 0) {
            this.a.setTextSize(0, BitmapDescriptorFactory.HUE_RED);
        }
        C(context, tz4VarU2);
        tz4VarU2.v();
        if (!z2 && z3) {
            s(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            int i2 = this.k;
            TextView textView2 = this.a;
            if (i2 == -1) {
                textView2.setTypeface(typeface, this.j);
            } else {
                textView2.setTypeface(typeface);
            }
        }
        if (strN2 != null) {
            nc$e.d(this.a, strN2);
        }
        if (strN != null) {
            nc$d.b(this.a, nc$d.a(strN));
        }
        this.i.o(attributeSet, i);
        if (mc5.b && this.i.j() != 0) {
            int[] iArrI = this.i.i();
            if (iArrI.length > 0) {
                float fA = nc$e.a(this.a);
                TextView textView3 = this.a;
                if (fA != -1.0f) {
                    nc$e.b(textView3, this.i.g(), this.i.f(), this.i.h(), 0);
                } else {
                    nc$e.c(textView3, iArrI, 0);
                }
            }
        }
        tz4 tz4VarT = tz4.t(context, attributeSet, a34.d0);
        int iM2 = tz4VarT.m(a34.l0, -1);
        Drawable drawableC = iM2 != -1 ? ubVarB.c(context, iM2) : null;
        int iM3 = tz4VarT.m(a34.q0, -1);
        Drawable drawableC2 = iM3 != -1 ? ubVarB.c(context, iM3) : null;
        int iM4 = tz4VarT.m(a34.m0, -1);
        Drawable drawableC3 = iM4 != -1 ? ubVarB.c(context, iM4) : null;
        int iM5 = tz4VarT.m(a34.j0, -1);
        Drawable drawableC4 = iM5 != -1 ? ubVarB.c(context, iM5) : null;
        int iM6 = tz4VarT.m(a34.n0, -1);
        Drawable drawableC5 = iM6 != -1 ? ubVarB.c(context, iM6) : null;
        int iM7 = tz4VarT.m(a34.k0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iM7 != -1 ? ubVarB.c(context, iM7) : null);
        if (tz4VarT.r(a34.o0)) {
            dy4.g(this.a, tz4VarT.c(a34.o0));
        }
        if (tz4VarT.r(a34.p0)) {
            dy4.h(this.a, u31.d(tz4VarT.j(a34.p0, -1), null));
        }
        int iE = tz4VarT.e(a34.s0, -1);
        int iE2 = tz4VarT.e(a34.t0, -1);
        int iE3 = tz4VarT.e(a34.u0, -1);
        tz4VarT.v();
        if (iE != -1) {
            dy4.j(this.a, iE);
        }
        if (iE2 != -1) {
            dy4.k(this.a, iE2);
        }
        if (iE3 != -1) {
            dy4.l(this.a, iE3);
        }
    }

    public void n(WeakReference weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zN = va5.N(textView);
                int i = this.j;
                if (zN) {
                    textView.post(new nc$b(this, textView, typeface, i));
                } else {
                    textView.setTypeface(typeface, i);
                }
            }
        }
    }

    public void o(boolean z, int i, int i2, int i3, int i4) {
        if (mc5.b) {
            return;
        }
        c();
    }

    public void p() {
        b();
    }

    public void q(Context context, int i) {
        String strN;
        tz4 tz4VarS = tz4.s(context, i, a34.x2);
        if (tz4VarS.r(a34.G2)) {
            s(tz4VarS.a(a34.G2, false));
        }
        if (tz4VarS.r(a34.y2) && tz4VarS.e(a34.y2, -1) == 0) {
            this.a.setTextSize(0, BitmapDescriptorFactory.HUE_RED);
        }
        C(context, tz4VarS);
        if (tz4VarS.r(a34.F2) && (strN = tz4VarS.n(a34.F2)) != null) {
            nc$e.d(this.a, strN);
        }
        tz4VarS.v();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build$VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        o61.e(editorInfo, textView.getText());
    }

    public void s(boolean z) {
        this.a.setAllCaps(z);
    }

    public void t(int i, int i2, int i3, int i4) {
        this.i.p(i, i2, i3, i4);
    }

    public void u(int[] iArr, int i) {
        this.i.q(iArr, i);
    }

    public void v(int i) {
        this.i.r(i);
    }

    public void w(ColorStateList colorStateList) {
        rz4 rz4Var = this.h;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.h = rz4Var;
        }
        rz4Var.a = colorStateList;
        rz4Var.d = colorStateList != null;
        z();
    }

    public void x(PorterDuff$Mode porterDuff$Mode) {
        rz4 rz4Var = this.h;
        if (rz4Var == null) {
            rz4Var = new rz4();
            this.h = rz4Var;
        }
        rz4Var.b = porterDuff$Mode;
        rz4Var.c = porterDuff$Mode != null;
        z();
    }

    public final void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = nc$c.a(this.a);
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            nc$c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = nc$c.a(this.a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            nc$c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void z() {
        rz4 rz4Var = this.h;
        this.b = rz4Var;
        this.c = rz4Var;
        this.d = rz4Var;
        this.e = rz4Var;
        this.f = rz4Var;
        this.g = rz4Var;
    }
}
