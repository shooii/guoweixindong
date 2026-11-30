package defpackage;

import android.widget.ImageView;
import android.widget.ImageView$ScaleType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c85 {
    public static void a(float f, float f2, float f3) {
        if (f >= f2) {
            xm5.a("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else {
            if (f2 < f3) {
                return;
            }
            xm5.a("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static int b(int i) {
        return (i & 65280) >> 8;
    }

    public static boolean c(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    public static boolean d(ImageView$ScaleType imageView$ScaleType) {
        if (imageView$ScaleType == null) {
            return false;
        }
        if (c85$a.a[imageView$ScaleType.ordinal()] != 1) {
            return true;
        }
        uk5.a("Matrix scale type is not supported");
        return false;
    }
}
