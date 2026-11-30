package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.iflytek.sparkchain.utils.DataUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wi0 extends rg5 {
    public int O0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ep M0 = new ep(this);
    public px0 N0 = new px0(this);
    public ep$b P0 = null;
    public boolean Q0 = false;
    public al2 R0 = new al2();
    public int W0 = 0;
    public int X0 = 0;
    public m90[] Y0 = new m90[4];
    public m90[] Z0 = new m90[4];
    public boolean a1 = false;
    public boolean b1 = false;
    public boolean c1 = false;
    public int d1 = 0;
    public int e1 = 0;
    public int f1 = 257;
    public boolean g1 = false;
    public boolean h1 = false;
    public boolean i1 = false;
    public int j1 = 0;
    public WeakReference k1 = null;
    public WeakReference l1 = null;
    public WeakReference m1 = null;
    public WeakReference n1 = null;
    public HashSet o1 = new HashSet();
    public ep$a p1 = new ep$a();

    public static boolean N1(int i, vi0 vi0Var, ep$b ep_b, ep$a ep_a, int i2) {
        int i3;
        int i4;
        if (ep_b == null) {
            return false;
        }
        if (vi0Var.T() == 8 || (vi0Var instanceof cz1) || (vi0Var instanceof kn)) {
            ep_a.e = 0;
            ep_a.f = 0;
            return false;
        }
        ep_a.a = vi0Var.y();
        ep_a.b = vi0Var.R();
        ep_a.c = vi0Var.U();
        ep_a.d = vi0Var.v();
        ep_a.i = false;
        ep_a.j = i2;
        vi0$b vi0_b = ep_a.a;
        vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
        boolean z = vi0_b == vi0_b2;
        boolean z2 = ep_a.b == vi0_b2;
        boolean z3 = z && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        boolean z4 = z2 && vi0Var.d0 > BitmapDescriptorFactory.HUE_RED;
        if (z && vi0Var.Y(0) && vi0Var.w == 0 && !z3) {
            ep_a.a = vi0$b.WRAP_CONTENT;
            if (z2 && vi0Var.x == 0) {
                ep_a.a = vi0$b.FIXED;
            }
            z = false;
        }
        if (z2 && vi0Var.Y(1) && vi0Var.x == 0 && !z4) {
            ep_a.b = vi0$b.WRAP_CONTENT;
            if (z && vi0Var.w == 0) {
                ep_a.b = vi0$b.FIXED;
            }
            z2 = false;
        }
        if (vi0Var.l0()) {
            ep_a.a = vi0$b.FIXED;
            z = false;
        }
        if (vi0Var.m0()) {
            ep_a.b = vi0$b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (vi0Var.y[0] == 4) {
                ep_a.a = vi0$b.FIXED;
            } else if (!z2) {
                vi0$b vi0_b3 = ep_a.b;
                vi0$b vi0_b4 = vi0$b.FIXED;
                if (vi0_b3 == vi0_b4) {
                    i4 = ep_a.d;
                } else {
                    ep_a.a = vi0$b.WRAP_CONTENT;
                    ep_b.b(vi0Var, ep_a);
                    i4 = ep_a.f;
                }
                ep_a.a = vi0_b4;
                ep_a.c = (int) (vi0Var.t() * i4);
            }
        }
        if (z4) {
            if (vi0Var.y[1] == 4) {
                ep_a.b = vi0$b.FIXED;
            } else if (!z) {
                vi0$b vi0_b5 = ep_a.a;
                vi0$b vi0_b6 = vi0$b.FIXED;
                if (vi0_b5 == vi0_b6) {
                    i3 = ep_a.c;
                } else {
                    ep_a.b = vi0$b.WRAP_CONTENT;
                    ep_b.b(vi0Var, ep_a);
                    i3 = ep_a.e;
                }
                ep_a.b = vi0_b6;
                if (vi0Var.u() == -1) {
                    ep_a.d = (int) (i3 / vi0Var.t());
                } else {
                    ep_a.d = (int) (vi0Var.t() * i3);
                }
            }
        }
        ep_b.b(vi0Var, ep_a);
        vi0Var.g1(ep_a.e);
        vi0Var.I0(ep_a.f);
        vi0Var.H0(ep_a.h);
        vi0Var.x0(ep_a.g);
        ep_a.j = ep$a.k;
        return ep_a.i;
    }

    public void A1(ti0 ti0Var) {
        WeakReference weakReference = this.k1;
        if (weakReference == null || weakReference.get() == null || ti0Var.d() > ((ti0) this.k1.get()).d()) {
            this.k1 = new WeakReference(ti0Var);
        }
    }

    public boolean B1(boolean z) {
        return this.N0.f(z);
    }

    public boolean C1(boolean z) {
        return this.N0.g(z);
    }

    public boolean D1(boolean z, int i) {
        return this.N0.h(z, i);
    }

    public ep$b E1() {
        return this.P0;
    }

    public int F1() {
        return this.f1;
    }

    public al2 G1() {
        return this.R0;
    }

    public void H1() {
        this.N0.j();
    }

    public void I1() {
        this.N0.k();
    }

    public boolean J1() {
        return this.i1;
    }

    public boolean K1() {
        return this.Q0;
    }

    public boolean L1() {
        return this.h1;
    }

    @Override // defpackage.vi0
    public void M(StringBuilder sb) {
        sb.append(this.o + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.b0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.c0);
        sb.append("\n");
        ArrayList arrayListN1 = n1();
        int size = arrayListN1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListN1.get(i);
            i++;
            ((vi0) obj).M(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public long M1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.S0 = i8;
        this.T0 = i9;
        return this.M0.d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    public boolean O1(int i) {
        return (this.f1 & i) == i;
    }

    public final void P1() {
        this.W0 = 0;
        this.X0 = 0;
    }

    public void Q1(ep$b ep_b) {
        this.P0 = ep_b;
        this.N0.n(ep_b);
    }

    public void R1(int i) {
        this.f1 = i;
        al2.r = O1(512);
    }

    public void S1(int i) {
        this.O0 = i;
    }

    public void T1(boolean z) {
        this.Q0 = z;
    }

    public boolean U1(al2 al2Var, boolean[] zArr) {
        zArr[2] = false;
        boolean zO1 = O1(64);
        m1(al2Var, zO1);
        int size = this.L0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            vi0 vi0Var = (vi0) this.L0.get(i);
            vi0Var.m1(al2Var, zO1);
            if (vi0Var.a0()) {
                z = true;
            }
        }
        return z;
    }

    public void V1() {
        this.M0.e(this);
    }

    @Override // defpackage.vi0
    public void l1(boolean z, boolean z2) {
        super.l1(z, z2);
        int size = this.L0.size();
        for (int i = 0; i < size; i++) {
            ((vi0) this.L0.get(i)).l1(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x020f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0216  */
    /* JADX WARN: Code duplicated, block: B:123:0x021d A[LOOP:5: B:122:0x021b->B:123:0x021d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x02de  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:163:0x0320 A[PHI: r13 r19
  0x0320: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:149:0x02dc, B:158:0x0305, B:159:0x0307, B:161:0x030d] A[DONT_GENERATE, DONT_INLINE]
  0x0320: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:149:0x02dc, B:158:0x0305, B:159:0x0307, B:161:0x030d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:165:0x0324  */
    /* JADX WARN: Code duplicated, block: B:166:0x0327  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // defpackage.rg5
    public void o1() {
        int i;
        int i2;
        boolean z;
        int i3;
        ?? r18;
        char c;
        ?? S1;
        al2 al2Var;
        int i4;
        ?? U1;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i5;
        ?? r112;
        ?? r15;
        ?? r16;
        vi0$b vi0_b;
        vi0$b vi0_b2;
        ?? r6;
        vi0$b vi0_b3;
        int i6 = 0;
        this.f0 = 0;
        this.g0 = 0;
        this.h1 = false;
        this.i1 = false;
        int size = this.L0.size();
        int iMax3 = Math.max(0, U());
        int iMax4 = Math.max(0, v());
        vi0$b[] vi0_bArr = this.Z;
        boolean z2 = true;
        vi0$b vi0_b4 = vi0_bArr[1];
        vi0$b vi0_b5 = vi0_bArr[0];
        if (this.O0 == 0 && bn3.b(this.f1, 1)) {
            y11.h(this, E1());
            for (int i7 = 0; i7 < size; i7++) {
                vi0 vi0Var = (vi0) this.L0.get(i7);
                if (vi0Var.k0() && !(vi0Var instanceof cz1) && !(vi0Var instanceof kn) && !vi0Var.j0()) {
                    vi0$b vi0_bS = vi0Var.s(0);
                    vi0$b vi0_bS2 = vi0Var.s(1);
                    vi0$b vi0_b6 = vi0$b.MATCH_CONSTRAINT;
                    if (vi0_bS != vi0_b6 || vi0Var.w == 1 || vi0_bS2 != vi0_b6 || vi0Var.x == 1) {
                        N1(0, vi0Var, this.P0, new ep$a(), ep$a.k);
                    }
                }
            }
        }
        char c2 = 2;
        if (size <= 2 || !((vi0_b5 == (vi0_b3 = vi0$b.WRAP_CONTENT) || vi0_b4 == vi0_b3) && bn3.b(this.f1, DataUtil.SIZE_1K) && yy1.c(this, E1()))) {
            i = iMax4;
            i2 = iMax3;
            z = false;
        } else {
            if (vi0_b5 == vi0_b3) {
                if (iMax3 >= U() || iMax3 <= 0) {
                    iMax3 = U();
                } else {
                    g1(iMax3);
                    this.h1 = true;
                }
            }
            if (vi0_b4 == vi0_b3) {
                if (iMax4 >= v() || iMax4 <= 0) {
                    iMax4 = v();
                } else {
                    I0(iMax4);
                    this.i1 = true;
                }
            }
            i = iMax4;
            i2 = iMax3;
            z = true;
        }
        boolean z3 = O1(64) || O1(128);
        al2 al2Var2 = this.R0;
        al2Var2.h = false;
        al2Var2.i = false;
        if (this.f1 != 0 && z3) {
            al2Var2.i = true;
        }
        ArrayList arrayList = this.L0;
        vi0$b vi0_bY = y();
        vi0$b vi0_b7 = vi0$b.WRAP_CONTENT;
        boolean z4 = vi0_bY == vi0_b7 || R() == vi0_b7;
        P1();
        for (int i8 = 0; i8 < size; i8++) {
            vi0 vi0Var2 = (vi0) this.L0.get(i8);
            if (vi0Var2 instanceof rg5) {
                ((rg5) vi0Var2).o1();
            }
        }
        boolean zO1 = O1(64);
        ?? r17 = z;
        int i9 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i10 = i9 + 1;
            try {
                this.R0.D();
                P1();
                k(this.R0);
                int i11 = i6;
                while (i11 < size) {
                    i3 = i6;
                    try {
                        c = c2;
                        try {
                            ((vi0) this.L0.get(i11)).k(this.R0);
                            i11++;
                            i6 = i3;
                            c2 = c;
                        } catch (Exception e) {
                            e = e;
                            r18 = z2;
                            S1 = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            al2Var = this.R0;
                            if (S1 != 0) {
                                U1 = U1(al2Var, bn3.a);
                            } else {
                                m1(al2Var, zO1);
                                for (i4 = i3; i4 < size; i4++) {
                                    ((vi0) this.L0.get(i4)).m1(this.R0, zO1);
                                }
                                U1 = i3;
                            }
                            if (z4) {
                                r19 = U1 == true ? 1 : 0;
                            } else {
                                r19 = U1 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.m0, U());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > U()) {
                                g1(iMax);
                                this.Z[i3] = vi0$b.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.n0, v());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > v()) {
                                I0(iMax2);
                                this.Z[r18] = vi0$b.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                vi0_b = this.Z[i3];
                                vi0_b2 = vi0$b.WRAP_CONTENT;
                                if (vi0_b == vi0_b2) {
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.Z[r6] == vi0_b2) {
                                    i5 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i5 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i5 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i10 > i5) {
                                r16 = i3;
                            } else {
                                r16 = r112;
                            }
                            i9 = i10;
                            i6 = i3;
                            c2 = c;
                            z2 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        c = c2;
                    }
                }
                i3 = i6;
                c = c2;
                S1 = s1(this.R0);
                WeakReference weakReference = this.k1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z2;
                } else {
                    boolean z5 = z2;
                    try {
                        x1((ti0) this.k1.get(), this.R0.q(this.P));
                        this.k1 = null;
                        r18 = z5;
                    } catch (Exception e3) {
                        e = e3;
                        S1 = S1;
                        r18 = z5;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference weakReference2 = this.m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    w1((ti0) this.m1.get(), this.R0.q(this.R));
                    this.m1 = null;
                }
                WeakReference weakReference3 = this.l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    x1((ti0) this.l1.get(), this.R0.q(this.O));
                    this.l1 = null;
                }
                WeakReference weakReference4 = this.n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    w1((ti0) this.n1.get(), this.R0.q(this.Q));
                    this.n1 = null;
                }
                if (S1 != 0) {
                    this.R0.z();
                }
            } catch (Exception e4) {
                e = e4;
                i3 = i6;
                r18 = z2;
                c = c2;
                S1 = r113;
            }
            al2Var = this.R0;
            if (S1 != 0) {
                U1 = U1(al2Var, bn3.a);
            } else {
                m1(al2Var, zO1);
                while (i4 < size) {
                    ((vi0) this.L0.get(i4)).m1(this.R0, zO1);
                }
                U1 = i3;
            }
            if (z4 || i10 >= 8 || !bn3.a[c]) {
                r19 = U1 == true ? 1 : 0;
            } else {
                int i12 = i3;
                int iMax5 = i12;
                int iMax6 = iMax5;
                ?? r0 = U1;
                while (i12 < size) {
                    vi0 vi0Var3 = (vi0) this.L0.get(i12);
                    iMax5 = Math.max(iMax5, vi0Var3.f0 + vi0Var3.U());
                    iMax6 = Math.max(iMax6, vi0Var3.g0 + vi0Var3.v());
                    i12++;
                    r0 = r0 == true ? 1 : 0;
                }
                ?? r116 = r0;
                int iMax7 = Math.max(this.m0, iMax5);
                int iMax8 = Math.max(this.n0, iMax6);
                vi0$b vi0_b8 = vi0$b.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (vi0_b5 == vi0_b8) {
                    r17 = r17;
                    r19 = r116;
                    if (U() < iMax7) {
                        g1(iMax7);
                        this.Z[i3] = vi0_b8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (vi0_b4 == vi0_b8 && v() < iMax8) {
                    I0(iMax8);
                    this.Z[r18] = vi0_b8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.m0, U());
            r13 = r17;
            r110 = r19;
            if (iMax > U()) {
                g1(iMax);
                this.Z[i3] = vi0$b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.n0, v());
            r14 = r13;
            r111 = r110;
            if (iMax2 > v()) {
                I0(iMax2);
                this.Z[r18] = vi0$b.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                vi0_b = this.Z[i3];
                vi0_b2 = vi0$b.WRAP_CONTENT;
                if (vi0_b == vi0_b2 || i2 <= 0 || U() <= i2) {
                    r6 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r7 = r18;
                    this.h1 = r7;
                    this.Z[i3] = vi0$b.FIXED;
                    g1(i2);
                    boolean z6 = r7 == true ? 1 : 0;
                    r111 = z6 ? 1 : 0;
                    r6 = r7;
                    r14 = z6;
                }
                if (this.Z[r6] == vi0_b2 || i <= 0 || v() <= i) {
                    i5 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.i1 = r6;
                    this.Z[r6] = vi0$b.FIXED;
                    I0(i);
                    i5 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i5 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i10 > i5) {
                r16 = i3;
            } else {
                r16 = r112;
            }
            i9 = i10;
            i6 = i3;
            c2 = c;
            z2 = true;
            r17 = r15;
            r113 = r16;
        }
        int i13 = i6;
        this.L0 = arrayList;
        if (r17 != 0) {
            vi0$b[] vi0_bArr2 = this.Z;
            vi0_bArr2[i13] = vi0_b5;
            vi0_bArr2[1] = vi0_b4;
        }
        t0(this.R0.v());
    }

    @Override // defpackage.rg5, defpackage.vi0
    public void r0() {
        this.R0.D();
        this.S0 = 0;
        this.U0 = 0;
        this.T0 = 0;
        this.V0 = 0;
        this.g1 = false;
        super.r0();
    }

    public void r1(vi0 vi0Var, int i) {
        if (i == 0) {
            t1(vi0Var);
        } else if (i == 1) {
            y1(vi0Var);
        }
    }

    public boolean s1(al2 al2Var) {
        wi0 wi0Var;
        al2 al2Var2;
        boolean zO1 = O1(64);
        g(al2Var, zO1);
        int size = this.L0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            vi0 vi0Var = (vi0) this.L0.get(i);
            vi0Var.P0(0, false);
            vi0Var.P0(1, false);
            if (vi0Var instanceof kn) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                vi0 vi0Var2 = (vi0) this.L0.get(i2);
                if (vi0Var2 instanceof kn) {
                    ((kn) vi0Var2).u1();
                }
            }
        }
        this.o1.clear();
        for (int i3 = 0; i3 < size; i3++) {
            vi0 vi0Var3 = (vi0) this.L0.get(i3);
            if (vi0Var3.f()) {
                vi0Var3.g(al2Var, zO1);
            }
        }
        while (this.o1.size() > 0) {
            int size2 = this.o1.size();
            Iterator it = this.o1.iterator();
            if (it.hasNext()) {
                ch5.a((vi0) it.next());
                throw null;
            }
            if (size2 == this.o1.size()) {
                Iterator it2 = this.o1.iterator();
                while (it2.hasNext()) {
                    ((vi0) it2.next()).g(al2Var, zO1);
                }
                this.o1.clear();
            }
        }
        if (al2.r) {
            HashSet<vi0> hashSet = new HashSet();
            for (int i4 = 0; i4 < size; i4++) {
                vi0 vi0Var4 = (vi0) this.L0.get(i4);
                if (!vi0Var4.f()) {
                    hashSet.add(vi0Var4);
                }
            }
            wi0Var = this;
            al2Var2 = al2Var;
            wi0Var.e(this, al2Var2, hashSet, y() == vi0$b.WRAP_CONTENT ? 0 : 1, false);
            for (vi0 vi0Var5 : hashSet) {
                bn3.a(wi0Var, al2Var2, vi0Var5);
                vi0Var5.g(al2Var2, zO1);
            }
        } else {
            wi0Var = this;
            al2Var2 = al2Var;
            for (int i5 = 0; i5 < size; i5++) {
                vi0 vi0Var6 = (vi0) wi0Var.L0.get(i5);
                if (vi0Var6 instanceof wi0) {
                    vi0$b[] vi0_bArr = vi0Var6.Z;
                    vi0$b vi0_b = vi0_bArr[0];
                    vi0$b vi0_b2 = vi0_bArr[1];
                    vi0$b vi0_b3 = vi0$b.WRAP_CONTENT;
                    if (vi0_b == vi0_b3) {
                        vi0Var6.M0(vi0$b.FIXED);
                    }
                    if (vi0_b2 == vi0_b3) {
                        vi0Var6.c1(vi0$b.FIXED);
                    }
                    vi0Var6.g(al2Var2, zO1);
                    if (vi0_b == vi0_b3) {
                        vi0Var6.M0(vi0_b);
                    }
                    if (vi0_b2 == vi0_b3) {
                        vi0Var6.c1(vi0_b2);
                    }
                } else {
                    bn3.a(wi0Var, al2Var2, vi0Var6);
                    if (!vi0Var6.f()) {
                        vi0Var6.g(al2Var2, zO1);
                    }
                }
            }
        }
        if (wi0Var.W0 > 0) {
            l90.b(wi0Var, al2Var2, null, 0);
        }
        if (wi0Var.X0 > 0) {
            l90.b(wi0Var, al2Var2, null, 1);
        }
        return true;
    }

    public final void t1(vi0 vi0Var) {
        int i = this.W0 + 1;
        m90[] m90VarArr = this.Z0;
        if (i >= m90VarArr.length) {
            m90VarArr = (m90[]) Arrays.copyOf(m90VarArr, m90VarArr.length * 2);
            this.Z0 = m90VarArr;
        }
        m90VarArr[this.W0] = new m90(vi0Var, 0, K1());
        this.W0++;
    }

    public void u1(ti0 ti0Var) {
        WeakReference weakReference = this.n1;
        if (weakReference == null || weakReference.get() == null || ti0Var.d() > ((ti0) this.n1.get()).d()) {
            this.n1 = new WeakReference(ti0Var);
        }
    }

    public void v1(ti0 ti0Var) {
        WeakReference weakReference = this.l1;
        if (weakReference == null || weakReference.get() == null || ti0Var.d() > ((ti0) this.l1.get()).d()) {
            this.l1 = new WeakReference(ti0Var);
        }
    }

    public final void w1(ti0 ti0Var, wj4 wj4Var) {
        this.R0.h(wj4Var, this.R0.q(ti0Var), 0, 5);
    }

    public final void x1(ti0 ti0Var, wj4 wj4Var) {
        this.R0.h(this.R0.q(ti0Var), wj4Var, 0, 5);
    }

    public final void y1(vi0 vi0Var) {
        int i = this.X0 + 1;
        m90[] m90VarArr = this.Y0;
        if (i >= m90VarArr.length) {
            m90VarArr = (m90[]) Arrays.copyOf(m90VarArr, m90VarArr.length * 2);
            this.Y0 = m90VarArr;
        }
        m90VarArr[this.X0] = new m90(vi0Var, 1, K1());
        this.X0++;
    }

    public void z1(ti0 ti0Var) {
        WeakReference weakReference = this.m1;
        if (weakReference == null || weakReference.get() == null || ti0Var.d() > ((ti0) this.m1.get()).d()) {
            this.m1 = new WeakReference(ti0Var);
        }
    }
}
