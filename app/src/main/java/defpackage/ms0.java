package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer$a;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import com.iflytek.sparkchain.utils.DataUtil;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ms0 implements eh {
    public static final AtomicInteger f0 = new AtomicInteger();
    public zt3 A;
    public boolean B;
    public long C;
    public long D;
    public long E;
    public long F;
    public int G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public vk V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final og b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public final q90 d;
    public long d0;
    public final b45 e;
    public Handler e0;
    public final k05 f;
    public final j05 g;
    public final p h;
    public final ArrayDeque i;
    public final boolean j;
    public int k;
    public ms0$c l;
    public final ms0$j m;
    public final ms0$j n;
    public final ExoPlayer$a o;
    public dv3 p;
    public eh$d q;
    public ms0$g r;
    public ms0$g s;
    public mg t;
    public lg u;
    public lg$f v;
    public kg w;
    public gf x;
    public ms0$i y;
    public ms0$i z;

    public ms0(ms0$f ms0_f) {
        this.a = ms0$f.a(ms0_f) == null ? null : ms0$f.a(ms0_f).getApplicationContext();
        this.x = gf.i;
        this.b = ms0$f.b(ms0_f);
        this.c = ms0$f.c(ms0_f);
        this.j = ms0$f.d(ms0_f);
        this.k = 0;
        this.u = ms0$f.e(ms0_f);
        q90 q90Var = new q90();
        this.d = q90Var;
        b45 b45Var = new b45();
        this.e = b45Var;
        this.f = new k05();
        this.g = new j05();
        this.h = p.of(b45Var, q90Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new vk(0, BitmapDescriptorFactory.HUE_RED);
        zt3 zt3Var = zt3.d;
        this.z = new ms0$i(zt3Var, 0L, 0L, null);
        this.A = zt3Var;
        this.B = false;
        this.i = new ArrayDeque();
        this.m = new ms0$j();
        this.n = new ms0$j();
        this.o = ms0$f.f(ms0_f);
        this.X = (Build$VERSION.SDK_INT < 34 || ms0$f.a(ms0_f) == null) ? -1 : V(ms0$f.a(ms0_f));
    }

    public static /* synthetic */ void C(ms0 ms0Var) {
        eh$d eh_d = ms0Var.q;
        if (eh_d != null) {
            eh_d.j();
        }
    }

    public static /* synthetic */ void D(ms0 ms0Var) {
        ms0Var.k0();
    }

    public static /* synthetic */ ms0$c E(ms0 ms0Var) {
        return ms0Var.l;
    }

    public static /* synthetic */ eh$d F(ms0 ms0Var) {
        return ms0Var.q;
    }

    public static /* synthetic */ boolean G(ms0 ms0Var) {
        return ms0Var.R;
    }

    public static /* synthetic */ boolean H(ms0 ms0Var) {
        return ms0Var.P;
    }

    public static /* synthetic */ boolean I(ms0 ms0Var, boolean z) {
        ms0Var.Q = z;
        return z;
    }

    public static /* synthetic */ ms0$g J(ms0 ms0Var) {
        return ms0Var.s;
    }

    public static /* synthetic */ kg K(ms0 ms0Var) {
        return ms0Var.w;
    }

    public static /* synthetic */ long L(ms0 ms0Var) {
        return ms0Var.Z;
    }

    public static /* synthetic */ AtomicInteger M() {
        return f0;
    }

    public static /* synthetic */ boolean N() {
        return e0();
    }

    public static int V(Context context) {
        return p0(context.getDeviceId());
    }

    public static int Y(int i, ByteBuffer byteBuffer) {
        if (i == 20) {
            return wn3.h(byteBuffer);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM = q23.m(f85.O(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    ce4.a();
                    return 0;
                case 10:
                    return DataUtil.SIZE_1K;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iB = r1.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return r1.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return DataUtil.SIZE_1K;
                        case 17:
                            return v1.f(byteBuffer);
                        case 18:
                            break;
                        default:
                            ih2.a("Unexpected audio encoding: ", i);
                            return 0;
                    }
                    break;
            }
            return r1.e(byteBuffer);
        }
        return n41.g(byteBuffer);
    }

    public static int Z(int i) {
        int iB = qd1.b(i);
        fw3.s(iB != -2147483647);
        return iB;
    }

    public static boolean e0() {
        return f0.get() > 0;
    }

    public static int p0(int i) {
        if (i == 0 || i == -1) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.eh
    public void A() {
        fw3.s(this.S);
        if (this.Y) {
            return;
        }
        this.Y = true;
        n0();
    }

    @Override // defpackage.eh
    public void B(boolean z) {
        this.B = z;
        r0(x0() ? zt3.d : this.A);
    }

    public final void O(long j) {
        zt3 zt3VarA;
        if (x0()) {
            zt3VarA = zt3.d;
        } else {
            zt3VarA = v0() ? this.b.a(this.A) : zt3.d;
            this.A = zt3VarA;
        }
        zt3 zt3Var = zt3VarA;
        this.B = v0() ? this.b.e(this.B) : false;
        this.i.add(new ms0$i(zt3Var, Math.max(0L, j), ms0$g.l(this.s, b0()), null));
        u0();
        eh$d eh_d = this.q;
        if (eh_d != null) {
            eh_d.e(this.B);
        }
    }

    public final long P(long j) {
        while (!this.i.isEmpty() && j >= ((ms0$i) this.i.getFirst()).c) {
            this.z = (ms0$i) this.i.remove();
        }
        ms0$i ms0_i = this.z;
        long j2 = j - ms0_i.c;
        long jD0 = f85.d0(j2, ms0_i.a.a);
        if (!this.i.isEmpty()) {
            ms0$i ms0_i2 = this.z;
            return ms0_i2.b + jD0 + ms0_i2.d;
        }
        long jB = this.b.b(j2);
        ms0$i ms0_i3 = this.z;
        long j3 = ms0_i3.b + jB;
        ms0_i3.d = jB - jD0;
        return j3;
    }

    public final long Q(long j) {
        long jD = this.b.d();
        long jL = j + ms0$g.l(this.s, jD);
        long j2 = this.c0;
        if (jD > j2) {
            long jL2 = ms0$g.l(this.s, jD - j2);
            this.c0 = jD;
            c0(jL2);
        }
        return jL;
    }

    public final kg R(lg$g lg_g) throws eh$c {
        try {
            return this.u.l(lg_g);
        } catch (lg$e e) {
            eh$c eh_c = new eh$c(0, lg_g.b, lg_g.c, lg_g.a, lg_g.f, ms0$g.c(this.s), lg_g.e, e);
            eh$d eh_d = this.q;
            if (eh_d == null) {
                throw eh_c;
            }
            eh_d.f(eh_c);
            throw eh_c;
        }
    }

    public final kg S() throws eh$c {
        try {
            return R(ms0$g.b(this.s));
        } catch (eh$c e) {
            if (ms0$g.b(this.s).f > 1000000) {
                lg$g lg_gL = ms0$g.b(this.s).a().o(wt3.CUSTOM_ERROR_CODE_BASE).l();
                try {
                    kg kgVarR = R(lg_gL);
                    this.s = ms0$g.e(this.s, lg_gL);
                    return kgVarR;
                } catch (eh$c e2) {
                    e.addSuppressed(e2);
                    i0();
                    throw e;
                }
            }
            i0();
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    public final void T(long j) throws eh$f {
        eh$d eh_d;
        if (this.N == null || this.n.b()) {
            return;
        }
        int iRemaining = this.N.remaining();
        boolean z = true;
        try {
            boolean zM = this.w.m(this.N, this.M, j);
            this.Z = SystemClock.elapsedRealtime();
            this.n.a();
            if (this.w.p()) {
                if (this.F > 0) {
                    this.b0 = false;
                }
                if (this.R && (eh_d = this.q) != null && !zM && !this.b0) {
                    eh_d.h();
                }
            }
            if (ms0$g.g(this.s)) {
                this.E += (long) (iRemaining - this.N.remaining());
            }
            if (zM) {
                if (!ms0$g.g(this.s)) {
                    fw3.s(this.N == this.L);
                    this.F += ((long) this.G) * ((long) this.M);
                }
                this.N = null;
            }
        } catch (kg$b e) {
            if (!e.isRecoverable) {
                z = false;
            } else if (b0() <= 0) {
                if (this.w.p()) {
                    i0();
                } else {
                    z = false;
                }
            }
            eh$f eh_f = new eh$f(e.errorCode, ms0$g.c(this.s), z);
            eh$d eh_d2 = this.q;
            if (eh_d2 != null) {
                eh_d2.f(eh_f);
            }
            if (e.isRecoverable) {
                throw eh_f;
            }
            this.n.c(eh_f);
        }
    }

    public final boolean U() throws eh$f {
        ByteBuffer byteBuffer;
        if (!this.t.g()) {
            T(Long.MIN_VALUE);
            return this.N == null;
        }
        this.t.i();
        m0(Long.MIN_VALUE);
        return this.t.f() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    public final lg$c W(zr1 zr1Var) {
        return X(zr1Var, -1);
    }

    public final lg$c X(zr1 zr1Var, int i) {
        return new lg$c$a(zr1Var).l(this.x).n(this.c).p(this.j).o(this.k != 0).s(this.W).m(this.T).q(this.Y).r(i).t(this.X).k();
    }

    @Override // defpackage.eh
    public boolean a(zr1 zr1Var) {
        return l(zr1Var) != 0;
    }

    public final long a0() {
        return ms0$g.g(this.s) ? this.C / ((long) ms0$g.j(this.s)) : this.D;
    }

    @Override // defpackage.eh
    public zt3 b() {
        return this.A;
    }

    public final long b0() {
        return ms0$g.g(this.s) ? f85.k(this.E, ms0$g.k(this.s)) : this.F;
    }

    @Override // defpackage.eh
    public void c(zt3 zt3Var) {
        this.A = new zt3(f85.m(zt3Var.a, 0.1f, 8.0f), f85.m(zt3Var.b, 0.1f, 8.0f));
        if (x0()) {
            q0();
        } else {
            r0(zt3Var);
        }
    }

    public final void c0(long j) {
        this.d0 += j;
        Handler handler = this.e0;
        if (handler == null) {
            handler = new Handler(Looper.myLooper());
            this.e0 = handler;
        }
        handler.removeCallbacksAndMessages(null);
        this.e0.postDelayed(new ls0(this), 100L);
    }

    @Override // defpackage.eh
    public boolean d() {
        if (g0()) {
            return this.O && !i();
        }
        return true;
    }

    public final boolean d0(long j) {
        return j > f85.E(this.w.h(), ((kg) fw3.n(this.w)).j());
    }

    @Override // defpackage.eh
    public void e(int i, int i2) {
        ms0$g ms0_g;
        kg kgVar = this.w;
        if (kgVar == null || !kgVar.p() || (ms0_g = this.s) == null || !ms0$g.b(ms0_g).k) {
            return;
        }
        this.w.e(i, i2);
    }

    @Override // defpackage.eh
    public void f(float f) {
        if (this.K != f) {
            this.K = f;
            t0();
        }
    }

    public final boolean f0() {
        if (this.m.b()) {
            return false;
        }
        this.w = S();
        ms0$c ms0_c = new ms0$c(this, ms0$g.b(this.s), null);
        this.l = ms0_c;
        this.w.o(ms0_c);
        ExoPlayer$a exoPlayer$a = this.o;
        if (exoPlayer$a != null) {
            exoPlayer$a.F(this.w.p());
        }
        if (this.w.p() && ms0$g.b(this.s).k) {
            this.w.e(ms0$g.c(this.s).J, ms0$g.c(this.s).K);
        }
        dv3 dv3Var = this.p;
        if (dv3Var != null) {
            this.w.g(dv3Var);
        }
        t0();
        int i = this.V.a;
        if (i != 0) {
            this.w.k(i);
            this.w.n(this.V.b);
        }
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.w.setPreferredDevice(audioDeviceInfo);
        }
        this.I = true;
        int iR = this.w.r();
        boolean z = iR != this.T;
        this.T = iR;
        eh$d eh_d = this.q;
        if (eh_d != null) {
            eh_d.d(ms0$g.d(this.s));
            if (z) {
                this.U = true;
                ms0$g ms0_g = this.s;
                this.s = ms0$g.e(ms0_g, ms0$g.b(ms0_g).a().n(this.T).l());
                ms0$g ms0_g2 = this.r;
                if (ms0_g2 != null) {
                    this.r = ms0$g.e(ms0_g2, ms0$g.b(ms0_g2).a().n(this.T).l());
                }
                this.q.b(this.T);
            }
        }
        return true;
    }

    @Override // defpackage.eh
    public void flush() {
        if (g0()) {
            o0();
            this.l = null;
            ms0$g ms0_g = this.r;
            if (ms0_g != null) {
                this.s = ms0_g;
                this.r = null;
            }
            f0.incrementAndGet();
            this.w.release();
            this.w = null;
        }
        this.n.a();
        this.m.a();
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            ((Handler) fw3.n(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // defpackage.eh
    public void g(dv3 dv3Var) {
        this.p = dv3Var;
    }

    public final boolean g0() {
        return this.w != null;
    }

    @Override // defpackage.eh
    public void h(jc0 jc0Var) {
        this.u.h(jc0Var);
    }

    public final void h0() {
        if (this.v != null || this.a == null) {
            return;
        }
        ks0 ks0Var = new ks0(this);
        this.v = ks0Var;
        this.u.j(ks0Var);
    }

    @Override // defpackage.eh
    public boolean i() {
        if (g0()) {
            return !(this.w.p() && this.Q) && d0(b0());
        }
        return false;
    }

    public final void i0() {
        if (ms0$g.b(this.s).e) {
            this.a0 = true;
        }
    }

    @Override // defpackage.eh
    public void j(int i) {
        if (this.U) {
            if (this.T != i) {
                return;
            } else {
                this.U = false;
            }
        }
        if (this.T != i) {
            this.T = i;
            this.S = i != 0;
            n0();
        }
    }

    public final ByteBuffer j0(ByteBuffer byteBuffer) {
        if (ms0$g.g(this.s)) {
            int iE = (int) f85.E(f85.O0(20L), ms0$g.b(this.s).b);
            long jB0 = b0();
            if (jB0 < iE) {
                return fq3.a(byteBuffer, ms0$g.b(this.s).a, ms0$g.k(this.s), (int) jB0, iE);
            }
        }
        return byteBuffer;
    }

    @Override // defpackage.eh
    public long k() {
        if (g0()) {
            return ms0$g.g(this.s) ? ms0$g.l(this.s, this.w.q()) : f85.a1(this.w.q(), 1000000L, Z(ms0$g.b(this.s).a), RoundingMode.DOWN);
        }
        return -9223372036854775807L;
    }

    public final void k0() {
        if (this.d0 >= 300000) {
            this.q.g();
            this.d0 = 0L;
        }
    }

    @Override // defpackage.eh
    public int l(zr1 zr1Var) {
        boolean z;
        if (f85.E0(zr1Var.I)) {
            boolean zW0 = w0(zr1Var.I);
            if (!zW0 || zr1Var.I == 4) {
                z = false;
            } else {
                zr1Var = zr1Var.b().s0(4).P();
                z = true;
            }
            if (!zW0 && zr1Var.I != 2) {
                zr1Var = zr1Var.b().s0(2).P();
                z = true;
            }
        } else {
            z = false;
        }
        int i = this.u.k(W(zr1Var)).d;
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    public final void l0() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.w.p()) {
            this.Q = false;
        }
        this.w.stop();
    }

    @Override // defpackage.eh
    public void m(int i) {
        fw3.s(true);
        this.k = i;
    }

    public final void m0(long j) throws eh$f {
        T(j);
        if (this.N != null) {
            return;
        }
        if (!this.t.g()) {
            ByteBuffer byteBuffer = this.L;
            if (byteBuffer != null) {
                s0(byteBuffer);
                T(j);
                return;
            }
            return;
        }
        while (!this.t.f()) {
            do {
                ByteBuffer byteBufferE = this.t.e();
                if (byteBufferE.hasRemaining()) {
                    s0(byteBufferE);
                    T(j);
                } else {
                    ByteBuffer byteBuffer2 = this.L;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.t.j(this.L);
                    }
                }
            } while (this.N == null);
            return;
        }
    }

    @Override // defpackage.eh
    public void n() {
        if (this.Y) {
            this.Y = false;
            n0();
        }
    }

    public final void n0() {
        ms0$g ms0_g = this.s;
        if (ms0_g != null) {
            ms0$g ms0_g2 = this.r;
            if (ms0_g2 != null) {
                this.s = ms0_g2;
                this.r = null;
                ms0_g = ms0_g2;
            }
            try {
                this.s = new ms0$g(ms0$g.c(this.s), ms0$g.i(this.s), ms0$g.j(this.s), ms0$g.k(this.s), this.u.i(W(ms0$g.i(ms0_g))), ms0$g.a(this.s), null);
            } catch (lg$b e) {
                d43.a(new eh$b(e, ms0$g.c(this.s)));
                return;
            }
        }
        flush();
    }

    @Override // defpackage.eh
    public void o(gf gfVar) {
        if (this.x.equals(gfVar)) {
            return;
        }
        this.x = gfVar;
        if (this.Y) {
            return;
        }
        n0();
    }

    public final void o0() {
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.b0 = false;
        this.G = 0;
        this.z = new ms0$i(this.A, 0L, 0L, null);
        this.J = 0L;
        this.y = null;
        this.i.clear();
        this.L = null;
        this.M = 0;
        this.N = null;
        this.P = false;
        this.O = false;
        this.Q = false;
        this.e.p();
        u0();
    }

    @Override // defpackage.eh
    public void p(eh$d eh_d) {
        this.q = eh_d;
    }

    @Override // defpackage.eh
    public void pause() {
        this.R = false;
        if (g0()) {
            this.w.pause();
        }
    }

    @Override // defpackage.eh
    public void play() {
        this.R = true;
        if (g0()) {
            this.w.play();
        }
    }

    @Override // defpackage.eh
    public void q(vk vkVar) {
        if (this.V.equals(vkVar)) {
            return;
        }
        int i = vkVar.a;
        float f = vkVar.b;
        kg kgVar = this.w;
        if (kgVar != null) {
            if (this.V.a != i) {
                kgVar.k(i);
            }
            if (i != 0) {
                this.w.n(f);
            }
        }
        this.V = vkVar;
    }

    public final void q0() {
        if (g0()) {
            this.w.c(this.A);
            this.A = this.w.b();
        }
    }

    @Override // defpackage.eh
    public void r(int i) {
        int iP0 = p0(i);
        if (this.X == iP0) {
            return;
        }
        this.X = iP0;
        n0();
    }

    public final void r0(zt3 zt3Var) {
        ms0$i ms0_i = new ms0$i(zt3Var, -9223372036854775807L, -9223372036854775807L, null);
        if (g0()) {
            this.y = ms0_i;
        } else {
            this.z = ms0_i;
        }
    }

    @Override // defpackage.eh
    public void release() {
        this.u.release();
    }

    @Override // defpackage.eh
    public void reset() {
        flush();
        e65 it = this.h.iterator();
        while (it.hasNext()) {
            ((ng) it.next()).reset();
        }
        this.f.reset();
        this.g.reset();
        mg mgVar = this.t;
        if (mgVar != null) {
            mgVar.k();
        }
        this.R = false;
        this.a0 = false;
    }

    @Override // defpackage.eh
    public void s(zr1 zr1Var, int i, int[] iArr) throws eh$b {
        mg mgVar;
        zr1 zr1Var2;
        int i2;
        int iI0;
        h0();
        if ("audio/raw".equals(zr1Var.o)) {
            fw3.d(f85.E0(zr1Var.I));
            int iI1 = f85.i0(zr1Var.I, zr1Var.G);
            p$a p_a = new p$a();
            p_a.l(this.h);
            if (w0(zr1Var.I)) {
                p_a.j(this.g);
            } else {
                p_a.j(this.f);
                p_a.k(this.b.c());
            }
            mgVar = new mg(p_a.n());
            if (mgVar.equals(this.t)) {
                mgVar = this.t;
            }
            this.e.q(zr1Var.J, zr1Var.K);
            this.d.o(iArr);
            try {
                ng$a ng_aA = mgVar.a(new ng$a(zr1Var));
                zr1 zr1VarP = zr1Var.b().s0(ng_aA.c).z0(ng_aA.a).T(ng_aA.b).P();
                iI0 = f85.i0(ng_aA.c, ng_aA.b);
                i2 = iI1;
                zr1Var2 = zr1VarP;
            } catch (ng$c e) {
                throw new eh$b(e, zr1Var);
            }
        } else {
            mgVar = new mg(p.of());
            zr1Var2 = zr1Var;
            i2 = -1;
            iI0 = -1;
        }
        mg mgVar2 = mgVar;
        if (i == 0) {
            i = -1;
        }
        lg$c lg_cX = X(zr1Var2, i);
        try {
            lg$g lg_gI = this.u.i(lg_cX);
            if (lg_gI.a == 0) {
                throw new eh$b("Invalid output encoding (isOffload=" + lg_gI.e + ")", lg_cX.a);
            }
            if (lg_gI.c == 0) {
                throw new eh$b("Invalid output channel config (isOffload=" + lg_gI.e + ")", lg_cX.a);
            }
            this.a0 = false;
            ms0$g ms0_g = new ms0$g(zr1Var, zr1Var2, i2, iI0, lg_gI, mgVar2, null);
            if (g0()) {
                this.r = ms0_g;
            } else {
                this.s = ms0_g;
            }
        } catch (lg$b e2) {
            throw new eh$b(e2, zr1Var);
        }
    }

    public final void s0(ByteBuffer byteBuffer) {
        fw3.s(this.N == null);
        if (byteBuffer.hasRemaining()) {
            this.N = j0(byteBuffer);
        }
    }

    @Override // defpackage.eh
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.W = audioDeviceInfo;
        kg kgVar = this.w;
        if (kgVar != null) {
            kgVar.setPreferredDevice(audioDeviceInfo);
        }
    }

    @Override // defpackage.eh
    public boolean t(ByteBuffer byteBuffer, long j, int i) throws eh$f, eh$c {
        ByteBuffer byteBuffer2 = this.L;
        fw3.d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.r != null) {
            if (!U()) {
                return false;
            }
            if (ms0$g.f(this.r, this.s)) {
                this.s = this.r;
                this.r = null;
                kg kgVar = this.w;
                if (kgVar != null && kgVar.p() && ms0$g.b(this.s).k) {
                    this.w.l();
                    this.w.e(ms0$g.c(this.s).J, ms0$g.c(this.s).K);
                    this.b0 = true;
                }
            } else {
                l0();
                if (i()) {
                    return false;
                }
                flush();
            }
            O(j);
        }
        if (!g0()) {
            try {
                if (!f0()) {
                    return false;
                }
            } catch (eh$c e) {
                if (e.isRecoverable) {
                    throw e;
                }
                this.m.c(e);
                return false;
            }
        }
        this.m.a();
        if (this.I) {
            this.J = Math.max(0L, j);
            this.H = false;
            this.I = false;
            if (x0()) {
                q0();
            }
            O(j);
            if (this.R) {
                play();
            }
        }
        if (this.L == null) {
            fw3.d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!ms0$g.g(this.s) && this.G == 0) {
                int iY = Y(ms0$g.b(this.s).a, byteBuffer);
                this.G = iY;
                if (iY == 0) {
                    return true;
                }
            }
            if (this.y != null) {
                if (!U()) {
                    return false;
                }
                O(j);
                this.y = null;
            }
            long jH = this.J + ms0$g.h(this.s, a0() - this.e.o());
            if (!this.H && Math.abs(jH - j) > 200000) {
                eh$d eh_d = this.q;
                if (eh_d != null) {
                    eh_d.f(new eh$e(j, jH));
                }
                this.H = true;
            }
            if (this.H) {
                if (!U()) {
                    return false;
                }
                long j2 = j - jH;
                this.J += j2;
                this.H = false;
                O(j);
                eh$d eh_d2 = this.q;
                if (eh_d2 != null && j2 != 0) {
                    eh_d2.k();
                }
            }
            if (ms0$g.g(this.s)) {
                this.C += (long) byteBuffer.remaining();
            } else {
                this.D += ((long) this.G) * ((long) i);
            }
            this.L = byteBuffer;
            this.M = i;
        }
        m0(j);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        if (!this.w.i()) {
            return false;
        }
        nn2.h("DefaultAudioSink", "Resetting stalled audio output");
        flush();
        return true;
    }

    public final void t0() {
        if (g0()) {
            this.w.f(this.K);
        }
    }

    @Override // defpackage.eh
    public void u() {
        if (!this.O && g0() && U()) {
            l0();
            this.O = true;
        }
    }

    public final void u0() {
        mg mgVarA = ms0$g.a(this.s);
        this.t = mgVarA;
        mgVarA.b();
    }

    @Override // defpackage.eh
    public void v(lg lgVar) {
        if (lgVar.equals(this.u)) {
            return;
        }
        this.u.release();
        this.u = lgVar;
        lg$f lg_f = this.v;
        if (lg_f != null) {
            lgVar.j(lg_f);
        }
        n0();
    }

    public final boolean v0() {
        return (this.Y || !ms0$g.g(this.s) || w0(ms0$g.c(this.s).I)) ? false : true;
    }

    @Override // defpackage.eh
    public jg w(zr1 zr1Var) {
        if (this.a0) {
            return jg.d;
        }
        lg$d lg_dK = this.u.k(W(zr1Var));
        return new jg$b().e(lg_dK.a).f(lg_dK.b).g(lg_dK.c).d();
    }

    public final boolean w0(int i) {
        return this.c && f85.D0(i);
    }

    @Override // defpackage.eh
    public long x(boolean z) {
        if (!g0() || this.I) {
            return Long.MIN_VALUE;
        }
        return Q(P(Math.min(this.w.h(), ms0$g.l(this.s, b0()))));
    }

    public final boolean x0() {
        ms0$g ms0_g = this.s;
        return ms0_g != null && ms0$g.b(ms0_g).j;
    }

    @Override // defpackage.eh
    public void z() {
        this.H = true;
    }

    public /* synthetic */ ms0(ms0$f ms0_f, ms0$a ms0_a) {
        this(ms0_f);
    }
}
