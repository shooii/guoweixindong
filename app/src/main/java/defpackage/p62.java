package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.media.Image$Plane;
import com.umeng.analytics.pro.bc;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p62 {
    public static final p62 a = new p62();

    public static ByteBuffer a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr);
    }

    public static p62 c() {
        return a;
    }

    public static ByteBuffer e(ByteBuffer byteBuffer, boolean z) {
        int i;
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit / 6;
        ByteBuffer byteBufferAllocate = z ? ByteBuffer.allocate(iLimit) : ByteBuffer.allocateDirect(iLimit);
        int i3 = 0;
        while (true) {
            i = i2 * 4;
            if (i3 >= i) {
                break;
            }
            byteBufferAllocate.put(i3, byteBuffer.get(i3));
            i3++;
        }
        for (int i4 = 0; i4 < i2 + i2; i4++) {
            byteBufferAllocate.put(i + i4, byteBuffer.get(((i4 % 2) * i2) + i + (i4 / 2)));
        }
        return byteBufferAllocate;
    }

    public static final void f(Image$Plane image$Plane, int i, int i2, byte[] bArr, int i3, int i4) {
        ByteBuffer buffer = image$Plane.getBuffer();
        buffer.rewind();
        int iLimit = ((buffer.limit() + image$Plane.getRowStride()) - 1) / image$Plane.getRowStride();
        if (iLimit == 0) {
            return;
        }
        int i5 = i / (i2 / iLimit);
        int rowStride = 0;
        for (int i6 = 0; i6 < iLimit; i6++) {
            int pixelStride = rowStride;
            for (int i7 = 0; i7 < i5; i7++) {
                bArr[i3] = buffer.get(pixelStride);
                i3 += i4;
                pixelStride += image$Plane.getPixelStride();
            }
            rowStride += image$Plane.getRowStride();
        }
    }

    public ByteBuffer b(p92 p92Var, boolean z) throws zz2 {
        int iE = p92Var.e();
        if (iE != -1) {
            if (iE == 17) {
                return z ? a((ByteBuffer) ew3.k(p92Var.c())) : (ByteBuffer) ew3.k(p92Var.c());
            }
            if (iE == 35) {
                return d((Image$Plane[]) ew3.k(p92Var.h()), p92Var.j(), p92Var.f());
            }
            if (iE == 842094169) {
                return e((ByteBuffer) ew3.k(p92Var.c()), z);
            }
            throw new zz2("Unsupported image format", 13);
        }
        Bitmap bitmapCopy = (Bitmap) ew3.k(p92Var.b());
        if (bitmapCopy.getConfig() == Bitmap$Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap$Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        int iCeil2 = ((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i;
        ByteBuffer byteBufferAllocate = z ? ByteBuffer.allocate(iCeil2) : ByteBuffer.allocateDirect(iCeil2);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < height; i4++) {
            int i5 = 0;
            while (i5 < width) {
                int i6 = iArr[i3];
                int i7 = i6 >> 16;
                int i8 = i6 >> 8;
                int i9 = i6 & 255;
                int i10 = i2 + 1;
                int i11 = i7 & 255;
                int i12 = i8 & 255;
                byteBufferAllocate.put(i2, (byte) Math.min(255, (((((i11 * 66) + (i12 * 129)) + (i9 * 25)) + bc.d) >> 8) + 16));
                if (i4 % 2 == 0 && i3 % 2 == 0) {
                    int i13 = ((((i11 * 112) - (i12 * 94)) - (i9 * 18)) + bc.d) >> 8;
                    int i14 = ((((i11 * (-38)) - (i12 * 74)) + (i9 * 112)) + bc.d) >> 8;
                    int i15 = i13 + bc.d;
                    int i16 = i14 + bc.d;
                    int i17 = i + 1;
                    byteBufferAllocate.put(i, (byte) Math.min(255, i15));
                    i += 2;
                    byteBufferAllocate.put(i17, (byte) Math.min(255, i16));
                }
                i3++;
                i5++;
                i2 = i10;
            }
        }
        return byteBufferAllocate;
    }

    public ByteBuffer d(Image$Plane[] image$PlaneArr, int i, int i2) {
        int i3 = i * i2;
        int i4 = i3 / 4;
        byte[] bArr = new byte[i4 + i4 + i3];
        ByteBuffer buffer = image$PlaneArr[1].getBuffer();
        ByteBuffer buffer2 = image$PlaneArr[2].getBuffer();
        int iPosition = buffer2.position();
        int iLimit = buffer.limit();
        buffer2.position(iPosition + 1);
        buffer.limit(iLimit - 1);
        int i5 = (i3 + i3) / 4;
        boolean z = buffer2.remaining() == i5 + (-2) && buffer2.compareTo(buffer) == 0;
        buffer2.position(iPosition);
        buffer.limit(iLimit);
        if (z) {
            image$PlaneArr[0].getBuffer().get(bArr, 0, i3);
            ByteBuffer buffer3 = image$PlaneArr[1].getBuffer();
            image$PlaneArr[2].getBuffer().get(bArr, i3, 1);
            buffer3.get(bArr, i3 + 1, i5 - 1);
        } else {
            f(image$PlaneArr[0], i, i2, bArr, 0, 1);
            f(image$PlaneArr[1], i, i2, bArr, i3 + 1, 2);
            f(image$PlaneArr[2], i, i2, bArr, i3, 2);
        }
        return ByteBuffer.wrap(bArr);
    }
}
