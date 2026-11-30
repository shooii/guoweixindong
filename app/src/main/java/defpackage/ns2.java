package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ns2 {
    public static final boolean u = true;
    public static final boolean v = false;
    public final ms2 a;
    public og4 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff$Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public boolean q;
    public LayerDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public ns2(ms2 ms2Var, og4 og4Var) {
        this.a = ms2Var;
        this.b = og4Var;
    }

    public void A(boolean z) {
        this.n = z;
        J();
    }

    public void B(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            J();
        }
    }

    public void C(int i) {
        if (this.h != i) {
            this.h = i;
            J();
        }
    }

    public void D(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            if (f() != null) {
                n31.n(f(), this.j);
            }
        }
    }

    public void E(PorterDuff$Mode porterDuff$Mode) {
        if (this.i != porterDuff$Mode) {
            this.i = porterDuff$Mode;
            if (f() == null || this.i == null) {
                return;
            }
            n31.o(f(), this.i);
        }
    }

    public void F(boolean z) {
        this.r = z;
    }

    public final void G(int i, int i2) {
        int iC = va5.C(this.a);
        int paddingTop = this.a.getPaddingTop();
        int iB = va5.B(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            H();
        }
        va5.p0(this.a, iC, (paddingTop + i) - i3, iB, (paddingBottom + i2) - i4);
    }

    public final void H() {
        this.a.setInternalBackground(a());
        ts2 ts2VarF = f();
        if (ts2VarF != null) {
            ts2VarF.N(this.t);
            ts2VarF.setState(this.a.getDrawableState());
        }
    }

    public final void I(og4 og4Var) {
        if (v && !this.o) {
            int iC = va5.C(this.a);
            int paddingTop = this.a.getPaddingTop();
            int iB = va5.B(this.a);
            int paddingBottom = this.a.getPaddingBottom();
            H();
            va5.p0(this.a, iC, paddingTop, iB, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(og4Var);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(og4Var);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(og4Var);
        }
    }

    public final void J() {
        ts2 ts2VarF = f();
        ts2 ts2VarN = n();
        if (ts2VarF != null) {
            ts2VarF.S(this.h, this.k);
            if (ts2VarN != null) {
                ts2VarN.R(this.h, this.n ? ps2.c(this.a, i04.k) : 0);
            }
        }
    }

    public final InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.c, this.e, this.d, this.f);
    }

    public final Drawable a() {
        ts2 ts2Var = new ts2(this.b);
        ts2Var.E(this.a.getContext());
        n31.n(ts2Var, this.j);
        PorterDuff$Mode porterDuff$Mode = this.i;
        if (porterDuff$Mode != null) {
            n31.o(ts2Var, porterDuff$Mode);
        }
        ts2Var.S(this.h, this.k);
        ts2 ts2Var2 = new ts2(this.b);
        ts2Var2.setTint(0);
        ts2Var2.R(this.h, this.n ? ps2.c(this.a, i04.k) : 0);
        if (u) {
            ts2 ts2Var3 = new ts2(this.b);
            this.m = ts2Var3;
            n31.m(ts2Var3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(p84.d(this.l), K(new LayerDrawable(new Drawable[]{ts2Var2, ts2Var})), this.m);
            this.s = rippleDrawable;
            return rippleDrawable;
        }
        o84 o84Var = new o84(this.b);
        this.m = o84Var;
        n31.n(o84Var, p84.d(this.l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{ts2Var2, ts2Var, this.m});
        this.s = layerDrawable;
        return K(layerDrawable);
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public rg4 e() {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.s.getNumberOfLayers();
        LayerDrawable layerDrawable2 = this.s;
        return numberOfLayers > 2 ? (rg4) layerDrawable2.getDrawable(2) : (rg4) layerDrawable2.getDrawable(1);
    }

    public ts2 f() {
        return g(false);
    }

    public final ts2 g(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        boolean z2 = u;
        LayerDrawable layerDrawable2 = this.s;
        return z2 ? (ts2) ((LayerDrawable) ((InsetDrawable) layerDrawable2.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (ts2) layerDrawable2.getDrawable(!z ? 1 : 0);
    }

    public ColorStateList h() {
        return this.l;
    }

    public og4 i() {
        return this.b;
    }

    public ColorStateList j() {
        return this.k;
    }

    public int k() {
        return this.h;
    }

    public ColorStateList l() {
        return this.j;
    }

    public PorterDuff$Mode m() {
        return this.i;
    }

    public final ts2 n() {
        return g(true);
    }

    public boolean o() {
        return this.o;
    }

    public boolean p() {
        return this.q;
    }

    public boolean q() {
        return this.r;
    }

    public void r(TypedArray typedArray) {
        this.c = typedArray.getDimensionPixelOffset(o24.e0, 0);
        this.d = typedArray.getDimensionPixelOffset(o24.f0, 0);
        this.e = typedArray.getDimensionPixelOffset(o24.g0, 0);
        this.f = typedArray.getDimensionPixelOffset(o24.h0, 0);
        if (typedArray.hasValue(o24.l0)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(o24.l0, -1);
            this.g = dimensionPixelSize;
            z(this.b.t(dimensionPixelSize));
            this.p = true;
        }
        this.h = typedArray.getDimensionPixelSize(o24.v0, 0);
        this.i = lc5.d(typedArray.getInt(o24.k0, -1), PorterDuff$Mode.SRC_IN);
        this.j = ss2.b(this.a.getContext(), typedArray, o24.j0);
        this.k = ss2.b(this.a.getContext(), typedArray, o24.u0);
        this.l = ss2.b(this.a.getContext(), typedArray, o24.t0);
        this.q = typedArray.getBoolean(o24.i0, false);
        this.t = typedArray.getDimensionPixelSize(o24.m0, 0);
        this.r = typedArray.getBoolean(o24.w0, true);
        int iC = va5.C(this.a);
        int paddingTop = this.a.getPaddingTop();
        int iB = va5.B(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        if (typedArray.hasValue(o24.d0)) {
            t();
        } else {
            H();
        }
        va5.p0(this.a, iC + this.c, paddingTop + this.e, iB + this.d, paddingBottom + this.f);
    }

    public void s(int i) {
        if (f() != null) {
            f().setTint(i);
        }
    }

    public void t() {
        this.o = true;
        this.a.setSupportBackgroundTintList(this.j);
        this.a.setSupportBackgroundTintMode(this.i);
    }

    public void u(boolean z) {
        this.q = z;
    }

    public void v(int i) {
        if (this.p && this.g == i) {
            return;
        }
        this.g = i;
        this.p = true;
        z(this.b.t(i));
    }

    public void w(int i) {
        G(this.e, i);
    }

    public void x(int i) {
        G(i, this.f);
    }

    public void y(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = u;
            if (z && (this.a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.a.getBackground()).setColor(p84.d(colorStateList));
            } else {
                if (z || !(this.a.getBackground() instanceof o84)) {
                    return;
                }
                ((o84) this.a.getBackground()).setTintList(p84.d(colorStateList));
            }
        }
    }

    public void z(og4 og4Var) {
        this.b = og4Var;
        I(og4Var);
    }
}
