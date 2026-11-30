package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.amap.api.services.core.AMapException;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$e extends k25 {
    public static final jw0$e O0;
    public static final jw0$e P0;
    public static final String Q0;
    public static final String R0;
    public static final String S0;
    public static final String T0;
    public static final String U0;
    public static final String V0;
    public static final String W0;
    public static final String X0;
    public static final String Y0;
    public static final String Z0;
    public static final String a1;
    public static final String b1;
    public static final String c1;
    public static final String d1;
    public static final String e1;
    public static final String f1;
    public static final String g1;
    public static final String h1;
    public static final String i1;
    public final boolean A0;
    public final boolean B0;
    public final boolean C0;
    public final boolean D0;
    public final boolean E0;
    public final boolean F0;
    public final boolean G0;
    public final boolean H0;
    public final boolean I0;
    public final boolean J0;
    public final boolean K0;
    public final boolean L0;
    public final SparseArray M0;
    public final SparseBooleanArray N0;
    public final boolean x0;
    public final boolean y0;
    public final boolean z0;

    static {
        jw0$e jw0_eM0 = new jw0$e$a().m0();
        O0 = jw0_eM0;
        P0 = jw0_eM0;
        Q0 = f85.A0(1000);
        R0 = f85.A0(1001);
        S0 = f85.A0(1002);
        T0 = f85.A0(1003);
        U0 = f85.A0(1004);
        V0 = f85.A0(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
        W0 = f85.A0(AMapException.CODE_AMAP_INVALID_USER_IP);
        X0 = f85.A0(AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
        Y0 = f85.A0(AMapException.CODE_AMAP_INVALID_USER_SCODE);
        Z0 = f85.A0(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH);
        a1 = f85.A0(1010);
        b1 = f85.A0(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS);
        c1 = f85.A0(1012);
        d1 = f85.A0(1013);
        e1 = f85.A0(1014);
        f1 = f85.A0(1015);
        g1 = f85.A0(1016);
        h1 = f85.A0(1017);
        i1 = f85.A0(1018);
    }

    public jw0$e(jw0$e$a jw0_e_a) {
        super(jw0_e_a);
        this.x0 = jw0$e$a.V(jw0_e_a);
        this.y0 = jw0$e$a.W(jw0_e_a);
        this.z0 = jw0$e$a.X(jw0_e_a);
        this.A0 = jw0$e$a.Y(jw0_e_a);
        this.B0 = jw0$e$a.Z(jw0_e_a);
        this.C0 = jw0$e$a.a0(jw0_e_a);
        this.D0 = jw0$e$a.b0(jw0_e_a);
        this.E0 = jw0$e$a.c0(jw0_e_a);
        this.F0 = jw0$e$a.d0(jw0_e_a);
        this.G0 = jw0$e$a.e0(jw0_e_a);
        this.H0 = jw0$e$a.f0(jw0_e_a);
        this.I0 = jw0$e$a.g0(jw0_e_a);
        this.J0 = jw0$e$a.h0(jw0_e_a);
        this.K0 = jw0$e$a.i0(jw0_e_a);
        this.L0 = jw0$e$a.j0(jw0_e_a);
        this.M0 = jw0$e$a.k0(jw0_e_a);
        this.N0 = jw0$e$a.l0(jw0_e_a);
    }

    public static /* synthetic */ SparseArray b(jw0$e jw0_e) {
        return jw0_e.M0;
    }

    public static /* synthetic */ SparseBooleanArray c(jw0$e jw0_e) {
        return jw0_e.N0;
    }

    public static boolean d(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
        int size = sparseBooleanArray.size();
        if (sparseBooleanArray2.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(SparseArray sparseArray, SparseArray sparseArray2) {
        int size = sparseArray.size();
        if (sparseArray2.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
            if (iIndexOfKey < 0 || !f((Map) sparseArray.valueAt(i), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(Map map, Map map2) {
        if (map2.size() != map.size()) {
            return false;
        }
        for (Map$Entry map$Entry : map.entrySet()) {
            e25 e25Var = (e25) map$Entry.getKey();
            if (!map2.containsKey(e25Var) || !Objects.equals(map$Entry.getValue(), map2.get(e25Var))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.k25
    public /* bridge */ /* synthetic */ k25$c a() {
        return g();
    }

    @Override // defpackage.k25
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jw0$e.class == obj.getClass()) {
            jw0$e jw0_e = (jw0$e) obj;
            if (super.equals(jw0_e) && this.x0 == jw0_e.x0 && this.y0 == jw0_e.y0 && this.z0 == jw0_e.z0 && this.A0 == jw0_e.A0 && this.B0 == jw0_e.B0 && this.C0 == jw0_e.C0 && this.D0 == jw0_e.D0 && this.E0 == jw0_e.E0 && this.F0 == jw0_e.F0 && this.G0 == jw0_e.G0 && this.H0 == jw0_e.H0 && this.I0 == jw0_e.I0 && this.J0 == jw0_e.J0 && this.K0 == jw0_e.K0 && this.L0 == jw0_e.L0 && d(this.N0, jw0_e.N0) && e(this.M0, jw0_e.M0)) {
                return true;
            }
        }
        return false;
    }

    public jw0$e$a g() {
        return new jw0$e$a(this, null);
    }

    public boolean h(int i) {
        return this.N0.get(i);
    }

    @Override // defpackage.k25
    public int hashCode() {
        return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.y0 ? 1 : 0)) * 31) + (this.z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0)) * 31) + (this.C0 ? 1 : 0)) * 31) + (this.D0 ? 1 : 0)) * 31) + (this.E0 ? 1 : 0)) * 31) + (this.F0 ? 1 : 0)) * 31) + (this.G0 ? 1 : 0)) * 31) + (this.H0 ? 1 : 0)) * 31) + (this.I0 ? 1 : 0)) * 31) + (this.J0 ? 1 : 0)) * 31) + (this.K0 ? 1 : 0)) * 31) + (this.L0 ? 1 : 0);
    }

    public jw0$f i(int i, e25 e25Var) {
        Map map = (Map) this.M0.get(i);
        if (map != null) {
            ch5.a(map.get(e25Var));
        }
        return null;
    }

    public boolean j(int i, e25 e25Var) {
        Map map = (Map) this.M0.get(i);
        return map != null && map.containsKey(e25Var);
    }

    public /* synthetic */ jw0$e(jw0$e$a jw0_e_a, jw0$a jw0_a) {
        this(jw0_e_a);
    }
}
