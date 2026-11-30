package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z55 implements a74 {
    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((Bitmap) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Bitmap) obj, i, i2, jn3Var);
    }

    public u64 c(Bitmap bitmap, int i, int i2, jn3 jn3Var) {
        return new z55$a(bitmap);
    }

    public boolean d(Bitmap bitmap, jn3 jn3Var) {
        return true;
    }
}
