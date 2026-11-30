package defpackage;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ss1 extends wy1 {
    public static final ss1$a j = new ss1$a(null);
    public static final Range k = new Range(30, 30);
    public final int g;
    public final int h;
    public final li1 i = li1.FPS_RANGE;

    public ss1(int i, int i2) {
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.wy1
    public li1 b() {
        return this.i;
    }

    public final int e() {
        return this.h;
    }

    public final int f() {
        return this.g;
    }

    public String toString() {
        return "FpsRangeFeature(minFps=" + this.g + ", maxFps=" + this.h + ')';
    }
}
