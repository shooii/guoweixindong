package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo$AudioCapabilities;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecInfo$CodecProfileLevel;
import android.media.MediaCodecInfo$VideoCapabilities;
import android.os.Build;
import android.os.Build$VERSION;
import android.util.Pair;
import android.util.Range;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nt2 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo$CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public float o = -3.4028235E38f;
    public int m = -1;
    public int n = -1;

    public nt2(String str, String str2, String str3, MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = (String) fw3.n(str);
        this.b = str2;
        this.c = str3;
        this.d = mediaCodecInfo$CodecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.k = z7;
        this.l = vz2.o(str2);
    }

    public static boolean A(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public static boolean B() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    public static boolean C(String str, int i) {
        if (!"video/hevc".equals(str) || 2 != i) {
            return false;
        }
        String str2 = Build.DEVICE;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    public static boolean D(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    public static nt2 E(String str, String str2, String str3, MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new nt2(str, str2, str3, mediaCodecInfo$CodecCapabilities, z, z2, z3, (z4 || mediaCodecInfo$CodecCapabilities == null || !j(mediaCodecInfo$CodecCapabilities)) ? false : true, mediaCodecInfo$CodecCapabilities != null && v(mediaCodecInfo$CodecCapabilities), z5 || (mediaCodecInfo$CodecCapabilities != null && u(mediaCodecInfo$CodecCapabilities)), o(mediaCodecInfo$CodecCapabilities));
    }

    public static int a(String str, String str2, int i) {
        int i2;
        if (i > 1 || i > 0 || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2)) {
            return i;
        }
        if ("audio/ac3".equals(str2)) {
            i2 = 6;
        } else {
            i2 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        nn2.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    public static Point b(MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilities, int i, int i2) {
        int widthAlignment = mediaCodecInfo$VideoCapabilities.getWidthAlignment();
        int heightAlignment = mediaCodecInfo$VideoCapabilities.getHeightAlignment();
        return new Point(f85.j(i, widthAlignment) * widthAlignment, f85.j(i2, heightAlignment) * heightAlignment);
    }

    public static boolean d(MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilities, int i, int i2, double d) {
        Point pointB = b(mediaCodecInfo$VideoCapabilities, i, i2);
        int i3 = pointB.x;
        int i4 = pointB.y;
        if (d == -1.0d || d < 1.0d) {
            return mediaCodecInfo$VideoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!mediaCodecInfo$VideoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = mediaCodecInfo$VideoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    public static MediaCodecInfo$CodecProfileLevel[] g(Context context, MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        MediaCodecInfo$AudioCapabilities audioCapabilities;
        int i = ((mediaCodecInfo$CodecCapabilities == null || (audioCapabilities = mediaCodecInfo$CodecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
        return f85.B0(context) ? new MediaCodecInfo$CodecProfileLevel[]{yt2.f(1026, i)} : new MediaCodecInfo$CodecProfileLevel[]{yt2.f(257, i), yt2.f(513, i), yt2.f(514, i), yt2.f(1026, i), yt2.f(1028, i)};
    }

    public static boolean j(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return mediaCodecInfo$CodecCapabilities.isFeatureSupported("adaptive-playback");
    }

    public static boolean o(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return Build$VERSION.SDK_INT >= 35 && mediaCodecInfo$CodecCapabilities != null && mediaCodecInfo$CodecCapabilities.isFeatureSupported("detached-surface") && !B();
    }

    public static boolean u(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return mediaCodecInfo$CodecCapabilities.isFeatureSupported("secure-playback");
    }

    public static boolean v(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        return mediaCodecInfo$CodecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public static boolean z(String str) {
        return "audio/opus".equals(str);
    }

    public Point c(int i, int i2) {
        MediaCodecInfo$VideoCapabilities videoCapabilities;
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities = this.d;
        if (mediaCodecInfo$CodecCapabilities == null || (videoCapabilities = mediaCodecInfo$CodecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i, i2);
    }

    public mp0 e(zr1 zr1Var, zr1 zr1Var2) {
        zr1 zr1Var3;
        zr1 zr1Var4;
        int i;
        int i2 = !Objects.equals(zr1Var.o, zr1Var2.o) ? 8 : 0;
        if (this.l) {
            if (zr1Var.A != zr1Var2.A) {
                i2 |= DataUtil.SIZE_1K;
            }
            boolean z = (zr1Var.v == zr1Var2.v && zr1Var.w == zr1Var2.w) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!rf0.h(zr1Var.E) || !rf0.h(zr1Var2.E)) && !Objects.equals(zr1Var.E, zr1Var2.E)) {
                i2 |= 2048;
            }
            if (A(this.a) && !zr1Var.f(zr1Var2)) {
                i2 |= 2;
            }
            int i3 = zr1Var.x;
            if (i3 != -1 && (i = zr1Var.y) != -1 && i3 == zr1Var2.x && i == zr1Var2.y && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(zr1Var2.o, "video/dolby-vision")) {
                Pair pairT = zc0.t(zr1Var);
                Pair pairT2 = zc0.t(zr1Var2);
                if (pairT == null || pairT2 == null || !((Integer) pairT.first).equals(pairT2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new mp0(this.a, zr1Var, zr1Var2, zr1Var.f(zr1Var2) ? 3 : 2, 0);
            }
            zr1Var3 = zr1Var;
            zr1Var4 = zr1Var2;
        } else {
            zr1Var3 = zr1Var;
            zr1Var4 = zr1Var2;
            if (zr1Var3.G != zr1Var4.G) {
                i2 |= 4096;
            }
            if (zr1Var3.H != zr1Var4.H) {
                i2 |= 8192;
            }
            if (zr1Var3.I != zr1Var4.I) {
                i2 |= 16384;
            }
            if (i2 == 0 && (this.b.equals("audio/mp4a-latm") || this.b.equals("audio/ac4"))) {
                Pair pairT3 = zc0.t(zr1Var3);
                Pair pairT4 = zc0.t(zr1Var4);
                if (pairT3 != null && pairT4 != null) {
                    int iIntValue = ((Integer) pairT3.first).intValue();
                    int iIntValue2 = ((Integer) pairT4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new mp0(this.a, zr1Var3, zr1Var4, 3, 0);
                    }
                    if (this.b.equals("audio/ac4") && pairT3.equals(pairT4)) {
                        return new mp0(this.a, zr1Var3, zr1Var4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (this.b.equals("audio/eac3-joc") || this.b.equals("audio/eac3"))) {
                return new mp0(this.a, zr1Var3, zr1Var4, 3, 0);
            }
            if (!zr1Var3.f(zr1Var4)) {
                i2 |= 32;
            }
            if (z(this.b)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new mp0(this.a, zr1Var3, zr1Var4, 1, 0);
            }
        }
        return new mp0(this.a, zr1Var3, zr1Var4, 0, i2);
    }

    public final float f(int i, int i2) {
        float f = 1024.0f;
        if (w(i, i2, 1024.0d)) {
            return 1024.0f;
        }
        float f2 = BitmapDescriptorFactory.HUE_RED;
        while (true) {
            float f3 = f - f2;
            if (Math.abs(f3) <= 5.0f) {
                return f2;
            }
            float f4 = (f3 / 2.0f) + f2;
            if (w(i, i2, f4)) {
                f2 = f4;
            } else {
                f = f4;
            }
        }
    }

    public float h(int i, int i2) {
        if (!this.l) {
            return -3.4028235E38f;
        }
        float f = this.o;
        if (f != -3.4028235E38f && this.m == i && this.n == i2) {
            return f;
        }
        float f2 = f(i, i2);
        this.o = f2;
        this.m = i;
        this.n = i2;
        return f2;
    }

    public MediaCodecInfo$CodecProfileLevel[] i() {
        MediaCodecInfo$CodecProfileLevel[] mediaCodecInfo$CodecProfileLevelArr;
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities = this.d;
        return (mediaCodecInfo$CodecCapabilities == null || (mediaCodecInfo$CodecProfileLevelArr = mediaCodecInfo$CodecCapabilities.profileLevels) == null) ? new MediaCodecInfo$CodecProfileLevel[0] : mediaCodecInfo$CodecProfileLevelArr;
    }

    public boolean k(int i) {
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities = this.d;
        if (mediaCodecInfo$CodecCapabilities == null) {
            y("channelCount.caps");
            return false;
        }
        MediaCodecInfo$AudioCapabilities audioCapabilities = mediaCodecInfo$CodecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("channelCount.aCaps");
            return false;
        }
        if (a(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        y("channelCount.support, " + i);
        return false;
    }

    public boolean l(int i) {
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities = this.d;
        if (mediaCodecInfo$CodecCapabilities == null) {
            y("sampleRate.caps");
            return false;
        }
        MediaCodecInfo$AudioCapabilities audioCapabilities = mediaCodecInfo$CodecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            y("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        y("sampleRate.support, " + i);
        return false;
    }

    public final boolean m(Context context, zr1 zr1Var, boolean z) {
        Pair pairT = zc0.t(zr1Var);
        String str = zr1Var.o;
        if (str != null && str.equals("video/mv-hevc")) {
            String strP = vz2.p(this.c);
            if (strP.equals("video/mv-hevc")) {
                return true;
            }
            if (strP.equals("video/hevc")) {
                pairT = yt2.q(zr1Var);
            }
        }
        if (pairT == null) {
            return true;
        }
        int iIntValue = ((Integer) pairT.first).intValue();
        int iIntValue2 = ((Integer) pairT.second).intValue();
        if ("video/dolby-vision".equals(zr1Var.o)) {
            String str2 = this.b;
            str2.getClass();
            switch (str2) {
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    iIntValue2 = 0;
                    break;
            }
        }
        if (!this.l && !this.b.equals("audio/ac4") && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo$CodecProfileLevel[] mediaCodecInfo$CodecProfileLevelArrI = i();
        if (this.b.equals("audio/ac4") && mediaCodecInfo$CodecProfileLevelArrI.length == 0) {
            mediaCodecInfo$CodecProfileLevelArrI = g(context, this.d);
        }
        for (MediaCodecInfo$CodecProfileLevel mediaCodecInfo$CodecProfileLevel : mediaCodecInfo$CodecProfileLevelArrI) {
            if (mediaCodecInfo$CodecProfileLevel.profile == iIntValue && ((mediaCodecInfo$CodecProfileLevel.level >= iIntValue2 || !z) && !C(this.b, iIntValue))) {
                return true;
            }
        }
        y("codec.profileLevel, " + zr1Var.k + ", " + this.c);
        return false;
    }

    public final boolean n(zr1 zr1Var) {
        return (Objects.equals(zr1Var.o, "audio/flac") && zr1Var.I == 22 && Build$VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public boolean p(Context context, zr1 zr1Var) {
        return s(zr1Var) && m(context, zr1Var, false) && n(zr1Var);
    }

    public boolean q(Context context, zr1 zr1Var) {
        int i;
        int i2;
        if (!s(zr1Var) || !m(context, zr1Var, true) || !n(zr1Var)) {
            return false;
        }
        if (!this.l) {
            int i3 = zr1Var.H;
            return (i3 == -1 || l(i3)) && ((i = zr1Var.G) == -1 || k(i));
        }
        int i4 = zr1Var.v;
        if (i4 <= 0 || (i2 = zr1Var.w) <= 0) {
            return true;
        }
        return w(i4, i2, zr1Var.z);
    }

    public boolean r() {
        if ("video/x-vnd.on2.vp9".equals(this.b)) {
            for (MediaCodecInfo$CodecProfileLevel mediaCodecInfo$CodecProfileLevel : i()) {
                if (mediaCodecInfo$CodecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean s(zr1 zr1Var) {
        return this.b.equals(zr1Var.o) || this.b.equals(yt2.g(zr1Var));
    }

    public boolean t(zr1 zr1Var) {
        if (this.l) {
            return this.e;
        }
        Pair pairT = zc0.t(zr1Var);
        return pairT != null && ((Integer) pairT.first).intValue() == 42;
    }

    public String toString() {
        return this.a;
    }

    public boolean w(int i, int i2, double d) {
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities = this.d;
        if (mediaCodecInfo$CodecCapabilities == null) {
            y("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo$VideoCapabilities videoCapabilities = mediaCodecInfo$CodecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            y("sizeAndRate.vCaps");
            return false;
        }
        int iC = ot2.c(videoCapabilities, i, i2, d);
        if (iC == 2) {
            return true;
        }
        if (iC == 1) {
            y("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
            return false;
        }
        if (!d(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !D(this.a) || !d(videoCapabilities, i2, i, d)) {
                y("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
            x("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d);
        }
        return true;
    }

    public final void x(String str) {
        nn2.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + f85.e + "]");
    }

    public final void y(String str) {
        nn2.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + f85.e + "]");
    }
}
