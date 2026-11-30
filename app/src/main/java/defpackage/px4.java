package defpackage;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.a;
import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class px4 extends a implements Handler$Callback {
    public bq4 A;
    public bq4 B;
    public int C;
    public final Handler D;
    public final ox4 E;
    public final bs1 F;
    public boolean G;
    public boolean H;
    public zr1 I;
    public long J;
    public long K;
    public boolean L;
    public final xl0 s;
    public final ip0 t;
    public cm0 u;
    public final zp4 v;
    public boolean w;
    public int x;
    public xp4 y;
    public aq4 z;

    public px4(ox4 ox4Var, Looper looper, zp4 zp4Var) {
        super(3);
        this.E = (ox4) fw3.n(ox4Var);
        this.D = looper == null ? null : f85.y(looper, this);
        this.v = zp4Var;
        this.s = new xl0();
        this.t = new ip0(1);
        this.F = new bs1();
        this.K = -9223372036854775807L;
        this.J = -9223372036854775807L;
        this.L = false;
    }

    public static boolean C0(zr1 zr1Var) {
        return Objects.equals(zr1Var.o, "application/x-media3-cues");
    }

    private long x0(long j) {
        fw3.s(j != -9223372036854775807L);
        return j - c0();
    }

    public static boolean z0(wp4 wp4Var, long j) {
        return wp4Var != null && wp4Var.d() > 0 && wp4Var.c(wp4Var.d() - 1) > j;
    }

    public final void A0() {
        this.w = true;
        xp4 xp4VarB = this.v.b((zr1) fw3.n(this.I));
        this.y = xp4VarB;
        xp4VarB.d(Y());
    }

    public final void B0(bm0 bm0Var) {
        this.E.l(bm0Var.a);
        this.E.s(bm0Var);
    }

    public final boolean D0(long j) {
        if (this.G || q0(this.F, this.t, 0) != -4) {
            return false;
        }
        if (this.t.i()) {
            this.G = true;
            return false;
        }
        this.t.v();
        ByteBuffer byteBuffer = (ByteBuffer) fw3.n(this.t.d);
        dm0 dm0VarA = this.s.a(this.t.f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.t.f();
        return this.u.a(dm0VarA, j);
    }

    public final void E0() {
        this.z = null;
        this.C = -1;
        bq4 bq4Var = this.A;
        if (bq4Var != null) {
            bq4Var.t();
            this.A = null;
        }
        bq4 bq4Var2 = this.B;
        if (bq4Var2 != null) {
            bq4Var2.t();
            this.B = null;
        }
    }

    public final void F0() {
        E0();
        ((xp4) fw3.n(this.y)).release();
        this.y = null;
        this.x = 0;
    }

    public final void G0(long j) {
        boolean zD0 = D0(j);
        long jD = this.u.d(this.J);
        if (jD == Long.MIN_VALUE && this.G && !zD0) {
            this.H = true;
        }
        if (jD != Long.MIN_VALUE && jD <= j) {
            zD0 = true;
        }
        if (zD0) {
            p pVarB = this.u.b(j);
            long jC = this.u.c(j);
            K0(new bm0(pVarB, x0(jC)));
            this.u.e(jC);
        }
        this.J = j;
    }

    public final void H0(long j) {
        boolean z;
        boolean z2;
        this.J = j;
        if (this.B == null) {
            ((xp4) fw3.n(this.y)).b(j);
            try {
                this.B = (bq4) ((xp4) fw3.n(this.y)).a();
            } catch (yp4 e) {
                y0(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long jW0 = w0();
            z = false;
            while (jW0 <= j) {
                this.C++;
                jW0 = w0();
                z = true;
            }
        } else {
            z = false;
        }
        bq4 bq4Var = this.B;
        if (bq4Var != null) {
            if (bq4Var.i()) {
                if (!z && w0() == Long.MAX_VALUE) {
                    if (this.x == 2) {
                        I0();
                    } else {
                        E0();
                        this.H = true;
                    }
                }
            } else if (bq4Var.b <= j) {
                bq4 bq4Var2 = this.A;
                if (bq4Var2 != null) {
                    bq4Var2.t();
                }
                this.C = bq4Var.a(j);
                this.A = bq4Var;
                this.B = null;
                z = true;
            }
        }
        if (z) {
            fw3.n(this.A);
            K0(new bm0(this.A.b(j), x0(v0(j))));
        }
        if (this.x == 2) {
            return;
        }
        while (!this.G) {
            try {
                aq4 aq4Var = this.z;
                if (aq4Var == null) {
                    aq4Var = (aq4) ((xp4) fw3.n(this.y)).e();
                    if (aq4Var == null) {
                        return;
                    } else {
                        this.z = aq4Var;
                    }
                }
                if (this.x == 1) {
                    aq4Var.n(4);
                    ((xp4) fw3.n(this.y)).c(aq4Var);
                    this.z = null;
                    this.x = 2;
                    return;
                }
                int iQ0 = q0(this.F, aq4Var, 0);
                if (iQ0 == -4) {
                    if (aq4Var.i()) {
                        this.G = true;
                        this.w = false;
                        z2 = false;
                    } else {
                        zr1 zr1Var = this.F.b;
                        if (zr1Var == null) {
                            return;
                        }
                        aq4Var.j = zr1Var.t;
                        aq4Var.v();
                        z2 = this.w & (!aq4Var.k());
                        this.w = z2;
                    }
                    if (!z2) {
                        ((xp4) fw3.n(this.y)).c(aq4Var);
                        this.z = null;
                    }
                } else if (iQ0 == -3) {
                    return;
                }
            } catch (yp4 e2) {
                y0(e2);
                return;
            }
        }
    }

    public final void I0() {
        F0();
        A0();
    }

    public void J0(long j) {
        fw3.s(z());
        this.K = j;
    }

    public final void K0(bm0 bm0Var) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, bm0Var).sendToTarget();
        } else {
            B0(bm0Var);
        }
    }

    @Override // androidx.media3.exoplayer.q
    public int a(zr1 zr1Var) {
        if (C0(zr1Var) || this.v.a(zr1Var)) {
            return q.t(zr1Var.P == 0 ? 4 : 2);
        }
        return vz2.n(zr1Var.o) ? q.t(1) : q.t(0);
    }

    @Override // androidx.media3.exoplayer.p
    public boolean d() {
        return this.H;
    }

    @Override // androidx.media3.exoplayer.a
    public void f0() {
        this.I = null;
        this.K = -9223372036854775807L;
        u0();
        this.J = -9223372036854775807L;
        if (this.y != null) {
            F0();
        }
    }

    @Override // androidx.media3.exoplayer.p
    public void g(long j, long j2) {
        if (z()) {
            long j3 = this.K;
            if (j3 != -9223372036854775807L && j >= j3) {
                E0();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        if (C0((zr1) fw3.n(this.I))) {
            fw3.n(this.u);
            G0(j);
        } else {
            t0();
            H0(j);
        }
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            B0((bm0) message.obj);
            return true;
        }
        mq5.a();
        return false;
    }

    @Override // androidx.media3.exoplayer.a
    public void i0(long j, boolean z, boolean z2) {
        this.J = j;
        cm0 cm0Var = this.u;
        if (cm0Var != null) {
            cm0Var.clear();
        }
        u0();
        this.G = false;
        this.H = false;
        this.K = -9223372036854775807L;
        zr1 zr1Var = this.I;
        if (zr1Var == null || C0(zr1Var)) {
            return;
        }
        if (this.x != 0) {
            I0();
            return;
        }
        E0();
        xp4 xp4Var = (xp4) fw3.n(this.y);
        xp4Var.flush();
        xp4Var.d(Y());
    }

    @Override // androidx.media3.exoplayer.p
    public boolean isReady() {
        zr1 zr1Var = this.I;
        if (zr1Var == null) {
            return true;
        }
        if (!C0((zr1) fw3.n(zr1Var))) {
            return !this.H && (!this.G || z0(this.A, this.J) || z0(this.B, this.J) || this.z == null);
        }
        if (((cm0) fw3.n(this.u)).d(this.J) != Long.MIN_VALUE) {
            return true;
        }
        try {
            w();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.a
    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
        zr1 zr1Var = zr1VarArr[0];
        this.I = zr1Var;
        if (C0(zr1Var)) {
            this.u = this.I.M == 1 ? new fx2() : new p54();
            return;
        }
        t0();
        if (this.y != null) {
            this.x = 1;
        } else {
            A0();
        }
    }

    public final void t0() {
        fw3.x(this.L || Objects.equals(this.I.o, "application/cea-608") || Objects.equals(this.I.o, "application/x-mp4-cea-608") || Objects.equals(this.I.o, "application/cea-708"), "Legacy decoding is disabled, can't handle %s samples (expected %s).", this.I.o, "application/x-media3-cues");
    }

    public final void u0() {
        K0(new bm0(p.of(), x0(this.J)));
    }

    public final long v0(long j) {
        int iA = this.A.a(j);
        if (iA == 0 || this.A.d() == 0) {
            return this.A.b;
        }
        bq4 bq4Var = this.A;
        return iA == -1 ? bq4Var.c(bq4Var.d() - 1) : bq4Var.c(iA - 1);
    }

    public final long w0() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        fw3.n(this.A);
        if (this.C >= this.A.d()) {
            return Long.MAX_VALUE;
        }
        return this.A.c(this.C);
    }

    public final void y0(yp4 yp4Var) {
        nn2.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, yp4Var);
        u0();
        I0();
    }

    public px4(ox4 ox4Var, Looper looper) {
        this(ox4Var, looper, zp4.a);
    }
}
