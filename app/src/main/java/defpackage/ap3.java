package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ap3 {
    public static ap3 i(Bitmap bitmap, la1 la1Var, Rect rect, int i, Matrix matrix, f30 f30Var) {
        return new zj(bitmap, la1Var, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i, matrix, f30Var);
    }

    public static ap3 j(c cVar, la1 la1Var, Rect rect, int i, Matrix matrix, f30 f30Var) {
        return k(cVar, la1Var, new Size(cVar.getWidth(), cVar.getHeight()), rect, i, matrix, f30Var);
    }

    public static ap3 k(c cVar, la1 la1Var, Size size, Rect rect, int i, Matrix matrix, f30 f30Var) {
        if (t72.i(cVar.getFormat())) {
            hw3.h(la1Var, "JPEG image must have Exif.");
        }
        return new zj(cVar, la1Var, cVar.getFormat(), size, rect, i, matrix, f30Var);
    }

    public static ap3 l(byte[] bArr, la1 la1Var, int i, Size size, Rect rect, int i2, Matrix matrix, f30 f30Var) {
        return new zj(bArr, la1Var, i, size, rect, i2, matrix, f30Var);
    }

    public abstract f30 a();

    public abstract Rect b();

    public abstract Object c();

    public abstract la1 d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();
}
