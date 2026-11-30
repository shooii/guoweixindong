package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l90 {
    /* JADX WARN: Code duplicated, block: B:101:0x0167  */
    /* JADX WARN: Code duplicated, block: B:103:0x016d  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:219:0x0384  */
    /* JADX WARN: Code duplicated, block: B:290:0x04af  */
    /* JADX WARN: Code duplicated, block: B:293:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:294:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:297:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:298:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:300:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:302:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:305:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:318:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [al2] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [al2] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [vi0] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [wj4] */
    public static void a(wi0 wi0Var, al2 al2Var, int i, int i2, m90 m90Var) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        ?? r0;
        ti0 ti0Var;
        wj4 wj4Var;
        wj4 wj4Var2;
        int i3;
        ti0 ti0Var2;
        wj4 wj4Var3;
        int i4;
        ti0[] ti0VarArr;
        int i5;
        ti0 ti0Var3;
        ti0 ti0Var4;
        wj4 wj4Var4;
        ti0 ti0Var5;
        Object obj;
        int size;
        ti0 ti0Var6;
        int i6;
        int i7 = i;
        vi0 vi0Var = m90Var.a;
        vi0 vi0Var2 = m90Var.c;
        vi0 vi0Var3 = m90Var.b;
        vi0 vi0Var4 = m90Var.d;
        vi0 vi0Var5 = m90Var.e;
        float f2 = m90Var.k;
        boolean z4 = wi0Var.Z[i7] == vi0$b.WRAP_CONTENT;
        if (i7 == 0) {
            int i8 = vi0Var5.z0;
            z = i8 == 0;
            z2 = i8 == 1;
            if (i8 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i9 = vi0Var5.A0;
            z = i9 == 0;
            z2 = i9 == 1;
            if (i9 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        ?? r14 = vi0Var;
        boolean z5 = false;
        while (true) {
            f = f2;
            Object obj2 = null;
            if (z5) {
                break;
            }
            ti0 ti0Var7 = r14.W[i2];
            int i10 = z3 ? 1 : 4;
            int iE = ti0Var7.e();
            vi0$b vi0_b = r14.Z[i7];
            boolean z6 = z4;
            vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
            boolean z7 = vi0_b == vi0_b2 && r14.y[i7] == 0;
            boolean z8 = z3;
            ti0 ti0Var8 = ti0Var7.f;
            if (ti0Var8 != null && r14 != vi0Var) {
                iE += ti0Var8.e();
            }
            int i11 = iE;
            if (z8 && r14 != vi0Var && r14 != vi0Var3) {
                i10 = 8;
            }
            boolean z9 = z7;
            ti0 ti0Var9 = ti0Var7.f;
            boolean z10 = z5;
            if (ti0Var9 != null) {
                wj4 wj4Var5 = ti0Var7.i;
                if (r14 == vi0Var3) {
                    al2Var.h(wj4Var5, ti0Var9.i, i11, 6);
                } else {
                    al2Var.h(wj4Var5, ti0Var9.i, i11, 8);
                }
                if (z9 && !z8) {
                    i10 = 5;
                }
                al2Var.e(ti0Var7.i, ti0Var7.f.i, i11, (r14 == vi0Var3 && z8 && r14.f0(i7)) ? 5 : i10);
            } else {
                z = z;
            }
            if (z6) {
                if (r14.T() == 8 || r14.Z[i7] != vi0_b2) {
                    i6 = 0;
                } else {
                    ti0[] ti0VarArr2 = r14.W;
                    i6 = 0;
                    al2Var.h(ti0VarArr2[i2 + 1].i, ti0VarArr2[i2].i, 0, 5);
                }
                al2Var.h(r14.W[i2].i, wi0Var.W[i2].i, i6, 8);
            }
            ti0 ti0Var10 = r14.W[i2 + 1].f;
            if (ti0Var10 != null) {
                vi0 vi0Var6 = ti0Var10.d;
                ti0 ti0Var11 = vi0Var6.W[i2].f;
                if (ti0Var11 != null && ti0Var11.d == r14) {
                    obj2 = vi0Var6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z5 = z10;
            } else {
                z5 = true;
            }
            f2 = f;
            z4 = z6;
            z3 = z8;
            z = z;
            r14 = r14;
        }
        boolean z11 = z4;
        boolean z12 = z3;
        boolean z13 = z;
        if (vi0Var4 != null) {
            int i12 = i2 + 1;
            if (vi0Var2.W[i12].f != null) {
                ti0 ti0Var12 = vi0Var4.W[i12];
                if (vi0Var4.Z[i7] == vi0$b.MATCH_CONSTRAINT && vi0Var4.y[i7] == 0 && !z12) {
                    ti0 ti0Var13 = ti0Var12.f;
                    if (ti0Var13.d == wi0Var) {
                        al2Var.e(ti0Var12.i, ti0Var13.i, -ti0Var12.e(), 5);
                    } else if (z12) {
                        ti0Var6 = ti0Var12.f;
                        if (ti0Var6.d == wi0Var) {
                            al2Var.e(ti0Var12.i, ti0Var6.i, -ti0Var12.e(), 4);
                        }
                    }
                } else if (z12) {
                    ti0Var6 = ti0Var12.f;
                    if (ti0Var6.d == wi0Var) {
                        al2Var.e(ti0Var12.i, ti0Var6.i, -ti0Var12.e(), 4);
                    }
                }
                al2Var.j(ti0Var12.i, vi0Var2.W[i12].f.i, -ti0Var12.e(), 6);
            }
        }
        if (z11) {
            int i13 = i2 + 1;
            wj4 wj4Var6 = wi0Var.W[i13].i;
            ti0 ti0Var14 = vi0Var2.W[i13];
            al2Var.h(wj4Var6, ti0Var14.i, ti0Var14.e(), 8);
        }
        ArrayList arrayList = m90Var.h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f3 = (!m90Var.r || m90Var.t) ? f : m90Var.j;
            float f4 = BitmapDescriptorFactory.HUE_RED;
            float f5 = 0.0f;
            vi0 vi0Var7 = null;
            int i14 = 0;
            while (i14 < size) {
                vi0 vi0Var8 = (vi0) arrayList.get(i14);
                float f6 = vi0Var8.D0[i7];
                if (f6 < f4) {
                    if (m90Var.t) {
                        ti0[] ti0VarArr3 = vi0Var8.W;
                        f4 = f4;
                        al2Var.e(ti0VarArr3[i2 + 1].i, ti0VarArr3[i2].i, 0, 4);
                    } else {
                        f6 = 1.0f;
                    }
                    arrayList = arrayList;
                    i14++;
                    f4 = f4;
                    arrayList = arrayList;
                }
                float f7 = f6;
                if (f7 == f4) {
                    ti0[] ti0VarArr4 = vi0Var8.W;
                    al2Var.e(ti0VarArr4[i2 + 1].i, ti0VarArr4[i2].i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (vi0Var7 != null) {
                        ti0[] ti0VarArr5 = vi0Var7.W;
                        wj4 wj4Var7 = ti0VarArr5[i2].i;
                        int i15 = i2 + 1;
                        wj4 wj4Var8 = ti0VarArr5[i15].i;
                        ti0[] ti0VarArr6 = vi0Var8.W;
                        wj4 wj4Var9 = ti0VarArr6[i2].i;
                        wj4 wj4Var10 = ti0VarArr6[i15].i;
                        qd qdVarR = al2Var.r();
                        qdVarR.l(f5, f3, f7, wj4Var7, wj4Var8, wj4Var9, wj4Var10);
                        al2Var.d(qdVarR);
                    }
                    vi0Var7 = vi0Var8;
                    f5 = f7;
                }
                i14++;
                f4 = f4;
                arrayList = arrayList;
            }
        }
        if (vi0Var3 != null && (vi0Var3 == vi0Var4 || z12)) {
            ti0 ti0Var15 = vi0Var.W[i2];
            int i16 = i2 + 1;
            ti0 ti0Var16 = vi0Var2.W[i16];
            ti0 ti0Var17 = ti0Var15.f;
            wj4 wj4Var11 = ti0Var17 != null ? ti0Var17.i : null;
            ti0 ti0Var18 = ti0Var16.f;
            wj4 wj4Var12 = ti0Var18 != null ? ti0Var18.i : null;
            ti0 ti0Var19 = vi0Var3.W[i2];
            if (vi0Var4 != null) {
                ti0Var16 = vi0Var4.W[i16];
            }
            if (wj4Var11 != null && wj4Var12 != null) {
                al2Var.c(ti0Var19.i, wj4Var11, ti0Var19.e(), i7 == 0 ? vi0Var5.o0 : vi0Var5.p0, wj4Var12, ti0Var16.i, ti0Var16.e(), 7);
            }
        } else {
            if (!z13 || vi0Var3 == null) {
                if (z2 && vi0Var3 != null) {
                    int i17 = m90Var.j;
                    boolean z14 = i17 > 0 && m90Var.i == i17;
                    vi0 vi0Var9 = vi0Var3;
                    vi0 vi0Var10 = vi0Var9;
                    while (vi0Var9 != null) {
                        vi0 vi0Var11 = vi0Var9.F0[i];
                        while (vi0Var11 != null && vi0Var11.T() == 8) {
                            vi0Var11 = vi0Var11.F0[i];
                        }
                        if (vi0Var9 != vi0Var3 && vi0Var9 != vi0Var4 && vi0Var11 != null) {
                            if (vi0Var11 == vi0Var4) {
                                vi0Var11 = null;
                            }
                            ti0 ti0Var20 = vi0Var9.W[i2];
                            wj4 wj4Var13 = ti0Var20.i;
                            ti0 ti0Var21 = ti0Var20.f;
                            if (ti0Var21 != null) {
                                wj4 wj4Var14 = ti0Var21.i;
                            }
                            int i18 = i2 + 1;
                            wj4 wj4Var15 = vi0Var10.W[i18].i;
                            int iE2 = ti0Var20.e();
                            int iE3 = vi0Var9.W[i18].e();
                            if (vi0Var11 != null) {
                                ti0Var = vi0Var11.W[i2];
                                wj4Var = ti0Var.i;
                                ti0 ti0Var22 = ti0Var.f;
                                wj4Var2 = ti0Var22 != null ? ti0Var22.i : null;
                            } else {
                                ti0Var = vi0Var4.W[i2];
                                wj4Var = ti0Var != null ? ti0Var.i : null;
                                wj4Var2 = vi0Var9.W[i18].i;
                            }
                            if (ti0Var != null) {
                                iE3 += ti0Var.e();
                            }
                            int iE4 = iE2 + vi0Var10.W[i18].e();
                            int i19 = z14 ? 8 : 4;
                            if (wj4Var13 != null && wj4Var15 != null && wj4Var != null && wj4Var2 != null) {
                                al2Var.c(wj4Var13, wj4Var15, iE4, 0.5f, wj4Var, wj4Var2, iE3, i19);
                            }
                            vi0Var11 = vi0Var11;
                        }
                        if (vi0Var9.T() != 8) {
                            vi0Var10 = vi0Var9;
                        }
                        vi0Var9 = vi0Var11;
                    }
                    ti0 ti0Var23 = vi0Var3.W[i2];
                    ti0 ti0Var24 = vi0Var.W[i2].f;
                    int i20 = i2 + 1;
                    ti0 ti0Var25 = vi0Var4.W[i20];
                    ti0 ti0Var26 = vi0Var2.W[i20].f;
                    if (ti0Var24 == null) {
                        r0 = al2Var;
                    } else {
                        if (vi0Var3 != vi0Var4) {
                            al2Var.e(ti0Var23.i, ti0Var24.i, ti0Var23.e(), 5);
                        } else if (ti0Var26 != null) {
                            al2 al2Var2 = al2Var;
                            al2Var2.c(ti0Var23.i, ti0Var24.i, ti0Var23.e(), 0.5f, ti0Var25.i, ti0Var26.i, ti0Var25.e(), 5);
                            r0 = al2Var2;
                        }
                        r0 = al2Var;
                    }
                    if (ti0Var26 != null && vi0Var3 != vi0Var4) {
                        r0.e(ti0Var25.i, ti0Var26.i, -ti0Var25.e(), 5);
                    }
                }
                if ((z13 && !z2) || vi0Var3 == null || vi0Var3 == vi0Var4) {
                    return;
                }
                ti0VarArr = vi0Var3.W;
                ti0 ti0Var27 = ti0VarArr[i2];
                if (vi0Var4 == null) {
                    vi0Var4 = vi0Var3;
                }
                i5 = i2 + 1;
                ti0Var3 = vi0Var4.W[i5];
                ti0Var4 = ti0Var27.f;
                if (ti0Var4 != null) {
                    wj4Var4 = ti0Var4.i;
                } else {
                    wj4Var4 = null;
                }
                ti0Var5 = ti0Var3.f;
                if (ti0Var5 != null) {
                    obj = ti0Var5.i;
                } else {
                    obj = null;
                }
                if (vi0Var2 != vi0Var4) {
                    ti0 ti0Var28 = vi0Var2.W[i5].f;
                    obj = ti0Var28 != null ? ti0Var28.i : null;
                }
                if (vi0Var3 == vi0Var4) {
                    ti0Var3 = ti0VarArr[i5];
                }
                if (wj4Var4 != null || obj == null) {
                }
                r0.c(ti0Var27.i, wj4Var4, ti0Var27.e(), 0.5f, obj, ti0Var3.i, vi0Var4.W[i5].e(), 5);
                return;
            }
            int i21 = m90Var.j;
            boolean z15 = i21 > 0 && m90Var.i == i21;
            vi0 vi0Var12 = vi0Var3;
            vi0 vi0Var13 = vi0Var12;
            while (vi0Var12 != null) {
                vi0 vi0Var14 = vi0Var12.F0[i7];
                while (true) {
                    if (vi0Var14 == null) {
                        i3 = 8;
                        break;
                    }
                    i3 = 8;
                    if (vi0Var14.T() != 8) {
                        break;
                    } else {
                        vi0Var14 = vi0Var14.F0[i7];
                    }
                }
                if (vi0Var14 != null || vi0Var12 == vi0Var4) {
                    ti0 ti0Var29 = vi0Var12.W[i2];
                    wj4 wj4Var16 = ti0Var29.i;
                    ti0 ti0Var30 = ti0Var29.f;
                    wj4 wj4Var17 = ti0Var30 != null ? ti0Var30.i : null;
                    if (vi0Var13 != vi0Var12) {
                        wj4Var17 = vi0Var13.W[i2 + 1].i;
                    } else if (vi0Var12 == vi0Var3) {
                        ti0 ti0Var31 = vi0Var.W[i2].f;
                        wj4Var17 = ti0Var31 != null ? ti0Var31.i : null;
                    }
                    int iE5 = ti0Var29.e();
                    int i22 = i2 + 1;
                    int iE6 = vi0Var12.W[i22].e();
                    if (vi0Var14 != null) {
                        ti0Var2 = vi0Var14.W[i2];
                        wj4Var3 = ti0Var2.i;
                    } else {
                        ti0Var2 = vi0Var2.W[i22].f;
                        wj4Var3 = ti0Var2 != null ? ti0Var2.i : null;
                    }
                    wj4 wj4Var18 = vi0Var12.W[i22].i;
                    if (ti0Var2 != null) {
                        iE6 += ti0Var2.e();
                    }
                    int iE7 = iE5 + vi0Var13.W[i22].e();
                    if (wj4Var16 == null || wj4Var17 == null || wj4Var3 == null || wj4Var18 == null) {
                        i4 = 8;
                    } else {
                        if (vi0Var12 == vi0Var3) {
                            iE7 = vi0Var3.W[i2].e();
                        }
                        if (vi0Var12 == vi0Var4) {
                            iE6 = vi0Var4.W[i22].e();
                        }
                        vi0Var14 = vi0Var14;
                        i4 = 8;
                        al2Var.c(wj4Var16, wj4Var17, iE7, 0.5f, wj4Var3, wj4Var18, iE6, z15 ? 8 : 5);
                    }
                    if (vi0Var12.T() != i4) {
                        vi0Var13 = vi0Var12;
                    }
                    i7 = i;
                    vi0Var12 = vi0Var14;
                } else {
                    i4 = i3;
                }
                if (vi0Var12.T() != i4) {
                    vi0Var13 = vi0Var12;
                }
                i7 = i;
                vi0Var12 = vi0Var14;
            }
        }
        r0 = al2Var;
        if (z13) {
        }
        ti0VarArr = vi0Var3.W;
        ti0 ti0Var210 = ti0VarArr[i2];
        if (vi0Var4 == null) {
            vi0Var4 = vi0Var3;
        }
        i5 = i2 + 1;
        ti0Var3 = vi0Var4.W[i5];
        ti0Var4 = ti0Var210.f;
        if (ti0Var4 != null) {
            wj4Var4 = ti0Var4.i;
        } else {
            wj4Var4 = null;
        }
        ti0Var5 = ti0Var3.f;
        if (ti0Var5 != null) {
            obj = ti0Var5.i;
        } else {
            obj = null;
        }
        if (vi0Var2 != vi0Var4) {
            ti0 ti0Var211 = vi0Var2.W[i5].f;
            obj = ti0Var211 != null ? ti0Var211.i : null;
        }
        if (vi0Var3 == vi0Var4) {
            ti0Var3 = ti0VarArr[i5];
        }
        if (wj4Var4 != null) {
        }
    }

    public static void b(wi0 wi0Var, al2 al2Var, ArrayList arrayList, int i) {
        int i2;
        m90[] m90VarArr;
        int i3;
        if (i == 0) {
            i2 = wi0Var.W0;
            m90VarArr = wi0Var.Z0;
            i3 = 0;
        } else {
            i2 = wi0Var.X0;
            m90VarArr = wi0Var.Y0;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            m90 m90Var = m90VarArr[i4];
            m90Var.a();
            if (arrayList == null || arrayList.contains(m90Var.a)) {
                a(wi0Var, al2Var, i, i3, m90Var);
            }
        }
    }
}
