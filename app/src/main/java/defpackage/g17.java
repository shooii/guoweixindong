package defpackage;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g17 implements gn {
    public final ig7 a;

    public g17(ig7 ig7Var) {
        this.a = ig7Var;
    }

    @Override // defpackage.gn
    public final Rect a() {
        Point[] pointArrD = this.a.d();
        if (pointArrD == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrD) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // defpackage.gn
    public final String b() {
        return this.a.c();
    }

    @Override // defpackage.gn
    public final int c() {
        return this.a.b();
    }

    @Override // defpackage.gn
    public final Point[] d() {
        return this.a.d();
    }

    @Override // defpackage.gn
    public final int getFormat() {
        return this.a.a();
    }
}
