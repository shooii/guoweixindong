package defpackage;

import android.text.TextUtils;
import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$b extends jw0$i implements Comparable {
    public final int e;
    public final boolean f;
    public final String g;
    public final jw0$e h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;
    public final boolean r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public jw0$b(int i, d25 d25Var, int i2, jw0$e jw0_e, int i3, boolean z, jw3 jw3Var, int i4) {
        int i5;
        int iJ;
        int iJ2;
        super(i, d25Var, i2);
        this.h = jw0_e;
        int i6 = jw0_e.G0 ? 24 : 16;
        this.n = jw0_e.C0 && (i4 & i6) != 0;
        this.g = jw0.W(this.d.d);
        this.i = q.m(i3, false);
        int i7 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i7 >= jw0_e.q.size()) {
                iJ = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                iJ = jw0.J(this.d, (String) jw0_e.q.get(i7), false);
                if (iJ > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.k = i7;
        this.j = iJ;
        this.l = jw0.y(this.d.f, jw0_e.s);
        this.m = jw0.z(this.d, jw0_e.r);
        zr1 zr1Var = this.d;
        int i8 = zr1Var.f;
        this.o = i8 == 0 || (i8 & 1) != 0;
        this.r = (zr1Var.e & 1) != 0;
        this.y = jw0.C(zr1Var);
        zr1 zr1Var2 = this.d;
        int i9 = zr1Var2.G;
        this.s = i9;
        this.t = zr1Var2.H;
        int i10 = zr1Var2.j;
        this.u = i10;
        this.f = (i10 == -1 || i10 <= jw0_e.u) && (i9 == -1 || i9 <= jw0_e.t) && jw3Var.apply(zr1Var2);
        String[] strArrN0 = f85.n0();
        int i11 = 0;
        while (true) {
            if (i11 >= strArrN0.length) {
                iJ2 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                iJ2 = jw0.J(this.d, strArrN0[i11], false);
                if (iJ2 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.p = i11;
        this.q = iJ2;
        for (int i12 = 0; i12 < jw0_e.v.size(); i12++) {
            String str = this.d.o;
            if (str != null && str.equals(jw0_e.v.get(i12))) {
                i5 = i12;
                break;
            }
        }
        this.v = i5;
        this.w = q.k(i3) == 128;
        this.x = q.G(i3) == 64;
        this.e = f(i3, z, i6);
    }

    public static int c(List list, List list2) {
        return ((jw0$b) Collections.max(list)).d((jw0$b) Collections.max(list2));
    }

    public static p e(int i, d25 d25Var, jw0$e jw0_e, int[] iArr, boolean z, jw3 jw3Var, int i2) {
        p$a p_aBuilder = p.builder();
        for (int i3 = 0; i3 < d25Var.a; i3++) {
            p_aBuilder.j(new jw0$b(i, d25Var, i3, jw0_e, iArr[i3], z, jw3Var, i2));
        }
        return p_aBuilder.n();
    }

    @Override // defpackage.jw0$i
    public int a() {
        return this.e;
    }

    @Override // defpackage.jw0$i
    public /* bridge */ /* synthetic */ boolean b(jw0$i jw0_i) {
        return g((jw0$b) jw0_i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return d((jw0$b) obj);
    }

    public int d(jw0$b jw0_b) {
        co3 co3VarB = (this.f && this.i) ? jw0.B() : jw0.B().reverse();
        jg0 jg0VarG = jg0.k().h(this.i, jw0_b.i).g(Integer.valueOf(this.k), Integer.valueOf(jw0_b.k), co3.natural().reverse()).d(this.j, jw0_b.j).d(this.l, jw0_b.l).g(Integer.valueOf(this.m), Integer.valueOf(jw0_b.m), co3.natural().reverse()).h(this.r, jw0_b.r).h(this.o, jw0_b.o).g(Integer.valueOf(this.p), Integer.valueOf(jw0_b.p), co3.natural().reverse()).d(this.q, jw0_b.q).h(this.f, jw0_b.f).g(Integer.valueOf(this.v), Integer.valueOf(jw0_b.v), co3.natural().reverse());
        if (this.h.F) {
            jg0VarG = jg0VarG.g(Integer.valueOf(this.u), Integer.valueOf(jw0_b.u), jw0.B().reverse());
        }
        jg0 jg0VarG2 = jg0VarG.h(this.w, jw0_b.w).h(this.x, jw0_b.x).h(this.y, jw0_b.y).g(Integer.valueOf(this.s), Integer.valueOf(jw0_b.s), co3VarB).g(Integer.valueOf(this.t), Integer.valueOf(jw0_b.t), co3VarB);
        if (Objects.equals(this.g, jw0_b.g)) {
            jg0VarG2 = jg0VarG2.g(Integer.valueOf(this.u), Integer.valueOf(jw0_b.u), co3VarB);
        }
        return jg0VarG2.j();
    }

    public final int f(int i, boolean z, int i2) {
        if (!q.m(i, this.h.I0)) {
            return 0;
        }
        if (!this.f && !this.h.B0) {
            return 0;
        }
        jw0$e jw0_e = this.h;
        if (jw0_e.w.a == 2 && !jw0.D(jw0_e, i, this.d)) {
            return 0;
        }
        if (!q.m(i, false) || !this.f || this.d.j == -1) {
            return 1;
        }
        jw0$e jw0_e2 = this.h;
        if (jw0_e2.G || jw0_e2.F) {
            return 1;
        }
        return ((!jw0_e2.K0 && z) || jw0_e2.w.a == 2 || (i & i2) == 0) ? 1 : 2;
    }

    public boolean g(jw0$b jw0_b) {
        int i;
        String str;
        int i2;
        if (!this.h.E0 && ((i2 = this.d.G) == -1 || i2 != jw0_b.d.G)) {
            return false;
        }
        if (!this.n && ((str = this.d.o) == null || !TextUtils.equals(str, jw0_b.d.o))) {
            return false;
        }
        jw0$e jw0_e = this.h;
        if (!jw0_e.D0 && ((i = this.d.H) == -1 || i != jw0_b.d.H)) {
            return false;
        }
        if (jw0_e.F0) {
            return true;
        }
        return this.w == jw0_b.w && this.x == jw0_b.x;
    }
}
