package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.services.core.AMapException;
import defpackage.ai0;
import defpackage.cv2$b;
import defpackage.dq;
import defpackage.dv3;
import defpackage.e25;
import defpackage.eu2$g;
import defpackage.f85;
import defpackage.gf;
import defpackage.h9;
import defpackage.i3$a;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.iz4$c;
import defpackage.jc0;
import defpackage.k54;
import defpackage.ke4;
import defpackage.kh4;
import defpackage.kp4;
import defpackage.kv3;
import defpackage.l54;
import defpackage.l95;
import defpackage.lm2;
import defpackage.m25;
import defpackage.m25$a;
import defpackage.mz1;
import defpackage.n25;
import defpackage.nn2;
import defpackage.rc1;
import defpackage.rf;
import defpackage.rf$a;
import defpackage.rn0;
import defpackage.rp3;
import defpackage.sc1;
import defpackage.tc1;
import defpackage.uc1;
import defpackage.ud4;
import defpackage.vc1;
import defpackage.vu2;
import defpackage.vu2$a;
import defpackage.vz2;
import defpackage.wt3;
import defpackage.wu2;
import defpackage.wx2;
import defpackage.wx2$a;
import defpackage.x31$a;
import defpackage.xc1;
import defpackage.xm;
import defpackage.xt3;
import defpackage.yd4;
import defpackage.yt3;
import defpackage.z15;
import defpackage.zr1;
import defpackage.zt3;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i implements Handler$Callback, vu2$a, m25$a, n$d, e$a, o$a, rf$a, l95 {
    public static final long n0 = f85.r1(10000);
    public final boolean A;
    public final rf B;
    public final boolean C;
    public yd4 D;
    public yd4 F;
    public boolean G;
    public boolean H;
    public i$h I;
    public int J;
    public xt3 K;
    public i$e L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public i$h Y;
    public long Z;
    public final l54[] a;
    public final q[] b;
    public final boolean[] c;
    public long c0;
    public final m25 d;
    public int d0;
    public final n25 e;
    public boolean e0;
    public final j f;
    public g f0;
    public final xm g;
    public long g0;
    public final mz1 h;
    public final yt3 i;
    public ExoPlayer$c i0;
    public final Looper j;
    public final iz4$c k;
    public final iz4$b l;
    public boolean l0;
    public final long m;
    public final boolean n;
    public final e o;
    public final ArrayList p;
    public final jc0 q;
    public final i$f r;
    public final m s;
    public final n t;
    public final lm2 u;
    public final long v;
    public final dv3 w;
    public final boolean x;
    public final h9 y;
    public final mz1 z;
    public long k0 = -9223372036854775807L;
    public float m0 = 1.0f;
    public ud4 E = ud4.j;
    public long h0 = -9223372036854775807L;
    public long Q = -9223372036854775807L;
    public iz4 j0 = iz4.a;

    public i(Context context, p[] pVarArr, p[] pVarArr2, m25 m25Var, n25 n25Var, j jVar, xm xmVar, int i, boolean z, h9 h9Var, yd4 yd4Var, lm2 lm2Var, long j, boolean z2, boolean z3, Looper looper, jc0 jc0Var, i$f i_f, dv3 dv3Var, yt3 yt3Var, ExoPlayer$c exoPlayer$c, l95 l95Var, boolean z4) {
        this.r = i_f;
        this.d = m25Var;
        this.e = n25Var;
        this.f = jVar;
        this.g = xmVar;
        this.S = i;
        this.T = z;
        this.D = yd4Var;
        this.u = lm2Var;
        this.v = j;
        this.g0 = j;
        this.N = z2;
        this.x = z3;
        this.q = jc0Var;
        this.w = dv3Var;
        this.i0 = exoPlayer$c;
        this.y = h9Var;
        this.C = z4;
        this.m = jVar.f(dv3Var);
        this.n = jVar.d(dv3Var);
        xt3 xt3VarK = xt3.k(n25Var);
        this.K = xt3VarK;
        this.L = new i$e(xt3VarK);
        this.b = new q[pVarArr.length];
        this.c = new boolean[pVarArr.length];
        q$a q_aD = m25Var.d();
        this.a = new l54[pVarArr.length];
        boolean z5 = false;
        for (int i2 = 0; i2 < pVarArr.length; i2++) {
            pVarArr[i2].I(i2, dv3Var, jc0Var);
            this.b[i2] = pVarArr[i2].J();
            if (q_aD != null) {
                this.b[i2].K(q_aD);
            }
            p pVar = pVarArr2[i2];
            if (pVar != null) {
                pVar.I(i2, dv3Var, jc0Var);
                z5 = true;
            }
            this.a[i2] = new l54(pVarArr[i2], pVarArr2[i2], i2);
        }
        this.A = z5;
        this.o = new e(this, jc0Var);
        this.p = new ArrayList();
        this.k = new iz4$c();
        this.l = new iz4$b();
        m25Var.e(this, xmVar);
        this.e0 = true;
        mz1 mz1VarC = jc0Var.c(looper, null);
        this.z = mz1VarC;
        this.s = new m(h9Var, mz1VarC, new tc1(this), exoPlayer$c);
        this.t = new n(this, h9Var, mz1VarC, dv3Var);
        yt3 yt3Var2 = yt3Var == null ? new yt3() : yt3Var;
        this.i = yt3Var2;
        Looper looperA = yt3Var2.a();
        this.j = looperA;
        mz1 mz1VarC2 = jc0Var.c(looperA, this);
        this.h = mz1VarC2;
        this.B = new rf(context, looperA, this);
        mz1VarC2.e(35, new uc1(this, l95Var)).a();
    }

    public static void S0(iz4 iz4Var, i$d i_d, iz4$c iz4_c, iz4$b iz4_b) {
        int i = iz4Var.n(iz4Var.h(i_d.d, iz4_b).c, iz4_c).o;
        Object obj = iz4Var.g(i, iz4_b, true).b;
        long j = iz4_b.d;
        i_d.b(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    public static boolean T0(i$d i_d, iz4 iz4Var, iz4 iz4Var2, int i, boolean z, iz4$c iz4_c, iz4$b iz4_b) {
        Object obj = i_d.d;
        if (obj == null) {
            Pair pairW0 = W0(iz4Var, new i$h(i_d.a.g(), i_d.a.c(), i_d.a.e() == Long.MIN_VALUE ? -9223372036854775807L : f85.O0(i_d.a.e())), false, i, z, iz4_c, iz4_b);
            if (pairW0 == null) {
                return false;
            }
            i_d.b(iz4Var.b(pairW0.first), ((Long) pairW0.second).longValue(), pairW0.first);
            if (i_d.a.e() == Long.MIN_VALUE) {
                S0(iz4Var, i_d, iz4_c, iz4_b);
            }
            return true;
        }
        int iB = iz4Var.b(obj);
        if (iB == -1) {
            return false;
        }
        if (i_d.a.e() == Long.MIN_VALUE) {
            S0(iz4Var, i_d, iz4_c, iz4_b);
            return true;
        }
        i_d.b = iB;
        iz4Var2.h(i_d.d, iz4_b);
        if (iz4_b.f && iz4Var2.n(iz4_b.c, iz4_c).n == iz4Var2.b(i_d.d)) {
            Pair pairJ = iz4Var.j(iz4_c, iz4_b, iz4Var.h(i_d.d, iz4_b).c, i_d.c + iz4_b.o());
            i_d.b(iz4Var.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x021a  */
    public static i$g V0(iz4 iz4Var, xt3 xt3Var, i$h i_h, m mVar, int i, boolean z, iz4$c iz4_c, iz4$b iz4_b) {
        iz4 iz4Var2;
        iz4$b iz4_b2;
        int iA;
        long jO;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        long jLongValue;
        long j;
        long j2;
        long j3;
        long jMin;
        int i2;
        int i3;
        long jG;
        int i4;
        long jLongValue2;
        boolean z6;
        boolean z7;
        boolean z8;
        if (iz4Var.q()) {
            return new i$g(xt3.l(), 0L, -9223372036854775807L, false, true, false);
        }
        cv2$b cv2_b = xt3Var.b;
        Object obj = cv2_b.a;
        boolean zL0 = l0(xt3Var, iz4_b);
        long j4 = (xt3Var.b.b() || zL0) ? xt3Var.c : xt3Var.s;
        boolean z9 = false;
        int i5 = -1;
        if (i_h != null) {
            iz4Var2 = iz4Var;
            Pair pairW0 = W0(iz4Var2, i_h, true, i, z, iz4_c, iz4_b);
            if (pairW0 == null) {
                iA = iz4Var2.a(z);
                jLongValue2 = j4;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                long j5 = i_h.c;
                Object obj2 = pairW0.first;
                if (j5 == -9223372036854775807L) {
                    iA = iz4Var2.h(obj2, iz4_b).c;
                    jLongValue2 = j4;
                    z6 = false;
                } else {
                    jLongValue2 = ((Long) pairW0.second).longValue();
                    obj = obj2;
                    iA = -1;
                    z6 = true;
                }
                z7 = xt3Var.e == 4;
                z8 = false;
            }
            z4 = z6;
            z2 = z7;
            z3 = z8;
            iz4_b2 = iz4_b;
            i5 = -1;
            jO = jLongValue2;
        } else {
            iz4Var2 = iz4Var;
            if (xt3Var.a.q()) {
                iA = iz4Var2.a(z);
            } else if (iz4Var2.b(obj) == -1) {
                int iX0 = X0(iz4_c, iz4_b, i, z, obj, xt3Var.a, iz4Var2);
                iz4Var2 = iz4Var2;
                if (iX0 == -1) {
                    iX0 = iz4Var2.a(z);
                    z5 = true;
                } else {
                    z5 = false;
                }
                iA = iX0;
                obj = obj;
                iz4_b2 = iz4_b;
                z3 = z5;
                z2 = false;
                z4 = false;
                jO = j4;
            } else if (j4 == -9223372036854775807L) {
                iA = iz4Var2.h(obj, iz4_b).c;
                obj = obj;
            } else if (zL0) {
                xt3Var.a.h(cv2_b.a, iz4_b);
                if (xt3Var.a.n(iz4_b.c, iz4_c).n == xt3Var.a.b(cv2_b.a)) {
                    iz4_b2 = iz4_b;
                    Pair pairJ = iz4Var2.j(iz4_c, iz4_b2, iz4Var2.h(obj, iz4_b).c, iz4_b.o() + j4);
                    obj = pairJ.first;
                    i5 = -1;
                    jO = ((Long) pairJ.second).longValue();
                } else {
                    iz4_b2 = iz4_b;
                    if (iz4Var2.h(obj, iz4_b2).d != -9223372036854775807L) {
                        i5 = -1;
                        jO = f85.o(j4, 0L, iz4_b2.d - 1);
                        obj = obj;
                    } else {
                        i5 = -1;
                        obj = obj;
                        jO = j4;
                    }
                }
                iA = i5;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                iz4_b2 = iz4_b;
                i5 = -1;
                obj = obj;
                iA = -1;
                jO = j4;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            iz4_b2 = iz4_b;
            z2 = false;
            z3 = false;
            z4 = false;
            jO = j4;
        }
        if (iA != i5) {
            Pair pairJ2 = iz4Var2.j(iz4_c, iz4_b2, iA, -9223372036854775807L);
            obj = pairJ2.first;
            jLongValue = ((Long) pairJ2.second).longValue();
            j = -9223372036854775807L;
        } else {
            jLongValue = jO;
            j = jLongValue;
        }
        Object obj3 = obj;
        cv2$b cv2_bQ = mVar.Q(iz4Var2, obj3, jLongValue);
        int i6 = cv2_bQ.e;
        boolean z10 = i6 == i5 || ((i4 = cv2_b.e) != i5 && i6 >= i4);
        boolean zEquals = cv2_b.a.equals(obj3);
        if (zEquals && !cv2_b.b() && !cv2_bQ.b() && z10) {
            z9 = true;
        }
        cv2$b cv2_b2 = cv2_bQ;
        boolean zH0 = h0(zL0, cv2_b, j4, cv2_b2, iz4Var2.h(obj3, iz4_b2), j);
        if (z9 || zH0) {
            cv2_b2 = cv2_b;
        }
        if (cv2_b2.b()) {
            if (cv2_b2.equals(cv2_b)) {
                jG = xt3Var.s;
            } else {
                iz4Var2.h(cv2_b2.a, iz4_b2);
                jG = cv2_b2.c == iz4_b2.l(cv2_b2.b) ? iz4_b2.g() : 0L;
            }
            jMin = jG;
            j3 = j;
        } else {
            if (zEquals && cv2_b.b()) {
                i3$a i3_aA = iz4Var2.h(obj3, iz4_b2).g.a(cv2_b.b);
                long j6 = i3_aA.j;
                long j7 = xt3Var.c;
                j2 = jLongValue;
                if (j7 != -9223372036854775807L) {
                    long j8 = i3_aA.a;
                    if (j8 == Long.MIN_VALUE || j8 + j6 > j7) {
                        i2 = i3_aA.b;
                        i3 = cv2_b.c;
                        if (i2 <= i3 && i3_aA.f[i3] == 2) {
                            long j9 = iz4Var2.h(obj3, iz4_b2).d;
                            jMin = j9 != -9223372036854775807L ? Math.min(j9 - 1, j2 + j6) : j2 + j6;
                            j3 = jMin;
                        }
                    }
                } else {
                    i2 = i3_aA.b;
                    i3 = cv2_b.c;
                    if (i2 <= i3) {
                    }
                }
            } else {
                j2 = jLongValue;
            }
            j3 = j;
            jMin = j2;
        }
        return new i$g(cv2_b2, jMin, j3, z2, z3, z4);
    }

    public static Pair W0(iz4 iz4Var, i$h i_h, boolean z, int i, boolean z2, iz4$c iz4_c, iz4$b iz4_b) {
        int iX0;
        iz4 iz4Var2 = i_h.a;
        if (iz4Var.q()) {
            return null;
        }
        boolean zQ = iz4Var2.q();
        iz4 iz4Var3 = iz4Var2;
        if (zQ) {
            iz4Var3 = iz4Var;
        }
        try {
            Pair pairJ = iz4Var3.j(iz4_c, iz4_b, i_h.b, i_h.c);
            iz4 iz4Var4 = iz4Var3;
            if (iz4Var.equals(iz4Var4)) {
                return pairJ;
            }
            if (iz4Var.b(pairJ.first) != -1) {
                return (iz4Var4.h(pairJ.first, iz4_b).f && iz4Var4.n(iz4_b.c, iz4_c).n == iz4Var4.b(pairJ.first)) ? iz4Var.j(iz4_c, iz4_b, iz4Var.h(pairJ.first, iz4_b).c, i_h.c) : pairJ;
            }
            if (z && (iX0 = X0(iz4_c, iz4_b, i, z2, pairJ.first, iz4Var4, iz4Var)) != -1) {
                return iz4Var.j(iz4_c, iz4_b, iX0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    public static int X0(iz4$c iz4_c, iz4$b iz4_b, int i, boolean z, Object obj, iz4 iz4Var, iz4 iz4Var2) {
        iz4$b iz4_b2;
        Object obj2 = iz4Var.n(iz4Var.h(obj, iz4_b).c, iz4_c).a;
        int i2 = 0;
        for (int i3 = 0; i3 < iz4Var2.p(); i3++) {
            if (iz4Var2.n(i3, iz4_c).a.equals(obj2)) {
                return i3;
            }
        }
        int iB = iz4Var.b(obj);
        int i4 = iz4Var.i();
        int iD = iB;
        int iB2 = -1;
        while (i2 < i4 && iB2 == -1) {
            iz4$c iz4_c2 = iz4_c;
            iz4_b2 = iz4_b;
            int i5 = i;
            boolean z2 = z;
            iz4 iz4Var3 = iz4Var;
            iD = iz4Var3.d(iD, iz4_b2, iz4_c2, i5, z2);
            if (iD == -1) {
                if (iB2 == -1) {
                    return -1;
                }
                return iz4Var2.f(iB2, iz4_b2).c;
            }
            iB2 = iz4Var2.b(iz4Var3.m(iD));
            i2++;
            iz4Var = iz4Var3;
            iz4_b = iz4_b2;
            iz4_c = iz4_c2;
            i = i5;
            z = z2;
        }
        iz4_b2 = iz4_b;
        if (iB2 == -1) {
            return -1;
        }
        return iz4Var2.f(iB2, iz4_b2).c;
    }

    public static int Y1(int i, int i2) {
        if (i == -1) {
            return 2;
        }
        if (i2 == 2) {
            return 1;
        }
        return i2;
    }

    public static int e2(int i, int i2, boolean z) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 1) {
            return z ? 4 : 0;
        }
        return i2;
    }

    public static boolean h0(boolean z, cv2$b cv2_b, long j, cv2$b cv2_b2, iz4$b iz4_b, long j2) {
        if (!z && j == j2 && cv2_b.a.equals(cv2_b2.a)) {
            if (cv2_b.b() && iz4_b.s(cv2_b.b)) {
                return (iz4_b.h(cv2_b.b, cv2_b.c) == 4 || iz4_b.h(cv2_b.b, cv2_b.c) == 2) ? false : true;
            }
            if (cv2_b2.b() && iz4_b.s(cv2_b2.b)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ l i(i iVar, wu2 wu2Var, long j) {
        return iVar.y(wu2Var, j);
    }

    public static /* synthetic */ void k(i iVar, int i, boolean z) {
        iVar.y.d0(i, iVar.a[i].m(), z);
    }

    public static /* synthetic */ void l(i iVar, o oVar) {
        iVar.getClass();
        try {
            iVar.z(oVar);
        } catch (g e) {
            nn2.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            t42.a(e);
        }
    }

    public static boolean l0(xt3 xt3Var, iz4$b iz4_b) {
        cv2$b cv2_b = xt3Var.b;
        iz4 iz4Var = xt3Var.a;
        return iz4Var.q() || iz4Var.h(cv2_b.a, iz4_b).f;
    }

    public static /* synthetic */ void m(i iVar, l95 l95Var, long j, long j2, zr1 zr1Var, MediaFormat mediaFormat) {
        iVar.getClass();
        l95Var.h(j, j2, zr1Var, mediaFormat);
        iVar.h(j, j2, zr1Var, mediaFormat);
    }

    public static /* synthetic */ void n(i iVar, int i) {
        iVar.y.S(i);
    }

    public static /* synthetic */ boolean o(i iVar, boolean z) {
        iVar.V = z;
        return z;
    }

    public static /* synthetic */ boolean p(i iVar) {
        return iVar.g0();
    }

    public static /* synthetic */ boolean q(i iVar) {
        return iVar.W;
    }

    public static /* synthetic */ mz1 r(i iVar) {
        return iVar.h;
    }

    public final void A() {
        if (this.A && v()) {
            for (l54 l54Var : this.a) {
                int iH = l54Var.h();
                l54Var.c(this.o);
                this.X -= iH - l54Var.h();
            }
            this.k0 = -9223372036854775807L;
        }
    }

    public final void A0() {
        l lVarY = this.s.y();
        if (lVarY == null || this.s.u() == lVarY || lVarY.i || !g2()) {
            return;
        }
        this.s.y().i = true;
    }

    public final void A1(ud4 ud4Var) {
        this.E = ud4Var;
        u();
    }

    public final void B(int i) {
        int iH = this.a[i].h();
        this.a[i].b(this.o);
        s0(i, false);
        this.X -= iH;
    }

    public final void B0() throws Throwable {
        a0(this.t.i(), true);
    }

    public final void B1(yd4 yd4Var) {
        this.D = yd4Var;
    }

    public final void C() {
        for (int i = 0; i < this.a.length; i++) {
            B(i);
        }
        this.k0 = -9223372036854775807L;
    }

    public final void C0(i$c i_c) {
        this.L.b(1);
        throw null;
    }

    public void C1(boolean z) {
        this.h.h(12, z ? 1 : 0, 0).a();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:109:0x0199  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01be  */
    /* JADX WARN: Code duplicated, block: B:140:0x014a A[EDGE_INSN: B:140:0x014a->B:90:0x014a BREAK  A[LOOP:1: B:84:0x0137->B:89:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150  */
    public final void D() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        xt3 xt3VarI;
        int i;
        int i2;
        l54[] l54VarArr;
        xt3 xt3Var;
        long jB = this.q.b();
        this.h.n(2);
        if (!this.C) {
            X1();
        }
        int i3 = this.K.e;
        if (i3 == 1 || i3 == 4) {
            return;
        }
        if (this.C) {
            X1();
        }
        l lVarU = this.s.u();
        if (lVarU == null) {
            Y0(jB);
            return;
        }
        z15.a("doSomeWork");
        c2();
        if (lVarU.f) {
            this.c0 = f85.O0(this.q.d());
            lVarU.a.s(this.K.s - this.m, this.n);
            z = true;
            z2 = true;
            int i4 = 0;
            while (true) {
                l54[] l54VarArr2 = this.a;
                if (i4 >= l54VarArr2.length) {
                    break;
                }
                l54 l54Var = l54VarArr2[i4];
                if (l54Var.h() == 0) {
                    s0(i4, false);
                } else {
                    l54Var.I(this.Z, this.c0);
                    z = z && l54Var.t();
                    boolean zA = l54Var.a(lVarU);
                    s0(i4, zA);
                    z2 = z2 && zA;
                    if (!zA) {
                        r0(i4);
                    }
                }
                i4++;
            }
        } else {
            lVarU.a.l();
            z = true;
            z2 = true;
        }
        long j2 = lVarU.h.e;
        if (z && lVarU.f) {
            if (j2 != -9223372036854775807L) {
                j = -9223372036854775807L;
                if (j2 <= this.K.s) {
                }
                if (z3 && this.O) {
                    this.O = false;
                    r1(false, this.K.n, false, 5);
                }
                if (!z3 && lVarU.h.j) {
                    F1(4);
                    T1();
                } else if (this.K.e != 2 && O1(z2)) {
                    F1(3);
                    this.f0 = null;
                    if (M1()) {
                        f2(false, false);
                        this.o.g();
                        Q1();
                    }
                } else if (this.K.e == 3 && (this.X != 0 ? !z2 : !k0())) {
                    f2(M1(), false);
                    F1(2);
                    if (this.P) {
                        F0();
                        this.u.c();
                    }
                    T1();
                }
                if (this.K.e == 2) {
                    i2 = 0;
                    while (true) {
                        l54VarArr = this.a;
                        if (i2 >= l54VarArr.length) {
                            break;
                        }
                        if (l54VarArr[i2].x(lVarU)) {
                            r0(i2);
                        }
                        i2++;
                    }
                    xt3Var = this.K;
                    if (xt3Var.g && xt3Var.r < 500000 && i0(this.s.n()) && M1()) {
                        long j3 = this.h0;
                        jc0 jc0Var = this.q;
                        if (j3 == j) {
                            this.h0 = jc0Var.d();
                        } else if (jc0Var.d() - this.h0 >= 4000) {
                            throw new kp4(0, AMapException.CODE_AMAP_SHARE_LICENSE_IS_EXPIRED);
                        }
                    } else {
                        this.h0 = j;
                    }
                } else {
                    this.h0 = j;
                }
                if (M1() || this.K.e != 3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                z5 = !this.W && this.V && z4;
                xt3VarI = this.K;
                if (xt3VarI.p != z5) {
                    xt3VarI = xt3VarI.i(z5);
                    this.K = xt3VarI;
                }
                this.V = false;
                if (!z5 && (i = xt3VarI.e) != 4 && (z4 || i == 2 || (i == 3 && this.X != 0))) {
                    Y0(jB);
                }
                z15.b();
            }
            j = -9223372036854775807L;
            z3 = true;
            if (z3) {
                this.O = false;
                r1(false, this.K.n, false, 5);
            }
            if (!z3) {
                if (this.K.e != 2) {
                    if (this.K.e == 3) {
                        f2(M1(), false);
                        F1(2);
                        if (this.P) {
                            F0();
                            this.u.c();
                        }
                        T1();
                    }
                } else if (this.K.e == 3) {
                    f2(M1(), false);
                    F1(2);
                    if (this.P) {
                        F0();
                        this.u.c();
                    }
                    T1();
                }
            } else if (this.K.e != 2) {
                if (this.K.e == 3) {
                    f2(M1(), false);
                    F1(2);
                    if (this.P) {
                        F0();
                        this.u.c();
                    }
                    T1();
                }
            } else if (this.K.e == 3) {
                f2(M1(), false);
                F1(2);
                if (this.P) {
                    F0();
                    this.u.c();
                }
                T1();
            }
            if (this.K.e == 2) {
                i2 = 0;
                while (true) {
                    l54VarArr = this.a;
                    if (i2 >= l54VarArr.length) {
                        break;
                        break;
                    } else {
                        if (l54VarArr[i2].x(lVarU)) {
                            r0(i2);
                        }
                        i2++;
                    }
                }
                xt3Var = this.K;
                if (xt3Var.g) {
                    this.h0 = j;
                } else {
                    this.h0 = j;
                }
            } else {
                this.h0 = j;
            }
            if (M1()) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (this.W) {
            }
            xt3VarI = this.K;
            if (xt3VarI.p != z5) {
                xt3VarI = xt3VarI.i(z5);
                this.K = xt3VarI;
            }
            this.V = false;
            if (!z5) {
                Y0(jB);
            }
            z15.b();
        }
        j = -9223372036854775807L;
        z3 = false;
        if (z3) {
            this.O = false;
            r1(false, this.K.n, false, 5);
        }
        if (!z3) {
            if (this.K.e != 2) {
                if (this.K.e == 3) {
                    f2(M1(), false);
                    F1(2);
                    if (this.P) {
                        F0();
                        this.u.c();
                    }
                    T1();
                }
            } else if (this.K.e == 3) {
                f2(M1(), false);
                F1(2);
                if (this.P) {
                    F0();
                    this.u.c();
                }
                T1();
            }
        } else if (this.K.e != 2) {
            if (this.K.e == 3) {
                f2(M1(), false);
                F1(2);
                if (this.P) {
                    F0();
                    this.u.c();
                }
                T1();
            }
        } else if (this.K.e == 3) {
            f2(M1(), false);
            F1(2);
            if (this.P) {
                F0();
                this.u.c();
            }
            T1();
        }
        if (this.K.e == 2) {
            i2 = 0;
            while (true) {
                l54VarArr = this.a;
                if (i2 >= l54VarArr.length) {
                    break;
                    break;
                } else {
                    if (l54VarArr[i2].x(lVarU)) {
                        r0(i2);
                    }
                    i2++;
                }
            }
            xt3Var = this.K;
            if (xt3Var.g) {
                this.h0 = j;
            } else {
                this.h0 = j;
            }
        } else {
            this.h0 = j;
        }
        if (M1()) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.W) {
        }
        xt3VarI = this.K;
        if (xt3VarI.p != z5) {
            xt3VarI = xt3VarI.i(z5);
            this.K = xt3VarI;
        }
        this.V = false;
        if (!z5) {
            Y0(jB);
        }
        z15.b();
    }

    public final void D0() {
        for (l lVarU = this.s.u(); lVarU != null; lVarU = lVarU.k()) {
            for (xc1 xc1Var : lVarU.p().c) {
                if (xc1Var != null) {
                    xc1Var.h();
                }
            }
        }
    }

    public final void D1(boolean z) {
        this.T = z;
        int iY = this.s.Y(this.K.a, z);
        if ((iY & 1) != 0) {
            a1(true);
        } else if ((iY & 2) != 0) {
            A();
        }
        Y(false);
    }

    public final void E(l lVar, int i, boolean z, long j) {
        l54 l54Var = this.a[i];
        if (l54Var.y()) {
            return;
        }
        boolean z2 = lVar == this.s.u();
        n25 n25VarP = lVar.p();
        k54 k54Var = n25VarP.b[i];
        xc1 xc1Var = n25VarP.c[i];
        boolean z3 = M1() && this.K.e == 3;
        boolean z4 = !z && z3;
        this.X++;
        l54Var.e(k54Var, xc1Var, lVar.c[i], this.Z, z4, z2, j, lVar.m(), lVar.h.a, this.o);
        l54Var.n(11, new i$a(this), lVar);
        if (z3 && z2) {
            l54Var.W();
        }
    }

    public final void E0(boolean z) {
        for (l lVarU = this.s.u(); lVarU != null; lVarU = lVarU.k()) {
            for (xc1 xc1Var : lVarU.p().c) {
                if (xc1Var != null) {
                    xc1Var.i(z);
                }
            }
        }
    }

    public final void E1(kh4 kh4Var) throws Throwable {
        this.L.b(1);
        a0(this.t.C(kh4Var), false);
    }

    public final void F() {
        G(new boolean[this.a.length], this.s.y().n());
    }

    public final void F0() {
        for (l lVarU = this.s.u(); lVarU != null; lVarU = lVarU.k()) {
            for (xc1 xc1Var : lVarU.p().c) {
                if (xc1Var != null) {
                    xc1Var.l();
                }
            }
        }
    }

    public final void F1(int i) {
        xt3 xt3VarI = this.K;
        if (xt3VarI.e != i) {
            if (i != 2) {
                this.h0 = -9223372036854775807L;
            }
            if (i != 3 && xt3VarI.p) {
                xt3VarI = xt3VarI.i(false);
                this.K = xt3VarI;
            }
            this.K = xt3VarI.h(i);
        }
    }

    public final void G(boolean[] zArr, long j) {
        i iVar;
        long j2;
        l lVarY = this.s.y();
        n25 n25VarP = lVarY.p();
        for (int i = 0; i < this.a.length; i++) {
            if (!n25VarP.c(i)) {
                this.a[i].L();
            }
        }
        int i2 = 0;
        while (i2 < this.a.length) {
            if (!n25VarP.c(i2) || this.a[i2].x(lVarY)) {
                iVar = this;
                j2 = j;
            } else {
                iVar = this;
                j2 = j;
                iVar.E(lVarY, i2, zArr[i2], j2);
            }
            i2++;
            this = iVar;
            j = j2;
        }
    }

    public void G0(vu2 vu2Var) {
        this.h.e(9, vu2Var).a();
    }

    public final void G1(l95 l95Var) {
        for (l54 l54Var : this.a) {
            l54Var.T(l95Var);
        }
    }

    public void H(long j) {
        this.g0 = j;
    }

    public void H0() {
        this.h.b(29).a();
    }

    public boolean H1(Object obj, long j) {
        if (!this.M && this.j.getThread().isAlive()) {
            ai0 ai0Var = new ai0(this.q);
            this.h.e(30, new Pair(obj, ai0Var)).a();
            if (j != -9223372036854775807L) {
                return ai0Var.c(j);
            }
        }
        return true;
    }

    public final com.google.common.collect.p I(xc1[] xc1VarArr) {
        com.google.common.collect.p$a p_a = new com.google.common.collect.p$a();
        boolean z = false;
        for (xc1 xc1Var : xc1VarArr) {
            if (xc1Var != null) {
                wx2 wx2Var = xc1Var.a(0).l;
                if (wx2Var == null) {
                    p_a.j(new wx2(new wx2$a[0]));
                } else {
                    p_a.j(wx2Var);
                    z = true;
                }
            }
        }
        return z ? p_a.n() : com.google.common.collect.p.of();
    }

    public final void I0() {
        this.L.b(1);
        P0(false, false, false, true);
        this.f.j(this.w);
        F1(this.K.a.q() ? 4 : 2);
        Z1();
        this.t.v(this.g.c());
        this.h.l(2);
    }

    public final void I1(Object obj, ai0 ai0Var) {
        for (l54 l54Var : this.a) {
            l54Var.U(obj);
        }
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.l(2);
        }
        if (ai0Var != null) {
            ai0Var.f();
        }
    }

    public final long J() {
        xt3 xt3Var = this.K;
        return M(xt3Var.a, xt3Var.b.a, xt3Var.s);
    }

    public boolean J0() {
        if (this.M || !this.j.getThread().isAlive()) {
            return true;
        }
        this.M = true;
        ai0 ai0Var = new ai0(this.q);
        this.h.e(7, ai0Var).a();
        return ai0Var.c(this.v);
    }

    public final void J1(float f) {
        this.m0 = f;
        float f2 = f * this.B.f();
        for (l54 l54Var : this.a) {
            l54Var.V(f2);
        }
    }

    public final long K(l lVar) {
        fw3.s(lVar.f);
        return (long) ((lVar.n() - this.Z) / this.o.b().a);
    }

    public final void K0(ai0 ai0Var) {
        try {
            P0(true, false, true, false);
            L0();
            this.f.h(this.w);
            this.B.h();
            this.d.j();
            F1(1);
        } finally {
            this.h.f(null);
            this.i.b();
            ai0Var.f();
        }
    }

    public final boolean K1() {
        l lVarU;
        l lVarK;
        return M1() && !this.O && (lVarU = this.s.u()) != null && (lVarK = lVarU.k()) != null && this.Z >= lVarK.n() && lVarK.i;
    }

    public final long L() {
        long jMin = this.K.e == 3 ? 1000L : n0;
        for (l54 l54Var : this.a) {
            jMin = Math.min(jMin, f85.r1(l54Var.j(this.Z, this.c0)));
        }
        if (!this.K.n()) {
            return jMin;
        }
        l lVarK = this.s.u() != null ? this.s.u().k() : null;
        return (lVarK == null || ((float) this.Z) + (((float) f85.O0(jMin)) * this.K.o.a) < ((float) lVarK.n())) ? jMin : Math.min(jMin, n0);
    }

    public final void L0() {
        for (int i = 0; i < this.a.length; i++) {
            this.b[i].i();
            this.a[i].H();
        }
    }

    public final boolean L1() {
        if (!i0(this.s.n())) {
            return false;
        }
        l lVarN = this.s.n();
        long jT = T(lVarN.l());
        l lVarU = this.s.u();
        long j = this.Z;
        j$a j_a = new j$a(this.w, this.K.a, lVarN.h.a, lVarN == lVarU ? lVarN.C(j) : lVarN.C(j) - lVarN.h.b, jT, this.o.b().a, this.K.l, this.P, P1(this.K.a, lVarN.h.a) ? this.u.b() : -9223372036854775807L, this.Q);
        boolean zG = this.f.g(j_a);
        l lVarU2 = this.s.u();
        if (zG || !lVarU2.f || jT >= 500000 || (this.m <= 0 && !this.n)) {
            return zG;
        }
        lVarU2.a.s(this.K.s, false);
        return this.f.g(j_a);
    }

    public final long M(iz4 iz4Var, Object obj, long j) {
        iz4Var.n(iz4Var.h(obj, this.l).c, this.k);
        iz4$c iz4_c = this.k;
        if (iz4_c.f != -9223372036854775807L && iz4_c.e()) {
            iz4$c iz4_c2 = this.k;
            if (iz4_c2.i) {
                return f85.O0(iz4_c2.a() - this.k.f) - (j + this.l.o());
            }
        }
        return -9223372036854775807L;
    }

    public final void M0(int i, int i2, kh4 kh4Var) throws Throwable {
        this.L.b(1);
        a0(this.t.z(i, i2, kh4Var), false);
    }

    public final boolean M1() {
        xt3 xt3Var = this.K;
        return xt3Var.l && xt3Var.n == 0;
    }

    public final long N(l lVar) {
        if (lVar == null) {
            return 0L;
        }
        long jM = lVar.m();
        if (!lVar.f) {
            return jM;
        }
        int i = 0;
        while (true) {
            l54[] l54VarArr = this.a;
            if (i >= l54VarArr.length) {
                return jM;
            }
            if (l54VarArr[i].x(lVar)) {
                long jK = this.a[i].k(lVar);
                if (jK == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jK, jM);
            }
            i++;
        }
    }

    public final void N0() {
        float f = this.o.b().a;
        l lVarY = this.s.y();
        n25 n25Var = null;
        boolean z = true;
        for (l lVarU = this.s.u(); lVarU != null && lVarU.f; lVarU = lVarU.k()) {
            xt3 xt3Var = this.K;
            n25 n25VarZ = lVarU.z(f, xt3Var.a, xt3Var.l);
            if (lVarU == this.s.u()) {
                n25Var = n25VarZ;
            }
            if (!n25VarZ.a(lVarU.p())) {
                m mVar = this.s;
                if (z) {
                    l lVarU2 = mVar.u();
                    boolean z2 = (this.s.N(lVarU2) & 1) != 0;
                    boolean[] zArr = new boolean[this.a.length];
                    long jB = lVarU2.b((n25) fw3.n(n25Var), this.K.s, z2, zArr);
                    xt3 xt3Var2 = this.K;
                    boolean z3 = (xt3Var2.e == 4 || jB == xt3Var2.s) ? false : true;
                    xt3 xt3Var3 = this.K;
                    this.K = e0(xt3Var3.b, jB, xt3Var3.c, xt3Var3.d, z3, 5);
                    if (z3) {
                        R0(jB, true);
                    }
                    A();
                    boolean[] zArr2 = new boolean[this.a.length];
                    int i = 0;
                    while (true) {
                        l54[] l54VarArr = this.a;
                        if (i >= l54VarArr.length) {
                            break;
                        }
                        int iH = l54VarArr[i].h();
                        zArr2[i] = this.a[i].y();
                        this.a[i].B(lVarU2.c[i], this.o, this.Z, zArr[i]);
                        if (iH - this.a[i].h() > 0) {
                            s0(i, false);
                        }
                        this.X -= iH - this.a[i].h();
                        i++;
                    }
                    G(zArr2, this.Z);
                    lVarU2.i = true;
                } else {
                    mVar.N(lVarU);
                    if (lVarU.f) {
                        long jMax = Math.max(lVarU.h.b, lVarU.C(this.Z));
                        if (this.A && v() && this.s.x() == lVarU) {
                            A();
                        }
                        lVarU.a(n25VarZ, jMax, false);
                    }
                }
                Y(true);
                if (this.K.e != 4) {
                    m0();
                    c2();
                    this.h.l(2);
                    return;
                }
                return;
            }
            if (lVarU == lVarY) {
                z = false;
            }
        }
    }

    public final boolean N1(l lVar, long j) {
        if (!this.K.a.q() && lVar.h.a.equals(this.K.b)) {
            long jD = lVar.D(j);
            boolean Z = true;
            for (l54 l54Var : this.a) {
                if (l54Var.y()) {
                    Z &= l54Var.Z(lVar, jD);
                }
            }
            if (!Z) {
                return false;
            }
            vu2 vu2Var = lVar.a;
            long j2 = this.K.s;
            yd4 yd4Var = yd4.e;
            if (vu2Var.e(j2, yd4Var) == lVar.a.e(j, yd4Var)) {
                return true;
            }
        }
        return false;
    }

    public final Pair O(iz4 iz4Var) {
        if (iz4Var.q()) {
            return Pair.create(xt3.l(), 0L);
        }
        Pair pairJ = iz4Var.j(this.k, this.l, iz4Var.a(this.T), -9223372036854775807L);
        cv2$b cv2_bQ = this.s.Q(iz4Var, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (cv2_bQ.b()) {
            iz4Var.h(cv2_bQ.a, this.l);
            jLongValue = cv2_bQ.c == this.l.l(cv2_bQ.b) ? this.l.g() : 0L;
        }
        return Pair.create(cv2_bQ, Long.valueOf(jLongValue));
    }

    public final void O0() {
        N0();
        a1(true);
    }

    public final boolean O1(boolean z) {
        if (this.X == 0) {
            return k0();
        }
        boolean z2 = false;
        if (!z) {
            return false;
        }
        if (!this.K.g) {
            return true;
        }
        l lVarU = this.s.u();
        long jB = P1(this.K.a, lVarU.h.a) ? this.u.b() : -9223372036854775807L;
        l lVarN = this.s.n();
        boolean z3 = lVarN.s() && lVarN.h.j;
        if (lVarN.h.a.b() && !lVarN.f) {
            z2 = true;
        }
        if (z3 || z2) {
            return true;
        }
        return this.f.a(new j$a(this.w, this.K.a, lVarU.h.a, lVarU.C(this.Z), T(lVarN.j()), this.o.b().a, this.K.l, this.P, jB, this.Q));
    }

    public Looper P() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c A[PHI: r2 r6 r8
  0x009c: PHI (r2v2 cv2$b) = (r2v1 cv2$b), (r2v12 cv2$b) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3 A[PHI: r0
  0x00e3: PHI (r0v12 iz4) = (r0v11 iz4), (r0v11 iz4), (r0v22 iz4), (r0v22 iz4) binds: [B:32:0x00a9, B:34:0x00ad, B:36:0x00be, B:38:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    public final void P0(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        iz4 iz4Var;
        cv2$b cv2_b;
        this.h.n(2);
        this.H = false;
        if (this.I != null) {
            this.L.b(1);
            this.I = null;
        }
        this.f0 = null;
        f2(false, true);
        this.o.i();
        this.Z = 1000000000000L;
        try {
            C();
        } catch (g | RuntimeException e) {
            nn2.d("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            for (l54 l54Var : this.a) {
                try {
                    l54Var.L();
                } catch (RuntimeException e2) {
                    nn2.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.X = 0;
        xt3 xt3Var = this.K;
        cv2$b cv2_b2 = xt3Var.b;
        long jLongValue = xt3Var.s;
        long j = (this.K.b.b() || l0(this.K, this.l)) ? this.K.c : this.K.s;
        if (z2) {
            this.Y = null;
            Pair pairO = O(this.K.a);
            cv2_b2 = (cv2$b) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            j = -9223372036854775807L;
            z5 = cv2_b2.equals(this.K.b) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.s.g();
        this.R = false;
        iz4 iz4VarE = this.K.a;
        if (z3 && (iz4VarE instanceof kv3)) {
            iz4VarE = ((kv3) iz4VarE).E(this.t.q());
            if (cv2_b2.b != -1) {
                iz4VarE.h(cv2_b2.a, this.l);
                if (iz4VarE.n(this.l.c, this.k).e()) {
                    iz4Var = iz4VarE;
                    cv2_b = new cv2$b(cv2_b2.a, cv2_b2.d);
                } else {
                    iz4Var = iz4VarE;
                    cv2_b = cv2_b2;
                }
            } else {
                iz4Var = iz4VarE;
                cv2_b = cv2_b2;
            }
        } else {
            iz4Var = iz4VarE;
            cv2_b = cv2_b2;
        }
        xt3 xt3Var2 = this.K;
        int i = xt3Var2.e;
        g gVar = z4 ? null : xt3Var2.f;
        e25 e25Var = z5 ? e25.d : xt3Var2.h;
        n25 n25Var = z5 ? this.e : xt3Var2.i;
        com.google.common.collect.p pVarOf = z5 ? com.google.common.collect.p.of() : xt3Var2.j;
        xt3 xt3Var3 = this.K;
        this.K = new xt3(iz4Var, cv2_b, j3, j2, i, gVar, false, e25Var, n25Var, pVarOf, cv2_b, xt3Var3.l, xt3Var3.m, xt3Var3.n, xt3Var3.o, j2, 0L, j2, 0L, false);
        if (z3) {
            this.s.M();
            this.t.x();
        }
    }

    public final boolean P1(iz4 iz4Var, cv2$b cv2_b) {
        if (!cv2_b.b() && !iz4Var.q()) {
            iz4Var.n(iz4Var.h(cv2_b.a, this.l).c, this.k);
            if (this.k.e()) {
                iz4$c iz4_c = this.k;
                if (iz4_c.i && iz4_c.f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    public final yd4 Q(long j) {
        ud4 ud4Var;
        Double d;
        if (!this.G || j == -9223372036854775807L || (d = (ud4Var = this.E).b) == null || ud4Var.c == null) {
            return this.D;
        }
        double d2 = j;
        double dDoubleValue = d.doubleValue() * d2;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jF = b31.f(dDoubleValue, roundingMode);
        long jF2 = b31.f(this.E.c.doubleValue() * d2, roundingMode);
        yd4 yd4Var = this.F;
        if (yd4Var != null && yd4Var.a == jF && yd4Var.b == jF2) {
            return yd4Var;
        }
        yd4 yd4Var2 = new yd4(jF, jF2);
        this.F = yd4Var2;
        return yd4Var2;
    }

    public final void Q0() {
        l lVarU = this.s.u();
        this.O = lVarU != null && lVarU.h.i && this.N;
    }

    public final void Q1() {
        l lVarU = this.s.u();
        if (lVarU == null) {
            return;
        }
        n25 n25VarP = lVarU.p();
        for (int i = 0; i < this.a.length; i++) {
            if (n25VarP.c(i)) {
                this.a[i].W();
            }
        }
    }

    public final long R() {
        if (this.K.e != 3 || M1()) {
            return n0;
        }
        return 1000L;
    }

    public final void R0(long j, boolean z) {
        l lVarU = this.s.u();
        long jD = lVarU == null ? j + 1000000000000L : lVarU.D(j);
        this.Z = jD;
        this.o.e(jD);
        for (l54 l54Var : this.a) {
            l54Var.M(lVarU, this.Z, z);
        }
        D0();
    }

    public void R1() {
        this.h.b(6).a();
    }

    public final long S() {
        return T(this.K.q);
    }

    public final void S1(boolean z, boolean z2) {
        P0(z || !this.U, false, true, false);
        this.L.b(z2 ? 1 : 0);
        this.f.i(this.w);
        this.B.n(this.K.l, 1);
        F1(1);
    }

    public final long T(long j) {
        l lVarN = this.s.n();
        if (lVarN == null) {
            return 0L;
        }
        return Math.max(0L, j - lVarN.C(this.Z));
    }

    public final void T1() {
        this.o.i();
        for (l54 l54Var : this.a) {
            l54Var.Y();
        }
    }

    public final void U(int i) {
        xt3 xt3Var = this.K;
        b2(xt3Var.l, i, xt3Var.n, xt3Var.m);
    }

    public final void U0(iz4 iz4Var, iz4 iz4Var2) {
        if (iz4Var.q() && iz4Var2.q()) {
            return;
        }
        int size = this.p.size() - 1;
        while (true) {
            ArrayList arrayList = this.p;
            if (size < 0) {
                Collections.sort(arrayList);
                return;
            }
            iz4 iz4Var3 = iz4Var;
            iz4 iz4Var4 = iz4Var2;
            if (!T0((i$d) arrayList.get(size), iz4Var3, iz4Var4, this.S, this.T, this.k, this.l)) {
                ((i$d) this.p.get(size)).a.j(false);
                this.p.remove(size);
            }
            size--;
            iz4Var = iz4Var3;
            iz4Var2 = iz4Var4;
        }
    }

    public final void U1() {
        l lVarN = this.s.n();
        boolean z = this.R || (lVarN != null && lVarN.a.h());
        xt3 xt3Var = this.K;
        if (z != xt3Var.g) {
            this.K = xt3Var.b(z);
        }
    }

    public final void V() {
        J1(this.m0);
    }

    public final void V1(cv2$b cv2_b, e25 e25Var, n25 n25Var) {
        l lVar = (l) fw3.n(this.s.n());
        l lVarU = this.s.u();
        long j = this.Z;
        this.f.c(new j$a(this.w, this.K.a, cv2_b, lVar == lVarU ? lVar.C(j) : lVar.C(j) - lVar.h.b, T(lVar.j()), this.o.b().a, this.K.l, this.P, P1(this.K.a, lVar.h.a) ? this.u.b() : -9223372036854775807L, this.Q), e25Var, n25Var.c);
    }

    public final void W(vu2 vu2Var) {
        boolean zF = this.s.F(vu2Var);
        m mVar = this.s;
        if (zF) {
            mVar.K(this.Z);
            m0();
        } else if (mVar.G(vu2Var)) {
            n0();
        }
    }

    public final void W1(int i, int i2, List list) throws Throwable {
        this.L.b(1);
        a0(this.t.D(i, i2, list), false);
    }

    public final void X(IOException iOException, int i) {
        g gVarCreateForSource = g.createForSource(iOException, i);
        l lVarU = this.s.u();
        if (lVarU != null) {
            gVarCreateForSource = gVarCreateForSource.copyWithMediaPeriodId(lVarU.h.a);
        }
        nn2.d("ExoPlayerImplInternal", "Playback error", gVarCreateForSource);
        S1(false, false);
        this.K = this.K.f(gVarCreateForSource);
    }

    public final void X1() {
        if (this.K.a.q() || !this.t.t()) {
            return;
        }
        boolean zU0 = u0();
        y0();
        z0();
        A0();
        w0();
        x0(zU0);
    }

    public final void Y(boolean z) {
        l lVarN = this.s.n();
        cv2$b cv2_b = lVarN == null ? this.K.b : lVarN.h.a;
        boolean zEquals = this.K.k.equals(cv2_b);
        if (!zEquals) {
            this.K = this.K.c(cv2_b);
        }
        xt3 xt3Var = this.K;
        xt3Var.q = lVarN == null ? xt3Var.s : lVarN.j();
        this.K.r = S();
        if ((!zEquals || z) && lVarN != null && lVarN.f) {
            V1(lVarN.h.a, lVarN.o(), lVarN.p());
        }
    }

    public final void Y0(long j) {
        this.h.m(2, j + (g0() ? L() : R()));
    }

    public final void Z(l lVar) {
        i iVar;
        if (!lVar.f) {
            float f = this.o.b().a;
            xt3 xt3Var = this.K;
            lVar.q(f, xt3Var.a, xt3Var.l);
        }
        V1(lVar.h.a, lVar.o(), lVar.p());
        if (lVar == this.s.u()) {
            R0(lVar.h.b, true);
            F();
            lVar.i = true;
            xt3 xt3Var2 = this.K;
            cv2$b cv2_b = xt3Var2.b;
            long j = lVar.h.b;
            iVar = this;
            iVar.K = iVar.e0(cv2_b, j, xt3Var2.c, j, false, 5);
        } else {
            iVar = this;
        }
        iVar.m0();
    }

    public void Z0(iz4 iz4Var, int i, long j) {
        this.h.e(3, new i$h(iz4Var, i, j)).a();
    }

    public final void Z1() {
        xt3 xt3Var = this.K;
        a2(xt3Var.l, xt3Var.n, xt3Var.m);
    }

    @Override // defpackage.m25$a
    public void a(p pVar) {
        this.h.l(26);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:118:0x0202  */
    /* JADX WARN: Code duplicated, block: B:119:0x0204  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0215  */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [long] */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r21v1, types: [long] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6, types: [long] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.media3.exoplayer.i] */
    /* JADX WARN: Type inference failed for: r5v4, types: [long] */
    /* JADX WARN: Type inference failed for: r5v8, types: [long] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final void a0(iz4 iz4Var, boolean z) throws Throwable {
        cv2$b cv2_b;
        boolean z2;
        boolean z3;
        ?? r21;
        int i;
        ?? r12;
        long j;
        cv2$b cv2_b2;
        Object obj;
        ?? r9;
        long j2;
        int i2;
        ?? r22;
        int i3;
        ?? r23;
        boolean z4;
        iz4 iz4Var2 = iz4Var;
        i$g i_gV0 = V0(iz4Var2, this.K, this.Y, this.s, this.S, this.T, this.k, this.l);
        cv2$b cv2_b3 = i_gV0.a;
        ?? r13 = i_gV0.c;
        boolean z5 = i_gV0.d;
        long jC1 = i_gV0.b;
        boolean z6 = (this.K.b.equals(cv2_b3) && jC1 == this.K.s) ? false : true;
        int i4 = 4;
        try {
            if (i_gV0.e) {
                if (this.K.e != 1) {
                    F1(4);
                }
                P0(false, false, false, true);
            }
            for (l54 l54Var : this.a) {
                try {
                    l54Var.S(iz4Var2);
                } catch (Throwable th) {
                    th = th;
                    cv2_b = cv2_b3;
                    z3 = false;
                    z2 = true;
                    i = -1;
                    r12 = z3;
                    r21 = r13;
                    xt3 xt3Var = this.K;
                    iz4 iz4Var3 = xt3Var.a;
                    cv2$b cv2_b4 = xt3Var.b;
                    if (i_gV0.f) {
                        j = jC1;
                    } else {
                        j = -9223372036854775807L;
                    }
                    cv2_b2 = cv2_b;
                    d2(iz4Var2, cv2_b2, iz4Var3, cv2_b4, j, false);
                    if (z6 || r21 != this.K.c) {
                        xt3 xt3Var2 = this.K;
                        obj = xt3Var2.b.a;
                        iz4 iz4Var4 = xt3Var2.a;
                        if (z6 || !z || iz4Var4.q() || iz4Var4.h(obj, this.l).f) {
                            r9 = r12;
                        } else {
                            r9 = z2;
                        }
                        if (r9 != 0) {
                            j2 = jC1;
                        } else {
                            j2 = this.K.d;
                        }
                        if (iz4Var2.b(obj) == i) {
                            i2 = i4;
                        } else {
                            i2 = 3;
                        }
                        this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                    }
                    Q0();
                    U0(iz4Var2, this.K.a);
                    this.K = this.K.j(iz4Var2);
                    if (!iz4Var2.q()) {
                        this.Y = null;
                    }
                    Y(r12);
                    this.h.l(2);
                    throw th;
                }
            }
            try {
                if (z6) {
                    i3 = 2;
                    i4 = 4;
                    ?? r24 = r13;
                    z4 = false;
                    z4 = false;
                    z2 = true;
                    i = -1;
                    r23 = r24;
                    if (!iz4Var2.q()) {
                        for (l lVarU = this.s.u(); lVarU != null; lVarU = lVarU.k()) {
                            if (lVarU.h.a.equals(cv2_b3)) {
                                lVarU.h = this.s.z(iz4Var2, lVarU.h);
                                lVarU.E();
                            }
                        }
                        jC1 = c1(cv2_b3, jC1, z5);
                        r23 = r24;
                    }
                } else {
                    try {
                        long jN = 0;
                        long jN2 = this.s.y() == null ? 0L : N(this.s.y());
                        if (v() && this.s.x() != null) {
                            jN = N(this.s.x());
                        }
                        try {
                            try {
                                i3 = 2;
                                z2 = true;
                                i4 = 4;
                                ?? r25 = r13;
                                r13 = 0;
                                z4 = false;
                                z4 = false;
                                z4 = false;
                                i = -1;
                                try {
                                    int iW = this.s.W(iz4Var, this.Z, jN2, jN);
                                    iz4Var2 = iz4Var;
                                    if ((iW & 1) != 0) {
                                        a1(false);
                                        r23 = r25;
                                    } else {
                                        r23 = r25;
                                        if ((iW & 2) != 0) {
                                            A();
                                            r23 = r25;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    iz4Var2 = iz4Var;
                                    r22 = r25;
                                    iz4Var2 = iz4Var2;
                                    cv2_b = cv2_b3;
                                    r12 = r13;
                                    r21 = r22;
                                    xt3 xt3Var3 = this.K;
                                    iz4 iz4Var5 = xt3Var3.a;
                                    cv2$b cv2_b5 = xt3Var3.b;
                                    if (i_gV0.f) {
                                        j = jC1;
                                    } else {
                                        j = -9223372036854775807L;
                                    }
                                    cv2_b2 = cv2_b;
                                    d2(iz4Var2, cv2_b2, iz4Var5, cv2_b5, j, false);
                                    if (z6) {
                                        xt3 xt3Var4 = this.K;
                                        obj = xt3Var4.b.a;
                                        iz4 iz4Var6 = xt3Var4.a;
                                        if (z6) {
                                            r9 = r12;
                                        } else {
                                            r9 = r12;
                                        }
                                        if (r9 != 0) {
                                            j2 = jC1;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (iz4Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                                    } else {
                                        xt3 xt3Var5 = this.K;
                                        obj = xt3Var5.b.a;
                                        iz4 iz4Var7 = xt3Var5.a;
                                        if (z6) {
                                            r9 = r12;
                                        } else {
                                            r9 = r12;
                                        }
                                        if (r9 != 0) {
                                            j2 = jC1;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (iz4Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                                    }
                                    Q0();
                                    U0(iz4Var2, this.K.a);
                                    this.K = this.K.j(iz4Var2);
                                    if (!iz4Var2.q()) {
                                        this.Y = null;
                                    }
                                    Y(r12);
                                    this.h.l(2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                iz4Var2 = iz4Var;
                                i4 = 4;
                                r22 = r13;
                                r13 = 0;
                                z2 = true;
                                i = -1;
                                iz4Var2 = iz4Var2;
                                cv2_b = cv2_b3;
                                r12 = r13;
                                r21 = r22;
                                xt3 xt3Var6 = this.K;
                                iz4 iz4Var8 = xt3Var6.a;
                                cv2$b cv2_b6 = xt3Var6.b;
                                if (i_gV0.f) {
                                    j = jC1;
                                } else {
                                    j = -9223372036854775807L;
                                }
                                cv2_b2 = cv2_b;
                                d2(iz4Var2, cv2_b2, iz4Var8, cv2_b6, j, false);
                                if (z6) {
                                    xt3 xt3Var7 = this.K;
                                    obj = xt3Var7.b.a;
                                    iz4 iz4Var9 = xt3Var7.a;
                                    if (z6) {
                                        r9 = r12;
                                    } else {
                                        r9 = r12;
                                    }
                                    if (r9 != 0) {
                                        j2 = jC1;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (iz4Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                                } else {
                                    xt3 xt3Var8 = this.K;
                                    obj = xt3Var8.b.a;
                                    iz4 iz4Var10 = xt3Var8.a;
                                    if (z6) {
                                        r9 = r12;
                                    } else {
                                        r9 = r12;
                                    }
                                    if (r9 != 0) {
                                        j2 = jC1;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (iz4Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                                }
                                Q0();
                                U0(iz4Var2, this.K.a);
                                this.K = this.K.j(iz4Var2);
                                if (!iz4Var2.q()) {
                                    this.Y = null;
                                }
                                Y(r12);
                                this.h.l(2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            iz4Var2 = iz4Var;
                            i4 = 4;
                            r22 = r13;
                            r13 = 0;
                            z2 = true;
                            i = -1;
                            iz4Var2 = iz4Var2;
                            cv2_b = cv2_b3;
                            r12 = r13;
                            r21 = r22;
                            xt3 xt3Var9 = this.K;
                            iz4 iz4Var11 = xt3Var9.a;
                            cv2$b cv2_b7 = xt3Var9.b;
                            if (i_gV0.f) {
                                j = jC1;
                            } else {
                                j = -9223372036854775807L;
                            }
                            cv2_b2 = cv2_b;
                            d2(iz4Var2, cv2_b2, iz4Var11, cv2_b7, j, false);
                            if (z6) {
                                xt3 xt3Var10 = this.K;
                                obj = xt3Var10.b.a;
                                iz4 iz4Var12 = xt3Var10.a;
                                if (z6) {
                                    r9 = r12;
                                } else {
                                    r9 = r12;
                                }
                                if (r9 != 0) {
                                    j2 = jC1;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (iz4Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                            } else {
                                xt3 xt3Var11 = this.K;
                                obj = xt3Var11.b.a;
                                iz4 iz4Var13 = xt3Var11.a;
                                if (z6) {
                                    r9 = r12;
                                } else {
                                    r9 = r12;
                                }
                                if (r9 != 0) {
                                    j2 = jC1;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (iz4Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = e0(cv2_b2, jC1, r21, j2, r9, i2);
                            }
                            Q0();
                            U0(iz4Var2, this.K.a);
                            this.K = this.K.j(iz4Var2);
                            if (!iz4Var2.q()) {
                                this.Y = null;
                            }
                            Y(r12);
                            this.h.l(2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                xt3 xt3Var12 = this.K;
                d2(iz4Var2, cv2_b3, xt3Var12.a, xt3Var12.b, i_gV0.f ? jC1 : -9223372036854775807L, false);
                iz4 iz4Var14 = iz4Var2;
                if (z6 || r23 != this.K.c) {
                    xt3 xt3Var13 = this.K;
                    Object obj2 = xt3Var13.b.a;
                    iz4 iz4Var15 = xt3Var13.a;
                    boolean z7 = (!z6 || !z || iz4Var15.q() || iz4Var15.h(obj2, this.l).f) ? z4 : z2;
                    this.K = e0(cv2_b3, jC1, r23, z7 ? jC1 : this.K.d, z7, iz4Var14.b(obj2) == i ? i4 : 3);
                }
                Q0();
                U0(iz4Var14, this.K.a);
                this.K = this.K.j(iz4Var14);
                if (!iz4Var14.q()) {
                    this.Y = null;
                }
                Y(z4);
                this.h.l(i3);
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            cv2_b = cv2_b3;
            z2 = true;
            z3 = false;
        }
    }

    public final void a1(boolean z) {
        cv2$b cv2_b = this.s.u().h.a;
        long jD1 = d1(cv2_b, this.K.s, true, false);
        if (jD1 != this.K.s) {
            xt3 xt3Var = this.K;
            this.K = e0(cv2_b, jD1, xt3Var.c, xt3Var.d, z, 5);
        }
    }

    public final void a2(boolean z, int i, int i2) {
        b2(z, this.B.n(z, this.K.e), i, i2);
    }

    @Override // defpackage.m25$a
    public void b() {
        this.h.l(10);
    }

    public final void b0(vu2 vu2Var) {
        boolean zF = this.s.F(vu2Var);
        m mVar = this.s;
        if (zF) {
            Z((l) fw3.n(mVar.n()));
            return;
        }
        l lVarV = mVar.v(vu2Var);
        if (lVarV != null) {
            fw3.s(!lVarV.f);
            float f = this.o.b().a;
            xt3 xt3Var = this.K;
            lVarV.q(f, xt3Var.a, xt3Var.l);
            if (this.s.G(vu2Var)) {
                n0();
            }
        }
    }

    public final void b1(i$h i_h) throws Throwable {
        long jLongValue;
        cv2$b cv2_bQ;
        long j;
        boolean z;
        long jMax;
        long j2;
        long jE;
        cv2$b cv2_b;
        long j3;
        xt3 xt3Var;
        int i;
        int i2;
        long j4;
        i iVar = this;
        if (iVar.H) {
            if (iVar.I != null) {
                iVar.J++;
                iVar.L.b(1);
            }
            iVar.I = i_h;
            return;
        }
        iVar.L.b(1);
        Pair pairW0 = W0(iVar.K.a, i_h, true, iVar.S, iVar.T, iVar.k, iVar.l);
        if (pairW0 == null) {
            Pair pairO = iVar.O(iVar.K.a);
            cv2_bQ = (cv2$b) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            z = !iVar.K.a.q();
            jMax = -9223372036854775807L;
            j = 0;
        } else {
            Object obj = pairW0.first;
            jLongValue = ((Long) pairW0.second).longValue();
            long j5 = i_h.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            cv2_bQ = iVar.s.Q(iVar.K.a, obj, jLongValue);
            if (cv2_bQ.b()) {
                iVar.K.a.h(cv2_bQ.a, iVar.l);
                jLongValue = iVar.l.l(cv2_bQ.b) == cv2_bQ.c ? iVar.l.g() : 0L;
                i3$a i3_aA = iVar.l.g.a(cv2_bQ.b);
                j = 0;
                jMax = Math.max(j5, i3_aA.a + i3_aA.j);
                z = true;
            } else {
                j = 0;
                z = i_h.c == -9223372036854775807L;
                jMax = j5;
            }
        }
        try {
            try {
                if (!iVar.K.a.q()) {
                    xt3 xt3Var2 = iVar.K;
                    if (pairW0 == null) {
                        if (xt3Var2.e != 1) {
                            iVar.F1(4);
                        }
                        iVar.P0(false, true, false, true);
                    } else {
                        if (cv2_bQ.equals(xt3Var2.b)) {
                            l lVarU = iVar.s.u();
                            jE = (lVarU == null || !lVarU.f || jLongValue == j) ? jLongValue : lVarU.a.e(jLongValue, iVar.Q(iVar.k.m));
                            long j6 = jMax;
                            try {
                                if (f85.r1(jE) == f85.r1(iVar.K.s) && ((i = (xt3Var = iVar.K).e) == 2 || i == 3)) {
                                    j3 = xt3Var.s;
                                    cv2_b = cv2_bQ;
                                    i2 = 2;
                                    z = z;
                                    j4 = j3;
                                    jMax = j6;
                                } else {
                                    jMax = j6;
                                }
                            } catch (Throwable th) {
                                th = th;
                                jMax = j6;
                                j2 = jLongValue;
                                iVar.K = iVar.e0(cv2_bQ, j2, jMax, j2, z, 2);
                                throw th;
                            }
                        } else {
                            jE = jLongValue;
                        }
                        if (iVar.G) {
                            for (l54 l54Var : iVar.a) {
                                if (l54Var.y() && l54Var.m() == 2) {
                                    iVar.H = true;
                                    break;
                                }
                            }
                        }
                        long jC1 = iVar.c1(cv2_bQ, jE, iVar.K.e == 4);
                        z = (jLongValue != jC1) | z;
                        try {
                            xt3 xt3Var3 = iVar.K;
                            iz4 iz4Var = xt3Var3.a;
                            long j7 = jMax;
                            cv2$b cv2_b2 = cv2_bQ;
                            try {
                                iVar.d2(iz4Var, cv2_b2, iz4Var, xt3Var3.b, j7, true);
                                cv2_b = cv2_b2;
                                jMax = j7;
                                j3 = jC1;
                                i2 = 2;
                                j4 = j3;
                                iVar = this;
                            } catch (Throwable th2) {
                                th = th2;
                                cv2_bQ = cv2_b2;
                                jMax = j7;
                                j2 = jC1;
                                iVar.K = iVar.e0(cv2_bQ, j2, jMax, j2, z, 2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cv2_bQ = cv2_bQ;
                        }
                    }
                    iVar.K = iVar.e0(cv2_b, j3, jMax, j4, z, i2);
                }
                iVar.Y = i_h;
                z = z;
                cv2_b = cv2_bQ;
                j3 = jLongValue;
                i2 = 2;
                j4 = j3;
                iVar = this;
                iVar.K = iVar.e0(cv2_b, j3, jMax, j4, z, i2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void b2(boolean z, int i, int i2, int i3) {
        boolean z2 = z && i != -1;
        int iY1 = Y1(i, i3);
        int iE2 = e2(i, i2, this.G);
        xt3 xt3Var = this.K;
        if (xt3Var.l == z2 && xt3Var.n == iE2 && xt3Var.m == iY1) {
            return;
        }
        this.K = xt3Var.e(z2, iY1, iE2);
        f2(false, false);
        E0(z2);
        if (!M1()) {
            T1();
            c2();
            xt3 xt3Var2 = this.K;
            if (xt3Var2.p) {
                this.K = xt3Var2.i(false);
            }
            this.s.K(this.Z);
            return;
        }
        int i4 = this.K.e;
        if (i4 == 3) {
            this.o.g();
            Q1();
            this.h.l(2);
        } else if (i4 == 2) {
            this.h.l(2);
        }
    }

    @Override // androidx.media3.exoplayer.n$d
    public void c() {
        this.h.n(2);
        this.h.l(22);
    }

    public final void c0(zt3 zt3Var, float f, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                this.L.b(1);
            }
            this.K = this.K.g(zt3Var);
        }
        h2(zt3Var.a);
        for (l54 l54Var : this.a) {
            l54Var.Q(f, zt3Var.a);
        }
    }

    public final long c1(cv2$b cv2_b, long j, boolean z) {
        return d1(cv2_b, j, this.s.u() != this.s.y(), z);
    }

    public final void c2() {
        l lVarU = this.s.u();
        if (lVarU == null) {
            return;
        }
        long jI = lVarU.f ? lVarU.a.i() : -9223372036854775807L;
        if (jI != -9223372036854775807L) {
            if (!lVarU.s()) {
                this.s.N(lVarU);
                Y(false);
                m0();
            }
            R0(jI, true);
            if (jI != this.K.s) {
                xt3 xt3Var = this.K;
                long j = jI;
                this.K = e0(xt3Var.b, j, xt3Var.c, j, true, 5);
            }
        } else {
            long j2 = this.o.j(lVarU != this.s.y());
            this.Z = j2;
            long jC = lVarU.C(j2);
            t0(this.K.s, jC);
            if (this.o.u()) {
                boolean z = !this.L.d;
                xt3 xt3Var2 = this.K;
                this.K = e0(xt3Var2.b, jC, xt3Var2.c, jC, z, 6);
            } else {
                this.K.o(jC);
            }
        }
        this.K.q = this.s.n().j();
        this.K.r = S();
        xt3 xt3Var3 = this.K;
        if (xt3Var3.l && xt3Var3.e == 3 && P1(xt3Var3.a, xt3Var3.b) && this.K.o.a == 1.0f) {
            float fA = this.u.a(J(), this.K.r);
            if (this.o.b().a != fA) {
                l1(this.K.o.b(fA));
                c0(this.K.o, this.o.b().a, false, false);
            }
        }
    }

    @Override // defpackage.rf$a
    public void d(float f) {
        this.h.l(34);
    }

    public final void d0(zt3 zt3Var, boolean z) {
        c0(zt3Var, zt3Var.a, true, z);
    }

    public final long d1(cv2$b cv2_b, long j, boolean z, boolean z2) {
        m mVar;
        T1();
        boolean z3 = true;
        f2(false, true);
        if (z2 || this.K.e == 3) {
            F1(2);
        }
        l lVarU = this.s.u();
        l lVarK = lVarU;
        while (lVarK != null && !cv2_b.equals(lVarK.h.a)) {
            lVarK = lVarK.k();
        }
        if (z || lVarU != lVarK || (lVarK != null && lVarK.D(j) < 0)) {
            C();
            if (lVarK != null) {
                while (true) {
                    l lVarU2 = this.s.u();
                    mVar = this.s;
                    if (lVarU2 == lVarK) {
                        break;
                    }
                    mVar.b();
                }
                mVar.N(lVarK);
                lVarK.B(1000000000000L);
                F();
                lVarK.i = true;
            }
        }
        A();
        m mVar2 = this.s;
        if (lVarK != null) {
            mVar2.N(lVarK);
            if (!lVarK.f) {
                lVarK.h = lVarK.h.b(j);
            } else if (lVarK.g) {
                if (this.G && this.E.i && N1(lVarK, j)) {
                    z3 = false;
                } else {
                    j = lVarK.a.g(j);
                    lVarK.a.s(j - this.m, this.n);
                }
            }
            R0(j, z3);
            m0();
        } else {
            mVar2.g();
            R0(j, true);
        }
        Y(false);
        this.h.l(2);
        return j;
    }

    public final void d2(iz4 iz4Var, cv2$b cv2_b, iz4 iz4Var2, cv2$b cv2_b2, long j, boolean z) {
        if (!P1(iz4Var, cv2_b)) {
            zt3 zt3Var = cv2_b.b() ? zt3.d : this.K.o;
            if (this.o.b().equals(zt3Var)) {
                return;
            }
            l1(zt3Var);
            c0(this.K.o, zt3Var.a, false, false);
            return;
        }
        iz4Var.n(iz4Var.h(cv2_b.a, this.l).c, this.k);
        this.u.d((eu2$g) f85.h(this.k.j));
        if (j != -9223372036854775807L) {
            this.u.e(M(iz4Var, cv2_b.a, j));
            return;
        }
        if (!Objects.equals(!iz4Var2.q() ? iz4Var2.n(iz4Var2.h(cv2_b2.a, this.l).c, this.k).a : null, this.k.a) || z) {
            this.u.e(-9223372036854775807L);
        }
    }

    @Override // defpackage.rf$a
    public void e(int i) {
        this.h.h(33, i, 0).a();
    }

    public final xt3 e0(cv2$b cv2_b, long j, long j2, long j3, boolean z, int i) {
        List list;
        e25 e25Var;
        n25 n25Var;
        this.e0 = (!this.e0 && j == this.K.s && cv2_b.equals(this.K.b)) ? false : true;
        Q0();
        xt3 xt3Var = this.K;
        e25 e25Var2 = xt3Var.h;
        n25 n25Var2 = xt3Var.i;
        List listOf = xt3Var.j;
        if (this.t.t()) {
            l lVarU = this.s.u();
            e25 e25VarO = lVarU == null ? e25.d : lVarU.o();
            n25 n25VarP = lVarU == null ? this.e : lVarU.p();
            List listI = I(n25VarP.c);
            if (lVarU != null) {
                wu2 wu2Var = lVarU.h;
                if (wu2Var.c != j2) {
                    lVarU.h = wu2Var.a(j2);
                }
            }
            v0();
            e25Var = e25VarO;
            n25Var = n25VarP;
            list = listI;
        } else {
            if (!cv2_b.equals(this.K.b)) {
                e25Var2 = e25.d;
                n25Var2 = this.e;
                listOf = com.google.common.collect.p.of();
            }
            list = listOf;
            e25Var = e25Var2;
            n25Var = n25Var2;
        }
        if (z) {
            this.L.d(i);
        }
        return this.K.d(cv2_b, j, j2, j3, S(), e25Var, n25Var, list);
    }

    public final void e1(o oVar) {
        if (oVar.e() == -9223372036854775807L) {
            f1(oVar);
            return;
        }
        if (this.K.a.q()) {
            this.p.add(new i$d(oVar));
            return;
        }
        i$d i_d = new i$d(oVar);
        iz4 iz4Var = this.K.a;
        if (!T0(i_d, iz4Var, iz4Var, this.S, this.T, this.k, this.l)) {
            oVar.j(false);
        } else {
            this.p.add(i_d);
            Collections.sort(this.p);
        }
    }

    @Override // defpackage.ke4$a
    public /* bridge */ /* synthetic */ void f(ke4 ke4Var) {
        G0((vu2) ke4Var);
    }

    public final boolean f0() {
        l lVarY = this.s.y();
        if (!lVarY.f) {
            return false;
        }
        int i = 0;
        while (true) {
            l54[] l54VarArr = this.a;
            if (i >= l54VarArr.length) {
                return true;
            }
            if (!l54VarArr[i].o(lVarY)) {
                return false;
            }
            i++;
        }
    }

    public final void f1(o oVar) {
        if (oVar.b() != this.j) {
            this.h.e(15, oVar).a();
            return;
        }
        z(oVar);
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.l(2);
        }
    }

    public final void f2(boolean z, boolean z2) {
        this.P = z;
        this.Q = (!z || z2) ? -9223372036854775807L : this.q.d();
    }

    @Override // androidx.media3.exoplayer.o$a
    public void g(o oVar) {
        if (!this.M && this.j.getThread().isAlive()) {
            this.h.e(14, oVar).a();
        } else {
            nn2.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            oVar.j(false);
        }
    }

    public final boolean g0() {
        if (this.x) {
            return true;
        }
        return this.G && this.E.g;
    }

    public final void g1(o oVar) {
        Looper looperB = oVar.b();
        if (looperB.getThread().isAlive()) {
            this.q.c(looperB, null).j(new vc1(this, oVar));
        } else {
            nn2.h("TAG", "Trying to send message on a dead thread.");
            oVar.j(false);
        }
    }

    public final boolean g2() {
        i iVar;
        l lVarY = this.s.y();
        n25 n25VarP = lVarY.p();
        int i = 0;
        boolean z = true;
        int i2 = 0;
        while (true) {
            l54[] l54VarArr = this.a;
            if (i2 >= l54VarArr.length) {
                break;
            }
            int iH = l54VarArr[i2].h();
            int iJ = this.a[i2].J(lVarY, n25VarP, this.o);
            if ((iJ & 2) != 0 && this.W) {
                o1(false);
            }
            this.X -= iH - this.a[i2].h();
            z &= (iJ & 1) != 0;
            i2++;
        }
        if (z) {
            while (i < this.a.length) {
                if (!n25VarP.c(i) || this.a[i].x(lVarY)) {
                    iVar = this;
                } else {
                    iVar = this;
                    iVar.E(lVarY, i, false, lVarY.n());
                }
                i++;
                this = iVar;
            }
        }
        return z;
    }

    @Override // defpackage.l95
    public void h(long j, long j2, zr1 zr1Var, MediaFormat mediaFormat) {
        if (this.H) {
            this.h.b(37).a();
        }
    }

    public final void h1(long j) {
        for (l54 l54Var : this.a) {
            l54Var.N(j);
        }
    }

    public final void h2(float f) {
        for (l lVarU = this.s.u(); lVarU != null; lVarU = lVarU.k()) {
            for (xc1 xc1Var : lVarU.p().c) {
                if (xc1Var != null) {
                    xc1Var.g(f);
                }
            }
        }
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        m mVar;
        cv2$b cv2_b;
        l lVarY;
        int i2 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    r1(z, i3 >> 4, true, i3 & 15);
                    break;
                case 2:
                    D();
                    break;
                case 3:
                    b1((i$h) message.obj);
                    break;
                case 4:
                    t1((zt3) message.obj);
                    break;
                case 5:
                    B1((yd4) message.obj);
                    break;
                case 6:
                    S1(false, true);
                    break;
                case 7:
                    K0((ai0) message.obj);
                    return true;
                case 8:
                    b0((vu2) message.obj);
                    break;
                case 9:
                    W((vu2) message.obj);
                    break;
                case 10:
                    N0();
                    break;
                case 11:
                    w1(message.arg1);
                    break;
                case 12:
                    D1(message.arg1 != 0);
                    break;
                case 13:
                    k1(message.arg1 != 0, (ai0) message.obj);
                    break;
                case 14:
                    e1((o) message.obj);
                    break;
                case 15:
                    g1((o) message.obj);
                    break;
                case 16:
                    d0((zt3) message.obj, false);
                    break;
                case 17:
                    m1((i$b) message.obj);
                    break;
                case 18:
                    s((i$b) message.obj, message.arg1);
                    break;
                case 19:
                    ch5.a(message.obj);
                    C0(null);
                    break;
                case 20:
                    M0(message.arg1, message.arg2, (kh4) message.obj);
                    break;
                case JSONToken.SET /* 21 */:
                    E1((kh4) message.obj);
                    break;
                case JSONToken.TREE_SET /* 22 */:
                    B0();
                    break;
                case JSONToken.UNDEFINED /* 23 */:
                    p1(message.arg1 != 0);
                    break;
                case JSONToken.SEMI /* 24 */:
                default:
                    return false;
                case JSONToken.DOT /* 25 */:
                    w();
                    break;
                case JSONToken.HEX /* 26 */:
                    O0();
                    break;
                case 27:
                    W1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    u1((ExoPlayer$c) message.obj);
                    break;
                case 29:
                    I0();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    I1(pair.first, (ai0) pair.second);
                    break;
                case 31:
                    j1((gf) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    J1(((Float) message.obj).floatValue());
                    break;
                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                    U(message.arg1);
                    break;
                case 34:
                    V();
                    break;
                case 35:
                    G1((l95) message.obj);
                    break;
                case 36:
                    y1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.H = false;
                    i$h i_h = this.I;
                    if (i_h != null) {
                        b1(i_h);
                        this.I = null;
                    }
                    break;
                case 38:
                    A1((ud4) message.obj);
                    break;
            }
        } catch (g e) {
            e = e;
            if (e.type == 1 && (lVarY = this.s.y()) != null && e.mediaPeriodId == null) {
                e = e.copyWithMediaPeriodId(lVarY.h.a);
            }
            if (e.type == 1 && (cv2_b = e.mediaPeriodId) != null && j0(e.rendererIndex, cv2_b)) {
                this.l0 = true;
                A();
                l lVarX = this.s.x();
                l lVarU = this.s.u();
                if (this.s.u() != lVarX) {
                    while (lVarU != null && lVarU.k() != lVarX) {
                        lVarU = lVarU.k();
                    }
                }
                this.s.N(lVarU);
                if (this.K.e != 4) {
                    m0();
                    this.h.l(2);
                }
            } else {
                g gVar = this.f0;
                if (gVar != null) {
                    gVar.addSuppressed(e);
                    e = this.f0;
                }
                if (e.type == 1 && this.s.u() != this.s.y()) {
                    while (true) {
                        l lVarU2 = this.s.u();
                        l lVarY2 = this.s.y();
                        mVar = this.s;
                        if (lVarU2 == lVarY2) {
                            break;
                        }
                        mVar.b();
                    }
                    l lVar = (l) fw3.n(mVar.u());
                    p0();
                    wu2 wu2Var = lVar.h;
                    cv2$b cv2_b2 = wu2Var.a;
                    long j = wu2Var.b;
                    this.K = e0(cv2_b2, j, wu2Var.c, j, true, 0);
                }
                if (e.isRecoverable && (this.f0 == null || (i = e.errorCode) == 5004 || i == 5003)) {
                    nn2.i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f0 == null) {
                        this.f0 = e;
                    }
                    mz1 mz1Var = this.h;
                    mz1Var.i(mz1Var.e(25, e));
                } else {
                    nn2.d("ExoPlayerImplInternal", "Playback error", e);
                    S1(true, false);
                    this.K = this.K.f(e);
                }
            }
        } catch (dq e2) {
            X(e2, 1002);
        } catch (RuntimeException e3) {
            g gVarCreateForUnexpected = g.createForUnexpected(e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1000);
            nn2.d("ExoPlayerImplInternal", "Playback error", gVarCreateForUnexpected);
            S1(true, false);
            this.K = this.K.f(gVarCreateForUnexpected);
        } catch (rn0 e4) {
            X(e4, e4.reason);
        } catch (rp3 e5) {
            int i4 = e5.dataType;
            if (i4 == 1) {
                i2 = e5.contentIsMalformed ? 3001 : 3003;
            } else if (i4 == 4) {
                i2 = e5.contentIsMalformed ? 3002 : wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED;
            }
            X(e5, i2);
        } catch (x31$a e6) {
            X(e6, e6.errorCode);
        } catch (IOException e7) {
            X(e7, 2000);
        }
        p0();
        return true;
    }

    public final boolean i0(l lVar) {
        return (lVar == null || lVar.r() || lVar.l() == Long.MIN_VALUE) ? false : true;
    }

    public void i1(gf gfVar, boolean z) {
        this.h.d(31, z ? 1 : 0, 0, gfVar).a();
    }

    @Override // defpackage.vu2$a
    public void j(vu2 vu2Var) {
        this.h.e(8, vu2Var).a();
    }

    public final boolean j0(int i, cv2$b cv2_b) {
        if (this.s.x() == null || !this.s.x().h.a.equals(cv2_b)) {
            return false;
        }
        return this.a[i].v(this.s.x());
    }

    public final void j1(gf gfVar, boolean z) {
        this.d.l(gfVar);
        rf rfVar = this.B;
        if (!z) {
            gfVar = null;
        }
        rfVar.k(gfVar);
        Z1();
    }

    public final boolean k0() {
        l lVarU = this.s.u();
        long j = lVarU.h.e;
        if (lVarU.f) {
            return j == -9223372036854775807L || this.K.s < j || !M1();
        }
        return false;
    }

    public final void k1(boolean z, ai0 ai0Var) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                for (l54 l54Var : this.a) {
                    l54Var.L();
                }
            }
        }
        if (ai0Var != null) {
            ai0Var.f();
        }
    }

    public final void l1(zt3 zt3Var) {
        this.h.n(16);
        this.o.c(zt3Var);
    }

    public final void m0() {
        boolean zL1 = L1();
        this.R = zL1;
        if (zL1) {
            l lVar = (l) fw3.n(this.s.n());
            lVar.e(new k$b().f(lVar.C(this.Z)).g(this.o.b().a).e(this.Q).d());
        }
        U1();
    }

    public final void m1(i$b i_b) throws Throwable {
        this.L.b(1);
        if (i$b.a(i_b) != -1) {
            this.Y = new i$h(new kv3(i$b.b(i_b), i$b.c(i_b)), i$b.a(i_b), i$b.d(i_b));
        }
        a0(this.t.B(i$b.b(i_b), i$b.c(i_b)), false);
    }

    public final void n0() {
        this.s.I();
        l lVarW = this.s.w();
        if (lVarW != null) {
            if ((!lVarW.e || lVarW.f) && !lVarW.a.h()) {
                if (this.f.b(this.w, this.K.a, lVarW.h.a, lVarW.f ? lVarW.a.r() : 0L)) {
                    if (lVarW.e) {
                        lVarW.e(new k$b().f(lVarW.C(this.Z)).g(this.o.b().a).e(this.Q).d());
                    } else {
                        lVarW.v(this, lVarW.h.b);
                    }
                }
            }
        }
    }

    public void n1(List list, int i, long j, kh4 kh4Var) {
        this.h.e(17, new i$b(list, kh4Var, i, j, null)).a();
    }

    public final void o0() {
        for (l54 l54Var : this.a) {
            l54Var.D();
        }
    }

    public final void o1(boolean z) {
        if (z == this.W) {
            return;
        }
        this.W = z;
        if (z || !this.K.p) {
            return;
        }
        this.h.l(2);
    }

    public final void p0() {
        this.L.c(this.K);
        if (i$e.a(this.L)) {
            this.r.a(this.L);
            this.L = new i$e(this.K);
        }
    }

    public final void p1(boolean z) {
        this.N = z;
        Q0();
        if (!this.O || this.s.y() == this.s.u()) {
            return;
        }
        a1(true);
        Y(false);
    }

    public final void q0() {
        i iVar;
        l lVarX = this.s.x();
        if (lVarX == null) {
            return;
        }
        n25 n25VarP = lVarX.p();
        int i = 0;
        while (i < this.a.length) {
            if (n25VarP.c(i) && this.a[i].s() && !this.a[i].u()) {
                this.a[i].X();
                iVar = this;
                iVar.E(lVarX, i, false, lVarX.n());
            } else {
                iVar = this;
            }
            i++;
            this = iVar;
        }
        i iVar2 = this;
        if (iVar2.v()) {
            iVar2.k0 = lVarX.a.i();
            if (lVarX.s()) {
                return;
            }
            iVar2.s.N(lVarX);
            iVar2.Y(false);
            iVar2.m0();
        }
    }

    public void q1(boolean z, int i, int i2) {
        this.h.h(1, z ? 1 : 0, i | (i2 << 4)).a();
    }

    public final void r0(int i) {
        l54 l54Var = this.a[i];
        try {
            l54Var.G((l) fw3.n(this.s.u()));
        } catch (IOException | RuntimeException e) {
            int iM = l54Var.m();
            if (iM != 3 && iM != 5) {
                throw e;
            }
            n25 n25VarP = this.s.u().p();
            nn2.d("ExoPlayerImplInternal", "Disabling track due to error: " + zr1.h(n25VarP.c[i].k()), e);
            n25 n25Var = new n25((k54[]) n25VarP.b.clone(), (xc1[]) n25VarP.c.clone(), n25VarP.d, n25VarP.e);
            n25Var.b[i] = null;
            n25Var.c[i] = null;
            B(i);
            this.s.u().a(n25Var, this.K.s, false);
        }
    }

    public final void r1(boolean z, int i, boolean z2, int i2) {
        this.L.b(z2 ? 1 : 0);
        a2(z, i, i2);
    }

    public final void s(i$b i_b, int i) throws Throwable {
        this.L.b(1);
        n nVar = this.t;
        if (i == -1) {
            i = nVar.r();
        }
        a0(nVar.f(i, i$b.b(i_b), i$b.c(i_b)), false);
    }

    public final void s0(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.z.j(new sc1(this, i, z));
        }
    }

    public void s1(zt3 zt3Var) {
        this.h.e(4, zt3Var).a();
    }

    public final void t() {
        n25 n25VarP = this.s.u().p();
        for (int i = 0; i < this.a.length; i++) {
            if (n25VarP.c(i)) {
                this.a[i].f();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(long j, long j2) {
        if (this.p.isEmpty() || this.K.b.b()) {
            return;
        }
        if (this.e0) {
            j--;
            this.e0 = false;
        }
        xt3 xt3Var = this.K;
        int iB = xt3Var.a.b(xt3Var.b.a);
        int iMin = Math.min(this.d0, this.p.size());
        i$d i_d = iMin > 0 ? (i$d) this.p.get(iMin - 1) : null;
        while (i_d != null) {
            int i = i_d.b;
            if (i <= iB && (i != iB || i_d.c <= j)) {
                break;
            }
            int i2 = iMin - 1;
            i_d = i2 > 0 ? (i$d) this.p.get(iMin - 2) : null;
            iMin = i2;
        }
        if (iMin < this.p.size()) {
            i$d i_d2 = (i$d) this.p.get(iMin);
            while (i_d2 != null && i_d2.d != null) {
                int i3 = i_d2.b;
                if (i3 >= iB && (i3 != iB || i_d2.c > j)) {
                    break;
                }
                iMin++;
                i_d2 = iMin < this.p.size() ? (i$d) this.p.get(iMin) : null;
            }
            while (i_d2 != null && i_d2.d != null && i_d2.b == iB) {
                long j3 = i_d2.c;
                if (j3 <= j || j3 > j2) {
                    break;
                }
                try {
                    f1(i_d2.a);
                    if (i_d2.a.a() || i_d2.a.i()) {
                        this.p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    i_d2 = iMin < this.p.size() ? (i$d) this.p.get(iMin) : null;
                } catch (Throwable th) {
                    if (i_d2.a.a() || i_d2.a.i()) {
                        this.p.remove(iMin);
                    }
                    throw th;
                }
            }
            this.d0 = iMin;
        }
    }

    public final void t1(zt3 zt3Var) {
        l1(zt3Var);
        d0(this.o.b(), true);
    }

    public final void u() {
        for (l54 l54Var : this.a) {
            l54Var.R(this.G ? this.E : null);
        }
    }

    public final boolean u0() {
        wu2 wu2VarT;
        this.s.K(this.Z);
        boolean z = false;
        if (this.s.T() && (wu2VarT = this.s.t(this.Z, this.K)) != null) {
            l lVarH = this.s.h(wu2VarT);
            if (!lVarH.e) {
                lVarH.v(this, wu2VarT.b);
            } else if (lVarH.f) {
                this.h.e(8, lVarH.a).a();
            }
            if (this.s.u() == lVarH) {
                R0(wu2VarT.b, true);
            }
            Y(false);
            z = true;
        }
        if (!this.R) {
            m0();
            return z;
        }
        this.R = i0(this.s.n());
        U1();
        return z;
    }

    public final void u1(ExoPlayer$c exoPlayer$c) {
        this.i0 = exoPlayer$c;
        this.s.V(this.K.a, exoPlayer$c);
    }

    public final boolean v() {
        if (!this.A) {
            return false;
        }
        for (l54 l54Var : this.a) {
            if (l54Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final void v0() {
        l lVarU;
        boolean z;
        if (this.s.u() == this.s.y() && (lVarU = this.s.u()) != null) {
            n25 n25VarP = lVarU.p();
            boolean z2 = false;
            int i = 0;
            boolean z3 = false;
            while (true) {
                if (i >= this.a.length) {
                    z = true;
                    break;
                }
                if (n25VarP.c(i)) {
                    if (this.a[i].m() != 1) {
                        z = false;
                        break;
                    } else if (n25VarP.b[i].a != 0) {
                        z3 = true;
                    }
                }
                i++;
            }
            if (z3 && z) {
                z2 = true;
            }
            o1(z2);
        }
    }

    public void v1(int i) {
        this.h.h(11, i, 0).a();
    }

    public final void w() {
        O0();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    public final void w0() {
        boolean z;
        boolean z2 = false;
        while (this.K1()) {
            if (z2) {
                this.p0();
            }
            this.l0 = false;
            l lVar = (l) fw3.n(this.s.b());
            if (this.K.b.a.equals(lVar.h.a.a)) {
                cv2$b cv2_b = this.K.b;
                if (cv2_b.b == -1) {
                    cv2$b cv2_b2 = lVar.h.a;
                    if (cv2_b2.b != -1 || cv2_b.e == cv2_b2.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            wu2 wu2Var = lVar.h;
            cv2$b cv2_b3 = wu2Var.a;
            long j = wu2Var.b;
            i iVar = this;
            iVar.K = iVar.e0(cv2_b3, j, wu2Var.c, j, !z, 0);
            iVar.Q0();
            iVar.c2();
            if (iVar.v() && lVar == iVar.s.x()) {
                iVar.o0();
            }
            if (iVar.K.e == 3) {
                iVar.Q1();
            }
            iVar.t();
            z2 = true;
            this = iVar;
        }
    }

    public final void w1(int i) {
        this.S = i;
        int iX = this.s.X(this.K.a, i);
        if ((iX & 1) != 0) {
            a1(true);
        } else if ((iX & 2) != 0) {
            A();
        }
        Y(false);
    }

    @Override // androidx.media3.exoplayer.e$a
    public void x(zt3 zt3Var) {
        this.h.e(16, zt3Var).a();
    }

    public final void x0(boolean z) {
        if (this.i0.a == -9223372036854775807L) {
            return;
        }
        if (z || !this.K.a.equals(this.j0)) {
            iz4 iz4Var = this.K.a;
            this.j0 = iz4Var;
            this.s.B(iz4Var);
        }
        n0();
    }

    public void x1(boolean z) {
        this.h.e(36, Boolean.valueOf(z)).a();
    }

    public final l y(wu2 wu2Var, long j) {
        return new l(this.b, j, this.d, this.f.e(this.w), this.t, wu2Var, this.e, this.i0.a);
    }

    public final void y0() {
        l lVarX;
        if (this.O || !this.A || this.l0 || v() || (lVarX = this.s.x()) == null || lVarX != this.s.y() || lVarX.k() == null || !lVarX.k().f || K(lVarX.k()) > 10000000) {
            return;
        }
        this.s.c();
        q0();
    }

    public final void y1(boolean z) throws Throwable {
        if (!z) {
            if (this.I != null && this.H && !this.h.c(37)) {
                this.J++;
            }
            int i = this.J;
            if (i > 0) {
                this.z.j(new rc1(this, i));
            }
            this.J = 0;
            this.H = false;
            this.h.n(37);
            i$h i_h = this.I;
            if (i_h != null) {
                b1(i_h);
                this.I = null;
                this.H = false;
            }
        }
        this.G = z;
        u();
    }

    public final void z(o oVar) {
        if (oVar.i()) {
            return;
        }
        try {
            oVar.f().v(oVar.h(), oVar.d());
        } finally {
            oVar.j(true);
        }
    }

    public final void z0() {
        l lVarY = this.s.y();
        if (lVarY == null) {
            return;
        }
        int i = 0;
        if (lVarY.k() == null || this.O) {
            if (lVarY.h.j || this.O) {
                l54[] l54VarArr = this.a;
                int length = l54VarArr.length;
                while (i < length) {
                    l54 l54Var = l54VarArr[i];
                    if (l54Var.x(lVarY) && l54Var.r(lVarY)) {
                        long j = lVarY.h.e;
                        l54Var.O(lVarY, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : lVarY.m() + lVarY.h.e);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (f0()) {
            if (v() && this.s.x() == this.s.y()) {
                return;
            }
            if (lVarY.k().f || this.Z >= lVarY.k().n()) {
                if (!lVarY.k().f || K(lVarY.k()) <= 10000000) {
                    n25 n25VarP = lVarY.p();
                    l lVarD = this.s.d();
                    n25 n25VarP2 = lVarD.p();
                    iz4 iz4Var = this.K.a;
                    d2(iz4Var, lVarD.h.a, iz4Var, lVarY.h.a, -9223372036854775807L, false);
                    if (lVarD.f && ((this.A && this.k0 != -9223372036854775807L) || lVarD.a.i() != -9223372036854775807L)) {
                        this.k0 = -9223372036854775807L;
                        boolean z = this.A && !this.l0;
                        if (z) {
                            for (int i2 = 0; i2 < this.a.length; i2++) {
                                if (n25VarP2.c(i2) && this.a[i2].m() != -2 && !vz2.a(n25VarP2.c[i2].k().o, n25VarP2.c[i2].k().k) && !this.a[i2].u()) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            h1(lVarD.n());
                            if (lVarD.s()) {
                                return;
                            }
                            this.s.N(lVarD);
                            Y(false);
                            m0();
                            return;
                        }
                    }
                    l54[] l54VarArr2 = this.a;
                    int length2 = l54VarArr2.length;
                    while (i < length2) {
                        l54VarArr2[i].F(n25VarP, n25VarP2, lVarD.n());
                        i++;
                    }
                }
            }
        }
    }

    public void z1(ud4 ud4Var) {
        this.h.e(38, ud4Var).a();
    }
}
