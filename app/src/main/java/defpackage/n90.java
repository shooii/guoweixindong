package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n90 extends ug5 {
    public ArrayList k;
    public int l;

    public n90(vi0 vi0Var, int i) {
        super(vi0Var);
        this.k = new ArrayList();
        this.f = i;
        q();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // defpackage.ug5, defpackage.mx0
    public void a(mx0 mx0Var) {
        int i;
        int i2;
        boolean z;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        if (this.h.j && this.i.j) {
            vi0 vi0VarI = this.b.I();
            boolean zK1 = vi0VarI instanceof wi0 ? ((wi0) vi0VarI).K1() : false;
            int i11 = this.i.g - this.h.g;
            int size = this.k.size();
            int i12 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i12 >= size) {
                    i12 = -1;
                    break;
                } else if (((ug5) this.k.get(i12)).b.T() != 8) {
                    break;
                } else {
                    i12++;
                }
            }
            int i13 = size - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                if (((ug5) this.k.get(i14)).b.T() != 8) {
                    i = i14;
                    break;
                }
            }
            int i15 = 0;
            while (true) {
                if (i15 >= 2) {
                    z = zK1;
                    f = BitmapDescriptorFactory.HUE_RED;
                    f2 = 0.0f;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    break;
                }
                int i16 = 0;
                i4 = 0;
                i5 = 0;
                int i17 = 0;
                f2 = BitmapDescriptorFactory.HUE_RED;
                while (i16 < size) {
                    ug5 ug5Var = (ug5) this.k.get(i16);
                    if (ug5Var.b.T() == i2) {
                        z2 = zK1;
                    } else {
                        i17++;
                        if (i16 > 0 && i16 >= i12) {
                            i4 += ug5Var.h.f;
                        }
                        w11 w11Var = ug5Var.e;
                        int i18 = w11Var.g;
                        boolean z3 = ug5Var.d != vi0$b.MATCH_CONSTRAINT;
                        if (z3) {
                            int i19 = this.f;
                            if (i19 == 0 && !ug5Var.b.e.e.j) {
                                return;
                            }
                            if (i19 == 1 && !ug5Var.b.f.e.j) {
                                return;
                            } else {
                                z2 = zK1;
                            }
                        } else {
                            z2 = zK1;
                            if (ug5Var.a == 1 && i15 == 0) {
                                i18 = w11Var.m;
                                i5++;
                            } else if (w11Var.j) {
                            }
                            z3 = true;
                        }
                        if (z3) {
                            i4 += i18;
                        } else {
                            i5++;
                            float f4 = ug5Var.b.D0[this.f];
                            if (f4 >= BitmapDescriptorFactory.HUE_RED) {
                                f2 += f4;
                            }
                        }
                        if (i16 < i13 && i16 < i) {
                            i4 += -ug5Var.i.f;
                        }
                    }
                    i16++;
                    zK1 = z2;
                    i2 = 8;
                }
                z = zK1;
                f = BitmapDescriptorFactory.HUE_RED;
                if (i4 < i11 || i5 == 0) {
                    i3 = i17;
                    break;
                } else {
                    i15++;
                    zK1 = z;
                    i2 = 8;
                }
            }
            int i20 = this.h.g;
            if (z) {
                i20 = this.i.g;
            }
            float f5 = 0.5f;
            if (i4 > i11) {
                i20 = z ? i20 + ((int) (((i4 - i11) / 2.0f) + 0.5f)) : i20 - ((int) (((i4 - i11) / 2.0f) + 0.5f));
            }
            if (i5 > 0) {
                float f6 = i11 - i4;
                int i21 = (int) ((f6 / i5) + 0.5f);
                int i22 = 0;
                int i23 = 0;
                while (i22 < size) {
                    ug5 ug5Var2 = (ug5) this.k.get(i22);
                    float f7 = f5;
                    int i24 = i20;
                    if (ug5Var2.b.T() != 8 && ug5Var2.d == vi0$b.MATCH_CONSTRAINT) {
                        w11 w11Var2 = ug5Var2.e;
                        if (w11Var2.j) {
                            i21 = i21;
                            i23 = i23;
                        } else {
                            int i25 = f2 > f ? (int) (((ug5Var2.b.D0[this.f] * f6) / f2) + f7) : i21;
                            int i26 = this.f;
                            vi0 vi0Var = ug5Var2.b;
                            if (i26 == 0) {
                                i9 = vi0Var.A;
                                i10 = vi0Var.z;
                            } else {
                                i9 = vi0Var.D;
                                i10 = vi0Var.C;
                            }
                            int i27 = i23;
                            int iMax = Math.max(i10, ug5Var2.a == 1 ? Math.min(i25, w11Var2.m) : i25);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i25) {
                                i23 = i27 + 1;
                                i25 = iMax;
                            } else {
                                i23 = i27;
                            }
                            ug5Var2.e.d(i25);
                        }
                    } else {
                        i21 = i21;
                        i23 = i23;
                    }
                    i22++;
                    f5 = f7;
                    i20 = i24;
                    f6 = f6;
                    i21 = i21;
                }
                i6 = i20;
                f3 = f5;
                int i28 = i23;
                if (i28 > 0) {
                    i5 -= i28;
                    i4 = 0;
                    for (int i29 = 0; i29 < size; i29++) {
                        ug5 ug5Var3 = (ug5) this.k.get(i29);
                        if (ug5Var3.b.T() != 8) {
                            if (i29 > 0 && i29 >= i12) {
                                i4 += ug5Var3.h.f;
                            }
                            i4 += ug5Var3.e.g;
                            if (i29 < i13 && i29 < i) {
                                i4 += -ug5Var3.i.f;
                            }
                        }
                    }
                }
                i8 = 2;
                if (this.l == 2 && i28 == 0) {
                    i7 = 0;
                    this.l = 0;
                } else {
                    i7 = 0;
                }
            } else {
                i6 = i20;
                f3 = 0.5f;
                i7 = 0;
                i8 = 2;
            }
            if (i4 > i11) {
                this.l = i8;
            }
            if (i3 > 0 && i5 == 0 && i12 == i) {
                this.l = i8;
            }
            int i30 = this.l;
            if (i30 == 1) {
                int i31 = i3 > 1 ? (i11 - i4) / (i3 - 1) : i3 == 1 ? (i11 - i4) / 2 : i7;
                if (i5 > 0) {
                    i31 = i7;
                }
                int i32 = i6;
                while (i7 < size) {
                    ug5 ug5Var4 = (ug5) this.k.get(z ? size - (i7 + 1) : i7);
                    if (ug5Var4.b.T() == 8) {
                        ug5Var4.h.d(i32);
                        ug5Var4.i.d(i32);
                    } else {
                        if (i7 > 0) {
                            i32 = z ? i32 - i31 : i32 + i31;
                        }
                        if (i7 > 0 && i7 >= i12) {
                            qx0 qx0Var = ug5Var4.h;
                            i32 = z ? i32 - qx0Var.f : i32 + qx0Var.f;
                        }
                        if (z) {
                            ug5Var4.i.d(i32);
                        } else {
                            ug5Var4.h.d(i32);
                        }
                        w11 w11Var3 = ug5Var4.e;
                        int i33 = w11Var3.g;
                        if (ug5Var4.d == vi0$b.MATCH_CONSTRAINT && ug5Var4.a == 1) {
                            i33 = w11Var3.m;
                        }
                        i32 = z ? i32 - i33 : i32 + i33;
                        if (z) {
                            ug5Var4.h.d(i32);
                        } else {
                            ug5Var4.i.d(i32);
                        }
                        ug5Var4.g = true;
                        if (i7 < i13 && i7 < i) {
                            qx0 qx0Var2 = ug5Var4.i;
                            i32 = z ? i32 - (-qx0Var2.f) : i32 + (-qx0Var2.f);
                        }
                    }
                    i7++;
                }
                return;
            }
            if (i30 == 0) {
                int i34 = (i11 - i4) / (i3 + 1);
                if (i5 > 0) {
                    i34 = i7;
                }
                int i35 = i6;
                while (i7 < size) {
                    ug5 ug5Var5 = (ug5) this.k.get(z ? size - (i7 + 1) : i7);
                    if (ug5Var5.b.T() == 8) {
                        ug5Var5.h.d(i35);
                        ug5Var5.i.d(i35);
                    } else {
                        int i36 = z ? i35 - i34 : i35 + i34;
                        if (i7 > 0 && i7 >= i12) {
                            qx0 qx0Var3 = ug5Var5.h;
                            i36 = z ? i36 - qx0Var3.f : i36 + qx0Var3.f;
                        }
                        if (z) {
                            ug5Var5.i.d(i36);
                        } else {
                            ug5Var5.h.d(i36);
                        }
                        w11 w11Var4 = ug5Var5.e;
                        int iMin = w11Var4.g;
                        if (ug5Var5.d == vi0$b.MATCH_CONSTRAINT && ug5Var5.a == 1) {
                            iMin = Math.min(iMin, w11Var4.m);
                        }
                        i35 = z ? i36 - iMin : i36 + iMin;
                        if (z) {
                            ug5Var5.h.d(i35);
                        } else {
                            ug5Var5.i.d(i35);
                        }
                        if (i7 < i13 && i7 < i) {
                            qx0 qx0Var4 = ug5Var5.i;
                            i35 = z ? i35 - (-qx0Var4.f) : i35 + (-qx0Var4.f);
                        }
                    }
                    i7++;
                }
                return;
            }
            if (i30 == 2) {
                int i37 = this.f;
                vi0 vi0Var2 = this.b;
                float fW = i37 == 0 ? vi0Var2.w() : vi0Var2.P();
                if (z) {
                    fW = 1.0f - fW;
                }
                int i38 = (int) (((i11 - i4) * fW) + f3);
                if (i38 < 0 || i5 > 0) {
                    i38 = i7;
                }
                int i39 = z ? i6 - i38 : i6 + i38;
                while (i7 < size) {
                    ug5 ug5Var6 = (ug5) this.k.get(z ? size - (i7 + 1) : i7);
                    if (ug5Var6.b.T() == 8) {
                        ug5Var6.h.d(i39);
                        ug5Var6.i.d(i39);
                    } else {
                        if (i7 > 0 && i7 >= i12) {
                            qx0 qx0Var5 = ug5Var6.h;
                            i39 = z ? i39 - qx0Var5.f : i39 + qx0Var5.f;
                        }
                        if (z) {
                            ug5Var6.i.d(i39);
                        } else {
                            ug5Var6.h.d(i39);
                        }
                        w11 w11Var5 = ug5Var6.e;
                        int i40 = w11Var5.g;
                        if (ug5Var6.d == vi0$b.MATCH_CONSTRAINT && ug5Var6.a == 1) {
                            i40 = w11Var5.m;
                        }
                        i39 = z ? i39 - i40 : i39 + i40;
                        if (z) {
                            ug5Var6.h.d(i39);
                        } else {
                            ug5Var6.i.d(i39);
                        }
                        if (i7 < i13 && i7 < i) {
                            qx0 qx0Var6 = ug5Var6.i;
                            i39 = z ? i39 - (-qx0Var6.f) : i39 + (-qx0Var6.f);
                        }
                    }
                    i7++;
                }
            }
        }
    }

    @Override // defpackage.ug5
    public void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ug5) obj).d();
        }
        int size2 = this.k.size();
        if (size2 < 1) {
            return;
        }
        vi0 vi0Var = ((ug5) this.k.get(0)).b;
        vi0 vi0Var2 = ((ug5) this.k.get(size2 - 1)).b;
        if (this.f == 0) {
            ti0 ti0Var = vi0Var.O;
            ti0 ti0Var2 = vi0Var2.Q;
            qx0 qx0VarI = i(ti0Var, 0);
            int iE = ti0Var.e();
            vi0 vi0VarR = r();
            if (vi0VarR != null) {
                iE = vi0VarR.O.e();
            }
            if (qx0VarI != null) {
                b(this.h, qx0VarI, iE);
            }
            qx0 qx0VarI2 = i(ti0Var2, 0);
            int iE2 = ti0Var2.e();
            vi0 vi0VarS = s();
            if (vi0VarS != null) {
                iE2 = vi0VarS.Q.e();
            }
            if (qx0VarI2 != null) {
                b(this.i, qx0VarI2, -iE2);
            }
        } else {
            ti0 ti0Var3 = vi0Var.P;
            ti0 ti0Var4 = vi0Var2.R;
            qx0 qx0VarI3 = i(ti0Var3, 1);
            int iE3 = ti0Var3.e();
            vi0 vi0VarR2 = r();
            if (vi0VarR2 != null) {
                iE3 = vi0VarR2.P.e();
            }
            if (qx0VarI3 != null) {
                b(this.h, qx0VarI3, iE3);
            }
            qx0 qx0VarI4 = i(ti0Var4, 1);
            int iE4 = ti0Var4.e();
            vi0 vi0VarS2 = s();
            if (vi0VarS2 != null) {
                iE4 = vi0VarS2.R.e();
            }
            if (qx0VarI4 != null) {
                b(this.i, qx0VarI4, -iE4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.ug5
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            ((ug5) this.k.get(i)).e();
        }
    }

    @Override // defpackage.ug5
    public void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ug5) obj).f();
        }
    }

    @Override // defpackage.ug5
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            ug5 ug5Var = (ug5) this.k.get(i);
            j = j + ((long) ug5Var.h.f) + ug5Var.j() + ((long) ug5Var.i.f);
        }
        return j;
    }

    @Override // defpackage.ug5
    public boolean m() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!((ug5) this.k.get(i)).m()) {
                return false;
            }
        }
        return true;
    }

    public final void q() {
        vi0 vi0Var;
        ArrayList arrayList;
        vi0 vi0Var2 = this.b;
        vi0 vi0VarJ = vi0Var2.J(this.f);
        while (true) {
            vi0 vi0Var3 = vi0VarJ;
            vi0Var = vi0Var2;
            vi0Var2 = vi0Var3;
            if (vi0Var2 == null) {
                break;
            } else {
                vi0VarJ = vi0Var2.J(this.f);
            }
        }
        this.b = vi0Var;
        this.k.add(vi0Var.L(this.f));
        vi0 vi0VarH = vi0Var.H(this.f);
        while (true) {
            arrayList = this.k;
            if (vi0VarH == null) {
                break;
            }
            arrayList.add(vi0VarH.L(this.f));
            vi0VarH = vi0VarH.H(this.f);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ug5 ug5Var = (ug5) obj;
            int i2 = this.f;
            if (i2 == 0) {
                ug5Var.b.c = this;
            } else if (i2 == 1) {
                ug5Var.b.d = this;
            }
        }
        if (this.f == 0 && ((wi0) this.b.I()).K1() && this.k.size() > 1) {
            ArrayList arrayList2 = this.k;
            this.b = ((ug5) arrayList2.get(arrayList2.size() - 1)).b;
        }
        int i3 = this.f;
        vi0 vi0Var4 = this.b;
        this.l = i3 == 0 ? vi0Var4.x() : vi0Var4.Q();
    }

    public final vi0 r() {
        for (int i = 0; i < this.k.size(); i++) {
            ug5 ug5Var = (ug5) this.k.get(i);
            if (ug5Var.b.T() != 8) {
                return ug5Var.b;
            }
        }
        return null;
    }

    public final vi0 s() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            ug5 ug5Var = (ug5) this.k.get(size);
            if (ug5Var.b.T() != 8) {
                return ug5Var.b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((ug5) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
