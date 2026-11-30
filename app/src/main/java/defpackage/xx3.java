package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.c;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xx3 implements wm3 {
    public static ap3 b(hy3 hy3Var, la1 la1Var, c cVar) {
        return ap3.j(cVar, la1Var, hy3Var.b(), hy3Var.f(), hy3Var.h(), d(cVar));
    }

    public static ap3 c(hy3 hy3Var, la1 la1Var, c cVar) {
        Size size = new Size(cVar.getWidth(), cVar.getHeight());
        int iF = hy3Var.f() - la1Var.n();
        Size sizeE = e(iF, size);
        Matrix matrixD = t25.d(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, size.getWidth(), size.getHeight()), new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, sizeE.getWidth(), sizeE.getHeight()), iF);
        return ap3.k(cVar, la1Var, sizeE, f(hy3Var.b(), matrixD), la1Var.n(), g(hy3Var.h(), matrixD), d(cVar));
    }

    public static f30 d(c cVar) {
        return cVar.L() instanceof g30 ? ((g30) cVar.L()).e() : f30$a.l();
    }

    public static Size e(int i, Size size) {
        return t25.i(t25.u(i)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static Rect f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public static Matrix g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    public ap3 a(gy3$b gy3_b) throws m62 {
        la1 la1VarG;
        c cVarA = gy3_b.a();
        hy3 hy3VarB = gy3_b.b();
        if (t72.i(cVarA.getFormat())) {
            try {
                la1VarG = la1.g(cVarA);
                cVarA.C()[0].getBuffer().rewind();
            } catch (IOException e) {
                throw new m62(1, "Failed to extract EXIF data.", e);
            }
        } else {
            la1VarG = null;
        }
        if (!z62.g.b(cVarA)) {
            return b(hy3VarB, la1VarG, cVarA);
        }
        hw3.h(la1VarG, "JPEG image must have exif.");
        return c(hy3VarB, la1VarG, cVarA);
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((gy3$b) obj);
    }
}
