package defpackage;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class na1$b {
    public static final Pattern c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final List f = Collections.list(new na1$b$a());
    public final List a = Collections.list(new na1$b$b(this));
    public final ByteOrder b;

    public na1$b(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    public static Pair b(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairB = b(strArrSplit[0]);
            if (((Integer) pairB.first).intValue() == 2) {
                return pairB;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairB2 = b(strArrSplit[i]);
                int iIntValue = (((Integer) pairB2.first).equals(pairB.first) || ((Integer) pairB2.second).equals(pairB.first)) ? ((Integer) pairB.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairB.second).intValue() == -1 || !(((Integer) pairB2.first).equals(pairB.second) || ((Integer) pairB2.second).equals(pairB.second))) ? -1 : ((Integer) pairB.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairB = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairB = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairB;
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

    public na1 a() {
        ArrayList list = Collections.list(new na1$b$c(this));
        if (!((Map) list.get(1)).isEmpty()) {
            d("ExposureProgram", String.valueOf(0), list);
            d("ExifVersion", "0230", list);
            d("ComponentsConfiguration", na1.a(), list);
            d("MeteringMode", String.valueOf(0), list);
            d("LightSource", String.valueOf(0), list);
            d("FlashpixVersion", "0100", list);
            d("FocalPlaneResolutionUnit", String.valueOf(2), list);
            d("FileSource", String.valueOf(3), list);
            d("SceneType", String.valueOf(1), list);
            d("CustomRendered", String.valueOf(0), list);
            d("SceneCaptureType", String.valueOf(0), list);
            d("Contrast", String.valueOf(0), list);
            d("Saturation", String.valueOf(0), list);
            d("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            d("GPSVersionID", "2300", list);
            d("GPSSpeedRef", "K", list);
            d("GPSTrackRef", "T", list);
            d("GPSImgDirectionRef", "T", list);
            d("GPSDestBearingRef", "T", list);
            d("GPSDestDistanceRef", "K", list);
        }
        return new na1(this.b, list);
    }

    public na1$b c(String str, String str2) {
        e(str, str2, this.a);
        return this;
    }

    public final void d(String str, String str2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        e(str, str2, list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Switch 'out' block B:44:0x013c for B:65:0x018c already processed. Defaulting to fallback option. */
    public final void e(String str, String str2, List list) {
        int i;
        int i2;
        int i3;
        String str3 = str;
        String strReplaceAll = str2;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = d.matcher(strReplaceAll).find();
            boolean zFind2 = e.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                wn2.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i4 = 2;
        int i5 = 1;
        if (strReplaceAll != null && na1.j.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = c.matcher(strReplaceAll);
                if (!matcher.find()) {
                    wn2.l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt((String) hw3.g(matcher.group(1))) + "/1," + Integer.parseInt((String) hw3.g(matcher.group(2))) + "/1," + Integer.parseInt((String) hw3.g(matcher.group(3))) + "/1";
            } else {
                try {
                    strReplaceAll = new gp2(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException e2) {
                    wn2.m("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll, e2);
                    return;
                }
            }
        }
        int i6 = 0;
        int i7 = 0;
        while (i7 < na1.i.length) {
            ua1 ua1Var = (ua1) ((HashMap) f.get(i7)).get(str3);
            if (ua1Var == null) {
                i = i6;
                i2 = i5;
            } else {
                if (strReplaceAll != null) {
                    Pair pairB = b(strReplaceAll);
                    if (ua1Var.c == ((Integer) pairB.first).intValue() || ua1Var.c == ((Integer) pairB.second).intValue()) {
                        i3 = ua1Var.c;
                    } else {
                        int i8 = ua1Var.d;
                        if (i8 == -1 || !(i8 == ((Integer) pairB.first).intValue() || ua1Var.d == ((Integer) pairB.second).intValue())) {
                            i3 = ua1Var.c;
                            if (i3 == i5 || i3 == 7 || i3 == i4) {
                            }
                        } else {
                            i3 = ua1Var.d;
                        }
                    }
                    String str4 = "/";
                    switch (i3) {
                        case 1:
                            i = i6;
                            i2 = i5;
                            ((Map) list.get(i7)).put(str3, ma1.a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i = i6;
                            i2 = i5;
                            ((Map) list.get(i7)).put(str3, ma1.e(strReplaceAll));
                            continue;
                        case 3:
                            i = i6;
                            i2 = i5;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i9 = i; i9 < strArrSplit.length; i9++) {
                                iArr[i9] = Integer.parseInt(strArrSplit[i9]);
                            }
                            ((Map) list.get(i7)).put(str3, ma1.i(iArr, this.b));
                            continue;
                        case 4:
                            i = i6;
                            i2 = i5;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i10 = i; i10 < strArrSplit2.length; i10++) {
                                jArr[i10] = Long.parseLong(strArrSplit2[i10]);
                            }
                            ((Map) list.get(i7)).put(str3, ma1.g(jArr, this.b));
                            continue;
                        case 5:
                            i = i6;
                            i2 = i5;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            gp2[] gp2VarArr = new gp2[strArrSplit3.length];
                            int i11 = i;
                            while (i11 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i11].split("/", -1);
                                int i12 = i11;
                                gp2VarArr[i12] = new gp2((long) Double.parseDouble(strArrSplit4[i]), (long) Double.parseDouble(strArrSplit4[i2]));
                                i11 = i12 + 1;
                            }
                            ((Map) list.get(i7)).put(str3, ma1.h(gp2VarArr, this.b));
                            continue;
                        case 9:
                            i = i6;
                            i2 = i5;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i13 = i; i13 < strArrSplit5.length; i13++) {
                                iArr2[i13] = Integer.parseInt(strArrSplit5[i13]);
                            }
                            ((Map) list.get(i7)).put(str3, ma1.c(iArr2, this.b));
                            continue;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            gp2[] gp2VarArr2 = new gp2[strArrSplit6.length];
                            int i14 = i6;
                            while (i14 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i14].split(str4, -1);
                                gp2VarArr2[i14] = new gp2((long) Double.parseDouble(strArrSplit7[i6]), (long) Double.parseDouble(strArrSplit7[i5]));
                                i14++;
                                i6 = i6;
                                i5 = i5;
                                str4 = str4;
                            }
                            i = i6;
                            i2 = i5;
                            ((Map) list.get(i7)).put(str3, ma1.d(gp2VarArr2, this.b));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i15 = i6; i15 < strArrSplit8.length; i15++) {
                                dArr[i15] = Double.parseDouble(strArrSplit8[i15]);
                            }
                            ((Map) list.get(i7)).put(str3, ma1.b(dArr, this.b));
                            break;
                    }
                } else {
                    ((Map) list.get(i7)).remove(str3);
                }
                i = i6;
                i2 = i5;
            }
            i7++;
            i6 = i;
            i5 = i2;
            i4 = 2;
        }
    }

    public na1$b f(long j) {
        return c("ExposureTime", String.valueOf(j / 1.0E9d));
    }

    public na1$b g(d30 d30Var) {
        int i;
        if (d30Var == d30.UNKNOWN) {
            return this;
        }
        int i2 = na1$a.a[d30Var.ordinal()];
        if (i2 == 1) {
            i = 0;
        } else if (i2 == 2) {
            i = 32;
        } else {
            if (i2 != 3) {
                wn2.l("ExifData", "Unknown flash state: " + d30Var);
                return this;
            }
            i = 1;
        }
        if ((i & 1) == 1) {
            c("LightSource", String.valueOf(4));
        }
        return c("Flash", String.valueOf(i));
    }

    public na1$b h(float f2) {
        return c("FocalLength", new gp2((long) (f2 * 1000.0f), 1000L).toString());
    }

    public na1$b i(int i) {
        return c("ImageLength", String.valueOf(i));
    }

    public na1$b j(int i) {
        return c("ImageWidth", String.valueOf(i));
    }

    public na1$b k(int i) {
        return c("SensitivityType", String.valueOf(3)).c("PhotographicSensitivity", String.valueOf(Math.min(65535, i)));
    }

    public na1$b l(float f2) {
        return c("FNumber", String.valueOf(f2));
    }

    public na1$b m(int i) {
        int i2;
        if (i == 0) {
            i2 = 1;
        } else if (i == 90) {
            i2 = 6;
        } else if (i == 180) {
            i2 = 3;
        } else if (i != 270) {
            wn2.l("ExifData", "Unexpected orientation value: " + i + ". Must be one of 0, 90, 180, 270.");
            i2 = 0;
        } else {
            i2 = 8;
        }
        return c("Orientation", String.valueOf(i2));
    }

    public na1$b n(na1$c na1_c) {
        String strValueOf;
        int iOrdinal = na1_c.ordinal();
        if (iOrdinal != 0) {
            strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
        } else {
            strValueOf = String.valueOf(0);
        }
        return c("WhiteBalance", strValueOf);
    }
}
