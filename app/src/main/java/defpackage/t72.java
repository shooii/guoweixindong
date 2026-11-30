package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c;
import androidx.camera.core.c$a;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class t72 {
    public static Rect a(Size size, Rational rational) {
        int i;
        if (!h(rational)) {
            wn2.l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i2 = 0;
        if (rational.floatValue() > f3) {
            int iRound = Math.round((f / numerator) * denominator);
            i = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f2 / denominator) * numerator);
            int i3 = (width - iRound2) / 2;
            width = iRound2;
            i = 0;
            i2 = i3;
        }
        return new Rect(i2, i, width + i2, height + i);
    }

    public static Bitmap b(c cVar) {
        int format = cVar.getFormat();
        if (format == 1) {
            return d(cVar);
        }
        if (format == 35) {
            return ImageProcessingUtil.c(cVar);
        }
        if (format == 256 || format == 4101) {
            return c(cVar);
        }
        f44.a("Incorrect image format of the input image proxy: ", cVar.getFormat(), ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        return null;
    }

    public static Bitmap c(c cVar) {
        byte[] bArrK = k(cVar);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrK, 0, bArrK.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        zu.a("Decode jpeg byte array failed");
        return null;
    }

    public static Bitmap d(c cVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(cVar.getWidth(), cVar.getHeight(), Bitmap$Config.ARGB_8888);
        cVar.C()[0].getBuffer().rewind();
        ImageProcessingUtil.g(bitmapCreateBitmap, cVar.C()[0].getBuffer(), cVar.C()[0].a());
        return bitmapCreateBitmap;
    }

    public static ByteBuffer e(Bitmap bitmap) {
        hw3.b(bitmap.getConfig() == Bitmap$Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.f(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static Rational f(int i, Rational rational) {
        return (i == 90 || i == 270) ? g(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static Rational g(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean h(Rational rational) {
        return (rational == null || rational.floatValue() <= BitmapDescriptorFactory.HUE_RED || rational.isNaN()) ? false : true;
    }

    public static boolean i(int i) {
        return i == 256 || i == 4101;
    }

    public static boolean j(int i) {
        return i == 32;
    }

    public static byte[] k(c cVar) {
        if (!i(cVar.getFormat())) {
            wk5.a("Incorrect image format of the input image proxy: ", cVar.getFormat());
            return null;
        }
        ByteBuffer buffer = cVar.C()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }

    public static Bitmap l(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static byte[] m(c cVar, Rect rect, int i, int i2) throws t72$a {
        if (cVar.getFormat() != 35) {
            wk5.a("Incorrect image format of the input image proxy: ", cVar.getFormat());
            return null;
        }
        YuvImage yuvImage = new YuvImage(n(cVar), 17, cVar.getWidth(), cVar.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sa1 sa1Var = new sa1(byteArrayOutputStream, na1.c(cVar, i2));
        if (rect == null) {
            rect = new Rect(0, 0, cVar.getWidth(), cVar.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i, sa1Var)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new t72$a("YuvImage failed to encode jpeg.", t72$a$a.ENCODE_FAILED);
    }

    public static byte[] n(c cVar) {
        c$a c_a = cVar.C()[0];
        c$a c_a2 = cVar.C()[1];
        c$a c_a3 = cVar.C()[2];
        ByteBuffer buffer = c_a.getBuffer();
        ByteBuffer buffer2 = c_a2.getBuffer();
        ByteBuffer buffer3 = c_a3.getBuffer();
        buffer.rewind();
        buffer2.rewind();
        buffer3.rewind();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[((cVar.getWidth() * cVar.getHeight()) / 2) + iRemaining];
        int width = 0;
        for (int i = 0; i < cVar.getHeight(); i++) {
            buffer.get(bArr, width, cVar.getWidth());
            width += cVar.getWidth();
            buffer.position(Math.min(iRemaining, (buffer.position() - cVar.getWidth()) + c_a.a()));
        }
        int height = cVar.getHeight() / 2;
        int width2 = cVar.getWidth() / 2;
        int iA = c_a3.a();
        int iA2 = c_a2.a();
        int iB = c_a3.b();
        int iB2 = c_a2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i2 = 0; i2 < height; i2++) {
            buffer3.get(bArr2, 0, Math.min(iA, buffer3.remaining()));
            buffer2.get(bArr3, 0, Math.min(iA2, buffer2.remaining()));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < width2; i5++) {
                int i6 = width + 1;
                bArr[width] = bArr2[i3];
                width += 2;
                bArr[i6] = bArr3[i4];
                i3 += iB;
                i4 += iB2;
            }
        }
        return bArr;
    }
}
