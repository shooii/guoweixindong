package androidx.camera.core;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.util.Log;
import android.view.Surface;
import defpackage.h72;
import defpackage.hw3;
import defpackage.n72;
import defpackage.pi4;
import defpackage.wn2;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static /* synthetic */ void a(c cVar, c cVar2, c cVar3) {
        if (cVar == null || cVar2 == null) {
            return;
        }
        cVar2.close();
    }

    public static c b(n72 n72Var, byte[] bArr) {
        hw3.a(n72Var.c() == 256);
        hw3.g(bArr);
        Surface surface = n72Var.getSurface();
        hw3.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            wn2.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        c cVarB = n72Var.b();
        if (cVarB == null) {
            wn2.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return cVarB;
    }

    public static Bitmap c(c cVar) {
        if (cVar.getFormat() != 35) {
            xm5.a("Input image format must be YUV_420_888");
            return null;
        }
        int width = cVar.getWidth();
        int height = cVar.getHeight();
        int iA = cVar.C()[0].a();
        int iA2 = cVar.C()[1].a();
        int iA3 = cVar.C()[2].a();
        int iB = cVar.C()[0].b();
        int iB2 = cVar.C()[1].b();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(cVar.getWidth(), cVar.getHeight(), Bitmap$Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(cVar.C()[0].getBuffer(), iA, cVar.C()[1].getBuffer(), iA2, cVar.C()[2].getBuffer(), iA3, iB, iB2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        zu.a("YUV to RGB conversion failed");
        return null;
    }

    public static c d(c cVar, n72 n72Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!i(cVar)) {
            wn2.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!h(i)) {
            wn2.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (e(cVar, n72Var.getSurface(), byteBuffer, i, z) == ImageProcessingUtil$a.ERROR_CONVERSION) {
            wn2.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            wn2.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(a)));
            a++;
        }
        c cVarB = n72Var.b();
        if (cVarB == null) {
            wn2.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        pi4 pi4Var = new pi4(cVarB);
        pi4Var.a(new h72(cVarB, cVar));
        return pi4Var;
    }

    public static ImageProcessingUtil$a e(c cVar, Surface surface, ByteBuffer byteBuffer, int i, boolean z) {
        int width = cVar.getWidth();
        int height = cVar.getHeight();
        int iA = cVar.C()[0].a();
        int iA2 = cVar.C()[1].a();
        int iA3 = cVar.C()[2].a();
        int iB = cVar.C()[0].b();
        int iB2 = cVar.C()[1].b();
        return nativeConvertAndroid420ToABGR(cVar.C()[0].getBuffer(), iA, cVar.C()[1].getBuffer(), iA2, cVar.C()[2].getBuffer(), iA3, iB, iB2, surface, byteBuffer, width, height, z ? iB : 0, z ? iB2 : 0, z ? iB2 : 0, i) != 0 ? ImageProcessingUtil$a.ERROR_CONVERSION : ImageProcessingUtil$a.SUCCESS;
    }

    public static void f(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void g(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean h(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static boolean i(c cVar) {
        return cVar.getFormat() == 35 && cVar.C().length == 3;
    }

    public static boolean j(Surface surface, byte[] bArr) {
        hw3.g(bArr);
        hw3.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        wn2.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
