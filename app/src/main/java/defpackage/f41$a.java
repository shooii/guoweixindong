package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f41$a implements f41 {
    @Override // defpackage.f41
    public x31 a(e41$a e41_a, zr1 zr1Var) {
        if (zr1Var.s == null) {
            return null;
        }
        return new g91(new x31$a(new o65(1), wt3.ERROR_CODE_DRM_SCHEME_UNSUPPORTED));
    }

    @Override // defpackage.f41
    public int c(zr1 zr1Var) {
        return zr1Var.s != null ? 1 : 0;
    }

    @Override // defpackage.f41
    public void b(Looper looper, dv3 dv3Var) {
    }
}
