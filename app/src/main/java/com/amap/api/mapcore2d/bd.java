package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bd {
    private static byte[] a(Bitmap bitmap) throws IOException {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i = 0; i < 32; i++) {
                byteArrayOutputStream.write(0);
            }
            int i2 = width - 2;
            int[] iArr = new int[i2];
            bitmap.getPixels(iArr, 0, width, 1, 0, i2, 1);
            boolean z = iArr[0] == -16777216;
            boolean z2 = iArr[width - 3] == -16777216;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (i3 != iArr[i5]) {
                    i4++;
                    a(byteArrayOutputStream, i5);
                    i3 = iArr[i5];
                }
            }
            if (z2) {
                i4++;
                a(byteArrayOutputStream, i2);
            }
            int i6 = i4;
            int i7 = i6 + 1;
            if (z) {
                i7 = i6;
            }
            if (z2) {
                i7--;
            }
            int i8 = height - 2;
            int[] iArr2 = new int[i8];
            bitmap.getPixels(iArr2, 0, 1, 0, 1, 1, i8);
            boolean z3 = iArr2[0] == -16777216;
            boolean z4 = iArr2[height - 3] == -16777216;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                if (i9 != iArr2[i11]) {
                    i10++;
                    a(byteArrayOutputStream, i11);
                    i9 = iArr2[i11];
                }
            }
            if (z4) {
                i10++;
                a(byteArrayOutputStream, i8);
            }
            int i12 = i10 + 1;
            if (z3) {
                i12 = i10;
            }
            if (z4) {
                i12--;
            }
            int i13 = 0;
            while (true) {
                int i14 = i7 * i12;
                if (i13 >= i14) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray[0] = 1;
                    byteArray[1] = (byte) i6;
                    byteArray[2] = (byte) i10;
                    byteArray[3] = (byte) i14;
                    a(bitmap, byteArray);
                    return byteArray;
                }
                a(byteArrayOutputStream, 1);
                i13++;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Bitmap b(Context context, String str) throws Exception {
        InputStream inputStreamOpen = context.getAssets().open(str);
        Bitmap bitmapA = a(inputStreamOpen);
        inputStreamOpen.close();
        return bitmapA;
    }

    private static Bitmap a(InputStream inputStream) throws Exception {
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
            byte[] bArrA = a(bitmapDecodeStream);
            if (bArrA != null && NinePatch.isNinePatchChunk(bArrA)) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 1, 1, bitmapDecodeStream.getWidth() - 2, bitmapDecodeStream.getHeight() - 2);
                bitmapDecodeStream.recycle();
                Method declaredMethod = bitmapCreateBitmap.getClass().getDeclaredMethod("setNinePatchChunk", byte[].class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(bitmapCreateBitmap, bArrA);
                return bitmapCreateBitmap;
            }
            return bitmapDecodeStream;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void a(byte[] bArr, Rect rect) {
        rect.left = a(bArr, 12);
        rect.right = a(bArr, 16);
        rect.top = a(bArr, 20);
        rect.bottom = a(bArr, 24);
    }

    public static Drawable a(Context context, String str) throws Exception {
        Bitmap bitmapB = b(context, str);
        if (bitmapB.getNinePatchChunk() == null) {
            return new BitmapDrawable(bitmapB);
        }
        Rect rect = new Rect();
        a(bitmapB.getNinePatchChunk(), rect);
        return new NinePatchDrawable(context.getResources(), bitmapB, bitmapB.getNinePatchChunk(), rect, null);
    }

    private static void a(Bitmap bitmap, byte[] bArr) {
        int width = bitmap.getWidth();
        int i = width - 2;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, i, 1, bitmap.getHeight() - 1, i, 1);
        for (int i2 = 0; i2 < i; i2++) {
            if (-16777216 == iArr[i2]) {
                a(bArr, 12, i2);
                break;
            }
        }
        for (int i3 = width - 3; i3 >= 0; i3--) {
            if (-16777216 == iArr[i3]) {
                a(bArr, 16, (i - i3) - 2);
                break;
            }
        }
        int height = bitmap.getHeight();
        int i4 = height - 2;
        int[] iArr2 = new int[i4];
        bitmap.getPixels(iArr2, 0, 1, bitmap.getWidth() - 1, 0, 1, i4);
        for (int i5 = 0; i5 < i4; i5++) {
            if (-16777216 == iArr2[i5]) {
                a(bArr, 20, i5);
                break;
            }
        }
        for (int i6 = height - 3; i6 >= 0; i6--) {
            if (-16777216 == iArr2[i6]) {
                a(bArr, 24, (i4 - i6) - 2);
                return;
            }
        }
    }

    private static void a(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        outputStream.write((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        outputStream.write((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        outputStream.write((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    private static void a(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    private static int a(byte[] bArr, int i) {
        int i2 = bArr[i] & Command.INFO_MAX_PACKET_SIZE;
        int i3 = bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE;
        int i4 = bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE;
        return ((bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }
}
