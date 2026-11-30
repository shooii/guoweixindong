package defpackage;

import android.content.res.AssetManager$AssetInputStream;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import cn.jiguang.android.BuildConfig;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oa1 {
    public static SimpleDateFormat T;
    public static SimpleDateFormat U;
    public static final oa1$d[] Y;
    public static final oa1$d[] Z;
    public static final oa1$d[] a0;
    public static final oa1$d[] b0;
    public static final oa1$d[] c0;
    public static final oa1$d d0;
    public static final oa1$d[] e0;
    public static final oa1$d[] f0;
    public static final oa1$d[] g0;
    public static final oa1$d[] h0;
    public static final oa1$d[][] i0;
    public static final oa1$d[] j0;
    public static final HashMap[] k0;
    public static final HashMap[] l0;
    public static final HashSet m0;
    public static final HashMap n0;
    public static final Charset o0;
    public static final byte[] p0;
    public static final byte[] q0;
    public static final Pattern r0;
    public static final Pattern s0;
    public static final Pattern t0;
    public static final Pattern u0;
    public String a;
    public FileDescriptor b;
    public AssetManager$AssetInputStream c;
    public int d;
    public boolean e;
    public final HashMap[] f;
    public Set g;
    public ByteOrder h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public static final boolean u = Log.isLoggable("ExifInterface", 3);
    public static final List v = Arrays.asList(1, 6, 3, 8);
    public static final List w = Arrays.asList(2, 7, 4, 5);
    public static final int[] x = {8, 8, 8};
    public static final int[] y = {4};
    public static final int[] z = {8};
    public static final byte[] A = {-1, -40, -1};
    public static final byte[] B = {102, 116, 121, 112};
    public static final byte[] C = {109, 105, 102, Command.COMMAND_TRANSPARENCY_GAIN};
    public static final byte[] D = {104, 101, 105, 99};
    public static final byte[] E = {79, 76, 89, 77, 80, 0};
    public static final byte[] F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] G = {-119, 80, 78, 71, Command.INFO_IS_TWS, 10, 26, 10};
    public static final byte[] H = {101, 88, 73, 102};
    public static final byte[] I = {73, 72, 68, 82};
    public static final byte[] J = {73, 69, 78, 68};
    public static final byte[] K = {82, 73, 70, 70};
    public static final byte[] L = {87, 69, 66, 80};
    public static final byte[] M = {69, 88, 73, 70};
    public static final byte[] N = {-99, 1, Command.COMMAND_FIND_DEVICE};
    public static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] X = {Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 83, 67, 73, 73, 0, 0, 0};

    static {
        oa1$d[] oa1_dArr = {new oa1$d("NewSubfileType", 254, 4), new oa1$d("SubfileType", BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 4), new oa1$d("ImageWidth", 256, 3, 4), new oa1$d("ImageLength", 257, 3, 4), new oa1$d("BitsPerSample", 258, 3), new oa1$d("Compression", 259, 3), new oa1$d("PhotometricInterpretation", 262, 3), new oa1$d("ImageDescription", 270, 2), new oa1$d("Make", 271, 2), new oa1$d("Model", 272, 2), new oa1$d("StripOffsets", 273, 3, 4), new oa1$d("Orientation", 274, 3), new oa1$d("SamplesPerPixel", 277, 3), new oa1$d("RowsPerStrip", 278, 3, 4), new oa1$d("StripByteCounts", 279, 3, 4), new oa1$d("XResolution", 282, 5), new oa1$d("YResolution", 283, 5), new oa1$d("PlanarConfiguration", 284, 3), new oa1$d("ResolutionUnit", 296, 3), new oa1$d("TransferFunction", 301, 3), new oa1$d("Software", 305, 2), new oa1$d("DateTime", 306, 2), new oa1$d("Artist", 315, 2), new oa1$d("WhitePoint", 318, 5), new oa1$d("PrimaryChromaticities", 319, 5), new oa1$d("SubIFDPointer", 330, 4), new oa1$d("JPEGInterchangeFormat", 513, 4), new oa1$d("JPEGInterchangeFormatLength", 514, 4), new oa1$d("YCbCrCoefficients", 529, 5), new oa1$d("YCbCrSubSampling", BuildConfig.VERSION_CODE, 3), new oa1$d("YCbCrPositioning", 531, 3), new oa1$d("ReferenceBlackWhite", 532, 5), new oa1$d("Copyright", 33432, 2), new oa1$d("ExifIFDPointer", 34665, 4), new oa1$d("GPSInfoIFDPointer", 34853, 4), new oa1$d("SensorTopBorder", 4, 4), new oa1$d("SensorLeftBorder", 5, 4), new oa1$d("SensorBottomBorder", 6, 4), new oa1$d("SensorRightBorder", 7, 4), new oa1$d("ISO", 23, 3), new oa1$d("JpgFromRaw", 46, 7), new oa1$d("Xmp", 700, 1)};
        Y = oa1_dArr;
        oa1$d[] oa1_dArr2 = {new oa1$d("ExposureTime", 33434, 5), new oa1$d("FNumber", 33437, 5), new oa1$d("ExposureProgram", 34850, 3), new oa1$d("SpectralSensitivity", 34852, 2), new oa1$d("PhotographicSensitivity", 34855, 3), new oa1$d("OECF", 34856, 7), new oa1$d("SensitivityType", 34864, 3), new oa1$d("StandardOutputSensitivity", 34865, 4), new oa1$d("RecommendedExposureIndex", 34866, 4), new oa1$d("ISOSpeed", 34867, 4), new oa1$d("ISOSpeedLatitudeyyy", 34868, 4), new oa1$d("ISOSpeedLatitudezzz", 34869, 4), new oa1$d("ExifVersion", 36864, 2), new oa1$d("DateTimeOriginal", 36867, 2), new oa1$d("DateTimeDigitized", 36868, 2), new oa1$d("OffsetTime", 36880, 2), new oa1$d("OffsetTimeOriginal", 36881, 2), new oa1$d("OffsetTimeDigitized", 36882, 2), new oa1$d("ComponentsConfiguration", 37121, 7), new oa1$d("CompressedBitsPerPixel", 37122, 5), new oa1$d("ShutterSpeedValue", 37377, 10), new oa1$d("ApertureValue", 37378, 5), new oa1$d("BrightnessValue", 37379, 10), new oa1$d("ExposureBiasValue", 37380, 10), new oa1$d("MaxApertureValue", 37381, 5), new oa1$d("SubjectDistance", 37382, 5), new oa1$d("MeteringMode", 37383, 3), new oa1$d("LightSource", 37384, 3), new oa1$d("Flash", 37385, 3), new oa1$d("FocalLength", 37386, 5), new oa1$d("SubjectArea", 37396, 3), new oa1$d("MakerNote", 37500, 7), new oa1$d("UserComment", 37510, 7), new oa1$d("SubSecTime", 37520, 2), new oa1$d("SubSecTimeOriginal", 37521, 2), new oa1$d("SubSecTimeDigitized", 37522, 2), new oa1$d("FlashpixVersion", 40960, 7), new oa1$d("ColorSpace", 40961, 3), new oa1$d("PixelXDimension", 40962, 3, 4), new oa1$d("PixelYDimension", 40963, 3, 4), new oa1$d("RelatedSoundFile", 40964, 2), new oa1$d("InteroperabilityIFDPointer", 40965, 4), new oa1$d("FlashEnergy", 41483, 5), new oa1$d("SpatialFrequencyResponse", 41484, 7), new oa1$d("FocalPlaneXResolution", 41486, 5), new oa1$d("FocalPlaneYResolution", 41487, 5), new oa1$d("FocalPlaneResolutionUnit", 41488, 3), new oa1$d("SubjectLocation", 41492, 3), new oa1$d("ExposureIndex", 41493, 5), new oa1$d("SensingMethod", 41495, 3), new oa1$d("FileSource", 41728, 7), new oa1$d("SceneType", 41729, 7), new oa1$d("CFAPattern", 41730, 7), new oa1$d("CustomRendered", 41985, 3), new oa1$d("ExposureMode", 41986, 3), new oa1$d("WhiteBalance", 41987, 3), new oa1$d("DigitalZoomRatio", 41988, 5), new oa1$d("FocalLengthIn35mmFilm", 41989, 3), new oa1$d("SceneCaptureType", 41990, 3), new oa1$d("GainControl", 41991, 3), new oa1$d("Contrast", 41992, 3), new oa1$d("Saturation", 41993, 3), new oa1$d("Sharpness", 41994, 3), new oa1$d("DeviceSettingDescription", 41995, 7), new oa1$d("SubjectDistanceRange", 41996, 3), new oa1$d("ImageUniqueID", 42016, 2), new oa1$d("CameraOwnerName", 42032, 2), new oa1$d("BodySerialNumber", 42033, 2), new oa1$d("LensSpecification", 42034, 5), new oa1$d("LensMake", 42035, 2), new oa1$d("LensModel", 42036, 2), new oa1$d("Gamma", 42240, 5), new oa1$d("DNGVersion", 50706, 1), new oa1$d("DefaultCropSize", 50720, 3, 4)};
        Z = oa1_dArr2;
        oa1$d[] oa1_dArr3 = {new oa1$d("GPSVersionID", 0, 1), new oa1$d("GPSLatitudeRef", 1, 2), new oa1$d("GPSLatitude", 2, 5, 10), new oa1$d("GPSLongitudeRef", 3, 2), new oa1$d("GPSLongitude", 4, 5, 10), new oa1$d("GPSAltitudeRef", 5, 1), new oa1$d("GPSAltitude", 6, 5), new oa1$d("GPSTimeStamp", 7, 5), new oa1$d("GPSSatellites", 8, 2), new oa1$d("GPSStatus", 9, 2), new oa1$d("GPSMeasureMode", 10, 2), new oa1$d("GPSDOP", 11, 5), new oa1$d("GPSSpeedRef", 12, 2), new oa1$d("GPSSpeed", 13, 5), new oa1$d("GPSTrackRef", 14, 2), new oa1$d("GPSTrack", 15, 5), new oa1$d("GPSImgDirectionRef", 16, 2), new oa1$d("GPSImgDirection", 17, 5), new oa1$d("GPSMapDatum", 18, 2), new oa1$d("GPSDestLatitudeRef", 19, 2), new oa1$d("GPSDestLatitude", 20, 5), new oa1$d("GPSDestLongitudeRef", 21, 2), new oa1$d("GPSDestLongitude", 22, 5), new oa1$d("GPSDestBearingRef", 23, 2), new oa1$d("GPSDestBearing", 24, 5), new oa1$d("GPSDestDistanceRef", 25, 2), new oa1$d("GPSDestDistance", 26, 5), new oa1$d("GPSProcessingMethod", 27, 7), new oa1$d("GPSAreaInformation", 28, 7), new oa1$d("GPSDateStamp", 29, 2), new oa1$d("GPSDifferential", 30, 3), new oa1$d("GPSHPositioningError", 31, 5)};
        a0 = oa1_dArr3;
        oa1$d[] oa1_dArr4 = {new oa1$d("InteroperabilityIndex", 1, 2)};
        b0 = oa1_dArr4;
        oa1$d[] oa1_dArr5 = {new oa1$d("NewSubfileType", 254, 4), new oa1$d("SubfileType", BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 4), new oa1$d("ThumbnailImageWidth", 256, 3, 4), new oa1$d("ThumbnailImageLength", 257, 3, 4), new oa1$d("BitsPerSample", 258, 3), new oa1$d("Compression", 259, 3), new oa1$d("PhotometricInterpretation", 262, 3), new oa1$d("ImageDescription", 270, 2), new oa1$d("Make", 271, 2), new oa1$d("Model", 272, 2), new oa1$d("StripOffsets", 273, 3, 4), new oa1$d("ThumbnailOrientation", 274, 3), new oa1$d("SamplesPerPixel", 277, 3), new oa1$d("RowsPerStrip", 278, 3, 4), new oa1$d("StripByteCounts", 279, 3, 4), new oa1$d("XResolution", 282, 5), new oa1$d("YResolution", 283, 5), new oa1$d("PlanarConfiguration", 284, 3), new oa1$d("ResolutionUnit", 296, 3), new oa1$d("TransferFunction", 301, 3), new oa1$d("Software", 305, 2), new oa1$d("DateTime", 306, 2), new oa1$d("Artist", 315, 2), new oa1$d("WhitePoint", 318, 5), new oa1$d("PrimaryChromaticities", 319, 5), new oa1$d("SubIFDPointer", 330, 4), new oa1$d("JPEGInterchangeFormat", 513, 4), new oa1$d("JPEGInterchangeFormatLength", 514, 4), new oa1$d("YCbCrCoefficients", 529, 5), new oa1$d("YCbCrSubSampling", BuildConfig.VERSION_CODE, 3), new oa1$d("YCbCrPositioning", 531, 3), new oa1$d("ReferenceBlackWhite", 532, 5), new oa1$d("Copyright", 33432, 2), new oa1$d("ExifIFDPointer", 34665, 4), new oa1$d("GPSInfoIFDPointer", 34853, 4), new oa1$d("DNGVersion", 50706, 1), new oa1$d("DefaultCropSize", 50720, 3, 4)};
        c0 = oa1_dArr5;
        d0 = new oa1$d("StripOffsets", 273, 3);
        oa1$d[] oa1_dArr6 = {new oa1$d("ThumbnailImage", 256, 7), new oa1$d("CameraSettingsIFDPointer", 8224, 4), new oa1$d("ImageProcessingIFDPointer", 8256, 4)};
        e0 = oa1_dArr6;
        oa1$d[] oa1_dArr7 = {new oa1$d("PreviewImageStart", 257, 4), new oa1$d("PreviewImageLength", 258, 4)};
        f0 = oa1_dArr7;
        oa1$d[] oa1_dArr8 = {new oa1$d("AspectFrame", 4371, 3)};
        g0 = oa1_dArr8;
        oa1$d[] oa1_dArr9 = {new oa1$d("ColorSpace", 55, 3)};
        h0 = oa1_dArr9;
        oa1$d[][] oa1_dArr10 = {oa1_dArr, oa1_dArr2, oa1_dArr3, oa1_dArr4, oa1_dArr5, oa1_dArr, oa1_dArr6, oa1_dArr7, oa1_dArr8, oa1_dArr9};
        i0 = oa1_dArr10;
        j0 = new oa1$d[]{new oa1$d("SubIFDPointer", 330, 4), new oa1$d("ExifIFDPointer", 34665, 4), new oa1$d("GPSInfoIFDPointer", 34853, 4), new oa1$d("InteroperabilityIFDPointer", 40965, 4), new oa1$d("CameraSettingsIFDPointer", 8224, 1), new oa1$d("ImageProcessingIFDPointer", 8256, 1)};
        k0 = new HashMap[oa1_dArr10.length];
        l0 = new HashMap[oa1_dArr10.length];
        m0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        n0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        o0 = charsetForName;
        p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            oa1$d[][] oa1_dArr11 = i0;
            if (i >= oa1_dArr11.length) {
                HashMap map = n0;
                oa1$d[] oa1_dArr12 = j0;
                map.put(Integer.valueOf(oa1_dArr12[0].a), 5);
                map.put(Integer.valueOf(oa1_dArr12[1].a), 1);
                map.put(Integer.valueOf(oa1_dArr12[2].a), 2);
                map.put(Integer.valueOf(oa1_dArr12[3].a), 3);
                map.put(Integer.valueOf(oa1_dArr12[4].a), 7);
                map.put(Integer.valueOf(oa1_dArr12[5].a), 8);
                r0 = Pattern.compile(".*[1-9].*");
                s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            k0[i] = new HashMap();
            l0[i] = new HashMap();
            for (oa1$d oa1_d : oa1_dArr11[i]) {
                k0[i].put(Integer.valueOf(oa1_d.a), oa1_d);
                l0[i].put(oa1_d.b, oa1_d);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public oa1(InputStream inputStream, int i) throws Throwable {
        oa1$d[][] oa1_dArr = i0;
        this.f = new HashMap[oa1_dArr.length];
        this.g = new HashSet(oa1_dArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            lj5.a("inputStream cannot be null");
            throw null;
        }
        this.a = null;
        if (i == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, p0.length);
            if (!x(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.e = true;
            this.c = null;
            this.b = null;
            inputStream = bufferedInputStream;
        } else if (inputStream instanceof AssetManager$AssetInputStream) {
            this.c = (AssetManager$AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (E(fileInputStream.getFD())) {
                this.c = null;
                this.b = fileInputStream.getFD();
            } else {
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        I(inputStream);
    }

    public static boolean E(FileDescriptor fileDescriptor) {
        try {
            qa1$a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean S(int i) {
        return (i == 4 || i == 9 || i == 13 || i == 14) ? false : true;
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            ce4.a();
            return 0.0d;
        }
    }

    public static Pair t(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairT = t(strArrSplit[0]);
            if (((Integer) pairT.first).intValue() == 2) {
                return pairT;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairT2 = t(strArrSplit[i]);
                int iIntValue = (((Integer) pairT2.first).equals(pairT.first) || ((Integer) pairT2.second).equals(pairT.first)) ? ((Integer) pairT.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairT.second).intValue() == -1 || !(((Integer) pairT2.first).equals(pairT.second) || ((Integer) pairT2.second).equals(pairT.second))) ? -1 : ((Integer) pairT.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairT = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairT = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairT;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static boolean x(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = p0;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr2[i] != bArr3[i]) {
                return false;
            }
            i++;
        }
    }

    public static boolean z(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public final boolean A(byte[] bArr) throws Throwable {
        oa1$b oa1_b = null;
        try {
            oa1$b oa1_b2 = new oa1$b(bArr);
            try {
                ByteOrder byteOrderL = L(oa1_b2);
                this.h = byteOrderL;
                oa1_b2.e(byteOrderL);
                short s = oa1_b2.readShort();
                boolean z2 = s == 20306 || s == 21330;
                oa1_b2.close();
                return z2;
            } catch (Exception unused) {
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean B(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = G;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public final boolean C(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    public final boolean D(byte[] bArr) throws Throwable {
        oa1$b oa1_b = null;
        try {
            oa1$b oa1_b2 = new oa1$b(bArr);
            try {
                ByteOrder byteOrderL = L(oa1_b2);
                this.h = byteOrderL;
                oa1_b2.e(byteOrderL);
                boolean z2 = oa1_b2.readShort() == 85;
                oa1_b2.close();
                return z2;
            } catch (Exception unused) {
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean F(HashMap map) throws Throwable {
        oa1$c oa1_c;
        oa1$c oa1_c2 = (oa1$c) map.get("BitsPerSample");
        if (oa1_c2 == null) {
            return false;
        }
        int[] iArr = (int[]) oa1_c2.o(this.h);
        int[] iArr2 = x;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.d != 3 || (oa1_c = (oa1$c) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iM = oa1_c.m(this.h);
        return (iM == 1 && Arrays.equals(iArr, z)) || (iM == 6 && Arrays.equals(iArr, iArr2));
    }

    public final boolean G(HashMap map) {
        oa1$c oa1_c = (oa1$c) map.get("ImageLength");
        oa1$c oa1_c2 = (oa1$c) map.get("ImageWidth");
        if (oa1_c == null || oa1_c2 == null) {
            return false;
        }
        return oa1_c.m(this.h) <= 512 && oa1_c2.m(this.h) <= 512;
    }

    public final boolean H(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = K;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = L;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[K.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            }
        }
    }

    public final void I(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            lj5.a("inputstream shouldn't be null");
            return;
        }
        for (int i = 0; i < i0.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException e) {
                    boolean z2 = u;
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (z2) {
                        K();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                a();
                if (u) {
                    K();
                }
                throw th;
            }
        }
        if (!this.e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = k(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (S(this.d)) {
            oa1$f oa1_f = new oa1$f(inputStream);
            if (this.e) {
                r(oa1_f);
            } else {
                int i2 = this.d;
                if (i2 == 12) {
                    h(oa1_f);
                } else if (i2 == 7) {
                    l(oa1_f);
                } else if (i2 == 10) {
                    q(oa1_f);
                } else {
                    o(oa1_f);
                }
            }
            oa1_f.j(this.p);
            R(oa1_f);
        } else {
            oa1$b oa1_b = new oa1$b(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                i(oa1_b, 0, 0);
            } else if (i3 == 13) {
                m(oa1_b);
            } else if (i3 == 9) {
                n(oa1_b);
            } else if (i3 == 14) {
                s(oa1_b);
            }
        }
        a();
        if (u) {
            K();
        }
    }

    public final void J(oa1$b oa1_b) throws IOException {
        ByteOrder byteOrderL = L(oa1_b);
        this.h = byteOrderL;
        oa1_b.e(byteOrderL);
        int unsignedShort = oa1_b.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            ii5.a("Invalid start code: ", Integer.toHexString(unsignedShort));
            return;
        }
        int i2 = oa1_b.readInt();
        if (i2 < 8) {
            hi5.a("Invalid first Ifd offset: ", i2);
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            oa1_b.i(i3);
        }
    }

    public final void K() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map$Entry map$Entry : this.f[i].entrySet()) {
                oa1$c oa1_c = (oa1$c) map$Entry.getValue();
                oa1_c.toString();
                oa1_c.n(this.h);
            }
            i++;
        }
    }

    public final ByteOrder L(oa1$b oa1_b) throws IOException {
        short s = oa1_b.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        ii5.a("Invalid byte order: ", Integer.toHexString(s));
        return null;
    }

    public final void M(byte[] bArr, int i) throws IOException {
        oa1$f oa1_f = new oa1$f(bArr);
        J(oa1_f);
        N(oa1_f, i);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    public final void N(oa1$f oa1_f, int i) throws IOException {
        int i2;
        long j;
        boolean z2;
        int unsignedShort;
        long jB;
        this.g.add(Integer.valueOf(oa1_f.c));
        short s = oa1_f.readShort();
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (s2 < s) {
            int unsignedShort2 = oa1_f.readUnsignedShort();
            int unsignedShort3 = oa1_f.readUnsignedShort();
            int i3 = oa1_f.readInt();
            long jA = ((long) oa1_f.a()) + 4;
            oa1$d oa1_d = (oa1$d) k0[i].get(Integer.valueOf(unsignedShort2));
            boolean z3 = u;
            if (z3) {
                i2 = 4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), oa1_d != null ? oa1_d.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i3));
            } else {
                i2 = 4;
            }
            if (oa1_d != null && unsignedShort3 > 0) {
                int[] iArr = W;
                if (unsignedShort3 >= iArr.length) {
                    j = 0;
                } else if (oa1_d.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = oa1_d.c;
                    }
                    j = ((long) i3) * ((long) iArr[unsignedShort3]);
                    z2 = j >= 0 && j <= 2147483647L;
                } else {
                    if (z3) {
                        String str = V[unsignedShort3];
                    }
                    j = 0;
                }
            } else {
                j = 0;
            }
            if (z2) {
                if (j > 4) {
                    int i4 = oa1_f.readInt();
                    if (this.d == 7) {
                        if ("MakerNote".equals(oa1_d.b)) {
                            this.q = i4;
                        } else if (i == 6 && "ThumbnailImage".equals(oa1_d.b)) {
                            this.r = i4;
                            this.s = i3;
                            oa1$c oa1_cJ = oa1$c.j(6, this.h);
                            oa1$c oa1_cF = oa1$c.f(this.r, this.h);
                            oa1$c oa1_cF2 = oa1$c.f(this.s, this.h);
                            this.f[i2].put("Compression", oa1_cJ);
                            this.f[i2].put("JPEGInterchangeFormat", oa1_cF);
                            this.f[i2].put("JPEGInterchangeFormatLength", oa1_cF2);
                        }
                    }
                    oa1_f.j(i4);
                } else {
                    z3 = z3;
                    unsignedShort2 = unsignedShort2;
                }
                Integer num = (Integer) n0.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i2) {
                            jB = oa1_f.b();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = oa1_f.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = oa1_f.readInt();
                        } else {
                            jB = -1;
                        }
                        if (z3) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jB), oa1_d.b);
                        }
                        if (jB > 0 && !this.g.contains(Integer.valueOf((int) jB))) {
                            oa1_f.j(jB);
                            N(oa1_f, num.intValue());
                        }
                        oa1_f.j(jA);
                    } else {
                        unsignedShort = oa1_f.readUnsignedShort();
                    }
                    jB = unsignedShort;
                    if (z3) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(jB), oa1_d.b);
                    }
                    if (jB > 0) {
                        oa1_f.j(jB);
                        N(oa1_f, num.intValue());
                    }
                    oa1_f.j(jA);
                } else {
                    int iA = oa1_f.a() + this.p;
                    byte[] bArr = new byte[(int) j];
                    oa1_f.readFully(bArr);
                    oa1$c oa1_c = new oa1$c(unsignedShort3, i3, iA, bArr);
                    this.f[i].put(oa1_d.b, oa1_c);
                    if ("DNGVersion".equals(oa1_d.b)) {
                        this.d = 3;
                    }
                    if ((("Make".equals(oa1_d.b) || "Model".equals(oa1_d.b)) && oa1_c.n(this.h).contains("PENTAX")) || ("Compression".equals(oa1_d.b) && oa1_c.m(this.h) == 65535)) {
                        this.d = 8;
                    }
                    if (oa1_f.a() != jA) {
                        oa1_f.j(jA);
                    }
                }
            } else {
                oa1_f.j(jA);
                s2 = s2;
            }
            s2 = (short) (s2 + 1);
            s = s;
        }
        int i5 = oa1_f.readInt();
        if (u) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i5));
        }
        long j2 = i5;
        if (j2 <= 0 || this.g.contains(Integer.valueOf(i5))) {
            return;
        }
        oa1_f.j(j2);
        if (this.f[4].isEmpty()) {
            N(oa1_f, 4);
        } else if (this.f[5].isEmpty()) {
            N(oa1_f, 5);
        }
    }

    public final void O(int i, String str, String str2) {
        if (this.f[i].isEmpty() || this.f[i].get(str) == null) {
            return;
        }
        HashMap map = this.f[i];
        map.put(str2, map.get(str));
        this.f[i].remove(str);
    }

    public final void P(oa1$f oa1_f, int i) throws Throwable {
        oa1$c oa1_c = (oa1$c) this.f[i].get("ImageLength");
        oa1$c oa1_c2 = (oa1$c) this.f[i].get("ImageWidth");
        if (oa1_c == null || oa1_c2 == null) {
            oa1$c oa1_c3 = (oa1$c) this.f[i].get("JPEGInterchangeFormat");
            oa1$c oa1_c4 = (oa1$c) this.f[i].get("JPEGInterchangeFormatLength");
            if (oa1_c3 == null || oa1_c4 == null) {
                return;
            }
            int iM = oa1_c3.m(this.h);
            int iM2 = oa1_c3.m(this.h);
            oa1_f.j(iM);
            byte[] bArr = new byte[iM2];
            oa1_f.read(bArr);
            i(new oa1$b(bArr), iM, i);
        }
    }

    public void Q(String str, String str2) {
        oa1$d oa1_d;
        int i;
        int i2;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            lj5.a("tag shouldn't be null");
            return;
        }
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = t0.matcher(strReplaceAll).find();
            boolean zFind2 = u0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i3 = 2;
        if (strReplaceAll != null && m0.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = s0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new oa1$e(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i4 = 0;
        int i5 = 0;
        while (i5 < i0.length) {
            if ((i5 != 4 || this.i) && (oa1_d = (oa1$d) l0[i5].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair pairT = t(strReplaceAll);
                    if (oa1_d.c == ((Integer) pairT.first).intValue() || oa1_d.c == ((Integer) pairT.second).intValue()) {
                        i = oa1_d.c;
                    } else {
                        int i6 = oa1_d.d;
                        if (i6 == -1 || !(i6 == ((Integer) pairT.first).intValue() || oa1_d.d == ((Integer) pairT.second).intValue())) {
                            int i7 = oa1_d.c;
                            if (i7 == 1 || i7 == 7 || i7 == i3) {
                                i = i7;
                            } else if (u) {
                                String[] strArr = V;
                                String str4 = strArr[oa1_d.c];
                                if (oa1_d.d != -1) {
                                    new StringBuilder(", ").append(strArr[oa1_d.d]);
                                }
                                String str5 = strArr[((Integer) pairT.first).intValue()];
                                if (((Integer) pairT.second).intValue() != -1) {
                                    new StringBuilder(", ").append(strArr[((Integer) pairT.second).intValue()]);
                                }
                            }
                        } else {
                            i = oa1_d.d;
                        }
                    }
                    switch (i) {
                        case 1:
                            i2 = i4;
                            this.f[i5].put(str3, oa1$c.a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i2 = i4;
                            this.f[i5].put(str3, oa1$c.e(strReplaceAll));
                            continue;
                        case 3:
                            i2 = i4;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i8 = i2; i8 < strArrSplit.length; i8++) {
                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                            }
                            this.f[i5].put(str3, oa1$c.k(iArr, this.h));
                            continue;
                        case 4:
                            i2 = i4;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i9 = i2; i9 < strArrSplit2.length; i9++) {
                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                            }
                            this.f[i5].put(str3, oa1$c.g(jArr, this.h));
                            continue;
                        case 5:
                            i2 = i4;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            oa1$e[] oa1_eArr = new oa1$e[strArrSplit3.length];
                            for (int i10 = i2; i10 < strArrSplit3.length; i10++) {
                                String[] strArrSplit4 = strArrSplit3[i10].split("/", -1);
                                oa1_eArr[i10] = new oa1$e((long) Double.parseDouble(strArrSplit4[i2]), (long) Double.parseDouble(strArrSplit4[1]));
                            }
                            this.f[i5].put(str3, oa1$c.i(oa1_eArr, this.h));
                            continue;
                        case 9:
                            i2 = i4;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i11 = i2; i11 < strArrSplit5.length; i11++) {
                                iArr2[i11] = Integer.parseInt(strArrSplit5[i11]);
                            }
                            this.f[i5].put(str3, oa1$c.c(iArr2, this.h));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            oa1$e[] oa1_eArr2 = new oa1$e[strArrSplit6.length];
                            int i12 = i4;
                            while (i12 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i12].split("/", -1);
                                oa1_eArr2[i12] = new oa1$e((long) Double.parseDouble(strArrSplit7[i4]), (long) Double.parseDouble(strArrSplit7[1]));
                                i12++;
                                i4 = i4;
                            }
                            i2 = i4;
                            this.f[i5].put(str3, oa1$c.d(oa1_eArr2, this.h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i13 = i4; i13 < strArrSplit8.length; i13++) {
                                dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                            }
                            this.f[i5].put(str3, oa1$c.b(dArr, this.h));
                            break;
                    }
                } else {
                    this.f[i5].remove(str3);
                }
                i2 = i4;
            } else {
                i2 = i4;
            }
            i5++;
            i4 = i2;
            i3 = 2;
        }
    }

    public final void R(oa1$b oa1_b) throws Throwable {
        HashMap map = this.f[4];
        oa1$c oa1_c = (oa1$c) map.get("Compression");
        if (oa1_c == null) {
            this.o = 6;
            u(oa1_b, map);
            return;
        }
        int iM = oa1_c.m(this.h);
        this.o = iM;
        if (iM != 1) {
            if (iM == 6) {
                u(oa1_b, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (F(map)) {
            v(oa1_b, map);
        }
    }

    public final void T(int i, int i2) throws Throwable {
        if (this.f[i].isEmpty() || this.f[i2].isEmpty()) {
            return;
        }
        oa1$c oa1_c = (oa1$c) this.f[i].get("ImageLength");
        oa1$c oa1_c2 = (oa1$c) this.f[i].get("ImageWidth");
        oa1$c oa1_c3 = (oa1$c) this.f[i2].get("ImageLength");
        oa1$c oa1_c4 = (oa1$c) this.f[i2].get("ImageWidth");
        if (oa1_c == null || oa1_c2 == null || oa1_c3 == null || oa1_c4 == null) {
            return;
        }
        int iM = oa1_c.m(this.h);
        int iM2 = oa1_c2.m(this.h);
        int iM3 = oa1_c3.m(this.h);
        int iM4 = oa1_c4.m(this.h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap[] mapArr = this.f;
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void U(oa1$f oa1_f, int i) throws Throwable {
        oa1$c oa1_cJ;
        oa1$c oa1_cJ2;
        oa1$c oa1_c = (oa1$c) this.f[i].get("DefaultCropSize");
        oa1$c oa1_c2 = (oa1$c) this.f[i].get("SensorTopBorder");
        oa1$c oa1_c3 = (oa1$c) this.f[i].get("SensorLeftBorder");
        oa1$c oa1_c4 = (oa1$c) this.f[i].get("SensorBottomBorder");
        oa1$c oa1_c5 = (oa1$c) this.f[i].get("SensorRightBorder");
        if (oa1_c == null) {
            if (oa1_c2 == null || oa1_c3 == null || oa1_c4 == null || oa1_c5 == null) {
                P(oa1_f, i);
                return;
            }
            int iM = oa1_c2.m(this.h);
            int iM2 = oa1_c4.m(this.h);
            int iM3 = oa1_c5.m(this.h);
            int iM4 = oa1_c3.m(this.h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            oa1$c oa1_cJ3 = oa1$c.j(iM2 - iM, this.h);
            oa1$c oa1_cJ4 = oa1$c.j(iM3 - iM4, this.h);
            this.f[i].put("ImageLength", oa1_cJ3);
            this.f[i].put("ImageWidth", oa1_cJ4);
            return;
        }
        int i2 = oa1_c.a;
        ByteOrder byteOrder = this.h;
        if (i2 == 5) {
            oa1$e[] oa1_eArr = (oa1$e[]) oa1_c.o(byteOrder);
            if (oa1_eArr == null || oa1_eArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(oa1_eArr));
                return;
            }
            oa1_cJ = oa1$c.h(oa1_eArr[0], this.h);
            oa1_cJ2 = oa1$c.h(oa1_eArr[1], this.h);
        } else {
            int[] iArr = (int[]) oa1_c.o(byteOrder);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            oa1_cJ = oa1$c.j(iArr[0], this.h);
            oa1_cJ2 = oa1$c.j(iArr[1], this.h);
        }
        this.f[i].put("ImageWidth", oa1_cJ);
        this.f[i].put("ImageLength", oa1_cJ2);
    }

    public final void V() throws Throwable {
        T(0, 5);
        T(0, 4);
        T(5, 4);
        oa1$c oa1_c = (oa1$c) this.f[1].get("PixelXDimension");
        oa1$c oa1_c2 = (oa1$c) this.f[1].get("PixelYDimension");
        if (oa1_c != null && oa1_c2 != null) {
            this.f[0].put("ImageWidth", oa1_c);
            this.f[0].put("ImageLength", oa1_c2);
        }
        if (this.f[4].isEmpty() && G(this.f[5])) {
            HashMap[] mapArr = this.f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        G(this.f[4]);
        O(0, "ThumbnailOrientation", "Orientation");
        O(0, "ThumbnailImageLength", "ImageLength");
        O(0, "ThumbnailImageWidth", "ImageWidth");
        O(5, "ThumbnailOrientation", "Orientation");
        O(5, "ThumbnailImageLength", "ImageLength");
        O(5, "ThumbnailImageWidth", "ImageWidth");
        O(4, "Orientation", "ThumbnailOrientation");
        O(4, "ImageLength", "ThumbnailImageLength");
        O(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void a() {
        String strD = d("DateTimeOriginal");
        if (strD != null && d("DateTime") == null) {
            this.f[0].put("DateTime", oa1$c.e(strD));
        }
        if (d("ImageWidth") == null) {
            this.f[0].put("ImageWidth", oa1$c.f(0L, this.h));
        }
        if (d("ImageLength") == null) {
            this.f[0].put("ImageLength", oa1$c.f(0L, this.h));
        }
        if (d("Orientation") == null) {
            this.f[0].put("Orientation", oa1$c.f(0L, this.h));
        }
        if (d("LightSource") == null) {
            this.f[1].put("LightSource", oa1$c.f(0L, this.h));
        }
    }

    public double c(double d) {
        double dE = e("GPSAltitude", -1.0d);
        int iF = f("GPSAltitudeRef", -1);
        if (dE < 0.0d || iF < 0) {
            return d;
        }
        return dE * ((double) (iF != 1 ? 1 : -1));
    }

    public String d(String str) {
        if (str == null) {
            lj5.a("tag shouldn't be null");
            return null;
        }
        oa1$c oa1_cG = g(str);
        if (oa1_cG != null) {
            if (!m0.contains(str)) {
                return oa1_cG.n(this.h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = oa1_cG.a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + oa1_cG.a);
                    return null;
                }
                oa1$e[] oa1_eArr = (oa1$e[]) oa1_cG.o(this.h);
                if (oa1_eArr == null || oa1_eArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(oa1_eArr));
                    return null;
                }
                oa1$e oa1_e = oa1_eArr[0];
                Integer numValueOf = Integer.valueOf((int) (oa1_e.a / oa1_e.b));
                oa1$e oa1_e2 = oa1_eArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (oa1_e2.a / oa1_e2.b));
                oa1$e oa1_e3 = oa1_eArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (oa1_e3.a / oa1_e3.b)));
            }
            try {
                return Double.toString(oa1_cG.l(this.h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public double e(String str, double d) {
        if (str == null) {
            lj5.a("tag shouldn't be null");
            return 0.0d;
        }
        oa1$c oa1_cG = g(str);
        if (oa1_cG != null) {
            try {
                return oa1_cG.l(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return d;
    }

    public int f(String str, int i) {
        if (str == null) {
            lj5.a("tag shouldn't be null");
            return 0;
        }
        oa1$c oa1_cG = g(str);
        if (oa1_cG != null) {
            try {
                return oa1_cG.m(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final oa1$c g(String str) {
        if (str == null) {
            lj5.a("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < i0.length; i++) {
            oa1$c oa1_c = (oa1$c) this.f[i].get(str);
            if (oa1_c != null) {
                return oa1_c;
            }
        }
        return null;
    }

    public final void h(oa1$f oa1_f) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                qa1$b.a(mediaMetadataRetriever, new oa1$a(this, oa1_f));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f[0].put("ImageWidth", oa1$c.j(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata2 != null) {
                    this.f[0].put("ImageLength", oa1$c.j(Integer.parseInt(strExtractMetadata2), this.h));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    this.f[0].put("Orientation", oa1$c.j(i, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    oa1_f.j(i3);
                    byte[] bArr = new byte[6];
                    if (oa1_f.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (oa1_f.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.p = i5;
                    M(bArr2, 0);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:63:0x012b A[LOOP:0: B:10:0x0024->B:63:0x012b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0132 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void i(defpackage.oa1$b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa1.i(oa1$b, int, int):void");
    }

    public double[] j() {
        String strD = d("GPSLatitude");
        String strD2 = d("GPSLatitudeRef");
        String strD3 = d("GPSLongitude");
        String strD4 = d("GPSLongitudeRef");
        if (strD == null || strD2 == null || strD3 == null || strD4 == null) {
            return null;
        }
        try {
            return new double[]{b(strD, strD2), b(strD3, strD4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strD, strD2, strD3, strD4)));
            return null;
        }
    }

    public final int k(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (z(bArr)) {
            return 4;
        }
        if (C(bArr)) {
            return 9;
        }
        if (y(bArr)) {
            return 12;
        }
        if (A(bArr)) {
            return 7;
        }
        if (D(bArr)) {
            return 10;
        }
        if (B(bArr)) {
            return 13;
        }
        return H(bArr) ? 14 : 0;
    }

    public final void l(oa1$f oa1_f) throws Throwable {
        int i;
        int i2;
        o(oa1_f);
        oa1$c oa1_c = (oa1$c) this.f[1].get("MakerNote");
        if (oa1_c != null) {
            oa1$f oa1_f2 = new oa1$f(oa1_c.d);
            oa1_f2.e(this.h);
            byte[] bArr = E;
            byte[] bArr2 = new byte[bArr.length];
            oa1_f2.readFully(bArr2);
            oa1_f2.j(0L);
            byte[] bArr3 = F;
            byte[] bArr4 = new byte[bArr3.length];
            oa1_f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                oa1_f2.j(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                oa1_f2.j(12L);
            }
            N(oa1_f2, 6);
            oa1$c oa1_c2 = (oa1$c) this.f[7].get("PreviewImageStart");
            oa1$c oa1_c3 = (oa1$c) this.f[7].get("PreviewImageLength");
            if (oa1_c2 != null && oa1_c3 != null) {
                this.f[5].put("JPEGInterchangeFormat", oa1_c2);
                this.f[5].put("JPEGInterchangeFormatLength", oa1_c3);
            }
            oa1$c oa1_c4 = (oa1$c) this.f[8].get("AspectFrame");
            if (oa1_c4 != null) {
                int[] iArr = (int[]) oa1_c4.o(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                oa1$c oa1_cJ = oa1$c.j(i5, this.h);
                oa1$c oa1_cJ2 = oa1$c.j(i6, this.h);
                this.f[0].put("ImageWidth", oa1_cJ);
                this.f[0].put("ImageLength", oa1_cJ2);
            }
        }
    }

    public final void m(oa1$b oa1_b) throws Throwable {
        if (u) {
            Objects.toString(oa1_b);
        }
        oa1_b.e(ByteOrder.BIG_ENDIAN);
        byte[] bArr = G;
        oa1_b.i(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = oa1_b.readInt();
                byte[] bArr2 = new byte[4];
                if (oa1_b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, J)) {
                    return;
                }
                if (Arrays.equals(bArr2, H)) {
                    byte[] bArr3 = new byte[i];
                    if (oa1_b.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + qa1.a(bArr2));
                    }
                    int i3 = oa1_b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.p = i2;
                        M(bArr3, 0);
                        V();
                        R(new oa1$b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                oa1_b.i(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                sk5.a("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final void n(oa1$b oa1_b) throws Throwable {
        if (u) {
            Objects.toString(oa1_b);
        }
        oa1_b.i(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        oa1_b.read(bArr);
        oa1_b.read(bArr2);
        oa1_b.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        oa1_b.i(i - oa1_b.a());
        oa1_b.read(bArr4);
        i(new oa1$b(bArr4), i, 5);
        oa1_b.i(i3 - oa1_b.a());
        oa1_b.e(ByteOrder.BIG_ENDIAN);
        int i4 = oa1_b.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = oa1_b.readUnsignedShort();
            int unsignedShort2 = oa1_b.readUnsignedShort();
            if (unsignedShort == d0.a) {
                short s = oa1_b.readShort();
                short s2 = oa1_b.readShort();
                oa1$c oa1_cJ = oa1$c.j(s, this.h);
                oa1$c oa1_cJ2 = oa1$c.j(s2, this.h);
                this.f[0].put("ImageLength", oa1_cJ);
                this.f[0].put("ImageWidth", oa1_cJ2);
                return;
            }
            oa1_b.i(unsignedShort2);
        }
    }

    public final void o(oa1$f oa1_f) throws Throwable {
        oa1$c oa1_c;
        J(oa1_f);
        N(oa1_f, 0);
        U(oa1_f, 0);
        U(oa1_f, 5);
        U(oa1_f, 4);
        V();
        if (this.d != 8 || (oa1_c = (oa1$c) this.f[1].get("MakerNote")) == null) {
            return;
        }
        oa1$f oa1_f2 = new oa1$f(oa1_c.d);
        oa1_f2.e(this.h);
        oa1_f2.i(6);
        N(oa1_f2, 9);
        oa1$c oa1_c2 = (oa1$c) this.f[9].get("ColorSpace");
        if (oa1_c2 != null) {
            this.f[1].put("ColorSpace", oa1_c2);
        }
    }

    public int p() {
        switch (f("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final void q(oa1$f oa1_f) throws Throwable {
        if (u) {
            Objects.toString(oa1_f);
        }
        o(oa1_f);
        oa1$c oa1_c = (oa1$c) this.f[0].get("JpgFromRaw");
        if (oa1_c != null) {
            i(new oa1$b(oa1_c.d), (int) oa1_c.c, 5);
        }
        oa1$c oa1_c2 = (oa1$c) this.f[0].get("ISO");
        oa1$c oa1_c3 = (oa1$c) this.f[1].get("PhotographicSensitivity");
        if (oa1_c2 == null || oa1_c3 != null) {
            return;
        }
        this.f[1].put("PhotographicSensitivity", oa1_c2);
    }

    public final void r(oa1$f oa1_f) throws IOException {
        byte[] bArr = p0;
        oa1_f.i(bArr.length);
        byte[] bArr2 = new byte[oa1_f.available()];
        oa1_f.readFully(bArr2);
        this.p = bArr.length;
        M(bArr2, 0);
    }

    public final void s(oa1$b oa1_b) throws Throwable {
        if (u) {
            Objects.toString(oa1_b);
        }
        oa1_b.e(ByteOrder.LITTLE_ENDIAN);
        oa1_b.i(K.length);
        int i = oa1_b.readInt() + 8;
        byte[] bArr = L;
        oa1_b.i(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (oa1_b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = oa1_b.readInt();
                int i3 = length + 8;
                if (Arrays.equals(M, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (oa1_b.read(bArr3) == i2) {
                        this.p = i3;
                        M(bArr3, 0);
                        R(new oa1$b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + qa1.a(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                oa1_b.i(i2);
            } catch (EOFException unused) {
                sk5.a("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void u(oa1$b oa1_b, HashMap map) throws Throwable {
        oa1$c oa1_c = (oa1$c) map.get("JPEGInterchangeFormat");
        oa1$c oa1_c2 = (oa1$c) map.get("JPEGInterchangeFormatLength");
        if (oa1_c == null || oa1_c2 == null) {
            return;
        }
        int iM = oa1_c.m(this.h);
        int iM2 = oa1_c2.m(this.h);
        if (this.d == 7) {
            iM += this.q;
        }
        if (iM <= 0 || iM2 <= 0) {
            return;
        }
        this.i = true;
        if (this.a == null && this.c == null && this.b == null) {
            byte[] bArr = new byte[iM2];
            oa1_b.skip(iM);
            oa1_b.read(bArr);
            this.n = bArr;
        }
        this.l = iM;
        this.m = iM2;
    }

    public final void v(oa1$b oa1_b, HashMap map) {
        oa1$c oa1_c = (oa1$c) map.get("StripOffsets");
        oa1$c oa1_c2 = (oa1$c) map.get("StripByteCounts");
        if (oa1_c == null || oa1_c2 == null) {
            return;
        }
        long[] jArrC = qa1.c(oa1_c.o(this.h));
        long[] jArrC2 = qa1.c(oa1_c2.o(this.h));
        if (jArrC == null || jArrC.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrC2 == null || jArrC2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrC.length != jArrC2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j = 0;
        for (long j2 : jArrC2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        this.k = true;
        this.j = true;
        this.i = true;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < jArrC.length; i4++) {
            int i5 = (int) jArrC[i4];
            int i6 = (int) jArrC2[i4];
            if (i4 < jArrC.length - 1 && i5 + i6 != jArrC[i4 + 1]) {
                this.k = false;
            }
            int i7 = i5 - i2;
            if (i7 < 0) {
                return;
            }
            long j3 = i7;
            if (oa1_b.skip(j3) != j3) {
                return;
            }
            int i8 = i2 + i7;
            byte[] bArr2 = new byte[i6];
            if (oa1_b.read(bArr2) != i6) {
                return;
            }
            i2 = i8 + i6;
            System.arraycopy(bArr2, 0, bArr, i3, i6);
            i3 += i6;
        }
        this.n = bArr;
        if (this.k) {
            this.l = (int) jArrC[0];
            this.m = i;
        }
    }

    public final void w(String str) throws Throwable {
        if (str == null) {
            lj5.a("filename cannot be null");
            return;
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (E(fileInputStream2.getFD())) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                I(fileInputStream2);
                qa1.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                qa1.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean y(byte[] bArr) throws Throwable {
        long j;
        oa1$b oa1_b = null;
        try {
            oa1$b oa1_b2 = new oa1$b(bArr);
            try {
                long length = oa1_b2.readInt();
                byte[] bArr2 = new byte[4];
                oa1_b2.read(bArr2);
                if (!Arrays.equals(bArr2, B)) {
                    oa1_b2.close();
                    return false;
                }
                if (length == 1) {
                    length = oa1_b2.readLong();
                    j = 16;
                    if (length < 16) {
                        oa1_b2.close();
                        return false;
                    }
                } else {
                    j = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j2 = length - j;
                if (j2 < 8) {
                    oa1_b2.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z2 = false;
                boolean z3 = false;
                for (long j3 = 0; j3 < j2 / 4; j3++) {
                    if (oa1_b2.read(bArr3) != 4) {
                        oa1_b2.close();
                        return false;
                    }
                    if (j3 != 1) {
                        if (Arrays.equals(bArr3, C)) {
                            z2 = true;
                        } else if (Arrays.equals(bArr3, D)) {
                            z3 = true;
                        }
                        if (z2 && z3) {
                            oa1_b2.close();
                            return true;
                        }
                    }
                }
                oa1_b2.close();
            } catch (Exception unused) {
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
            } catch (Throwable th) {
                th = th;
                oa1_b = oa1_b2;
                if (oa1_b != null) {
                    oa1_b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }

    public oa1(InputStream inputStream) {
        this(inputStream, 0);
    }

    public oa1(String str) throws Throwable {
        oa1$d[][] oa1_dArr = i0;
        this.f = new HashMap[oa1_dArr.length];
        this.g = new HashSet(oa1_dArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            w(str);
        } else {
            lj5.a("filename cannot be null");
            throw null;
        }
    }
}
