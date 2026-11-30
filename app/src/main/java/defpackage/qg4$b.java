package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4$b extends qg4$g {
    public final qg4$d c;

    public qg4$b(qg4$d qg4_d) {
        this.c = qg4_d;
    }

    @Override // defpackage.qg4$g
    public void b(Matrix matrix, ng4 ng4Var, int i, Canvas canvas) {
        ng4Var.a(canvas, matrix, new RectF(qg4$d.b(this.c), qg4$d.c(this.c), qg4$d.d(this.c), qg4$d.e(this.c)), i, qg4$d.h(this.c), qg4$d.i(this.c));
    }
}
