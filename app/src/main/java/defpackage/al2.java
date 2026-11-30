package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class al2 {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    public static int w = 1000;
    public static long x;
    public static long y;
    public al2$a d;
    public qd[] g;
    public final iv n;
    public al2$a q;
    public boolean a = false;
    public int b = 0;
    public HashMap c = null;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean i = false;
    public boolean[] j = new boolean[32];
    public int k = 1;
    public int l = 0;
    public int m = 32;
    public wj4[] o = new wj4[w];
    public int p = 0;

    public al2() {
        this.g = null;
        this.g = new qd[32];
        C();
        iv ivVar = new iv();
        this.n = ivVar;
        this.d = new nx3(ivVar);
        if (v) {
            this.q = new al2$b(this, ivVar);
        } else {
            this.q = new qd(ivVar);
        }
    }

    public static qd s(al2 al2Var, wj4 wj4Var, wj4 wj4Var2, float f) {
        return al2Var.r().j(wj4Var, wj4Var2, f);
    }

    public static vy2 w() {
        return null;
    }

    public void A(al2$a al2_a) {
        u(al2_a);
        B(al2_a, false);
        n();
    }

    public final int B(al2$a al2_a, boolean z) {
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 < this.k * 2) {
                if (al2_a.getKey() != null) {
                    this.j[al2_a.getKey().c] = true;
                }
                wj4 wj4VarB = al2_a.b(this, this.j);
                if (wj4VarB != null) {
                    boolean[] zArr = this.j;
                    int i3 = wj4VarB.c;
                    if (!zArr[i3]) {
                        zArr[i3] = true;
                    }
                }
                if (wj4VarB != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.l; i5++) {
                        qd qdVar = this.g[i5];
                        if (qdVar.a.j != wj4$a.UNRESTRICTED && !qdVar.f && qdVar.t(wj4VarB)) {
                            float fE = qdVar.e.e(wj4VarB);
                            if (fE < BitmapDescriptorFactory.HUE_RED) {
                                float f2 = (-qdVar.b) / fE;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        qd qdVar2 = this.g[i4];
                        qdVar2.a.d = -1;
                        qdVar2.x(wj4VarB);
                        wj4 wj4Var = qdVar2.a;
                        wj4Var.d = i4;
                        wj4Var.h(this, qdVar2);
                    }
                } else {
                    z2 = true;
                }
            }
            return i2;
        }
        return i2;
    }

    public final void C() {
        int i = 0;
        if (v) {
            while (i < this.l) {
                qd qdVar = this.g[i];
                if (qdVar != null) {
                    this.n.a.a(qdVar);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            qd qdVar2 = this.g[i];
            if (qdVar2 != null) {
                this.n.b.a(qdVar2);
            }
            this.g[i] = null;
            i++;
        }
    }

    public void D() {
        iv ivVar;
        int i = 0;
        while (true) {
            ivVar = this.n;
            wj4[] wj4VarArr = ivVar.d;
            if (i >= wj4VarArr.length) {
                break;
            }
            wj4 wj4Var = wj4VarArr[i];
            if (wj4Var != null) {
                wj4Var.e();
            }
            i++;
        }
        ivVar.c.b(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, (Object) null);
        HashMap map = this.c;
        if (map != null) {
            map.clear();
        }
        this.b = 0;
        this.d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            qd qdVar = this.g[i2];
            if (qdVar != null) {
                qdVar.c = false;
            }
        }
        C();
        this.l = 0;
        boolean z = v;
        iv ivVar2 = this.n;
        if (z) {
            this.q = new al2$b(this, ivVar2);
        } else {
            this.q = new qd(ivVar2);
        }
    }

    public final wj4 a(wj4$a wj4_a, String str) {
        wj4 wj4Var = (wj4) this.n.c.acquire();
        if (wj4Var == null) {
            wj4Var = new wj4(wj4_a, str);
            wj4Var.g(wj4_a, str);
        } else {
            wj4Var.e();
            wj4Var.g(wj4_a, str);
        }
        int i = this.p;
        int i2 = w;
        if (i >= i2) {
            int i3 = i2 * 2;
            w = i3;
            this.o = (wj4[]) Arrays.copyOf(this.o, i3);
        }
        wj4[] wj4VarArr = this.o;
        int i4 = this.p;
        this.p = i4 + 1;
        wj4VarArr[i4] = wj4Var;
        return wj4Var;
    }

    public void b(vi0 vi0Var, vi0 vi0Var2, float f, int i) {
        ti0$b ti0_b = ti0$b.LEFT;
        wj4 wj4VarQ = q(vi0Var.m(ti0_b));
        ti0$b ti0_b2 = ti0$b.TOP;
        wj4 wj4VarQ2 = q(vi0Var.m(ti0_b2));
        ti0$b ti0_b3 = ti0$b.RIGHT;
        wj4 wj4VarQ3 = q(vi0Var.m(ti0_b3));
        ti0$b ti0_b4 = ti0$b.BOTTOM;
        wj4 wj4VarQ4 = q(vi0Var.m(ti0_b4));
        wj4 wj4VarQ5 = q(vi0Var2.m(ti0_b));
        wj4 wj4VarQ6 = q(vi0Var2.m(ti0_b2));
        wj4 wj4VarQ7 = q(vi0Var2.m(ti0_b3));
        wj4 wj4VarQ8 = q(vi0Var2.m(ti0_b4));
        qd qdVarR = r();
        double d = f;
        double d2 = i;
        qdVarR.q(wj4VarQ2, wj4VarQ4, wj4VarQ6, wj4VarQ8, (float) (Math.sin(d) * d2));
        d(qdVarR);
        qd qdVarR2 = r();
        qdVarR2.q(wj4VarQ, wj4VarQ3, wj4VarQ5, wj4VarQ7, (float) (Math.cos(d) * d2));
        d(qdVarR2);
    }

    public void c(wj4 wj4Var, wj4 wj4Var2, int i, float f, wj4 wj4Var3, wj4 wj4Var4, int i2, int i3) {
        qd qdVarR = r();
        qdVarR.h(wj4Var, wj4Var2, i, f, wj4Var3, wj4Var4, i2);
        if (i3 != 8) {
            qdVarR.d(this, i3);
        }
        d(qdVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    public void d(qd qdVar) {
        wj4 wj4VarV;
        if (qdVar == null) {
            return;
        }
        boolean z = true;
        if (this.l + 1 >= this.m || this.k + 1 >= this.f) {
            y();
        }
        boolean z2 = false;
        if (!qdVar.f) {
            qdVar.D(this);
            if (qdVar.isEmpty()) {
                return;
            }
            qdVar.r();
            if (qdVar.f(this)) {
                wj4 wj4VarP = p();
                qdVar.a = wj4VarP;
                int i = this.l;
                l(qdVar);
                if (this.l == i + 1) {
                    this.q.c(qdVar);
                    B(this.q, true);
                    if (wj4VarP.d == -1) {
                        if (qdVar.a == wj4VarP && (wj4VarV = qdVar.v(wj4VarP)) != null) {
                            qdVar.x(wj4VarV);
                        }
                        if (!qdVar.f) {
                            qdVar.a.h(this, qdVar);
                        }
                        boolean z3 = v;
                        iv ivVar = this.n;
                        if (z3) {
                            ivVar.a.a(qdVar);
                        } else {
                            ivVar.b.a(qdVar);
                        }
                        this.l--;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!qdVar.s()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        l(qdVar);
    }

    public qd e(wj4 wj4Var, wj4 wj4Var2, int i, int i2) {
        if (s && i2 == 8 && wj4Var2.g && wj4Var.d == -1) {
            wj4Var.f(this, wj4Var2.f + i);
            return null;
        }
        qd qdVarR = r();
        qdVarR.n(wj4Var, wj4Var2, i);
        if (i2 != 8) {
            qdVarR.d(this, i2);
        }
        d(qdVarR);
        return qdVarR;
    }

    public void f(wj4 wj4Var, int i) {
        if (s && wj4Var.d == -1) {
            float f = i;
            wj4Var.f(this, f);
            for (int i2 = 0; i2 < this.b + 1; i2++) {
                wj4 wj4Var2 = this.n.d[i2];
                if (wj4Var2 != null && wj4Var2.n && wj4Var2.o == wj4Var.c) {
                    wj4Var2.f(this, wj4Var2.p + f);
                }
            }
            return;
        }
        int i3 = wj4Var.d;
        if (i3 == -1) {
            qd qdVarR = r();
            qdVarR.i(wj4Var, i);
            d(qdVarR);
            return;
        }
        qd qdVar = this.g[i3];
        if (qdVar.f) {
            qdVar.b = i;
            return;
        }
        if (qdVar.e.f() == 0) {
            qdVar.f = true;
            qdVar.b = i;
        } else {
            qd qdVarR2 = r();
            qdVarR2.m(wj4Var, i);
            d(qdVarR2);
        }
    }

    public void g(wj4 wj4Var, wj4 wj4Var2, int i, boolean z) {
        qd qdVarR = r();
        wj4 wj4VarT = t();
        wj4VarT.e = 0;
        qdVarR.o(wj4Var, wj4Var2, wj4VarT, i);
        d(qdVarR);
    }

    public void h(wj4 wj4Var, wj4 wj4Var2, int i, int i2) {
        qd qdVarR = r();
        wj4 wj4VarT = t();
        wj4VarT.e = 0;
        qdVarR.o(wj4Var, wj4Var2, wj4VarT, i);
        if (i2 != 8) {
            m(qdVarR, (int) (qdVarR.e.e(wj4VarT) * (-1.0f)), i2);
        }
        d(qdVarR);
    }

    public void i(wj4 wj4Var, wj4 wj4Var2, int i, boolean z) {
        qd qdVarR = r();
        wj4 wj4VarT = t();
        wj4VarT.e = 0;
        qdVarR.p(wj4Var, wj4Var2, wj4VarT, i);
        d(qdVarR);
    }

    public void j(wj4 wj4Var, wj4 wj4Var2, int i, int i2) {
        qd qdVarR = r();
        wj4 wj4VarT = t();
        wj4VarT.e = 0;
        qdVarR.p(wj4Var, wj4Var2, wj4VarT, i);
        if (i2 != 8) {
            m(qdVarR, (int) (qdVarR.e.e(wj4VarT) * (-1.0f)), i2);
        }
        d(qdVarR);
    }

    public void k(wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, wj4 wj4Var4, float f, int i) {
        qd qdVarR = r();
        qdVarR.k(wj4Var, wj4Var2, wj4Var3, wj4Var4, f);
        if (i != 8) {
            qdVarR.d(this, i);
        }
        d(qdVarR);
    }

    public final void l(qd qdVar) {
        int i;
        if (t && qdVar.f) {
            qdVar.a.f(this, qdVar.b);
        } else {
            qd[] qdVarArr = this.g;
            int i2 = this.l;
            qdVarArr[i2] = qdVar;
            wj4 wj4Var = qdVar.a;
            wj4Var.d = i2;
            this.l = i2 + 1;
            wj4Var.h(this, qdVar);
        }
        if (t && this.a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                qd qdVar2 = this.g[i3];
                if (qdVar2 != null && qdVar2.f) {
                    qdVar2.a.f(this, qdVar2.b);
                    boolean z = v;
                    iv ivVar = this.n;
                    if (z) {
                        ivVar.a.a(qdVar2);
                    } else {
                        ivVar.b.a(qdVar2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        qd[] qdVarArr2 = this.g;
                        int i6 = i4 - 1;
                        qd qdVar3 = qdVarArr2[i4];
                        qdVarArr2[i6] = qdVar3;
                        wj4 wj4Var2 = qdVar3.a;
                        if (wj4Var2.d == i4) {
                            wj4Var2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public void m(qd qdVar, int i, int i2) {
        qdVar.e(o(i2, null), i);
    }

    public final void n() {
        for (int i = 0; i < this.l; i++) {
            qd qdVar = this.g[i];
            qdVar.a.f = qdVar.b;
        }
    }

    public wj4 o(int i, String str) {
        if (this.k + 1 >= this.f) {
            y();
        }
        wj4 wj4VarA = a(wj4$a.ERROR, str);
        int i2 = this.b + 1;
        this.b = i2;
        this.k++;
        wj4VarA.c = i2;
        wj4VarA.e = i;
        this.n.d[i2] = wj4VarA;
        this.d.a(wj4VarA);
        return wj4VarA;
    }

    public wj4 p() {
        if (this.k + 1 >= this.f) {
            y();
        }
        wj4 wj4VarA = a(wj4$a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        wj4VarA.c = i;
        this.n.d[i] = wj4VarA;
        return wj4VarA;
    }

    public wj4 q(Object obj) {
        wj4 wj4VarH = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        if (obj instanceof ti0) {
            ti0 ti0Var = (ti0) obj;
            wj4VarH = ti0Var.h();
            if (wj4VarH == null) {
                ti0Var.r(this.n);
                wj4VarH = ti0Var.h();
            }
            int i = wj4VarH.c;
            if (i != -1 && i <= this.b && this.n.d[i] != null) {
                return wj4VarH;
            }
            if (i != -1) {
                wj4VarH.e();
            }
            int i2 = this.b + 1;
            this.b = i2;
            this.k++;
            wj4VarH.c = i2;
            wj4VarH.j = wj4$a.UNRESTRICTED;
            this.n.d[i2] = wj4VarH;
        }
        return wj4VarH;
    }

    public qd r() {
        qd qdVar;
        boolean z = v;
        iv ivVar = this.n;
        if (z) {
            qdVar = (qd) ivVar.a.acquire();
            if (qdVar == null) {
                qdVar = new al2$b(this, this.n);
                y++;
            } else {
                qdVar.y();
            }
        } else {
            qdVar = (qd) ivVar.b.acquire();
            if (qdVar == null) {
                qdVar = new qd(this.n);
                x++;
            } else {
                qdVar.y();
            }
        }
        wj4.c();
        return qdVar;
    }

    public wj4 t() {
        if (this.k + 1 >= this.f) {
            y();
        }
        wj4 wj4VarA = a(wj4$a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        wj4VarA.c = i;
        this.n.d[i] = wj4VarA;
        return wj4VarA;
    }

    public final int u(al2$a al2_a) {
        float f;
        for (int i = 0; i < this.l; i++) {
            qd qdVar = this.g[i];
            if (qdVar.a.j != wj4$a.UNRESTRICTED) {
                float f2 = qdVar.b;
                float f3 = BitmapDescriptorFactory.HUE_RED;
                if (f2 < BitmapDescriptorFactory.HUE_RED) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f4 = Float.MAX_VALUE;
                        int i3 = 0;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        while (true) {
                            if (i3 >= this.l) {
                                break;
                            }
                            qd qdVar2 = this.g[i3];
                            if (qdVar2.a.j == wj4$a.UNRESTRICTED || qdVar2.f || qdVar2.b >= f3) {
                                f = f3;
                            } else if (u) {
                                int iF = qdVar2.e.f();
                                int i7 = 0;
                                while (i7 < iF) {
                                    wj4 wj4VarB = qdVar2.e.b(i7);
                                    float fE = qdVar2.e.e(wj4VarB);
                                    if (fE > f3) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f5 = wj4VarB.h[i8] / fE;
                                            if ((f5 < f4 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i5 = wj4VarB.c;
                                                i4 = i3;
                                                f4 = f5;
                                            }
                                        }
                                    }
                                    i7++;
                                    f3 = f3;
                                }
                                f = f3;
                            } else {
                                f = f3;
                                for (int i9 = 1; i9 < this.k; i9++) {
                                    wj4 wj4Var = this.n.d[i9];
                                    float fE2 = qdVar2.e.e(wj4Var);
                                    if (fE2 > f) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f6 = wj4Var.h[i10] / fE2;
                                            if ((f6 < f4 && i10 == i6) || i10 > i6) {
                                                i6 = i10;
                                                i4 = i3;
                                                i5 = i9;
                                                f4 = f6;
                                            }
                                        }
                                    }
                                }
                            }
                            i3++;
                            f3 = f;
                        }
                        float f7 = f3;
                        if (i4 != -1) {
                            qd qdVar3 = this.g[i4];
                            qdVar3.a.d = -1;
                            qdVar3.x(this.n.d[i5]);
                            wj4 wj4Var2 = qdVar3.a;
                            wj4Var2.d = i4;
                            wj4Var2.h(this, qdVar3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.k / 2) {
                            z = true;
                        }
                        f3 = f7;
                    }
                    return i2;
                }
            }
        }
        return 0;
    }

    public iv v() {
        return this.n;
    }

    public int x(Object obj) {
        wj4 wj4VarH = ((ti0) obj).h();
        if (wj4VarH != null) {
            return (int) (wj4VarH.f + 0.5f);
        }
        return 0;
    }

    public final void y() {
        int i = this.e * 2;
        this.e = i;
        this.g = (qd[]) Arrays.copyOf(this.g, i);
        iv ivVar = this.n;
        ivVar.d = (wj4[]) Arrays.copyOf(ivVar.d, this.e);
        int i2 = this.e;
        this.j = new boolean[i2];
        this.f = i2;
        this.m = i2;
    }

    public void z() {
        if (this.d.isEmpty()) {
            n();
            return;
        }
        if (!this.h && !this.i) {
            A(this.d);
            return;
        }
        for (int i = 0; i < this.l; i++) {
            if (!this.g[i].f) {
                A(this.d);
                return;
            }
        }
        n();
    }
}
