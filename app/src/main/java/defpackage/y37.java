package defpackage;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y37 implements gn {
    public final ib7 a;

    public y37(ib7 ib7Var) {
        this.a = ib7Var;
    }

    @Override // defpackage.gn
    public final Rect a() {
        ib7 ib7Var = this.a;
        if (ib7Var.e == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = ib7Var.e;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    @Override // defpackage.gn
    public final String b() {
        return this.a.b;
    }

    @Override // defpackage.gn
    public final int c() {
        return this.a.d;
    }

    @Override // defpackage.gn
    public final Point[] d() {
        return this.a.e;
    }

    @Override // defpackage.gn
    public final int getFormat() {
        return this.a.a;
    }
}
