package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Build$VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.analytics.pro.r$a;
import com.umeng.commonsdk.statistics.SdkVersion;
import io.netty.channel.internal.ChannelUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class up5 {
    public static String S;
    public static String T;
    public String a = SdkVersion.MINI_VERSION;
    public short b = 0;
    public String c = null;
    public String d = null;
    public String e = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i = null;
    public String j = null;
    public String k = null;
    public String l = null;
    public String m = null;
    public String n = null;
    public String o = null;
    public String p = null;
    public String q = null;
    public String r = null;
    public String s = null;
    public String t = null;
    public String u = null;
    public String v = null;
    public String w = null;
    public String x = null;
    public String y = null;
    public int z = 0;
    public ArrayList A = new ArrayList();
    public ArrayList B = new ArrayList();
    public String C = null;
    public String D = null;
    public ArrayList E = new ArrayList();
    public String F = null;
    public String G = null;
    public byte[] H = null;
    public byte[] I = null;
    public int J = 0;
    public String K = null;
    public String L = null;
    public String M = null;
    public String N = null;
    public int O = 0;
    public List P = null;
    public List Q = Collections.synchronizedList(new ArrayList());
    public final int R = 3;

    public static int a(String str, byte[] bArr, int i) {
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
            xp5.h(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
            return i + 1;
        }
    }

    public static void c(cp5 cp5Var, List list) {
        if (cp5Var == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(cp5Var);
            return;
        }
        int i = -1;
        long jMin = Long.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            cp5 cp5Var2 = (cp5) list.get(i2);
            if (cp5Var.c() != null && cp5Var.c().equals(cp5Var2.c())) {
                int i4 = cp5Var.s;
                if (i4 == cp5Var2.s) {
                    break;
                }
                cp5Var2.t = cp5Var.t;
                cp5Var2.s = i4;
                break;
            }
            jMin = Math.min(jMin, cp5Var2.t);
            if (jMin == cp5Var2.t) {
                i3 = i2;
            }
            i2++;
        }
        if (i >= 0) {
            if (size < 3) {
                list.add(cp5Var);
            } else {
                if (cp5Var.t <= jMin || i >= size) {
                    return;
                }
                list.remove(i);
                list.add(cp5Var);
            }
        }
    }

    public final void b(Context context, boolean z, boolean z2, dp5 dp5Var, kp5 kp5Var, ConnectivityManager connectivityManager, String str, fp5 fp5Var) {
        String str2;
        String str3;
        NetworkInfo activeNetworkInfo;
        String strK;
        ArrayList arrayList;
        int length;
        String strJ = tq5.j(context);
        int iP = gq5.P();
        this.K = str;
        this.P = null;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str4 = str3;
        String str5 = str2;
        StringBuilder sb = new StringBuilder();
        int iE = dp5Var.E();
        int iG = dp5Var.G();
        TelephonyManager telephonyManagerH = dp5Var.H();
        ArrayList arrayListW = dp5Var.w();
        ArrayList arrayListY = dp5Var.y();
        ArrayList arrayListQ = kp5Var.q();
        String str6 = SdkVersion.MINI_VERSION;
        String str7 = iG == 2 ? SdkVersion.MINI_VERSION : "0";
        if (telephonyManagerH != null) {
            if (TextUtils.isEmpty(xp5.h)) {
                try {
                    xp5.h = wq5.N();
                } catch (Throwable th) {
                    xp5.h(th, "Aps", "getApsReq part4");
                }
            }
            TextUtils.isEmpty(xp5.h);
            if (TextUtils.isEmpty(xp5.i)) {
                try {
                    xp5.i = wq5.R();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    xp5.h(th2, "Aps", "getApsReq part2");
                }
            }
            TextUtils.isEmpty(xp5.i);
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            xp5.h(th3, "Aps", "getApsReq part");
            activeNetworkInfo = null;
        }
        boolean zI = kp5Var.i(connectivityManager);
        if (gq5.f(activeNetworkInfo) != -1) {
            strK = gq5.k(connectivityManager);
            if (zI) {
                str6 = "2";
            }
        } else {
            strK = "";
            str6 = strK;
        }
        if ((iE & 4) != 4 || arrayListY.isEmpty()) {
            this.B.clear();
        } else {
            this.B.clear();
            this.B.addAll(arrayListY);
        }
        this.A.clear();
        this.A.addAll(arrayListW);
        StringBuilder sb2 = new StringBuilder();
        if (kp5Var.x()) {
            if (zI) {
                jp5 jp5VarZ = kp5Var.z();
                if (kp5.j(jp5VarZ)) {
                    sb2.append(jp5VarZ.a());
                    sb2.append(",");
                    int iC = jp5VarZ.c();
                    if (iC < -128 || iC > 127) {
                        iC = 0;
                    }
                    sb2.append(iC);
                    sb2.append(",");
                    String strB = jp5VarZ.b();
                    try {
                        length = strB.getBytes("UTF-8").length;
                    } catch (Exception unused2) {
                        length = 32;
                    }
                    if (length >= 32) {
                        strB = "unkwn";
                    }
                    sb2.append(strB.replace("*", "."));
                }
            }
            if (arrayListQ != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(arrayListQ);
            }
        } else {
            kp5Var.s();
            ArrayList arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str5;
        this.d = str4;
        this.f = Build.MODEL;
        this.g = "android" + Build$VERSION.RELEASE;
        this.h = gq5.D(context);
        this.i = str7;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.m = "0";
        this.n = "0";
        this.o = strJ;
        this.p = xp5.h;
        this.q = xp5.i;
        this.s = String.valueOf(iP);
        this.t = gq5.b0(context);
        this.v = "6.4.9";
        this.w = null;
        this.u = "";
        this.x = strK;
        this.y = str6;
        this.z = iE;
        this.C = dp5Var.K();
        this.F = kp5.C();
        this.D = sb2.toString();
        this.O = (int) ((gq5.B() - kp5Var.D()) / 1000);
        try {
            if (TextUtils.isEmpty(S)) {
                S = wq5.D(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(T)) {
                T = wq5.n(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = wq5.C();
            }
        } catch (Throwable unused5) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = wq5.B(context);
            }
        } catch (Throwable unused6) {
        }
        try {
            this.P = fp5Var.a(this.B, this.E);
            d(this.A, this.B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    public final void d(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                cp5 cp5Var = (cp5) obj;
                if (cp5Var.r && cp5Var.n) {
                    c(cp5Var, this.Q);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        c((cp5) arrayList.get(0), this.Q);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:102:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:105:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x02da  */
    /* JADX WARN: Code duplicated, block: B:108:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:116:0x030f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0315  */
    /* JADX WARN: Code duplicated, block: B:122:0x031b  */
    /* JADX WARN: Code duplicated, block: B:123:0x031e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0330 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x0332  */
    /* JADX WARN: Code duplicated, block: B:128:0x0336  */
    /* JADX WARN: Code duplicated, block: B:167:0x048f  */
    /* JADX WARN: Code duplicated, block: B:189:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:191:0x050c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0510  */
    /* JADX WARN: Code duplicated, block: B:196:0x0514  */
    /* JADX WARN: Code duplicated, block: B:199:0x052d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0716 A[Catch: all -> 0x0722, TRY_LEAVE, TryCatch #3 {all -> 0x0722, blocks: (B:279:0x070e, B:281:0x0716), top: B:377:0x070e }] */
    /* JADX WARN: Code duplicated, block: B:297:0x074f  */
    /* JADX WARN: Code duplicated, block: B:299:0x0752  */
    /* JADX WARN: Code duplicated, block: B:302:0x0760  */
    /* JADX WARN: Code duplicated, block: B:305:0x0778  */
    /* JADX WARN: Code duplicated, block: B:307:0x077c  */
    /* JADX WARN: Code duplicated, block: B:308:0x0781  */
    /* JADX WARN: Code duplicated, block: B:314:0x079b A[Catch: all -> 0x084d, TryCatch #10 {all -> 0x084d, blocks: (B:311:0x078e, B:312:0x0795, B:314:0x079b, B:323:0x07b1, B:325:0x07b6, B:326:0x07b9, B:327:0x07e0, B:340:0x0834, B:330:0x07e5, B:332:0x07ea, B:333:0x07ed, B:336:0x0810, B:338:0x0815, B:339:0x0818), top: B:390:0x078e }] */
    /* JADX WARN: Code duplicated, block: B:338:0x0815 A[Catch: all -> 0x084d, TryCatch #10 {all -> 0x084d, blocks: (B:311:0x078e, B:312:0x0795, B:314:0x079b, B:323:0x07b1, B:325:0x07b6, B:326:0x07b9, B:327:0x07e0, B:340:0x0834, B:330:0x07e5, B:332:0x07ea, B:333:0x07ed, B:336:0x0810, B:338:0x0815, B:339:0x0818), top: B:390:0x078e }] */
    /* JADX WARN: Code duplicated, block: B:347:0x0866  */
    /* JADX WARN: Code duplicated, block: B:349:0x086a  */
    /* JADX WARN: Code duplicated, block: B:350:0x086c  */
    /* JADX WARN: Code duplicated, block: B:353:0x0877  */
    /* JADX WARN: Code duplicated, block: B:356:0x0883  */
    /* JADX WARN: Code duplicated, block: B:358:0x0895  */
    /* JADX WARN: Code duplicated, block: B:361:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:365:0x0905  */
    /* JADX WARN: Code duplicated, block: B:380:0x072a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x078e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x08d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x032b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0211  */
    /* JADX WARN: Code duplicated, block: B:71:0x021c  */
    /* JADX WARN: Code duplicated, block: B:73:0x021f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0231  */
    /* JADX WARN: Code duplicated, block: B:79:0x0248  */
    /* JADX WARN: Code duplicated, block: B:82:0x0255  */
    /* JADX WARN: Code duplicated, block: B:85:0x025d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0260  */
    /* JADX WARN: Code duplicated, block: B:89:0x026f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0277  */
    /* JADX WARN: Code duplicated, block: B:93:0x027d  */
    /* JADX WARN: Code duplicated, block: B:95:0x028b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0293  */
    /* JADX WARN: Code duplicated, block: B:98:0x029e  */
    public final byte[] e() {
        int length;
        int length2;
        int length3;
        int i;
        long jB;
        long j;
        int i2;
        int size;
        int i3;
        int i4;
        int i5;
        int i6;
        long jB2;
        long j2;
        int i7;
        int i8;
        byte[] bArr;
        byte b;
        int length4;
        int length5;
        int length6;
        int length7;
        int i9;
        char c;
        int length8;
        byte[] bArrV;
        int i10;
        int length9;
        byte[] bArr2;
        int length10;
        int length11;
        List list;
        int size2;
        int iCurrentTimeMillis;
        float f;
        List list2;
        int size3;
        int i11;
        int length12;
        int i12;
        byte b2;
        int length13;
        int length14;
        boolean zIsEmpty;
        int i13;
        byte[] bArr3;
        byte b3;
        int i14;
        int i15;
        int i16;
        int length15;
        int length16;
        g();
        int i17 = 2;
        byte[] bArr4 = new byte[2];
        int i18 = 4;
        byte[] bArr5 = new byte[4];
        byte[] bArr6 = this.H;
        int length17 = bArr6 != null ? bArr6.length + r$a.a : ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD;
        byte[] bArr7 = this.I;
        if (bArr7 == null || length17 > this.J) {
            bArr7 = new byte[length17];
            this.I = bArr7;
            this.J = length17;
        }
        bArr7[0] = gq5.X(this.a);
        byte[] bArr8 = null;
        byte[] bArrV2 = gq5.v(this.b, null);
        byte b4 = 1;
        System.arraycopy(bArrV2, 0, bArr7, 1, bArrV2.length);
        int iA = a(this.q, bArr7, a(this.p, bArr7, a(this.h, bArr7, a(this.u, bArr7, a(this.g, bArr7, a(this.f, bArr7, a(this.e, bArr7, a(this.o, bArr7, a(this.d, bArr7, a(this.c, bArr7, bArrV2.length + 1))))))))));
        try {
            if (TextUtils.isEmpty(this.t)) {
                bArr7[iA] = 0;
                length = iA + 1;
            } else {
                byte[] bArrF = f(this.t);
                bArr7[iA] = (byte) bArrF.length;
                int i19 = iA + 1;
                System.arraycopy(bArrF, 0, bArr7, i19, bArrF.length);
                length = i19 + bArrF.length;
            }
        } catch (Throwable th) {
            xp5.h(th, "Req", "buildV4Dot219");
            bArr7[iA] = 0;
        }
        int iA2 = a(this.x, bArr7, a(T, bArr7, a(S, bArr7, a(this.w, bArr7, a(this.v, bArr7, length)))));
        bArr7[iA2] = Byte.parseByte(this.y);
        bArr7[iA2 + 1] = Byte.parseByte(this.j);
        int i20 = this.z;
        int i21 = i20 & 3;
        bArr7[iA2 + 2] = (byte) i20;
        int length18 = iA2 + 3;
        if (i21 == 1 || i21 == 2) {
            byte[] bArrV3 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).a : 0, null);
            System.arraycopy(bArrV3, 0, bArr7, length18, bArrV3.length);
            int length19 = length18 + bArrV3.length;
            if (i21 == 1) {
                byte[] bArrV4 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).b : 0, null);
                System.arraycopy(bArrV4, 0, bArr7, length19, bArrV4.length);
                int length20 = length19 + bArrV4.length;
                byte[] bArrV5 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).c : 0, null);
                System.arraycopy(bArrV5, 0, bArr7, length20, bArrV5.length);
                length2 = length20 + bArrV5.length;
                byte[] bArrH = gq5.H(this.A.size() > 0 ? ((cp5) this.A.get(0)).d : 0, null);
                System.arraycopy(bArrH, 0, bArr7, length2, bArrH.length);
                length3 = bArrH.length;
            } else if (i21 != 2) {
                if (this.A.size() > 0) {
                    i = ((cp5) this.A.get(0)).k;
                } else {
                    i = 0;
                }
                if (i <= 127 || i < -128) {
                    i = 0;
                }
                bArr7[length19] = (byte) i;
                int i22 = length19 + 1;
                if (this.A.size() > 0) {
                    jB = (gq5.B() - ((cp5) this.A.get(0)).t) / 1000;
                } else {
                    jB = 0;
                }
                if (jB > 65535) {
                    jB = 65535;
                }
                if (jB < 0) {
                    j = 0;
                } else {
                    j = jB;
                }
                byte[] bArrV6 = gq5.v((int) j, bArr4);
                System.arraycopy(bArrV6, 0, bArr7, i22, bArrV6.length);
                i2 = length19 + 3;
                if (i21 == 1) {
                    if (this.A.size() == 0) {
                        bArr7[i2] = 0;
                        length18 = length19 + 4;
                    } else {
                        size = this.A.size();
                        bArr7[i2] = (byte) size;
                        length18 = length19 + 4;
                        i3 = 0;
                        while (i3 < size) {
                            if (this.A.size() > 0) {
                                i4 = ((cp5) this.A.get(i3)).c;
                            } else {
                                i4 = 0;
                            }
                            byte[] bArrV7 = gq5.v(i4, bArr8);
                            System.arraycopy(bArrV7, 0, bArr7, length18, bArrV7.length);
                            int length21 = length18 + bArrV7.length;
                            if (this.A.size() > 0) {
                                i5 = ((cp5) this.A.get(i3)).d;
                            } else {
                                i5 = 0;
                            }
                            byte[] bArrH2 = gq5.H(i5, bArr8);
                            System.arraycopy(bArrH2, 0, bArr7, length21, bArrH2.length);
                            int length22 = length21 + bArrH2.length;
                            if (this.A.size() > 0) {
                                i6 = ((cp5) this.A.get(i3)).k;
                            } else {
                                i6 = 0;
                            }
                            if (i6 <= 127 || i6 < -128) {
                                i6 = 0;
                            }
                            bArr7[length22] = (byte) i6;
                            length18 = length22 + 1;
                            if (Double.valueOf(xp5.a).doubleValue() < 5.2d) {
                                if (this.A.size() > 0) {
                                    jB2 = (gq5.B() - ((cp5) this.A.get(0)).t) / 1000;
                                } else {
                                    jB2 = 0;
                                }
                                if (jB2 > 65535) {
                                    jB2 = 65535;
                                }
                                if (jB2 < 0) {
                                    j2 = 0;
                                } else {
                                    j2 = jB2;
                                }
                                byte[] bArrV8 = gq5.v((int) j2, bArr4);
                                System.arraycopy(bArrV8, 0, bArr7, length18, bArrV8.length);
                                length18 += bArrV8.length;
                            }
                            i3++;
                            bArr8 = null;
                        }
                    }
                } else if (i21 == 2) {
                    bArr7[i2] = 0;
                    length18 = length19 + 4;
                } else {
                    length18 = i2;
                }
            } else {
                byte[] bArrV9 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).h : 0, null);
                System.arraycopy(bArrV9, 0, bArr7, length19, bArrV9.length);
                int length23 = length19 + bArrV9.length;
                byte[] bArrV10 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).i : 0, null);
                System.arraycopy(bArrV10, 0, bArr7, length23, bArrV10.length);
                int length24 = length23 + bArrV10.length;
                byte[] bArrV11 = gq5.v(this.A.size() > 0 ? ((cp5) this.A.get(0)).j : 0, null);
                System.arraycopy(bArrV11, 0, bArr7, length24, bArrV11.length);
                int length25 = length24 + bArrV11.length;
                byte[] bArrH3 = gq5.H(this.A.size() > 0 ? ((cp5) this.A.get(0)).g : 0, null);
                System.arraycopy(bArrH3, 0, bArr7, length25, bArrH3.length);
                length2 = length25 + bArrH3.length;
                byte[] bArrH4 = gq5.H(this.A.size() > 0 ? ((cp5) this.A.get(0)).f : 0, null);
                System.arraycopy(bArrH4, 0, bArr7, length2, bArrH4.length);
                length3 = bArrH4.length;
            }
            length19 = length2 + length3;
            if (this.A.size() > 0) {
                i = ((cp5) this.A.get(0)).k;
            } else {
                i = 0;
            }
            if (i <= 127) {
                i = 0;
            } else {
                i = 0;
            }
            bArr7[length19] = (byte) i;
            int i23 = length19 + 1;
            if (this.A.size() > 0) {
                jB = (gq5.B() - ((cp5) this.A.get(0)).t) / 1000;
            } else {
                jB = 0;
            }
            if (jB > 65535) {
                jB = 65535;
            }
            if (jB < 0) {
                j = 0;
            } else {
                j = jB;
            }
            byte[] bArrV12 = gq5.v((int) j, bArr4);
            System.arraycopy(bArrV12, 0, bArr7, i23, bArrV12.length);
            i2 = length19 + 3;
            if (i21 == 1) {
                if (this.A.size() == 0) {
                    bArr7[i2] = 0;
                    length18 = length19 + 4;
                } else {
                    size = this.A.size();
                    bArr7[i2] = (byte) size;
                    length18 = length19 + 4;
                    i3 = 0;
                    while (i3 < size) {
                        if (this.A.size() > 0) {
                            i4 = ((cp5) this.A.get(i3)).c;
                        } else {
                            i4 = 0;
                        }
                        byte[] bArrV13 = gq5.v(i4, bArr8);
                        System.arraycopy(bArrV13, 0, bArr7, length18, bArrV13.length);
                        int length26 = length18 + bArrV13.length;
                        if (this.A.size() > 0) {
                            i5 = ((cp5) this.A.get(i3)).d;
                        } else {
                            i5 = 0;
                        }
                        byte[] bArrH5 = gq5.H(i5, bArr8);
                        System.arraycopy(bArrH5, 0, bArr7, length26, bArrH5.length);
                        int length27 = length26 + bArrH5.length;
                        if (this.A.size() > 0) {
                            i6 = ((cp5) this.A.get(i3)).k;
                        } else {
                            i6 = 0;
                        }
                        if (i6 <= 127) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                        }
                        bArr7[length27] = (byte) i6;
                        length18 = length27 + 1;
                        if (Double.valueOf(xp5.a).doubleValue() < 5.2d) {
                            if (this.A.size() > 0) {
                                jB2 = (gq5.B() - ((cp5) this.A.get(0)).t) / 1000;
                            } else {
                                jB2 = 0;
                            }
                            if (jB2 > 65535) {
                                jB2 = 65535;
                            }
                            if (jB2 < 0) {
                                j2 = 0;
                            } else {
                                j2 = jB2;
                            }
                            byte[] bArrV14 = gq5.v((int) j2, bArr4);
                            System.arraycopy(bArrV14, 0, bArr7, length18, bArrV14.length);
                            length18 += bArrV14.length;
                        }
                        i3++;
                        bArr8 = null;
                    }
                }
            } else if (i21 == 2) {
                bArr7[i2] = 0;
                length18 = length19 + 4;
            } else {
                length18 = i2;
            }
        } else {
            i18 = 4;
            bArr5 = bArr5;
        }
        String str = this.C;
        int i24 = 8;
        if (str == null || (this.z & 8) != 8) {
            bArr7[length18] = 0;
            i7 = length18 + 1;
        } else {
            try {
                byte[] bytes = str.getBytes("GBK");
                int iMin = Math.min(bytes.length, 60);
                bArr7[length18] = (byte) iMin;
                length18++;
                System.arraycopy(bytes, 0, bArr7, length18, iMin);
                i7 = length18 + iMin;
            } catch (Exception unused) {
                bArr7[length18] = 0;
                i7 = length18 + 1;
            }
        }
        ArrayList arrayList = this.B;
        int size4 = arrayList.size();
        if ((this.z & 4) != i18 || size4 <= 0) {
            byte[] bArr9 = bArr5;
            i8 = 2;
            bArr = bArr9;
            bArr7[i7] = 0;
            b = 1;
            length4 = i7 + 1;
        } else {
            arrayList.get(0);
            bArr7[i7] = (byte) size4;
            length4 = i7 + 1;
            int i25 = 0;
            while (i25 < size4) {
                cp5 cp5Var = (cp5) arrayList.get(i25);
                int i26 = cp5Var.l;
                if (i26 != b4) {
                    b3 = b4;
                    if (i26 == 3 || i26 == 4) {
                        bArr3 = bArr5;
                    } else if (i26 == i17) {
                        byte b5 = (byte) i26;
                        if (cp5Var.n) {
                            b5 = (byte) (b5 | 8);
                        }
                        bArr7[length4] = b5;
                        int i27 = length4 + 1;
                        byte[] bArrV15 = gq5.v(cp5Var.a, bArr4);
                        System.arraycopy(bArrV15, 0, bArr7, i27, bArrV15.length);
                        int length28 = i27 + bArrV15.length;
                        byte[] bArrV16 = gq5.v(cp5Var.h, bArr4);
                        System.arraycopy(bArrV16, 0, bArr7, length28, bArrV16.length);
                        int length29 = length28 + bArrV16.length;
                        byte[] bArrV17 = gq5.v(cp5Var.i, bArr4);
                        System.arraycopy(bArrV17, 0, bArr7, length29, bArrV17.length);
                        int length30 = length29 + bArrV17.length;
                        byte[] bArrV18 = gq5.v(cp5Var.j, bArr4);
                        System.arraycopy(bArrV18, 0, bArr7, length30, bArrV18.length);
                        int length31 = length30 + bArrV18.length;
                        byte[] bArr10 = bArr5;
                        byte[] bArrH6 = gq5.H(cp5Var.g, bArr10);
                        i17 = i17;
                        System.arraycopy(bArrH6, 0, bArr7, length31, bArrH6.length);
                        int length32 = length31 + bArrH6.length;
                        byte[] bArrH7 = gq5.H(cp5Var.f, bArr10);
                        System.arraycopy(bArrH7, 0, bArr7, length32, bArrH7.length);
                        length4 = length32 + bArrH7.length;
                        size4 = size4;
                        bArr3 = bArr10;
                    } else {
                        byte[] bArr11 = bArr5;
                        i17 = i17;
                        bArr3 = bArr11;
                        if (i26 == 5) {
                            byte b6 = (byte) i26;
                            if (cp5Var.n) {
                                b6 = (byte) (b6 | 8);
                            }
                            bArr7[length4] = b6;
                            int i28 = length4 + 1;
                            byte[] bArrV19 = gq5.v(cp5Var.a, bArr4);
                            System.arraycopy(bArrV19, 0, bArr7, i28, bArrV19.length);
                            int length33 = i28 + bArrV19.length;
                            byte[] bArrV20 = gq5.v(cp5Var.b, bArr4);
                            System.arraycopy(bArrV20, 0, bArr7, length33, bArrV20.length);
                            int length34 = length33 + bArrV20.length;
                            byte[] bArrV21 = gq5.v(cp5Var.c, bArr4);
                            System.arraycopy(bArrV21, 0, bArr7, length34, bArrV21.length);
                            int length35 = length34 + bArrV21.length;
                            size4 = size4;
                            System.arraycopy(gq5.w(cp5Var.e), 0, bArr7, length35, i24);
                            length4 = length35 + i24;
                        } else {
                            size4 = size4;
                        }
                    }
                    i14 = cp5Var.k;
                    if (i14 <= 127 || i14 < -128) {
                        i14 = 99;
                    }
                    bArr7[length4] = (byte) i14;
                    int i29 = length4 + 1;
                    byte[] bArrV22 = gq5.v((short) ((gq5.B() - cp5Var.t) / 1000), bArr4);
                    System.arraycopy(bArrV22, 0, bArr7, i29, bArrV22.length);
                    length4 = i29 + bArrV22.length;
                    i15 = cp5Var.l;
                    if (i15 != 3 || i15 == 4 || i15 == 5) {
                        if (Double.valueOf(xp5.a).doubleValue() >= 5.0d) {
                            i16 = cp5Var.o;
                            if (i16 > 32767) {
                                i16 = 32767;
                            }
                            byte[] bArrV23 = gq5.v(i16 >= 0 ? i16 : 32767, bArr4);
                            System.arraycopy(bArrV23, 0, bArr7, length4, bArrV23.length);
                            length4 += bArrV23.length;
                            if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                                byte[] bArrH8 = gq5.H(cp5Var.p, bArr3);
                                System.arraycopy(bArrH8, 0, bArr7, length4, bArrH8.length);
                                length15 = length4 + bArrH8.length;
                                byte[] bArrH9 = gq5.H(cp5Var.q, bArr3);
                                System.arraycopy(bArrH9, 0, bArr7, length15, bArrH9.length);
                                length16 = bArrH9.length;
                                length4 = length15 + length16;
                            }
                        }
                    } else if (i15 == b3 && Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                        int i30 = cp5Var.o;
                        if (i30 > 32767) {
                            i30 = 32767;
                        }
                        byte[] bArrV24 = gq5.v(i30 >= 0 ? i30 : 32767, bArr4);
                        System.arraycopy(bArrV24, 0, bArr7, length4, bArrV24.length);
                        int length36 = length4 + bArrV24.length;
                        byte[] bArrH10 = gq5.H(cp5Var.p, bArr3);
                        System.arraycopy(bArrH10, 0, bArr7, length36, bArrH10.length);
                        length15 = length36 + bArrH10.length;
                        byte[] bArrH11 = gq5.H(cp5Var.q, bArr3);
                        System.arraycopy(bArrH11, 0, bArr7, length15, bArrH11.length);
                        length16 = bArrH11.length;
                        length4 = length15 + length16;
                    }
                    i25++;
                    int i31 = i17;
                    bArr5 = bArr3;
                    i17 = i31;
                    size4 = size4;
                    i24 = 8;
                    b4 = 1;
                } else {
                    bArr3 = bArr5;
                    b3 = b4;
                }
                byte b7 = (byte) i26;
                if (cp5Var.n) {
                    b7 = (byte) (b7 | 8);
                }
                bArr7[length4] = b7;
                int i32 = length4 + 1;
                byte[] bArrV25 = gq5.v(cp5Var.a, bArr4);
                System.arraycopy(bArrV25, 0, bArr7, i32, bArrV25.length);
                int length37 = i32 + bArrV25.length;
                byte[] bArrV26 = gq5.v(cp5Var.b, bArr4);
                System.arraycopy(bArrV26, 0, bArr7, length37, bArrV26.length);
                int length38 = length37 + bArrV26.length;
                byte[] bArrV27 = gq5.v(cp5Var.c, bArr4);
                System.arraycopy(bArrV27, 0, bArr7, length38, bArrV27.length);
                int length39 = length38 + bArrV27.length;
                byte[] bArrH12 = gq5.H(cp5Var.d, bArr3);
                System.arraycopy(bArrH12, 0, bArr7, length39, bArrH12.length);
                length4 = length39 + bArrH12.length;
                i14 = cp5Var.k;
                if (i14 <= 127) {
                    i14 = 99;
                } else {
                    i14 = 99;
                }
                bArr7[length4] = (byte) i14;
                int i210 = length4 + 1;
                byte[] bArrV28 = gq5.v((short) ((gq5.B() - cp5Var.t) / 1000), bArr4);
                System.arraycopy(bArrV28, 0, bArr7, i210, bArrV28.length);
                length4 = i210 + bArrV28.length;
                i15 = cp5Var.l;
                if (i15 != 3) {
                    if (Double.valueOf(xp5.a).doubleValue() >= 5.0d) {
                        i16 = cp5Var.o;
                        if (i16 > 32767) {
                            i16 = 32767;
                        }
                        byte[] bArrV29 = gq5.v(i16 >= 0 ? i16 : 32767, bArr4);
                        System.arraycopy(bArrV29, 0, bArr7, length4, bArrV29.length);
                        length4 += bArrV29.length;
                        if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                            byte[] bArrH13 = gq5.H(cp5Var.p, bArr3);
                            System.arraycopy(bArrH13, 0, bArr7, length4, bArrH13.length);
                            length15 = length4 + bArrH13.length;
                            byte[] bArrH14 = gq5.H(cp5Var.q, bArr3);
                            System.arraycopy(bArrH14, 0, bArr7, length15, bArrH14.length);
                            length16 = bArrH14.length;
                            length4 = length15 + length16;
                        }
                    }
                } else if (Double.valueOf(xp5.a).doubleValue() >= 5.0d) {
                    i16 = cp5Var.o;
                    if (i16 > 32767) {
                        i16 = 32767;
                    }
                    byte[] bArrV210 = gq5.v(i16 >= 0 ? i16 : 32767, bArr4);
                    System.arraycopy(bArrV210, 0, bArr7, length4, bArrV210.length);
                    length4 += bArrV210.length;
                    if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                        byte[] bArrH15 = gq5.H(cp5Var.p, bArr3);
                        System.arraycopy(bArrH15, 0, bArr7, length4, bArrH15.length);
                        length15 = length4 + bArrH15.length;
                        byte[] bArrH16 = gq5.H(cp5Var.q, bArr3);
                        System.arraycopy(bArrH16, 0, bArr7, length15, bArrH16.length);
                        length16 = bArrH16.length;
                        length4 = length15 + length16;
                    }
                }
                i25++;
                int i33 = i17;
                bArr5 = bArr3;
                i17 = i33;
                size4 = size4;
                i24 = 8;
                b4 = 1;
            }
            byte[] bArr12 = bArr5;
            i8 = i17;
            bArr = bArr12;
            b = b4;
        }
        if (TextUtils.isEmpty(this.D) || this.D.length() == 0) {
            bArr7[length4] = 0;
            length5 = length4 + 1;
        } else {
            bArr7[length4] = b;
            length5 = length4 + 1;
            try {
                String[] strArrSplit = this.D.split(",");
                byte[] bArrF2 = f(strArrSplit[0]);
                System.arraycopy(bArrF2, 0, bArr7, length5, bArrF2.length);
                length5 += bArrF2.length;
                try {
                    byte[] bytes2 = strArrSplit[i8].getBytes("GBK");
                    int length40 = bytes2.length;
                    if (length40 > 127) {
                        length40 = 127;
                    }
                    bArr7[length5] = (byte) length40;
                    length5++;
                    System.arraycopy(bytes2, 0, bArr7, length5, length40);
                    i13 = length5 + length40;
                } catch (Throwable th2) {
                    xp5.h(th2, "Req", "buildV4Dot214");
                    bArr7[length5] = 0;
                    i13 = length5 + 1;
                }
                int i34 = Integer.parseInt(strArrSplit[1]);
                if (i34 > 127 || i34 < -128) {
                    i34 = 0;
                }
                bArr7[i13] = Byte.parseByte(String.valueOf(i34));
                length5 = i13 + 1;
                if (Double.valueOf(xp5.a).doubleValue() >= 5.2d) {
                    byte[] bArrV30 = gq5.v(this.O, bArr4);
                    System.arraycopy(bArrV30, 0, bArr7, length5, bArrV30.length);
                    length5 += bArrV30.length;
                }
            } catch (Throwable th3) {
                xp5.h(th3, "Req", "buildV4Dot216");
                byte[] bArrF3 = f("00:00:00:00:00:00");
                System.arraycopy(bArrF3, 0, bArr7, length5, bArrF3.length);
                int length41 = length5 + bArrF3.length;
                bArr7[length41] = 0;
                bArr7[length41 + 1] = Byte.parseByte("0");
                length5 = length41 + 2;
            }
        }
        ArrayList arrayList2 = this.E;
        int iMin2 = Math.min(arrayList2.size(), 25);
        if (iMin2 == 0) {
            bArr7[length5] = 0;
            length6 = length5 + 1;
        } else {
            bArr7[length5] = (byte) iMin2;
            int length42 = length5 + 1;
            boolean z = gq5.K() >= 17;
            long jB3 = z ? gq5.B() / 1000 : 0L;
            for (int i35 = 0; i35 < iMin2; i35++) {
                ho5 ho5Var = (ho5) arrayList2.get(i35);
                byte[] bArrF4 = f(ho5.c(ho5Var.a));
                System.arraycopy(bArrF4, 0, bArr7, length42, bArrF4.length);
                int length43 = length42 + bArrF4.length;
                try {
                    byte[] bytes3 = ho5Var.b.getBytes("GBK");
                    bArr7[length43] = (byte) bytes3.length;
                    length43++;
                    System.arraycopy(bytes3, 0, bArr7, length43, bytes3.length);
                    length7 = length43 + bytes3.length;
                } catch (Exception unused2) {
                    bArr7[length43] = 0;
                    length7 = length43 + 1;
                }
                int i36 = ho5Var.c;
                if (i36 > 127 || i36 < -128) {
                    i36 = 0;
                }
                bArr7[length7] = Byte.parseByte(String.valueOf(i36));
                int i37 = length7 + 1;
                if (!z || (i9 = (int) (jB3 - (ho5Var.f / 1000))) < 0) {
                    i9 = 0;
                }
                if (i9 > 65535) {
                    i9 = 65535;
                }
                byte[] bArrV31 = gq5.v(i9, bArr4);
                System.arraycopy(bArrV31, 0, bArr7, i37, bArrV31.length);
                int length44 = i37 + bArrV31.length;
                byte[] bArrV32 = gq5.v(ho5Var.d, bArr4);
                System.arraycopy(bArrV32, 0, bArr7, length44, bArrV32.length);
                length42 = length44 + bArrV32.length;
            }
            byte[] bArrV33 = gq5.v(Integer.parseInt(this.F), bArr4);
            System.arraycopy(bArrV33, 0, bArr7, length42, bArrV33.length);
            length6 = length42 + bArrV33.length;
        }
        bArr7[length6] = 0;
        int i38 = length6 + 1;
        try {
            String str2 = this.G;
            try {
                try {
                    try {
                        try {
                            if (str2 != null) {
                                byte[] bytes4 = str2.getBytes("GBK");
                                if (bytes4.length > 127) {
                                    bytes4 = null;
                                }
                                if (bytes4 == null) {
                                    bArr7[i38] = 0;
                                } else {
                                    bArr7[i38] = (byte) bytes4.length;
                                    int i39 = length6 + 2;
                                    System.arraycopy(bytes4, 0, bArr7, i39, bytes4.length);
                                    length8 = i39 + bytes4.length;
                                }
                                c = 1;
                                bArrV = new byte[i8];
                                bArrV[0] = 0;
                                bArrV[c] = 0;
                                zIsEmpty = TextUtils.isEmpty(this.K);
                                if (!zIsEmpty) {
                                    bArrV = gq5.v(this.K.length(), bArr4);
                                }
                                System.arraycopy(bArrV, 0, bArr7, length8, 2);
                                length9 = length8 + 2;
                                if (!zIsEmpty) {
                                    try {
                                        byte[] bytes5 = this.K.getBytes("GBK");
                                        System.arraycopy(bytes5, 0, bArr7, length9, bytes5.length);
                                        length9 += bytes5.length;
                                    } catch (Throwable unused3) {
                                    }
                                }
                                i10 = 2;
                                System.arraycopy(gq5.v(0, bArr4), 0, bArr7, length9, i10);
                                int i40 = length9 + i10;
                                byte[] bArr13 = new byte[i10];
                                // fill-array-data instruction
                                bArr13[0] = 0;
                                bArr13[1] = 0;
                                System.arraycopy(bArr13, 0, bArr7, i40, i10);
                                int i41 = i40 + i10;
                                bArr2 = this.H;
                                if (bArr2 != null) {
                                    length10 = bArr2.length;
                                } else {
                                    length10 = 0;
                                }
                                byte[] bArrV34 = gq5.v(length10, null);
                                System.arraycopy(bArrV34, 0, bArr7, i41, bArrV34.length);
                                length11 = i41 + bArrV34.length;
                                if (length10 > 0) {
                                    byte[] bArr14 = this.H;
                                    System.arraycopy(bArr14, 0, bArr7, length11, bArr14.length);
                                    length11 += this.H.length;
                                }
                                if (Double.valueOf(xp5.a).doubleValue() >= 5.0d) {
                                    list2 = this.Q;
                                    if (list2 != null) {
                                        size3 = list2.size();
                                    } else {
                                        size3 = 0;
                                    }
                                    bArr7[length11] = (byte) size3;
                                    i11 = length11 + 1;
                                    byte[] bArr15 = new byte[i11];
                                    System.arraycopy(bArr7, 0, bArr15, 0, i11);
                                    if (size3 > 0) {
                                        try {
                                            length12 = i11;
                                            for (cp5 cp5Var2 : this.Q) {
                                                i12 = cp5Var2.l;
                                                if (i12 != 1 || i12 == 3 || i12 == 4) {
                                                    b2 = (byte) i12;
                                                    if (cp5Var2.n) {
                                                        b2 = (byte) (b2 | 8);
                                                    }
                                                    bArr7[length12] = b2;
                                                    int i42 = length12 + 1;
                                                    byte[] bArrV35 = gq5.v(cp5Var2.c, bArr4);
                                                    System.arraycopy(bArrV35, 0, bArr7, i42, bArrV35.length);
                                                    length13 = i42 + bArrV35.length;
                                                    byte[] bArrH17 = gq5.H(cp5Var2.d, bArr);
                                                    System.arraycopy(bArrH17, 0, bArr7, length13, bArrH17.length);
                                                    length14 = bArrH17.length;
                                                    length12 = length13 + length14;
                                                } else if (i12 == 2) {
                                                    byte b8 = (byte) i12;
                                                    if (cp5Var2.n) {
                                                        b8 = (byte) (b8 | 8);
                                                    }
                                                    bArr7[length12] = b8;
                                                    int i43 = length12 + 1;
                                                    byte[] bArrV36 = gq5.v(cp5Var2.h, bArr4);
                                                    System.arraycopy(bArrV36, 0, bArr7, i43, bArrV36.length);
                                                    int length45 = i43 + bArrV36.length;
                                                    byte[] bArrV37 = gq5.v(cp5Var2.i, bArr4);
                                                    System.arraycopy(bArrV37, 0, bArr7, length45, bArrV37.length);
                                                    length13 = length45 + bArrV37.length;
                                                    byte[] bArrV38 = gq5.v(cp5Var2.j, bArr4);
                                                    System.arraycopy(bArrV38, 0, bArr7, length13, bArrV38.length);
                                                    length14 = bArrV38.length;
                                                    length12 = length13 + length14;
                                                } else if (i12 == 5) {
                                                    byte b9 = (byte) i12;
                                                    if (cp5Var2.n) {
                                                        b9 = (byte) (b9 | 8);
                                                    }
                                                    bArr7[length12] = b9;
                                                    int i44 = length12 + 1;
                                                    byte[] bArrV39 = gq5.v(cp5Var2.c, bArr4);
                                                    System.arraycopy(bArrV39, 0, bArr7, i44, bArrV39.length);
                                                    int length46 = i44 + bArrV39.length;
                                                    System.arraycopy(gq5.w(cp5Var2.e), 0, bArr7, length46, 8);
                                                    length12 = length46 + 8;
                                                }
                                                byte[] bArrV40 = gq5.v((short) ((gq5.B() - cp5Var2.t) / 1000), bArr4);
                                                System.arraycopy(bArrV40, 0, bArr7, length12, bArrV40.length);
                                                length12 += bArrV40.length;
                                            }
                                            i11 = length12;
                                        } catch (Throwable unused4) {
                                            System.arraycopy(bArr15, 0, bArr7, 0, i11);
                                            bArr7[length11] = 0;
                                        }
                                    }
                                    length11 = a(this.M, bArr7, i11);
                                }
                                if (Double.valueOf(xp5.a).doubleValue() >= 5.2d) {
                                    list = this.P;
                                    if (list == null) {
                                        size2 = 0;
                                    } else {
                                        size2 = list.size();
                                    }
                                    bArr7[length11] = (byte) size2;
                                    length11++;
                                    if (size2 > 0) {
                                        for (ep5 ep5Var : this.P) {
                                            iCurrentTimeMillis = ((int) (System.currentTimeMillis() - ep5Var.d)) / 1000;
                                            if (iCurrentTimeMillis > 65535) {
                                                iCurrentTimeMillis = 65535;
                                            }
                                            System.arraycopy(gq5.v(iCurrentTimeMillis, bArr4), 0, bArr7, length11, 2);
                                            System.arraycopy(gq5.H((int) Math.round(ep5Var.c * 1.0E7d), bArr), 0, bArr7, length11 + 2, 4);
                                            System.arraycopy(gq5.H((int) Math.round(ep5Var.b * 1.0E7d), bArr), 0, bArr7, length11 + 6, 4);
                                            int i45 = length11 + 10;
                                            f = ep5Var.e;
                                            if (f > 65535.0f) {
                                                f = 65535.0f;
                                            }
                                            System.arraycopy(gq5.v((int) f, bArr4), 0, bArr7, i45, 2);
                                            System.arraycopy(gq5.v((short) ((ep5Var.h | (ep5Var.a << 13) | (ep5Var.g << 6)) & 65535), bArr4), 0, bArr7, length11 + 12, 2);
                                            length11 += 14;
                                        }
                                    }
                                }
                                if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
                                    length11 = a(this.N, bArr7, length11);
                                }
                                byte[] bArr16 = new byte[length11];
                                System.arraycopy(bArr7, 0, bArr16, 0, length11);
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr16);
                                byte[] bArrW = gq5.w(crc32.getValue());
                                byte[] bArr17 = new byte[length11 + 8];
                                System.arraycopy(bArr16, 0, bArr17, 0, length11);
                                System.arraycopy(bArrW, 0, bArr17, length11, 8);
                                return bArr17;
                            }
                            bArr7[i38] = 0;
                            System.arraycopy(bArr13, 0, bArr7, i40, i10);
                        } catch (Throwable unused5) {
                        }
                        System.arraycopy(bArrV, 0, bArr7, length8, 2);
                        length9 = length8 + 2;
                        if (!zIsEmpty) {
                            byte[] bytes6 = this.K.getBytes("GBK");
                            System.arraycopy(bytes6, 0, bArr7, length9, bytes6.length);
                            length9 += bytes6.length;
                        }
                        i10 = 2;
                    } catch (Throwable unused6) {
                        i10 = 2;
                        length9 = length8 + i10;
                    }
                    zIsEmpty = TextUtils.isEmpty(this.K);
                    if (!zIsEmpty) {
                        bArrV = gq5.v(this.K.length(), bArr4);
                    }
                } catch (Throwable unused7) {
                    i10 = 2;
                }
                System.arraycopy(gq5.v(0, bArr4), 0, bArr7, length9, i10);
            } catch (Throwable unused8) {
            }
            length8 = length6 + 2;
            c = 1;
        } catch (Throwable unused9) {
            bArr7[i38] = 0;
            c = 1;
            length8 = i38 + 1;
        }
        bArrV = new byte[i8];
        bArrV[0] = 0;
        bArrV[c] = 0;
        int i46 = length9 + i10;
        byte[] bArr18 = new byte[i10];
        // fill-array-data instruction
        bArr18[0] = 0;
        bArr18[1] = 0;
        int i47 = i46 + i10;
        bArr2 = this.H;
        if (bArr2 != null) {
            length10 = bArr2.length;
        } else {
            length10 = 0;
        }
        byte[] bArrV310 = gq5.v(length10, null);
        System.arraycopy(bArrV310, 0, bArr7, i47, bArrV310.length);
        length11 = i47 + bArrV310.length;
        if (length10 > 0) {
            byte[] bArr19 = this.H;
            System.arraycopy(bArr19, 0, bArr7, length11, bArr19.length);
            length11 += this.H.length;
        }
        if (Double.valueOf(xp5.a).doubleValue() >= 5.0d) {
            list2 = this.Q;
            if (list2 != null) {
                size3 = list2.size();
            } else {
                size3 = 0;
            }
            bArr7[length11] = (byte) size3;
            i11 = length11 + 1;
            byte[] bArr110 = new byte[i11];
            System.arraycopy(bArr7, 0, bArr110, 0, i11);
            if (size3 > 0) {
                length12 = i11;
                while (r0.hasNext()) {
                    i12 = cp5Var2.l;
                    if (i12 != 1) {
                    }
                    b2 = (byte) i12;
                    if (cp5Var2.n) {
                        b2 = (byte) (b2 | 8);
                    }
                    bArr7[length12] = b2;
                    int i48 = length12 + 1;
                    byte[] bArrV311 = gq5.v(cp5Var2.c, bArr4);
                    System.arraycopy(bArrV311, 0, bArr7, i48, bArrV311.length);
                    length13 = i48 + bArrV311.length;
                    byte[] bArrH18 = gq5.H(cp5Var2.d, bArr);
                    System.arraycopy(bArrH18, 0, bArr7, length13, bArrH18.length);
                    length14 = bArrH18.length;
                    length12 = length13 + length14;
                    byte[] bArrV41 = gq5.v((short) ((gq5.B() - cp5Var2.t) / 1000), bArr4);
                    System.arraycopy(bArrV41, 0, bArr7, length12, bArrV41.length);
                    length12 += bArrV41.length;
                }
                i11 = length12;
            }
            length11 = a(this.M, bArr7, i11);
        }
        if (Double.valueOf(xp5.a).doubleValue() >= 5.2d) {
            list = this.P;
            if (list == null) {
                size2 = 0;
            } else {
                size2 = list.size();
            }
            bArr7[length11] = (byte) size2;
            length11++;
            if (size2 > 0) {
                while (r0.hasNext()) {
                    iCurrentTimeMillis = ((int) (System.currentTimeMillis() - ep5Var.d)) / 1000;
                    if (iCurrentTimeMillis > 65535) {
                        iCurrentTimeMillis = 65535;
                    }
                    System.arraycopy(gq5.v(iCurrentTimeMillis, bArr4), 0, bArr7, length11, 2);
                    System.arraycopy(gq5.H((int) Math.round(ep5Var.c * 1.0E7d), bArr), 0, bArr7, length11 + 2, 4);
                    System.arraycopy(gq5.H((int) Math.round(ep5Var.b * 1.0E7d), bArr), 0, bArr7, length11 + 6, 4);
                    int i49 = length11 + 10;
                    f = ep5Var.e;
                    if (f > 65535.0f) {
                        f = 65535.0f;
                    }
                    System.arraycopy(gq5.v((int) f, bArr4), 0, bArr7, i49, 2);
                    System.arraycopy(gq5.v((short) ((ep5Var.h | (ep5Var.a << 13) | (ep5Var.g << 6)) & 65535), bArr4), 0, bArr7, length11 + 12, 2);
                    length11 += 14;
                }
            }
        }
        if (Double.valueOf(xp5.a).doubleValue() >= 5.3d) {
            length11 = a(this.N, bArr7, length11);
        }
        byte[] bArr111 = new byte[length11];
        System.arraycopy(bArr7, 0, bArr111, 0, length11);
        CRC32 crc33 = new CRC32();
        crc33.update(bArr111);
        byte[] bArrW2 = gq5.w(crc33.getValue());
        byte[] bArr112 = new byte[length11 + 8];
        System.arraycopy(bArr111, 0, bArr112, 0, length11);
        System.arraycopy(bArrW2, 0, bArr112, length11, 8);
        return bArr112;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:11:0x0017, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000c, B:13:0x001f, B:15:0x0022, B:17:0x002b, B:18:0x0033, B:9:0x0012, B:11:0x0017), top: B:23:0x000c }] */
    public final byte[] f(String str) {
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
                xp5.h(th, "Req", "getMacBa ".concat(str));
                return f("00:00:00:00:00:00");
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

    public final void g() {
        String[] strArr = new String[27];
        strArr[0] = this.a;
        strArr[1] = this.c;
        strArr[2] = this.d;
        strArr[3] = this.e;
        strArr[4] = this.f;
        strArr[5] = this.g;
        strArr[6] = this.h;
        strArr[7] = this.i;
        strArr[8] = this.l;
        strArr[9] = this.m;
        strArr[10] = this.n;
        strArr[11] = this.o;
        strArr[12] = this.p;
        strArr[13] = this.q;
        strArr[14] = this.r;
        strArr[15] = this.s;
        strArr[16] = this.t;
        strArr[17] = this.u;
        strArr[18] = this.v;
        strArr[19] = this.w;
        strArr[20] = this.x;
        strArr[21] = this.D;
        strArr[22] = this.F;
        strArr[23] = this.G;
        strArr[24] = S;
        strArr[25] = this.M;
        strArr[26] = this.N;
        for (int i = 0; i < 27; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
        }
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !"2".equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !SdkVersion.MINI_VERSION.equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.y) || (!SdkVersion.MINI_VERSION.equals(this.y) && !"2".equals(this.y))) {
            this.y = "0";
        }
        if (!dp5.o(this.z)) {
            this.z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }
}
