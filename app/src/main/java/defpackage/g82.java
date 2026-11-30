package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g82 implements v62 {
    public static v62 e(pv4 pv4Var, long j, int i, Matrix matrix, int i2) {
        return new qj(pv4Var, j, i, matrix, i2);
    }

    @Override // defpackage.v62
    public void a(na1$b na1_b) {
        na1_b.m(f());
    }

    @Override // defpackage.v62
    public abstract int b();

    @Override // defpackage.v62
    public abstract pv4 c();

    @Override // defpackage.v62
    public abstract long d();

    public abstract int f();

    public abstract Matrix g();
}
