package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.exoplayer.b;
import androidx.media3.exoplayer.g;
import androidx.media3.exoplayer.p$a;
import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.iflytek.sparkchain.utils.DataUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kt2 extends qt2 implements it2 {
    public final Context N0;
    public final dh$a O0;
    public final eh P0;
    public final lp2 Q0;
    public int R0;
    public boolean S0;
    public boolean T0;
    public zr1 U0;
    public zr1 V0;
    public long W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;
    public boolean a1;
    public int b1;
    public boolean c1;
    public long d1;

    public kt2(Context context, jt2$b jt2_b, tt2 tt2Var, boolean z, Handler handler, dh dhVar, eh ehVar, lp2 lp2Var) {
        super(context.getApplicationContext(), 1, jt2_b, tt2Var, z, 44100.0f);
        this.N0 = context.getApplicationContext();
        this.P0 = ehVar;
        this.Q0 = lp2Var;
        this.b1 = -1000;
        this.O0 = new dh$a(handler, dhVar);
        this.d1 = -9223372036854775807L;
        ehVar.p(new kt2$b(this, null));
    }

    public static List B2(tt2 tt2Var, zr1 zr1Var, boolean z, eh ehVar) {
        nt2 nt2VarP;
        if (zr1Var.o == null) {
            return p.of();
        }
        return (!ehVar.a(zr1Var) || (nt2VarP = yt2.p()) == null) ? yt2.m(tt2Var, zr1Var, z, false) : p.of(nt2VarP);
    }

    public static /* synthetic */ boolean o2(kt2 kt2Var, boolean z) {
        kt2Var.Z0 = z;
        return z;
    }

    public static /* synthetic */ boolean p2(kt2 kt2Var, boolean z) {
        kt2Var.a1 = z;
        return z;
    }

    public static /* synthetic */ dh$a q2(kt2 kt2Var) {
        return kt2Var.O0;
    }

    public static /* synthetic */ p$a r2(kt2 kt2Var) {
        return kt2Var.i1();
    }

    public static /* synthetic */ p$a s2(kt2 kt2Var) {
        return kt2Var.i1();
    }

    public static /* synthetic */ void t2(kt2 kt2Var) {
        kt2Var.k0();
    }

    public static /* synthetic */ lp2 u2(kt2 kt2Var) {
        return kt2Var.Q0;
    }

    public static boolean v2(String str) {
        return false;
    }

    public static boolean w2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    public static boolean x2() {
        return false;
    }

    private int z2(nt2 nt2Var, zr1 zr1Var) {
        "OMX.google.raw.decoder".equals(nt2Var.a);
        return zr1Var.p;
    }

    @Override // defpackage.qt2
    public void A1(String str) {
        this.O0.v(str);
    }

    public int A2(nt2 nt2Var, zr1 zr1Var, zr1[] zr1VarArr) {
        int iZ2 = z2(nt2Var, zr1Var);
        if (zr1VarArr.length == 1) {
            return iZ2;
        }
        for (zr1 zr1Var2 : zr1VarArr) {
            if (nt2Var.e(zr1Var, zr1Var2).d != 0) {
                iZ2 = Math.max(iZ2, z2(nt2Var, zr1Var2));
            }
        }
        return iZ2;
    }

    @Override // defpackage.qt2
    public mp0 B1(bs1 bs1Var) throws g {
        zr1 zr1Var = (zr1) fw3.n(bs1Var.b);
        this.U0 = zr1Var;
        mp0 mp0VarB1 = super.B1(bs1Var);
        this.O0.y(zr1Var, mp0VarB1);
        return mp0VarB1;
    }

    @Override // defpackage.qt2
    public void C1(zr1 zr1Var, MediaFormat mediaFormat) throws g {
        int iF0;
        int i;
        zr1 zr1Var2 = this.V0;
        int[] iArrA = null;
        if (zr1Var2 != null) {
            zr1Var = zr1Var2;
        } else if (R0() != null) {
            fw3.n(mediaFormat);
            if ("audio/raw".equals(zr1Var.o)) {
                iF0 = zr1Var.I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iF0 = mediaFormat.getInteger("pcm-encoding");
            } else {
                iF0 = mediaFormat.containsKey("v-bits-per-sample") ? f85.f0(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            zr1 zr1VarP = new zr1$b().y0("audio/raw").s0(iF0).d0(zr1Var.J).e0(zr1Var.K).r0(zr1Var.l).Z(zr1Var.m).j0(zr1Var.a).l0(zr1Var.b).m0(zr1Var.c).n0(zr1Var.d).A0(zr1Var.e).w0(zr1Var.f).T(mediaFormat.getInteger("channel-count")).z0(mediaFormat.getInteger("sample-rate")).P();
            if (this.S0 && zr1VarP.G == 6 && (i = zr1Var.G) < 6) {
                iArrA = new int[i];
                for (int i2 = 0; i2 < zr1Var.G; i2++) {
                    iArrA[i2] = i2;
                }
            } else if (this.T0) {
                iArrA = ie5.a(zr1VarP.G);
            }
            zr1Var = zr1VarP;
        }
        try {
            if (!p1() || V().a == 0) {
                this.P0.m(0);
            } else {
                this.P0.m(V().a);
            }
            this.P0.s(zr1Var, 0, iArrA);
        } catch (eh$b e) {
            throw S(e, e.format, wt3.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        }
    }

    public MediaFormat C2(zr1 zr1Var, String str, int i, float f) {
        Pair pairT;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", zr1Var.G);
        mediaFormat.setInteger("sample-rate", zr1Var.H);
        du2.e(mediaFormat, zr1Var.r);
        du2.d(mediaFormat, "max-input-size", i);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f && !x2()) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(zr1Var.o) && (pairT = zc0.t(zr1Var)) != null) {
            du2.d(mediaFormat, "profile", ((Integer) pairT.first).intValue());
            du2.d(mediaFormat, "level", ((Integer) pairT.second).intValue());
        }
        if (this.P0.l(f85.h0(4, zr1Var.G, zr1Var.H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i2 = Build$VERSION.SDK_INT;
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.b1));
        }
        v0(mediaFormat);
        return mediaFormat;
    }

    @Override // defpackage.qt2
    public void D1(long j) {
        this.P0.y(j);
    }

    public void D2() {
        this.X0 = true;
    }

    public final void E2(int i) {
        lp2 lp2Var;
        this.P0.j(i);
        if (Build$VERSION.SDK_INT < 35 || (lp2Var = this.Q0) == null) {
            return;
        }
        lp2Var.e(i);
    }

    @Override // defpackage.qt2
    public void F1() {
        super.F1();
        this.P0.z();
    }

    public final void F2() {
        jt2 jt2VarR0 = R0();
        if (jt2VarR0 != null && Build$VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.b1));
            jt2VarR0.c(bundle);
        }
    }

    public final void G2() {
        long jX = this.P0.x(d());
        if (jX != Long.MIN_VALUE) {
            if (!this.X0) {
                jX = Math.max(this.W0, jX);
            }
            this.W0 = jX;
            this.X0 = false;
        }
    }

    @Override // defpackage.qt2
    public boolean I1(long j, long j2, jt2 jt2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zr1 zr1Var) throws g {
        fw3.n(byteBuffer);
        this.d1 = -9223372036854775807L;
        if (this.V0 != null && (i2 & 2) != 0) {
            ((jt2) fw3.n(jt2Var)).q(i, false);
            return true;
        }
        if (z) {
            if (jt2Var != null) {
                jt2Var.q(i, false);
            }
            this.C0.f += i3;
            this.P0.z();
            return true;
        }
        try {
            if (!this.P0.t(byteBuffer, j3, i3)) {
                this.d1 = j3;
                return false;
            }
            if (jt2Var != null) {
                jt2Var.q(i, false);
            }
            this.C0.e += i3;
            return true;
        } catch (eh$c e) {
            throw T(e, this.U0, e.isRecoverable, (!p1() || V().a == 0) ? wt3.ERROR_CODE_AUDIO_TRACK_INIT_FAILED : wt3.ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED);
        } catch (eh$f e2) {
            throw T(e2, zr1Var, e2.isRecoverable, (!p1() || V().a == 0) ? wt3.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED : wt3.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED);
        }
    }

    @Override // defpackage.qt2
    public void N1() throws g {
        try {
            this.P0.u();
            if (a1() != -9223372036854775807L) {
                this.d1 = a1();
            }
        } catch (eh$f e) {
            throw T(e, e.format, e.isRecoverable, p1() ? wt3.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED : wt3.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // defpackage.qt2
    public float V0(float f, zr1 zr1Var, zr1[] zr1VarArr) {
        int iMax = -1;
        for (zr1 zr1Var2 : zr1VarArr) {
            int i = zr1Var2.H;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // defpackage.qt2
    public List X0(tt2 tt2Var, zr1 zr1Var, boolean z) {
        return yt2.n(this.N0, B2(tt2Var, zr1Var, z, this.P0), zr1Var);
    }

    @Override // defpackage.qt2
    public long Y0(long j, long j2, boolean z) {
        boolean z2 = this.P0.i() && this.d1 != -9223372036854775807L;
        if (!this.c1) {
            return (z2 || super.d()) ? 1000000L : 10000L;
        }
        long jK = this.P0.k();
        if (this.a1 && z2 && jK != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jK, this.d1 - j) / (b() != null ? b().a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // defpackage.it2
    public zt3 b() {
        return this.P0.b();
    }

    @Override // defpackage.it2
    public void c(zt3 zt3Var) {
        this.P0.c(zt3Var);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.p
    public boolean d() {
        return super.d() && this.P0.d();
    }

    @Override // defpackage.qt2
    public jt2$a d1(nt2 nt2Var, zr1 zr1Var, MediaCrypto mediaCrypto, float f) {
        this.R0 = A2(nt2Var, zr1Var, b0());
        this.S0 = v2(nt2Var.a);
        this.T0 = w2(nt2Var.a);
        MediaFormat mediaFormatC2 = C2(zr1Var, nt2Var.c, this.R0, f);
        this.V0 = (!"audio/raw".equals(nt2Var.b) || "audio/raw".equals(zr1Var.o)) ? null : zr1Var;
        return jt2$a.a(nt2Var, mediaFormatC2, zr1Var, mediaCrypto, this.Q0);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void f0() {
        this.Y0 = true;
        this.U0 = null;
        this.d1 = -9223372036854775807L;
        this.a1 = false;
        try {
            this.P0.flush();
            try {
                super.f0();
            } finally {
                this.O0.w(this.C0);
            }
        } catch (Throwable th) {
            try {
                super.f0();
                throw th;
            } finally {
                this.O0.w(this.C0);
            }
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void g0(boolean z, boolean z2) {
        super.g0(z, z2);
        this.O0.x(this.C0);
        boolean z3 = V().b;
        eh ehVar = this.P0;
        if (z3) {
            ehVar.A();
        } else {
            ehVar.n();
        }
        this.P0.g(a0());
        this.P0.h(U());
    }

    @Override // defpackage.qt2
    public boolean g2(zr1 zr1Var) {
        if (V().a != 0) {
            int iY2 = y2(zr1Var);
            if ((iY2 & 512) != 0) {
                if (V().a == 2 || (iY2 & DataUtil.SIZE_1K) != 0) {
                    return true;
                }
                if (zr1Var.J == 0 && zr1Var.K == 0) {
                    return true;
                }
            }
        }
        return this.P0.a(zr1Var);
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.it2
    public long h() {
        if (getState() == 2) {
            G2();
        }
        return this.W0;
    }

    @Override // defpackage.qt2
    public int h2(tt2 tt2Var, zr1 zr1Var) {
        int iY2;
        boolean z;
        if (!vz2.l(zr1Var.o)) {
            return q.t(0);
        }
        boolean z2 = true;
        boolean z3 = zr1Var.P != 0;
        boolean zI2 = qt2.i2(zr1Var);
        int i = 8;
        if (!zI2 || (z3 && yt2.p() == null)) {
            iY2 = 0;
        } else {
            iY2 = y2(zr1Var);
            if (this.P0.a(zr1Var)) {
                return q.q(4, 8, 32, iY2);
            }
        }
        if ("audio/raw".equals(zr1Var.o) && !this.P0.a(zr1Var)) {
            return q.t(1);
        }
        if (!this.P0.a(f85.h0(2, zr1Var.G, zr1Var.H))) {
            return q.t(1);
        }
        List listB2 = B2(tt2Var, zr1Var, false, this.P0);
        if (listB2.isEmpty()) {
            return q.t(1);
        }
        if (!zI2) {
            return q.t(2);
        }
        nt2 nt2Var = (nt2) listB2.get(0);
        boolean zQ = nt2Var.q(this.N0, zr1Var);
        if (!zQ) {
            int i2 = 1;
            while (true) {
                if (i2 >= listB2.size()) {
                    z = true;
                    z2 = zQ;
                    break;
                }
                nt2 nt2Var2 = (nt2) listB2.get(i2);
                if (nt2Var2.q(this.N0, zr1Var)) {
                    z = false;
                    nt2Var = nt2Var2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            z2 = zQ;
            break;
        }
        int i3 = z2 ? 4 : 3;
        if (z2 && nt2Var.t(zr1Var)) {
            i = 16;
        }
        return q.D(i3, i, 32, nt2Var.h ? 64 : 0, z ? 128 : 0, iY2);
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) throws g {
        super.i0(j, z, z2);
        this.P0.flush();
        this.W0 = j;
        this.d1 = -9223372036854775807L;
        this.Z0 = false;
        this.a1 = false;
        this.X0 = true;
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        return this.P0.i();
    }

    @Override // androidx.media3.exoplayer.a
    public void j0() {
        lp2 lp2Var;
        this.P0.release();
        if (Build$VERSION.SDK_INT < 35 || (lp2Var = this.Q0) == null) {
            return;
        }
        lp2Var.c();
    }

    @Override // defpackage.qt2
    public void j1(ip0 ip0Var) {
        zr1 zr1Var = ip0Var.b;
        if (zr1Var != null && Objects.equals(zr1Var.o, "audio/opus") && p1()) {
            ByteBuffer byteBuffer = (ByteBuffer) fw3.n(ip0Var.g);
            int i = ((zr1) fw3.n(ip0Var.b)).J;
            if (byteBuffer.remaining() == 8) {
                this.P0.e(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
            }
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void l0() {
        this.Z0 = false;
        this.a1 = false;
        this.d1 = -9223372036854775807L;
        try {
            super.l0();
        } finally {
            if (this.Y0) {
                this.Y0 = false;
                this.P0.reset();
            }
        }
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void m0() {
        super.m0();
        this.P0.play();
        this.c1 = true;
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a
    public void n0() {
        G2();
        this.c1 = false;
        this.P0.pause();
        super.n0();
        this.a1 = false;
    }

    @Override // defpackage.it2
    public boolean u() {
        boolean z = this.Z0;
        this.Z0 = false;
        return z;
    }

    @Override // defpackage.qt2, androidx.media3.exoplayer.a, androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
        if (i == 2) {
            this.P0.f(((Float) fw3.n(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.P0.o((gf) fw3.n((gf) obj));
            return;
        }
        if (i == 6) {
            this.P0.q((vk) fw3.n((vk) obj));
            return;
        }
        if (i == 12) {
            this.P0.setPreferredDevice((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            this.b1 = ((Integer) fw3.n(obj)).intValue();
            F2();
            return;
        }
        if (i == 9) {
            this.P0.B(((Boolean) fw3.n(obj)).booleanValue());
            return;
        }
        if (i == 10) {
            E2(((Integer) fw3.n(obj)).intValue());
            return;
        }
        if (i == 19) {
            this.P0.r(((Integer) fw3.n(obj)).intValue());
        } else if (i != 20) {
            super.v(i, obj);
        } else {
            this.P0.v((lg) fw3.n(obj));
        }
    }

    @Override // defpackage.qt2
    public void x1(Exception exc) {
        nn2.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.O0.o(exc);
    }

    @Override // defpackage.qt2
    public mp0 y0(nt2 nt2Var, zr1 zr1Var, zr1 zr1Var2) {
        mp0 mp0VarE = nt2Var.e(zr1Var, zr1Var2);
        int i = mp0VarE.e;
        if (q1(zr1Var2)) {
            i |= 32768;
        }
        if (z2(nt2Var, zr1Var2) > this.R0) {
            i |= 64;
        }
        int i2 = i;
        return new mp0(nt2Var.a, zr1Var, zr1Var2, i2 != 0 ? 0 : mp0VarE.d, i2);
    }

    @Override // defpackage.qt2
    public void y1(String str, jt2$a jt2_a, long j, long j2) {
        this.O0.u(str, j, j2);
    }

    public final int y2(zr1 zr1Var) {
        jg jgVarW = this.P0.w(zr1Var);
        if (!jgVarW.a) {
            return 0;
        }
        int i = jgVarW.b ? 1536 : 512;
        return jgVarW.c ? i | 2048 : i;
    }

    @Override // defpackage.qt2
    public void z1(b bVar) {
        this.O0.p(bVar);
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.p
    public it2 Q() {
        return this;
    }

    public kt2(Context context, jt2$b jt2_b, tt2 tt2Var, boolean z, Handler handler, dh dhVar, eh ehVar) {
        this(context, jt2_b, tt2Var, z, handler, dhVar, ehVar, Build$VERSION.SDK_INT >= 35 ? new lp2() : null);
    }
}
