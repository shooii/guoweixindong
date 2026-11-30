package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4$c extends qg4$g {
    public final qg4$e c;
    public final float d;
    public final float e;

    public qg4$c(qg4$e qg4_e, float f, float f2) {
        this.c = qg4_e;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.qg4$g
    public void b(Matrix matrix, ng4 ng4Var, int i, Canvas canvas) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(qg4$e.d(this.c) - this.e, qg4$e.b(this.c) - this.d), 0.0f);
        this.a.set(matrix);
        this.a.preTranslate(this.d, this.e);
        this.a.preRotate(c());
        ng4Var.b(canvas, this.a, rectF, i);
    }

    public float c() {
        return (float) Math.toDegrees(Math.atan((qg4$e.d(this.c) - this.e) / (qg4$e.b(this.c) - this.d)));
    }
}
