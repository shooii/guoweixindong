package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class px0 {
    public wi0 a;
    public wi0 d;
    public boolean b = true;
    public boolean c = true;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public ep$b g = null;
    public ep$a h = new ep$a();
    public ArrayList i = new ArrayList();

    public px0(wi0 wi0Var) {
        this.a = wi0Var;
        this.d = wi0Var;
    }

    public final void a(qx0 qx0Var, int i, int i2, qx0 qx0Var2, ArrayList arrayList, j94 j94Var) {
        px0 px0Var;
        int i3;
        qx0 qx0Var3;
        ArrayList arrayList2;
        ug5 ug5Var = qx0Var.d;
        if (ug5Var.c == null) {
            wi0 wi0Var = this.a;
            if (ug5Var == wi0Var.e || ug5Var == wi0Var.f) {
                return;
            }
            if (j94Var == null) {
                j94Var = new j94(ug5Var, i2);
                arrayList.add(j94Var);
            }
            j94 j94Var2 = j94Var;
            ug5Var.c = j94Var2;
            j94Var2.a(ug5Var);
            for (mx0 mx0Var : ug5Var.h.k) {
                if (mx0Var instanceof qx0) {
                    px0Var = this;
                    i3 = i;
                    qx0Var3 = qx0Var2;
                    arrayList2 = arrayList;
                    px0Var.a((qx0) mx0Var, i3, 0, qx0Var3, arrayList2, j94Var2);
                } else {
                    px0Var = this;
                    i3 = i;
                    qx0Var3 = qx0Var2;
                    arrayList2 = arrayList;
                }
                this = px0Var;
                i = i3;
                qx0Var2 = qx0Var3;
                arrayList = arrayList2;
            }
            px0 px0Var2 = this;
            int i4 = i;
            qx0 qx0Var4 = qx0Var2;
            ArrayList arrayList3 = arrayList;
            for (mx0 mx0Var2 : ug5Var.i.k) {
                if (mx0Var2 instanceof qx0) {
                    px0Var2.a((qx0) mx0Var2, i4, 1, qx0Var4, arrayList3, j94Var2);
                }
            }
            if (i4 == 1 && (ug5Var instanceof f95)) {
                for (mx0 mx0Var3 : ((f95) ug5Var).k.k) {
                    if (mx0Var3 instanceof qx0) {
                        px0Var2.a((qx0) mx0Var3, i4, 2, qx0Var4, arrayList3, j94Var2);
                    }
                }
            }
            for (qx0 qx0Var5 : ug5Var.h.l) {
                if (qx0Var5 == qx0Var4) {
                    j94Var2.b = true;
                }
                px0Var2.a(qx0Var5, i4, 0, qx0Var4, arrayList3, j94Var2);
            }
            for (qx0 qx0Var6 : ug5Var.i.l) {
                if (qx0Var6 == qx0Var4) {
                    j94Var2.b = true;
                }
                px0Var2.a(qx0Var6, i4, 1, qx0Var4, arrayList3, j94Var2);
            }
            if (i4 == 1 && (ug5Var instanceof f95)) {
                Iterator it = ((f95) ug5Var).k.l.iterator();
                while (it.hasNext()) {
                    px0Var2.a((qx0) it.next(), i4, 2, qx0Var4, arrayList3, j94Var2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:122:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3 A[PHI: r3 r13 r17
  0x00d3: PHI (r3v19 vi0$b) = (r3v17 vi0$b), (r3v75 vi0$b) binds: [B:69:0x00cd, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00d3: PHI (r13v2 vi0$b) = (r13v1 vi0$b), (r13v6 vi0$b) binds: [B:69:0x00cd, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00d3: PHI (r17v2 float) = (r17v1 float), (r17v3 float) binds: [B:69:0x00cd, B:62:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(wi0 wi0Var) {
        float f;
        vi0$b vi0_b;
        vi0$b vi0_b2;
        vi0$b vi0_b3;
        vi0$b vi0_b4;
        vi0$b vi0_b5;
        vi0$b vi0_b6;
        vi0$b vi0_b7;
        vi0$b vi0_b8;
        ArrayList arrayList = wi0Var.L0;
        int size = arrayList.size();
        char c = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vi0 vi0Var = (vi0) obj;
            vi0$b[] vi0_bArr = vi0Var.Z;
            vi0$b vi0_b9 = vi0_bArr[c];
            vi0$b vi0_b10 = vi0_bArr[1];
            if (vi0Var.T() == 8) {
                vi0Var.a = true;
            } else {
                if (vi0Var.B < 1.0f && vi0_b9 == vi0$b.MATCH_CONSTRAINT) {
                    vi0Var.w = 2;
                }
                if (vi0Var.E < 1.0f && vi0_b10 == vi0$b.MATCH_CONSTRAINT) {
                    vi0Var.x = 2;
                }
                if (vi0Var.t() > BitmapDescriptorFactory.HUE_RED) {
                    vi0$b vi0_b11 = vi0$b.MATCH_CONSTRAINT;
                    if (vi0_b9 == vi0_b11 && (vi0_b10 == vi0$b.WRAP_CONTENT || vi0_b10 == vi0$b.FIXED)) {
                        vi0Var.w = 3;
                    } else if (vi0_b10 == vi0_b11 && (vi0_b9 == vi0$b.WRAP_CONTENT || vi0_b9 == vi0$b.FIXED)) {
                        vi0Var.x = 3;
                    } else if (vi0_b9 == vi0_b11 && vi0_b10 == vi0_b11) {
                        if (vi0Var.w == 0) {
                            vi0Var.w = 3;
                        }
                        if (vi0Var.x == 0) {
                            vi0Var.x = 3;
                        }
                    }
                }
                vi0$b vi0_b12 = vi0$b.MATCH_CONSTRAINT;
                if (vi0_b9 == vi0_b12 && vi0Var.w == 1 && (vi0Var.O.f == null || vi0Var.Q.f == null)) {
                    vi0_b9 = vi0$b.WRAP_CONTENT;
                }
                if (vi0_b10 == vi0_b12 && vi0Var.x == 1 && (vi0Var.P.f == null || vi0Var.R.f == null)) {
                    vi0_b10 = vi0$b.WRAP_CONTENT;
                }
                x32 x32Var = vi0Var.e;
                x32Var.d = vi0_b9;
                int i2 = vi0Var.w;
                x32Var.a = i2;
                f95 f95Var = vi0Var.f;
                f95Var.d = vi0_b10;
                int i3 = vi0Var.x;
                f95Var.a = i3;
                vi0$b vi0_b13 = vi0$b.MATCH_PARENT;
                char c2 = c;
                if (vi0_b9 != vi0_b13) {
                    vi0_b = vi0$b.FIXED;
                    f = 1.0f;
                    if (vi0_b9 != vi0_b && vi0_b9 != (vi0_b2 = vi0$b.WRAP_CONTENT)) {
                        if (vi0_b9 == vi0_b12 || !(vi0_b10 == vi0_b2 || vi0_b10 == vi0_b)) {
                            vi0$b vi0_b14 = vi0_b2;
                            vi0_b3 = vi0_b;
                            vi0_b4 = vi0_b12;
                            vi0_b5 = vi0_b14;
                            vi0_b6 = vi0_b10;
                        } else if (i2 == 3) {
                            if (vi0_b10 == vi0_b2) {
                                l(vi0Var, vi0_b2, 0, vi0_b2, 0);
                            }
                            int iV = vi0Var.v();
                            l(vi0Var, vi0_b, (int) ((iV * vi0Var.d0) + 0.5f), vi0_b, iV);
                            vi0Var.e.e.d(vi0Var.U());
                            vi0Var.f.e.d(vi0Var.v());
                            vi0Var.a = true;
                        } else {
                            vi0$b vi0_b15 = vi0_b2;
                            vi0_b3 = vi0_b;
                            vi0_b4 = vi0_b12;
                            vi0_b5 = vi0_b15;
                            if (i2 == 1) {
                                l(vi0Var, vi0_b5, 0, vi0_b10, 0);
                                vi0Var.e.e.m = vi0Var.U();
                            } else {
                                vi0_b6 = vi0_b10;
                                if (i2 == 2) {
                                    vi0$b vi0_b16 = wi0Var.Z[c2];
                                    if (vi0_b16 == vi0_b3 || vi0_b16 == vi0_b13) {
                                        l(vi0Var, vi0_b3, (int) ((vi0Var.B * wi0Var.U()) + 0.5f), vi0_b6, vi0Var.v());
                                        vi0Var.e.e.d(vi0Var.U());
                                        vi0Var.f.e.d(vi0Var.v());
                                        vi0Var.a = true;
                                    }
                                } else {
                                    ti0[] ti0VarArr = vi0Var.W;
                                    if (ti0VarArr[c2].f == null || ti0VarArr[1].f == null) {
                                        l(vi0Var, vi0_b5, 0, vi0_b6, 0);
                                        vi0Var.e.e.d(vi0Var.U());
                                        vi0Var.f.e.d(vi0Var.v());
                                        vi0Var.a = true;
                                    }
                                }
                            }
                        }
                        if (vi0_b6 == vi0_b4 || !(vi0_b9 == vi0_b5 || vi0_b9 == vi0_b3)) {
                            vi0_b7 = vi0_b5;
                            vi0_b8 = vi0_b9;
                        } else if (i3 == 3) {
                            if (vi0_b9 == vi0_b5) {
                                l(vi0Var, vi0_b5, 0, vi0_b5, 0);
                            }
                            int iU = vi0Var.U();
                            float f2 = vi0Var.d0;
                            if (vi0Var.u() == -1) {
                                f2 = f / f2;
                            }
                            l(vi0Var, vi0_b3, iU, vi0_b3, (int) ((iU * f2) + 0.5f));
                            vi0Var.e.e.d(vi0Var.U());
                            vi0Var.f.e.d(vi0Var.v());
                            vi0Var.a = true;
                        } else if (i3 == 1) {
                            l(vi0Var, vi0_b9, 0, vi0_b5, 0);
                            vi0Var.f.e.m = vi0Var.v();
                        } else {
                            vi0_b7 = vi0_b5;
                            vi0_b8 = vi0_b9;
                            if (i3 == 2) {
                                vi0$b vi0_b17 = wi0Var.Z[1];
                                if (vi0_b17 == vi0_b3 || vi0_b17 == vi0_b13) {
                                    l(vi0Var, vi0_b8, vi0Var.U(), vi0_b3, (int) ((vi0Var.E * wi0Var.v()) + 0.5f));
                                    vi0Var.e.e.d(vi0Var.U());
                                    vi0Var.f.e.d(vi0Var.v());
                                    vi0Var.a = true;
                                }
                            } else {
                                ti0[] ti0VarArr2 = vi0Var.W;
                                if (ti0VarArr2[2].f == null || ti0VarArr2[3].f == null) {
                                    l(vi0Var, vi0_b7, 0, vi0_b6, 0);
                                    vi0Var.e.e.d(vi0Var.U());
                                    vi0Var.f.e.d(vi0Var.v());
                                    vi0Var.a = true;
                                }
                            }
                        }
                        if (vi0_b8 == vi0_b4 && vi0_b6 == vi0_b4) {
                            if (i2 != 1 || i3 == 1) {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            } else if (i3 == 2 && i2 == 2) {
                                vi0$b[] vi0_bArr2 = wi0Var.Z;
                                if (vi0_bArr2[c2] == vi0_b3 && vi0_bArr2[1] == vi0_b3) {
                                    l(vi0Var, vi0_b3, (int) ((vi0Var.B * wi0Var.U()) + 0.5f), vi0_b3, (int) ((vi0Var.E * wi0Var.v()) + 0.5f));
                                    vi0Var.e.e.d(vi0Var.U());
                                    vi0Var.f.e.d(vi0Var.v());
                                    vi0Var.a = true;
                                }
                            }
                        }
                    }
                    c = c2;
                } else {
                    f = 1.0f;
                }
                if (vi0_b10 == vi0_b13 || vi0_b10 == (vi0_b = vi0$b.FIXED) || vi0_b10 == (vi0_b2 = vi0$b.WRAP_CONTENT)) {
                    vi0$b vi0_b18 = vi0_b10;
                    vi0$b vi0_b19 = vi0_b9;
                    int iU2 = vi0Var.U();
                    if (vi0_b19 == vi0_b13) {
                        iU2 = (wi0Var.U() - vi0Var.O.g) - vi0Var.Q.g;
                        vi0_b19 = vi0$b.FIXED;
                    }
                    int i4 = iU2;
                    int iV2 = vi0Var.v();
                    if (vi0_b18 == vi0_b13) {
                        iV2 = (wi0Var.v() - vi0Var.P.g) - vi0Var.R.g;
                        vi0_b18 = vi0$b.FIXED;
                    }
                    l(vi0Var, vi0_b19, i4, vi0_b18, iV2);
                    vi0Var.e.e.d(vi0Var.U());
                    vi0Var.f.e.d(vi0Var.v());
                    vi0Var.a = true;
                } else if (vi0_b9 == vi0_b12) {
                    vi0$b vi0_b110 = vi0_b2;
                    vi0_b3 = vi0_b;
                    vi0_b4 = vi0_b12;
                    vi0_b5 = vi0_b110;
                    vi0_b6 = vi0_b10;
                    if (vi0_b6 == vi0_b4) {
                        vi0_b7 = vi0_b5;
                        vi0_b8 = vi0_b9;
                        if (vi0_b8 == vi0_b4) {
                            if (i2 != 1) {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            } else {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            }
                        }
                    } else {
                        vi0_b7 = vi0_b5;
                        vi0_b8 = vi0_b9;
                        if (vi0_b8 == vi0_b4) {
                            if (i2 != 1) {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            } else {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            }
                        }
                    }
                } else {
                    vi0$b vi0_b111 = vi0_b2;
                    vi0_b3 = vi0_b;
                    vi0_b4 = vi0_b12;
                    vi0_b5 = vi0_b111;
                    vi0_b6 = vi0_b10;
                    if (vi0_b6 == vi0_b4) {
                        vi0_b7 = vi0_b5;
                        vi0_b8 = vi0_b9;
                        if (vi0_b8 == vi0_b4) {
                            if (i2 != 1) {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            } else {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            }
                        }
                    } else {
                        vi0_b7 = vi0_b5;
                        vi0_b8 = vi0_b9;
                        if (vi0_b8 == vi0_b4) {
                            if (i2 != 1) {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            } else {
                                l(vi0Var, vi0_b7, 0, vi0_b7, 0);
                                vi0Var.e.e.m = vi0Var.U();
                                vi0Var.f.e.m = vi0Var.v();
                            }
                        }
                    }
                }
                c = c2;
            }
        }
        return c;
    }

    public void c() {
        d(this.e);
        this.i.clear();
        j94.h = 0;
        i(this.a.e, 0, this.i);
        i(this.a.f, 1, this.i);
        this.b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.d.e.f();
        this.d.f.f();
        arrayList.add(this.d.e);
        arrayList.add(this.d.f);
        ArrayList arrayList2 = this.d.L0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            vi0 vi0Var = (vi0) obj;
            if (vi0Var instanceof cz1) {
                arrayList.add(new dz1(vi0Var));
            } else {
                if (vi0Var.g0()) {
                    if (vi0Var.c == null) {
                        vi0Var.c = new n90(vi0Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(vi0Var.c);
                } else {
                    arrayList.add(vi0Var.e);
                }
                if (vi0Var.i0()) {
                    if (vi0Var.d == null) {
                        vi0Var.d = new n90(vi0Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(vi0Var.d);
                } else {
                    arrayList.add(vi0Var.f);
                }
                if (vi0Var instanceof s02) {
                    arrayList.add(new r02(vi0Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ((ug5) obj2).f();
        }
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            ug5 ug5Var = (ug5) obj3;
            if (ug5Var.b != this.d) {
                ug5Var.d();
            }
        }
    }

    public final int e(wi0 wi0Var, int i) {
        int size = this.i.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, ((j94) this.i.get(i2)).b(wi0Var, i));
        }
        return (int) jMax;
    }

    public boolean f(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.b || this.c) {
            ArrayList arrayList = this.a.L0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vi0 vi0Var = (vi0) obj;
                vi0Var.l();
                vi0Var.a = false;
                vi0Var.e.r();
                vi0Var.f.q();
            }
            this.a.l();
            wi0 wi0Var = this.a;
            wi0Var.a = false;
            wi0Var.e.r();
            this.a.f.q();
            this.c = false;
        }
        if (b(this.d)) {
            return false;
        }
        this.a.i1(0);
        this.a.j1(0);
        vi0$b vi0_bS = this.a.s(0);
        vi0$b vi0_bS2 = this.a.s(1);
        if (this.b) {
            c();
        }
        int iV = this.a.V();
        int iW = this.a.W();
        this.a.e.h.d(iV);
        this.a.f.h.d(iW);
        m();
        vi0$b vi0_b = vi0$b.WRAP_CONTENT;
        if (vi0_bS == vi0_b || vi0_bS2 == vi0_b) {
            if (z) {
                ArrayList arrayList2 = this.e;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (!((ug5) obj2).m()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && vi0_bS == vi0$b.WRAP_CONTENT) {
                this.a.M0(vi0$b.FIXED);
                wi0 wi0Var2 = this.a;
                wi0Var2.g1(e(wi0Var2, 0));
                wi0 wi0Var3 = this.a;
                wi0Var3.e.e.d(wi0Var3.U());
            }
            if (z && vi0_bS2 == vi0$b.WRAP_CONTENT) {
                this.a.c1(vi0$b.FIXED);
                wi0 wi0Var4 = this.a;
                wi0Var4.I0(e(wi0Var4, 1));
                wi0 wi0Var5 = this.a;
                wi0Var5.f.e.d(wi0Var5.v());
            }
        }
        wi0 wi0Var6 = this.a;
        vi0$b vi0_b2 = wi0Var6.Z[0];
        vi0$b vi0_b3 = vi0$b.FIXED;
        if (vi0_b2 == vi0_b3 || vi0_b2 == vi0$b.MATCH_PARENT) {
            int iU = wi0Var6.U() + iV;
            this.a.e.i.d(iU);
            this.a.e.e.d(iU - iV);
            m();
            wi0 wi0Var7 = this.a;
            vi0$b vi0_b4 = wi0Var7.Z[1];
            if (vi0_b4 == vi0_b3 || vi0_b4 == vi0$b.MATCH_PARENT) {
                int iV2 = wi0Var7.v() + iW;
                this.a.f.i.d(iV2);
                this.a.f.e.d(iV2 - iW);
            }
            m();
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            ug5 ug5Var = (ug5) obj3;
            if (ug5Var.b != this.a || ug5Var.g) {
                ug5Var.e();
            }
        }
        ArrayList arrayList4 = this.e;
        int size4 = arrayList4.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj4 = arrayList4.get(i4);
            i4++;
            ug5 ug5Var2 = (ug5) obj4;
            if (z2 || ug5Var2.b != this.a) {
                if (!ug5Var2.h.j || ((!ug5Var2.i.j && !(ug5Var2 instanceof dz1)) || (!ug5Var2.e.j && !(ug5Var2 instanceof n90) && !(ug5Var2 instanceof dz1)))) {
                    this.a.M0(vi0_bS);
                    this.a.c1(vi0_bS2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.a.M0(vi0_bS);
        this.a.c1(vi0_bS2);
        return z3;
    }

    public boolean g(boolean z) {
        if (this.b) {
            ArrayList arrayList = this.a.L0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vi0 vi0Var = (vi0) obj;
                vi0Var.l();
                vi0Var.a = false;
                x32 x32Var = vi0Var.e;
                x32Var.e.j = false;
                x32Var.g = false;
                x32Var.r();
                f95 f95Var = vi0Var.f;
                f95Var.e.j = false;
                f95Var.g = false;
                f95Var.q();
            }
            this.a.l();
            wi0 wi0Var = this.a;
            wi0Var.a = false;
            x32 x32Var2 = wi0Var.e;
            x32Var2.e.j = false;
            x32Var2.g = false;
            x32Var2.r();
            f95 f95Var2 = this.a.f;
            f95Var2.e.j = false;
            f95Var2.g = false;
            f95Var2.q();
            c();
        }
        if (b(this.d)) {
            return false;
        }
        this.a.i1(0);
        this.a.j1(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    public boolean h(boolean z, int i) {
        boolean z2;
        vi0$b vi0_b;
        boolean z3 = false;
        vi0$b vi0_bS = this.a.s(0);
        vi0$b vi0_bS2 = this.a.s(1);
        int iV = this.a.V();
        int iW = this.a.W();
        if (z && (vi0_bS == (vi0_b = vi0$b.WRAP_CONTENT) || vi0_bS2 == vi0_b)) {
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ug5 ug5Var = (ug5) obj;
                if (ug5Var.f == i && !ug5Var.m()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && vi0_bS == vi0$b.WRAP_CONTENT) {
                    this.a.M0(vi0$b.FIXED);
                    wi0 wi0Var = this.a;
                    wi0Var.g1(e(wi0Var, 0));
                    wi0 wi0Var2 = this.a;
                    wi0Var2.e.e.d(wi0Var2.U());
                }
            } else if (z && vi0_bS2 == vi0$b.WRAP_CONTENT) {
                this.a.c1(vi0$b.FIXED);
                wi0 wi0Var3 = this.a;
                wi0Var3.I0(e(wi0Var3, 1));
                wi0 wi0Var4 = this.a;
                wi0Var4.f.e.d(wi0Var4.v());
            }
        }
        wi0 wi0Var5 = this.a;
        if (i == 0) {
            vi0$b vi0_b2 = wi0Var5.Z[0];
            if (vi0_b2 == vi0$b.FIXED || vi0_b2 == vi0$b.MATCH_PARENT) {
                int iU = wi0Var5.U() + iV;
                this.a.e.i.d(iU);
                this.a.e.e.d(iU - iV);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            vi0$b vi0_b3 = wi0Var5.Z[1];
            if (vi0_b3 == vi0$b.FIXED || vi0_b3 == vi0$b.MATCH_PARENT) {
                int iV2 = wi0Var5.v() + iW;
                this.a.f.i.d(iV2);
                this.a.f.e.d(iV2 - iW);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        m();
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ug5 ug5Var2 = (ug5) obj2;
            if (ug5Var2.f == i && (ug5Var2.b != this.a || ug5Var2.g)) {
                ug5Var2.e();
            }
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            ug5 ug5Var3 = (ug5) obj3;
            if (ug5Var3.f == i && (z2 || ug5Var3.b != this.a)) {
                if (!ug5Var3.h.j || !ug5Var3.i.j || (!(ug5Var3 instanceof n90) && !ug5Var3.e.j)) {
                    this.a.M0(vi0_bS);
                    this.a.c1(vi0_bS2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.a.M0(vi0_bS);
        this.a.c1(vi0_bS2);
        return z3;
    }

    public final void i(ug5 ug5Var, int i, ArrayList arrayList) {
        for (mx0 mx0Var : ug5Var.h.k) {
            if (mx0Var instanceof qx0) {
                a((qx0) mx0Var, i, 0, ug5Var.i, arrayList, null);
            } else if (mx0Var instanceof ug5) {
                a(((ug5) mx0Var).h, i, 0, ug5Var.i, arrayList, null);
            }
        }
        for (mx0 mx0Var2 : ug5Var.i.k) {
            if (mx0Var2 instanceof qx0) {
                a((qx0) mx0Var2, i, 1, ug5Var.h, arrayList, null);
            } else if (mx0Var2 instanceof ug5) {
                a(((ug5) mx0Var2).i, i, 1, ug5Var.h, arrayList, null);
            }
        }
        int i2 = i;
        if (i2 == 1) {
            for (mx0 mx0Var3 : ((f95) ug5Var).k.k) {
                if (mx0Var3 instanceof qx0) {
                    a((qx0) mx0Var3, i2, 2, null, arrayList, null);
                }
                i2 = i;
            }
        }
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public final void l(vi0 vi0Var, vi0$b vi0_b, int i, vi0$b vi0_b2, int i2) {
        ep$a ep_a = this.h;
        ep_a.a = vi0_b;
        ep_a.b = vi0_b2;
        ep_a.c = i;
        ep_a.d = i2;
        this.g.b(vi0Var, ep_a);
        vi0Var.g1(this.h.e);
        vi0Var.I0(this.h.f);
        vi0Var.H0(this.h.h);
        vi0Var.x0(this.h.g);
    }

    public void m() {
        px0 px0Var;
        w11 w11Var;
        ArrayList arrayList = this.a.L0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vi0 vi0Var = (vi0) obj;
            if (!vi0Var.a) {
                vi0$b[] vi0_bArr = vi0Var.Z;
                vi0$b vi0_b = vi0_bArr[0];
                vi0$b vi0_b2 = vi0_bArr[1];
                int i2 = vi0Var.w;
                int i3 = vi0Var.x;
                vi0$b vi0_b3 = vi0$b.WRAP_CONTENT;
                boolean z = vi0_b == vi0_b3 || (vi0_b == vi0$b.MATCH_CONSTRAINT && i2 == 1);
                boolean z2 = vi0_b2 == vi0_b3 || (vi0_b2 == vi0$b.MATCH_CONSTRAINT && i3 == 1);
                w11 w11Var2 = vi0Var.e.e;
                boolean z3 = w11Var2.j;
                w11 w11Var3 = vi0Var.f.e;
                boolean z4 = w11Var3.j;
                if (z3 && z4) {
                    vi0$b vi0_b4 = vi0$b.FIXED;
                    px0Var = this;
                    px0Var.l(vi0Var, vi0_b4, w11Var2.g, vi0_b4, w11Var3.g);
                    vi0Var.a = true;
                } else {
                    if (z3 && z2) {
                        this.l(vi0Var, vi0$b.FIXED, w11Var2.g, vi0_b3, w11Var3.g);
                        vi0$b vi0_b5 = vi0$b.MATCH_CONSTRAINT;
                        f95 f95Var = vi0Var.f;
                        if (vi0_b2 == vi0_b5) {
                            f95Var.e.m = vi0Var.v();
                        } else {
                            f95Var.e.d(vi0Var.v());
                            vi0Var.a = true;
                        }
                    } else if (z4 && z) {
                        px0Var = this;
                        px0Var.l(vi0Var, vi0_b3, w11Var2.g, vi0$b.FIXED, w11Var3.g);
                        vi0$b vi0_b6 = vi0$b.MATCH_CONSTRAINT;
                        x32 x32Var = vi0Var.e;
                        if (vi0_b == vi0_b6) {
                            x32Var.e.m = vi0Var.U();
                        } else {
                            x32Var.e.d(vi0Var.U());
                            vi0Var.a = true;
                        }
                    }
                    px0Var = this;
                }
                if (vi0Var.a && (w11Var = vi0Var.f.l) != null) {
                    w11Var.d(vi0Var.n());
                }
                this = px0Var;
            }
        }
    }

    public void n(ep$b ep_b) {
        this.g = ep_b;
    }
}
