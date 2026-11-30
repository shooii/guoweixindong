package defpackage;

import android.util.SparseArray;
import cn.jiguang.android.BuildConfig;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct2 implements nd1 {
    public static final sd1 k0 = new bt2();
    public static final byte[] l0 = {Command.COMMAND_TRANSPARENCY_GAIN, 10, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_MODE, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 32, Command.COMMAND_BLUETOOTH_NAME, Command.COMMAND_BLUETOOTH_NAME, 62, 32, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_MODE, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 10};
    public static final byte[] m0 = f85.s0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] n0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_MODE, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_MODE};
    public static final byte[] o0 = {87, 69, 66, 86, 84, 84, 10, 10, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_LED_MODE, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 32, Command.COMMAND_BLUETOOTH_NAME, Command.COMMAND_BLUETOOTH_NAME, 62, 32, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 58, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_LED_MODE, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 10};
    public static final UUID p0 = new UUID(72057594037932032L, -9223371306706625679L);
    public static final Map q0;
    public int A;
    public long B;
    public final SparseArray C;
    public boolean D;
    public long E;
    public int F;
    public long G;
    public long H;
    public int I;
    public boolean J;
    public long K;
    public long L;
    public long M;
    public boolean N;
    public int O;
    public long P;
    public long Q;
    public int R;
    public int S;
    public int[] T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public long Z;
    public final a61 a;
    public int a0;
    public final n85 b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final boolean d;
    public boolean d0;
    public final boolean e;
    public boolean e0;
    public final eq4$a f;
    public boolean f0;
    public final op3 g;
    public int g0;
    public final op3 h;
    public byte h0;
    public final op3 i;
    public boolean i0;
    public final op3 j;
    public pd1 j0;
    public final op3 k;
    public final op3 l;
    public final op3 m;
    public final op3 n;
    public final op3 o;
    public final op3 p;
    public ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public ct2$d y;
    public boolean z;

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        q0 = Collections.unmodifiableMap(map);
    }

    public ct2(a61 a61Var, int i, eq4$a eq4_a) {
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        this.I = -1;
        this.K = -1L;
        this.L = -1L;
        this.M = -9223372036854775807L;
        this.a = a61Var;
        a61Var.b(new ct2$b(this, null));
        this.f = eq4_a;
        this.C = new SparseArray();
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new n85();
        this.c = new SparseArray();
        this.i = new op3(4);
        this.j = new op3(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new op3(4);
        this.g = new op3(o33.a);
        this.h = new op3(4);
        this.l = new op3();
        this.m = new op3();
        this.n = new op3(8);
        this.o = new op3();
        this.p = new op3();
        this.T = new int[1];
        this.x = true;
    }

    public static void G(String str, long j, byte[] bArr) {
        byte[] bArrT;
        int i;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrT = t(j, "%01d:%02d:%02d:%02d", 10000L);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrT = t(j, "%02d:%02d:%02d.%03d", 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                bArrT = t(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
                break;
            default:
                ce4.a();
                return;
        }
        System.arraycopy(bArrT, 0, bArr, i, bArrT.length);
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new ct2(eq4$a.a, 2)};
    }

    public static /* synthetic */ UUID h() {
        return p0;
    }

    public static /* synthetic */ byte[] i() {
        return m0;
    }

    public static /* synthetic */ Map j() {
        return q0;
    }

    private void m() {
        fw3.n(this.j0);
    }

    public static int[] q(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    public static byte[] t(long j, String str, long j2) {
        fw3.d(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        return f85.s0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean z(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b = 12;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b = 14;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b = 15;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b = Command.INFO_FW_CHECKSUM;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b = 18;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b = Command.INFO_ANC_GAIN_NUM;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b = Command.INFO_TRANSPARENCY_GAIN_NUM;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b = Command.INFO_ALL_EQ_SETTINGS;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b = 22;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b = Command.INFO_PRODUCT_COLOR;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b = 24;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b = 25;
                }
                break;
            case 738614379:
                if (str.equals("S_TEXT/SSA")) {
                    b = 26;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b = Command.NOTIFICATION_MULTIPOINT_EVENT;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b = 28;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b = Command.INFO_ANC_FADE_STATUS;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b = 30;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b = Command.INFO_BASS_ENGINE_VALUE;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b = 32;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b = 33;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case JSONToken.SET /* 21 */:
            case JSONToken.TREE_SET /* 22 */:
            case JSONToken.UNDEFINED /* 23 */:
            case JSONToken.SEMI /* 24 */:
            case JSONToken.DOT /* 25 */:
            case JSONToken.HEX /* 26 */:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                return true;
            default:
                return false;
        }
    }

    public boolean A(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    public final void B() {
        if (this.x) {
            for (int i = 0; i < this.c.size(); i++) {
                if (((ct2$d) this.c.valueAt(i)).W) {
                    return;
                }
            }
            ((pd1) fw3.n(this.j0)).m();
            this.x = false;
        }
    }

    public final boolean C(xv3 xv3Var, long j) {
        if (this.J) {
            this.L = j;
            xv3Var.a = this.K;
            this.J = false;
            return true;
        }
        if (this.z) {
            long j2 = this.L;
            if (j2 != -1) {
                xv3Var.a = j2;
                this.L = -1L;
                return true;
            }
        }
        return false;
    }

    public final void D(od1 od1Var, int i) {
        if (this.i.j() >= i) {
            return;
        }
        if (this.i.b() < i) {
            op3 op3Var = this.i;
            op3Var.d(Math.max(op3Var.b() * 2, i));
        }
        od1Var.readFully(this.i.f(), this.i.j(), i - this.i.j());
        this.i.e0(i);
    }

    public final void E() {
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.g0 = 0;
        this.h0 = (byte) 0;
        this.i0 = false;
        this.l.b0(0);
    }

    public final long F(long j) throws rp3 {
        long j2 = this.t;
        if (j2 != -9223372036854775807L) {
            return f85.Y0(j, j2, 1000L);
        }
        throw rp3.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public void H(int i, long j, long j2) throws rp3 {
        m();
        if (i == 160) {
            this.Y = false;
            this.Z = 0L;
            return;
        }
        if (i == 174) {
            ct2$d ct2_d = new ct2$d();
            this.y = ct2_d;
            ct2_d.a = this.w;
            return;
        }
        if (i == 183) {
            if (this.z) {
                return;
            }
            k(i);
            this.F = -1;
            this.G = -1L;
            this.H = -1L;
            return;
        }
        if (i == 187) {
            if (this.z) {
                return;
            }
            k(i);
            this.E = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            this.A = -1;
            this.B = -1L;
            return;
        }
        if (i == 20533) {
            u(i).i = true;
            return;
        }
        if (i == 21968) {
            u(i).z = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.s;
            if (j3 != -1 && j3 != j) {
                throw rp3.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.s = j;
            this.r = j2;
            return;
        }
        if (i == 475249515) {
            if (this.z) {
                return;
            }
            this.D = true;
        } else if (i == 524531317 && !this.z) {
            if (this.d && this.K != -1) {
                this.J = true;
            } else {
                this.j0.j(new xd4$b(this.v));
                this.z = true;
            }
        }
    }

    public void I(int i, String str) throws rp3 {
        if (i == 134) {
            u(i).c = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                u(i).b = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                ct2$d.e(u(i), str);
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.w = Objects.equals(str, "webm");
            return;
        }
        throw rp3.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    public final int J(od1 od1Var, ct2$d ct2_d, int i, boolean z) throws rp3 {
        int i2;
        if ("S_TEXT/UTF8".equals(ct2_d.c)) {
            K(od1Var, l0, i);
            return r();
        }
        if ("S_TEXT/ASS".equals(ct2_d.c) || "S_TEXT/SSA".equals(ct2_d.c)) {
            K(od1Var, n0, i);
            return r();
        }
        if ("S_TEXT/WEBVTT".equals(ct2_d.c)) {
            K(od1Var, o0, i);
            return r();
        }
        if (ct2_d.W) {
            fw3.n(ct2_d.b0);
            if (n41.f(od1Var, i)) {
                ct2_d.b0 = ct2_d.b0.b().y0("audio/vnd.dts.hd").P();
            }
            ct2_d.a0.g(ct2_d.b0);
            ct2_d.W = false;
            B();
        }
        g25 g25Var = ct2_d.a0;
        if (!this.d0) {
            if (ct2_d.i) {
                this.W &= -1073741825;
                if (!this.e0) {
                    od1Var.readFully(this.i.f(), 0, 1);
                    this.a0++;
                    if ((this.i.f()[0] & 128) == 128) {
                        throw rp3.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.h0 = this.i.f()[0];
                    this.e0 = true;
                }
                byte b = this.h0;
                if ((b & 1) == 1) {
                    boolean z2 = (b & 2) == 2;
                    this.W |= 1073741824;
                    if (!this.i0) {
                        od1Var.readFully(this.n.f(), 0, 8);
                        this.a0 += 8;
                        this.i0 = true;
                        this.i.f()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.i.f0(0);
                        g25Var.c(this.i, 1, 1);
                        this.b0++;
                        this.n.f0(0);
                        g25Var.c(this.n, 8, 1);
                        this.b0 += 8;
                    }
                    if (z2) {
                        if (!this.f0) {
                            od1Var.readFully(this.i.f(), 0, 1);
                            this.a0++;
                            this.i.f0(0);
                            this.g0 = this.i.Q();
                            this.f0 = true;
                        }
                        int i3 = this.g0 * 4;
                        this.i.b0(i3);
                        od1Var.readFully(this.i.f(), 0, i3);
                        this.a0 += i3;
                        short s = (short) ((this.g0 / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.q = ByteBuffer.allocate(i4);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.g0;
                            if (i5 >= i2) {
                                break;
                            }
                            int iU = this.i.U();
                            int i7 = i5 % 2;
                            ByteBuffer byteBuffer2 = this.q;
                            if (i7 == 0) {
                                byteBuffer2.putShort((short) (iU - i6));
                            } else {
                                byteBuffer2.putInt(iU - i6);
                            }
                            i5++;
                            i6 = iU;
                        }
                        int i8 = (i - this.a0) - i6;
                        int i9 = i2 % 2;
                        ByteBuffer byteBuffer3 = this.q;
                        if (i9 == 1) {
                            byteBuffer3.putInt(i8);
                        } else {
                            byteBuffer3.putShort((short) i8);
                            this.q.putInt(0);
                        }
                        this.o.d0(this.q.array(), i4);
                        g25Var.c(this.o, i4, 1);
                        this.b0 += i4;
                    }
                }
            } else {
                byte[] bArr = ct2_d.j;
                if (bArr != null) {
                    this.l.d0(bArr, bArr.length);
                }
            }
            if (ct2$d.f(ct2_d, z)) {
                this.W |= 268435456;
                this.p.b0(0);
                int iJ = (this.l.j() + i) - this.a0;
                this.i.b0(4);
                this.i.f()[0] = (byte) ((iJ >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                this.i.f()[1] = (byte) ((iJ >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                this.i.f()[2] = (byte) ((iJ >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                this.i.f()[3] = (byte) (iJ & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                g25Var.c(this.i, 4, 2);
                this.b0 += 4;
            }
            this.d0 = true;
        }
        int iJ2 = i + this.l.j();
        if (!"V_MPEG4/ISO/AVC".equals(ct2_d.c) && !"V_MPEGH/ISO/HEVC".equals(ct2_d.c)) {
            if (ct2_d.V != null) {
                fw3.s(this.l.j() == 0);
                ct2_d.V.d(od1Var);
            }
            while (true) {
                int i10 = this.a0;
                if (i10 >= iJ2) {
                    break;
                }
                int iL = L(od1Var, g25Var, iJ2 - i10);
                this.a0 += iL;
                this.b0 += iL;
            }
        } else {
            byte[] bArrF = this.h.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i11 = ct2_d.c0;
            int i12 = 4 - i11;
            while (this.a0 < iJ2) {
                int i13 = this.c0;
                if (i13 == 0) {
                    M(od1Var, bArrF, i12, i11);
                    this.a0 += i11;
                    this.h.f0(0);
                    this.c0 = this.h.U();
                    this.g.f0(0);
                    g25Var.a(this.g, 4);
                    this.b0 += 4;
                } else {
                    int iL2 = L(od1Var, g25Var, i13);
                    this.a0 += iL2;
                    this.b0 += iL2;
                    this.c0 -= iL2;
                }
            }
        }
        if ("A_VORBIS".equals(ct2_d.c)) {
            this.j.f0(0);
            g25Var.a(this.j, 4);
            this.b0 += 4;
        }
        return r();
    }

    public final void K(od1 od1Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        int iB = this.m.b();
        op3 op3Var = this.m;
        if (iB < length) {
            op3Var.c0(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, op3Var.f(), 0, bArr.length);
        }
        od1Var.readFully(this.m.f(), bArr.length, i);
        this.m.f0(0);
        this.m.e0(length);
    }

    public final int L(od1 od1Var, g25 g25Var, int i) {
        int iA = this.l.a();
        if (iA <= 0) {
            return g25Var.d(od1Var, i, false);
        }
        int iMin = Math.min(i, iA);
        g25Var.a(this.l, iMin);
        return iMin;
    }

    public final void M(od1 od1Var, byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, this.l.a());
        od1Var.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.l.u(bArr, i, iMin);
        }
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.M = -9223372036854775807L;
        this.O = 0;
        this.a.reset();
        this.b.e();
        E();
        this.D = false;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        if (!this.z) {
            this.C.clear();
        }
        for (int i = 0; i < this.c.size(); i++) {
            ((ct2$d) this.c.valueAt(i)).q();
        }
    }

    @Override // defpackage.nd1
    public final int b(od1 od1Var, xv3 xv3Var) {
        this.N = false;
        boolean zA = true;
        while (zA && !this.N) {
            zA = this.a.a(od1Var);
            if (zA && C(xv3Var, od1Var.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i = 0; i < this.c.size(); i++) {
            ct2$d ct2_d = (ct2$d) this.c.valueAt(i);
            ct2$d.a(ct2_d);
            ct2_d.m();
        }
        return -1;
    }

    @Override // defpackage.nd1
    public final boolean c(od1 od1Var) {
        return new sj4().b(od1Var);
    }

    @Override // defpackage.nd1
    public final void f(pd1 pd1Var) {
        if (this.e) {
            pd1Var = new fq4(pd1Var, this.f);
        }
        this.j0 = pd1Var;
    }

    public final void k(int i) throws rp3 {
        if (this.D) {
            return;
        }
        throw rp3.createForMalformedContainer("Element " + i + " must be in a Cues", null);
    }

    public final void l(int i) throws rp3 {
        if (this.y != null) {
            return;
        }
        throw rp3.createForMalformedContainer("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0294  */
    public void n(int i, int i2, od1 od1Var) throws rp3 {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        int i11;
        int i12 = 2;
        int i13 = 0;
        int i14 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.O != 2) {
                    return;
                }
                x((ct2$d) this.c.get(this.U), this.X, od1Var, i2);
                return;
            }
            if (i == 16877) {
                w(u(i), od1Var, i2);
                return;
            }
            if (i == 16981) {
                l(i);
                byte[] bArr = new byte[i2];
                this.y.j = bArr;
                od1Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                od1Var.readFully(bArr2, 0, i2);
                u(i).k = new g25$a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.k.f(), (byte) 0);
                od1Var.readFully(this.k.f(), 4 - i2, i2);
                this.k.f0(0);
                this.A = (int) this.k.S();
                return;
            }
            if (i == 25506) {
                l(i);
                byte[] bArr3 = new byte[i2];
                this.y.l = bArr3;
                od1Var.readFully(bArr3, 0, i2);
                return;
            }
            if (i != 30322) {
                throw rp3.createForMalformedContainer("Unexpected id: " + i, null);
            }
            l(i);
            byte[] bArr4 = new byte[i2];
            this.y.x = bArr4;
            od1Var.readFully(bArr4, 0, i2);
            return;
        }
        int i15 = 8;
        if (this.O == 0) {
            this.U = (int) this.b.d(od1Var, false, true, 8);
            this.V = this.b.b();
            this.Q = -9223372036854775807L;
            this.O = 1;
            this.i.b0(0);
        }
        ct2$d ct2_d = (ct2$d) this.c.get(this.U);
        if (ct2_d == null) {
            od1Var.m(i2 - this.V);
            this.O = 0;
            return;
        }
        ct2$d.a(ct2_d);
        if (this.O == 1) {
            D(od1Var, 3);
            int i16 = (this.i.f()[2] & 6) >> 1;
            if (i16 == 0) {
                this.S = 1;
                int[] iArrQ = q(this.T, 1);
                this.T = iArrQ;
                iArrQ[0] = (i2 - this.V) - 3;
            } else {
                D(od1Var, 4);
                int i17 = (this.i.f()[3] & Command.INFO_MAX_PACKET_SIZE) + 1;
                this.S = i17;
                int[] iArrQ2 = q(this.T, i17);
                this.T = iArrQ2;
                if (i16 == 2) {
                    int i18 = (i2 - this.V) - 4;
                    int i19 = this.S;
                    Arrays.fill(iArrQ2, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = 4;
                    while (true) {
                        i8 = this.S;
                        int i23 = i8 - 1;
                        i4 = i13;
                        iArr = this.T;
                        if (i20 >= i23) {
                            break;
                        }
                        iArr[i20] = i4;
                        while (true) {
                            i9 = i22 + 1;
                            D(od1Var, i9);
                            int i24 = this.i.f()[i22] & Command.INFO_MAX_PACKET_SIZE;
                            int[] iArr2 = this.T;
                            i10 = iArr2[i20] + i24;
                            iArr2[i20] = i10;
                            if (i24 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                        i13 = i4;
                    }
                    iArr[i8 - 1] = ((i2 - this.V) - i22) - i21;
                    i5 = 1;
                } else {
                    i4 = 0;
                    if (i16 != 3) {
                        throw rp3.createForMalformedContainer("Unexpected lacing value: " + i16, null);
                    }
                    int i25 = 4;
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        int i28 = this.S;
                        int i29 = i28 - 1;
                        i12 = i12;
                        int[] iArr3 = this.T;
                        if (i26 >= i29) {
                            i5 = i14;
                            iArr3[i28 - 1] = ((i2 - this.V) - i25) - i27;
                            break;
                        }
                        iArr3[i26] = 0;
                        int i30 = i25 + 1;
                        D(od1Var, i30);
                        if (this.i.f()[i25] == 0) {
                            throw rp3.createForMalformedContainer("No valid varint length mask found", null);
                        }
                        int i31 = 0;
                        while (true) {
                            if (i31 >= i15) {
                                i6 = i14;
                                i7 = i15;
                                j = 0;
                                break;
                            }
                            int i32 = i14 << (7 - i31);
                            i7 = i15;
                            if ((this.i.f()[i25] & i32) != 0) {
                                i30 += i31;
                                D(od1Var, i30);
                                int i33 = i25 + 1;
                                j = this.i.f()[i25] & Command.INFO_MAX_PACKET_SIZE & (~i32);
                                int i34 = i33;
                                while (i34 < i30) {
                                    j = (j << i7) | ((long) (this.i.f()[i34] & Command.INFO_MAX_PACKET_SIZE));
                                    i34++;
                                    i14 = i14;
                                }
                                i6 = i14;
                                if (i26 <= 0) {
                                    break;
                                }
                                j -= (1 << ((i31 * 7) + 6)) - 1;
                                break;
                            }
                            i31++;
                            i15 = i7;
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            throw rp3.createForMalformedContainer("EBML lacing sample size out of range.", null);
                        }
                        int i35 = (int) j;
                        int[] iArr4 = this.T;
                        if (i26 != 0) {
                            i35 += iArr4[i26 - 1];
                        }
                        iArr4[i26] = i35;
                        i27 += i35;
                        i26++;
                        i25 = i30;
                        i12 = i12;
                        i15 = i7;
                        i14 = i6;
                    }
                }
                this.P = this.M + F((this.i.f()[i4] << 8) | (this.i.f()[i5] & Command.INFO_MAX_PACKET_SIZE));
                if (ct2_d.e != i5 || (i == 163 && (this.i.f()[i12] & 128) == 128)) {
                    i11 = 1;
                } else {
                    i11 = i4;
                }
                this.W = i11;
                this.O = i12;
                this.R = i4;
                i3 = 163;
            }
            i4 = 0;
            i5 = 1;
            this.P = this.M + F((this.i.f()[i4] << 8) | (this.i.f()[i5] & Command.INFO_MAX_PACKET_SIZE));
            if (ct2_d.e != i5) {
                i11 = 1;
            } else {
                i11 = 1;
            }
            this.W = i11;
            this.O = i12;
            this.R = i4;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i == i3) {
            while (true) {
                int i36 = this.R;
                if (i36 >= this.S) {
                    this.O = 0;
                    return;
                }
                int iJ = J(od1Var, ct2_d, this.T[i36], false);
                ct2$d ct2_d2 = ct2_d;
                o(ct2_d2, this.P + ((long) ((this.R * ct2_d.f) / 1000)), this.W, iJ, 0);
                this.R++;
                ct2_d = ct2_d2;
            }
        } else {
            while (true) {
                int i37 = this.R;
                if (i37 >= this.S) {
                    return;
                }
                int[] iArr5 = this.T;
                iArr5[i37] = J(od1Var, ct2_d, iArr5[i37], true);
                this.R++;
            }
        }
    }

    public final void o(ct2$d ct2_d, long j, int i, int i2, int i3) {
        int iJ;
        d45 d45Var = ct2_d.V;
        if (d45Var != null) {
            d45Var.c(ct2_d.a0, j, i, i2, i3, ct2_d.k);
        } else {
            if ("S_TEXT/UTF8".equals(ct2_d.c) || "S_TEXT/ASS".equals(ct2_d.c) || "S_TEXT/SSA".equals(ct2_d.c) || "S_TEXT/WEBVTT".equals(ct2_d.c)) {
                if (this.S > 1) {
                    nn2.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.Q;
                    if (j2 == -9223372036854775807L) {
                        nn2.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        G(ct2_d.c, j2, this.m.f());
                        for (int iG = this.m.g(); iG < this.m.j(); iG++) {
                            if (this.m.f()[iG] == 0) {
                                this.m.e0(iG);
                                break;
                            }
                        }
                        g25 g25Var = ct2_d.a0;
                        op3 op3Var = this.m;
                        g25Var.a(op3Var, op3Var.j());
                        iJ = i2 + this.m.j();
                    }
                }
                iJ = i2;
            } else {
                iJ = i2;
            }
            if ((i & 268435456) != 0) {
                int i4 = this.S;
                op3 op3Var2 = this.p;
                if (i4 > 1) {
                    op3Var2.b0(0);
                } else {
                    int iJ2 = op3Var2.j();
                    ct2_d.a0.c(this.p, iJ2, 2);
                    iJ += iJ2;
                }
            }
            ct2_d.a0.b(j, i, iJ, i3, ct2_d.k);
        }
        this.N = true;
    }

    public void p(int i) throws rp3 {
        int i2;
        SparseArray sparseArray;
        m();
        if (i == 160) {
            if (this.O != 2) {
                return;
            }
            ct2$d ct2_d = (ct2$d) this.c.get(this.U);
            ct2$d.a(ct2_d);
            if (this.Z > 0 && "A_OPUS".equals(ct2_d.c)) {
                this.p.c0(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.Z).array());
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.S; i4++) {
                i3 += this.T[i4];
            }
            int i5 = 0;
            while (i5 < this.S) {
                long j = this.P + ((long) ((ct2_d.f * i5) / 1000));
                int i6 = this.W;
                if (i5 == 0 && !this.Y) {
                    i6 |= 1;
                }
                int i7 = this.T[i5];
                int i8 = i3 - i7;
                o(ct2_d, j, i6, i7, i8);
                i5++;
                i3 = i8;
            }
            this.O = 0;
            return;
        }
        if (i == 174) {
            ct2$d ct2_d2 = (ct2$d) fw3.n(this.y);
            String str = ct2_d2.c;
            if (str == null) {
                throw rp3.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (z(str)) {
                ct2_d2.k(ct2_d2.d);
                ct2_d2.a0 = this.j0.q(ct2_d2.d, ct2_d2.e);
                this.c.put(ct2_d2.d, ct2_d2);
            }
            this.y = null;
            return;
        }
        if (i == 183) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.E == -9223372036854775807L || (i2 = this.F) == -1 || this.G == -1) {
                return;
            }
            List arrayList = (List) this.C.get(i2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.C.put(this.F, arrayList);
            }
            arrayList.add(new ct2$c$a(this.E, this.s + this.G, this.H, null));
            return;
        }
        if (i == 19899) {
            int i9 = this.A;
            if (i9 != -1) {
                long j2 = this.B;
                if (j2 != -1) {
                    if (i9 == 475249515) {
                        this.K = j2;
                        return;
                    }
                    return;
                }
            }
            throw rp3.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            l(i);
            ct2$d ct2_d3 = this.y;
            if (ct2_d3.i) {
                if (ct2_d3.k == null) {
                    throw rp3.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                ct2_d3.m = new w31(new w31$b(ev.a, "video/webm", this.y.k.b));
                return;
            }
            return;
        }
        if (i == 28032) {
            l(i);
            ct2$d ct2_d4 = this.y;
            if (ct2_d4.i && ct2_d4.j != null) {
                throw rp3.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.t == -9223372036854775807L) {
                this.t = 1000000L;
            }
            long j3 = this.u;
            if (j3 != -9223372036854775807L) {
                this.v = F(j3);
                return;
            }
            return;
        }
        if (i != 374648427) {
            if (i == 475249515 && !this.z) {
                int i10 = 0;
                while (true) {
                    if (i10 < this.C.size()) {
                        if (!((List) this.C.valueAt(i10)).isEmpty()) {
                            if (this.v != -9223372036854775807L) {
                                int i11 = 0;
                                while (true) {
                                    int size = this.C.size();
                                    sparseArray = this.C;
                                    if (i11 >= size) {
                                        break;
                                    }
                                    Collections.sort((List) sparseArray.valueAt(i11));
                                    i11++;
                                }
                                this.j0.j(new ct2$c(sparseArray, this.v, this.I, this.s, this.r));
                                break;
                            }
                            break;
                        }
                        i10++;
                    }
                    this.j0.j(new xd4$b(this.v));
                    break;
                }
                this.z = true;
                this.D = false;
                for (int i12 = 0; i12 < this.c.size(); i12++) {
                    ct2$d ct2_d5 = (ct2$d) this.c.valueAt(i12);
                    ct2$d.b(ct2_d5, this.C, this.v, this.s, this.r);
                    if (!ct2_d5.W) {
                        ct2$d.a(ct2_d5);
                        ct2_d5.a0.g((zr1) fw3.n(ct2_d5.b0));
                    }
                }
                B();
                return;
            }
            return;
        }
        if (this.c.size() == 0) {
            throw rp3.createForMalformedContainer("No valid tracks were found", null);
        }
        boolean z = !this.d || this.K == -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        for (int i17 = 0; i17 < this.c.size(); i17++) {
            ct2$d ct2_d6 = (ct2$d) this.c.valueAt(i17);
            int i18 = ct2_d6.e;
            if (i18 == 2) {
                if (ct2_d6.Y) {
                    i13 = ct2_d6.d;
                }
                if (i14 == -1) {
                    i14 = ct2_d6.d;
                }
            } else if (i18 == 1) {
                if (ct2_d6.Y) {
                    i15 = ct2_d6.d;
                }
                if (i16 == -1) {
                    i16 = ct2_d6.d;
                }
            }
            if (z) {
                ct2$d.a(ct2_d6);
                if (!ct2_d6.W) {
                    ct2_d6.a0.g((zr1) fw3.n(ct2_d6.b0));
                }
            }
        }
        if (i13 != -1) {
            this.I = i13;
        } else if (i14 != -1) {
            this.I = i14;
        } else if (i15 != -1) {
            this.I = i15;
        } else if (i16 != -1) {
            this.I = i16;
        } else {
            this.I = this.c.size() > 0 ? ((ct2$d) this.c.valueAt(0)).d : -1;
        }
        if (z) {
            B();
        }
    }

    public final int r() {
        int i = this.b0;
        E();
        return i;
    }

    public void s(int i, double d) throws rp3 {
        if (i == 181) {
            u(i).S = (int) d;
            return;
        }
        if (i == 17545) {
            this.u = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                u(i).F = (float) d;
                break;
            case 21970:
                u(i).G = (float) d;
                break;
            case 21971:
                u(i).H = (float) d;
                break;
            case 21972:
                u(i).I = (float) d;
                break;
            case 21973:
                u(i).J = (float) d;
                break;
            case 21974:
                u(i).K = (float) d;
                break;
            case 21975:
                u(i).L = (float) d;
                break;
            case 21976:
                u(i).M = (float) d;
                break;
            case 21977:
                u(i).N = (float) d;
                break;
            case 21978:
                u(i).O = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        u(i).u = (float) d;
                        break;
                    case 30324:
                        u(i).v = (float) d;
                        break;
                    case 30325:
                        u(i).w = (float) d;
                        break;
                }
                break;
        }
    }

    public ct2$d u(int i) throws rp3 {
        l(i);
        return this.y;
    }

    public int v(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case BuildConfig.Build_ID /* 238 */:
            case 240:
            case 241:
            case 247:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    public void w(ct2$d ct2_d, od1 od1Var, int i) {
        if (ct2$d.c(ct2_d) != 1685485123 && ct2$d.c(ct2_d) != 1685480259) {
            od1Var.m(i);
            return;
        }
        byte[] bArr = new byte[i];
        ct2_d.P = bArr;
        od1Var.readFully(bArr, 0, i);
    }

    public void x(ct2$d ct2_d, int i, od1 od1Var, int i2) {
        if (i != 4 || !"V_VP9".equals(ct2_d.c)) {
            od1Var.m(i2);
        } else {
            this.p.b0(i2);
            od1Var.readFully(this.p.f(), 0, i2);
        }
    }

    public void y(int i, long j) throws rp3 {
        if (i == 240) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.H == -1) {
                this.H = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.G == -1) {
                this.G = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw rp3.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw rp3.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    u(i).e = 2;
                    return;
                }
                if (i2 == 2) {
                    u(i).e = 1;
                    return;
                }
                if (i2 == 17) {
                    u(i).e = 3;
                    return;
                } else if (i2 != 33) {
                    u(i).e = -1;
                    return;
                } else {
                    u(i).e = 5;
                    return;
                }
            case 136:
                u(i).Y = j == 1;
                return;
            case 155:
                this.Q = F(j);
                return;
            case 159:
                u(i).Q = (int) j;
                return;
            case 176:
                u(i).n = (int) j;
                return;
            case 179:
                if (this.z) {
                    return;
                }
                k(i);
                this.E = F(j);
                return;
            case 186:
                u(i).o = (int) j;
                return;
            case 215:
                u(i).d = (int) j;
                return;
            case 231:
                this.M = F(j);
                return;
            case BuildConfig.Build_ID /* 238 */:
                this.X = (int) j;
                return;
            case 247:
                if (this.z) {
                    return;
                }
                k(i);
                this.F = (int) j;
                return;
            case 251:
                this.Y = true;
                return;
            case 16871:
                ct2$d.d(u(i), (int) j);
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw rp3.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw rp3.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw rp3.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw rp3.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw rp3.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                this.B = j + this.s;
                return;
            case 21432:
                int i3 = (int) j;
                l(i);
                if (i3 == 0) {
                    this.y.y = 0;
                    return;
                }
                if (i3 == 1) {
                    this.y.y = 2;
                    return;
                } else if (i3 == 3) {
                    this.y.y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.y.y = 3;
                    return;
                }
            case 21680:
                u(i).q = (int) j;
                return;
            case 21682:
                u(i).s = (int) j;
                return;
            case 21690:
                u(i).r = (int) j;
                return;
            case 21930:
                u(i).X = j == 1;
                return;
            case 21938:
                l(i);
                ct2$d ct2_d = this.y;
                ct2_d.z = true;
                ct2_d.p = (int) j;
                return;
            case 21998:
                u(i).g = (int) j;
                return;
            case 22186:
                u(i).T = j;
                return;
            case 22203:
                u(i).U = j;
                return;
            case 25188:
                u(i).R = (int) j;
                return;
            case 30114:
                this.Z = j;
                return;
            case 30321:
                l(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    this.y.t = 0;
                    return;
                }
                if (i4 == 1) {
                    this.y.t = 1;
                    return;
                } else if (i4 == 2) {
                    this.y.t = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.y.t = 3;
                    return;
                }
            case 2352003:
                u(i).f = (int) j;
                return;
            case 2807729:
                this.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        l(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            this.y.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.y.C = 1;
                            return;
                        }
                    case 21946:
                        l(i);
                        int iK = rf0.k((int) j);
                        if (iK != -1) {
                            this.y.B = iK;
                            return;
                        }
                        return;
                    case 21947:
                        l(i);
                        this.y.z = true;
                        int iJ = rf0.j((int) j);
                        if (iJ != -1) {
                            this.y.A = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        u(i).D = (int) j;
                        return;
                    case 21949:
                        u(i).E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // defpackage.nd1
    public final void release() {
    }

    public ct2(eq4$a eq4_a, int i) {
        this(new it0(), i, eq4_a);
    }
}
