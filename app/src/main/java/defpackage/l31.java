package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.BitmapFactory$Options;
import android.graphics.ColorSpace;
import android.graphics.ColorSpace$Named;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l31 {
    public static final cn3 f = cn3.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", ko0.DEFAULT);
    public static final cn3 g = cn3.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final cn3 h = k31.h;
    public static final cn3 i;
    public static final cn3 j;
    public static final Set k;
    public static final l31$b l;
    public static final Set m;
    public static final Queue n;
    public final dr a;
    public final DisplayMetrics b;
    public final od c;
    public final List d;
    public final oz1 e = oz1.b();

    static {
        Boolean bool = Boolean.FALSE;
        i = cn3.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = cn3.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new l31$a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        n = b85.e(0);
    }

    public l31(List list, DisplayMetrics displayMetrics, dr drVar, od odVar) {
        this.d = list;
        this.b = (DisplayMetrics) cw3.d(displayMetrics);
        this.a = (dr) cw3.d(drVar);
        this.c = (od) cw3.d(odVar);
    }

    public static int a(double d) {
        int iL = l(d);
        int iX = x(((double) iL) * d);
        return x((d / ((double) (iX / iL))) * ((double) iX));
    }

    public static void c(ImageHeaderParser$ImageType imageHeaderParser$ImageType, m72 m72Var, l31$b l31_b, dr drVar, k31 k31Var, int i2, int i3, int i4, int i5, int i6, BitmapFactory$Options bitmapFactory$Options) {
        int i7;
        int i8;
        int i9;
        int iFloor;
        int iFloor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageHeaderParser$ImageType);
                return;
            }
            return;
        }
        if (r(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float fB = k31Var.b(i7, i8, i5, i6);
        if (fB <= BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + k31Var + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        k31$g k31_gA = k31Var.a(i7, i8, i5, i6);
        if (k31_gA == null) {
            xm5.a("Cannot round with null rounding");
            return;
        }
        float f2 = i7;
        float f3 = i8;
        int i10 = i7;
        int i11 = i8;
        int iX = i10 / x(fB * f2);
        int iX2 = i11 / x(fB * f3);
        k31$g k31_g = k31$g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(k31_gA == k31_g ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (k31_gA == k31_g && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        bitmapFactory$Options.inSampleSize = iMax;
        if (imageHeaderParser$ImageType == ImageHeaderParser$ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i9 = 0;
            iFloor = (int) Math.ceil(f2 / fMin);
            iFloor2 = (int) Math.ceil(f3 / fMin);
            int i12 = iMax / 8;
            if (i12 > 0) {
                iFloor /= i12;
                iFloor2 /= i12;
            }
        } else {
            i9 = 0;
            if (imageHeaderParser$ImageType == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageType == ImageHeaderParser$ImageType.PNG_A) {
                float f4 = iMax;
                iFloor = (int) Math.floor(f2 / f4);
                iFloor2 = (int) Math.floor(f3 / f4);
            } else if (imageHeaderParser$ImageType.isWebp()) {
                float f5 = iMax;
                iFloor = Math.round(f2 / f5);
                iFloor2 = Math.round(f3 / f5);
            } else if (i10 % iMax == 0 && i11 % iMax == 0) {
                iFloor = i10 / iMax;
                iFloor2 = i11 / iMax;
            } else {
                int[] iArrM = m(m72Var, bitmapFactory$Options, l31_b, drVar);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = k31Var.b(iFloor, iFloor2, i5, i6);
        bitmapFactory$Options.inTargetDensity = a(dB);
        bitmapFactory$Options.inDensity = l(dB);
        if (s(bitmapFactory$Options)) {
            bitmapFactory$Options.inScaled = true;
        } else {
            int i13 = i9;
            bitmapFactory$Options.inTargetDensity = i13;
            bitmapFactory$Options.inDensity = i13;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i6 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + bitmapFactory$Options.inTargetDensity + ", density: " + bitmapFactory$Options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap i(m72 m72Var, BitmapFactory$Options bitmapFactory$Options, l31$b l31_b, dr drVar) {
        Bitmap bitmapI;
        if (!bitmapFactory$Options.inJustDecodeBounds) {
            l31_b.a();
            m72Var.b();
        }
        int i2 = bitmapFactory$Options.outWidth;
        int i3 = bitmapFactory$Options.outHeight;
        String str = bitmapFactory$Options.outMimeType;
        v25.i().lock();
        try {
            try {
                bitmapI = m72Var.a(bitmapFactory$Options);
            } catch (IllegalArgumentException e) {
                IOException iOExceptionU = u(e, i2, i3, str, bitmapFactory$Options);
                Log.isLoggable("Downsampler", 3);
                Bitmap bitmap = bitmapFactory$Options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionU;
                }
                try {
                    drVar.c(bitmap);
                    bitmapFactory$Options.inBitmap = null;
                    bitmapI = i(m72Var, bitmapFactory$Options, l31_b, drVar);
                } catch (IOException unused) {
                    throw iOExceptionU;
                }
            }
            v25.i().unlock();
            return bitmapI;
        } catch (Throwable th) {
            v25.i().unlock();
            throw th;
        }
    }

    public static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static synchronized BitmapFactory$Options k() {
        BitmapFactory$Options bitmapFactory$Options;
        Queue queue = n;
        synchronized (queue) {
            bitmapFactory$Options = (BitmapFactory$Options) queue.poll();
        }
        if (bitmapFactory$Options == null) {
            bitmapFactory$Options = new BitmapFactory$Options();
            w(bitmapFactory$Options);
        }
        return bitmapFactory$Options;
    }

    public static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] m(m72 m72Var, BitmapFactory$Options bitmapFactory$Options, l31$b l31_b, dr drVar) {
        bitmapFactory$Options.inJustDecodeBounds = true;
        i(m72Var, bitmapFactory$Options, l31_b, drVar);
        bitmapFactory$Options.inJustDecodeBounds = false;
        return new int[]{bitmapFactory$Options.outWidth, bitmapFactory$Options.outHeight};
    }

    public static String n(BitmapFactory$Options bitmapFactory$Options) {
        return j(bitmapFactory$Options.inBitmap);
    }

    public static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static boolean s(BitmapFactory$Options bitmapFactory$Options) {
        int i2;
        int i3 = bitmapFactory$Options.inTargetDensity;
        return i3 > 0 && (i2 = bitmapFactory$Options.inDensity) > 0 && i3 != i2;
    }

    public static void t(int i2, int i3, String str, BitmapFactory$Options bitmapFactory$Options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + n(bitmapFactory$Options) + " for [" + i4 + "x" + i5 + "], sample size: " + bitmapFactory$Options.inSampleSize + ", density: " + bitmapFactory$Options.inDensity + ", target density: " + bitmapFactory$Options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + sn2.a(j2));
    }

    public static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory$Options bitmapFactory$Options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(bitmapFactory$Options), illegalArgumentException);
    }

    public static void v(BitmapFactory$Options bitmapFactory$Options) {
        w(bitmapFactory$Options);
        Queue queue = n;
        synchronized (queue) {
            queue.offer(bitmapFactory$Options);
        }
    }

    public static void w(BitmapFactory$Options bitmapFactory$Options) {
        bitmapFactory$Options.inTempStorage = null;
        bitmapFactory$Options.inDither = false;
        bitmapFactory$Options.inScaled = false;
        bitmapFactory$Options.inSampleSize = 1;
        bitmapFactory$Options.inPreferredConfig = null;
        bitmapFactory$Options.inJustDecodeBounds = false;
        bitmapFactory$Options.inDensity = 0;
        bitmapFactory$Options.inTargetDensity = 0;
        bitmapFactory$Options.inPreferredColorSpace = null;
        bitmapFactory$Options.outColorSpace = null;
        bitmapFactory$Options.outConfig = null;
        bitmapFactory$Options.outWidth = 0;
        bitmapFactory$Options.outHeight = 0;
        bitmapFactory$Options.outMimeType = null;
        bitmapFactory$Options.inBitmap = null;
        bitmapFactory$Options.inMutable = true;
    }

    public static int x(double d) {
        return (int) (d + 0.5d);
    }

    public static void y(BitmapFactory$Options bitmapFactory$Options, dr drVar, int i2, int i3) {
        Bitmap$Config bitmap$Config = bitmapFactory$Options.inPreferredConfig;
        if (bitmap$Config == Bitmap$Config.HARDWARE) {
            return;
        }
        Bitmap$Config bitmap$Config2 = bitmapFactory$Options.outConfig;
        if (bitmap$Config2 != null) {
            bitmap$Config = bitmap$Config2;
        }
        bitmapFactory$Options.inBitmap = drVar.e(i2, i3, bitmap$Config);
    }

    public final void b(m72 m72Var, ko0 ko0Var, boolean z, boolean z2, BitmapFactory$Options bitmapFactory$Options, int i2, int i3) {
        boolean zHasAlpha;
        if (this.e.i(i2, i3, bitmapFactory$Options, z, z2)) {
            return;
        }
        if (ko0Var == ko0.PREFER_ARGB_8888) {
            bitmapFactory$Options.inPreferredConfig = Bitmap$Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = m72Var.d().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(ko0Var);
            }
            zHasAlpha = false;
        }
        Bitmap$Config bitmap$Config = zHasAlpha ? Bitmap$Config.ARGB_8888 : Bitmap$Config.RGB_565;
        bitmapFactory$Options.inPreferredConfig = bitmap$Config;
        if (bitmap$Config == Bitmap$Config.RGB_565) {
            bitmapFactory$Options.inDither = true;
        }
    }

    public final u64 d(m72 m72Var, int i2, int i3, jn3 jn3Var, l31$b l31_b) {
        byte[] bArr = (byte[]) this.c.c(DataUtil.SIZE_64K, byte[].class);
        BitmapFactory$Options bitmapFactory$OptionsK = k();
        bitmapFactory$OptionsK.inTempStorage = bArr;
        ko0 ko0Var = (ko0) jn3Var.c(f);
        rw3 rw3Var = (rw3) jn3Var.c(g);
        k31 k31Var = (k31) jn3Var.c(k31.h);
        boolean zBooleanValue = ((Boolean) jn3Var.c(i)).booleanValue();
        cn3 cn3Var = j;
        try {
            return fr.c(h(m72Var, bitmapFactory$OptionsK, k31Var, ko0Var, rw3Var, jn3Var.c(cn3Var) != null && ((Boolean) jn3Var.c(cn3Var)).booleanValue(), i2, i3, zBooleanValue, l31_b), this.a);
        } finally {
            v(bitmapFactory$OptionsK);
            this.c.put(bArr);
        }
    }

    public u64 e(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, jn3 jn3Var) {
        return d(new m72$c(parcelFileDescriptor, this.d, this.c), i2, i3, jn3Var, l);
    }

    public u64 f(InputStream inputStream, int i2, int i3, jn3 jn3Var, l31$b l31_b) {
        return d(new m72$b(inputStream, this.d, this.c), i2, i3, jn3Var, l31_b);
    }

    public u64 g(ByteBuffer byteBuffer, int i2, int i3, jn3 jn3Var) {
        return d(new m72$a(byteBuffer, this.d, this.c), i2, i3, jn3Var, l);
    }

    public final Bitmap h(m72 m72Var, BitmapFactory$Options bitmapFactory$Options, k31 k31Var, ko0 ko0Var, rw3 rw3Var, boolean z, int i2, int i3, boolean z2, l31$b l31_b) {
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jB = sn2.b();
        int[] iArrM = m(m72Var, bitmapFactory$Options, l31_b, this.a);
        int i4 = iArrM[0];
        int i5 = iArrM[1];
        String str2 = bitmapFactory$Options.outMimeType;
        boolean z3 = (i4 == -1 || i5 == -1) ? false : z;
        int iC = m72Var.c();
        int iJ = v25.j(iC);
        boolean zM = v25.m(iC);
        int i6 = i2;
        if (i6 == Integer.MIN_VALUE) {
            i6 = r(iJ) ? i5 : i4;
        }
        if (i3 == -2147483648) {
            i3 = r(iJ) ? i4 : i5;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = m72Var.d();
        c(imageHeaderParser$ImageTypeD, m72Var, l31_b, this.a, k31Var, iJ, i4, i5, i6, i3, bitmapFactory$Options);
        int i7 = i6;
        int i8 = i3;
        b(m72Var, ko0Var, z3, zM, bitmapFactory$Options, i7, i8);
        if (z(imageHeaderParser$ImageTypeD)) {
            if (i4 < 0 || i5 < 0 || !z2) {
                float f2 = s(bitmapFactory$Options) ? bitmapFactory$Options.inTargetDensity / bitmapFactory$Options.inDensity : 1.0f;
                int i9 = bitmapFactory$Options.inSampleSize;
                float f3 = i4;
                float f4 = i9;
                int iCeil = (int) Math.ceil(f3 / f4);
                int iCeil2 = (int) Math.ceil(i5 / f4);
                int iRound2 = Math.round(iCeil * f2);
                iRound = Math.round(iCeil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound2 + "x" + iRound + "] for source [" + i4 + "x" + i5 + "], sampleSize: " + i9 + ", targetDensity: " + bitmapFactory$Options.inTargetDensity + ", density: " + bitmapFactory$Options.inDensity + ", density multiplier: " + f2);
                }
                i7 = iRound2;
            } else {
                str = "Downsampler";
                iRound = i8;
            }
            if (i7 > 0 && iRound > 0) {
                y(bitmapFactory$Options, this.a, i7, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (rw3Var != null) {
            bitmapFactory$Options.inPreferredColorSpace = ColorSpace.get((rw3Var == rw3.DISPLAY_P3 && (colorSpace = bitmapFactory$Options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace$Named.DISPLAY_P3 : ColorSpace$Named.SRGB);
        }
        Bitmap bitmapI = i(m72Var, bitmapFactory$Options, l31_b, this.a);
        l31_b.b(this.a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i4, i5, str2, bitmapFactory$Options, bitmapI, i2, i3, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.b.densityDpi);
        Bitmap bitmapN = v25.n(this.a, bitmapI, iC);
        if (!bitmapI.equals(bitmapN)) {
            this.a.c(bitmapI);
        }
        return bitmapN;
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean z(ImageHeaderParser$ImageType imageHeaderParser$ImageType) {
        return true;
    }
}
