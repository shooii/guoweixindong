package defpackage;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uy2 {
    public uy2 a;
    public final hu4 b;
    public final int c;
    public final int d;
    public final String e;
    public final int f;
    public final String g;
    public int h;
    public int i;
    public final bv j;
    public int k;
    public bv l;
    public final mi2 m;
    public mi2 n;
    public mi2 o;
    public int[] p;
    public int[] q;
    public boolean r;
    public int s;

    public uy2(hu4 hu4Var, int i, String str, String str2, int i2) {
        this.b = hu4Var;
        this.c = "<init>".equals(str) ? 262144 | i : i;
        this.d = hu4Var.e(str);
        this.e = str;
        this.f = hu4Var.e(str2);
        this.g = str2;
        this.j = new bv(i2);
        int iB = u45.b(str2) >> 2;
        this.i = (i & 8) != 0 ? iB - 1 : iB;
        mi2 mi2Var = new mi2();
        this.m = mi2Var;
        o(mi2Var);
    }

    public final void a(mi2 mi2Var) {
        mi2 mi2Var2 = this.o;
        mi2Var2.g = new b61(mi2Var, mi2Var2.g);
    }

    public int b() {
        int i = this.j.b;
        if (i <= 0) {
            return 8;
        }
        hu4 hu4Var = this.b;
        if (i <= 65535) {
            hu4Var.e("Code");
            int i2 = this.j.b + 26;
            if (this.l == null) {
                return i2;
            }
            this.b.e("StackMapTable");
            return i2 + this.l.b + 8;
        }
        throw new ae2("Method too large: " + hu4Var.b + "." + this.e + " " + this.g + ", length " + this.j.b);
    }

    public final void c() {
        mi2 mi2Var = new mi2();
        mi2Var.e = new ou1(mi2Var);
        bv bvVar = this.j;
        mi2Var.d(bvVar.a, bvVar.b);
        this.n.f = mi2Var;
        this.n = mi2Var;
        this.o = null;
    }

    public final void d(int i, int i2) {
        while (i < i2) {
            int i3 = this.q[i];
            bv bvVar = this.l;
            int i4 = ((-67108864) & i3) >> 26;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 62914560;
                if (i6 == 4194304) {
                    bvVar.f(i5);
                } else if (i6 == 8388608) {
                    bv bvVarF = bvVar.f(7);
                    hu4 hu4Var = this.b;
                    bvVarF.j(hu4Var.f(7, hu4Var.h[i5].e).a);
                } else {
                    if (i6 != 12582912) {
                        mj5.a();
                        return;
                    }
                    bvVar.f(8).j((int) this.b.h[i5].f);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i7 = i4 - 1;
                    if (i4 > 0) {
                        sb.append('[');
                        i4 = i7;
                    } else {
                        if ((i3 & 62914560) == 8388608) {
                            sb.append('L');
                            sb.append(this.b.h[i3 & 1048575].e);
                            sb.append(';');
                        } else {
                            int i8 = i3 & 1048575;
                            if (i8 == 1) {
                                sb.append('I');
                            } else if (i8 == 2) {
                                sb.append('F');
                            } else if (i8 == 3) {
                                sb.append('D');
                            } else if (i8 != 4) {
                                switch (i8) {
                                    case 9:
                                        sb.append('Z');
                                        break;
                                    case 10:
                                        sb.append('B');
                                        break;
                                    case 11:
                                        sb.append('C');
                                        break;
                                    case 12:
                                        sb.append('S');
                                        break;
                                    default:
                                        mj5.a();
                                        return;
                                }
                            } else {
                                sb.append('J');
                            }
                        }
                        bvVar.f(7).j(this.b.f(7, sb.toString()).a);
                    }
                }
            }
            i++;
        }
    }

    public final void e() {
        char c;
        int i;
        int[] iArr = this.q;
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = 0;
        int i5 = this.k == 0 ? iArr[0] : (iArr[0] - this.p[0]) - 1;
        int i6 = this.p[1];
        int i7 = i2 - i6;
        if (i3 == 0) {
            switch (i7) {
                case wt3.ERROR_CODE_BAD_VALUE /* -3 */:
                case -2:
                case -1:
                    c = 248;
                    break;
                case 0:
                    c = i5 >= 64 ? (char) 251 : (char) 0;
                    break;
                case 1:
                case 2:
                case 3:
                    c = 252;
                    break;
                default:
                    c = 255;
                    break;
            }
        } else if (i7 == 0 && i3 == 1) {
            c = i5 < 63 ? '@' : (char) 247;
        } else {
            c = 255;
        }
        if (c != 255) {
            int i8 = 3;
            while (true) {
                if (i4 >= i6 || i4 >= i2) {
                    i = 3;
                } else {
                    i = 3;
                    if (this.q[i8] != this.p[i8]) {
                        c = 255;
                    } else {
                        i8++;
                        i4++;
                    }
                }
            }
        } else {
            i = 3;
        }
        if (c == 0) {
            this.l.f(i5);
            return;
        }
        if (c == '@') {
            this.l.f(i5 + 64);
            d(i2 + 3, i2 + 4);
            return;
        }
        if (c == 247) {
            this.l.f(247).j(i5);
            d(i2 + 3, i2 + 4);
            return;
        }
        if (c == 248) {
            this.l.f(i7 + 251).j(i5);
            return;
        }
        if (c == 251) {
            this.l.f(251).j(i5);
            return;
        }
        bv bvVar = this.l;
        if (c == 252) {
            int i9 = i;
            bvVar.f(i7 + 251).j(i5);
            d(i6 + i9, i2 + i9);
        } else {
            bvVar.f(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA).j(i5).j(i2);
            int i10 = i2 + 3;
            d(i, i10);
            this.l.j(i3);
            d(i10, i3 + i10);
        }
    }

    public void f(bv bvVar) {
        bvVar.j(this.c).j(this.d).j(this.f);
        int i = 1;
        bvVar.j(this.j.b > 0 ? 1 : 0);
        int i2 = this.j.b;
        if (i2 > 0) {
            int i3 = i2 + 12;
            bv bvVar2 = this.l;
            if (bvVar2 != null) {
                i3 += bvVar2.b + 8;
            } else {
                i = 0;
            }
            bv bvVarH = bvVar.j(this.b.e("Code")).h(i3).j(this.h).j(this.i).h(this.j.b);
            bv bvVar3 = this.j;
            bvVarH.g(bvVar3.a, 0, bvVar3.b);
            bvVar.j(0);
            bvVar.j(i);
            if (this.l != null) {
                bv bvVarJ = bvVar.j(this.b.e("StackMapTable")).h(this.l.b + 2).j(this.k);
                bv bvVar4 = this.l;
                bvVarJ.g(bvVar4.a, 0, bvVar4.b);
            }
        }
    }

    public void g(int i, int i2) {
        this.q[i] = i2;
    }

    public void h(int i, String str, String str2, String str3) {
        this.s = this.j.b;
        gu4 gu4VarC = this.b.c(9, str, str2, str3);
        this.j.d(i, gu4VarC.a);
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, 0, gu4VarC, this.b);
        }
    }

    public void i() {
        if (this.p != null) {
            if (this.l == null) {
                this.l = new bv(2048);
            }
            e();
            this.k++;
        }
        this.p = this.q;
        this.q = null;
    }

    public int j(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.q;
        if (iArr == null || iArr.length < i4) {
            iArr = new int[i4];
            this.q = iArr;
        }
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        return 3;
    }

    public void k(int i, int i2) {
        bv bvVar = this.j;
        this.s = bvVar.b;
        if (i > 255 || i2 > 127 || i2 < -128) {
            bvVar.f(196).d(132, i).j(i2);
        } else {
            bvVar.f(132).c(i, i2);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(132, i, null, null);
        }
    }

    public void l(int i) {
        bv bvVar = this.j;
        this.s = bvVar.b;
        bvVar.f(i);
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, 0, null, null);
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            c();
        }
    }

    public void m(int i, int i2) {
        bv bvVar = this.j;
        this.s = bvVar.b;
        if (i == 17) {
            bvVar.d(i, i2);
        } else {
            bvVar.c(i, i2);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, i2, null, null);
        }
    }

    public void n(int i, mi2 mi2Var) {
        bv bvVar = this.j;
        int i2 = bvVar.b;
        this.s = i2;
        int i3 = i >= 200 ? i - 33 : i;
        if ((mi2Var.a & 4) != 0 && mi2Var.b - i2 < -32768) {
            he2.a("not supported");
            return;
        }
        if (i3 != i) {
            bvVar.f(i);
            bv bvVar2 = this.j;
            mi2Var.c(bvVar2, bvVar2.b - 1, true);
        } else {
            bvVar.f(i3);
            bv bvVar3 = this.j;
            mi2Var.c(bvVar3, bvVar3.b - 1, false);
        }
        mi2 mi2Var2 = this.o;
        if (mi2Var2 != null) {
            mi2Var2.e.c(i3, 0, null, null);
            mi2 mi2VarB = mi2Var.b();
            mi2VarB.a = (short) (mi2VarB.a | 2);
            a(mi2Var);
            mi2 mi2Var3 = i3 != 167 ? new mi2() : null;
            if (mi2Var3 != null) {
                o(mi2Var3);
            }
            if (i3 == 167) {
                c();
            }
        }
    }

    public void o(mi2 mi2Var) {
        boolean z = this.r;
        bv bvVar = this.j;
        this.r = z | mi2Var.d(bvVar.a, bvVar.b);
        short s = mi2Var.a;
        if ((s & 1) != 0) {
            return;
        }
        mi2 mi2Var2 = this.o;
        if (mi2Var2 != null) {
            if (mi2Var.b == mi2Var2.b) {
                mi2Var2.a = (short) (mi2Var2.a | (s & 2));
                mi2Var.e = mi2Var2.e;
                return;
            }
            a(mi2Var);
        }
        mi2 mi2Var3 = this.n;
        if (mi2Var3 != null) {
            if (mi2Var.b == mi2Var3.b) {
                mi2Var3.a = (short) (mi2Var3.a | (mi2Var.a & 2));
                mi2Var.e = mi2Var3.e;
                this.o = mi2Var3;
                return;
            }
            mi2Var3.f = mi2Var;
        }
        this.n = mi2Var;
        this.o = mi2Var;
        mi2Var.e = new ou1(mi2Var);
    }

    public void p(int i) {
        this.s = this.j.b;
        gu4 gu4VarA = this.b.a(i);
        int i2 = gu4VarA.a;
        bv bvVar = this.j;
        if (i2 >= 256) {
            bvVar.d(19, i2);
        } else {
            bvVar.c(18, i2);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(18, 0, gu4VarA, this.b);
        }
    }

    public void q(long j) {
        this.s = this.j.b;
        gu4 gu4VarB = this.b.b(j);
        this.j.d(20, gu4VarB.a);
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(18, 0, gu4VarB, this.b);
        }
    }

    public void r(Class cls) {
        String strA = b0.a(cls);
        u45 u45VarF = u45.f(strA, 0, strA.length());
        this.s = this.j.b;
        int i = u45VarF.a;
        if (i == 12) {
            i = 10;
        }
        hu4 hu4Var = this.b;
        gu4 gu4VarF = i == 10 ? hu4Var.f(7, u45VarF.b.substring(u45VarF.c, u45VarF.d)) : hu4Var.f(7, u45VarF.d());
        int i2 = gu4VarF.a;
        bv bvVar = this.j;
        if (i2 >= 256) {
            bvVar.d(19, i2);
        } else {
            bvVar.c(18, i2);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(18, 0, gu4VarF, this.b);
        }
    }

    public void s(String str) {
        this.s = this.j.b;
        gu4 gu4VarF = this.b.f(8, str);
        int i = gu4VarF.a;
        bv bvVar = this.j;
        if (i >= 256) {
            bvVar.d(19, i);
        } else {
            bvVar.c(18, i);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(18, 0, gu4VarF, this.b);
        }
    }

    public void t(mi2 mi2Var, int[] iArr, mi2[] mi2VarArr) {
        bv bvVar = this.j;
        this.s = bvVar.b;
        bvVar.f(171).g(null, 0, (4 - (this.j.b % 4)) % 4);
        mi2Var.c(this.j, this.s, true);
        this.j.h(mi2VarArr.length);
        for (int i = 0; i < mi2VarArr.length; i++) {
            this.j.h(iArr[i]);
            mi2VarArr[i].c(this.j, this.s, true);
        }
        w(mi2Var, mi2VarArr);
    }

    public void u(int i, int i2) {
        bv bvVar;
        ou1 ou1Var = this.m.e;
        ou1Var.o(this.b, this.c, this.g, this.i);
        ou1Var.a(this);
        mi2 mi2Var = this.m;
        mi2Var.h = mi2.i;
        int iMax = 0;
        while (mi2Var != mi2.i) {
            mi2 mi2Var2 = mi2Var.h;
            mi2Var.h = null;
            mi2Var.a = (short) (mi2Var.a | 8);
            int length = mi2Var.e.c.length + mi2Var.d;
            if (length > iMax) {
                iMax = length;
            }
            for (b61 b61Var = mi2Var.g; b61Var != null; b61Var = b61Var.b) {
                mi2 mi2VarB = b61Var.a.b();
                if (mi2Var.e.i(this.b, mi2VarB.e) && mi2VarB.h == null) {
                    mi2VarB.h = mi2Var2;
                    mi2Var2 = mi2VarB;
                }
            }
            mi2Var = mi2Var2;
        }
        for (mi2 mi2Var3 = this.m; mi2Var3 != null; mi2Var3 = mi2Var3.f) {
            if ((mi2Var3.a & 10) == 10) {
                mi2Var3.e.a(this);
            }
            if ((mi2Var3.a & 8) == 0) {
                mi2 mi2Var4 = mi2Var3.f;
                int i3 = mi2Var3.b;
                int i4 = (mi2Var4 == null ? this.j.b : mi2Var4.b) - 1;
                if (i4 >= i3) {
                    int i5 = i3;
                    while (true) {
                        bvVar = this.j;
                        if (i5 >= i4) {
                            break;
                        }
                        bvVar.a[i5] = 0;
                        i5++;
                    }
                    bvVar.a[i4] = -65;
                    this.q[j(i3, 0, 1)] = this.b.h("java/lang/Throwable") | 8388608;
                    i();
                    iMax = Math.max(iMax, 1);
                }
            }
        }
        this.h = iMax;
    }

    public void v(int i, String str, String str2, String str3, boolean z) {
        this.s = this.j.b;
        gu4 gu4VarC = this.b.c(z ? 11 : 10, str, str2, str3);
        bv bvVar = this.j;
        if (i == 185) {
            bvVar.d(185, gu4VarC.a).c(gu4VarC.a() >> 2, 0);
        } else {
            bvVar.d(i, gu4VarC.a);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, 0, gu4VarC, this.b);
        }
    }

    public final void w(mi2 mi2Var, mi2[] mi2VarArr) {
        mi2 mi2Var2 = this.o;
        if (mi2Var2 != null) {
            mi2Var2.e.c(171, 0, null, null);
            a(mi2Var);
            mi2 mi2VarB = mi2Var.b();
            mi2VarB.a = (short) (mi2VarB.a | 2);
            for (mi2 mi2Var3 : mi2VarArr) {
                a(mi2Var3);
                mi2 mi2VarB2 = mi2Var3.b();
                mi2VarB2.a = (short) (mi2VarB2.a | 2);
            }
            c();
        }
    }

    public void x(int i, String str) {
        this.s = this.j.b;
        gu4 gu4VarF = this.b.f(7, str);
        this.j.d(i, gu4VarF.a);
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, this.s, gu4VarF, this.b);
        }
    }

    public void y(int i, int i2) {
        bv bvVar = this.j;
        this.s = bvVar.b;
        if (i2 < 4 && i != 169) {
            bvVar.f((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            bvVar.f(196).d(i, i2);
        } else {
            bvVar.c(i, i2);
        }
        mi2 mi2Var = this.o;
        if (mi2Var != null) {
            mi2Var.e.c(i, i2, null, null);
        }
        int i3 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
        if (i3 > this.i) {
            this.i = i3;
        }
    }
}
