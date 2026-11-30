package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image$Plane;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u72 {
    public static final iy1 a = new iy1("MLKitImageUtils", "");
    public static final u72 b = new u72();

    public static u72 b() {
        return b;
    }

    public i52 a(p92 p92Var) throws zz2 {
        int iE = p92Var.e();
        if (iE == -1) {
            return od3.z((Bitmap) ew3.k(p92Var.b()));
        }
        if (iE != 17) {
            if (iE == 35) {
                return od3.z(p92Var.g());
            }
            if (iE != 842094169) {
                throw new zz2("Unsupported image format: " + p92Var.e(), 3);
            }
        }
        return od3.z((ByteBuffer) ew3.k(p92Var.c()));
    }

    public int c(p92 p92Var) {
        if (p92Var.e() == -1) {
            return ((Bitmap) ew3.k(p92Var.b())).getAllocationByteCount();
        }
        if (p92Var.e() == 17 || p92Var.e() == 842094169) {
            return ((ByteBuffer) ew3.k(p92Var.c())).limit();
        }
        if (p92Var.e() != 35) {
            return 0;
        }
        return (((Image$Plane[]) ew3.k(p92Var.h()))[0].getBuffer().limit() * 3) / 2;
    }

    public Matrix d(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }
}
