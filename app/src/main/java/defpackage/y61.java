package defpackage;

import android.content.Context;
import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class y61 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public y61(Context context) {
        this(ks2.b(context, i04.n, false), ps2.a(context, i04.m, 0), ps2.a(context, i04.l, 0), ps2.a(context, i04.k, 0), context.getResources().getDisplayMetrics().density);
    }

    public float a(float f2) {
        float f3 = this.e;
        if (f3 <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f2) {
        int i2;
        float fA = a(f2);
        int iAlpha = Color.alpha(i);
        int iE = ps2.e(vf0.o(i, 255), this.b, fA);
        if (fA > 0.0f && (i2 = this.c) != 0) {
            iE = ps2.d(iE, vf0.o(i2, f));
        }
        return vf0.o(iE, iAlpha);
    }

    public int c(int i, float f2) {
        return (this.a && e(i)) ? b(i, f2) : i;
    }

    public boolean d() {
        return this.a;
    }

    public final boolean e(int i) {
        return vf0.o(i, 255) == this.d;
    }

    public y61(boolean z, int i, int i2, int i3, float f2) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }
}
