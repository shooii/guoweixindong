package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ym {
    public final gn a;
    public final Rect b;
    public final Point[] c;

    public ym(gn gnVar, Matrix matrix) {
        this.a = (gn) ew3.k(gnVar);
        Rect rectA = gnVar.a();
        if (rectA != null && matrix != null) {
            yf0.c(rectA, matrix);
        }
        this.b = rectA;
        Point[] pointArrD = gnVar.d();
        if (pointArrD != null && matrix != null) {
            yf0.b(pointArrD, matrix);
        }
        this.c = pointArrD;
    }

    public Point[] a() {
        return this.c;
    }

    public int b() {
        int format = this.a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    public String c() {
        return this.a.b();
    }

    public int d() {
        return this.a.c();
    }
}
