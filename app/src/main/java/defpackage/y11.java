package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class y11 {
    public static ep$a a = new ep$a();
    public static int b = 0;
    public static int c = 0;

    public static boolean a(int i, vi0 vi0Var) {
        vi0$b vi0_b;
        vi0$b vi0_b2;
        vi0$b vi0_bY = vi0Var.y();
        vi0$b vi0_bR = vi0Var.R();
        wi0 wi0Var = vi0Var.I() != null ? (wi0) vi0Var.I() : null;
        if (wi0Var != null) {
            wi0Var.y();
            vi0$b vi0_b3 = vi0$b.FIXED;
        }
        if (wi0Var != null) {
            wi0Var.R();
            vi0$b vi0_b4 = vi0$b.FIXED;
        }
        vi0$b vi0_b5 = vi0$b.FIXED;
        boolean z = vi0_bY == vi0_b5 || vi0Var.l0() || vi0_bY == vi0$b.WRAP_CONTENT || (vi0_bY == (vi0_b2 = vi0$b.MATCH_CONSTRAINT) && vi0Var.w == 0 && vi0Var.d0 == BitmapDescriptorFactory.HUE_RED && vi0Var.Y(0)) || (vi0_bY == vi0_b2 && vi0Var.w == 1 && vi0Var.b0(0, vi0Var.U()));
        boolean z2 = vi0_bR == vi0_b5 || vi0Var.m0() || vi0_bR == vi0$b.WRAP_CONTENT || (vi0_bR == (vi0_b = vi0$b.MATCH_CONSTRAINT) && vi0Var.x == 0 && vi0Var.d0 == BitmapDescriptorFactory.HUE_RED && vi0Var.Y(1)) || (vi0_bR == vi0_b && vi0Var.x == 1 && vi0Var.b0(1, vi0Var.v()));
        if (vi0Var.d0 <= BitmapDescriptorFactory.HUE_RED || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void b(int i, vi0 vi0Var, ep$b ep_b, boolean z) {
        ti0 ti0Var;
        ti0 ti0Var2;
        ti0 ti0Var3;
        ti0 ti0Var4;
        if (vi0Var.e0()) {
            return;
        }
        boolean z2 = true;
        b++;
        if (!(vi0Var instanceof wi0) && vi0Var.k0()) {
            int i2 = i + 1;
            if (a(i2, vi0Var)) {
                wi0.N1(i2, vi0Var, ep_b, new ep$a(), ep$a.k);
            }
        }
        ti0 ti0VarM = vi0Var.m(ti0$b.LEFT);
        ti0 ti0VarM2 = vi0Var.m(ti0$b.RIGHT);
        int iD = ti0VarM.d();
        int iD2 = ti0VarM2.d();
        if (ti0VarM.c() != null && ti0VarM.m()) {
            for (ti0 ti0Var5 : ti0VarM.c()) {
                vi0 vi0Var2 = ti0Var5.d;
                int i3 = i + 1;
                boolean zA = a(i3, vi0Var2);
                if (vi0Var2.k0() && zA) {
                    wi0.N1(i3, vi0Var2, ep_b, new ep$a(), ep$a.k);
                }
                boolean z3 = ((ti0Var5 == vi0Var2.O && (ti0Var4 = vi0Var2.Q.f) != null && ti0Var4.m()) || (ti0Var5 == vi0Var2.Q && (ti0Var3 = vi0Var2.O.f) != null && ti0Var3.m())) ? z2 : false;
                vi0$b vi0_bY = vi0Var2.y();
                vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
                if (vi0_bY != vi0_b || zA) {
                    if (!vi0Var2.k0()) {
                        ti0 ti0Var6 = vi0Var2.O;
                        if (ti0Var5 == ti0Var6 && vi0Var2.Q.f == null) {
                            int iE = ti0Var6.e() + iD;
                            vi0Var2.C0(iE, vi0Var2.U() + iE);
                            b(i3, vi0Var2, ep_b, z);
                        } else {
                            ti0 ti0Var7 = vi0Var2.Q;
                            if (ti0Var5 == ti0Var7 && ti0Var6.f == null) {
                                int iE2 = iD - ti0Var7.e();
                                vi0Var2.C0(iE2 - vi0Var2.U(), iE2);
                                b(i3, vi0Var2, ep_b, z);
                            } else if (z3 && !vi0Var2.g0()) {
                                d(i3, ep_b, vi0Var2, z);
                            }
                        }
                    }
                } else if (vi0Var2.y() == vi0_b && vi0Var2.A >= 0 && vi0Var2.z >= 0 && ((vi0Var2.T() == 8 || (vi0Var2.w == 0 && vi0Var2.t() == BitmapDescriptorFactory.HUE_RED)) && !vi0Var2.g0() && !vi0Var2.j0() && z3 && !vi0Var2.g0())) {
                    e(i3, vi0Var, ep_b, vi0Var2, z);
                }
                z2 = z2;
            }
        }
        boolean z4 = z2;
        if (vi0Var instanceof cz1) {
            return;
        }
        if (ti0VarM2.c() != null && ti0VarM2.m()) {
            for (ti0 ti0Var8 : ti0VarM2.c()) {
                vi0 vi0Var3 = ti0Var8.d;
                int i4 = i + 1;
                boolean zA2 = a(i4, vi0Var3);
                if (vi0Var3.k0() && zA2) {
                    wi0.N1(i4, vi0Var3, ep_b, new ep$a(), ep$a.k);
                }
                boolean z5 = ((ti0Var8 == vi0Var3.O && (ti0Var2 = vi0Var3.Q.f) != null && ti0Var2.m()) || (ti0Var8 == vi0Var3.Q && (ti0Var = vi0Var3.O.f) != null && ti0Var.m())) ? z4 : false;
                vi0$b vi0_bY2 = vi0Var3.y();
                vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
                if (vi0_bY2 != vi0_b2 || zA2) {
                    if (!vi0Var3.k0()) {
                        ti0 ti0Var9 = vi0Var3.O;
                        if (ti0Var8 == ti0Var9 && vi0Var3.Q.f == null) {
                            int iE3 = ti0Var9.e() + iD2;
                            vi0Var3.C0(iE3, vi0Var3.U() + iE3);
                            b(i4, vi0Var3, ep_b, z);
                        } else {
                            ti0 ti0Var10 = vi0Var3.Q;
                            if (ti0Var8 == ti0Var10 && ti0Var9.f == null) {
                                int iE4 = iD2 - ti0Var10.e();
                                vi0Var3.C0(iE4 - vi0Var3.U(), iE4);
                                b(i4, vi0Var3, ep_b, z);
                            } else if (z5 && !vi0Var3.g0()) {
                                d(i4, ep_b, vi0Var3, z);
                            }
                        }
                    }
                } else if (vi0Var3.y() == vi0_b2 && vi0Var3.A >= 0 && vi0Var3.z >= 0 && (vi0Var3.T() == 8 || (vi0Var3.w == 0 && vi0Var3.t() == BitmapDescriptorFactory.HUE_RED))) {
                    if (!vi0Var3.g0() && !vi0Var3.j0() && z5 && !vi0Var3.g0()) {
                        e(i4, vi0Var, ep_b, vi0Var3, z);
                    }
                }
            }
        }
        vi0Var.o0();
    }

    public static void c(int i, kn knVar, ep$b ep_b, int i2, boolean z) {
        if (knVar.p1()) {
            if (i2 == 0) {
                b(i + 1, knVar, ep_b, z);
            } else {
                i(i + 1, knVar, ep_b);
            }
        }
    }

    public static void d(int i, ep$b ep_b, vi0 vi0Var, boolean z) {
        float fW = vi0Var.w();
        int iD = vi0Var.O.f.d();
        int iD2 = vi0Var.Q.f.d();
        int iE = vi0Var.O.e() + iD;
        int iE2 = iD2 - vi0Var.Q.e();
        if (iD == iD2) {
            fW = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iU = vi0Var.U();
        int i2 = (iD2 - iD) - iU;
        if (iD > iD2) {
            i2 = (iD - iD2) - iU;
        }
        int i3 = ((int) (i2 > 0 ? (fW * i2) + 0.5f : fW * i2)) + iD;
        int i4 = i3 + iU;
        if (iD > iD2) {
            i4 = i3 - iU;
        }
        vi0Var.C0(i3, i4);
        b(i + 1, vi0Var, ep_b, z);
    }

    public static void e(int i, vi0 vi0Var, ep$b ep_b, vi0 vi0Var2, boolean z) {
        float fW = vi0Var2.w();
        int iD = vi0Var2.O.f.d() + vi0Var2.O.e();
        int iD2 = vi0Var2.Q.f.d() - vi0Var2.Q.e();
        if (iD2 >= iD) {
            int iU = vi0Var2.U();
            if (vi0Var2.T() != 8) {
                int i2 = vi0Var2.w;
                if (i2 == 2) {
                    iU = (int) (vi0Var2.w() * 0.5f * (vi0Var instanceof wi0 ? vi0Var.U() : vi0Var.I().U()));
                } else if (i2 == 0) {
                    iU = iD2 - iD;
                }
                iU = Math.max(vi0Var2.z, iU);
                int i3 = vi0Var2.A;
                if (i3 > 0) {
                    iU = Math.min(i3, iU);
                }
            }
            int i4 = iD + ((int) ((fW * ((iD2 - iD) - iU)) + 0.5f));
            vi0Var2.C0(i4, iU + i4);
            b(i + 1, vi0Var2, ep_b, z);
        }
    }

    public static void f(int i, ep$b ep_b, vi0 vi0Var) {
        float fP = vi0Var.P();
        int iD = vi0Var.P.f.d();
        int iD2 = vi0Var.R.f.d();
        int iE = vi0Var.P.e() + iD;
        int iE2 = iD2 - vi0Var.R.e();
        if (iD == iD2) {
            fP = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iV = vi0Var.v();
        int i2 = (iD2 - iD) - iV;
        if (iD > iD2) {
            i2 = (iD - iD2) - iV;
        }
        int i3 = (int) (i2 > 0 ? (fP * i2) + 0.5f : fP * i2);
        int i4 = iD + i3;
        int i5 = i4 + iV;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iV;
        }
        vi0Var.F0(i4, i5);
        i(i + 1, vi0Var, ep_b);
    }

    public static void g(int i, vi0 vi0Var, ep$b ep_b, vi0 vi0Var2) {
        float fP = vi0Var2.P();
        int iD = vi0Var2.P.f.d() + vi0Var2.P.e();
        int iD2 = vi0Var2.R.f.d() - vi0Var2.R.e();
        if (iD2 >= iD) {
            int iV = vi0Var2.v();
            if (vi0Var2.T() != 8) {
                int i2 = vi0Var2.x;
                if (i2 == 2) {
                    iV = (int) (fP * 0.5f * (vi0Var instanceof wi0 ? vi0Var.v() : vi0Var.I().v()));
                } else if (i2 == 0) {
                    iV = iD2 - iD;
                }
                iV = Math.max(vi0Var2.C, iV);
                int i3 = vi0Var2.D;
                if (i3 > 0) {
                    iV = Math.min(i3, iV);
                }
            }
            int i4 = iD + ((int) ((fP * ((iD2 - iD) - iV)) + 0.5f));
            vi0Var2.F0(i4, iV + i4);
            i(i + 1, vi0Var2, ep_b);
        }
    }

    public static void h(wi0 wi0Var, ep$b ep_b) {
        vi0$b vi0_bY = wi0Var.y();
        vi0$b vi0_bR = wi0Var.R();
        b = 0;
        c = 0;
        wi0Var.s0();
        ArrayList arrayListN1 = wi0Var.n1();
        int size = arrayListN1.size();
        for (int i = 0; i < size; i++) {
            ((vi0) arrayListN1.get(i)).s0();
        }
        boolean zK1 = wi0Var.K1();
        if (vi0_bY == vi0$b.FIXED) {
            wi0Var.C0(0, wi0Var.U());
        } else {
            wi0Var.D0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            vi0 vi0Var = (vi0) arrayListN1.get(i2);
            if (vi0Var instanceof cz1) {
                cz1 cz1Var = (cz1) vi0Var;
                if (cz1Var.o1() == 1) {
                    if (cz1Var.p1() != -1) {
                        cz1Var.s1(cz1Var.p1());
                    } else if (cz1Var.q1() != -1 && wi0Var.l0()) {
                        cz1Var.s1(wi0Var.U() - cz1Var.q1());
                    } else if (wi0Var.l0()) {
                        cz1Var.s1((int) ((cz1Var.r1() * wi0Var.U()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((vi0Var instanceof kn) && ((kn) vi0Var).t1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                vi0 vi0Var2 = (vi0) arrayListN1.get(i3);
                if (vi0Var2 instanceof cz1) {
                    cz1 cz1Var2 = (cz1) vi0Var2;
                    if (cz1Var2.o1() == 1) {
                        b(0, cz1Var2, ep_b, zK1);
                    }
                }
            }
        }
        b(0, wi0Var, ep_b, zK1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                vi0 vi0Var3 = (vi0) arrayListN1.get(i4);
                if (vi0Var3 instanceof kn) {
                    kn knVar = (kn) vi0Var3;
                    if (knVar.t1() == 0) {
                        c(0, knVar, ep_b, 0, zK1);
                    }
                }
            }
        }
        if (vi0_bR == vi0$b.FIXED) {
            wi0Var.F0(0, wi0Var.v());
        } else {
            wi0Var.E0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            vi0 vi0Var4 = (vi0) arrayListN1.get(i5);
            if (vi0Var4 instanceof cz1) {
                cz1 cz1Var3 = (cz1) vi0Var4;
                if (cz1Var3.o1() == 0) {
                    if (cz1Var3.p1() != -1) {
                        cz1Var3.s1(cz1Var3.p1());
                    } else if (cz1Var3.q1() != -1 && wi0Var.m0()) {
                        cz1Var3.s1(wi0Var.v() - cz1Var3.q1());
                    } else if (wi0Var.m0()) {
                        cz1Var3.s1((int) ((cz1Var3.r1() * wi0Var.v()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((vi0Var4 instanceof kn) && ((kn) vi0Var4).t1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                vi0 vi0Var5 = (vi0) arrayListN1.get(i6);
                if (vi0Var5 instanceof cz1) {
                    cz1 cz1Var4 = (cz1) vi0Var5;
                    if (cz1Var4.o1() == 0) {
                        i(1, cz1Var4, ep_b);
                    }
                }
            }
        }
        i(0, wi0Var, ep_b);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                vi0 vi0Var6 = (vi0) arrayListN1.get(i7);
                if (vi0Var6 instanceof kn) {
                    kn knVar2 = (kn) vi0Var6;
                    if (knVar2.t1() == 1) {
                        c(0, knVar2, ep_b, 1, zK1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            vi0 vi0Var7 = (vi0) arrayListN1.get(i8);
            if (vi0Var7.k0() && a(0, vi0Var7)) {
                wi0.N1(0, vi0Var7, ep_b, a, ep$a.k);
                if (!(vi0Var7 instanceof cz1)) {
                    b(0, vi0Var7, ep_b, zK1);
                    i(0, vi0Var7, ep_b);
                } else if (((cz1) vi0Var7).o1() == 0) {
                    i(0, vi0Var7, ep_b);
                } else {
                    b(0, vi0Var7, ep_b, zK1);
                }
            }
        }
    }

    public static void i(int i, vi0 vi0Var, ep$b ep_b) {
        ti0 ti0Var;
        ti0 ti0Var2;
        ti0 ti0Var3;
        ti0 ti0Var4;
        if (vi0Var.n0()) {
            return;
        }
        boolean z = true;
        c++;
        if (!(vi0Var instanceof wi0) && vi0Var.k0()) {
            int i2 = i + 1;
            if (a(i2, vi0Var)) {
                wi0.N1(i2, vi0Var, ep_b, new ep$a(), ep$a.k);
            }
        }
        ti0 ti0VarM = vi0Var.m(ti0$b.TOP);
        ti0 ti0VarM2 = vi0Var.m(ti0$b.BOTTOM);
        int iD = ti0VarM.d();
        int iD2 = ti0VarM2.d();
        if (ti0VarM.c() != null && ti0VarM.m()) {
            for (ti0 ti0Var5 : ti0VarM.c()) {
                vi0 vi0Var2 = ti0Var5.d;
                int i3 = i + 1;
                boolean zA = a(i3, vi0Var2);
                if (vi0Var2.k0() && zA) {
                    wi0.N1(i3, vi0Var2, ep_b, new ep$a(), ep$a.k);
                }
                boolean z2 = ((ti0Var5 == vi0Var2.P && (ti0Var4 = vi0Var2.R.f) != null && ti0Var4.m()) || (ti0Var5 == vi0Var2.R && (ti0Var3 = vi0Var2.P.f) != null && ti0Var3.m())) ? z : false;
                vi0$b vi0_bR = vi0Var2.R();
                boolean z3 = z;
                vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
                if (vi0_bR != vi0_b || zA) {
                    if (!vi0Var2.k0()) {
                        ti0 ti0Var6 = vi0Var2.P;
                        if (ti0Var5 == ti0Var6 && vi0Var2.R.f == null) {
                            int iE = ti0Var6.e() + iD;
                            vi0Var2.F0(iE, vi0Var2.v() + iE);
                            i(i3, vi0Var2, ep_b);
                        } else {
                            ti0 ti0Var7 = vi0Var2.R;
                            if (ti0Var5 == ti0Var7 && ti0Var6.f == null) {
                                int iE2 = iD - ti0Var7.e();
                                vi0Var2.F0(iE2 - vi0Var2.v(), iE2);
                                i(i3, vi0Var2, ep_b);
                            } else if (z2 && !vi0Var2.i0()) {
                                f(i3, ep_b, vi0Var2);
                            }
                        }
                    }
                } else if (vi0Var2.R() == vi0_b && vi0Var2.D >= 0 && vi0Var2.C >= 0 && ((vi0Var2.T() == 8 || (vi0Var2.x == 0 && vi0Var2.t() == BitmapDescriptorFactory.HUE_RED)) && !vi0Var2.i0() && !vi0Var2.j0() && z2 && !vi0Var2.i0())) {
                    g(i3, vi0Var, ep_b, vi0Var2);
                }
                z = z3;
            }
        }
        boolean z4 = z;
        if (vi0Var instanceof cz1) {
            return;
        }
        if (ti0VarM2.c() != null && ti0VarM2.m()) {
            for (ti0 ti0Var8 : ti0VarM2.c()) {
                vi0 vi0Var3 = ti0Var8.d;
                int i4 = i + 1;
                boolean zA2 = a(i4, vi0Var3);
                if (vi0Var3.k0() && zA2) {
                    wi0.N1(i4, vi0Var3, ep_b, new ep$a(), ep$a.k);
                }
                boolean z5 = ((ti0Var8 == vi0Var3.P && (ti0Var2 = vi0Var3.R.f) != null && ti0Var2.m()) || (ti0Var8 == vi0Var3.R && (ti0Var = vi0Var3.P.f) != null && ti0Var.m())) ? z4 : false;
                vi0$b vi0_bR2 = vi0Var3.R();
                vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
                if (vi0_bR2 != vi0_b2 || zA2) {
                    if (!vi0Var3.k0()) {
                        ti0 ti0Var9 = vi0Var3.P;
                        if (ti0Var8 == ti0Var9 && vi0Var3.R.f == null) {
                            int iE3 = ti0Var9.e() + iD2;
                            vi0Var3.F0(iE3, vi0Var3.v() + iE3);
                            i(i4, vi0Var3, ep_b);
                        } else {
                            ti0 ti0Var10 = vi0Var3.R;
                            if (ti0Var8 == ti0Var10 && ti0Var9.f == null) {
                                int iE4 = iD2 - ti0Var10.e();
                                vi0Var3.F0(iE4 - vi0Var3.v(), iE4);
                                i(i4, vi0Var3, ep_b);
                            } else if (z5 && !vi0Var3.i0()) {
                                f(i4, ep_b, vi0Var3);
                            }
                        }
                    }
                } else if (vi0Var3.R() == vi0_b2 && vi0Var3.D >= 0 && vi0Var3.C >= 0 && (vi0Var3.T() == 8 || (vi0Var3.x == 0 && vi0Var3.t() == BitmapDescriptorFactory.HUE_RED))) {
                    if (!vi0Var3.i0() && !vi0Var3.j0() && z5 && !vi0Var3.i0()) {
                        g(i4, vi0Var, ep_b, vi0Var3);
                    }
                }
            }
        }
        ti0 ti0VarM3 = vi0Var.m(ti0$b.BASELINE);
        if (ti0VarM3.c() != null && ti0VarM3.m()) {
            int iD3 = ti0VarM3.d();
            for (ti0 ti0Var11 : ti0VarM3.c()) {
                vi0 vi0Var4 = ti0Var11.d;
                int i5 = i + 1;
                boolean zA3 = a(i5, vi0Var4);
                if (vi0Var4.k0() && zA3) {
                    wi0.N1(i5, vi0Var4, ep_b, new ep$a(), ep$a.k);
                }
                if (vi0Var4.R() != vi0$b.MATCH_CONSTRAINT || zA3) {
                    if (!vi0Var4.k0() && ti0Var11 == vi0Var4.S) {
                        vi0Var4.B0(ti0Var11.e() + iD3);
                        i(i5, vi0Var4, ep_b);
                    }
                }
            }
        }
        vi0Var.p0();
    }
}
