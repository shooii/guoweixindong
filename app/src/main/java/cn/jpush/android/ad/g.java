package cn.jpush.android.ad;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory$Options;
import cn.jpush.android.helper.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    public static void a(String str, String str2) {
        String str3;
        if (str == null || str2 == null) {
            str3 = "File path or URL is null.";
        } else {
            BitmapFactory$Options bitmapFactory$Options = new BitmapFactory$Options();
            bitmapFactory$Options.inJustDecodeBounds = true;
            bitmapFactory$Options.inSampleSize = 1;
            BitmapFactory.decodeFile(str, bitmapFactory$Options);
            int iA = a(bitmapFactory$Options.outWidth, bitmapFactory$Options.outHeight);
            Logger.d("ImageUtils", "compressImage computeSize=" + iA);
            BitmapFactory$Options bitmapFactory$Options2 = new BitmapFactory$Options();
            bitmapFactory$Options2.inSampleSize = iA;
            bitmapFactory$Options2.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, bitmapFactory$Options2);
            if (bitmapDecodeFile != null) {
                String strA = b.a(str2);
                Logger.d("ImageUtils", "compressImage file type=" + strA);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            boolean zCompress = bitmapDecodeFile.compress(a(strA), 60, byteArrayOutputStream);
                            Logger.d("ImageUtils", "compressImage compress=" + zCompress);
                            if (!zCompress) {
                                byteArrayOutputStream.close();
                                bitmapDecodeFile.recycle();
                                return;
                            }
                            File file = new File(str);
                            if (file.exists() && !file.delete()) {
                                Logger.d("ImageUtils", "Failed to delete original file: ".concat(str));
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(str);
                            try {
                                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                                fileOutputStream.close();
                                byteArrayOutputStream.close();
                                bitmapDecodeFile.recycle();
                                return;
                            } catch (Throwable th) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException e) {
                        Logger.d("ImageUtils", "compressImage IOException=" + e.getMessage());
                        bitmapDecodeFile.recycle();
                        return;
                    }
                } catch (Throwable th5) {
                    bitmapDecodeFile.recycle();
                    throw th5;
                }
            }
            str3 = "compressImage tagBitmap is null";
        }
        Logger.d("ImageUtils", str3);
    }

    private static Bitmap$CompressFormat a(String str) {
        str.getClass();
        return !str.equals("image/png") ? Bitmap$CompressFormat.JPEG : Bitmap$CompressFormat.PNG;
    }

    public static Bitmap a(String str, int i, int i2) {
        return BitmapFactory.decodeFile(str, new BitmapFactory$Options());
    }

    private static int a(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax > 4990 && iMax < 10240) {
            return 4;
        }
        int i4 = iMax / 1280;
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }
}
