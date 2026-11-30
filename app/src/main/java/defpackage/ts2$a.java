package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ts2$a implements pg4$b {
    public final /* synthetic */ ts2 a;

    public ts2$a(ts2 ts2Var) {
        this.a = ts2Var;
    }

    @Override // defpackage.pg4$b
    public void a(qg4 qg4Var, Matrix matrix, int i) {
        ts2.a(this.a).set(i, qg4Var.e());
        ts2.b(this.a)[i] = qg4Var.f(matrix);
    }

    @Override // defpackage.pg4$b
    public void b(qg4 qg4Var, Matrix matrix, int i) {
        ts2.a(this.a).set(i + 4, qg4Var.e());
        ts2.c(this.a)[i] = qg4Var.f(matrix);
    }
}
