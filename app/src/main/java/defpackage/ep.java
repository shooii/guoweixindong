package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ep {
    public final ArrayList a = new ArrayList();
    public ep$a b = new ep$a();
    public wi0 c;

    public ep(wi0 wi0Var) {
        this.c = wi0Var;
    }

    public final boolean a(ep$b ep_b, vi0 vi0Var, int i) {
        this.b.a = vi0Var.y();
        this.b.b = vi0Var.R();
        this.b.c = vi0Var.U();
        this.b.d = vi0Var.v();
        ep$a ep_a = this.b;
        ep_a.i = false;
        ep_a.j = i;
        vi0$b vi0_b = ep_a.a;
        vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
        boolean z = vi0_b == vi0_b2;
        boolean z2 = ep_a.b == vi0_b2;
        boolean z3 = z && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        boolean z4 = z2 && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        if (z3 && vi0Var.y[0] == 4) {
            ep_a.a = vi0$b.FIXED;
        }
        if (z4 && vi0Var.y[1] == 4) {
            ep_a.b = vi0$b.FIXED;
        }
        ep_b.b(vi0Var, ep_a);
        vi0Var.g1(this.b.e);
        vi0Var.I0(this.b.f);
        vi0Var.H0(this.b.h);
        vi0Var.x0(this.b.g);
        ep$a ep_a2 = this.b;
        ep_a2.j = ep$a.k;
        return ep_a2.i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0093 A[PHI: r10
  0x0093: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:52:0x0090, B:50:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(wi0 wi0Var) {
        boolean z;
        x32 x32Var;
        f95 f95Var;
        int size = wi0Var.L0.size();
        boolean zO1 = wi0Var.O1(64);
        ep$b ep_bE1 = wi0Var.E1();
        for (int i = 0; i < size; i++) {
            vi0 vi0Var = (vi0) wi0Var.L0.get(i);
            if (!(vi0Var instanceof cz1) && !(vi0Var instanceof kn) && !vi0Var.j0() && (!zO1 || (x32Var = vi0Var.e) == null || (f95Var = vi0Var.f) == null || !x32Var.e.j || !f95Var.e.j)) {
                vi0$b vi0_bS = vi0Var.s(0);
                vi0$b vi0_bS2 = vi0Var.s(1);
                vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
                boolean z2 = vi0_bS == vi0_b && vi0Var.w != 1 && vi0_bS2 == vi0_b && vi0Var.x != 1;
                if (!z2 && wi0Var.O1(1)) {
                    if (vi0_bS == vi0_b && vi0Var.w == 0 && vi0_bS2 != vi0_b && !vi0Var.g0()) {
                        z2 = true;
                    }
                    if (vi0_bS2 == vi0_b && vi0Var.x == 0 && vi0_bS != vi0_b && !vi0Var.g0()) {
                        z2 = true;
                    }
                    z = (!(vi0_bS == vi0_b || vi0_bS2 == vi0_b) || vi0Var.d0 <= BitmapDescriptorFactory.HUE_RED) ? z2 : true;
                }
                if (!z) {
                    a(ep_bE1, vi0Var, ep$a.k);
                }
            }
        }
        ep_bE1.a();
    }

    public final void c(wi0 wi0Var, String str, int i, int i2, int i3) {
        int iG = wi0Var.G();
        int iF = wi0Var.F();
        wi0Var.W0(0);
        wi0Var.V0(0);
        wi0Var.g1(i2);
        wi0Var.I0(i3);
        wi0Var.W0(iG);
        wi0Var.V0(iF);
        this.c.S1(i);
        this.c.o1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [int] */
    public long d(wi0 wi0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean zD1;
        int i10;
        int i11;
        int i12;
        long j;
        int i13;
        boolean z;
        int i14;
        ep epVar = this;
        ep$b ep_bE1 = wi0Var.E1();
        int size = wi0Var.L0.size();
        int iU = wi0Var.U();
        int iV = wi0Var.v();
        boolean zB = bn3.b(i, 128);
        boolean z2 = false;
        boolean z3 = zB || bn3.b(i, 64);
        if (z3) {
            for (int i15 = 0; i15 < size; i15++) {
                vi0 vi0Var = (vi0) wi0Var.L0.get(i15);
                vi0$b vi0_bY = vi0Var.y();
                vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
                boolean z4 = (vi0_bY == vi0_b) && (vi0Var.R() == vi0_b) && vi0Var.t() > BitmapDescriptorFactory.HUE_RED;
                if ((vi0Var.g0() && z4) || ((vi0Var.i0() && z4) || vi0Var.g0() || vi0Var.i0())) {
                    z3 = false;
                    break;
                }
            }
        }
        if (z3) {
            boolean z5 = al2.r;
        }
        boolean z6 = z3 & ((i4 == 1073741824 && i6 == 1073741824) || zB);
        if (z6) {
            int iMin = Math.min(wi0Var.E(), i5);
            int iMin2 = Math.min(wi0Var.D(), i7);
            if (i4 == 1073741824 && wi0Var.U() != iMin) {
                wi0Var.g1(iMin);
                wi0Var.H1();
            }
            if (i6 == 1073741824 && wi0Var.v() != iMin2) {
                wi0Var.I0(iMin2);
                wi0Var.H1();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zD1 = wi0Var.B1(zB);
                i10 = 2;
            } else {
                boolean zC1 = wi0Var.C1(zB);
                if (i4 == 1073741824) {
                    zC1 &= wi0Var.D1(zB, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zD1 = wi0Var.D1(zB, 1) & zC1;
                    i10++;
                } else {
                    zD1 = zC1;
                }
            }
            if (zD1) {
                wi0Var.l1(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            zD1 = false;
            i10 = 0;
        }
        long j2 = 0;
        if (zD1 && i10 == 2) {
            return 0L;
        }
        int iF1 = wi0Var.F1();
        if (size > 0) {
            b(wi0Var);
        }
        e(wi0Var);
        int size2 = epVar.a.size();
        if (size > 0) {
            epVar.c(wi0Var, "First pass", 0, iU, iV);
            i11 = iU;
            i12 = iV;
        } else {
            i11 = iU;
            i12 = iV;
        }
        if (size2 > 0) {
            vi0$b vi0_bY2 = wi0Var.y();
            vi0$b vi0_b2 = vi0$b.WRAP_CONTENT;
            boolean z7 = vi0_bY2 == vi0_b2;
            boolean z8 = wi0Var.R() == vi0_b2;
            int iMax = Math.max(wi0Var.U(), epVar.c.G());
            int iMax2 = Math.max(wi0Var.v(), epVar.c.F());
            int i16 = 0;
            while (i16 < size2) {
                long j3 = j2;
                i16++;
                j2 = j3;
            }
            j = j2;
            int i17 = 0;
            for (int i18 = 2; i17 < i18; i18 = 2) {
                boolean zA = z2;
                for (?? r14 = zA; r14 < size2; r14++) {
                    vi0 vi0Var2 = (vi0) epVar.a.get(r14);
                    if ((vi0Var2 instanceof q02) || (vi0Var2 instanceof cz1)) {
                        i13 = i11;
                    } else {
                        i13 = i11;
                        if (vi0Var2.T() != 8 && (!z6 || !vi0Var2.e.e.j || !vi0Var2.f.e.j)) {
                            int iU2 = vi0Var2.U();
                            int iV2 = vi0Var2.v();
                            z = z6;
                            int iN = vi0Var2.n();
                            int i19 = ep$a.l;
                            boolean z9 = zA;
                            if (i17 == 1) {
                                i19 = ep$a.m;
                            }
                            zA = z9 | epVar.a(ep_bE1, vi0Var2, i19);
                            int iU3 = vi0Var2.U();
                            i14 = i17;
                            int iV3 = vi0Var2.v();
                            if (iU3 != iU2) {
                                vi0Var2.g1(iU3);
                                if (z7 && vi0Var2.K() > iMax) {
                                    iMax = Math.max(iMax, vi0Var2.K() + vi0Var2.m(ti0$b.RIGHT).e());
                                }
                                zA = true;
                            }
                            if (iV3 != iV2) {
                                vi0Var2.I0(iV3);
                                if (z8 && vi0Var2.p() > iMax2) {
                                    iMax2 = Math.max(iMax2, vi0Var2.p() + vi0Var2.m(ti0$b.BOTTOM).e());
                                }
                                zA = true;
                            }
                            if (vi0Var2.X() && iN != vi0Var2.n()) {
                                zA = true;
                            }
                        }
                        epVar = this;
                        i11 = i13;
                        z6 = z;
                        i17 = i14;
                    }
                    z = z6;
                    i14 = i17;
                    epVar = this;
                    i11 = i13;
                    z6 = z;
                    i17 = i14;
                }
                int i20 = i11;
                boolean z10 = z6;
                int i21 = i17;
                if (!zA) {
                    break;
                }
                i17 = i21 + 1;
                c(wi0Var, "intermediate pass", i17, i20, i12);
                epVar = this;
                i11 = i20;
                z6 = z10;
                z2 = false;
            }
        } else {
            j = 0;
        }
        wi0Var.R1(iF1);
        return j;
    }

    public void e(wi0 wi0Var) {
        this.a.clear();
        int size = wi0Var.L0.size();
        for (int i = 0; i < size; i++) {
            vi0 vi0Var = (vi0) wi0Var.L0.get(i);
            vi0$b vi0_bY = vi0Var.y();
            vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
            if (vi0_bY == vi0_b || vi0Var.R() == vi0_b) {
                this.a.add(vi0Var);
            }
        }
        wi0Var.H1();
    }
}
