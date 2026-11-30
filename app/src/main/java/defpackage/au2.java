package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.exoplayer.b;
import androidx.media3.exoplayer.g;
import androidx.media3.exoplayer.p$a;
import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.iflytek.sparkchain.utils.DataUtil;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class au2 extends qt2 implements o95$b {
    public static final int[] H1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean I1;
    public static boolean J1;
    public int A1;
    public au2$f B1;
    public l95 C1;
    public long D1;
    public long E1;
    public boolean F1;
    public int G1;
    public final Context N0;
    public final boolean O0;
    public final fa5$a P0;
    public final int Q0;
    public final boolean R0;
    public final o95 S0;
    public final o95$a T0;
    public final wk U0;
    public final long V0;
    public final p95 W0;
    public final PriorityQueue X0;
    public final boolean Y0;
    public au2$e Z0;
    public boolean a1;
    public boolean b1;
    public ga5 c1;
    public boolean d1;
    public int e1;
    public List f1;
    public Surface g1;
    public ot3 h1;
    public yi4 i1;
    public boolean j1;
    public int k1;
    public int l1;
    public long m1;
    public int n1;
    public int o1;
    public int p1;
    public ud4 q1;
    public long r1;
    public boolean s1;
    public long t1;
    public int u1;
    public long v1;
    public ha5 w1;
    public ha5 x1;
    public int y1;
    public boolean z1;

    public au2(au2$d au2_d) {
        super(au2$d.a(au2_d).getApplicationContext(), 2, au2$d.b(au2_d), au2$d.f(au2_d), au2$d.g(au2_d), au2$d.h(au2_d));
        Context applicationContext = au2$d.a(au2_d).getApplicationContext();
        this.N0 = applicationContext;
        this.Q0 = au2$d.i(au2_d);
        this.c1 = au2$d.j(au2_d);
        this.P0 = new fa5$a(au2$d.k(au2_d), au2$d.l(au2_d));
        this.O0 = this.c1 == null;
        this.S0 = new o95(applicationContext, this, au2$d.m(au2_d));
        this.T0 = new o95$a();
        this.R0 = B2();
        this.i1 = yi4.c;
        this.k1 = 1;
        this.l1 = 0;
        this.w1 = ha5.e;
        this.A1 = 0;
        this.x1 = null;
        this.y1 = -1000;
        this.D1 = -9223372036854775807L;
        this.E1 = -9223372036854775807L;
        this.U0 = au2$d.c(au2_d) ? new wk() : null;
        this.X0 = new PriorityQueue();
        if (au2$d.d(au2_d) != -9223372036854775807L) {
            this.V0 = -au2$d.d(au2_d);
            this.W0 = new p95(1.0f);
        } else {
            this.V0 = -9223372036854775807L;
            this.W0 = null;
        }
        this.Y0 = au2$d.e(au2_d);
        this.q1 = null;
    }

    public static boolean B2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    public static boolean D2() {
        String str = Build.MODEL;
        str.getClass();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    public static int F2(nt2 nt2Var, zr1 zr1Var) {
        int i = zr1Var.v;
        int i2 = zr1Var.w;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) fw3.n(zr1Var.o);
        if ("video/dolby-vision".equals(str)) {
            Pair pairT = zc0.t(zr1Var);
            if (pairT == null) {
                str = "video/hevc";
            } else {
                int iIntValue = ((Integer) pairT.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = "video/avc";
                } else if (iIntValue == 1024) {
                    str = "video/av01";
                } else {
                    str = "video/hevc";
                }
            }
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return K2(i * i2, 2);
            case "video/hevc":
                return Math.max(2097152, K2(i * i2, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && nt2Var.g)))) {
                    return -1;
                }
                return K2(f85.j(i, 16) * f85.j(i2, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return K2(i * i2, 4);
            default:
                return -1;
        }
    }

    public static Point G2(nt2 nt2Var, zr1 zr1Var) {
        int i = zr1Var.w;
        int i2 = zr1Var.v;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : H1) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            int i6 = z ? i5 : i4;
            if (!z) {
                i4 = i5;
            }
            Point pointC = nt2Var.c(i6, i4);
            float f2 = zr1Var.z;
            if (pointC != null && nt2Var.w(pointC.x, pointC.y, f2)) {
                return pointC;
            }
        }
        return null;
    }

    public static List I2(Context context, tt2 tt2Var, zr1 zr1Var, boolean z, boolean z2) {
        String str = zr1Var.o;
        if (str == null) {
            return p.of();
        }
        if ("video/dolby-vision".equals(str) && !au2$c.a(context)) {
            List listH = yt2.h(tt2Var, zr1Var, z, z2);
            if (!listH.isEmpty()) {
                return listH;
            }
        }
        return yt2.m(tt2Var, zr1Var, z, z2);
    }

    public static int J2(nt2 nt2Var, zr1 zr1Var) {
        if (zr1Var.p == -1) {
            return F2(nt2Var, zr1Var);
        }
        int size = zr1Var.r.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) zr1Var.r.get(i)).length;
        }
        return zr1Var.p + length;
    }

    public static int K2(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    public static void h3(jt2 jt2Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        jt2Var.c(bundle);
    }

    public static /* synthetic */ p$a o2(au2 au2Var) {
        return au2Var.i1();
    }

    public static /* synthetic */ Surface p2(au2 au2Var) {
        return au2Var.g1;
    }

    public static /* synthetic */ void q2(au2 au2Var) {
        au2Var.a3();
    }

    public static /* synthetic */ void r2(au2 au2Var, jt2 jt2Var, int i, long j, long j2) {
        au2Var.f3(jt2Var, i, j, j2);
    }

    public static /* synthetic */ jt2 s2(au2 au2Var) {
        return au2Var.R0();
    }

    public static /* synthetic */ void t2(au2 au2Var) {
        au2Var.c3();
    }

    public static int t3(Context context, tt2 tt2Var, zr1 zr1Var) {
        boolean z;
        int i = 0;
        if (!vz2.o(zr1Var.o)) {
            return q.t(0);
        }
        boolean z2 = zr1Var.s != null;
        List listI2 = I2(context, tt2Var, zr1Var, z2, false);
        if (z2 && listI2.isEmpty()) {
            listI2 = I2(context, tt2Var, zr1Var, false, false);
        }
        if (listI2.isEmpty()) {
            return q.t(1);
        }
        if (!qt2.i2(zr1Var)) {
            return q.t(2);
        }
        nt2 nt2Var = (nt2) listI2.get(0);
        boolean zQ = nt2Var.q(context, zr1Var);
        if (!zQ) {
            int i2 = 1;
            while (true) {
                if (i2 >= listI2.size()) {
                    z = true;
                    break;
                }
                nt2 nt2Var2 = (nt2) listI2.get(i2);
                if (nt2Var2.q(context, zr1Var)) {
                    z = false;
                    zQ = true;
                    nt2Var = nt2Var2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = zQ ? 4 : 3;
        int i4 = nt2Var.t(zr1Var) ? 16 : 8;
        int i5 = nt2Var.h ? 64 : 0;
        int i6 = z ? 128 : 0;
        if ("video/dolby-vision".equals(zr1Var.o) && !au2$c.a(context)) {
            i6 = 256;
        }
        if (zQ) {
            List listI3 = I2(context, tt2Var, zr1Var, z2, true);
            if (!listI3.isEmpty()) {
                nt2 nt2Var3 = (nt2) yt2.n(context, listI3, zr1Var).get(0);
                if (nt2Var3.q(context, zr1Var) && nt2Var3.t(zr1Var)) {
                    i = 32;
                }
            }
        }
        return q.p(i3, i4, i, i5, i6);
    }

    public static /* synthetic */ void u2(au2 au2Var, g gVar) {
        au2Var.X1(gVar);
    }

    private void u3() {
        jt2 jt2VarR0 = R0();
        if (jt2VarR0 != null && Build$VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.y1));
            jt2VarR0.c(bundle);
        }
    }

    public static boolean v2() {
        int i = Build$VERSION.SDK_INT;
        if (i >= 30) {
            return i == 30 && Build.MODEL.startsWith("MiTV");
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.p
    public boolean A(long j) {
        if (Z0() == -9223372036854775807L || j < this.r1) {
            return false;
        }
        long jC1 = c1();
        return jC1 == -9223372036854775807L || j > jC1;
    }

    @Override // defpackage.qt2
    public void A1(String str) {
        this.P0.m(str);
    }

    public void A2(jt2 jt2Var) {
        jt2Var.f();
    }

    @Override // defpackage.qt2
    public mp0 B1(bs1 bs1Var) throws g {
        mp0 mp0VarB1 = super.B1(bs1Var);
        this.P0.q((zr1) fw3.n(bs1Var.b), mp0VarB1);
        p95 p95Var = this.W0;
        if (p95Var != null) {
            p95Var.d();
        }
        return mp0VarB1;
    }

    @Override // defpackage.o95$b
    public boolean C(long j, long j2, long j3, boolean z, boolean z2) {
        if (this.c1 != null && this.O0) {
            j2 -= E2();
        }
        return m3(j, j3, z) && Q2(j2, z2);
    }

    @Override // defpackage.qt2
    public void C1(zr1 zr1Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        jt2 jt2VarR0 = R0();
        if (jt2VarR0 != null) {
            jt2VarR0.h(this.k1);
        }
        if (this.z1) {
            i = zr1Var.v;
            integer = zr1Var.w;
        } else {
            fw3.n(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = zr1Var.B;
        int i2 = zr1Var.A;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.w1 = new ha5(i, integer, f);
        ga5 ga5Var = this.c1;
        if (ga5Var == null || !this.F1) {
            this.S0.n(zr1Var.z);
        } else {
            w2(ga5Var, 1, zr1Var.b().D0(i).h0(integer).u0(f).P(), this.e1);
            this.e1 = 2;
        }
        this.F1 = false;
    }

    public void C2(jt2 jt2Var, int i, long j) {
        z15.a("dropVideoBuffer");
        jt2Var.q(i, false);
        z15.b();
        v3(0, 1);
    }

    @Override // defpackage.qt2
    public mt2 E0(Throwable th, nt2 nt2Var) {
        return new zt2(th, nt2Var, this.g1);
    }

    @Override // defpackage.qt2
    public void E1(long j) {
        super.E1(j);
        if (this.z1) {
            return;
        }
        this.p1--;
    }

    public long E2() {
        return -this.D1;
    }

    @Override // defpackage.qt2
    public void F1() {
        super.F1();
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.j();
            if (this.D1 == -9223372036854775807L) {
                this.D1 = f1();
            }
            this.c1.i(E2());
        } else {
            this.S0.j(2);
        }
        this.F1 = true;
        Y2();
    }

    @Override // defpackage.qt2
    public void G1(ip0 ip0Var) {
        ByteBuffer byteBuffer;
        if (this.U0 != null && ((nt2) fw3.n(T0())).b.equals("video/av01") && ip0Var.k() && (byteBuffer = ip0Var.d) != null) {
            this.U0.c(byteBuffer);
        }
        this.G1 = 0;
        int iS0 = S0(ip0Var);
        if ((Build$VERSION.SDK_INT < 34 || (iS0 & 32) == 0) && !this.z1) {
            this.p1++;
        }
    }

    public au2$e H2(nt2 nt2Var, zr1 zr1Var, zr1[] zr1VarArr) {
        int iF2;
        int iMax = zr1Var.v;
        int iMax2 = zr1Var.w;
        int iJ2 = J2(nt2Var, zr1Var);
        if (zr1VarArr.length == 1) {
            if (iJ2 != -1 && (iF2 = F2(nt2Var, zr1Var)) != -1) {
                iJ2 = Math.min((int) (iJ2 * 1.5f), iF2);
            }
            return new au2$e(iMax, iMax2, iJ2);
        }
        int length = zr1VarArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            zr1 zr1VarP = zr1VarArr[i];
            if (zr1Var.E != null && zr1VarP.E == null) {
                zr1VarP = zr1VarP.b().V(zr1Var.E).P();
            }
            if (nt2Var.e(zr1Var, zr1VarP).d != 0) {
                int i2 = zr1VarP.v;
                z |= i2 == -1 || zr1VarP.w == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, zr1VarP.w);
                iJ2 = Math.max(iJ2, J2(nt2Var, zr1VarP));
            }
        }
        if (z) {
            nn2.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointG2 = G2(nt2Var, zr1Var);
            if (pointG2 != null) {
                iMax = Math.max(iMax, pointG2.x);
                iMax2 = Math.max(iMax2, pointG2.y);
                iJ2 = Math.max(iJ2, F2(nt2Var, zr1Var.b().D0(iMax).h0(iMax2).P()));
                nn2.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new au2$e(iMax, iMax2, iJ2);
    }

    @Override // defpackage.qt2
    public boolean I1(long j, long j2, jt2 jt2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zr1 zr1Var) {
        fw3.n(jt2Var);
        long jE1 = j3 - e1();
        w3(j3);
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            if (!z || z2) {
                return ga5Var.q(j3, new au2$b(this, jt2Var, i, jE1));
            }
            s3(jt2Var, i, jE1);
            return true;
        }
        int iC = this.S0.c(j3, j, j2, f1(), z, z2, this.T0);
        p95 p95Var = this.W0;
        if (p95Var != null && iC != 5 && iC != 4) {
            p95Var.b(j3, this.T0.f());
        }
        if (iC == 0) {
            long jNanoTime = U().nanoTime();
            Z2(jE1, jNanoTime, zr1Var);
            f3(jt2Var, i, jE1, jNanoTime);
            y3(this.T0.f());
            return true;
        }
        if (iC == 1) {
            d3((jt2) fw3.n(jt2Var), i, jE1, zr1Var);
            return true;
        }
        if (iC == 2) {
            C2(jt2Var, i, jE1);
            y3(this.T0.f());
            return true;
        }
        if (iC == 3) {
            s3(jt2Var, i, jE1);
            y3(this.T0.f());
            return true;
        }
        if (iC == 4 || iC == 5) {
            return false;
        }
        uk5.a(String.valueOf(iC));
        return false;
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.p
    public void L(float f, float f2) throws g {
        super.L(f, f2);
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.setPlaybackSpeed(f);
        } else {
            this.S0.p(f);
        }
        p95 p95Var = this.W0;
        if (p95Var != null) {
            p95Var.e(f);
        }
    }

    public MediaFormat L2(zr1 zr1Var, String str, au2$e au2_e, float f, boolean z, int i) {
        Pair pairT;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", zr1Var.v);
        mediaFormat.setInteger("height", zr1Var.w);
        du2.e(mediaFormat, zr1Var.r);
        du2.c(mediaFormat, "frame-rate", zr1Var.z);
        du2.d(mediaFormat, "rotation-degrees", zr1Var.A);
        du2.b(mediaFormat, zr1Var.E);
        if ("video/dolby-vision".equals(zr1Var.o) && (pairT = zc0.t(zr1Var)) != null) {
            du2.d(mediaFormat, "profile", ((Integer) pairT.first).intValue());
        }
        mediaFormat.setInteger("max-width", au2_e.a);
        mediaFormat.setInteger("max-height", au2_e.b);
        du2.d(mediaFormat, "max-input-size", au2_e.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        if (Build$VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.y1));
        }
        v0(mediaFormat);
        return mediaFormat;
    }

    @Override // defpackage.o95$b
    public boolean M(long j, long j2, boolean z) {
        return n3(j, j2, z);
    }

    public final Surface M2(nt2 nt2Var) {
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            return ga5Var.p();
        }
        Surface surface = this.g1;
        if (surface != null) {
            return surface;
        }
        if (q3(nt2Var)) {
            return null;
        }
        fw3.s(r3(nt2Var));
        ot3 ot3Var = this.h1;
        if (ot3Var != null && ot3Var.a != nt2Var.g) {
            e3();
        }
        ot3 ot3Var2 = this.h1;
        if (ot3Var2 != null) {
            return ot3Var2;
        }
        ot3 ot3VarC = ot3.c(this.N0, nt2Var.g);
        this.h1 = ot3VarC;
        return ot3VarC;
    }

    @Override // defpackage.qt2
    public void N1() {
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.j();
        }
    }

    public final boolean N2(nt2 nt2Var) {
        if (this.c1 != null) {
            return true;
        }
        Surface surface = this.g1;
        return (surface != null && surface.isValid()) || q3(nt2Var) || r3(nt2Var);
    }

    public final boolean O2(ip0 ip0Var) {
        return ip0Var.f < Y();
    }

    @Override // defpackage.qt2
    public void P1() {
        super.P1();
        this.X0.clear();
        this.p1 = 0;
        this.G1 = 0;
        this.s1 = false;
        wk wkVar = this.U0;
        if (wkVar != null) {
            wkVar.d();
        }
    }

    public final boolean P2(ip0 ip0Var) {
        if (j() || ip0Var.l() || this.E1 == -9223372036854775807L) {
            return true;
        }
        return this.E1 - (ip0Var.f - e1()) <= 100000;
    }

    public boolean Q2(long j, boolean z) throws g {
        int iS0 = s0(j);
        if (iS0 == 0) {
            return false;
        }
        this.r1 = j;
        fp0 fp0Var = this.C0;
        if (z) {
            int i = fp0Var.d + iS0;
            fp0Var.d = i;
            fp0Var.f += this.p1;
            fp0Var.d = i + this.X0.size();
        } else {
            fp0Var.j++;
            v3(iS0 + this.X0.size(), this.p1);
        }
        O0();
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.w(false);
        }
        return true;
    }

    public final void R2() {
        if (this.n1 > 0) {
            long jD = U().d();
            this.P0.o(this.n1, jD - this.m1);
            this.n1 = 0;
            this.m1 = jD;
        }
    }

    @Override // defpackage.qt2
    public int S0(ip0 ip0Var) {
        ud4 ud4Var;
        if (Build$VERSION.SDK_INT >= 34) {
            return ((this.Y0 || (((ud4Var = this.q1) != null && ud4Var.h) || this.z1)) && O2(ip0Var) && !P2(ip0Var)) ? 32 : 0;
        }
        return 0;
    }

    public final void S2() {
        if (!this.S0.g() || this.g1 == null) {
            return;
        }
        a3();
    }

    public final void T2() {
        int i = this.u1;
        if (i != 0) {
            this.P0.s(this.t1, i);
            this.t1 = 0L;
            this.u1 = 0;
        }
    }

    public final void U2(ha5 ha5Var) {
        if (ha5Var.equals(ha5.e) || ha5Var.equals(this.x1)) {
            return;
        }
        this.x1 = ha5Var;
        this.P0.v(ha5Var);
    }

    @Override // defpackage.qt2
    public float V0(float f, zr1 zr1Var, zr1[] zr1VarArr) {
        nt2 nt2VarT0;
        float fMax = -1.0f;
        for (zr1 zr1Var2 : zr1VarArr) {
            float f2 = zr1Var2.z;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.q1 == null || (nt2VarT0 = T0()) == null) {
            return f3;
        }
        float fH = nt2VarT0.h(zr1Var.v, zr1Var.w);
        return f3 != -1.0f ? Math.max(f3, fH) : fH;
    }

    public final void V2() {
        Surface surface = this.g1;
        if (surface == null || !this.j1) {
            return;
        }
        this.P0.r(surface);
    }

    public final void W2() {
        ha5 ha5Var = this.x1;
        if (ha5Var != null) {
            this.P0.v(ha5Var);
        }
    }

    @Override // defpackage.qt2
    public List X0(tt2 tt2Var, zr1 zr1Var, boolean z) {
        Context context = this.N0;
        return yt2.n(context, I2(context, tt2Var, zr1Var, z, this.z1), zr1Var);
    }

    public final void X2(MediaFormat mediaFormat) {
        if (this.c1 == null || f85.F0(this.N0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    public final void Y2() {
        jt2 jt2VarR0;
        if (this.z1 && (jt2VarR0 = R0()) != null) {
            this.B1 = new au2$f(this, jt2VarR0);
            if (Build$VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                jt2VarR0.c(bundle);
            }
        }
    }

    public final void Z2(long j, long j2, zr1 zr1Var) {
        l95 l95Var = this.C1;
        if (l95Var != null) {
            l95Var.h(j, j2, zr1Var, W0());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    @Override // defpackage.qt2
    public boolean a2(ip0 ip0Var) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (P2(ip0Var)) {
            return false;
        }
        boolean zO2 = O2(ip0Var);
        p95 p95Var = this.W0;
        if (p95Var != null) {
            long jC = p95Var.c(ip0Var.f);
            if (jC == -9223372036854775807L || jC >= this.V0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!zO2 && !z) || ip0Var.h()) {
            return false;
        }
        if (!ip0Var.m()) {
            if (this.U0 != null && ((nt2) fw3.n(T0())).b.equals("video/av01") && (byteBuffer = ip0Var.d) != null) {
                boolean z3 = zO2 || this.G1 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iE = this.U0.e(byteBufferAsReadOnlyBuffer, z3);
                if (iE == 0) {
                    ip0Var.f();
                } else if (iE != byteBufferAsReadOnlyBuffer.limit() && ((au2$e) fw3.n(this.Z0)).c + iE < byteBufferAsReadOnlyBuffer.capacity() && !ip0Var.w()) {
                    ((ByteBuffer) fw3.n(ip0Var.d)).position(iE);
                }
            }
            if (z2) {
                if (zO2) {
                    this.C0.d++;
                    return z2;
                }
                this.X0.add(Long.valueOf(ip0Var.f));
                this.G1++;
            }
            return z2;
        }
        ip0Var.f();
        z2 = true;
        if (z2) {
            if (zO2) {
                this.C0.d++;
                return z2;
            }
            this.X0.add(Long.valueOf(ip0Var.f));
            this.G1++;
        }
        return z2;
    }

    public final void a3() {
        this.P0.r(this.g1);
        this.j1 = true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    @Override // defpackage.qt2
    public final boolean b2() {
        boolean z;
        zr1 zr1VarU0 = U0();
        long j = this.E1;
        if (j != -9223372036854775807L) {
            if (h1() + j + 1 > Long.MAX_VALUE - (e1() + this.E1)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        ud4 ud4Var = this.q1;
        if (ud4Var == null) {
            return super.b2();
        }
        return !ud4Var.f || this.s1 || this.z1 || (zr1VarU0 != null && zr1VarU0.q > 0) || z || a1() != -9223372036854775807L;
    }

    public void b3(long j) {
        n2(j);
        U2(this.w1);
        this.C0.e++;
        S2();
        E1(j);
    }

    @Override // defpackage.qt2
    public boolean c2(nt2 nt2Var) {
        return N2(nt2Var);
    }

    public final void c3() {
        W1();
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.p
    public boolean d() {
        if (!super.d()) {
            return false;
        }
        ga5 ga5Var = this.c1;
        return ga5Var == null || ga5Var.d();
    }

    @Override // defpackage.qt2
    public jt2$a d1(nt2 nt2Var, zr1 zr1Var, MediaCrypto mediaCrypto, float f) {
        String str = nt2Var.c;
        au2$e au2_eH2 = H2(nt2Var, zr1Var, b0());
        this.Z0 = au2_eH2;
        MediaFormat mediaFormatL2 = L2(zr1Var, str, au2_eH2, f, this.R0, this.z1 ? this.A1 : 0);
        Surface surfaceM2 = M2(nt2Var);
        X2(mediaFormatL2);
        return jt2$a.b(nt2Var, mediaFormatL2, zr1Var, surfaceM2, mediaCrypto);
    }

    public final void d3(jt2 jt2Var, int i, long j, zr1 zr1Var) {
        au2 au2Var;
        long jG = this.T0.g();
        long jF = this.T0.f();
        if (p3() && jG == this.v1) {
            s3(jt2Var, i, j);
            au2Var = this;
        } else {
            au2Var = this;
            au2Var.Z2(j, jG, zr1Var);
            au2Var.g3(jt2Var, i, j, jG);
            jG = jG;
        }
        au2Var.y3(jF);
        au2Var.v1 = jG;
    }

    @Override // defpackage.qt2
    public final boolean e2() {
        nt2 nt2VarT0 = T0();
        if (this.c1 == null || nt2VarT0 == null || !(nt2VarT0.a.equals("c2.mtk.avc.decoder") || nt2VarT0.a.equals("c2.mtk.hevc.decoder"))) {
            return super.e2();
        }
        return true;
    }

    public final void e3() {
        ot3 ot3Var = this.h1;
        if (ot3Var != null) {
            ot3Var.release();
            this.h1 = null;
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void f0() {
        this.x1 = null;
        this.E1 = -9223372036854775807L;
        Y2();
        this.j1 = false;
        this.B1 = null;
        this.s1 = true;
        try {
            super.f0();
        } finally {
            this.P0.n(this.C0);
            this.P0.v(ha5.e);
        }
    }

    public final void f3(jt2 jt2Var, int i, long j, long j2) {
        g3(jt2Var, i, j, j2);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.p
    public void g(long j, long j2) throws g {
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            try {
                ga5Var.g(j, j2);
            } catch (ga5$c e) {
                throw S(e, e.format, wt3.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
            }
        }
        super.g(j, j2);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void g0(boolean z, boolean z2) {
        super.g0(z, z2);
        boolean z3 = V().b;
        fw3.s((z3 && this.A1 == 0) ? false : true);
        if (this.z1 != z3) {
            this.z1 = z3;
            M1();
        }
        this.P0.p(this.C0);
        if (!this.d1) {
            if (this.f1 != null && this.c1 == null) {
                du3 du3VarZ2 = z2(this.N0, this.S0);
                du3VarZ2.S(1);
                this.c1 = du3VarZ2.F(0);
            }
            this.d1 = true;
        }
        if (this.c1 == null) {
            this.S0.m(U());
            this.S0.j(!z2 ? 1 : 0);
        } else {
            y2();
            this.e1 = !z2 ? 1 : 0;
            L0();
        }
    }

    public void g3(jt2 jt2Var, int i, long j, long j2) {
        z15.a("releaseOutputBuffer");
        jt2Var.n(i, j2);
        z15.b();
        this.C0.e++;
        this.o1 = 0;
        if (this.c1 == null) {
            U2(this.w1);
            S2();
        }
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.a
    public void h0() {
        super.h0();
    }

    @Override // defpackage.qt2
    public int h2(tt2 tt2Var, zr1 zr1Var) {
        return t3(this.N0, tt2Var, zr1Var);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) throws g {
        ga5 ga5Var = this.c1;
        if (ga5Var != null && !z) {
            ga5Var.w(true);
        }
        if (z2) {
            this.r1 = j;
        }
        super.i0(j, z, z2);
        if (this.c1 == null) {
            this.S0.k();
        }
        p95 p95Var = this.W0;
        if (p95Var != null) {
            p95Var.d();
        }
        if (z) {
            ga5 ga5Var2 = this.c1;
            if (ga5Var2 != null) {
                ga5Var2.x(false);
            } else {
                this.S0.e(false);
            }
        }
        Y2();
        this.o1 = 0;
    }

    public final void i3(Object obj) throws g {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.g1 == surface) {
            if (surface != null) {
                W2();
                V2();
                return;
            }
            return;
        }
        this.g1 = surface;
        if (this.c1 == null) {
            this.S0.o(surface);
        }
        this.j1 = false;
        int state = getState();
        jt2 jt2VarR0 = R0();
        if (jt2VarR0 != null && this.c1 == null) {
            nt2 nt2Var = (nt2) fw3.n(T0());
            if (!N2(nt2Var) || this.a1) {
                M1();
                u1();
            } else {
                j3(jt2VarR0, M2(nt2Var));
            }
        }
        if (surface != null) {
            W2();
        } else {
            this.x1 = null;
            ga5 ga5Var = this.c1;
            if (ga5Var != null) {
                ga5Var.u();
            }
        }
        if (state == 2) {
            ga5 ga5Var2 = this.c1;
            if (ga5Var2 != null) {
                ga5Var2.x(true);
            } else {
                this.S0.e(true);
            }
        }
        Y2();
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        boolean zT1 = t1();
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            return ga5Var.l(zT1);
        }
        if (zT1 && (R0() == null || this.z1)) {
            return true;
        }
        return this.S0.d(zT1);
    }

    @Override // androidx.media3.exoplayer.a
    public void j0() {
        super.j0();
        ga5 ga5Var = this.c1;
        if (ga5Var == null || !this.O0) {
            return;
        }
        ga5Var.release();
    }

    @Override // defpackage.qt2
    public void j1(ip0 ip0Var) {
        if (this.b1) {
            ByteBuffer byteBuffer = (ByteBuffer) fw3.n(ip0Var.g);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        h3((jt2) fw3.n(R0()), bArr);
                    }
                }
            }
        }
    }

    public final void j3(jt2 jt2Var, Surface surface) {
        if (surface != null) {
            k3(jt2Var, surface);
        } else if (Build$VERSION.SDK_INT >= 35) {
            A2(jt2Var);
        } else {
            mq5.a();
        }
    }

    public void k3(jt2 jt2Var, Surface surface) {
        jt2Var.j(surface);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void l0() {
        try {
            super.l0();
        } finally {
            this.d1 = false;
            this.D1 = -9223372036854775807L;
            e3();
        }
    }

    public void l3(List list) {
        if (list.equals(n95.a)) {
            ga5 ga5Var = this.c1;
            if (ga5Var == null || !ga5Var.A()) {
                return;
            }
            this.c1.n();
            return;
        }
        this.f1 = list;
        ga5 ga5Var2 = this.c1;
        if (ga5Var2 != null) {
            ga5Var2.k(list);
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void m0() {
        super.m0();
        this.n1 = 0;
        this.m1 = U().d();
        this.t1 = 0L;
        this.u1 = 0;
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.s();
        } else {
            this.S0.h();
        }
    }

    public boolean m3(long j, long j2, boolean z) {
        return j < -500000 && !z;
    }

    @Override // androidx.media3.exoplayer.p
    public void n() {
        ga5 ga5Var = this.c1;
        if (ga5Var == null) {
            this.S0.a();
            return;
        }
        int i = this.e1;
        if (i == 0 || i == 1) {
            this.e1 = 0;
        } else {
            ga5Var.o();
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void n0() {
        R2();
        T2();
        ga5 ga5Var = this.c1;
        if (ga5Var != null) {
            ga5Var.r();
        } else {
            this.S0.i();
        }
        p95 p95Var = this.W0;
        if (p95Var != null) {
            p95Var.d();
        }
        super.n0();
    }

    public boolean n3(long j, long j2, boolean z) {
        return j < -30000 && !z;
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
        super.o0(zr1VarArr, j, j2, cv2_b);
        x3(cv2_b);
        p95 p95Var = this.W0;
        if (p95Var != null) {
            p95Var.d();
        }
    }

    public boolean o3(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    @Override // androidx.media3.exoplayer.a
    public void p0(iz4 iz4Var) {
        super.p0(iz4Var);
        cv2$b cv2_bZ = Z();
        if (cv2_bZ != null) {
            x3(cv2_bZ);
        }
    }

    public boolean p3() {
        return true;
    }

    public boolean q3(nt2 nt2Var) {
        return Build$VERSION.SDK_INT >= 35 && nt2Var.k;
    }

    public boolean r3(nt2 nt2Var) {
        if (this.z1 || x2(nt2Var.a)) {
            return false;
        }
        return !nt2Var.g || ot3.b(this.N0);
    }

    public void s3(jt2 jt2Var, int i, long j) {
        z15.a("skipVideoBuffer");
        jt2Var.q(i, false);
        z15.b();
        this.C0.f++;
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a, androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) throws g {
        if (i == 1) {
            i3(obj);
            return;
        }
        if (i == 7) {
            l95 l95Var = (l95) fw3.n(obj);
            this.C1 = l95Var;
            ga5 ga5Var = this.c1;
            if (ga5Var != null) {
                ga5Var.z(l95Var);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) fw3.n(obj)).intValue();
            if (this.A1 != iIntValue) {
                this.A1 = iIntValue;
                if (this.z1) {
                    M1();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            this.k1 = ((Integer) fw3.n(obj)).intValue();
            jt2 jt2VarR0 = R0();
            if (jt2VarR0 != null) {
                jt2VarR0.h(this.k1);
                return;
            }
            return;
        }
        if (i == 5) {
            int iIntValue2 = ((Integer) fw3.n(obj)).intValue();
            this.l1 = iIntValue2;
            ga5 ga5Var2 = this.c1;
            if (ga5Var2 != null) {
                ga5Var2.t(iIntValue2);
                return;
            } else {
                this.S0.l(iIntValue2);
                return;
            }
        }
        if (i == 13) {
            l3((List) fw3.n(obj));
            return;
        }
        if (i == 14) {
            yi4 yi4Var = (yi4) fw3.n(obj);
            if (yi4Var.b() == 0 || yi4Var.a() == 0) {
                return;
            }
            this.i1 = yi4Var;
            ga5 ga5Var3 = this.c1;
            if (ga5Var3 != null) {
                ga5Var3.h((Surface) fw3.n(this.g1), yi4Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                this.y1 = ((Integer) fw3.n(obj)).intValue();
                u3();
                break;
            case 17:
                Surface surface = this.g1;
                i3(null);
                ((au2) fw3.n(obj)).v(1, surface);
                break;
            case 18:
                ud4 ud4Var = this.q1;
                boolean z = ud4Var != null && ud4Var.d;
                ud4 ud4Var2 = (ud4) obj;
                this.q1 = ud4Var2;
                if (z != (ud4Var2 != null && ud4Var2.d)) {
                    j2();
                }
                break;
            default:
                super.v(i, obj);
                break;
        }
    }

    public void v3(int i, int i2) {
        fp0 fp0Var = this.C0;
        fp0Var.h += i;
        int i3 = i + i2;
        fp0Var.g += i3;
        this.n1 += i3;
        int i4 = this.o1 + i3;
        this.o1 = i4;
        fp0Var.i = Math.max(i4, fp0Var.i);
        int i5 = this.Q0;
        if (i5 <= 0 || this.n1 < i5) {
            return;
        }
        R2();
    }

    @Override // defpackage.qt2
    public boolean w1(zr1 zr1Var) throws g {
        ga5 ga5Var = this.c1;
        if (ga5Var == null || ga5Var.A()) {
            return true;
        }
        try {
            return this.c1.v(zr1Var);
        } catch (ga5$c e) {
            throw S(e, zr1Var, wt3.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
        }
    }

    public void w2(ga5 ga5Var, int i, zr1 zr1Var, int i2) {
        List listOf = this.f1;
        if (listOf == null) {
            listOf = p.of();
        }
        ga5Var.y(i, zr1Var, f1(), i2, listOf);
    }

    public final void w3(long j) {
        int i = 0;
        while (true) {
            Long l = (Long) this.X0.peek();
            if (l == null || l.longValue() >= j) {
                break;
            }
            i++;
            this.X0.poll();
        }
        v3(i, 0);
    }

    @Override // defpackage.qt2
    public void x1(Exception exc) {
        nn2.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.P0.t(exc);
    }

    public boolean x2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (au2.class) {
            try {
                if (!I1) {
                    J1 = D2();
                    I1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J1;
    }

    public final void x3(cv2$b cv2_b) {
        iz4 iz4VarD0 = d0();
        if (iz4VarD0.q()) {
            this.E1 = -9223372036854775807L;
            return;
        }
        int iB = iz4VarD0.b(cv2_b.a);
        if (iB == -1) {
            this.E1 = -9223372036854775807L;
        } else {
            this.E1 = iz4VarD0.f(iB, new iz4$b()).k();
        }
    }

    @Override // defpackage.o95$b
    public boolean y(long j, long j2) {
        return o3(j, j2);
    }

    @Override // defpackage.qt2
    public mp0 y0(nt2 nt2Var, zr1 zr1Var, zr1 zr1Var2) {
        mp0 mp0VarE = nt2Var.e(zr1Var, zr1Var2);
        int i = mp0VarE.e;
        au2$e au2_e = (au2$e) fw3.n(this.Z0);
        if (zr1Var2.v > au2_e.a || zr1Var2.w > au2_e.b) {
            i |= 256;
        }
        if (J2(nt2Var, zr1Var2) > au2_e.c) {
            i |= 64;
        }
        if (this.l1 != Integer.MIN_VALUE) {
            float f = zr1Var.z;
            if (f != -1.0f) {
                float f2 = zr1Var2.z;
                if (f2 != -1.0f && Math.abs(f2 - f) > 1.0f && v2()) {
                    i |= DataUtil.SIZE_64K;
                }
            }
        }
        int i2 = i;
        return new mp0(nt2Var.a, zr1Var, zr1Var2, i2 != 0 ? 0 : mp0VarE.d, i2);
    }

    @Override // defpackage.qt2
    public void y1(String str, jt2$a jt2_a, long j, long j2) {
        this.P0.l(str, j, j2);
        this.a1 = x2(str);
        this.b1 = ((nt2) fw3.n(T0())).r();
        Y2();
    }

    public final void y2() {
        this.c1.m(new au2$a(this), y03.a());
        l95 l95Var = this.C1;
        if (l95Var != null) {
            this.c1.z(l95Var);
        }
        if (this.g1 != null && !this.i1.equals(yi4.c)) {
            this.c1.h(this.g1, this.i1);
        }
        this.c1.t(this.l1);
        this.c1.setPlaybackSpeed(g1());
        List list = this.f1;
        if (list != null) {
            this.c1.k(list);
        }
    }

    public void y3(long j) {
        this.C0.a(j);
        this.t1 += j;
        this.u1++;
    }

    @Override // defpackage.qt2
    public void z1(b bVar) {
        this.P0.u(bVar);
    }

    public du3 z2(Context context, o95 o95Var) {
        du3$b du3_bK = new du3$b(context, o95Var).k(true);
        long j = this.V0;
        return du3_bK.i(j != -9223372036854775807L ? -j : -9223372036854775807L).j(U()).h();
    }
}
