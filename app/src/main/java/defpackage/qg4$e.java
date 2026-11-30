package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4$e extends qg4$f {
    public float b;
    public float c;

    public static /* synthetic */ float b(qg4$e qg4_e) {
        return qg4_e.b;
    }

    public static /* synthetic */ float c(qg4$e qg4_e, float f) {
        qg4_e.b = f;
        return f;
    }

    public static /* synthetic */ float d(qg4$e qg4_e) {
        return qg4_e.c;
    }

    public static /* synthetic */ float e(qg4$e qg4_e, float f) {
        qg4_e.c = f;
        return f;
    }

    @Override // defpackage.qg4$f
    public void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.b, this.c);
        path.transform(matrix);
    }
}
