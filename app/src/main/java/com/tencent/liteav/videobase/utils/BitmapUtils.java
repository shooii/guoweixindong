package com.tencent.liteav.videobase.utils;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.graphics.Bitmap$Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.ExifInterface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.e;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@JNINamespace("liteav::video")
public class BitmapUtils {
    public static Bitmap createBitmap(Bitmap bitmap, Matrix matrix, boolean z) {
        if (bitmap == null) {
            return null;
        }
        bitmap.getConfig();
        Bitmap$Config bitmap$Config = Bitmap$Config.ARGB_8888;
        try {
            if (!z) {
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap$Config);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, paint);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            LiteavLog.e("BitmapUtils", "build bitmap failed.", th);
            return null;
        }
    }

    public static Bitmap createBitmapFromBuffer(ByteBuffer byteBuffer, int i, int i2) {
        try {
            byteBuffer.position(0);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap$Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            LiteavLog.e("BitmapUtils", "build bitmap failed.", th);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Bitmap createBitmapFromFile(String str, int i, int i2) {
        int i3;
        try {
            int i4 = 1;
            int i5 = 0;
            switch (new ExifInterface(str).getAttributeInt("Orientation", 1)) {
                case 1:
                    i4 = 0;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 2:
                    i3 = i5;
                    i5 = i4;
                    break;
                case 3:
                    i4 = 0;
                    i5 = 180;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 4:
                    i5 = 180;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 5:
                    i5 = 270;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 6:
                    i4 = 0;
                    i5 = 90;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 7:
                    i5 = 90;
                    i3 = i5;
                    i5 = i4;
                    break;
                case 8:
                    i4 = 0;
                    i5 = 270;
                    i3 = i5;
                    i5 = i4;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            Matrix matrix = new Matrix();
            if (i5 != 0) {
                matrix.postScale(-1.0f, 1.0f);
            }
            if (i3 != 0) {
                matrix.postRotate(i3);
            }
            Bitmap bitmapLoadBitmapFile = loadBitmapFile(str, i, i2, i3);
            return Bitmap.createBitmap(bitmapLoadBitmapFile, 0, 0, bitmapLoadBitmapFile.getWidth(), bitmapLoadBitmapFile.getHeight(), matrix, true);
        } catch (Throwable th) {
            LiteavLog.e("BitmapUtils", "build bitmap failed, path: ".concat(String.valueOf(str)), th);
            return null;
        }
    }

    private static Bitmap loadBitmapFile(String str, int i, int i2, int i3) throws Throwable {
        if (i <= 0 || i2 <= 0) {
            return BitmapFactory.decodeFile(str);
        }
        BitmapFactory$Options bitmapFactory$Options = new BitmapFactory$Options();
        int i4 = 1;
        bitmapFactory$Options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, bitmapFactory$Options);
        boolean z = i3 == 90 || i3 == 270;
        int i5 = z ? bitmapFactory$Options.outHeight : bitmapFactory$Options.outWidth;
        int i6 = z ? bitmapFactory$Options.outWidth : bitmapFactory$Options.outHeight;
        if (i5 > i || i6 > i2) {
            int i7 = i5 / ((i / 2) + 1);
            int i8 = i6 / ((i2 / 2) + 1);
            i4 = i8 > i7 ? i7 : i8;
        }
        bitmapFactory$Options.inSampleSize = i4;
        bitmapFactory$Options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, bitmapFactory$Options);
    }

    public static void saveBitmapToFile(Bitmap bitmap, String str) throws Throwable {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap$CompressFormat.JPEG, 100, fileOutputStream2);
                    fileOutputStream2.flush();
                    e.a(fileOutputStream2);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    LiteavLog.e("BitmapUtils", "save jpg file failed.", e);
                    e.a(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    e.a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
