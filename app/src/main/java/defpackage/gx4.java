package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources$NotFoundException;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class gx4 {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;
    public final float h;
    public final float i;
    public final float j;
    public final boolean k;
    public final float l;
    public ColorStateList m;
    public float n;
    public final int o;
    public boolean p = false;
    public Typeface q;

    public gx4(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, o24.R1);
        k(typedArrayObtainStyledAttributes.getDimension(o24.S1, 0.0f));
        j(ss2.b(context, typedArrayObtainStyledAttributes, o24.V1));
        this.a = ss2.b(context, typedArrayObtainStyledAttributes, o24.W1);
        this.b = ss2.b(context, typedArrayObtainStyledAttributes, o24.X1);
        this.e = typedArrayObtainStyledAttributes.getInt(o24.U1, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(o24.T1, 1);
        int iE = ss2.e(typedArrayObtainStyledAttributes, o24.d2, o24.c2);
        this.o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.d = typedArrayObtainStyledAttributes.getString(iE);
        this.g = typedArrayObtainStyledAttributes.getBoolean(o24.e2, false);
        this.c = ss2.b(context, typedArrayObtainStyledAttributes, o24.Y1);
        this.h = typedArrayObtainStyledAttributes.getFloat(o24.Z1, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getFloat(o24.a2, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getFloat(o24.b2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, o24.O0);
        this.k = typedArrayObtainStyledAttributes2.hasValue(o24.P0);
        this.l = typedArrayObtainStyledAttributes2.getFloat(o24.P0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public static /* synthetic */ Typeface a(gx4 gx4Var) {
        return gx4Var.q;
    }

    public static /* synthetic */ Typeface b(gx4 gx4Var, Typeface typeface) {
        gx4Var.q = typeface;
        return typeface;
    }

    public static /* synthetic */ boolean c(gx4 gx4Var, boolean z) {
        gx4Var.p = z;
        return z;
    }

    public final void d() {
        Typeface typeface;
        String str;
        Typeface typefaceCreate = this.q;
        if (typefaceCreate == null && (str = this.d) != null) {
            typefaceCreate = Typeface.create(str, this.e);
            this.q = typefaceCreate;
        }
        if (typefaceCreate == null) {
            int i = this.f;
            if (i == 1) {
                typeface = Typeface.SANS_SERIF;
                this.q = typeface;
            } else if (i == 2) {
                typeface = Typeface.SERIF;
                this.q = typeface;
            } else if (i != 3) {
                typeface = Typeface.DEFAULT;
                this.q = typeface;
            } else {
                typeface = Typeface.MONOSPACE;
                this.q = typeface;
            }
            this.q = Typeface.create(typeface, this.e);
        }
    }

    public Typeface e() {
        d();
        return this.q;
    }

    public Typeface f(Context context) {
        if (this.p) {
            return this.q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceG = k74.g(context, this.o);
                this.q = typefaceG;
                if (typefaceG != null) {
                    this.q = Typeface.create(typefaceG, this.e);
                }
            } catch (Resources$NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        d();
        this.p = true;
        return this.q;
    }

    public void g(Context context, ix4 ix4Var) {
        if (l(context)) {
            f(context);
        } else {
            d();
        }
        int i = this.o;
        if (i == 0) {
            this.p = true;
        }
        if (this.p) {
            ix4Var.b(this.q, true);
            return;
        }
        try {
            k74.i(context, i, new gx4$a(this, ix4Var), (Handler) null);
        } catch (Resources$NotFoundException unused) {
            this.p = true;
            ix4Var.a(1);
        } catch (Exception unused2) {
            this.p = true;
            ix4Var.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, ix4 ix4Var) {
        o(context, textPaint, e());
        g(context, new gx4$b(this, context, textPaint, ix4Var));
    }

    public ColorStateList i() {
        return this.m;
    }

    public void j(ColorStateList colorStateList) {
        this.m = colorStateList;
    }

    public void k(float f) {
        this.n = f;
    }

    public final boolean l(Context context) {
        if (hx4.a()) {
            return true;
        }
        int i = this.o;
        return (i != 0 ? k74.c(context, i) : null) != null;
    }

    public void m(Context context, TextPaint textPaint, ix4 ix4Var) {
        n(context, textPaint, ix4Var);
        ColorStateList colorStateList = this.m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.j;
        float f2 = this.h;
        float f3 = this.i;
        ColorStateList colorStateList2 = this.c;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void n(Context context, TextPaint textPaint, ix4 ix4Var) {
        if (l(context)) {
            o(context, textPaint, f(context));
        } else {
            h(context, textPaint, ix4Var);
        }
    }

    public void o(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = l55.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i = this.e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.n);
        if (this.k) {
            textPaint.setLetterSpacing(this.l);
        }
    }
}
