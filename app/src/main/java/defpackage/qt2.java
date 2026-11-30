package defpackage;

import android.content.Context;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$CodecException;
import android.media.MediaCodec$CryptoException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import androidx.media3.exoplayer.a;
import androidx.media3.exoplayer.b;
import androidx.media3.exoplayer.g;
import androidx.media3.exoplayer.p$a;
import com.bluetrum.devicemanager.cmd.Command;
import com.google.common.collect.v;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qt2 extends a {
    public static final byte[] M0 = {0, 0, 1, 103, 66, -64, Command.INFO_AUTO_ANSWER, -38, Command.COMMAND_WORK_MODE, -112, 0, 0, 1, 104, -50, 15, Command.INFO_ANC_GAIN_NUM, 32, 0, 0, 1, 101, -120, -124, Command.INFO_IS_TWS, -50, 113, 24, -96, 0, Command.COMMAND_CLEAR_PAIR_RECORD, -65, 28, Command.COMMAND_TRANSPARENCY_GAIN, -61, Command.COMMAND_DEVICE_INFO, 93, 120};
    public final fp A;
    public boolean A0;
    public final MediaCodec$BufferInfo B;
    public g B0;
    public final ArrayDeque C;
    public fp0 C0;
    public final xk3 D;
    public qt2$e D0;
    public final AtomicInteger E;
    public long E0;
    public zr1 F;
    public boolean F0;
    public zr1 G;
    public boolean G0;
    public x31 H;
    public boolean H0;
    public x31 I;
    public long I0;
    public p$a J;
    public b J0;
    public MediaCrypto K;
    public b K0;
    public long L;
    public v L0;
    public float M;
    public float N;
    public jt2 O;
    public zr1 P;
    public MediaFormat Q;
    public boolean R;
    public float S;
    public ArrayDeque T;
    public qt2$c U;
    public nt2 V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public long g0;
    public int h0;
    public int i0;
    public ByteBuffer j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public int q0;
    public int r0;
    public final Context s;
    public int s0;
    public final jt2$b t;
    public boolean t0;
    public final tt2 u;
    public boolean u0;
    public final boolean v;
    public boolean v0;
    public final float w;
    public long w0;
    public final ip0 x;
    public boolean x0;
    public final ip0 y;
    public boolean y0;
    public final ip0 z;
    public boolean z0;

    public qt2(Context context, int i, jt2$b jt2_b, tt2 tt2Var, boolean z, float f) {
        super(i);
        this.s = context.getApplicationContext();
        this.t = jt2_b;
        this.u = (tt2) fw3.n(tt2Var);
        this.v = z;
        this.w = f;
        this.E = new AtomicInteger();
        this.x = ip0.x();
        this.y = new ip0(0);
        this.z = new ip0(2);
        fp fpVar = new fp();
        this.A = fpVar;
        this.B = new MediaCodec$BufferInfo();
        this.M = 1.0f;
        this.N = 1.0f;
        this.L = -9223372036854775807L;
        this.C = new ArrayDeque();
        this.D0 = qt2$e.f;
        fpVar.u(0);
        fpVar.d.order(ByteOrder.nativeOrder());
        this.D = new xk3();
        this.S = -1.0f;
        this.W = 0;
        this.q0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.g0 = -9223372036854775807L;
        this.w0 = -9223372036854775807L;
        this.E0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.r0 = 0;
        this.s0 = 0;
        this.C0 = new fp0();
        this.H0 = false;
        this.I0 = 0L;
        this.L0 = v.of();
        b bVar = b.b;
        this.J0 = bVar;
        this.K0 = bVar;
    }

    public static boolean B0(String str) {
        return false;
    }

    public static boolean C0(nt2 nt2Var) {
        String str = nt2Var.a;
        if (Build$VERSION.SDK_INT > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nt2Var.g;
        }
        return true;
    }

    public static boolean D0(String str) {
        return Build$VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    public static boolean i2(zr1 zr1Var) {
        int i = zr1Var.P;
        return i == 0 || i == 2;
    }

    public static boolean s1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec$CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    public static /* synthetic */ void t0(qt2 qt2Var, bs1 bs1Var) {
        qt2Var.E.set(qt2Var.q0(bs1Var, qt2Var.y, 0));
    }

    public static /* synthetic */ p$a u0(qt2 qt2Var) {
        return qt2Var.J;
    }

    public final int A0(String str) {
        return 0;
    }

    public abstract void A1(String str);

    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    public mp0 B1(bs1 bs1Var) throws g {
        boolean z = true;
        this.z0 = true;
        zr1 zr1VarP = (zr1) fw3.n(bs1Var.b);
        String str = zr1VarP.o;
        if (str == null) {
            throw S(new IllegalArgumentException("Sample MIME type is null."), zr1VarP, wt3.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(zr1VarP.o, "video/x-vnd.on2.vp9")) && !zr1VarP.r.isEmpty()) {
            zr1VarP = zr1VarP.b().k0(null).P();
        }
        zr1 zr1Var = zr1VarP;
        Y1(bs1Var.a);
        this.F = zr1Var;
        if (this.m0) {
            this.o0 = true;
            return null;
        }
        jt2 jt2Var = this.O;
        if (jt2Var == null) {
            this.T = null;
            u1();
            return null;
        }
        nt2 nt2Var = (nt2) fw3.n(this.V);
        zr1 zr1Var2 = (zr1) fw3.n(this.P);
        if (K0(nt2Var, zr1Var, this.H, this.I)) {
            H0();
            return new mp0(nt2Var.a, zr1Var2, zr1Var, 0, 128);
        }
        int i = 0;
        boolean z2 = this.I != this.H;
        mp0 mp0VarY0 = y0(nt2Var, zr1Var2, zr1Var);
        int i2 = mp0VarY0.d;
        if (i2 == 0) {
            H0();
        } else if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    mq5.a();
                    return null;
                }
                if (k2(zr1Var)) {
                    this.P = zr1Var;
                    if (z2 && !I0()) {
                        i = 2;
                    }
                } else {
                    i = 16;
                }
            } else if (k2(zr1Var)) {
                this.p0 = true;
                this.q0 = 1;
                int i3 = this.W;
                if (i3 != 2 && (i3 != 1 || zr1Var.v != zr1Var2.v || zr1Var.w != zr1Var2.w)) {
                    z = false;
                }
                this.Z = z;
                this.P = zr1Var;
                if (z2 && !I0()) {
                    i = 2;
                }
            } else {
                i = 16;
            }
        } else if (k2(zr1Var)) {
            this.P = zr1Var;
            if (!z2 ? !G0() : !I0()) {
                i = 2;
            }
        } else {
            i = 16;
        }
        if (mp0VarY0.d != 0) {
            return (this.O != jt2Var || this.s0 == 3) ? new mp0(nt2Var.a, zr1Var2, zr1Var, 0, i) : mp0VarY0;
        }
        return mp0VarY0;
    }

    public abstract void C1(zr1 zr1Var, MediaFormat mediaFormat);

    @Override // androidx.media3.exoplayer.p
    public final long E(long j, long j2) {
        return Y0(j, j2, this.f0);
    }

    public mt2 E0(Throwable th, nt2 nt2Var) {
        return new mt2(th, nt2Var);
    }

    public void E1(long j) {
        this.E0 = j;
        while (!this.C.isEmpty() && j >= ((qt2$e) this.C.peek()).a) {
            V1((qt2$e) fw3.n((qt2$e) this.C.poll()));
            F1();
        }
    }

    public final void F0() {
        this.m0 = false;
        O1();
    }

    public final boolean G0() {
        if (this.t0) {
            this.r0 = 1;
            if (this.Y) {
                this.s0 = 3;
                return false;
            }
            this.s0 = 1;
        }
        return true;
    }

    public final void H0() throws g {
        if (!this.t0) {
            L1();
        } else {
            this.r0 = 1;
            this.s0 = 3;
        }
    }

    public final void H1() throws g {
        int i = this.s0;
        if (i == 1) {
            N0();
            return;
        }
        if (i == 2) {
            N0();
            m2();
        } else if (i == 3) {
            L1();
        } else {
            this.y0 = true;
            N1();
        }
    }

    public final boolean I0() throws g {
        if (this.t0) {
            this.r0 = 1;
            if (this.Y) {
                this.s0 = 3;
                return false;
            }
            this.s0 = 2;
        } else {
            m2();
        }
        return true;
    }

    public abstract boolean I1(long j, long j2, jt2 jt2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zr1 zr1Var);

    public final boolean J0(long j, long j2) throws g {
        jt2 jt2Var = (jt2) fw3.n(this.O);
        if (!k1()) {
            int iP = jt2Var.p(this.B);
            if (iP < 0) {
                if (iP == -2) {
                    J1();
                    return true;
                }
                if (this.d0 && (this.x0 || this.r0 == 2)) {
                    H1();
                }
                long j3 = this.e0;
                if (j3 != -9223372036854775807L && j3 + 100 < U().a()) {
                    H1();
                }
                return false;
            }
            MediaCodec$BufferInfo mediaCodec$BufferInfo = this.B;
            mediaCodec$BufferInfo.presentationTimeUs -= this.I0;
            if (this.c0) {
                this.c0 = false;
                jt2Var.q(iP, false);
                return true;
            }
            if (mediaCodec$BufferInfo.size == 0 && (mediaCodec$BufferInfo.flags & 4) != 0) {
                H1();
                return false;
            }
            this.i0 = iP;
            ByteBuffer byteBufferR = jt2Var.r(iP);
            this.j0 = byteBufferR;
            if (byteBufferR != null) {
                byteBufferR.position(this.B.offset);
                ByteBuffer byteBuffer = this.j0;
                MediaCodec$BufferInfo mediaCodec$BufferInfo2 = this.B;
                byteBuffer.limit(mediaCodec$BufferInfo2.offset + mediaCodec$BufferInfo2.size);
            }
            n2(this.B.presentationTimeUs);
        }
        boolean z = this.H0 || this.B.presentationTimeUs < Y();
        this.k0 = z;
        long j4 = this.D0.e;
        boolean z2 = j4 != -9223372036854775807L && j4 <= this.B.presentationTimeUs;
        this.l0 = z2;
        ByteBuffer byteBuffer2 = this.j0;
        int i = this.i0;
        MediaCodec$BufferInfo mediaCodec$BufferInfo3 = this.B;
        if (I1(j, j2, jt2Var, byteBuffer2, i, mediaCodec$BufferInfo3.flags, 1, mediaCodec$BufferInfo3.presentationTimeUs, z, z2, (zr1) fw3.n(this.G))) {
            E1(this.B.presentationTimeUs);
            boolean z3 = (this.B.flags & 4) != 0;
            if (!z3 && this.u0 && this.l0) {
                this.e0 = U().a();
            }
            T1();
            if (!z3) {
                return true;
            }
            H1();
        }
        return false;
    }

    public final void J1() {
        this.v0 = true;
        MediaFormat mediaFormatE = ((jt2) fw3.n(this.O)).e();
        if (this.W != 0 && mediaFormatE.getInteger("width") == 32 && mediaFormatE.getInteger("height") == 32) {
            this.c0 = true;
            return;
        }
        z0(mediaFormatE);
        this.Q = mediaFormatE;
        this.R = true;
    }

    public final boolean K0(nt2 nt2Var, zr1 zr1Var, x31 x31Var, x31 x31Var2) {
        tl0 tl0VarD;
        tl0 tl0VarD2;
        if (x31Var == x31Var2) {
            return false;
        }
        if (x31Var2 != null && x31Var != null && (tl0VarD = x31Var2.d()) != null && (tl0VarD2 = x31Var.d()) != null && tl0VarD.getClass().equals(tl0VarD2.getClass())) {
            if (!(tl0VarD instanceof ru1)) {
                return false;
            }
            if (!x31Var2.a().equals(x31Var.a())) {
                return true;
            }
            UUID uuid = ev.e;
            if (!uuid.equals(x31Var.a()) && !uuid.equals(x31Var2.a())) {
                return !nt2Var.g && (x31Var2.getState() == 2 || ((x31Var2.getState() == 3 || x31Var2.getState() == 4) && x31Var2.i((String) fw3.n(zr1Var.o))));
            }
        }
        return true;
    }

    public final boolean K1(int i) throws g {
        bs1 bs1VarW = W();
        this.x.f();
        int iQ0 = q0(bs1VarW, this.x, i | 4);
        if (iQ0 == -5) {
            B1(bs1VarW);
            return true;
        }
        if (iQ0 != -4 || !this.x.i()) {
            return false;
        }
        this.x0 = true;
        H1();
        return false;
    }

    @Override // androidx.media3.exoplayer.p
    public void L(float f, float f2) throws g {
        this.M = f;
        this.N = f2;
        k2(this.P);
    }

    public void L0() {
        this.G0 = true;
    }

    public final void L1() throws g {
        M1();
        u1();
    }

    public final boolean M0() throws g {
        int i;
        if (this.O == null || (i = this.r0) == 2 || this.x0) {
            return false;
        }
        if (i == 0 && d2()) {
            H0();
        }
        jt2 jt2Var = (jt2) fw3.n(this.O);
        if (this.h0 < 0) {
            int iO = jt2Var.o();
            this.h0 = iO;
            if (iO < 0) {
                return false;
            }
            this.y.d = jt2Var.i(iO);
            this.y.f();
        }
        if (this.r0 == 1) {
            if (!this.d0) {
                this.u0 = true;
                jt2Var.b(this.h0, 0, 0, 0L, 4);
                S1();
            }
            this.r0 = 2;
            return false;
        }
        if (this.Z) {
            this.Z = false;
            ByteBuffer byteBuffer = (ByteBuffer) fw3.n(this.y.d);
            byte[] bArr = M0;
            byteBuffer.put(bArr);
            jt2Var.b(this.h0, 0, bArr.length, 0L, 0);
            S1();
            this.t0 = true;
            return true;
        }
        if (this.q0 == 1) {
            for (int i2 = 0; i2 < ((zr1) fw3.n(this.P)).r.size(); i2++) {
                ((ByteBuffer) fw3.n(this.y.d)).put((byte[]) this.P.r.get(i2));
            }
            this.q0 = 2;
        }
        int iPosition = ((ByteBuffer) fw3.n(this.y.d)).position();
        bs1 bs1VarW = W();
        try {
            jt2Var.m(new pt2(this, bs1VarW));
            int i3 = this.E.get();
            if (i3 == -3) {
                if (j()) {
                    b1().e = this.w0;
                }
                return false;
            }
            if (i3 == -5) {
                if (this.q0 == 2) {
                    this.y.f();
                    this.q0 = 1;
                }
                B1(bs1VarW);
                return true;
            }
            if (this.y.i()) {
                b1().e = this.w0;
                if (this.q0 == 2) {
                    this.y.f();
                    this.q0 = 1;
                }
                this.x0 = true;
                if (!this.t0) {
                    H1();
                    return false;
                }
                if (!this.d0) {
                    this.u0 = true;
                    jt2Var.b(this.h0, 0, 0, 0L, 4);
                    S1();
                }
                return false;
            }
            if (!this.t0 && !this.y.k()) {
                this.y.f();
                if (this.q0 == 2) {
                    this.q0 = 1;
                }
                return true;
            }
            ip0 ip0Var = this.y;
            long j = ip0Var.f;
            if (a2(ip0Var)) {
                return true;
            }
            boolean zW = this.y.w();
            if (zW) {
                this.y.c.b(iPosition);
            }
            if (this.z0) {
                b1().d.a(j, (zr1) fw3.n(this.F));
                this.z0 = false;
            }
            this.w0 = Math.max(this.w0, j);
            if (j() || this.y.l()) {
                b1().e = this.w0;
            }
            this.y.v();
            if (this.y.h()) {
                j1(this.y);
            }
            if (this.H0) {
                long j2 = this.w0;
                if (j <= j2) {
                    this.I0 += (j2 - j) + 1;
                }
                this.w0 = j;
                this.H0 = false;
            }
            G1(this.y);
            int iS0 = S0(this.y);
            long j3 = j + this.I0;
            if (zW) {
                ((jt2) fw3.n(jt2Var)).a(this.h0, 0, this.y.c, j3, iS0);
            } else {
                ((jt2) fw3.n(jt2Var)).b(this.h0, 0, ((ByteBuffer) fw3.n(this.y.d)).limit(), j3, iS0);
            }
            S1();
            this.t0 = true;
            this.q0 = 0;
            this.C0.c++;
            return true;
        } catch (ip0$a e) {
            x1(e);
            K1(0);
            N0();
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void M1() {
        try {
            jt2 jt2Var = this.O;
            if (jt2Var != null) {
                jt2Var.release();
                this.C0.b++;
                A1(((nt2) fw3.n(this.V)).a);
            }
            this.O = null;
            try {
                MediaCrypto mediaCrypto = this.K;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.K = null;
                U1(null);
                Q1();
            }
        } catch (Throwable th) {
            this.O = null;
            try {
                MediaCrypto mediaCrypto2 = this.K;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.K = null;
                U1(null);
                Q1();
            }
        }
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.q
    public final int N() {
        return 8;
    }

    public final void N0() {
        try {
            ((jt2) fw3.n(this.O)).flush();
        } finally {
            P1();
        }
    }

    public abstract void N1();

    public final boolean O0() throws g {
        boolean zP0 = P0();
        if (zP0) {
            u1();
        }
        return zP0;
    }

    public final void O1() {
        R1();
        this.o0 = false;
        this.A.f();
        this.z.f();
        this.n0 = false;
        this.D.d();
    }

    public final boolean P0() {
        if (this.O == null) {
            return false;
        }
        if (e2()) {
            M1();
            return true;
        }
        if (b2()) {
            N0();
        } else {
            this.H0 = true;
        }
        return false;
    }

    public void P1() {
        S1();
        T1();
        R1();
        this.g0 = -9223372036854775807L;
        this.u0 = false;
        this.e0 = -9223372036854775807L;
        this.t0 = false;
        this.Z = false;
        this.c0 = false;
        this.k0 = false;
        this.l0 = false;
        this.r0 = 0;
        this.s0 = 0;
        this.q0 = this.p0 ? 1 : 0;
        this.H0 = false;
        this.I0 = 0L;
    }

    public final List Q0(boolean z) {
        zr1 zr1Var = (zr1) fw3.n(this.F);
        List listX0 = X0(this.u, zr1Var, z);
        if (!listX0.isEmpty() || !z) {
            return listX0;
        }
        List listX1 = X0(this.u, zr1Var, false);
        if (!listX1.isEmpty()) {
            nn2.h("MediaCodecRenderer", "Drm session requires secure decoder for " + zr1Var.o + ", but no secure decoder available. Trying to proceed with " + listX1 + ".");
        }
        return listX1;
    }

    public void Q1() {
        P1();
        this.B0 = null;
        this.T = null;
        this.V = null;
        this.P = null;
        this.Q = null;
        this.R = false;
        this.v0 = false;
        this.S = -1.0f;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.d0 = false;
        this.f0 = false;
        this.p0 = false;
        this.q0 = 0;
    }

    public final jt2 R0() {
        return this.O;
    }

    public final void R1() {
        this.w0 = -9223372036854775807L;
        b1().e = -9223372036854775807L;
        this.E0 = -9223372036854775807L;
    }

    public int S0(ip0 ip0Var) {
        return 0;
    }

    public final void S1() {
        this.h0 = -1;
        this.y.d = null;
    }

    public final nt2 T0() {
        return this.V;
    }

    public final void T1() {
        this.i0 = -1;
        this.j0 = null;
    }

    public final zr1 U0() {
        return this.P;
    }

    public final void U1(x31 x31Var) {
        x31.e(this.H, x31Var);
        this.H = x31Var;
    }

    public abstract float V0(float f, zr1 zr1Var, zr1[] zr1VarArr);

    public final void V1(qt2$e qt2_e) {
        this.D0 = qt2_e;
        long j = qt2_e.c;
        if (j != -9223372036854775807L) {
            this.F0 = true;
            D1(j);
        }
    }

    public final MediaFormat W0() {
        return this.Q;
    }

    public final void W1() {
        this.A0 = true;
    }

    public abstract List X0(tt2 tt2Var, zr1 zr1Var, boolean z);

    public final void X1(g gVar) {
        this.B0 = gVar;
    }

    public long Y0(long j, long j2, boolean z) {
        return super.E(j, j2);
    }

    public final void Y1(x31 x31Var) {
        x31.e(this.I, x31Var);
        this.I = x31Var;
    }

    public long Z0() {
        return this.w0;
    }

    public final boolean Z1(long j) {
        return this.L == -9223372036854775807L || U().d() - j < this.L;
    }

    @Override // androidx.media3.exoplayer.q
    public final int a(zr1 zr1Var) throws g {
        try {
            return h2(this.u, zr1Var);
        } catch (yt2$c e) {
            throw S(e, zr1Var, 4002);
        }
    }

    public long a1() {
        return this.D0.e;
    }

    public boolean a2(ip0 ip0Var) {
        if (!f2(ip0Var)) {
            return false;
        }
        ip0Var.f();
        this.C0.d++;
        return true;
    }

    public final qt2$e b1() {
        return !this.C.isEmpty() ? (qt2$e) this.C.getLast() : this.D0;
    }

    public boolean b2() {
        return true;
    }

    public final long c1() {
        return this.E0;
    }

    public boolean c2(nt2 nt2Var) {
        return true;
    }

    @Override // androidx.media3.exoplayer.p
    public boolean d() {
        return this.y0;
    }

    public abstract jt2$a d1(nt2 nt2Var, zr1 zr1Var, MediaCrypto mediaCrypto, float f);

    public boolean d2() {
        return false;
    }

    public final long e1() {
        return this.D0.c;
    }

    public boolean e2() {
        int i = this.s0;
        if (i == 3 || ((this.X && !this.v0) || (this.Y && this.u0))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            m2();
            return false;
        } catch (g e) {
            nn2.i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.a
    public void f0() {
        this.F = null;
        V1(qt2$e.f);
        this.C.clear();
        if (this.m0) {
            F0();
        } else {
            P0();
        }
    }

    public final long f1() {
        return this.D0.b;
    }

    public boolean f2(ip0 ip0Var) {
        return false;
    }

    @Override // androidx.media3.exoplayer.p
    public void g(long j, long j2) throws g {
        boolean z = false;
        if (this.A0) {
            this.A0 = false;
            H1();
        }
        g gVar = this.B0;
        if (gVar != null) {
            this.B0 = null;
            throw gVar;
        }
        try {
            if (this.y0) {
                N1();
                return;
            }
            if (this.F != null || K1(2)) {
                u1();
                if (this.m0) {
                    z15.a("bypassRender");
                    while (x0(j, j2)) {
                    }
                    z15.b();
                } else if (this.O != null) {
                    long jD = U().d();
                    z15.a("drainAndFeed");
                    while (J0(j, j2) && Z1(jD)) {
                    }
                    while (M0() && Z1(jD)) {
                    }
                    z15.b();
                } else {
                    this.C0.d += s0(j);
                    K1(1);
                }
                this.C0.c();
            }
        } catch (MediaCodec$CryptoException e) {
            throw S(e, this.F, f85.X(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            if (!s1(e2)) {
                throw e2;
            }
            x1(e2);
            if ((e2 instanceof MediaCodec$CodecException) && ((MediaCodec$CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                M1();
            }
            mt2 mt2VarE0 = E0(e2, T0());
            throw T(mt2VarE0, this.F, z, mt2VarE0.errorCode == 1101 ? wt3.ERROR_CODE_DECODING_RESOURCES_RECLAIMED : wt3.ERROR_CODE_DECODING_FAILED);
        }
    }

    @Override // androidx.media3.exoplayer.a
    public void g0(boolean z, boolean z2) {
        this.C0 = new fp0();
    }

    public float g1() {
        return this.M;
    }

    public boolean g2(zr1 zr1Var) {
        return false;
    }

    public long h1() {
        return this.I0;
    }

    public abstract int h2(tt2 tt2Var, zr1 zr1Var);

    @Override // androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) throws g {
        if (!this.C.isEmpty()) {
            this.D0 = (qt2$e) this.C.getLast();
        }
        this.C.clear();
        if (z2) {
            this.x0 = false;
            this.y0 = false;
            this.A0 = false;
            if (this.m0) {
                O1();
            } else {
                O0();
            }
            if (this.D0.d.l() > 0) {
                this.z0 = true;
            }
            this.D0.d.c();
        }
    }

    public final p$a i1() {
        return this.J;
    }

    public abstract void j1(ip0 ip0Var);

    public final boolean j2() {
        return k2(this.P);
    }

    public final boolean k1() {
        return this.i0 >= 0;
    }

    public final boolean k2(zr1 zr1Var) throws g {
        if (this.O != null && this.s0 != 3 && getState() != 0) {
            float fV0 = V0(this.N, (zr1) fw3.n(zr1Var), b0());
            float f = this.S;
            if (f == fV0) {
                return true;
            }
            if (fV0 == -1.0f) {
                H0();
                return false;
            }
            if (f == -1.0f && fV0 <= this.w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fV0);
            ((jt2) fw3.n(this.O)).c(bundle);
            this.S = fV0;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.a
    public void l0() {
        try {
            F0();
            M1();
        } finally {
            Y1(null);
        }
    }

    public final boolean l1() {
        if (!this.A.E()) {
            return true;
        }
        long jY = Y();
        return r1(jY, this.A.C()) == r1(jY, this.z.f);
    }

    public final void l2(v vVar) {
        if (this.L0.equals(vVar)) {
            return;
        }
        if (Build$VERSION.SDK_INT >= 31) {
            HashSet hashSet = new HashSet((Collection) vVar);
            HashSet hashSet2 = new HashSet();
            e65 it = this.L0.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!hashSet.remove(str)) {
                    hashSet2.add(str);
                }
            }
            jt2 jt2VarR0 = R0();
            if (jt2VarR0 != null) {
                if (!hashSet2.isEmpty()) {
                    jt2VarR0.g(new ArrayList(hashSet2));
                }
                if (!hashSet.isEmpty()) {
                    jt2VarR0.d(new ArrayList(hashSet));
                }
            }
        }
        this.L0 = vVar;
    }

    public final void m1(zr1 zr1Var) {
        F0();
        String str = zr1Var.o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.A.F(32);
        } else {
            this.A.F(1);
        }
        this.m0 = true;
    }

    public final void m2() throws g {
        tl0 tl0VarD = ((x31) fw3.n(this.I)).d();
        if (tl0VarD instanceof ru1) {
            try {
                ((MediaCrypto) fw3.n(this.K)).setMediaDrmSession(((ru1) tl0VarD).b);
            } catch (MediaCryptoException e) {
                throw S(e, this.F, wt3.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        U1(this.I);
        this.r0 = 0;
        this.s0 = 0;
    }

    public final void n1(nt2 nt2Var, MediaCrypto mediaCrypto) {
        this.V = nt2Var;
        zr1 zr1Var = (zr1) fw3.n(this.F);
        String str = nt2Var.a;
        float fV0 = V0(this.N, zr1Var, b0());
        if (fV0 <= this.w) {
            fV0 = -1.0f;
        }
        long jD = U().d();
        jt2$a jt2_aD1 = d1(nt2Var, zr1Var, mediaCrypto, fV0);
        int i = Build$VERSION.SDK_INT;
        if (i >= 31) {
            qt2$b.a(jt2_aD1, a0());
        }
        try {
            z15.a("createCodec:" + str);
            jt2 jt2VarB = this.t.b(jt2_aD1);
            this.O = jt2VarB;
            this.f0 = jt2VarB.k(new qt2$d(this, null));
            z15.b();
            long jD2 = U().d();
            if (!nt2Var.q(this.s, zr1Var)) {
                nn2.h("MediaCodecRenderer", f85.F("Format exceeds selected codec's capabilities [%s, %s]", zr1.h(zr1Var), str));
            }
            this.S = fV0;
            this.P = zr1Var;
            this.W = A0(str);
            this.X = D0(str);
            this.Y = B0(str);
            this.d0 = C0(nt2Var);
            if (((jt2) fw3.n(this.O)).l()) {
                this.p0 = true;
                this.q0 = 1;
                this.Z = this.W != 0;
            }
            if (getState() == 2) {
                this.g0 = U().d() + 1000;
            }
            this.C0.a++;
            long j = jD2 - jD;
            if (i >= 31 && !this.L0.isEmpty()) {
                ((jt2) fw3.n(R0())).d(new ArrayList((Collection) this.L0));
            }
            y1(str, jt2_aD1, jD2, j);
        } catch (Throwable th) {
            z15.b();
            throw th;
        }
    }

    public final void n2(long j) {
        zr1 zr1Var = (zr1) this.D0.d.j(j);
        if (zr1Var == null && this.F0 && this.Q != null) {
            zr1Var = (zr1) this.D0.d.i();
        }
        if (zr1Var != null) {
            this.G = zr1Var;
        } else if (!this.R || (zr1Var = this.G) == null) {
            return;
        }
        C1((zr1) fw3.n(zr1Var), this.Q);
        this.R = false;
        this.F0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
        if (this.D0.c == -9223372036854775807L) {
            V1(new qt2$e(-9223372036854775807L, j, j2));
            if (this.G0) {
                F1();
                return;
            }
            return;
        }
        if (this.C.isEmpty()) {
            long j3 = this.w0;
            if (j3 != -9223372036854775807L) {
                long j4 = this.E0;
                if (j4 != -9223372036854775807L) {
                }
            }
            V1(new qt2$e(-9223372036854775807L, j, j2));
            if (this.D0.c != -9223372036854775807L) {
                F1();
                return;
            }
            return;
        }
        this.C.add(new qt2$e(this.w0, j, j2));
    }

    public final boolean o1() throws g {
        fw3.s(this.K == null);
        x31 x31Var = this.H;
        tl0 tl0VarD = x31Var.d();
        if (ru1.d && (tl0VarD instanceof ru1)) {
            int state = x31Var.getState();
            if (state == 1) {
                x31$a x31_a = (x31$a) fw3.n(x31Var.c());
                throw S(x31_a, this.F, x31_a.errorCode);
            }
            if (state != 4) {
                return false;
            }
        }
        if (tl0VarD == null) {
            return x31Var.c() != null;
        }
        if (tl0VarD instanceof ru1) {
            ru1 ru1Var = (ru1) tl0VarD;
            try {
                this.K = new MediaCrypto(ru1Var.a, ru1Var.b);
            } catch (MediaCryptoException e) {
                throw S(e, this.F, wt3.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        return true;
    }

    public final boolean p1() {
        return this.m0;
    }

    public final boolean q1(zr1 zr1Var) {
        return this.I == null && g2(zr1Var);
    }

    public final boolean r1(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zr1 zr1Var = this.G;
        return (zr1Var != null && Objects.equals(zr1Var.o, "audio/opus") && wn3.g(j, j2)) ? false : true;
    }

    public final boolean t1() {
        if (this.F == null) {
            return false;
        }
        if (e0() || k1()) {
            return true;
        }
        return this.g0 != -9223372036854775807L && U().d() < this.g0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final void u1() throws g {
        zr1 zr1Var;
        boolean z;
        if (this.O != null || this.m0 || (zr1Var = this.F) == null) {
            return;
        }
        if (q1(zr1Var)) {
            m1(zr1Var);
            return;
        }
        U1(this.I);
        if (this.H == null || o1()) {
            try {
                x31 x31Var = this.H;
                if (x31Var == null || !(x31Var.getState() == 3 || this.H.getState() == 4)) {
                    z = false;
                } else if (this.H.i((String) fw3.n(zr1Var.o))) {
                    z = true;
                } else {
                    z = false;
                }
                v1(this.K, z);
            } catch (qt2$c e) {
                throw S(e, zr1Var, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.K;
        if (mediaCrypto == null || this.O != null) {
            return;
        }
        mediaCrypto.release();
        this.K = null;
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
        if (i == 11) {
            this.J = (p$a) fw3.n((p$a) obj);
            return;
        }
        if (i != 21) {
            if (i != 22) {
                super.v(i, obj);
                return;
            } else {
                l2((v) fw3.n(obj));
                return;
            }
        }
        this.J0 = (b) fw3.n(obj);
        jt2 jt2VarR0 = R0();
        if (jt2VarR0 != null) {
            jt2VarR0.c(this.J0.f());
        }
    }

    public final void v0(MediaFormat mediaFormat) {
        this.J0.b(mediaFormat);
    }

    public final void v1(MediaCrypto mediaCrypto, boolean z) throws qt2$c {
        zr1 zr1Var = (zr1) fw3.n(this.F);
        if (this.T == null) {
            try {
                List listQ0 = Q0(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.T = arrayDeque;
                if (this.v) {
                    arrayDeque.addAll(listQ0);
                } else if (!listQ0.isEmpty()) {
                    this.T.add((nt2) listQ0.get(0));
                }
                this.U = null;
            } catch (yt2$c e) {
                throw new qt2$c(zr1Var, e, z, -49998);
            }
        }
        if (this.T.isEmpty()) {
            throw new qt2$c(zr1Var, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) fw3.n(this.T);
        while (this.O == null) {
            nt2 nt2Var = (nt2) fw3.n((nt2) arrayDeque2.peekFirst());
            if (!w1(zr1Var) || !c2(nt2Var)) {
                return;
            }
            try {
                n1(nt2Var, mediaCrypto);
            } catch (Exception e2) {
                nn2.i("MediaCodecRenderer", "Failed to initialize decoder: " + nt2Var, e2);
                arrayDeque2.removeFirst();
                qt2$c qt2_c = new qt2$c(zr1Var, e2, z, nt2Var);
                x1(qt2_c);
                if (this.U == null) {
                    this.U = qt2_c;
                } else {
                    this.U = qt2$c.access$000(this.U, qt2_c);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.U;
                }
            }
        }
        this.T = null;
    }

    public final void w0() throws g {
        fw3.s(!this.x0);
        bs1 bs1VarW = W();
        this.z.f();
        do {
            this.z.f();
            int iQ0 = q0(bs1VarW, this.z, 0);
            if (iQ0 == -5) {
                B1(bs1VarW);
                return;
            }
            if (iQ0 == -4) {
                if (!this.z.i()) {
                    this.w0 = Math.max(this.w0, this.z.f);
                    if (j() || this.y.l()) {
                        b1().e = this.w0;
                    }
                    if (this.z0) {
                        zr1 zr1Var = (zr1) fw3.n(this.F);
                        this.G = zr1Var;
                        if (Objects.equals(zr1Var.o, "audio/opus") && !this.G.r.isEmpty()) {
                            this.G = this.G.b().d0(wn3.f((byte[]) this.G.r.get(0))).P();
                        }
                        C1(this.G, null);
                        this.z0 = false;
                    }
                    this.z.v();
                    zr1 zr1Var2 = this.G;
                    if (zr1Var2 != null && Objects.equals(zr1Var2.o, "audio/opus")) {
                        if (this.z.h()) {
                            ip0 ip0Var = this.z;
                            ip0Var.b = this.G;
                            j1(ip0Var);
                        }
                        if (wn3.g(Y(), this.z.f)) {
                            this.D.a(this.z, this.G.r);
                        }
                    }
                    if (!l1()) {
                        break;
                    }
                } else {
                    this.x0 = true;
                    b1().e = this.w0;
                    return;
                }
            } else if (iQ0 != -3) {
                mq5.a();
                return;
            } else {
                if (j()) {
                    b1().e = this.w0;
                    return;
                }
                return;
            }
        } while (this.A.z(this.z));
        this.n0 = true;
    }

    public boolean w1(zr1 zr1Var) {
        return true;
    }

    public final boolean x0(long j, long j2) throws g {
        boolean z;
        fw3.s(!this.y0);
        if (this.A.E()) {
            fp fpVar = this.A;
            z = false;
            if (!I1(j, j2, null, fpVar.d, this.i0, 0, fpVar.D(), this.A.B(), r1(Y(), this.A.C()), this.A.i(), (zr1) fw3.n(this.G))) {
                return false;
            }
            E1(this.A.C());
            this.A.f();
        } else {
            z = false;
        }
        if (this.x0) {
            this.y0 = true;
            return z;
        }
        if (this.n0) {
            fw3.s(this.A.z(this.z));
            this.n0 = z;
        }
        if (this.o0) {
            if (this.A.E()) {
                return true;
            }
            F0();
            this.o0 = z;
            u1();
            if (!this.m0) {
                return z;
            }
        }
        w0();
        if (this.A.E()) {
            this.A.v();
        }
        if (this.A.E() || this.x0 || this.o0) {
            return true;
        }
        return z;
    }

    public abstract void x1(Exception exc);

    public abstract mp0 y0(nt2 nt2Var, zr1 zr1Var, zr1 zr1Var2);

    public abstract void y1(String str, jt2$a jt2_a, long j, long j2);

    public final void z0(MediaFormat mediaFormat) {
        if (this.L0.isEmpty()) {
            return;
        }
        b bVarA = b.d(mediaFormat, this.L0).a();
        if (bVarA.equals(this.K0)) {
            return;
        }
        this.K0 = bVarA;
        z1(bVarA);
    }

    public abstract void z1(b bVar);

    public void F1() {
    }

    @Override // androidx.media3.exoplayer.a
    public void m0() {
    }

    @Override // androidx.media3.exoplayer.a
    public void n0() {
    }

    public void D1(long j) {
    }

    public void G1(ip0 ip0Var) {
    }
}
