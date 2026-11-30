package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.Locale;
import java.util.Locale$Category;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class um {
    public final um$a a;
    public final um$a b;
    public final float c;
    public final float d;
    public final float e;

    public um(Context context, int i, int i2, int i3, um$a um_a) {
        um$a um_a2 = new um$a();
        this.b = um_a2;
        um_a = um_a == null ? new um$a() : um_a;
        if (i != 0) {
            um$a.b(um_a, i);
        }
        TypedArray typedArrayA = a(context, um$a.a(um_a), i2, i3);
        Resources resources = context.getResources();
        this.c = typedArrayA.getDimensionPixelSize(o24.d, resources.getDimensionPixelSize(s04.i));
        this.e = typedArrayA.getDimensionPixelSize(o24.f, resources.getDimensionPixelSize(s04.h));
        this.d = typedArrayA.getDimensionPixelSize(o24.g, resources.getDimensionPixelSize(s04.k));
        um$a.f(um_a2, um$a.c(um_a) == -2 ? 255 : um$a.c(um_a));
        um$a.v(um_a2, um$a.u(um_a) == null ? context.getString(h24.c) : um$a.u(um_a));
        um$a.x(um_a2, um$a.w(um_a) == 0 ? z14.a : um$a.w(um_a));
        um$a.z(um_a2, um$a.y(um_a) == 0 ? h24.g : um$a.y(um_a));
        um$a.B(um_a2, Boolean.valueOf(um$a.A(um_a) == null || um$a.A(um_a).booleanValue()));
        um$a.D(um_a2, um$a.C(um_a) == -2 ? typedArrayA.getInt(o24.j, 4) : um$a.C(um_a));
        if (um$a.E(um_a) != -2) {
            um$a.F(um_a2, um$a.E(um_a));
        } else if (typedArrayA.hasValue(o24.k)) {
            um$a.F(um_a2, typedArrayA.getInt(o24.k, 0));
        } else {
            um$a.F(um_a2, -1);
        }
        um$a.H(um_a2, Integer.valueOf(um$a.G(um_a) == null ? t(context, typedArrayA, o24.b) : um$a.G(um_a).intValue()));
        if (um$a.I(um_a) != null) {
            um$a.J(um_a2, um$a.I(um_a));
        } else if (typedArrayA.hasValue(o24.e)) {
            um$a.J(um_a2, Integer.valueOf(t(context, typedArrayA, o24.e)));
        } else {
            um$a.J(um_a2, Integer.valueOf(new gx4(context, m24.c).i().getDefaultColor()));
        }
        um$a.e(um_a2, Integer.valueOf(um$a.d(um_a) == null ? typedArrayA.getInt(o24.c, 8388661) : um$a.d(um_a).intValue()));
        um$a.h(um_a2, Integer.valueOf(um$a.g(um_a) == null ? typedArrayA.getDimensionPixelOffset(o24.h, 0) : um$a.g(um_a).intValue()));
        um$a.j(um_a2, Integer.valueOf(um$a.i(um_a) == null ? typedArrayA.getDimensionPixelOffset(o24.l, 0) : um$a.i(um_a).intValue()));
        um$a.l(um_a2, Integer.valueOf(um$a.k(um_a) == null ? typedArrayA.getDimensionPixelOffset(o24.i, um$a.g(um_a2).intValue()) : um$a.k(um_a).intValue()));
        um$a.n(um_a2, Integer.valueOf(um$a.m(um_a) == null ? typedArrayA.getDimensionPixelOffset(o24.m, um$a.i(um_a2).intValue()) : um$a.m(um_a).intValue()));
        um$a.p(um_a2, Integer.valueOf(um$a.o(um_a) == null ? 0 : um$a.o(um_a).intValue()));
        um$a.r(um_a2, Integer.valueOf(um$a.q(um_a) != null ? um$a.q(um_a).intValue() : 0));
        typedArrayA.recycle();
        if (um$a.s(um_a) == null) {
            um$a.t(um_a2, Locale.getDefault(Locale$Category.FORMAT));
        } else {
            um$a.t(um_a2, um$a.s(um_a));
        }
        this.a = um_a;
    }

    public static int t(Context context, TypedArray typedArray, int i) {
        return ss2.b(context, typedArray, i).getDefaultColor();
    }

    public final TypedArray a(Context context, int i, int i2, int i3) {
        AttributeSet attributeSetE;
        int styleAttribute;
        if (i != 0) {
            attributeSetE = t31.e(context, i, "badge");
            styleAttribute = attributeSetE.getStyleAttribute();
        } else {
            attributeSetE = null;
            styleAttribute = 0;
        }
        return py4.i(context, attributeSetE, o24.a, i2, styleAttribute == 0 ? i3 : styleAttribute, new int[0]);
    }

    public int b() {
        return um$a.o(this.b).intValue();
    }

    public int c() {
        return um$a.q(this.b).intValue();
    }

    public int d() {
        return um$a.c(this.b);
    }

    public int e() {
        return um$a.G(this.b).intValue();
    }

    public int f() {
        return um$a.d(this.b).intValue();
    }

    public int g() {
        return um$a.I(this.b).intValue();
    }

    public int h() {
        return um$a.y(this.b);
    }

    public CharSequence i() {
        return um$a.u(this.b);
    }

    public int j() {
        return um$a.w(this.b);
    }

    public int k() {
        return um$a.k(this.b).intValue();
    }

    public int l() {
        return um$a.g(this.b).intValue();
    }

    public int m() {
        return um$a.C(this.b);
    }

    public int n() {
        return um$a.E(this.b);
    }

    public Locale o() {
        return um$a.s(this.b);
    }

    public int p() {
        return um$a.m(this.b).intValue();
    }

    public int q() {
        return um$a.i(this.b).intValue();
    }

    public boolean r() {
        return um$a.E(this.b) != -1;
    }

    public boolean s() {
        return um$a.A(this.b).booleanValue();
    }

    public void u(int i) {
        um$a.f(this.a, i);
        um$a.f(this.b, i);
    }
}
