package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import android.graphics.Matrix;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hr {
    public static Bitmap a(byte[] bArr, int i, BitmapFactory$Options bitmapFactory$Options, int i2) throws IOException {
        if (i2 != -1) {
            if (bitmapFactory$Options == null) {
                bitmapFactory$Options = new BitmapFactory$Options();
            }
            bitmapFactory$Options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i, bitmapFactory$Options);
            bitmapFactory$Options.inJustDecodeBounds = false;
            bitmapFactory$Options.inSampleSize = 1;
            for (int iMax = Math.max(bitmapFactory$Options.outWidth, bitmapFactory$Options.outHeight); iMax > i2; iMax /= 2) {
                bitmapFactory$Options.inSampleSize *= 2;
            }
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, bitmapFactory$Options);
        if (bitmapFactory$Options != null) {
            bitmapFactory$Options.inSampleSize = 1;
        }
        if (bitmapDecodeByteArray == null) {
            throw rp3.createForMalformedContainer("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            oa1 oa1Var = new oa1(byteArrayInputStream);
            byteArrayInputStream.close();
            int iP = oa1Var.p();
            if (iP == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(iP);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
