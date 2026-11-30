package defpackage;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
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
public class wc5 implements c75$c {
    public final Set a;
    public final k75 e;
    public final b50 f;
    public final b50 g;
    public final Set i;
    public final Map j;
    public final q64 k;
    public q64 l;
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final Map d = new HashMap();
    public final u20 h = u();

    public wc5(b50 b50Var, b50 b50Var2, Set set, k75 k75Var, jn4$a jn4_a) {
        this.f = b50Var;
        this.g = b50Var2;
        this.e = k75Var;
        this.a = set;
        Map mapR = R(b50Var, set, k75Var);
        this.j = mapR;
        HashSet hashSet = new HashSet(mapR.values());
        this.i = hashSet;
        this.k = new q64(b50Var, hashSet);
        if (b50Var2 != null) {
            this.l = new q64(b50Var2, hashSet);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            this.d.put(c75Var, Boolean.FALSE);
            this.c.put(c75Var, new vc5(b50Var, this, jn4_a));
        }
    }

    public static int A(c75 c75Var) {
        if (c75Var instanceof ww3) {
            return 1;
        }
        return c75Var instanceof i62 ? 4 : 2;
    }

    public static int E(Set set) {
        Iterator it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((j75) it.next()).y(0));
        }
        return iMax;
    }

    public static Range O(Set set) {
        Range rangeIntersect = nn4.a;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Range rangeW = ((j75) it.next()).w(rangeIntersect);
            Objects.requireNonNull(rangeW);
            if (nn4.a.equals(rangeIntersect)) {
                rangeIntersect = rangeW;
            } else {
                try {
                    rangeIntersect = rangeIntersect.intersect(rangeW);
                } catch (IllegalArgumentException unused) {
                    wn2.a("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeIntersect + " <<>> " + rangeW);
                    return rangeIntersect.extend(rangeW);
                }
            }
        }
        return rangeIntersect;
    }

    public static void P(f30 f30Var, mf4 mf4Var, int i) {
        Iterator it = mf4Var.j().iterator();
        while (it.hasNext()) {
            ((u20) it.next()).b(i, new xc5(mf4Var.k().j(), f30Var));
        }
    }

    public static Map R(b50 b50Var, Set set, k75 k75Var) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            map.put(c75Var, c75Var.I(b50Var.l(), null, c75Var.m(true, k75Var)));
        }
        return map;
    }

    public static void v(at4 at4Var, zw0 zw0Var, mf4 mf4Var) {
        at4Var.u();
        try {
            at4Var.x(zw0Var);
        } catch (zw0$a unused) {
            if (mf4Var.d() != null) {
                mf4Var.d().a(mf4Var, mf4$g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    public static int w(c75 c75Var) {
        return c75Var instanceof i62 ? 256 : 34;
    }

    public static nn4 y(c75 c75Var, nn4 nn4Var, Map map) {
        nn4$a nn4_aI = nn4Var.i();
        Size size = (Size) map.get(c75Var);
        if (size != null) {
            nn4_aI.e(size);
        }
        return nn4_aI.a();
    }

    public static zw0 z(c75 c75Var) {
        List listO = c75Var instanceof i62 ? c75Var.z().o() : c75Var.z().k().i();
        hw3.i(listO.size() <= 1);
        if (listO.size() == 1) {
            return (zw0) listO.get(0);
        }
        return null;
    }

    public Set B() {
        return this.a;
    }

    public Map C(at4 at4Var, int i, boolean z) {
        HashMap map = new HashMap();
        for (c75 c75Var : this.a) {
            wc5 wc5Var = this;
            map.put(c75Var, wc5Var.t(c75Var, this.k, this.f, at4Var, i, z));
            this = wc5Var;
        }
        return map;
    }

    public Map D(at4 at4Var, at4 at4Var2, int i, boolean z) {
        HashMap map = new HashMap();
        for (c75 c75Var : this.a) {
            wc5 wc5Var = this;
            int i2 = i;
            eo3 eo3VarT = wc5Var.t(c75Var, this.k, this.f, at4Var, i2, z);
            q64 q64Var = wc5Var.l;
            Objects.requireNonNull(q64Var);
            b50 b50Var = wc5Var.g;
            Objects.requireNonNull(b50Var);
            at4 at4Var3 = at4Var2;
            map.put(c75Var, p41.c(eo3VarT, wc5Var.t(c75Var, q64Var, b50Var, at4Var3, i2, z)));
            this = wc5Var;
            at4Var2 = at4Var3;
            i = i2;
        }
        return map;
    }

    public u20 F() {
        return this.h;
    }

    public Map G(at4 at4Var, boolean z) {
        HashMap map = new HashMap();
        for (c75 c75Var : this.a) {
            q64 q64Var = this.k;
            j75 j75Var = (j75) this.j.get(c75Var);
            Objects.requireNonNull(j75Var);
            qw3 qw3VarQ = q64Var.q(j75Var, at4Var.n(), t25.g(at4Var.q()), z);
            map.put(c75Var, qw3VarQ.c());
            wn2.a("VirtualCameraAdapter", "Selected child size: " + qw3VarQ.c() + ", useCase: " + c75Var);
        }
        return map;
    }

    public final at4 H(c75 c75Var) {
        at4 at4Var = (at4) this.b.get(c75Var);
        Objects.requireNonNull(at4Var);
        return at4Var;
    }

    public final boolean I(c75 c75Var) {
        Boolean bool = (Boolean) this.d.get(c75Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public void J(d33 d33Var) {
        d33Var.I(y62.v, this.k.o(d33Var));
        d33Var.I(j75.D, Integer.valueOf(E(this.i)));
        l51 l51VarD = p51.d(this.i);
        if (l51VarD == null) {
            xm5.a("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return;
        }
        d33Var.I(w62.l, l51VarD);
        d33Var.I(j75.F, O(this.i));
        for (c75 c75Var : this.a) {
            if (c75Var.l().v() != 0) {
                d33Var.I(j75.L, Integer.valueOf(c75Var.l().v()));
            }
            if (c75Var.l().B() != 0) {
                d33Var.I(j75.K, Integer.valueOf(c75Var.l().B()));
            }
        }
    }

    public void K() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c75) it.next()).O();
        }
    }

    public void L() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c75) it.next()).Q();
        }
    }

    public void M() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c75) it.next()).R();
        }
    }

    public void N() {
        wy4.b();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            e((c75) it.next());
        }
    }

    public void Q(Map map, Map map2) {
        this.b.clear();
        this.b.putAll(map);
        for (Map$Entry map$Entry : this.b.entrySet()) {
            c75 c75Var = (c75) map$Entry.getKey();
            at4 at4Var = (at4) map$Entry.getValue();
            c75Var.Z(at4Var.n());
            c75Var.Y(at4Var.q());
            c75Var.c0(y(c75Var, at4Var.r(), map2), null);
            c75Var.M();
        }
    }

    public void S() {
        for (c75 c75Var : this.a) {
            vc5 vc5Var = (vc5) this.c.get(c75Var);
            Objects.requireNonNull(vc5Var);
            c75Var.a0(vc5Var);
        }
    }

    @Override // defpackage.c75$c
    public void e(c75 c75Var) {
        zw0 zw0VarZ;
        wy4.b();
        at4 at4VarH = H(c75Var);
        if (I(c75Var) && (zw0VarZ = z(c75Var)) != null) {
            v(at4VarH, zw0VarZ, c75Var.z());
        }
    }

    @Override // defpackage.c75$c
    public void f(c75 c75Var) {
        wy4.b();
        if (I(c75Var)) {
            return;
        }
        this.d.put(c75Var, Boolean.TRUE);
        zw0 zw0VarZ = z(c75Var);
        if (zw0VarZ != null) {
            v(H(c75Var), zw0VarZ, c75Var.z());
        }
    }

    @Override // defpackage.c75$c
    public void n(c75 c75Var) {
        wy4.b();
        if (I(c75Var)) {
            at4 at4VarH = H(c75Var);
            zw0 zw0VarZ = z(c75Var);
            if (zw0VarZ != null) {
                v(at4VarH, zw0VarZ, c75Var.z());
            } else {
                at4VarH.m();
            }
        }
    }

    @Override // defpackage.c75$c
    public void r(c75 c75Var) {
        wy4.b();
        if (I(c75Var)) {
            this.d.put(c75Var, Boolean.FALSE);
            H(c75Var).m();
        }
    }

    public void s() {
        for (c75 c75Var : this.a) {
            vc5 vc5Var = (vc5) this.c.get(c75Var);
            Objects.requireNonNull(vc5Var);
            c75Var.d(vc5Var, null, null, c75Var.m(true, this.e));
        }
    }

    public final eo3 t(c75 c75Var, q64 q64Var, b50 b50Var, at4 at4Var, int i, boolean z) {
        int iU = b50Var.b().u(i);
        boolean zL = t25.l(at4Var.q());
        j75 j75Var = (j75) this.j.get(c75Var);
        Objects.requireNonNull(j75Var);
        qw3 qw3VarQ = q64Var.q(j75Var, at4Var.n(), t25.g(at4Var.q()), z);
        Rect rectB = qw3VarQ.b();
        Size sizeA = qw3VarQ.a();
        int iX = x(c75Var, this.f);
        vc5 vc5Var = (vc5) this.c.get(c75Var);
        Objects.requireNonNull(vc5Var);
        vc5Var.s(iX);
        int iU2 = t25.u((at4Var.p() + iX) - iU);
        return eo3.h(A(c75Var), w(c75Var), rectB, t25.o(sizeA, iU2), iU2, c75Var.H(b50Var) ^ zL);
    }

    public u20 u() {
        return new wc5$a(this);
    }

    public final int x(c75 c75Var, b50 b50Var) {
        return b50Var.b().u(((y62) c75Var.l()).E(0));
    }
}
