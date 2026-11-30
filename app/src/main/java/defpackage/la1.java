package defpackage;

import android.location.Location;
import androidx.camera.core.c;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class la1 {
    public static final String c = "la1";
    public static final ThreadLocal d = new la1$a();
    public static final ThreadLocal e = new la1$b();
    public static final ThreadLocal f = new la1$c();
    public static final List g = i();
    public static final List h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");
    public final oa1 a;
    public boolean b = false;

    public la1(oa1 oa1Var) {
        this.a = oa1Var;
    }

    public static Date a(String str) {
        return ((SimpleDateFormat) d.get()).parse(str);
    }

    public static Date b(String str) {
        return ((SimpleDateFormat) f.get()).parse(str);
    }

    public static Date c(String str) {
        return ((SimpleDateFormat) e.get()).parse(str);
    }

    public static la1 e(File file) {
        return f(file.toString());
    }

    public static la1 f(String str) {
        return new la1(new oa1(str));
    }

    public static la1 g(c cVar) {
        ByteBuffer buffer = cVar.C()[0].getBuffer();
        buffer.rewind();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.get(bArr);
        return h(new ByteArrayInputStream(bArr));
    }

    public static la1 h(InputStream inputStream) {
        return new la1(new oa1(inputStream));
    }

    public static List i() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    public void d(la1 la1Var) {
        ArrayList arrayList = new ArrayList(g);
        arrayList.removeAll(h);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            String strD = this.a.d(str);
            String strD2 = la1Var.a.d(str);
            if (strD != null && !strD.equals(strD2)) {
                la1Var.a.Q(str, strD);
            }
        }
    }

    public String j() {
        return this.a.d("ImageDescription");
    }

    public int k() {
        return this.a.f("ImageLength", 0);
    }

    public Location l() {
        double dA;
        String strD = this.a.d("GPSProcessingMethod");
        double[] dArrJ = this.a.j();
        double dC = this.a.c(0.0d);
        double dE = this.a.e("GPSSpeed", 0.0d);
        String strD2 = this.a.d("GPSSpeedRef");
        if (strD2 == null) {
            strD2 = "K";
        }
        long jT = t(this.a.d("GPSDateStamp"), this.a.d("GPSTimeStamp"));
        if (dArrJ == null) {
            return null;
        }
        if (strD == null) {
            strD = c;
        }
        Location location = new Location(strD);
        location.setLatitude(dArrJ[0]);
        location.setLongitude(dArrJ[1]);
        if (dC != 0.0d) {
            location.setAltitude(dC);
        }
        if (dE != 0.0d) {
            int iHashCode = strD2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strD2.equals("N")) {
                        dA = la1$d.b(dE).a();
                    }
                } else if (strD2.equals("M")) {
                    dA = la1$d.c(dE).a();
                }
                location.setSpeed((float) dA);
            } else {
                strD2.equals("K");
            }
            dA = la1$d.a(dE).a();
            location.setSpeed((float) dA);
        }
        if (jT != -1) {
            location.setTime(jT);
        }
        return location;
    }

    public int m() {
        return this.a.f("Orientation", 0);
    }

    public int n() {
        switch (m()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long o() {
        long jS = s(this.a.d("DateTimeOriginal"));
        if (jS == -1) {
            return -1L;
        }
        String strD = this.a.d("SubSecTimeOriginal");
        if (strD == null) {
            return jS;
        }
        try {
            long j = Long.parseLong(strD);
            while (j > 1000) {
                j /= 10;
            }
            return jS + j;
        } catch (NumberFormatException unused) {
            return jS;
        }
    }

    public int p() {
        return this.a.f("ImageWidth", 0);
    }

    public boolean q() {
        return m() == 2;
    }

    public boolean r() {
        int iM = m();
        return iM == 4 || iM == 5 || iM == 7;
    }

    public final long s(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return b(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    public final long t(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return a(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return c(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return s(str + " " + str2);
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(p()), Integer.valueOf(k()), Integer.valueOf(n()), Boolean.valueOf(r()), Boolean.valueOf(q()), l(), Long.valueOf(o()), j());
    }

    public void u(int i) {
        if (i % 90 != 0) {
            wn2.l(c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i)));
            this.a.Q("Orientation", String.valueOf(0));
            return;
        }
        int i2 = i % 360;
        int iM = m();
        while (i2 < 0) {
            i2 += 90;
            switch (iM) {
                case 2:
                    iM = 5;
                    break;
                case 3:
                case 8:
                    iM = 6;
                    break;
                case 4:
                    iM = 7;
                    break;
                case 5:
                    iM = 4;
                    break;
                case 6:
                    iM = 1;
                    break;
                case 7:
                    iM = 2;
                    break;
                default:
                    iM = 8;
                    break;
            }
        }
        while (i2 > 0) {
            i2 -= 90;
            switch (iM) {
                case 2:
                    iM = 7;
                    break;
                case 3:
                    iM = 8;
                    break;
                case 4:
                    iM = 5;
                    break;
                case 5:
                    iM = 2;
                    break;
                case 6:
                    iM = 3;
                    break;
                case 7:
                    iM = 4;
                    break;
                case 8:
                    iM = 1;
                    break;
                default:
                    iM = 6;
                    break;
            }
        }
        this.a.Q("Orientation", String.valueOf(iM));
    }
}
