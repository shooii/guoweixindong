package defpackage;

import android.text.Layout$Alignment;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg5$e {
    public CharSequence c;
    public long a = 0;
    public long b = 0;
    public int d = 2;
    public float e = -3.4028235E38f;
    public int f = 1;
    public int g = 0;
    public float h = -3.4028235E38f;
    public int i = Integer.MIN_VALUE;
    public float j = 1.0f;
    public int k = Integer.MIN_VALUE;

    public static float b(float f, int i) {
        if (f != -3.4028235E38f && i == 0 && (f < BitmapDescriptorFactory.HUE_RED || f > 1.0f)) {
            return 1.0f;
        }
        if (f != -3.4028235E38f) {
            return f;
        }
        return i == 0 ? 1.0f : -3.4028235E38f;
    }

    public static Layout$Alignment c(int i) {
        if (i != 1) {
            if (i == 2) {
                return Layout$Alignment.ALIGN_CENTER;
            }
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        nn2.h("WebvttCueParser", "Unknown textAlignment: " + i);
                        return null;
                    }
                }
            }
            return Layout$Alignment.ALIGN_OPPOSITE;
        }
        return Layout$Alignment.ALIGN_NORMAL;
    }

    public static float d(int i, float f) {
        if (i == 0) {
            return 1.0f - f;
        }
        if (i == 1) {
            return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
        }
        if (i == 2) {
            return f;
        }
        uk5.a(String.valueOf(i));
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static float e(int i) {
        if (i != 4) {
            return i != 5 ? 0.5f : 1.0f;
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static int f(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 3) {
            return 2;
        }
        if (i != 4) {
            return i != 5 ? 1 : 2;
        }
        return 0;
    }

    public ig5 a() {
        return new ig5(g().a(), this.a, this.b);
    }

    public vl0$b g() {
        float fE = this.h;
        if (fE == -3.4028235E38f) {
            fE = e(this.d);
        }
        int iF = this.i;
        if (iF == Integer.MIN_VALUE) {
            iF = f(this.d);
        }
        vl0$b vl0_bR = new vl0$b().p(c(this.d)).h(b(this.e, this.f), this.f).i(this.g).k(fE).l(iF).n(Math.min(this.j, d(iF, fE))).r(this.k);
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            vl0_bR.o(charSequence);
        }
        return vl0_bR;
    }
}
