package defpackage;

import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$h extends jw0$i implements Comparable {
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;

    public jw0$h(int i, d25 d25Var, int i2, jw0$e jw0_e, int i3, String str, String str2) {
        int iJ;
        super(i, d25Var, i2);
        int i4 = 0;
        this.f = q.m(i3, false);
        int i5 = this.d.e & (~jw0_e.C);
        this.g = (i5 & 1) != 0;
        this.h = (i5 & 2) != 0;
        p pVarOf = str2 != null ? p.of(str2) : jw0_e.y.isEmpty() ? p.of("") : jw0_e.y;
        int i6 = 0;
        while (true) {
            if (i6 >= pVarOf.size()) {
                iJ = 0;
                i6 = Integer.MAX_VALUE;
                break;
            } else {
                iJ = jw0.J(this.d, (String) pVarOf.get(i6), jw0_e.D);
                if (iJ > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.i = i6;
        this.j = iJ;
        int iY = jw0.y(this.d.f, str2 != null ? 1088 : jw0_e.A);
        this.k = iY;
        zr1 zr1Var = this.d;
        this.n = (1088 & zr1Var.f) != 0;
        int iZ = jw0.z(zr1Var, jw0_e.z);
        this.l = iZ;
        int iJ2 = jw0.J(this.d, str, jw0.W(str) == null);
        this.m = iJ2;
        boolean z = iJ > 0 || (jw0_e.y.isEmpty() && iY > 0) || ((jw0_e.y.isEmpty() && iZ != Integer.MAX_VALUE) || this.g || ((this.h && iJ2 > 0) || jw0_e.x));
        if (q.m(i3, jw0_e.I0) && z) {
            i4 = 1;
        }
        this.e = i4;
    }

    public static int c(List list, List list2) {
        return ((jw0$h) list.get(0)).d((jw0$h) list2.get(0));
    }

    public static p e(int i, d25 d25Var, jw0$e jw0_e, int[] iArr, String str, String str2) {
        p$a p_aBuilder = p.builder();
        for (int i2 = 0; i2 < d25Var.a; i2++) {
            p_aBuilder.j(new jw0$h(i, d25Var, i2, jw0_e, iArr[i2], str, str2));
        }
        return p_aBuilder.n();
    }

    @Override // defpackage.jw0$i
    public int a() {
        return this.e;
    }

    @Override // defpackage.jw0$i
    public /* bridge */ /* synthetic */ boolean b(jw0$i jw0_i) {
        return f((jw0$h) jw0_i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return d((jw0$h) obj);
    }

    public int d(jw0$h jw0_h) {
        jg0 jg0VarD = jg0.k().h(this.f, jw0_h.f).g(Integer.valueOf(this.i), Integer.valueOf(jw0_h.i), co3.natural().reverse()).d(this.j, jw0_h.j).d(this.k, jw0_h.k).g(Integer.valueOf(this.l), Integer.valueOf(jw0_h.l), co3.natural().reverse()).h(this.g, jw0_h.g).g(Boolean.valueOf(this.h), Boolean.valueOf(jw0_h.h), this.j == 0 ? co3.natural() : co3.natural().reverse()).d(this.m, jw0_h.m);
        if (this.k == 0) {
            jg0VarD = jg0VarD.i(this.n, jw0_h.n);
        }
        return jg0VarD.j();
    }

    public boolean f(jw0$h jw0_h) {
        return false;
    }
}
