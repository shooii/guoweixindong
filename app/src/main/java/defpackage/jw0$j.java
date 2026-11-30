package defpackage;

import android.graphics.Point;
import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$j extends jw0$i {
    public final boolean e;
    public final jw0$e f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final boolean q;
    public final int r;
    public final boolean s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;

    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0079  */
    public jw0$j(int i, d25 d25Var, int i2, jw0$e jw0_e, int i3, String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iJ;
        zr1 zr1Var;
        int i6;
        int i7;
        int i8;
        zr1 zr1Var2;
        int i9;
        int i10;
        int i11;
        super(i, d25Var, i2);
        this.f = jw0_e;
        int i12 = jw0_e.z0 ? 24 : 16;
        this.s = jw0_e.y0 && (i4 & i12) != 0;
        if (!z || (((i9 = (zr1Var2 = this.d).v) != -1 && i9 > jw0_e.a) || ((i10 = zr1Var2.w) != -1 && i10 > jw0_e.b))) {
            z2 = false;
        } else {
            float f = zr1Var2.z;
            if ((f == -1.0f || f <= jw0_e.c) && ((i11 = zr1Var2.j) == -1 || i11 <= jw0_e.d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.e = z2;
        if (!z || (((i6 = (zr1Var = this.d).v) != -1 && i6 < jw0_e.e) || ((i7 = zr1Var.w) != -1 && i7 < jw0_e.f))) {
            z3 = false;
        } else {
            float f2 = zr1Var.z;
            if ((f2 == -1.0f || f2 >= jw0_e.g) && ((i8 = zr1Var.j) == -1 || i8 >= jw0_e.h)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.g = z3;
        this.h = q.m(i3, false);
        zr1 zr1Var3 = this.d;
        float f3 = zr1Var3.z;
        this.i = f3 != -1.0f && f3 >= 10.0f;
        this.j = zr1Var3.j;
        this.k = zr1Var3.e();
        int i13 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i13 >= jw0_e.o.size()) {
                i13 = Integer.MAX_VALUE;
                iJ = 0;
                break;
            } else {
                iJ = jw0.J(this.d, (String) jw0_e.o.get(i13), false);
                if (iJ > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.m = i13;
        this.n = iJ;
        this.o = jw0.y(this.d.f, jw0_e.p);
        int i14 = this.d.f;
        this.q = i14 == 0 || (i14 & 1) != 0;
        this.r = jw0.J(this.d, str, jw0.W(str) == null);
        for (int i15 = 0; i15 < jw0_e.m.size(); i15++) {
            String str2 = this.d.o;
            if (str2 != null && str2.equals(jw0_e.m.get(i15))) {
                i5 = i15;
                break;
            }
        }
        this.l = i5;
        this.p = jw0.z(this.d, jw0_e.n);
        this.u = q.k(i3) == 128;
        this.v = q.G(i3) == 64;
        this.w = jw0.A(this.d.o);
        this.t = i(i3, i12);
    }

    public static /* synthetic */ int c(jw0$j jw0_j, jw0$j jw0_j2) {
        return f(jw0_j, jw0_j2);
    }

    public static /* synthetic */ int d(jw0$j jw0_j, jw0$j jw0_j2) {
        return e(jw0_j, jw0_j2);
    }

    public static int e(jw0$j jw0_j, jw0$j jw0_j2) {
        jg0 jg0VarH = jg0.k().h(jw0_j.h, jw0_j2.h).g(Integer.valueOf(jw0_j.m), Integer.valueOf(jw0_j2.m), co3.natural().reverse()).d(jw0_j.n, jw0_j2.n).d(jw0_j.o, jw0_j2.o).g(Integer.valueOf(jw0_j.p), Integer.valueOf(jw0_j2.p), co3.natural().reverse()).h(jw0_j.q, jw0_j2.q).d(jw0_j.r, jw0_j2.r).h(jw0_j.i, jw0_j2.i).h(jw0_j.e, jw0_j2.e).h(jw0_j.g, jw0_j2.g).g(Integer.valueOf(jw0_j.l), Integer.valueOf(jw0_j2.l), co3.natural().reverse()).h(jw0_j.u, jw0_j2.u).h(jw0_j.v, jw0_j2.v);
        if (jw0_j.u && jw0_j.v) {
            jg0VarH = jg0VarH.d(jw0_j.w, jw0_j2.w);
        }
        return jg0VarH.j();
    }

    public static int f(jw0$j jw0_j, jw0$j jw0_j2) {
        co3 co3VarB = (jw0_j.e && jw0_j.h) ? jw0.B() : jw0.B().reverse();
        jg0 jg0VarK = jg0.k();
        if (jw0_j.f.F) {
            jg0VarK = jg0VarK.g(Integer.valueOf(jw0_j.j), Integer.valueOf(jw0_j2.j), jw0.B().reverse());
        }
        return jg0VarK.g(Integer.valueOf(jw0_j.k), Integer.valueOf(jw0_j2.k), co3VarB).g(Integer.valueOf(jw0_j.j), Integer.valueOf(jw0_j2.j), co3VarB).j();
    }

    public static int g(List list, List list2) {
        return jg0.k().g((jw0$j) Collections.max(list, new lw0()), (jw0$j) Collections.max(list2, new lw0()), new lw0()).d(list.size(), list2.size()).g((jw0$j) Collections.max(list, new mw0()), (jw0$j) Collections.max(list2, new mw0()), new mw0()).j();
    }

    public static p h(int i, d25 d25Var, jw0$e jw0_e, int[] iArr, String str, int i2, Point point) {
        int iX = jw0.x(d25Var, point != null ? point.x : jw0_e.i, point != null ? point.y : jw0_e.j, jw0_e.l);
        p$a p_aBuilder = p.builder();
        for (int i3 = 0; i3 < d25Var.a; i3++) {
            int iE = d25Var.a(i3).e();
            p_aBuilder.j(new jw0$j(i, d25Var, i3, jw0_e, iArr[i3], str, i2, iX == Integer.MAX_VALUE || (iE != -1 && iE <= iX)));
        }
        return p_aBuilder.n();
    }

    @Override // defpackage.jw0$i
    public int a() {
        return this.t;
    }

    @Override // defpackage.jw0$i
    public /* bridge */ /* synthetic */ boolean b(jw0$i jw0_i) {
        return j((jw0$j) jw0_i);
    }

    public final int i(int i, int i2) {
        if ((this.d.f & 16384) != 0 || !q.m(i, this.f.I0)) {
            return 0;
        }
        if (!this.e && !this.f.x0) {
            return 0;
        }
        if (!q.m(i, false) || !this.g || !this.e || this.d.j == -1) {
            return 1;
        }
        jw0$e jw0_e = this.f;
        return (jw0_e.G || jw0_e.F || (i & i2) == 0) ? 1 : 2;
    }

    public boolean j(jw0$j jw0_j) {
        if (!this.s && !Objects.equals(this.d.o, jw0_j.d.o)) {
            return false;
        }
        if (this.f.A0) {
            return true;
        }
        return this.u == jw0_j.u && this.v == jw0_j.v;
    }
}
