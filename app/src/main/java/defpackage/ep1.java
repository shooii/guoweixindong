package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ep1 implements a74 {
    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((File) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((File) obj, i, i2, jn3Var);
    }

    public u64 c(File file, int i, int i2, jn3 jn3Var) {
        return new ip1(file);
    }

    public boolean d(File file, jn3 jn3Var) {
        return true;
    }
}
