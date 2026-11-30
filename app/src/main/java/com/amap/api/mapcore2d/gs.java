package com.amap.api.mapcore2d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.ArrayList;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gs {
    protected static String J;
    protected static String L;
    public String a = WakedResultReceiver.CONTEXT_KEY;
    protected short b = 0;
    protected String c = null;
    protected String d = null;
    protected String e = null;
    protected String f = null;
    protected String g = null;
    public String h = null;
    public String i = null;
    protected String j = null;
    protected String k = null;
    protected String l = null;
    protected String m = null;
    protected String n = null;
    protected String o = null;
    protected String p = null;
    protected String q = null;
    protected String r = null;
    protected String s = null;
    protected String t = null;
    protected String u = null;
    protected String v = null;
    protected String w = null;
    protected String x = null;
    protected String y = null;
    protected int z = 0;
    protected String A = null;
    protected String B = null;
    protected ArrayList<gm> C = new ArrayList<>();
    protected String D = null;
    protected String E = null;
    protected ArrayList<ScanResult> F = new ArrayList<>();
    protected String G = null;
    protected String H = null;
    protected byte[] I = null;
    private byte[] O = null;
    private int P = 0;
    protected String K = null;
    protected String M = null;
    protected String N = null;

    private void b() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = "";
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = "";
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = "";
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = "";
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = "";
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = "";
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = "";
        }
        if (TextUtils.isEmpty(this.i)) {
            this.i = "";
        }
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !WakedResultReceiver.WAKE_TYPE_KEY.equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !WakedResultReceiver.CONTEXT_KEY.equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.l)) {
            this.l = "";
        }
        if (TextUtils.isEmpty(this.m)) {
            this.m = "";
        }
        if (TextUtils.isEmpty(this.n)) {
            this.n = "";
        }
        if (TextUtils.isEmpty(this.o)) {
            this.o = "";
        }
        if (TextUtils.isEmpty(this.p)) {
            this.p = "";
        }
        if (TextUtils.isEmpty(this.q)) {
            this.q = "";
        }
        if (TextUtils.isEmpty(this.r)) {
            this.r = "";
        }
        if (TextUtils.isEmpty(this.s)) {
            this.s = "";
        }
        if (TextUtils.isEmpty(this.t)) {
            this.t = "";
        }
        if (TextUtils.isEmpty(this.u)) {
            this.u = "";
        }
        if (TextUtils.isEmpty(this.v)) {
            this.v = "";
        }
        if (TextUtils.isEmpty(this.w)) {
            this.w = "";
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = "";
        }
        if (TextUtils.isEmpty(this.y) || (!WakedResultReceiver.CONTEXT_KEY.equals(this.y) && !WakedResultReceiver.WAKE_TYPE_KEY.equals(this.y))) {
            this.y = "0";
        }
        if (!gn.a(this.z)) {
            this.z = 0;
        }
        if (TextUtils.isEmpty(this.A)) {
            this.A = "";
        }
        if (TextUtils.isEmpty(this.B)) {
            this.B = "";
        }
        if (TextUtils.isEmpty(this.E)) {
            this.E = "";
        }
        if (TextUtils.isEmpty(this.G)) {
            this.G = "";
        }
        if (TextUtils.isEmpty(this.H)) {
            this.H = "";
        }
        if (TextUtils.isEmpty(J)) {
            J = "";
        }
        if (this.I == null) {
            this.I = new byte[0];
        }
        if (TextUtils.isEmpty(this.N)) {
            this.N = "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x031d  */
    /* JADX WARN: Code duplicated, block: B:108:0x032d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0331  */
    /* JADX WARN: Code duplicated, block: B:35:0x018e  */
    /* JADX WARN: Code duplicated, block: B:40:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f8  */
    public final byte[] a() {
        int length;
        int i;
        int length2;
        int length3;
        int i2;
        int i3;
        int length4;
        int i4;
        int i5;
        int i6;
        byte b;
        int length5;
        int i7;
        String str;
        int length6;
        int length7;
        int i8;
        int length8;
        int i9;
        int i10;
        int length9;
        byte b2;
        int length10;
        int length11;
        int i11;
        int i12;
        int i13;
        b();
        byte[] bArr = new byte[2];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = this.I;
        int length12 = bArr3 != null ? bArr3.length + 4097 : 4096;
        byte[] bArr4 = this.O;
        if (bArr4 == null || length12 > this.P) {
            bArr4 = new byte[length12];
            this.O = bArr4;
            this.P = length12;
        }
        bArr4[0] = gy.e(this.a);
        byte[] bArrA = gy.a(this.b, (byte[]) null);
        byte b3 = 1;
        System.arraycopy(bArrA, 0, bArr4, 1, bArrA.length);
        int iA = a(this.q, bArr4, a(this.p, bArr4, a(this.h, bArr4, a(this.u, bArr4, a(this.g, bArr4, a(this.f, bArr4, a(this.e, bArr4, a(this.o, bArr4, a(this.d, bArr4, a(this.c, bArr4, bArrA.length + 1))))))))));
        try {
            if (TextUtils.isEmpty(this.t)) {
                bArr4[iA] = 0;
                length = iA + 1;
            } else {
                byte[] bArrA2 = a(this.t);
                bArr4[iA] = (byte) bArrA2.length;
                int i14 = iA + 1;
                System.arraycopy(bArrA2, 0, bArr4, i14, bArrA2.length);
                length = i14 + bArrA2.length;
            }
        } catch (Throwable th) {
            gu.a(th, "Req", "buildV4Dot219");
            bArr4[iA] = 0;
        }
        int iA2 = a(this.x, bArr4, a(L, bArr4, a(J, bArr4, a(this.w, bArr4, a(this.v, bArr4, length)))));
        bArr4[iA2] = Byte.parseByte(this.y);
        bArr4[iA2 + 1] = Byte.parseByte(this.j);
        int i15 = this.z;
        int i16 = i15 & 3;
        bArr4[iA2 + 2] = (byte) i15;
        int i17 = iA2 + 3;
        if (i16 == 1 || i16 == 2) {
            byte[] bArrB = gy.b(b("mcc"));
            System.arraycopy(bArrB, 0, bArr4, i17, bArrB.length);
            int length13 = i17 + bArrB.length;
            if (i16 == 1) {
                byte[] bArrB2 = gy.b(b("mnc"));
                i = 4;
                System.arraycopy(bArrB2, 0, bArr4, length13, bArrB2.length);
                int length14 = length13 + bArrB2.length;
                byte[] bArrB3 = gy.b(b("lac"));
                System.arraycopy(bArrB3, 0, bArr4, length14, bArrB3.length);
                length2 = length14 + bArrB3.length;
                byte[] bArrC = gy.c(b("cellid"));
                System.arraycopy(bArrC, 0, bArr4, length2, bArrC.length);
                length3 = bArrC.length;
            } else {
                i = 4;
                if (i16 == 2) {
                    byte[] bArrB4 = gy.b(b("sid"));
                    System.arraycopy(bArrB4, 0, bArr4, length13, bArrB4.length);
                    int length15 = length13 + bArrB4.length;
                    byte[] bArrB5 = gy.b(b("nid"));
                    System.arraycopy(bArrB5, 0, bArr4, length15, bArrB5.length);
                    int length16 = length15 + bArrB5.length;
                    byte[] bArrB6 = gy.b(b("bid"));
                    System.arraycopy(bArrB6, 0, bArr4, length16, bArrB6.length);
                    int length17 = length16 + bArrB6.length;
                    byte[] bArrC2 = gy.c(b("lon"));
                    System.arraycopy(bArrC2, 0, bArr4, length17, bArrC2.length);
                    length2 = length17 + bArrC2.length;
                    byte[] bArrC3 = gy.c(b("lat"));
                    System.arraycopy(bArrC3, 0, bArr4, length2, bArrC3.length);
                    length3 = bArrC3.length;
                } else {
                    i2 = Integer.parseInt(b("signal"));
                    if (i2 <= 127 || i2 < -128) {
                        i2 = 0;
                    }
                    bArr4[length13] = (byte) i2;
                    byte[] bArrA3 = gy.a(0, bArr);
                    System.arraycopy(bArrA3, 0, bArr4, length13 + 1, bArrA3.length);
                    i3 = length13 + 3;
                    if (i16 == 1) {
                        if (TextUtils.isEmpty(this.B)) {
                            bArr4[i3] = 0;
                            i17 = length13 + 4;
                        } else {
                            length4 = this.B.split("\\*").length;
                            bArr4[i3] = (byte) length4;
                            i17 = length13 + 4;
                            for (i4 = 0; i4 < length4; i4++) {
                                byte[] bArrB7 = gy.b(a("lac", i4));
                                System.arraycopy(bArrB7, 0, bArr4, i17, bArrB7.length);
                                int length18 = i17 + bArrB7.length;
                                byte[] bArrC4 = gy.c(a("cellid", i4));
                                System.arraycopy(bArrC4, 0, bArr4, length18, bArrC4.length);
                                int length19 = length18 + bArrC4.length;
                                i5 = Integer.parseInt(a("signal", i4));
                                if (i5 <= 127 || i5 < -128) {
                                    i5 = 0;
                                }
                                bArr4[length19] = (byte) i5;
                                i17 = length19 + 1;
                            }
                        }
                    } else if (i16 == 2) {
                        bArr4[i3] = 0;
                        i17 = length13 + 4;
                    } else {
                        i17 = i3;
                    }
                }
            }
            length13 = length2 + length3;
            i2 = Integer.parseInt(b("signal"));
            if (i2 <= 127) {
                i2 = 0;
            } else {
                i2 = 0;
            }
            bArr4[length13] = (byte) i2;
            byte[] bArrA4 = gy.a(0, bArr);
            System.arraycopy(bArrA4, 0, bArr4, length13 + 1, bArrA4.length);
            i3 = length13 + 3;
            if (i16 == 1) {
                if (TextUtils.isEmpty(this.B)) {
                    bArr4[i3] = 0;
                    i17 = length13 + 4;
                } else {
                    length4 = this.B.split("\\*").length;
                    bArr4[i3] = (byte) length4;
                    i17 = length13 + 4;
                    while (i4 < length4) {
                        byte[] bArrB8 = gy.b(a("lac", i4));
                        System.arraycopy(bArrB8, 0, bArr4, i17, bArrB8.length);
                        int length110 = i17 + bArrB8.length;
                        byte[] bArrC5 = gy.c(a("cellid", i4));
                        System.arraycopy(bArrC5, 0, bArr4, length110, bArrC5.length);
                        int length111 = length110 + bArrC5.length;
                        i5 = Integer.parseInt(a("signal", i4));
                        if (i5 <= 127) {
                            i5 = 0;
                        }
                        bArr4[length111] = (byte) i5;
                        i17 = length111 + 1;
                    }
                }
            } else if (i16 == 2) {
                bArr4[i3] = 0;
                i17 = length13 + 4;
            } else {
                i17 = i3;
            }
        } else {
            i = 4;
        }
        String str2 = this.D;
        if (str2 == null || (this.z & 8) != 8) {
            bArr4[i17] = 0;
            i6 = i17 + 1;
        } else {
            try {
                byte[] bytes = str2.getBytes("GBK");
                int iMin = Math.min(bytes.length, 60);
                bArr4[i17] = (byte) iMin;
                i17++;
                System.arraycopy(bytes, 0, bArr4, i17, iMin);
                i6 = i17 + iMin;
            } catch (Exception unused) {
                bArr4[i17] = 0;
                i6 = i17 + 1;
            }
        }
        ArrayList<gm> arrayList = this.C;
        int size = arrayList.size();
        String str3 = "5.1";
        if ((this.z & 4) != i || size <= 0) {
            b = 1;
            bArr4[i6] = 0;
            length5 = i6 + 1;
        } else {
            if (!arrayList.get(0).p) {
                size--;
            }
            bArr4[i6] = (byte) size;
            length5 = i6 + 1;
            int i18 = 0;
            while (i18 < size) {
                gm gmVar = arrayList.get(i18);
                if (gmVar.p) {
                    int i19 = gmVar.k;
                    b2 = b3;
                    if (i19 == b3 || i19 == 3 || i19 == 4) {
                        byte b4 = (byte) i19;
                        if (gmVar.n) {
                            b4 = (byte) (b4 | 8);
                        }
                        bArr4[length5] = b4;
                        int i20 = length5 + 1;
                        byte[] bArrA5 = gy.a(gmVar.a, bArr);
                        System.arraycopy(bArrA5, 0, bArr4, i20, bArrA5.length);
                        int length20 = i20 + bArrA5.length;
                        byte[] bArrA6 = gy.a(gmVar.b, bArr);
                        System.arraycopy(bArrA6, 0, bArr4, length20, bArrA6.length);
                        int length21 = length20 + bArrA6.length;
                        byte[] bArrA7 = gy.a(gmVar.c, bArr);
                        System.arraycopy(bArrA7, 0, bArr4, length21, bArrA7.length);
                        length10 = length21 + bArrA7.length;
                        byte[] bArrB9 = gy.b(gmVar.d, bArr2);
                        System.arraycopy(bArrB9, 0, bArr4, length10, bArrB9.length);
                        length11 = bArrB9.length;
                    } else {
                        if (i19 == 2) {
                            byte b5 = (byte) i19;
                            if (gmVar.n) {
                                b5 = (byte) (b5 | 8);
                            }
                            bArr4[length5] = b5;
                            int i21 = length5 + 1;
                            byte[] bArrA8 = gy.a(gmVar.a, bArr);
                            System.arraycopy(bArrA8, 0, bArr4, i21, bArrA8.length);
                            int length22 = i21 + bArrA8.length;
                            byte[] bArrA9 = gy.a(gmVar.g, bArr);
                            System.arraycopy(bArrA9, 0, bArr4, length22, bArrA9.length);
                            int length23 = length22 + bArrA9.length;
                            byte[] bArrA10 = gy.a(gmVar.h, bArr);
                            System.arraycopy(bArrA10, 0, bArr4, length23, bArrA10.length);
                            int length24 = length23 + bArrA10.length;
                            byte[] bArrA11 = gy.a(gmVar.i, bArr);
                            System.arraycopy(bArrA11, 0, bArr4, length24, bArrA11.length);
                            int length25 = length24 + bArrA11.length;
                            byte[] bArrB10 = gy.b(gmVar.f, bArr2);
                            System.arraycopy(bArrB10, 0, bArr4, length25, bArrB10.length);
                            length10 = length25 + bArrB10.length;
                            byte[] bArrB11 = gy.b(gmVar.e, bArr2);
                            System.arraycopy(bArrB11, 0, bArr4, length10, bArrB11.length);
                            length11 = bArrB11.length;
                        } else {
                            i11 = gmVar.j;
                            if (i11 <= 127 || i11 < -128) {
                                i11 = 99;
                            }
                            bArr4[length5] = (byte) i11;
                            int i22 = length5 + 1;
                            byte[] bArrA12 = gy.a(gmVar.l, bArr);
                            System.arraycopy(bArrA12, 0, bArr4, i22, bArrA12.length);
                            length5 = i22 + bArrA12.length;
                            if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                                i12 = gmVar.k;
                                if (i12 != 3 || i12 == 4) {
                                    i13 = gmVar.o;
                                    if (i13 > 32767) {
                                        i13 = 32767;
                                    }
                                    byte[] bArrA13 = gy.a(i13 >= 0 ? i13 : 32767, bArr);
                                    System.arraycopy(bArrA13, 0, bArr4, length5, bArrA13.length);
                                    length5 += bArrA13.length;
                                }
                            }
                        }
                        i18++;
                        b3 = b2;
                    }
                    length5 = length10 + length11;
                    i11 = gmVar.j;
                    if (i11 <= 127) {
                        i11 = 99;
                    } else {
                        i11 = 99;
                    }
                    bArr4[length5] = (byte) i11;
                    int i23 = length5 + 1;
                    byte[] bArrA14 = gy.a(gmVar.l, bArr);
                    System.arraycopy(bArrA14, 0, bArr4, i23, bArrA14.length);
                    length5 = i23 + bArrA14.length;
                    if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                        i12 = gmVar.k;
                        if (i12 != 3) {
                        }
                        i13 = gmVar.o;
                        if (i13 > 32767) {
                            i13 = 32767;
                        }
                        byte[] bArrA15 = gy.a(i13 >= 0 ? i13 : 32767, bArr);
                        System.arraycopy(bArrA15, 0, bArr4, length5, bArrA15.length);
                        length5 += bArrA15.length;
                    }
                    i18++;
                    b3 = b2;
                } else {
                    b2 = b3;
                }
                i18++;
                b3 = b2;
            }
            b = b3;
        }
        if (this.E.length() == 0) {
            bArr4[length5] = 0;
            i7 = length5 + 1;
        } else {
            bArr4[length5] = b;
            int length26 = length5 + 1;
            try {
                String[] strArrSplit = this.E.split(",");
                byte[] bArrA16 = a(strArrSplit[0]);
                System.arraycopy(bArrA16, 0, bArr4, length26, bArrA16.length);
                length26 += bArrA16.length;
                try {
                    byte[] bytes2 = strArrSplit[2].getBytes("GBK");
                    int length27 = bytes2.length;
                    if (length27 > 127) {
                        length27 = 127;
                    }
                    bArr4[length26] = (byte) length27;
                    length26++;
                    System.arraycopy(bytes2, 0, bArr4, length26, length27);
                    length26 += length27;
                } catch (Throwable th2) {
                    gu.a(th2, "Req", "buildV4Dot214");
                    bArr4[length26] = 0;
                    length26++;
                }
                int i24 = Integer.parseInt(strArrSplit[b]);
                if (i24 > 127 || i24 < -128) {
                    i24 = 0;
                }
                bArr4[length26] = Byte.parseByte(String.valueOf(i24));
                i7 = length26 + 1;
            } catch (Throwable th3) {
                gu.a(th3, "Req", "buildV4Dot216");
                byte[] bArrA17 = a("00:00:00:00:00:00");
                System.arraycopy(bArrA17, 0, bArr4, length26, bArrA17.length);
                int length28 = length26 + bArrA17.length;
                bArr4[length28] = 0;
                bArr4[length28 + 1] = Byte.parseByte("0");
                i7 = length28 + 2;
            }
        }
        ArrayList<ScanResult> arrayList2 = this.F;
        int iMin2 = Math.min(arrayList2.size(), 25);
        if (iMin2 == 0) {
            bArr4[i7] = 0;
            length6 = i7 + 1;
            str = "5.1";
        } else {
            bArr4[i7] = (byte) iMin2;
            int length29 = i7 + 1;
            byte b6 = gy.c() >= 17 ? b : (byte) 0;
            long jB = b6 != 0 ? gy.b() / 1000 : 0L;
            int i25 = 0;
            while (i25 < iMin2) {
                ScanResult scanResult = arrayList2.get(i25);
                byte[] bArrA18 = a(scanResult.BSSID);
                System.arraycopy(bArrA18, 0, bArr4, length29, bArrA18.length);
                int length30 = length29 + bArrA18.length;
                try {
                    byte[] bytes3 = scanResult.SSID.getBytes("GBK");
                    bArr4[length30] = (byte) bytes3.length;
                    length30++;
                    System.arraycopy(bytes3, 0, bArr4, length30, bytes3.length);
                    length7 = length30 + bytes3.length;
                } catch (Exception unused2) {
                    bArr4[length30] = 0;
                    length7 = length30 + 1;
                }
                int i26 = scanResult.level;
                if (i26 > 127 || i26 < -128) {
                    i26 = 0;
                }
                bArr4[length7] = Byte.parseByte(String.valueOf(i26));
                int i27 = length7 + 1;
                String str4 = str3;
                if (b6 == 0 || (i8 = (int) (jB - ((scanResult.timestamp / 1000000) + 1))) < 0) {
                    i8 = 0;
                }
                if (i8 > 65535) {
                    i8 = 65535;
                }
                byte[] bArrA19 = gy.a(i8, bArr);
                System.arraycopy(bArrA19, 0, bArr4, i27, bArrA19.length);
                int length31 = i27 + bArrA19.length;
                byte[] bArrA20 = gy.a(scanResult.frequency, bArr);
                System.arraycopy(bArrA20, 0, bArr4, length31, bArrA20.length);
                length29 = length31 + bArrA20.length;
                i25++;
                str3 = str4;
            }
            str = str3;
            byte[] bArrA21 = gy.a(Integer.parseInt(this.G), bArr);
            System.arraycopy(bArrA21, 0, bArr4, length29, bArrA21.length);
            length6 = length29 + bArrA21.length;
        }
        bArr4[length6] = 0;
        int i28 = length6 + 1;
        try {
            byte[] bytes4 = this.H.getBytes("GBK");
            if (bytes4.length > 127) {
                bytes4 = null;
            }
            if (bytes4 == null) {
                try {
                    bArr4[i28] = 0;
                    length8 = length6 + 2;
                    i9 = 2;
                } catch (Throwable unused3) {
                    bArr4[i28] = 0;
                    length8 = i28 + 1;
                    i9 = 2;
                }
            } else {
                bArr4[i28] = (byte) bytes4.length;
                i28 = length6 + 2;
                System.arraycopy(bytes4, 0, bArr4, i28, bytes4.length);
                length8 = bytes4.length + i28;
                i9 = 2;
            }
        } catch (Throwable unused4) {
        }
        byte[] bArrA22 = new byte[i9];
        bArrA22[0] = 0;
        bArrA22[b] = 0;
        try {
            boolean zIsEmpty = TextUtils.isEmpty(this.K);
            if (!zIsEmpty) {
                bArrA22 = gy.a(this.K.length(), bArr);
            }
            i10 = 2;
            try {
                System.arraycopy(bArrA22, 0, bArr4, length8, 2);
                length9 = length8 + 2;
                if (!zIsEmpty) {
                    try {
                        byte[] bytes5 = this.K.getBytes("GBK");
                        System.arraycopy(bytes5, 0, bArr4, length9, bytes5.length);
                        length9 += bytes5.length;
                    } catch (Throwable unused5) {
                    }
                }
                i10 = 2;
            } catch (Throwable unused6) {
                length9 = length8 + i10;
            }
        } catch (Throwable unused7) {
            i10 = 2;
        }
        try {
            System.arraycopy(gy.a(0, bArr), 0, bArr4, length9, i10);
        } catch (Throwable unused8) {
        }
        int i29 = length9 + i10;
        byte[] bArr5 = new byte[i10];
        // fill-array-data instruction
        bArr5[0] = 0;
        bArr5[1] = 0;
        try {
            System.arraycopy(bArr5, 0, bArr4, i29, i10);
        } catch (Throwable unused9) {
        }
        int i30 = i29 + i10;
        byte[] bArr6 = this.I;
        int length32 = bArr6 != null ? bArr6.length : 0;
        byte[] bArrA23 = gy.a(length32, (byte[]) null);
        System.arraycopy(bArrA23, 0, bArr4, i30, bArrA23.length);
        int length33 = i30 + bArrA23.length;
        if (length32 > 0) {
            byte[] bArr7 = this.I;
            System.arraycopy(bArr7, 0, bArr4, length33, bArr7.length);
            length33 += this.I.length;
        }
        if (Double.valueOf(str).doubleValue() >= 5.0d) {
            bArr4[length33] = 0;
            length33 = a(this.N, bArr4, length33 + 1);
        }
        byte[] bArr8 = new byte[length33];
        System.arraycopy(bArr4, 0, bArr8, 0, length33);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr8);
        byte[] bArrA24 = gy.a(crc32.getValue());
        byte[] bArr9 = new byte[bArrA24.length + length33];
        System.arraycopy(bArr8, 0, bArr9, 0, length33);
        System.arraycopy(bArrA24, 0, bArr9, length33, bArrA24.length);
        return bArr9;
    }

    private String b(String str) {
        if (!this.A.contains(str + ">")) {
            return "0";
        }
        return this.A.substring(this.A.indexOf(str + ">") + str.length() + 1, this.A.indexOf("</" + str));
    }

    private String a(String str, int i) {
        String[] strArrSplit = this.B.split("\\*")[i].split(",");
        if ("lac".equals(str)) {
            return strArrSplit[0];
        }
        if ("cellid".equals(str)) {
            return strArrSplit[1];
        }
        if ("signal".equals(str)) {
            return strArrSplit[2];
        }
        return null;
    }

    public final void a(Context context, boolean z, boolean z2, gn gnVar, go goVar, ConnectivityManager connectivityManager, String str) {
        String str2;
        String str3;
        NetworkInfo activeNetworkInfo;
        String strB;
        String str4;
        String string;
        ArrayList<ScanResult> arrayList;
        int length;
        String strF = cq.f(context);
        int iF = gy.f();
        this.K = str;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str5 = str3;
        String str6 = str2;
        StringBuilder sb = new StringBuilder();
        int iC = gnVar.c();
        int iD = gnVar.d();
        TelephonyManager telephonyManagerE = gnVar.e();
        ArrayList<gm> arrayListA = gnVar.a();
        ArrayList<gm> arrayListB = gnVar.b();
        ArrayList<ScanResult> arrayListA2 = goVar.a();
        String str7 = WakedResultReceiver.CONTEXT_KEY;
        String str8 = iD == 2 ? WakedResultReceiver.CONTEXT_KEY : "0";
        if (telephonyManagerE != null) {
            if (TextUtils.isEmpty(gu.d)) {
                try {
                    gu.d = cu.v(context);
                } catch (Throwable th) {
                    gu.a(th, "Aps", "getApsReq part4");
                }
            }
            TextUtils.isEmpty(gu.d);
            if (TextUtils.isEmpty(gu.e)) {
                try {
                    gu.e = telephonyManagerE.getSubscriberId();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    gu.a(th2, "Aps", "getApsReq part2");
                }
            }
            TextUtils.isEmpty(gu.e);
        } else {
            iF = iF;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            gu.a(th3, "Aps", "getApsReq part");
            activeNetworkInfo = null;
        }
        boolean zA = goVar.a(connectivityManager);
        if (gy.a(activeNetworkInfo) != -1) {
            strB = gy.b(telephonyManagerE);
            if (zA) {
                str7 = WakedResultReceiver.WAKE_TYPE_KEY;
            }
        } else {
            strB = "";
            str7 = strB;
        }
        if (arrayListA.isEmpty()) {
            str4 = "";
            str5 = str5;
            string = str4;
        } else {
            StringBuilder sb2 = new StringBuilder();
            str4 = "";
            if (iD == 1) {
                gm gmVar = arrayListA.get(0);
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar.a);
                sb2.append("</mcc>");
                sb2.append("<mnc>");
                sb2.append(gmVar.b);
                sb2.append("</mnc>");
                sb2.append("<lac>");
                sb2.append(gmVar.c);
                sb2.append("</lac>");
                sb2.append("<cellid>");
                sb2.append(gmVar.d);
                sb2.append("</cellid>");
                sb2.append("<signal>");
                sb2.append(gmVar.j);
                sb2.append("</signal>");
                string = sb2.toString();
                for (int i = 1; i < arrayListA.size(); i++) {
                    gm gmVar2 = arrayListA.get(i);
                    sb.append(gmVar2.c);
                    sb.append(",");
                    sb.append(gmVar2.d);
                    sb.append(",");
                    sb.append(gmVar2.j);
                    if (i < arrayListA.size() - 1) {
                        sb.append("*");
                    }
                }
            } else if (iD != 2) {
                string = str4;
            } else {
                gm gmVar3 = arrayListA.get(0);
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar3.a);
                sb2.append("</mcc>");
                sb2.append("<sid>");
                sb2.append(gmVar3.g);
                sb2.append("</sid>");
                sb2.append("<nid>");
                sb2.append(gmVar3.h);
                sb2.append("</nid>");
                sb2.append("<bid>");
                sb2.append(gmVar3.i);
                sb2.append("</bid>");
                if (gmVar3.f > 0 && gmVar3.e > 0) {
                    sb2.append("<lon>");
                    sb2.append(gmVar3.f);
                    sb2.append("</lon>");
                    sb2.append("<lat>");
                    sb2.append(gmVar3.e);
                    sb2.append("</lat>");
                }
                sb2.append("<signal>");
                sb2.append(gmVar3.j);
                sb2.append("</signal>");
                string = sb2.toString();
            }
            sb2.delete(0, sb2.length());
        }
        if ((iC & 4) != 4 || arrayListB.isEmpty()) {
            this.C.clear();
        } else {
            this.C.clear();
            this.C.addAll(arrayListB);
        }
        StringBuilder sb3 = new StringBuilder();
        if (goVar.e()) {
            if (zA) {
                WifiInfo wifiInfoF = goVar.f();
                if (go.a(wifiInfoF)) {
                    sb3.append(wifiInfoF.getBSSID());
                    sb3.append(",");
                    int rssi = wifiInfoF.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb3.append(rssi);
                    sb3.append(",");
                    String ssid = wifiInfoF.getSSID();
                    try {
                        length = wifiInfoF.getSSID().getBytes("UTF-8").length;
                    } catch (Exception unused2) {
                        length = 32;
                    }
                    if (length >= 32) {
                        ssid = "unkwn";
                    }
                    sb3.append(ssid.replace("*", "."));
                }
            }
            if (arrayListA2 != null && (arrayList = this.F) != null) {
                arrayList.clear();
                this.F.addAll(arrayListA2);
            }
        } else {
            goVar.b();
            ArrayList<ScanResult> arrayList2 = this.F;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str6;
        this.d = str5;
        this.f = gy.d();
        this.g = "android" + gy.e();
        this.h = gy.b(context);
        this.i = str8;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.m = "0";
        this.n = "0";
        this.o = strF;
        this.p = gu.d;
        this.q = gu.e;
        this.s = String.valueOf(iF);
        this.t = gy.d(context);
        this.v = "4.7.0";
        this.w = null;
        this.u = str4;
        this.x = strB;
        this.y = str7;
        this.z = iC;
        this.A = string;
        this.B = sb.toString();
        this.D = gnVar.i();
        this.G = go.i();
        this.E = sb3.toString();
        try {
            if (TextUtils.isEmpty(J)) {
                J = cu.h(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(L)) {
                L = cu.b(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = cu.i(context);
            }
        } catch (Throwable unused5) {
        }
        sb.delete(0, sb.length());
        sb3.delete(0, sb3.length());
    }

    private static int a(String str, byte[] bArr, int i) {
        try {
            if (TextUtils.isEmpty(str)) {
                bArr[i] = 0;
                return i + 1;
            }
            byte[] bytes = str.getBytes("GBK");
            int length = bytes.length;
            if (length > 127) {
                length = 127;
            }
            bArr[i] = (byte) length;
            int i2 = i + 1;
            System.arraycopy(bytes, 0, bArr, i2, length);
            return i2 + length;
        } catch (Throwable th) {
            gu.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
            return i + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:11:0x0017, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000c, B:13:0x001f, B:15:0x0022, B:17:0x002b, B:18:0x0033, B:9:0x0012, B:11:0x0017), top: B:23:0x000c }] */
    private byte[] a(String str) {
        int i;
        String[] strArrSplit = str.split(":");
        byte[] bArr = new byte[6];
        if (strArrSplit != null) {
            try {
                if (strArrSplit.length != 6) {
                    strArrSplit = new String[6];
                    for (i = 0; i < 6; i++) {
                        strArrSplit[i] = "0";
                    }
                }
            } catch (Throwable th) {
                gu.a(th, "Req", "getMacBa ".concat(str));
                return a("00:00:00:00:00:00");
            }
        } else {
            strArrSplit = new String[6];
            while (i < 6) {
                strArrSplit[i] = "0";
            }
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (strArrSplit[i2].length() > 2) {
                strArrSplit[i2] = strArrSplit[i2].substring(0, 2);
            }
            bArr[i2] = (byte) Integer.parseInt(strArrSplit[i2], 16);
        }
        return bArr;
    }
}
