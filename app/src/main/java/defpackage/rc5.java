package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rc5 extends qc5 {
    @Override // defpackage.sc5
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.sc5
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.sc5
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.sc5
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.sc5
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.sc5
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
