package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jn4 extends c75 {
    public at4 A;
    public at4 B;
    public mf4$b C;
    public mf4$b D;
    public mf4$c E;
    public final ln4 r;
    public final wc5 s;
    public final uh0 t;
    public final uh0 u;
    public lt4 v;
    public lt4 w;
    public d51 x;
    public at4 y;
    public at4 z;

    public jn4(b50 b50Var, b50 b50Var2, uh0 uh0Var, uh0 uh0Var2, Set set, k75 k75Var) {
        super(q0(set));
        this.r = q0(set);
        this.t = uh0Var;
        this.u = uh0Var2;
        this.s = new wc5(b50Var, b50Var2, set, k75Var, new hn4(this));
        x0(set);
    }

    public static /* synthetic */ void e0(jn4 jn4Var, String str, String str2, j75 j75Var, nn4 nn4Var, nn4 nn4Var2, mf4 mf4Var, mf4$g mf4_g) {
        if (jn4Var.i() == null) {
            return;
        }
        jn4Var.h0();
        jn4Var.b0(jn4Var.i0(str, str2, j75Var, nn4Var, nn4Var2));
        jn4Var.L();
        jn4Var.s.N();
    }

    public static /* synthetic */ yl2 f0(jn4 jn4Var, int i, int i2) {
        lt4 lt4Var = jn4Var.w;
        return lt4Var != null ? lt4Var.e().b(i, i2) : vw1.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void h0() {
        mf4$c mf4_c = this.E;
        if (mf4_c != null) {
            mf4_c.b();
            this.E = null;
        }
        at4 at4Var = this.y;
        if (at4Var != null) {
            at4Var.i();
            this.y = null;
        }
        at4 at4Var2 = this.z;
        if (at4Var2 != null) {
            at4Var2.i();
            this.z = null;
        }
        at4 at4Var3 = this.A;
        if (at4Var3 != null) {
            at4Var3.i();
            this.A = null;
        }
        at4 at4Var4 = this.B;
        if (at4Var4 != null) {
            at4Var4.i();
            this.B = null;
        }
        lt4 lt4Var = this.w;
        if (lt4Var != null) {
            lt4Var.f();
            this.w = null;
        }
        d51 d51Var = this.x;
        if (d51Var != null) {
            d51Var.d();
            this.x = null;
        }
        lt4 lt4Var2 = this.v;
        if (lt4Var2 != null) {
            lt4Var2.f();
            this.v = null;
        }
    }

    public static List m0(c75 c75Var) {
        ArrayList arrayList = new ArrayList();
        if (!u0(c75Var)) {
            arrayList.add(c75Var.l().S());
            return arrayList;
        }
        Iterator it = ((jn4) c75Var).o0().iterator();
        while (it.hasNext()) {
            arrayList.add(((c75) it.next()).l().S());
        }
        return arrayList;
    }

    public static int n0(c75 c75Var) {
        return c75Var.l().M().p();
    }

    private Rect p0(Size size) {
        return E() != null ? E() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    public static ln4 q0(Set set) {
        d33 d33VarA = new kn4().a();
        d33VarA.I(w62.j, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (c75Var.l().e(j75.J)) {
                arrayList.add(c75Var.l().S());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        d33VarA.I(ln4.P, arrayList);
        d33VarA.I(y62.p, 2);
        d33VarA.I(j75.N, rn4.PREVIEW_VIDEO_STILL);
        return new ln4(ln3.g0(d33VarA));
    }

    public static boolean u0(c75 c75Var) {
        return c75Var instanceof jn4;
    }

    @Override // defpackage.c75
    public Set A(w40 w40Var) {
        Set setO0 = o0();
        HashSet hashSet = null;
        if (setO0.isEmpty()) {
            return null;
        }
        Iterator it = setO0.iterator();
        while (it.hasNext()) {
            Set setA = ((c75) it.next()).A(w40Var);
            if (setA != null) {
                if (hashSet == null) {
                    hashSet = new HashSet(setA);
                } else {
                    hashSet.retainAll(setA);
                }
            }
        }
        return hashSet;
    }

    @Override // defpackage.c75
    public Set B() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.c75
    public j75$b D(bi0 bi0Var) {
        return new kn4(g33.i0(bi0Var));
    }

    @Override // defpackage.c75
    public void N() {
        super.N();
        this.s.s();
    }

    @Override // defpackage.c75
    public void O() {
        super.O();
        this.s.K();
    }

    @Override // defpackage.c75
    public j75 P(w40 w40Var, j75$b j75_b) {
        this.s.J(j75_b.a());
        return j75_b.b();
    }

    @Override // defpackage.c75
    public void Q() {
        super.Q();
        this.s.L();
    }

    @Override // defpackage.c75
    public void R() {
        super.R();
        this.s.M();
    }

    @Override // defpackage.c75
    public nn4 S(bi0 bi0Var) {
        this.C.g(bi0Var);
        b0(c62.a(this.C.p()));
        return g().i().d(bi0Var).a();
    }

    @Override // defpackage.c75
    public nn4 T(nn4 nn4Var, nn4 nn4Var2) {
        wn2.a("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + nn4Var + ", secondaryStreamSpec " + nn4Var2);
        b0(i0(k(), w(), l(), nn4Var, nn4Var2));
        J();
        return nn4Var;
    }

    @Override // defpackage.c75
    public void U() {
        super.U();
        h0();
        this.s.S();
    }

    public final void g0(mf4$b mf4_b, String str, String str2, j75 j75Var, nn4 nn4Var, nn4 nn4Var2) {
        mf4$c mf4_c = this.E;
        if (mf4_c != null) {
            mf4_c.b();
        }
        mf4$c mf4_c2 = new mf4$c(new in4(this, str, str2, j75Var, nn4Var, nn4Var2));
        this.E = mf4_c2;
        mf4_b.s(mf4_c2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List i0(String str, String str2, j75 j75Var, nn4 nn4Var, nn4 nn4Var2) {
        boolean z;
        wy4.b();
        if (nn4Var2 != null) {
            j0(str, str2, j75Var, nn4Var, nn4Var2);
            k0(str, str2, j75Var, nn4Var, nn4Var2);
            this.x = r0(i(), v(), nn4Var, this.t, this.u);
            z = E() != null;
            Map mapD = this.s.D(this.A, this.B, C(), z);
            d51$c d51_cG = this.x.g(d51$b.d(this.A, this.B, new ArrayList(mapD.values())));
            HashMap map = new HashMap();
            for (Map$Entry map$Entry : mapD.entrySet()) {
                map.put((c75) map$Entry.getKey(), (at4) d51_cG.get(map$Entry.getValue()));
            }
            this.s.Q(map, this.s.G(this.A, z));
            return gn4.a(this.C.p(), this.D.p());
        }
        j0(str, str2, j75Var, nn4Var, null);
        b50 b50VarI = i();
        Objects.requireNonNull(b50VarI);
        this.w = t0(b50VarI, nn4Var);
        z = E() != null;
        Map mapC = this.s.C(this.A, C(), z);
        lt4$c lt4_cJ = this.w.j(lt4$b.c(this.A, new ArrayList(mapC.values())));
        HashMap map2 = new HashMap();
        for (Map$Entry map$Entry2 : mapC.entrySet()) {
            map2.put((c75) map$Entry2.getKey(), (at4) lt4_cJ.get(map$Entry2.getValue()));
        }
        this.s.Q(map2, this.s.G(this.A, z));
        return c62.a(this.C.p());
    }

    public final void j0(String str, String str2, j75 j75Var, nn4 nn4Var, nn4 nn4Var2) {
        Matrix matrixY = y();
        b50 b50VarI = i();
        Objects.requireNonNull(b50VarI);
        boolean zP = b50VarI.p();
        Rect rectP0 = p0(nn4Var.f());
        Objects.requireNonNull(rectP0);
        b50 b50VarI2 = i();
        Objects.requireNonNull(b50VarI2);
        int iT = t(b50VarI2);
        b50 b50VarI3 = i();
        Objects.requireNonNull(b50VarI3);
        at4 at4Var = new at4(3, 34, nn4Var, matrixY, zP, rectP0, iT, -1, H(b50VarI3));
        this.y = at4Var;
        b50 b50VarI4 = i();
        Objects.requireNonNull(b50VarI4);
        this.A = s0(at4Var, b50VarI4);
        mf4$b mf4_bL0 = l0(this.y, j75Var, nn4Var);
        this.C = mf4_bL0;
        g0(mf4_bL0, str, str2, j75Var, nn4Var, nn4Var2);
    }

    public final void k0(String str, String str2, j75 j75Var, nn4 nn4Var, nn4 nn4Var2) {
        Matrix matrixY = y();
        b50 b50VarV = v();
        Objects.requireNonNull(b50VarV);
        boolean zP = b50VarV.p();
        Rect rectP0 = p0(nn4Var2.f());
        Objects.requireNonNull(rectP0);
        b50 b50VarV2 = v();
        Objects.requireNonNull(b50VarV2);
        int iT = t(b50VarV2);
        b50 b50VarV3 = v();
        Objects.requireNonNull(b50VarV3);
        at4 at4Var = new at4(3, 34, nn4Var2, matrixY, zP, rectP0, iT, -1, H(b50VarV3));
        this.z = at4Var;
        b50 b50VarV4 = v();
        Objects.requireNonNull(b50VarV4);
        this.B = s0(at4Var, b50VarV4);
        mf4$b mf4_bL0 = l0(this.z, j75Var, nn4Var2);
        this.D = mf4_bL0;
        g0(mf4_bL0, str, str2, j75Var, nn4Var, nn4Var2);
    }

    public final mf4$b l0(at4 at4Var, j75 j75Var, nn4 nn4Var) {
        mf4$b mf4_bQ = mf4$b.q(j75Var, nn4Var.f());
        w0(mf4_bQ);
        v0(nn4Var.f(), mf4_bQ);
        mf4_bQ.n(at4Var.o(), nn4Var.b(), null, -1);
        mf4_bQ.j(this.s.F());
        if (nn4Var.d() != null) {
            mf4_bQ.g(nn4Var.d());
        }
        mf4_bQ.y(nn4Var.g());
        b(mf4_bQ, nn4Var);
        return mf4_bQ;
    }

    @Override // defpackage.c75
    public j75 m(boolean z, k75 k75Var) {
        bi0 bi0VarA = k75Var.a(this.r.S(), 1);
        if (z) {
            bi0VarA = bi0.Q(bi0VarA, this.r.m());
        }
        if (bi0VarA == null) {
            return null;
        }
        return D(bi0VarA).b();
    }

    public Set o0() {
        return this.s.B();
    }

    public final d51 r0(b50 b50Var, b50 b50Var2, nn4 nn4Var, uh0 uh0Var, uh0 uh0Var2) {
        return new d51(b50Var, b50Var2, a51$a.a(nn4Var.b(), uh0Var, uh0Var2));
    }

    public final at4 s0(at4 at4Var, b50 b50Var) {
        n();
        return at4Var;
    }

    public final lt4 t0(b50 b50Var, nn4 nn4Var) {
        n();
        return new lt4(b50Var, uv0$a.a(nn4Var.b()));
    }

    public final void v0(Size size, mf4$b mf4_b) {
        Iterator it = o0().iterator();
        while (it.hasNext()) {
            mf4 mf4VarP = mf4$b.q(((c75) it.next()).l(), size).p();
            mf4_b.c(mf4VarP.j());
            mf4_b.a(mf4VarP.n());
            mf4_b.d(mf4VarP.l());
            mf4_b.b(mf4VarP.c());
            mf4_b.g(mf4VarP.g());
        }
    }

    public final void w0(mf4$b mf4_b) {
        Iterator it = o0().iterator();
        int iF = -1;
        while (it.hasNext()) {
            iF = mf4.f(iF, n0((c75) it.next()));
        }
        if (iF != -1) {
            mf4_b.z(iF);
        }
    }

    public void x0(Set set) {
        X(((c75) set.iterator().next()).o());
    }
}
