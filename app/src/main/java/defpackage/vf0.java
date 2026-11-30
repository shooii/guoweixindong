package defpackage;

import android.graphics.Color;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vf0 {
    public static final ThreadLocal a = new ThreadLocal();

    public static void a(int i, int i2, int i3, float[] fArr) {
        float f;
        float fAbs;
        float f2 = i / 255.0f;
        float f3 = i2 / 255.0f;
        float f4 = i3 / 255.0f;
        float fMax = Math.max(f2, Math.max(f3, f4));
        float fMin = Math.min(f2, Math.min(f3, f4));
        float f5 = fMax - fMin;
        float f6 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f2) {
                f = ((f3 - f4) / f5) % 6.0f;
            } else {
                f = fMax == f3 ? ((f4 - f2) / f5) + 2.0f : 4.0f + ((f2 - f3) / f5);
            }
            fAbs = f5 / (1.0f - Math.abs((2.0f * f6) - 1.0f));
        }
        float f7 = (f * 60.0f) % 360.0f;
        if (f7 < BitmapDescriptorFactory.HUE_RED) {
            f7 += 360.0f;
        }
        fArr[0] = l(f7, BitmapDescriptorFactory.HUE_RED, 360.0f);
        fArr[1] = l(fAbs, BitmapDescriptorFactory.HUE_RED, 1.0f);
        fArr[2] = l(f6, BitmapDescriptorFactory.HUE_RED, 1.0f);
    }

    public static void b(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            xm5.a("outXyz must have a length of 3.");
            return;
        }
        double d = ((double) i) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) i2) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) i3) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    public static int c(double d, double d2, double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / 100.0d;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / 100.0d;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / 100.0d;
        return Color.rgb(m((int) Math.round((d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d) * 255.0d), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), m((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), m((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
    }

    public static double d(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            yt.a("background can not be translucent: #", Integer.toHexString(i2));
            return 0.0d;
        }
        if (Color.alpha(i) < 255) {
            i = j(i, i2);
        }
        double dE = e(i) + 0.05d;
        double dE2 = e(i2) + 0.05d;
        return Math.max(dE, dE2) / Math.min(dE, dE2);
    }

    public static double e(int i) {
        double[] dArrN = n();
        h(i, dArrN);
        return dArrN[1] / 100.0d;
    }

    public static int f(int i, int i2, float f) {
        int iAlpha = Color.alpha(i2);
        int i3 = BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        if (iAlpha != 255) {
            yt.a("background can not be translucent: #", Integer.toHexString(i2));
            return 0;
        }
        double d = f;
        if (d(o(i, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), i2) < d) {
            return -1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 <= 10 && i3 - i4 > 1; i5++) {
            int i6 = (i4 + i3) / 2;
            if (d(o(i, i6), i2) < d) {
                i4 = i6;
            } else {
                i3 = i6;
            }
        }
        return i3;
    }

    public static void g(int i, float[] fArr) {
        a(Color.red(i), Color.green(i), Color.blue(i), fArr);
    }

    public static void h(int i, double[] dArr) {
        b(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    public static int i(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public static int j(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int i3 = i(iAlpha2, iAlpha);
        return Color.argb(i3, k(Color.red(i), iAlpha2, Color.red(i2), iAlpha, i3), k(Color.green(i), iAlpha2, Color.green(i2), iAlpha, i3), k(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, i3));
    }

    public static int k(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public static float l(float f, float f2, float f3) {
        return f < f2 ? f2 : Math.min(f, f3);
    }

    public static int m(int i, int i2, int i3) {
        return i < i2 ? i2 : Math.min(i, i3);
    }

    public static double[] n() {
        ThreadLocal threadLocal = a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    public static int o(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        xm5.a("alpha must be between 0 and 255.");
        return 0;
    }
}
