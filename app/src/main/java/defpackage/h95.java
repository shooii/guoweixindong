package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Build$VERSION;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h95 implements a74 {
    public static final cn3 d = cn3.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new h95$a());
    public static final cn3 e = cn3.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new h95$b());
    public static final h95$f f = new h95$f();
    public static final List g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));
    public final h95$e a;
    public final dr b;
    public final h95$f c;

    public h95(dr drVar, h95$e h95_e, h95$f h95_f) {
        this.b = drVar;
        this.a = h95_e;
        this.c = h95_f;
    }

    public static a74 c(dr drVar) {
        return new h95(drVar, new h95$c(null));
    }

    public static a74 d(dr drVar) {
        return new h95(drVar, new h95$d());
    }

    public static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (j()) {
            try {
                if (i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    Log.isLoggable("VideoDecoder", 3);
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                Log.isLoggable("VideoDecoder", 3);
                return bitmap;
            }
        }
        return bitmap;
    }

    public static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    public static Bitmap h(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, k31 k31Var) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fB = k31Var.b(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fB), Math.round(fB * i5));
        } catch (Throwable unused) {
            Log.isLoggable("VideoDecoder", 3);
            return null;
        }
    }

    public static boolean i(MediaMetadataRetriever mediaMetadataRetriever) {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i = Integer.parseInt(strExtractMetadata);
        return (i == 7 || i == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    public static boolean j() {
        if (Build.MODEL.startsWith("Pixel") && Build$VERSION.SDK_INT == 33) {
            return k();
        }
        int i = Build$VERSION.SDK_INT;
        return i >= 30 && i < 33;
    }

    public static boolean k() {
        Iterator it = g.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static a74 m(dr drVar) {
        return new h95(drVar, new h95$g());
    }

    @Override // defpackage.a74
    public boolean a(Object obj, jn3 jn3Var) {
        return true;
    }

    @Override // defpackage.a74
    public u64 b(Object obj, int i, int i2, jn3 jn3Var) throws IOException {
        long jLongValue = ((Long) jn3Var.c(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            fi3.a("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", jLongValue);
            return null;
        }
        Integer num = (Integer) jn3Var.c(e);
        if (num == null) {
            num = 2;
        }
        k31 k31Var = (k31) jn3Var.c(k31.h);
        if (k31Var == null) {
            k31Var = k31.g;
        }
        k31 k31Var2 = k31Var;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.c.a();
        try {
            this.a.b(mediaMetadataRetrieverA, obj);
            return fr.c(f(obj, mediaMetadataRetrieverA, jLongValue, num.intValue(), i, i2, k31Var2), this.b);
        } finally {
            mediaMetadataRetrieverA.close();
        }
    }

    public final Bitmap f(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, k31 k31Var) {
        boolean zL = l(obj, mediaMetadataRetriever);
        Bitmap bitmapG = null;
        if (zL) {
            uk5.a("Cannot decode VP8 video on CrOS.");
            return null;
        }
        if (i2 != Integer.MIN_VALUE && i3 != Integer.MIN_VALUE && k31Var != k31.f) {
            bitmapG = h(mediaMetadataRetriever, j, i, i2, i3, k31Var);
        }
        if (bitmapG == null) {
            bitmapG = g(mediaMetadataRetriever, j, i);
        }
        Bitmap bitmapE = e(mediaMetadataRetriever, bitmapG);
        if (bitmapE != null) {
            return bitmapE;
        }
        throw new h95$h();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[DONT_GENERATE] */
    public final boolean l(Object obj, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    return false;
                }
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    this.a.a(mediaExtractor2, obj);
                    int trackCount = mediaExtractor2.getTrackCount();
                    for (int i = 0; i < trackCount; i++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i).getString("mime"))) {
                            mediaExtractor2.release();
                            return true;
                        }
                    }
                    mediaExtractor2.release();
                } catch (Throwable unused) {
                    mediaExtractor = mediaExtractor2;
                    Log.isLoggable("VideoDecoder", 3);
                }
                return false;
            } catch (Throwable unused2) {
            }
            Log.isLoggable("VideoDecoder", 3);
            return false;
        } finally {
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
        }
    }

    public h95(dr drVar, h95$e h95_e) {
        this(drVar, h95_e, f);
    }
}
