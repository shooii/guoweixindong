package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ct2$d {
    public byte[] P;
    public d45 V;
    public boolean X;
    public boolean a;
    public g25 a0;
    public String b;
    public zr1 b0;
    public String c;
    public int c0;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public byte[] j;
    public g25$a k;
    public byte[] l;
    public w31 m;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = 0;
    public int t = -1;
    public float u = BitmapDescriptorFactory.HUE_RED;
    public float v = BitmapDescriptorFactory.HUE_RED;
    public float w = BitmapDescriptorFactory.HUE_RED;
    public byte[] x = null;
    public int y = -1;
    public boolean z = false;
    public int A = -1;
    public int B = -1;
    public int C = -1;
    public int D = 1000;
    public int E = 200;
    public float F = -1.0f;
    public float G = -1.0f;
    public float H = -1.0f;
    public float I = -1.0f;
    public float J = -1.0f;
    public float K = -1.0f;
    public float L = -1.0f;
    public float M = -1.0f;
    public float N = -1.0f;
    public float O = -1.0f;
    public int Q = 1;
    public int R = -1;
    public int S = 8000;
    public long T = 0;
    public long U = 0;
    public boolean W = false;
    public boolean Y = true;
    public String Z = "eng";

    public static /* synthetic */ void a(ct2$d ct2_d) {
        ct2_d.g();
    }

    public static /* synthetic */ void b(ct2$d ct2_d, SparseArray sparseArray, long j, long j2, long j3) {
        ct2_d.l(sparseArray, j, j2, j3);
    }

    public static /* synthetic */ int c(ct2$d ct2_d) {
        return ct2_d.h;
    }

    public static /* synthetic */ int d(ct2$d ct2_d, int i) {
        ct2_d.h = i;
        return i;
    }

    public static /* synthetic */ String e(ct2$d ct2_d, String str) {
        ct2_d.Z = str;
        return str;
    }

    public static /* synthetic */ boolean f(ct2$d ct2_d, boolean z) {
        return ct2_d.r(z);
    }

    public static long h(List list, long j, long j2, long j3) {
        long jA;
        long jC;
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        int iMin = Math.min(list.size(), 20);
        double d = 0.0d;
        int i = -1;
        for (int i2 = 0; i2 < iMin; i2++) {
            ct2$c$a ct2_c_a = (ct2$c$a) list.get(i2);
            if (ct2$c$a.c(ct2_c_a) > 10000000) {
                break;
            }
            if (i2 < list.size() - 1) {
                ct2$c$a ct2_c_a2 = (ct2$c$a) list.get(i2 + 1);
                jA = (ct2$c$a.a(ct2_c_a2) + ct2$c$a.b(ct2_c_a2)) - (ct2$c$a.a(ct2_c_a) + ct2$c$a.b(ct2_c_a));
                jC = ct2$c$a.c(ct2_c_a2) - ct2$c$a.c(ct2_c_a);
            } else {
                jA = (j2 + j3) - (ct2$c$a.a(ct2_c_a) + ct2$c$a.b(ct2_c_a));
                jC = j - ct2$c$a.c(ct2_c_a);
            }
            if (jC > 0) {
                double d2 = jA / jC;
                if (d2 > d) {
                    i = i2;
                    d = d2;
                }
            }
        }
        if (i == -1) {
            return -9223372036854775807L;
        }
        return ct2$c$a.c((ct2$c$a) list.get(i));
    }

    public static Pair n(op3 op3Var) throws rp3 {
        try {
            op3Var.g0(16);
            long jG = op3Var.G();
            if (jG == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jG == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jG != 826496599) {
                nn2.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            byte[] bArrF = op3Var.f();
            for (int iG = op3Var.g() + 20; iG < bArrF.length - 4; iG++) {
                if (bArrF[iG] == 0 && bArrF[iG + 1] == 0 && bArrF[iG + 2] == 1 && bArrF[iG + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrF, iG, bArrF.length)));
                }
            }
            throw rp3.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw rp3.createForMalformedContainer("Error parsing FourCC private data", null);
        }
    }

    public static boolean o(op3 op3Var) throws rp3 {
        try {
            int I = op3Var.I();
            if (I == 1) {
                return true;
            }
            if (I == 65534) {
                op3Var.f0(24);
                if (op3Var.J() == ct2.h().getMostSignificantBits() && op3Var.J() == ct2.h().getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw rp3.createForMalformedContainer("Error parsing MS/ACM codec private", null);
        }
    }

    public static List p(byte[] bArr) throws rp3 {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw rp3.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
            int i3 = 0;
            int i4 = 1;
            while (true) {
                i = bArr[i4];
                if ((i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) != 255) {
                    break;
                }
                i3 += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i4++;
            }
            int i5 = i4 + 1;
            int i6 = i3 + (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            int i7 = 0;
            while (true) {
                i2 = bArr[i5];
                if ((i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) != 255) {
                    break;
                }
                i7 += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i5++;
            }
            int i8 = i5 + 1;
            int i9 = i7 + (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            if (bArr[i8] != 1) {
                throw rp3.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i8, bArr2, 0, i6);
            int i10 = i8 + i6;
            if (bArr[i10] != 3) {
                throw rp3.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw rp3.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
            byte[] bArr3 = new byte[bArr.length - i11];
            System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw rp3.createForMalformedContainer("Error parsing vorbis codec private", null);
        }
    }

    public final void g() {
        fw3.n(this.a0);
    }

    public final byte[] i(String str) throws rp3 {
        byte[] bArr = this.l;
        if (bArr != null) {
            return bArr;
        }
        throw rp3.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
    }

    public final byte[] j() {
        if (this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f || this.O == -1.0f) {
            return null;
        }
        byte[] bArr = new byte[25];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put((byte) 0);
        byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.L * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) ((this.M * 50000.0f) + 0.5f));
        byteBufferOrder.putShort((short) (this.N + 0.5f));
        byteBufferOrder.putShort((short) (this.O + 0.5f));
        byteBufferOrder.putShort((short) this.D);
        byteBufferOrder.putShort((short) this.E);
        return bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:221:0x0430  */
    /* JADX WARN: Code duplicated, block: B:226:0x0449  */
    /* JADX WARN: Code duplicated, block: B:227:0x044c  */
    /* JADX WARN: Code duplicated, block: B:230:0x045b  */
    /* JADX WARN: Code duplicated, block: B:231:0x046c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0472  */
    /* JADX WARN: Code duplicated, block: B:235:0x0476  */
    /* JADX WARN: Code duplicated, block: B:237:0x047b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0483  */
    /* JADX WARN: Code duplicated, block: B:242:0x0488  */
    /* JADX WARN: Code duplicated, block: B:245:0x048d  */
    /* JADX WARN: Code duplicated, block: B:248:0x049b  */
    /* JADX WARN: Code duplicated, block: B:251:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:254:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:257:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:260:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:279:0x0543  */
    /* JADX WARN: Code duplicated, block: B:281:0x0568  */
    /* JADX WARN: Code duplicated, block: B:283:0x056e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0598  */
    /* JADX WARN: Code duplicated, block: B:303:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:304:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:4:0x0017  */
    public void k(int i) {
        byte b;
        int i2;
        List listSingletonList;
        String str;
        int i3;
        List list;
        String str2;
        String str3;
        int i4;
        zr1$b zr1_b;
        int i5;
        int i6;
        float f;
        int iIntValue;
        int i7;
        int i8;
        int i9;
        int i10;
        String str4;
        v21 v21VarA;
        String str5 = this.c;
        str5.getClass();
        int iF0 = 3;
        switch (str5) {
            case "V_MPEG4/ISO/AP":
                b = 0;
                break;
            case "V_MPEG4/ISO/SP":
                b = 1;
                break;
            case "A_MS/ACM":
                b = 2;
                break;
            case "A_TRUEHD":
                b = 3;
                break;
            case "A_VORBIS":
                b = 4;
                break;
            case "A_MPEG/L2":
                b = 5;
                break;
            case "A_MPEG/L3":
                b = 6;
                break;
            case "V_MS/VFW/FOURCC":
                b = 7;
                break;
            case "S_DVBSUB":
                b = 8;
                break;
            case "V_MPEG4/ISO/ASP":
                b = 9;
                break;
            case "V_MPEG4/ISO/AVC":
                b = 10;
                break;
            case "S_VOBSUB":
                b = Command.INFO_AUTO_ANSWER;
                break;
            case "A_DTS/LOSSLESS":
                b = 12;
                break;
            case "A_AAC":
                b = Command.INFO_IS_TWS;
                break;
            case "A_AC3":
                b = 14;
                break;
            case "A_DTS":
                b = 15;
                break;
            case "V_AV1":
                b = 16;
                break;
            case "V_VP8":
                b = 17;
                break;
            case "V_VP9":
                b = 18;
                break;
            case "S_HDMV/PGS":
                b = Command.INFO_ANC_GAIN_NUM;
                break;
            case "V_THEORA":
                b = Command.INFO_TRANSPARENCY_GAIN_NUM;
                break;
            case "A_DTS/EXPRESS":
                b = Command.INFO_ALL_EQ_SETTINGS;
                break;
            case "A_PCM/FLOAT/IEEE":
                b = 22;
                break;
            case "A_PCM/INT/BIG":
                b = Command.INFO_PRODUCT_COLOR;
                break;
            case "A_PCM/INT/LIT":
                b = 24;
                break;
            case "S_TEXT/ASS":
                b = 25;
                break;
            case "S_TEXT/SSA":
                b = 26;
                break;
            case "V_MPEGH/ISO/HEVC":
                b = Command.NOTIFICATION_MULTIPOINT_EVENT;
                break;
            case "S_TEXT/WEBVTT":
                b = 28;
                break;
            case "S_TEXT/UTF8":
                b = Command.INFO_ANC_FADE_STATUS;
                break;
            case "V_MPEG2":
                b = 30;
                break;
            case "A_EAC3":
                b = Command.INFO_BASS_ENGINE_VALUE;
                break;
            case "A_FLAC":
                b = 32;
                break;
            case "A_OPUS":
                b = 33;
                break;
            default:
                b = -1;
                break;
        }
        String str6 = "audio/raw";
        switch (b) {
            case 0:
            case 1:
            case 9:
                i2 = 0;
                byte[] bArr = this.l;
                listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                str6 = "video/mp4v-es";
                str = null;
                i3 = -1;
                iF0 = -1;
                if (this.P != null && (v21VarA = v21.a(new op3(this.P))) != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i11 = (z ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5 || (i8 = this.r) == i5) {
                        f = -1.0f;
                    } else {
                        f = (this.o * i6) / (this.n * i8);
                    }
                    rf0 rf0VarA = this.z ? new rf0$b().d(this.A).c(this.C).e(this.B).f(j()).g(this.p).b(this.p).a() : null;
                    if (this.b == null && ct2.j().containsKey(this.b)) {
                        iIntValue = ((Integer) ct2.j().get(this.b)).intValue();
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0 || Float.compare(this.u, BitmapDescriptorFactory.HUE_RED) != 0 || Float.compare(this.v, BitmapDescriptorFactory.HUE_RED) != 0) {
                        i7 = iIntValue;
                    } else if (Float.compare(this.w, BitmapDescriptorFactory.HUE_RED) == 0) {
                        i7 = i2;
                    } else if (Float.compare(this.w, 90.0f) == 0) {
                        i7 = 90;
                    } else if (Float.compare(this.w, -180.0f) == 0 || Float.compare(this.w, 180.0f) == 0) {
                        i7 = 180;
                    } else if (Float.compare(this.w, -90.0f) == 0) {
                        i7 = 270;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null && !ct2.j().containsKey(this.b)) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI0 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI0.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i11).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 2:
                i2 = 0;
                if (o(new op3(i(this.c)))) {
                    iF0 = f85.f0(this.R);
                    if (iF0 == 0) {
                        nn2.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                    } else {
                        listSingletonList = null;
                        str = null;
                        i3 = -1;
                    }
                    if (this.P != null) {
                        str = v21VarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z2 = this.Y;
                    if (this.X) {
                        i4 = 2;
                    } else {
                        i4 = i2;
                    }
                    int i12 = (z2 ? 1 : 0) | i4;
                    zr1_b = new zr1$b();
                    if (vz2.l(str3)) {
                        zr1_b.T(this.Q).z0(this.S).s0(iF0);
                    } else if (vz2.o(str3)) {
                        if (this.s == 0) {
                            i9 = this.q;
                            i5 = -1;
                            if (i9 == -1) {
                                i9 = this.n;
                            }
                            this.q = i9;
                            i10 = this.r;
                            if (i10 == -1) {
                                i10 = this.o;
                            }
                            this.r = i10;
                        } else {
                            i5 = -1;
                        }
                        i6 = this.q;
                        if (i6 != i5) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i5;
                        } else {
                            iIntValue = i5;
                        }
                        if (this.t == 0) {
                            i7 = iIntValue;
                        } else {
                            i7 = iIntValue;
                        }
                        zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                    }
                    if (this.b != null) {
                        zr1_b.l0(this.b);
                    }
                    zr1$b zr1_bI1 = zr1_b.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = zr1_bI1.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i12).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                }
                nn2.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                listSingletonList = null;
                str = null;
                str6 = "audio/x-unknown";
                i3 = -1;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z3 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i13 = (z3 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI2 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI2.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i13).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 3:
                i2 = 0;
                this.V = new d45();
                str6 = "audio/true-hd";
                listSingletonList = null;
                str = null;
                i3 = -1;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z4 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i14 = (z4 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI3 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI3.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i14).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 4:
                i2 = 0;
                listSingletonList = p(i(this.c));
                str6 = "audio/vorbis";
                i3 = 8192;
                str = null;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z5 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i15 = (z5 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI4 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI4.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i15).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 5:
                i2 = 0;
                str6 = "audio/mpeg-L2";
                listSingletonList = null;
                str = null;
                i3 = 4096;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z6 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i16 = (z6 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI5 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI5.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i16).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 6:
                i2 = 0;
                str6 = "audio/mpeg";
                listSingletonList = null;
                str = null;
                i3 = 4096;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z7 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i17 = (z7 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI6 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI6.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i17).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 7:
                i2 = 0;
                Pair pairN = n(new op3(i(this.c)));
                str6 = (String) pairN.first;
                listSingletonList = (List) pairN.second;
                str = null;
                i3 = -1;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z8 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i18 = (z8 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI7 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI7.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i18).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 8:
                byte[] bArr2 = new byte[4];
                i2 = 0;
                System.arraycopy(i(this.c), 0, bArr2, 0, 4);
                listSingletonList = p.of(bArr2);
                str = null;
                str6 = "application/dvbsubs";
                i3 = -1;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z9 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i19 = (z9 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI8 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI8.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i19).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 10:
                el elVarB = el.b(new op3(i(this.c)));
                list = elVarB.a;
                this.c0 = elVarB.b;
                str2 = elVarB.l;
                str6 = "video/avc";
                List list2 = list;
                str = str2;
                listSingletonList = list2;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z10 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i110 = (z10 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI9 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI9.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i110).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 11:
                listSingletonList = p.of(i(this.c));
                str = null;
                str6 = "application/vobsub";
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z11 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i111 = (z11 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI10 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI10.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i111).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 12:
                str6 = "audio/vnd.dts.hd";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z12 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i112 = (z12 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI11 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI11.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i112).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 13:
                listSingletonList = Collections.singletonList(i(this.c));
                c0$b c0_bE = c0.e(this.l);
                this.S = c0_bE.a;
                this.Q = c0_bE.b;
                str = c0_bE.c;
                str6 = "audio/mp4a-latm";
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z13 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i113 = (z13 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI12 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI12.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i113).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 14:
                str6 = "audio/ac3";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z14 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i114 = (z14 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI13 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI13.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i114).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 15:
            case JSONToken.SET /* 21 */:
                this.W = true;
                str6 = "audio/vnd.dts";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z15 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i115 = (z15 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI14 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI14.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i115).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 16:
                byte[] bArr3 = this.l;
                listSingletonList = bArr3 == null ? null : p.of(bArr3);
                str6 = "video/av01";
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z16 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i116 = (z16 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI15 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI15.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i116).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 17:
                str6 = "video/x-vnd.on2.vp8";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z17 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i117 = (z17 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI16 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI16.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i117).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 18:
                byte[] bArr4 = this.l;
                listSingletonList = bArr4 == null ? null : p.of(bArr4);
                str6 = "video/x-vnd.on2.vp9";
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z18 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i118 = (z18 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI17 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI17.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i118).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 19:
                listSingletonList = null;
                str = null;
                str6 = "application/pgs";
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z19 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i119 = (z19 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI18 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI18.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i119).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 20:
                str6 = "video/x-unknown";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z110 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1110 = (z110 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI19 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI19.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1110).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case JSONToken.TREE_SET /* 22 */:
                if (this.R == 32) {
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = 0;
                    iF0 = 4;
                } else {
                    nn2.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str6 = "audio/x-unknown";
                    i3 = -1;
                    i2 = 0;
                    iF0 = -1;
                }
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z111 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1111 = (z111 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI110 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI110.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1111).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case JSONToken.UNDEFINED /* 23 */:
                int i20 = this.R;
                if (i20 != 8) {
                    if (i20 == 16) {
                        iF0 = 268435456;
                    } else if (i20 == 24) {
                        iF0 = 1342177280;
                    } else {
                        if (i20 != 32) {
                            nn2.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str = null;
                            str6 = "audio/x-unknown";
                            i3 = -1;
                            i2 = 0;
                            iF0 = -1;
                            if (this.P != null) {
                                str = v21VarA.c;
                                str6 = "video/dolby-vision";
                            }
                            str3 = str6;
                            boolean z112 = this.Y;
                            if (this.X) {
                                i4 = 2;
                            } else {
                                i4 = i2;
                            }
                            int i1112 = (z112 ? 1 : 0) | i4;
                            zr1_b = new zr1$b();
                            if (vz2.l(str3)) {
                                zr1_b.T(this.Q).z0(this.S).s0(iF0);
                            } else if (vz2.o(str3)) {
                                if (this.s == 0) {
                                    i9 = this.q;
                                    i5 = -1;
                                    if (i9 == -1) {
                                        i9 = this.n;
                                    }
                                    this.q = i9;
                                    i10 = this.r;
                                    if (i10 == -1) {
                                        i10 = this.o;
                                    }
                                    this.r = i10;
                                } else {
                                    i5 = -1;
                                }
                                i6 = this.q;
                                if (i6 != i5) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.z) {
                                }
                                if (this.b == null) {
                                    iIntValue = i5;
                                } else {
                                    iIntValue = i5;
                                }
                                if (this.t == 0) {
                                    i7 = iIntValue;
                                } else {
                                    i7 = iIntValue;
                                }
                                zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                            } else if (!"application/x-subrip".equals(str3)) {
                                throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                            }
                            if (this.b != null) {
                                zr1_b.l0(this.b);
                            }
                            zr1$b zr1_bI111 = zr1_b.i0(i);
                            if (this.a) {
                                str4 = "video/webm";
                            } else {
                                str4 = "video/x-matroska";
                            }
                            this.b0 = zr1_bI111.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1112).k0(listSingletonList).U(str).c0(this.m).P();
                            return;
                        }
                        iF0 = 1610612736;
                    }
                }
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z113 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1113 = (z113 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI112 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI112.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1113).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case JSONToken.SEMI /* 24 */:
                iF0 = f85.f0(this.R);
                if (iF0 == 0) {
                    nn2.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str6 = "audio/x-unknown";
                    i3 = -1;
                    i2 = 0;
                    iF0 = -1;
                } else {
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = 0;
                }
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z114 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1114 = (z114 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI113 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI113.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1114).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case JSONToken.DOT /* 25 */:
            case JSONToken.HEX /* 26 */:
                listSingletonList = p.of(ct2.i(), i(this.c));
                str6 = "text/x-ssa";
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z115 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1115 = (z115 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI114 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI114.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1115).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 27:
                t02 t02VarA = t02.a(new op3(i(this.c)));
                list = t02VarA.a;
                this.c0 = t02VarA.b;
                str2 = t02VarA.p;
                str6 = "video/hevc";
                List list3 = list;
                str = str2;
                listSingletonList = list3;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z116 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1116 = (z116 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI115 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI115.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1116).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 28:
                str6 = "text/vtt";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z117 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1117 = (z117 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI116 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI116.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1117).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 29:
                listSingletonList = null;
                str = null;
                str6 = "application/x-subrip";
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z118 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1118 = (z118 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI117 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI117.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1118).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 30:
                str6 = "video/mpeg2";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z119 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i1119 = (z119 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI118 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI118.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i1119).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 31:
                str6 = "audio/eac3";
                listSingletonList = null;
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z1110 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i11110 = (z1110 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI119 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI119.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i11110).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case 32:
                listSingletonList = Collections.singletonList(i(this.c));
                str6 = "audio/flac";
                str = null;
                i3 = -1;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z1111 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i11111 = (z1111 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI1110 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI1110.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i11111).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                listSingletonList = new ArrayList(3);
                listSingletonList.add(i(this.c));
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.T).array());
                listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.U).array());
                str6 = "audio/opus";
                i3 = 5760;
                str = null;
                i2 = 0;
                iF0 = -1;
                if (this.P != null) {
                    str = v21VarA.c;
                    str6 = "video/dolby-vision";
                }
                str3 = str6;
                boolean z1112 = this.Y;
                if (this.X) {
                    i4 = 2;
                } else {
                    i4 = i2;
                }
                int i11112 = (z1112 ? 1 : 0) | i4;
                zr1_b = new zr1$b();
                if (vz2.l(str3)) {
                    zr1_b.T(this.Q).z0(this.S).s0(iF0);
                } else if (vz2.o(str3)) {
                    if (this.s == 0) {
                        i9 = this.q;
                        i5 = -1;
                        if (i9 == -1) {
                            i9 = this.n;
                        }
                        this.q = i9;
                        i10 = this.r;
                        if (i10 == -1) {
                            i10 = this.o;
                        }
                        this.r = i10;
                    } else {
                        i5 = -1;
                    }
                    i6 = this.q;
                    if (i6 != i5) {
                        f = -1.0f;
                    } else {
                        f = -1.0f;
                    }
                    if (this.z) {
                    }
                    if (this.b == null) {
                        iIntValue = i5;
                    } else {
                        iIntValue = i5;
                    }
                    if (this.t == 0) {
                        i7 = iIntValue;
                    } else {
                        i7 = iIntValue;
                    }
                    zr1_b.D0(this.n).h0(this.o).u0(f).x0(i7).v0(this.x).B0(this.y).V(rf0VarA);
                } else if (!"application/x-subrip".equals(str3)) {
                    throw rp3.createForMalformedContainer("Unexpected MIME type.", null);
                }
                if (this.b != null) {
                    zr1_b.l0(this.b);
                }
                zr1$b zr1_bI1111 = zr1_b.i0(i);
                if (this.a) {
                    str4 = "video/webm";
                } else {
                    str4 = "video/x-matroska";
                }
                this.b0 = zr1_bI1111.W(str4).y0(str3).o0(i3).n0(this.Z).A0(i11112).k0(listSingletonList).U(str).c0(this.m).P();
                return;
            default:
                throw rp3.createForMalformedContainer("Unrecognized codec identifier.", null);
        }
    }

    public final void l(SparseArray sparseArray, long j, long j2, long j3) {
        List list;
        if (this.e != 2 || (list = (List) sparseArray.get(this.d)) == null || list.isEmpty()) {
            return;
        }
        long jH = h(list, j, j2, j3);
        if (jH != -9223372036854775807L) {
            wx2 wx2Var = ((zr1) fw3.n(this.b0)).l;
            yy4 yy4Var = new yy4(jH);
            this.b0 = this.b0.b().r0(wx2Var == null ? new wx2(yy4Var) : wx2Var.a(yy4Var)).P();
        }
    }

    public void m() {
        d45 d45Var = this.V;
        if (d45Var != null) {
            d45Var.a(this.a0, this.k);
        }
    }

    public void q() {
        d45 d45Var = this.V;
        if (d45Var != null) {
            d45Var.b();
        }
    }

    public final boolean r(boolean z) {
        if ("A_OPUS".equals(this.c)) {
            return z;
        }
        return this.g > 0;
    }
}
