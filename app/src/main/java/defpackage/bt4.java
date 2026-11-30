package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bt4 extends my2 {
    public final float b;
    public final float c;

    public bt4(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.my2
    public PointF a(float f, float f2) {
        return new PointF(f / this.b, f2 / this.c);
    }
}
