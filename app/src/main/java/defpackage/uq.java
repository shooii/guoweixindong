package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uq implements a74 {
    public final a74 a;
    public final Resources b;

    public uq(Resources resources, a74 a74Var) {
        this.b = (Resources) cw3.d(resources);
        this.a = (a74) cw3.d(a74Var);
    }

    @Override // defpackage.a74
    public boolean a(Object obj, jn3 jn3Var) {
        return this.a.a(obj, jn3Var);
    }

    @Override // defpackage.a74
    public u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return nj2.c(this.b, this.a.b(obj, i, i2, jn3Var));
    }
}
