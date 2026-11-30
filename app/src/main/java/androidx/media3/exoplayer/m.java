package androidx.media3.exoplayer;

import android.util.Pair;
import defpackage.cv2$b;
import defpackage.h9;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.iz4$c;
import defpackage.mz1;
import defpackage.vu2;
import defpackage.wu2;
import defpackage.xt3;
import defpackage.xu2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m {
    public final h9 c;
    public final mz1 d;
    public final l$a e;
    public long f;
    public int g;
    public boolean h;
    public ExoPlayer$c i;
    public l j;
    public l k;
    public l l;
    public l m;
    public l n;
    public int o;
    public Object p;
    public long q;
    public final iz4$b a = new iz4$b();
    public final iz4$c b = new iz4$c();
    public List r = new ArrayList();

    public m(h9 h9Var, mz1 mz1Var, l$a l_a, ExoPlayer$c exoPlayer$c) {
        this.c = h9Var;
        this.d = mz1Var;
        this.e = l_a;
        this.i = exoPlayer$c;
    }

    public static boolean H(iz4$b iz4_b) {
        int iC = iz4_b.c();
        if (iC != 0 && ((iC != 1 || !iz4_b.r(0)) && iz4_b.s(iz4_b.p()))) {
            long jI = 0;
            if (iz4_b.e(0L) == -1) {
                if (iz4_b.d == 0) {
                    return true;
                }
                int i = iC - (iz4_b.r(iC + (-1)) ? 2 : 1);
                for (int i2 = 0; i2 <= i; i2++) {
                    jI += iz4_b.i(i2);
                }
                if (iz4_b.d <= jI) {
                    return true;
                }
            }
        }
        return false;
    }

    public static cv2$b P(iz4 iz4Var, Object obj, long j, long j2, iz4$c iz4_c, iz4$b iz4_b) {
        iz4Var.h(obj, iz4_b);
        iz4Var.n(iz4_b.c, iz4_c);
        for (int iB = iz4Var.b(obj); H(iz4_b) && iB <= iz4_c.o; iB++) {
            iz4Var.g(iB, iz4_b, true);
            obj = fw3.n(iz4_b.b);
        }
        iz4Var.h(obj, iz4_b);
        int iE = iz4_b.e(j);
        return iE == -1 ? new cv2$b(obj, j2, iz4_b.d(j)) : new cv2$b(obj, iE, iz4_b.l(iE), j2);
    }

    public static /* synthetic */ void a(m mVar, com.google.common.collect.p$a p_a, cv2$b cv2_b) {
        mVar.c.U(p_a.n(), cv2_b);
    }

    public static boolean e(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    public final boolean A(Object obj, iz4 iz4Var) {
        int iC = iz4Var.h(obj, this.a).c();
        int iP = this.a.p();
        if (iC <= 0 || !this.a.s(iP)) {
            return false;
        }
        return iC > 1 || this.a.f(iP) != Long.MIN_VALUE;
    }

    public void B(iz4 iz4Var) {
        l lVar;
        m mVar;
        if (this.i.a == -9223372036854775807L || (lVar = this.m) == null) {
            M();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairI = i(iz4Var, lVar.h.a.a, 0L);
        if (pairI == null || iz4Var.n(iz4Var.h(pairI.first, this.a).c, this.b).e()) {
            mVar = this;
        } else {
            long jS = S(pairI.first);
            if (jS == -1) {
                jS = this.f;
                this.f = 1 + jS;
            }
            mVar = this;
            wu2 wu2VarR = mVar.r(iz4Var, pairI.first, ((Long) pairI.second).longValue(), jS);
            l lVarO = mVar.O(wu2VarR);
            if (lVarO == null) {
                lVarO = mVar.e.a(wu2VarR, (lVar.m() + lVar.h.e) - wu2VarR.b);
            }
            arrayList.add(lVarO);
        }
        mVar.L(arrayList);
    }

    public final boolean C(cv2$b cv2_b) {
        return !cv2_b.b() && cv2_b.e == -1;
    }

    public final boolean D(iz4 iz4Var, cv2$b cv2_b, boolean z) {
        int iB = iz4Var.b(cv2_b.a);
        return !iz4Var.n(iz4Var.f(iB, this.a).c, this.b).i && iz4Var.r(iB, this.a, this.b, this.g, this.h) && z;
    }

    public final boolean E(iz4 iz4Var, cv2$b cv2_b) {
        if (C(cv2_b)) {
            return iz4Var.n(iz4Var.h(cv2_b.a, this.a).c, this.b).o == iz4Var.b(cv2_b.a);
        }
        return false;
    }

    public boolean F(vu2 vu2Var) {
        l lVar = this.m;
        return lVar != null && lVar.a == vu2Var;
    }

    public boolean G(vu2 vu2Var) {
        l lVar = this.n;
        return lVar != null && lVar.a == vu2Var;
    }

    public void I() {
        l lVar = this.n;
        if (lVar == null || lVar.t()) {
            this.n = null;
            for (int i = 0; i < this.r.size(); i++) {
                l lVar2 = (l) this.r.get(i);
                if (!lVar2.t()) {
                    this.n = lVar2;
                    return;
                }
            }
        }
    }

    public final void J() {
        com.google.common.collect.p$a p_aBuilder = com.google.common.collect.p.builder();
        for (l lVarK = this.j; lVarK != null; lVarK = lVarK.k()) {
            p_aBuilder.j(lVarK.h.a);
        }
        l lVar = this.k;
        this.d.j(new xu2(this, p_aBuilder, lVar == null ? null : lVar.h.a));
    }

    public void K(long j) {
        l lVar = this.m;
        if (lVar != null) {
            lVar.w(j);
        }
    }

    public final void L(List list) {
        for (int i = 0; i < this.r.size(); i++) {
            ((l) this.r.get(i)).x();
        }
        this.r = list;
        this.n = null;
        I();
    }

    public void M() {
        if (this.r.isEmpty()) {
            return;
        }
        L(new ArrayList());
    }

    public int N(l lVar) {
        fw3.n(lVar);
        int i = 0;
        if (lVar.equals(this.m)) {
            return 0;
        }
        this.m = lVar;
        while (lVar.k() != null) {
            lVar = (l) fw3.n(lVar.k());
            l lVar2 = this.k;
            if (lVar == lVar2) {
                lVar2 = this.j;
                this.k = lVar2;
                this.l = lVar2;
                i = 3;
            }
            if (lVar == this.l) {
                this.l = lVar2;
                i |= 2;
            }
            lVar.x();
            this.o--;
        }
        ((l) fw3.n(this.m)).A(null);
        J();
        return i;
    }

    public final l O(wu2 wu2Var) {
        for (int i = 0; i < this.r.size(); i++) {
            if (((l) this.r.get(i)).d(wu2Var)) {
                return (l) this.r.remove(i);
            }
        }
        return null;
    }

    public cv2$b Q(iz4 iz4Var, Object obj, long j) {
        long jR = R(iz4Var, obj);
        iz4Var.h(obj, this.a);
        iz4Var.n(this.a.c, this.b);
        boolean z = false;
        for (int iB = iz4Var.b(obj); iB >= this.b.n; iB--) {
            iz4Var.g(iB, this.a, true);
            boolean z2 = this.a.c() > 0;
            z |= z2;
            iz4$b iz4_b = this.a;
            if (iz4_b.e(iz4_b.d) != -1) {
                obj = fw3.n(this.a.b);
            }
            if (z && (!z2 || this.a.d != 0)) {
                break;
            }
        }
        return P(iz4Var, obj, j, jR, this.b, this.a);
    }

    public final long R(iz4 iz4Var, Object obj) {
        int iB;
        int i = iz4Var.h(obj, this.a).c;
        Object obj2 = this.p;
        if (obj2 != null && (iB = iz4Var.b(obj2)) != -1 && iz4Var.f(iB, this.a).c == i) {
            return this.q;
        }
        for (l lVarK = this.j; lVarK != null; lVarK = lVarK.k()) {
            if (lVarK.b.equals(obj)) {
                return lVarK.h.a.d;
            }
        }
        for (l lVarK2 = this.j; lVarK2 != null; lVarK2 = lVarK2.k()) {
            int iB2 = iz4Var.b(lVarK2.b);
            if (iB2 != -1 && iz4Var.f(iB2, this.a).c == i) {
                return lVarK2.h.a.d;
            }
        }
        long jS = S(obj);
        if (jS != -1) {
            return jS;
        }
        long j = this.f;
        this.f = 1 + j;
        if (this.j == null) {
            this.p = obj;
            this.q = j;
        }
        return j;
    }

    public final long S(Object obj) {
        for (int i = 0; i < this.r.size(); i++) {
            l lVar = (l) this.r.get(i);
            if (lVar.b.equals(obj)) {
                return lVar.h.a.d;
            }
        }
        return -1L;
    }

    public boolean T() {
        l lVar = this.m;
        if (lVar != null) {
            return !lVar.h.j && lVar.s() && this.m.h.e != -9223372036854775807L && this.o < 100;
        }
        return true;
    }

    public final int U(iz4 iz4Var) {
        iz4 iz4Var2;
        l lVarK = this.j;
        if (lVarK == null) {
            return 0;
        }
        int iB = iz4Var.b(lVarK.b);
        while (true) {
            iz4Var2 = iz4Var;
            iB = iz4Var2.d(iB, this.a, this.b, this.g, this.h);
            while (((l) fw3.n(lVarK)).k() != null && !lVarK.h.h) {
                lVarK = lVarK.k();
            }
            l lVarK2 = lVarK.k();
            if (iB == -1 || lVarK2 == null || iz4Var2.b(lVarK2.b) != iB) {
                break;
            }
            lVarK = lVarK2;
            iz4Var = iz4Var2;
        }
        int iN = N(lVarK);
        lVarK.h = z(iz4Var2, lVarK.h);
        return iN;
    }

    public void V(iz4 iz4Var, ExoPlayer$c exoPlayer$c) {
        this.i = exoPlayer$c;
        B(iz4Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    public int W(iz4 iz4Var, long j, long j2, long j3) {
        wu2 wu2VarZ;
        boolean z;
        l lVarK = this.j;
        l lVar = null;
        while (lVarK != null) {
            wu2 wu2Var = lVarK.h;
            if (lVar == null) {
                wu2VarZ = z(iz4Var, wu2Var);
            } else {
                wu2 wu2VarL = l(iz4Var, lVar, j);
                if (wu2VarL == null || !f(wu2Var, wu2VarL)) {
                    return N(lVar);
                }
                wu2VarZ = wu2VarL;
            }
            lVarK.h = wu2VarZ.a(wu2Var.c);
            if (wu2Var.e != wu2VarZ.e) {
                lVarK.E();
                long j4 = wu2VarZ.e;
                long jD = j4 == -9223372036854775807L ? Long.MAX_VALUE : lVarK.D(j4);
                boolean z2 = lVarK == this.k && !lVarK.h.g && (j2 == Long.MIN_VALUE || j2 >= jD);
                boolean z3 = lVarK == this.l && (j3 == Long.MIN_VALUE || j3 >= jD);
                int iN = N(lVarK);
                if (iN != 0) {
                    return iN;
                }
                long j5 = wu2Var.e;
                if (j5 == -9223372036854775807L && wu2Var.d == Long.MIN_VALUE) {
                    long j6 = wu2VarZ.d;
                    if (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                int i = (!z2 || (j5 == -9223372036854775807L && !z)) ? 0 : 1;
                return z3 ? i | 2 : i;
            }
            lVar = lVarK;
            lVarK = lVarK.k();
        }
        return 0;
    }

    public int X(iz4 iz4Var, int i) {
        this.g = i;
        return U(iz4Var);
    }

    public int Y(iz4 iz4Var, boolean z) {
        this.h = z;
        return U(iz4Var);
    }

    public l b() {
        l lVar = this.j;
        if (lVar == null) {
            return null;
        }
        if (lVar == this.k) {
            this.k = lVar.k();
        }
        l lVar2 = this.j;
        if (lVar2 == this.l) {
            this.l = lVar2.k();
        }
        this.j.x();
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            this.m = null;
            l lVar3 = this.j;
            this.p = lVar3.b;
            this.q = lVar3.h.a.d;
        }
        this.j = this.j.k();
        J();
        return this.j;
    }

    public l c() {
        this.l = ((l) fw3.n(this.l)).k();
        J();
        return (l) fw3.n(this.l);
    }

    public l d() {
        l lVar = this.l;
        l lVar2 = this.k;
        if (lVar == lVar2) {
            this.l = ((l) fw3.n(lVar2)).k();
        }
        this.k = ((l) fw3.n(this.k)).k();
        J();
        return (l) fw3.n(this.k);
    }

    public final boolean f(wu2 wu2Var, wu2 wu2Var2) {
        return wu2Var.b == wu2Var2.b && wu2Var.a.equals(wu2Var2.a);
    }

    public void g() {
        if (this.o == 0) {
            return;
        }
        l lVarK = (l) fw3.n(this.j);
        this.p = lVarK.b;
        this.q = lVarK.h.a.d;
        while (lVarK != null) {
            lVarK.x();
            lVarK = lVarK.k();
        }
        this.j = null;
        this.m = null;
        this.k = null;
        this.l = null;
        this.o = 0;
        J();
    }

    public l h(wu2 wu2Var) {
        l lVar = this.m;
        long jM = lVar == null ? 1000000000000L : (lVar.m() + this.m.h.e) - wu2Var.b;
        l lVarO = O(wu2Var);
        if (lVarO == null) {
            lVarO = this.e.a(wu2Var, jM);
        } else {
            lVarO.h = wu2Var;
            lVarO.B(jM);
        }
        l lVar2 = this.m;
        if (lVar2 != null) {
            lVar2.A(lVarO);
        } else {
            this.j = lVarO;
            this.k = lVarO;
            this.l = lVarO;
        }
        this.p = null;
        this.m = lVarO;
        this.o++;
        J();
        return lVarO;
    }

    public final Pair i(iz4 iz4Var, Object obj, long j) {
        int iE = iz4Var.e(iz4Var.h(obj, this.a).c, this.g, this.h);
        if (iE != -1) {
            return iz4Var.k(this.b, this.a, iE, -9223372036854775807L, j);
        }
        return null;
    }

    public final wu2 j(xt3 xt3Var) {
        return o(xt3Var.a, xt3Var.b, xt3Var.c, xt3Var.s);
    }

    public final wu2 k(iz4 iz4Var, l lVar, long j) {
        Object obj;
        long j2;
        wu2 wu2Var = lVar.h;
        int iD = iz4Var.d(iz4Var.b(wu2Var.a.a), this.a, this.b, this.g, this.h);
        if (iD == -1) {
            return null;
        }
        int i = iz4Var.g(iD, this.a, true).c;
        Object objN = fw3.n(this.a.b);
        long j3 = wu2Var.a.d;
        long j4 = 0;
        if (iz4Var.n(i, this.b).n == iD) {
            Pair pairK = iz4Var.k(this.b, this.a, i, -9223372036854775807L, Math.max(0L, j));
            if (pairK == null) {
                return null;
            }
            Object obj2 = pairK.first;
            long jLongValue = ((Long) pairK.second).longValue();
            l lVarK = lVar.k();
            if (lVarK == null || !lVarK.b.equals(obj2)) {
                long jS = S(obj2);
                if (jS == -1) {
                    jS = this.f;
                    this.f = 1 + jS;
                }
                j3 = jS;
            } else {
                j3 = lVarK.h.a.d;
            }
            obj = obj2;
            j2 = jLongValue;
            j4 = -9223372036854775807L;
        } else {
            obj = objN;
            j2 = 0;
        }
        cv2$b cv2_bP = P(iz4Var, obj, j2, j3, this.b, this.a);
        if (j4 != -9223372036854775807L && wu2Var.c != -9223372036854775807L) {
            boolean zA = A(wu2Var.a.a, iz4Var);
            if (cv2_bP.b() && zA) {
                j4 = wu2Var.c;
            } else if (zA) {
                j2 = wu2Var.c;
            }
        }
        return o(iz4Var, cv2_bP, j4, j2);
    }

    public final wu2 l(iz4 iz4Var, l lVar, long j) {
        wu2 wu2Var = lVar.h;
        long jM = (lVar.m() + wu2Var.e) - j;
        return wu2Var.h ? k(iz4Var, lVar, jM) : m(iz4Var, lVar, jM);
    }

    public final wu2 m(iz4 iz4Var, l lVar, long j) {
        wu2 wu2Var = lVar.h;
        cv2$b cv2_b = wu2Var.a;
        iz4Var.h(cv2_b.a, this.a);
        boolean z = wu2Var.g;
        if (!cv2_b.b()) {
            int i = cv2_b.e;
            if (i != -1 && this.a.r(i)) {
                return k(iz4Var, lVar, j);
            }
            int iL = this.a.l(cv2_b.e);
            boolean z2 = this.a.s(cv2_b.e) && this.a.h(cv2_b.e, iL) == 3;
            if (iL == this.a.a(cv2_b.e) || z2) {
                return q(iz4Var, cv2_b.a, s(iz4Var, cv2_b.a, cv2_b.e), wu2Var.e, cv2_b.d, false);
            }
            return p(iz4Var, cv2_b.a, cv2_b.e, iL, wu2Var.e, cv2_b.d, z);
        }
        int i2 = cv2_b.b;
        int iA = this.a.a(i2);
        if (iA == -1) {
            return null;
        }
        int iM = this.a.m(i2, cv2_b.c);
        if (iM < iA) {
            return p(iz4Var, cv2_b.a, i2, iM, wu2Var.c, cv2_b.d, z);
        }
        long jLongValue = wu2Var.c;
        if (jLongValue == -9223372036854775807L) {
            iz4$c iz4_c = this.b;
            iz4$b iz4_b = this.a;
            Pair pairK = iz4Var.k(iz4_c, iz4_b, iz4_b.c, -9223372036854775807L, Math.max(0L, j));
            if (pairK == null) {
                return null;
            }
            jLongValue = ((Long) pairK.second).longValue();
        }
        return q(iz4Var, cv2_b.a, Math.max(s(iz4Var, cv2_b.a, cv2_b.b), jLongValue), wu2Var.c, cv2_b.d, z);
    }

    public l n() {
        return this.m;
    }

    public final wu2 o(iz4 iz4Var, cv2$b cv2_b, long j, long j2) {
        iz4Var.h(cv2_b.a, this.a);
        boolean zB = cv2_b.b();
        Object obj = cv2_b.a;
        return zB ? p(iz4Var, obj, cv2_b.b, cv2_b.c, j, cv2_b.d, false) : q(iz4Var, obj, j2, j, cv2_b.d, false);
    }

    public final wu2 p(iz4 iz4Var, Object obj, int i, int i2, long j, long j2, boolean z) {
        cv2$b cv2_b = new cv2$b(obj, i, i2, j2);
        long jB = iz4Var.h(cv2_b.a, this.a).b(cv2_b.b, cv2_b.c);
        long jG = i2 == this.a.l(i) ? this.a.g() : 0L;
        boolean zS = this.a.s(cv2_b.b);
        if (jB != -9223372036854775807L && jG >= jB) {
            jG = Math.max(0L, jB - 1);
        }
        return new wu2(cv2_b, jG, j, -9223372036854775807L, jB, z, zS, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    public final wu2 q(iz4 iz4Var, Object obj, long j, long j2, long j3, boolean z) {
        boolean z2;
        long j4;
        long jF;
        long j5;
        long jMax;
        iz4Var.h(obj, this.a);
        int iD = this.a.d(j);
        iz4$b iz4_b = this.a;
        int i = 1;
        if (iD == -1) {
            if (iz4_b.c() > 0) {
                iz4$b iz4_b2 = this.a;
                if (iz4_b2.s(iz4_b2.p())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        } else if (iz4_b.s(iD)) {
            long jF2 = this.a.f(iD);
            iz4$b iz4_b3 = this.a;
            if (jF2 == iz4_b3.d && iz4_b3.q(iD)) {
                z2 = true;
                iD = -1;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        cv2$b cv2_b = new cv2$b(obj, j3, iD);
        boolean zC = C(cv2_b);
        boolean zE = E(iz4Var, cv2_b);
        boolean zD = D(iz4Var, cv2_b, zC);
        boolean z3 = (iD == -1 || !this.a.s(iD) || this.a.r(iD)) ? false : true;
        boolean z4 = iD != -1 && this.a.r(iD) && this.a.s(iD);
        if (iD == -1 || z4) {
            if (z2) {
                jF = this.a.d;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) {
                j5 = this.a.d;
            } else {
                j5 = j4;
            }
            if (j5 != -9223372036854775807L || j < j5) {
                jMax = j;
            } else {
                if (!zD && z2) {
                    i = 0;
                }
                jMax = Math.max(0L, j5 - ((long) i));
            }
            return new wu2(cv2_b, jMax, j2, j4, j5, z, z3, zC, zE, zD);
        }
        jF = this.a.f(iD);
        j4 = jF;
        if (j4 != -9223372036854775807L) {
            j5 = this.a.d;
        } else {
            j5 = this.a.d;
        }
        if (j5 != -9223372036854775807L) {
            jMax = j;
        } else {
            jMax = j;
        }
        return new wu2(cv2_b, jMax, j2, j4, j5, z, z3, zC, zE, zD);
    }

    public final wu2 r(iz4 iz4Var, Object obj, long j, long j2) {
        cv2$b cv2_bP = P(iz4Var, obj, j, j2, this.b, this.a);
        boolean zB = cv2_bP.b();
        Object obj2 = cv2_bP.a;
        return zB ? p(iz4Var, obj2, cv2_bP.b, cv2_bP.c, j, cv2_bP.d, false) : q(iz4Var, obj2, j, -9223372036854775807L, cv2_bP.d, false);
    }

    public final long s(iz4 iz4Var, Object obj, int i) {
        iz4Var.h(obj, this.a);
        long jF = this.a.f(i);
        iz4$b iz4_b = this.a;
        return jF == Long.MIN_VALUE ? iz4_b.d : jF + iz4_b.i(i);
    }

    public wu2 t(long j, xt3 xt3Var) {
        l lVar = this.m;
        return lVar == null ? j(xt3Var) : l(xt3Var.a, lVar, j);
    }

    public l u() {
        return this.j;
    }

    public l v(vu2 vu2Var) {
        for (int i = 0; i < this.r.size(); i++) {
            l lVar = (l) this.r.get(i);
            if (lVar.a == vu2Var) {
                return lVar;
            }
        }
        return null;
    }

    public l w() {
        return this.n;
    }

    public l x() {
        return this.l;
    }

    public l y() {
        return this.k;
    }

    public wu2 z(iz4 iz4Var, wu2 wu2Var) {
        long jK;
        boolean zS;
        int i;
        cv2$b cv2_b = wu2Var.a;
        boolean zC = C(cv2_b);
        boolean zE = E(iz4Var, cv2_b);
        boolean zD = D(iz4Var, cv2_b, zC);
        iz4Var.h(wu2Var.a.a, this.a);
        long jF = (cv2_b.b() || (i = cv2_b.e) == -1) ? -9223372036854775807L : this.a.f(i);
        if (cv2_b.b()) {
            jK = this.a.b(cv2_b.b, cv2_b.c);
        } else {
            jK = (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.a.k() : jF;
        }
        if (cv2_b.b()) {
            zS = this.a.s(cv2_b.b);
        } else {
            int i2 = cv2_b.e;
            zS = i2 != -1 && this.a.s(i2);
        }
        return new wu2(cv2_b, wu2Var.b, wu2Var.c, jF, jK, wu2Var.f, zS, zC, zE, zD);
    }
}
