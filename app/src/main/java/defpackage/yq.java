package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yq implements d74 {
    public static final cn3 b = cn3.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final cn3 c = cn3.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    public final od a;

    public yq(od odVar) {
        this.a = odVar;
    }

    @Override // defpackage.e81
    public /* bridge */ /* synthetic */ boolean a(Object obj, File file, jn3 jn3Var) {
        return c((u64) obj, file, jn3Var);
    }

    @Override // defpackage.d74
    public a81 b(jn3 jn3Var) {
        return a81.TRANSFORMED;
    }

    public boolean c(u64 u64Var, File file, jn3 jn3Var) {
        boolean z;
        Bitmap bitmap = (Bitmap) u64Var.get();
        Bitmap$CompressFormat bitmap$CompressFormatD = d(bitmap, jn3Var);
        cy1.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), bitmap$CompressFormatD);
        try {
            long jB = sn2.b();
            int iIntValue = ((Integer) jn3Var.c(b)).intValue();
            OutputStream auVar = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        auVar = this.a != null ? new au(fileOutputStream, this.a) : fileOutputStream;
                        bitmap.compress(bitmap$CompressFormatD, iIntValue, auVar);
                        auVar.close();
                        try {
                            auVar.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException unused2) {
                        auVar = fileOutputStream;
                        Log.isLoggable("BitmapEncoder", 3);
                        if (auVar != null) {
                            try {
                                auVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        auVar = fileOutputStream;
                        if (auVar != null) {
                            try {
                                auVar.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused5) {
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + bitmap$CompressFormatD + " of size " + b85.g(bitmap) + " in " + sn2.a(jB) + ", options format: " + jn3Var.c(c) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                cy1.e();
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            cy1.e();
            throw th3;
        }
    }

    public final Bitmap$CompressFormat d(Bitmap bitmap, jn3 jn3Var) {
        Bitmap$CompressFormat bitmap$CompressFormat = (Bitmap$CompressFormat) jn3Var.c(c);
        if (bitmap$CompressFormat != null) {
            return bitmap$CompressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap$CompressFormat.PNG : Bitmap$CompressFormat.JPEG;
    }
}
