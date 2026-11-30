package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class o07 {
    public static void a(sz6 sz6Var, int i, int i2, long j, int i3, int i4, int i5, int i6) {
        sz6Var.c(b(i, i2, j, i3, i4, i5, i6), bq6.INPUT_IMAGE_CONSTRUCTION);
    }

    public static m07 b(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        return new m07(i, i2, i5, i3, i4, SystemClock.elapsedRealtime() - j, i6);
    }
}
