package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class og4 {
    public static final bl0 m = new b54(0.5f);
    public cl0 a;
    public cl0 b;
    public cl0 c;
    public cl0 d;
    public bl0 e;
    public bl0 f;
    public bl0 g;
    public bl0 h;
    public l61 i;
    public l61 j;
    public l61 k;
    public l61 l;

    public og4() {
        this.a = us2.b();
        this.b = us2.b();
        this.c = us2.b();
        this.d = us2.b();
        this.e = new g0(0.0f);
        this.f = new g0(0.0f);
        this.g = new g0(0.0f);
        this.h = new g0(0.0f);
        this.i = us2.c();
        this.j = us2.c();
        this.k = us2.c();
        this.l = us2.c();
    }

    public static og4$b a(Context context, int i, int i2, bl0 bl0Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(o24.Y0);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(o24.Z0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(o24.c1, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(o24.d1, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(o24.b1, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(o24.a1, i3);
            bl0 bl0VarJ = j(typedArrayObtainStyledAttributes, o24.e1, bl0Var);
            bl0 bl0VarJ2 = j(typedArrayObtainStyledAttributes, o24.h1, bl0VarJ);
            bl0 bl0VarJ3 = j(typedArrayObtainStyledAttributes, o24.i1, bl0VarJ);
            bl0 bl0VarJ4 = j(typedArrayObtainStyledAttributes, o24.g1, bl0VarJ);
            return new og4$b().x(i4, bl0VarJ2).B(i5, bl0VarJ3).t(i6, bl0VarJ4).p(i7, j(typedArrayObtainStyledAttributes, o24.f1, bl0VarJ));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static og4$b b(Context context, AttributeSet attributeSet, int i, int i2) {
        return c(context, attributeSet, i, i2, 0);
    }

    public static og4$b c(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return d(context, attributeSet, i, i2, new g0(i3));
    }

    public static og4$b d(Context context, AttributeSet attributeSet, int i, int i2, bl0 bl0Var) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o24.L0, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(o24.M0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(o24.N0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, bl0Var);
    }

    public static bl0 j(TypedArray typedArray, int i, bl0 bl0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new g0(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new b54(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bl0Var;
    }

    public l61 e() {
        return this.k;
    }

    public cl0 f() {
        return this.d;
    }

    public bl0 g() {
        return this.h;
    }

    public cl0 h() {
        return this.c;
    }

    public bl0 i() {
        return this.g;
    }

    public l61 k() {
        return this.l;
    }

    public l61 l() {
        return this.j;
    }

    public l61 m() {
        return this.i;
    }

    public cl0 n() {
        return this.a;
    }

    public bl0 o() {
        return this.e;
    }

    public cl0 p() {
        return this.b;
    }

    public bl0 q() {
        return this.f;
    }

    public boolean r(RectF rectF) {
        boolean z = this.l.getClass().equals(l61.class) && this.j.getClass().equals(l61.class) && this.i.getClass().equals(l61.class) && this.k.getClass().equals(l61.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof f94) && (this.a instanceof f94) && (this.c instanceof f94) && (this.d instanceof f94));
    }

    public og4$b s() {
        return new og4$b(this);
    }

    public og4 t(float f) {
        return s().o(f).m();
    }

    public og4 u(og4$c og4_c) {
        return s().A(og4_c.a(o())).E(og4_c.a(q())).s(og4_c.a(g())).w(og4_c.a(i())).m();
    }

    public og4(og4$b og4_b) {
        this.a = og4$b.a(og4_b);
        this.b = og4$b.e(og4_b);
        this.c = og4$b.f(og4_b);
        this.d = og4$b.g(og4_b);
        this.e = og4$b.h(og4_b);
        this.f = og4$b.i(og4_b);
        this.g = og4$b.j(og4_b);
        this.h = og4$b.k(og4_b);
        this.i = og4$b.l(og4_b);
        this.j = og4$b.b(og4_b);
        this.k = og4$b.c(og4_b);
        this.l = og4$b.d(og4_b);
    }

    public /* synthetic */ og4(og4$b og4_b, og4$a og4_a) {
        this(og4_b);
    }
}
