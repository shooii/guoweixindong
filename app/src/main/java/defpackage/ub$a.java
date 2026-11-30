package defpackage;

import android.R$id;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.PorterDuff$Mode;
import android.graphics.Shader$TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ub$a implements g74$b {
    public final int[] a = {z04.R, z04.P, z04.a};
    public final int[] b = {z04.o, z04.B, z04.t, z04.p, z04.q, z04.s, z04.r};
    public final int[] c = {z04.O, z04.Q, z04.k, z04.K, z04.L, z04.M, z04.N};
    public final int[] d = {z04.w, z04.i, z04.v};
    public final int[] e = {z04.J, z04.S};
    public final int[] f = {z04.c, z04.g, z04.d, z04.h};

    @Override // defpackage.g74$b
    public Drawable a(g74 g74Var, Context context, int i) {
        if (i == z04.j) {
            return new LayerDrawable(new Drawable[]{g74Var.i(context, z04.i), g74Var.i(context, z04.k)});
        }
        if (i == z04.y) {
            return l(g74Var, context, t04.g);
        }
        if (i == z04.x) {
            return l(g74Var, context, t04.h);
        }
        if (i == z04.z) {
            return l(g74Var, context, t04.i);
        }
        return null;
    }

    @Override // defpackage.g74$b
    public ColorStateList b(Context context, int i) {
        if (i == z04.m) {
            return ic.a(context, p04.e);
        }
        if (i == z04.I) {
            return ic.a(context, p04.h);
        }
        if (i == z04.H) {
            return k(context);
        }
        if (i == z04.f) {
            return j(context);
        }
        if (i == z04.b) {
            return g(context);
        }
        if (i == z04.e) {
            return i(context);
        }
        if (i == z04.D || i == z04.E) {
            return ic.a(context, p04.g);
        }
        if (f(this.b, i)) {
            return qy4.e(context, k04.u);
        }
        if (f(this.e, i)) {
            return ic.a(context, p04.d);
        }
        if (f(this.f, i)) {
            return ic.a(context, p04.c);
        }
        if (i == z04.A) {
            return ic.a(context, p04.f);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066 A[RETURN] */
    @Override // defpackage.g74$b
    public boolean c(Context context, int i, Drawable drawable) {
        int i2;
        boolean z;
        int iRound;
        PorterDuff$Mode porterDuff$ModeA = ub.a();
        if (f(this.a, i)) {
            i2 = k04.u;
        } else if (f(this.c, i)) {
            i2 = k04.s;
        } else {
            if (!f(this.d, i)) {
                if (i == z04.u) {
                    iRound = Math.round(40.8f);
                    i2 = 16842800;
                    z = true;
                } else {
                    if (i != z04.l) {
                        i2 = 0;
                        z = false;
                    }
                    iRound = -1;
                }
                if (z) {
                    return false;
                }
                if (u31.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(ub.e(qy4.c(context, i2), porterDuff$ModeA));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                return true;
            }
            porterDuff$ModeA = PorterDuff$Mode.MULTIPLY;
            i2 = 16842801;
        }
        z = true;
        iRound = -1;
        if (z) {
            return false;
        }
        if (u31.a(drawable)) {
            drawable = drawable.mutate();
        }
        drawable.setColorFilter(ub.e(qy4.c(context, i2), porterDuff$ModeA));
        if (iRound != -1) {
            drawable.setAlpha(iRound);
        }
        return true;
    }

    @Override // defpackage.g74$b
    public PorterDuff$Mode d(int i) {
        if (i == z04.H) {
            return PorterDuff$Mode.MULTIPLY;
        }
        return null;
    }

    @Override // defpackage.g74$b
    public boolean e(Context context, int i, Drawable drawable) {
        if (i == z04.C) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            m(layerDrawable.findDrawableByLayerId(R$id.background), qy4.c(context, k04.u), ub.a());
            m(layerDrawable.findDrawableByLayerId(R$id.secondaryProgress), qy4.c(context, k04.u), ub.a());
            m(layerDrawable.findDrawableByLayerId(R$id.progress), qy4.c(context, k04.s), ub.a());
            return true;
        }
        if (i != z04.y && i != z04.x && i != z04.z) {
            return false;
        }
        LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
        m(layerDrawable2.findDrawableByLayerId(R$id.background), qy4.b(context, k04.u), ub.a());
        m(layerDrawable2.findDrawableByLayerId(R$id.secondaryProgress), qy4.c(context, k04.s), ub.a());
        m(layerDrawable2.findDrawableByLayerId(R$id.progress), qy4.c(context, k04.s), ub.a());
        return true;
    }

    public final boolean f(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final ColorStateList g(Context context) {
        return h(context, 0);
    }

    public final ColorStateList h(Context context, int i) {
        int iC = qy4.c(context, k04.t);
        return new ColorStateList(new int[][]{qy4.b, qy4.e, qy4.c, qy4.i}, new int[]{qy4.b(context, k04.r), vf0.j(iC, i), vf0.j(iC, i), i});
    }

    public final ColorStateList i(Context context) {
        return h(context, qy4.c(context, k04.q));
    }

    public final ColorStateList j(Context context) {
        return h(context, qy4.c(context, k04.r));
    }

    public final ColorStateList k(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListE = qy4.e(context, k04.v);
        if (colorStateListE == null || !colorStateListE.isStateful()) {
            iArr[0] = qy4.b;
            iArr2[0] = qy4.b(context, k04.v);
            iArr[1] = qy4.f;
            iArr2[1] = qy4.c(context, k04.s);
            iArr[2] = qy4.i;
            iArr2[2] = qy4.c(context, k04.v);
        } else {
            int[] iArr3 = qy4.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
            iArr[1] = qy4.f;
            iArr2[1] = qy4.c(context, k04.s);
            iArr[2] = qy4.i;
            iArr2[2] = colorStateListE.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final LayerDrawable l(g74 g74Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableI = g74Var.i(context, z04.F);
        Drawable drawableI2 = g74Var.i(context, z04.G);
        if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableI;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap$Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableI.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader$TileMode.REPEAT);
        if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableI2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap$Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableI2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R$id.background);
        layerDrawable.setId(1, R$id.secondaryProgress);
        layerDrawable.setId(2, R$id.progress);
        return layerDrawable;
    }

    public final void m(Drawable drawable, int i, PorterDuff$Mode porterDuff$Mode) {
        if (u31.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (porterDuff$Mode == null) {
            porterDuff$Mode = ub.a();
        }
        drawable.setColorFilter(ub.e(i, porterDuff$Mode));
    }
}
