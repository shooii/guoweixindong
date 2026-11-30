package defpackage;

import android.os.Build;
import androidx.camera.core.c;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class na1 {
    public static final String[] c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final ua1[] d;
    public static final ua1[] e;
    public static final ua1[] f;
    public static final ua1[] g;
    public static final ua1[] h;
    public static final ua1[][] i;
    public static final HashSet j;
    public static final String k;
    public final List a;
    public final ByteOrder b;

    static {
        ua1[] ua1VarArr = {new ua1("ImageWidth", 256, 3, 4), new ua1("ImageLength", 257, 3, 4), new ua1("Make", 271, 2), new ua1("Model", 272, 2), new ua1("Orientation", 274, 3), new ua1("XResolution", 282, 5), new ua1("YResolution", 283, 5), new ua1("ResolutionUnit", 296, 3), new ua1("Software", 305, 2), new ua1("DateTime", 306, 2), new ua1("YCbCrPositioning", 531, 3), new ua1("SubIFDPointer", 330, 4), new ua1("ExifIFDPointer", 34665, 4), new ua1("GPSInfoIFDPointer", 34853, 4)};
        d = ua1VarArr;
        ua1[] ua1VarArr2 = {new ua1("ExposureTime", 33434, 5), new ua1("FNumber", 33437, 5), new ua1("ExposureProgram", 34850, 3), new ua1("PhotographicSensitivity", 34855, 3), new ua1("SensitivityType", 34864, 3), new ua1("ExifVersion", 36864, 2), new ua1("DateTimeOriginal", 36867, 2), new ua1("DateTimeDigitized", 36868, 2), new ua1("ComponentsConfiguration", 37121, 7), new ua1("ShutterSpeedValue", 37377, 10), new ua1("ApertureValue", 37378, 5), new ua1("BrightnessValue", 37379, 10), new ua1("ExposureBiasValue", 37380, 10), new ua1("MaxApertureValue", 37381, 5), new ua1("MeteringMode", 37383, 3), new ua1("LightSource", 37384, 3), new ua1("Flash", 37385, 3), new ua1("FocalLength", 37386, 5), new ua1("SubSecTime", 37520, 2), new ua1("SubSecTimeOriginal", 37521, 2), new ua1("SubSecTimeDigitized", 37522, 2), new ua1("FlashpixVersion", 40960, 7), new ua1("ColorSpace", 40961, 3), new ua1("PixelXDimension", 40962, 3, 4), new ua1("PixelYDimension", 40963, 3, 4), new ua1("InteroperabilityIFDPointer", 40965, 4), new ua1("FocalPlaneResolutionUnit", 41488, 3), new ua1("SensingMethod", 41495, 3), new ua1("FileSource", 41728, 7), new ua1("SceneType", 41729, 7), new ua1("CustomRendered", 41985, 3), new ua1("ExposureMode", 41986, 3), new ua1("WhiteBalance", 41987, 3), new ua1("SceneCaptureType", 41990, 3), new ua1("Contrast", 41992, 3), new ua1("Saturation", 41993, 3), new ua1("Sharpness", 41994, 3)};
        e = ua1VarArr2;
        ua1[] ua1VarArr3 = {new ua1("GPSVersionID", 0, 1), new ua1("GPSLatitudeRef", 1, 2), new ua1("GPSLatitude", 2, 5, 10), new ua1("GPSLongitudeRef", 3, 2), new ua1("GPSLongitude", 4, 5, 10), new ua1("GPSAltitudeRef", 5, 1), new ua1("GPSAltitude", 6, 5), new ua1("GPSTimeStamp", 7, 5), new ua1("GPSSpeedRef", 12, 2), new ua1("GPSTrackRef", 14, 2), new ua1("GPSImgDirectionRef", 16, 2), new ua1("GPSDestBearingRef", 23, 2), new ua1("GPSDestDistanceRef", 25, 2)};
        f = ua1VarArr3;
        g = new ua1[]{new ua1("SubIFDPointer", 330, 4), new ua1("ExifIFDPointer", 34665, 4), new ua1("GPSInfoIFDPointer", 34853, 4), new ua1("InteroperabilityIFDPointer", 40965, 4)};
        ua1[] ua1VarArr4 = {new ua1("InteroperabilityIndex", 1, 2)};
        h = ua1VarArr4;
        i = new ua1[][]{ua1VarArr, ua1VarArr2, ua1VarArr3, ua1VarArr4};
        j = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        k = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    public na1(ByteOrder byteOrder, List list) {
        hw3.j(list.size() == i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.b = byteOrder;
        this.a = list;
    }

    public static /* synthetic */ String a() {
        return k;
    }

    public static na1$b b() {
        return new na1$b(ByteOrder.BIG_ENDIAN).c("Orientation", String.valueOf(1)).c("XResolution", "72/1").c("YResolution", "72/1").c("ResolutionUnit", String.valueOf(2)).c("YCbCrPositioning", String.valueOf(1)).c("Make", Build.MANUFACTURER).c("Model", Build.MODEL);
    }

    public static na1 c(c cVar, int i2) {
        na1$b na1_bB = b();
        if (cVar.L() != null) {
            cVar.L().a(na1_bB);
        }
        na1_bB.m(i2);
        return na1_bB.j(cVar.getWidth()).i(cVar.getHeight()).a();
    }

    public Map d(int i2) {
        hw3.c(i2, 0, i.length, "Invalid IFD index: " + i2 + ". Index should be between [0, EXIF_TAGS.length] ");
        return (Map) this.a.get(i2);
    }

    public ByteOrder e() {
        return this.b;
    }
}
