package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h45 implements nd1 {
    public static final sd1 v = new g45();
    public final int a;
    public final int b;
    public final int c;
    public final List d;
    public final op3 e;
    public final SparseIntArray f;
    public final i45$c g;
    public final eq4$a h;
    public final SparseArray i;
    public final SparseBooleanArray j;
    public final SparseBooleanArray k;
    public final f45 l;
    public e45 m;
    public pd1 n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public i45 s;
    public int t;
    public int u;

    public h45(int i, int i2, eq4$a eq4_a, pz4 pz4Var, i45$c i45_c, int i3) {
        this.g = (i45$c) fw3.n(i45_c);
        this.c = i3;
        this.a = i;
        this.b = i2;
        this.h = eq4_a;
        if (i == 1 || i == 2) {
            this.d = Collections.singletonList(pz4Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            arrayList.add(pz4Var);
        }
        this.e = new op3(new byte[9400], 0);
        this.j = new SparseBooleanArray();
        this.k = new SparseBooleanArray();
        this.i = new SparseArray();
        this.f = new SparseIntArray();
        this.l = new f45(i3);
        this.n = pd1.b0;
        this.u = -1;
        z();
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new h45(1, eq4$a.a)};
    }

    public static /* synthetic */ SparseArray h(h45 h45Var) {
        return h45Var.i;
    }

    public static /* synthetic */ int i(h45 h45Var) {
        return h45Var.o;
    }

    public static /* synthetic */ boolean j(h45 h45Var) {
        return h45Var.p;
    }

    public static /* synthetic */ boolean k(h45 h45Var, boolean z) {
        h45Var.p = z;
        return z;
    }

    public static /* synthetic */ int l(h45 h45Var, int i) {
        h45Var.o = i;
        return i;
    }

    public static /* synthetic */ int m(h45 h45Var) {
        int i = h45Var.o;
        h45Var.o = i + 1;
        return i;
    }

    public static /* synthetic */ int n(h45 h45Var) {
        return h45Var.a;
    }

    public static /* synthetic */ List o(h45 h45Var) {
        return h45Var.d;
    }

    public static /* synthetic */ int p(h45 h45Var, int i) {
        h45Var.u = i;
        return i;
    }

    public static /* synthetic */ i45 q(h45 h45Var) {
        return h45Var.s;
    }

    public static /* synthetic */ i45 r(h45 h45Var, i45 i45Var) {
        h45Var.s = i45Var;
        return i45Var;
    }

    public static /* synthetic */ i45$c s(h45 h45Var) {
        return h45Var.g;
    }

    public static /* synthetic */ pd1 t(h45 h45Var) {
        return h45Var.n;
    }

    public static /* synthetic */ SparseBooleanArray u(h45 h45Var) {
        return h45Var.j;
    }

    public static /* synthetic */ SparseBooleanArray v(h45 h45Var) {
        return h45Var.k;
    }

    private void y(long j) {
        if (this.q) {
            return;
        }
        this.q = true;
        if (this.l.b() == -9223372036854775807L) {
            this.n.j(new xd4$b(this.l.b()));
            return;
        }
        e45 e45Var = new e45(this.l.c(), this.l.b(), j, this.u, this.c);
        this.m = e45Var;
        this.n.j(e45Var.b());
    }

    public final boolean A(int i) {
        return this.a == 2 || this.p || !this.k.get(i, false);
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        e45 e45Var;
        fw3.s(this.a != 2);
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            pz4 pz4Var = (pz4) this.d.get(i);
            boolean z = pz4Var.f() == -9223372036854775807L;
            if (!z) {
                long jD = pz4Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                pz4Var.i(j2);
            }
        }
        if (j2 != 0 && (e45Var = this.m) != null) {
            e45Var.h(j2);
        }
        this.e.b0(0);
        this.f.clear();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            ((i45) this.i.valueAt(i2)).c();
        }
        this.t = 0;
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        int i;
        long jC = od1Var.c();
        boolean z = this.a == 2;
        if (this.p) {
            if (jC != -1 && !z && !this.l.d()) {
                return this.l.e(od1Var, xv3Var, this.u);
            }
            y(jC);
            if (this.r) {
                this.r = false;
                a(0L, 0L);
                if (od1Var.getPosition() != 0) {
                    xv3Var.a = 0L;
                    return 1;
                }
            }
            e45 e45Var = this.m;
            if (e45Var != null && e45Var.d()) {
                return this.m.c(od1Var, xv3Var);
            }
        }
        if (!w(od1Var)) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                i45 i45Var = (i45) this.i.valueAt(i2);
                if (i45Var instanceof gs3) {
                    gs3 gs3Var = (gs3) i45Var;
                    if (gs3Var.d(z)) {
                        gs3Var.a(new op3(), 1);
                    }
                }
            }
            return -1;
        }
        int iX = x();
        int iJ = this.e.j();
        if (iX > iJ) {
            return 0;
        }
        int iZ = this.e.z();
        if ((8388608 & iZ) != 0) {
            this.e.f0(iX);
            return 0;
        }
        int i3 = (4194304 & iZ) != 0 ? 1 : 0;
        int i4 = (2096896 & iZ) >> 8;
        boolean z2 = (iZ & 32) != 0;
        i45 i45Var2 = (iZ & 16) != 0 ? (i45) this.i.get(i4) : null;
        if (i45Var2 == null) {
            this.e.f0(iX);
            return 0;
        }
        if (this.a != 2) {
            int i5 = iZ & 15;
            i = 0;
            int i6 = this.f.get(i4, i5 - 1);
            this.f.put(i4, i5);
            if (i6 == i5) {
                this.e.f0(iX);
                return 0;
            }
            if (i5 != ((i6 + 1) & 15)) {
                i45Var2.c();
            }
        } else {
            i = 0;
        }
        if (z2) {
            int iQ = this.e.Q();
            i3 |= (this.e.Q() & 64) != 0 ? 2 : i;
            this.e.g0(iQ - 1);
        }
        boolean z3 = this.p;
        if (A(i4)) {
            this.e.e0(iX);
            i45Var2.a(this.e, i3);
            this.e.e0(iJ);
        }
        if (this.a != 2 && !z3 && this.p && jC != -1) {
            this.r = true;
        }
        this.e.f0(iX);
        return i;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        byte[] bArrF = this.e.f();
        od1Var.o(bArrF, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    od1Var.m(i);
                    return true;
                }
                if (bArrF[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        if ((this.b & 1) == 0) {
            pd1Var = new fq4(pd1Var, this.h);
        }
        this.n = pd1Var;
    }

    public final boolean w(od1 od1Var) {
        byte[] bArrF = this.e.f();
        if (9400 - this.e.g() < 188) {
            int iA = this.e.a();
            if (iA > 0) {
                System.arraycopy(bArrF, this.e.g(), bArrF, 0, iA);
            }
            this.e.d0(bArrF, iA);
        }
        while (this.e.a() < 188) {
            int iJ = this.e.j();
            int i = od1Var.read(bArrF, iJ, 9400 - iJ);
            if (i == -1) {
                return false;
            }
            this.e.e0(iJ + i);
        }
        return true;
    }

    public final int x() throws rp3 {
        int iG = this.e.g();
        int iJ = this.e.j();
        int iA = j45.a(this.e.f(), iG, iJ);
        this.e.f0(iA);
        int i = iA + 188;
        if (i <= iJ) {
            this.t = 0;
            return i;
        }
        int i2 = this.t + (iA - iG);
        this.t = i2;
        if (this.a != 2 || i2 <= 376) {
            return i;
        }
        throw rp3.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    public final void z() {
        this.j.clear();
        this.i.clear();
        SparseArray sparseArrayA = this.g.a();
        int size = sparseArrayA.size();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.i;
            if (i >= size) {
                sparseArray.put(0, new wd4(new h45$a(this)));
                this.s = null;
                return;
            } else {
                sparseArray.put(sparseArrayA.keyAt(i), (i45) sparseArrayA.valueAt(i));
                i++;
            }
        }
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public h45(int i, eq4$a eq4_a) {
        this(1, i, eq4_a, new pz4(0L), new nw0(0), 112800);
    }
}
