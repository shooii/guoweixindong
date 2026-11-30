package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class oh6 {
    public static final xi6 a;

    static {
        uf6 uf6Var = uf6.c;
        a = new dj6();
    }

    public static void A(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.o(i, list, z);
    }

    public static void B(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.h(i, list, z);
    }

    public static void C(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.C(i, list, z);
    }

    public static void D(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.t(i, list, z);
    }

    public static void E(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.g(i, list, z);
    }

    public static void a(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.A(i, list, z);
    }

    public static void b(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.G(i, list, z);
    }

    public static void c(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.v(i, list, z);
    }

    public static void d(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.l(i, list, z);
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vb6)) {
            int iB = 0;
            while (i < size) {
                iB += p96.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        vb6 vb6Var = (vb6) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += p96.b(vb6Var.c(i));
            i++;
        }
        return iB2;
    }

    public static int g(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (p96.a(i << 3) + 4);
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (p96.a(i << 3) + 8);
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vb6)) {
            int iB = 0;
            while (i < size) {
                iB += p96.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        vb6 vb6Var = (vb6) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += p96.b(vb6Var.c(i));
            i++;
        }
        return iB2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rd6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iB = 0;
        for (int i = 0; i < size; i++) {
            iB += p96.b(((Long) list.get(i)).longValue());
        }
        return iB;
    }

    public static int m(int i, Object obj, ih6 ih6Var) {
        return p96.a(i << 3) + p96.B((xe6) obj, ih6Var);
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vb6)) {
            int iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += p96.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iA;
        }
        vb6 vb6Var = (vb6) list;
        int iA2 = 0;
        while (i < size) {
            int iC = vb6Var.c(i);
            iA2 += p96.a((iC >> 31) ^ (iC + iC));
            i++;
        }
        return iA2;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rd6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iB = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iB += p96.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iB;
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vb6)) {
            int iA = 0;
            while (i < size) {
                iA += p96.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        vb6 vb6Var = (vb6) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += p96.a(vb6Var.c(i));
            i++;
        }
        return iA2;
    }

    public static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rd6) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iB = 0;
        for (int i = 0; i < size; i++) {
            iB += p96.b(((Long) list.get(i)).longValue());
        }
        return iB;
    }

    public static xi6 r() {
        return a;
    }

    public static Object s(Object obj, int i, int i2, Object obj2, xi6 xi6Var) {
        Object obj3 = obj2;
        if (obj2 == null) {
            tb6 tb6Var = (tb6) obj;
            aj6 aj6Var = tb6Var.zzc;
            obj3 = aj6Var;
            if (aj6Var == aj6.c()) {
                aj6 aj6VarF = aj6.f();
                tb6Var.zzc = aj6VarF;
                obj3 = aj6VarF;
            }
        }
        ((aj6) obj3).j(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void t(ga6 ga6Var, Object obj, Object obj2) {
        sa6 sa6Var = ((mb6) obj2).zzb;
        if (sa6Var.a.isEmpty()) {
            return;
        }
        ((mb6) obj).F().h(sa6Var);
    }

    public static void u(xi6 xi6Var, Object obj, Object obj2) {
        tb6 tb6Var = (tb6) obj;
        aj6 aj6VarE = tb6Var.zzc;
        aj6 aj6Var = ((tb6) obj2).zzc;
        if (!aj6.c().equals(aj6Var)) {
            if (aj6.c().equals(aj6VarE)) {
                aj6VarE = aj6.e(aj6VarE, aj6Var);
            } else {
                aj6VarE.d(aj6Var);
            }
        }
        tb6Var.zzc = aj6VarE;
    }

    public static void v(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.f(i, list, z);
    }

    public static void w(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.H(i, list, z);
    }

    public static void x(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.z(i, list, z);
    }

    public static void y(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.w(i, list, z);
    }

    public static void z(int i, List list, al6 al6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        al6Var.m(i, list, z);
    }
}
