package defpackage;

import androidx.media3.exoplayer.e;
import androidx.media3.exoplayer.l;
import androidx.media3.exoplayer.p;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l54 {
    public final p a;
    public final int b;
    public final p c;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;

    public l54(p pVar, p pVar2, int i) {
        this.a = pVar;
        this.b = i;
        this.c = pVar2;
    }

    public static zr1[] i(xc1 xc1Var) {
        int length = xc1Var != null ? xc1Var.length() : 0;
        zr1[] zr1VarArr = new zr1[length];
        for (int i = 0; i < length; i++) {
            zr1VarArr[i] = ((xc1) fw3.n(xc1Var)).a(i);
        }
        return zr1VarArr;
    }

    public static boolean z(p pVar) {
        return pVar.getState() != 0;
    }

    public final boolean A() {
        return this.d == 3;
    }

    public void B(kb4 kb4Var, e eVar, long j, boolean z) {
        C(this.a, kb4Var, eVar, j, z);
        p pVar = this.c;
        if (pVar != null) {
            C(pVar, kb4Var, eVar, j, z);
        }
    }

    public final void C(p pVar, kb4 kb4Var, e eVar, long j, boolean z) {
        if (z(pVar)) {
            if (kb4Var != pVar.O()) {
                d(pVar, eVar);
            } else if (z) {
                pVar.H(j, true);
            }
        }
    }

    public void D() {
        int i = this.d;
        if (i == 3 || i == 4) {
            a0(i == 4);
            this.d = this.d != 4 ? 1 : 0;
        } else if (i == 2) {
            this.d = 0;
        }
    }

    public final void E(boolean z) {
        if (z) {
            if (this.e) {
                this.a.reset();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ((p) fw3.n(this.c)).reset();
            this.f = false;
        }
    }

    public void F(n25 n25Var, n25 n25Var2, long j) {
        int i;
        boolean zC = n25Var.c(this.b);
        boolean zC2 = n25Var2.c(this.b);
        p pVar = (this.c == null || (i = this.d) == 3 || (i == 0 && z(this.a))) ? this.a : (p) fw3.n(this.c);
        if (!zC || pVar.z()) {
            return;
        }
        boolean z = m() == -2;
        k54[] k54VarArr = n25Var.b;
        int i2 = this.b;
        k54 k54Var = k54VarArr[i2];
        k54 k54Var2 = n25Var2.b[i2];
        if (!zC2 || !Objects.equals(k54Var2, k54Var) || z || u()) {
            P(pVar, j);
        }
    }

    public void G(l lVar) {
        ((p) fw3.n(l(lVar))).w();
    }

    public void H() {
        this.a.release();
        this.e = false;
        p pVar = this.c;
        if (pVar != null) {
            pVar.release();
            this.f = false;
        }
    }

    public void I(long j, long j2) {
        if (z(this.a)) {
            this.a.g(j, j2);
        }
        p pVar = this.c;
        if (pVar == null || !z(pVar)) {
            return;
        }
        this.c.g(j, j2);
    }

    public int J(l lVar, n25 n25Var, e eVar) {
        int iK = K(this.a, lVar, n25Var, eVar);
        return iK == 1 ? K(this.c, lVar, n25Var, eVar) : iK;
    }

    public final int K(p pVar, l lVar, n25 n25Var, e eVar) {
        if (pVar == null || !z(pVar) || ((pVar == this.a && w()) || (pVar == this.c && A()))) {
            return 1;
        }
        kb4 kb4VarO = pVar.O();
        kb4[] kb4VarArr = lVar.c;
        int i = this.b;
        boolean z = kb4VarO != kb4VarArr[i];
        boolean zC = n25Var.c(i);
        if (zC && !z) {
            return 1;
        }
        if (!pVar.z()) {
            pVar.F(i(n25Var.c[this.b]), (kb4) fw3.n(lVar.c[this.b]), lVar.n(), lVar.m(), lVar.h.a);
            return 3;
        }
        if (!pVar.d()) {
            return 0;
        }
        d(pVar, eVar);
        if (!zC || u()) {
            E(pVar == this.a);
        }
        return 1;
    }

    public void L() {
        if (!z(this.a)) {
            E(true);
        }
        p pVar = this.c;
        if (pVar == null || z(pVar)) {
            return;
        }
        E(false);
    }

    public void M(l lVar, long j, boolean z) {
        p pVarL = l(lVar);
        if (pVarL != null) {
            pVarL.H(j, z);
        }
    }

    public void N(long j) {
        int i;
        if (z(this.a) && (i = this.d) != 4 && i != 2) {
            P(this.a, j);
        }
        p pVar = this.c;
        if (pVar == null || !z(pVar) || this.d == 3) {
            return;
        }
        P(this.c, j);
    }

    public void O(l lVar, long j) {
        P((p) fw3.n(l(lVar)), j);
    }

    public final void P(p pVar, long j) {
        pVar.o();
        if (pVar instanceof px4) {
            ((px4) pVar).J0(j);
        }
    }

    public void Q(float f, float f2) {
        this.a.L(f, f2);
        p pVar = this.c;
        if (pVar != null) {
            pVar.L(f, f2);
        }
    }

    public void R(ud4 ud4Var) {
        this.a.v(18, ud4Var);
        p pVar = this.c;
        if (pVar != null) {
            pVar.v(18, ud4Var);
        }
    }

    public void S(iz4 iz4Var) {
        this.a.B(iz4Var);
        p pVar = this.c;
        if (pVar != null) {
            pVar.B(iz4Var);
        }
    }

    public void T(l95 l95Var) {
        if (m() == 2 || m() == 4) {
            this.a.v(7, l95Var);
            p pVar = this.c;
            if (pVar != null) {
                pVar.v(7, l95Var);
            }
        }
    }

    public void U(Object obj) {
        if (m() != 2) {
            return;
        }
        int i = this.d;
        if (i == 4 || i == 1) {
            ((p) fw3.n(this.c)).v(1, obj);
        } else {
            this.a.v(1, obj);
        }
    }

    public void V(float f) {
        if (m() != 1) {
            return;
        }
        this.a.v(2, Float.valueOf(f));
        p pVar = this.c;
        if (pVar != null) {
            pVar.v(2, Float.valueOf(f));
        }
    }

    public void W() {
        if (this.a.getState() == 1 && this.d != 4) {
            this.a.start();
            return;
        }
        p pVar = this.c;
        if (pVar == null || pVar.getState() != 1 || this.d == 3) {
            return;
        }
        this.c.start();
    }

    public void X() {
        int i;
        fw3.s(!u());
        if (z(this.a)) {
            i = 3;
        } else {
            p pVar = this.c;
            i = (pVar == null || !z(pVar)) ? 2 : 4;
        }
        this.d = i;
    }

    public void Y() {
        if (z(this.a)) {
            g(this.a);
        }
        p pVar = this.c;
        if (pVar == null || !z(pVar)) {
            return;
        }
        g(this.c);
    }

    public boolean Z(l lVar, long j) {
        p pVarL = l(lVar);
        return pVarL != null && pVarL.A(j);
    }

    public boolean a(l lVar) {
        p pVarL = l(lVar);
        return pVarL == null || pVarL.j() || pVarL.isReady() || pVarL.d();
    }

    public final void a0(boolean z) {
        if (z) {
            ((p) fw3.n(this.c)).v(17, this.a);
        } else {
            this.a.v(17, fw3.n(this.c));
        }
    }

    public void b(e eVar) {
        d(this.a, eVar);
        p pVar = this.c;
        if (pVar != null) {
            boolean z = z(pVar) && this.d != 3;
            d(this.c, eVar);
            E(false);
            if (z) {
                a0(true);
            }
        }
        this.d = 0;
    }

    public void c(e eVar) {
        if (u()) {
            int i = this.d;
            boolean z = i == 4 || i == 2;
            int i2 = i != 4 ? 0 : 1;
            d(z ? this.a : (p) fw3.n(this.c), eVar);
            E(z);
            this.d = i2;
        }
    }

    public final void d(p pVar, e eVar) {
        fw3.s(this.a == pVar || this.c == pVar);
        if (z(pVar)) {
            eVar.a(pVar);
            g(pVar);
            pVar.e();
        }
    }

    public void e(k54 k54Var, xc1 xc1Var, kb4 kb4Var, long j, boolean z, boolean z2, long j2, long j3, cv2$b cv2_b, e eVar) {
        zr1[] zr1VarArrI = i(xc1Var);
        int i = this.d;
        if (i == 0 || i == 2 || i == 4) {
            this.e = true;
            this.a.l(k54Var, zr1VarArrI, kb4Var, j, z, z2, j2, j3, cv2_b);
            eVar.d(this.a);
        } else {
            this.f = true;
            ((p) fw3.n(this.c)).l(k54Var, zr1VarArrI, kb4Var, j, z, z2, j2, j3, cv2_b);
            eVar.d(this.c);
        }
    }

    public void f() {
        if (z(this.a)) {
            this.a.n();
            return;
        }
        p pVar = this.c;
        if (pVar == null || !z(pVar)) {
            return;
        }
        this.c.n();
    }

    public final void g(p pVar) {
        if (pVar.getState() == 2) {
            pVar.stop();
        }
    }

    public int h() {
        boolean z = z(this.a);
        p pVar = this.c;
        return (z ? 1 : 0) + ((pVar == null || !z(pVar)) ? 0 : 1);
    }

    public long j(long j, long j2) {
        long jE = z(this.a) ? this.a.E(j, j2) : Long.MAX_VALUE;
        p pVar = this.c;
        return (pVar == null || !z(pVar)) ? jE : Math.min(jE, this.c.E(j, j2));
    }

    public long k(l lVar) {
        p pVarL = l(lVar);
        Objects.requireNonNull(pVarL);
        return pVarL.P();
    }

    public final p l(l lVar) {
        if (lVar != null && lVar.c[this.b] != null) {
            if (this.a.O() == lVar.c[this.b]) {
                return this.a;
            }
            p pVar = this.c;
            if (pVar != null && pVar.O() == lVar.c[this.b]) {
                return this.c;
            }
        }
        return null;
    }

    public int m() {
        return this.a.f();
    }

    public void n(int i, Object obj, l lVar) {
        ((p) fw3.n(l(lVar))).v(i, obj);
    }

    public boolean o(l lVar) {
        return p(lVar, this.a) && p(lVar, this.c);
    }

    public final boolean p(l lVar, p pVar) {
        if (pVar == null) {
            return true;
        }
        kb4 kb4Var = lVar.c[this.b];
        if (pVar.O() == null || (pVar.O() == kb4Var && (kb4Var == null || pVar.j() || q(pVar, lVar)))) {
            return true;
        }
        l lVarK = lVar.k();
        return lVarK != null && lVarK.c[this.b] == pVar.O();
    }

    public final boolean q(p pVar, l lVar) {
        l lVarK = lVar.k();
        if (lVar.h.g && lVarK != null && lVarK.f) {
            return (pVar instanceof px4) || (pVar instanceof jy2) || pVar.P() >= lVarK.n();
        }
        return false;
    }

    public boolean r(l lVar) {
        return ((p) fw3.n(l(lVar))).j();
    }

    public boolean s() {
        return this.c != null;
    }

    public boolean t() {
        boolean zD = z(this.a) ? this.a.d() : true;
        p pVar = this.c;
        return (pVar == null || !z(pVar)) ? zD : this.c.d() & zD;
    }

    public boolean u() {
        return w() || A();
    }

    public boolean v(l lVar) {
        return (w() && l(lVar) == this.a) || (A() && l(lVar) == this.c);
    }

    public final boolean w() {
        int i = this.d;
        return i == 2 || i == 4;
    }

    public boolean x(l lVar) {
        return l(lVar) != null;
    }

    public boolean y() {
        int i = this.d;
        return (i == 0 || i == 2 || i == 4) ? z(this.a) : z((p) fw3.n(this.c));
    }
}
