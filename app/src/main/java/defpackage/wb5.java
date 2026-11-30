package defpackage;

import android.graphics.Matrix;
import android.graphics.Matrix$ScaleToFit;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wb5 {
    public static Map a(Rect rect, boolean z, Rational rational, int i, int i2, int i3, Map map) {
        hw3.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map$Entry map$Entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, ((nn4) map$Entry.getValue()).f().getWidth(), ((nn4) map$Entry.getValue()).f().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix$ScaleToFit.CENTER);
            map2.put((c75) map$Entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF rectFG = g(rectF2, t72.f(i, rational), i2, z, i3, i);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map$Entry map$Entry2 : map2.entrySet()) {
            ((Matrix) map$Entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, rectFG);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((c75) map$Entry2.getKey(), rect2);
        }
        return map3;
    }

    public static RectF b(boolean z, int i, RectF rectF, RectF rectF2) {
        boolean z2 = false;
        boolean z3 = i == 0 && !z;
        boolean z4 = i == 90 && z;
        if (z3 || z4) {
            return rectF2;
        }
        boolean z5 = i == 0 && z;
        boolean z6 = i == 270 && !z;
        if (z5 || z6) {
            return c(rectF2, rectF.centerX());
        }
        boolean z7 = i == 90 && !z;
        boolean z8 = i == 180 && z;
        if (z7 || z8) {
            return d(rectF2, rectF.centerY());
        }
        boolean z9 = i == 180 && !z;
        if (i == 270 && z) {
            z2 = true;
        }
        if (z9 || z2) {
            return c(d(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z + " rotation " + i);
    }

    public static RectF c(RectF rectF, float f) {
        return new RectF(e(rectF.right, f), rectF.top, e(rectF.left, f), rectF.bottom);
    }

    public static RectF d(RectF rectF, float f) {
        return new RectF(rectF.left, f(rectF.bottom, f), rectF.right, f(rectF.top, f));
    }

    public static float e(float f, float f2) {
        return (f2 + f2) - f;
    }

    public static float f(float f, float f2) {
        return (f2 + f2) - f;
    }

    public static RectF g(RectF rectF, Rational rational, int i, boolean z, int i2, int i3) {
        if (i == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, rational.getNumerator(), rational.getDenominator());
        if (i == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix$ScaleToFit.START);
        } else if (i == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix$ScaleToFit.CENTER);
        } else {
            if (i != 2) {
                ih2.a("Unexpected scale type: ", i);
                return null;
            }
            matrix.setRectToRect(rectF2, rectF, Matrix$ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return b(h(z, i2), i3, rectF, rectF3);
    }

    public static boolean h(boolean z, int i) {
        return z ^ (i == 1);
    }
}
