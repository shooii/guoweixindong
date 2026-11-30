package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xj4 implements qd$a {
    public static float n = 0.001f;
    public final int a = -1;
    public int b = 16;
    public int c = 16;
    public int[] d = new int[16];
    public int[] e = new int[16];
    public int[] f = new int[16];
    public float[] g = new float[16];
    public int[] h = new int[16];
    public int[] i = new int[16];
    public int j = 0;
    public int k = -1;
    public final qd l;
    public final iv m;

    public xj4(qd qdVar, iv ivVar) {
        this.l = qdVar;
        this.m = ivVar;
        clear();
    }

    @Override // defpackage.qd$a
    public boolean a(wj4 wj4Var) {
        return p(wj4Var) != -1;
    }

    @Override // defpackage.qd$a
    public wj4 b(int i) {
        int i2 = this.j;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.m.d[this.f[i3]];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // defpackage.qd$a
    public void c() {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // defpackage.qd$a
    public void clear() {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            wj4 wj4VarB = b(i2);
            if (wj4VarB != null) {
                wj4VarB.d(this.l);
            }
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.f[i3] = -1;
            this.e[i3] = -1;
        }
        for (int i4 = 0; i4 < this.c; i4++) {
            this.d[i4] = -1;
        }
        this.j = 0;
        this.k = -1;
    }

    @Override // defpackage.qd$a
    public float d(qd qdVar, boolean z) {
        float fE = e(qdVar.a);
        i(qdVar.a, z);
        xj4 xj4Var = (xj4) qdVar.e;
        int iF = xj4Var.f();
        int i = 0;
        int i2 = 0;
        while (i < iF) {
            int i3 = xj4Var.f[i2];
            if (i3 != -1) {
                g(this.m.d[i3], xj4Var.g[i2] * fE, z);
                i++;
            }
            i2++;
        }
        return fE;
    }

    @Override // defpackage.qd$a
    public float e(wj4 wj4Var) {
        int iP = p(wj4Var);
        return iP != -1 ? this.g[iP] : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd$a
    public int f() {
        return this.j;
    }

    @Override // defpackage.qd$a
    public void g(wj4 wj4Var, float f, boolean z) {
        float f2 = n;
        if (f <= (-f2) || f >= f2) {
            int iP = p(wj4Var);
            if (iP == -1) {
                k(wj4Var, f);
                return;
            }
            float[] fArr = this.g;
            float f3 = fArr[iP] + f;
            fArr[iP] = f3;
            float f4 = n;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iP] = 0.0f;
            i(wj4Var, z);
        }
    }

    @Override // defpackage.qd$a
    public float h(int i) {
        int i2 = this.j;
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.g[i3];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                return BitmapDescriptorFactory.HUE_RED;
            }
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // defpackage.qd$a
    public float i(wj4 wj4Var, boolean z) {
        int iP = p(wj4Var);
        if (iP == -1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        r(wj4Var);
        float f = this.g[iP];
        if (this.k == iP) {
            this.k = this.i[iP];
        }
        this.f[iP] = -1;
        int[] iArr = this.h;
        int i = iArr[iP];
        if (i != -1) {
            int[] iArr2 = this.i;
            iArr2[i] = iArr2[iP];
        }
        int i2 = this.i[iP];
        if (i2 != -1) {
            iArr[i2] = iArr[iP];
        }
        this.j--;
        wj4Var.m--;
        if (z) {
            wj4Var.d(this.l);
        }
        return f;
    }

    @Override // defpackage.qd$a
    public void j(float f) {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] / f;
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // defpackage.qd$a
    public void k(wj4 wj4Var, float f) {
        float f2 = n;
        if (f > (-f2) && f < f2) {
            i(wj4Var, true);
            return;
        }
        if (this.j == 0) {
            m(0, wj4Var, f);
            l(wj4Var, 0);
            this.k = 0;
            return;
        }
        int iP = p(wj4Var);
        if (iP != -1) {
            this.g[iP] = f;
            return;
        }
        if (this.j + 1 >= this.b) {
            o();
        }
        int i = this.j;
        int i2 = this.k;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.f[i2];
            int i6 = wj4Var.c;
            if (i5 == i6) {
                this.g[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.i[i2];
            if (i2 == -1) {
                break;
            }
        }
        q(i3, wj4Var, f);
    }

    public final void l(wj4 wj4Var, int i) {
        int[] iArr;
        int i2 = wj4Var.c % this.c;
        int[] iArr2 = this.d;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.e;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.e[i] = -1;
    }

    public final void m(int i, wj4 wj4Var, float f) {
        this.f[i] = wj4Var.c;
        this.g[i] = f;
        this.h[i] = -1;
        this.i[i] = -1;
        wj4Var.a(this.l);
        wj4Var.m++;
        this.j++;
    }

    public final int n() {
        for (int i = 0; i < this.b; i++) {
            if (this.f[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    public final void o() {
        int i = this.b * 2;
        this.f = Arrays.copyOf(this.f, i);
        this.g = Arrays.copyOf(this.g, i);
        this.h = Arrays.copyOf(this.h, i);
        this.i = Arrays.copyOf(this.i, i);
        this.e = Arrays.copyOf(this.e, i);
        for (int i2 = this.b; i2 < i; i2++) {
            this.f[i2] = -1;
            this.e[i2] = -1;
        }
        this.b = i;
    }

    public int p(wj4 wj4Var) {
        if (this.j != 0 && wj4Var != null) {
            int i = wj4Var.c;
            int i2 = this.d[i % this.c];
            if (i2 == -1) {
                return -1;
            }
            if (this.f[i2] == i) {
                return i2;
            }
            do {
                i2 = this.e[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.f[i2] != i);
            if (i2 != -1 && this.f[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void q(int i, wj4 wj4Var, float f) {
        int[] iArr;
        int iN = n();
        m(iN, wj4Var, f);
        int[] iArr2 = this.h;
        if (i != -1) {
            iArr2[iN] = i;
            iArr = this.i;
            iArr[iN] = iArr[i];
            iArr[i] = iN;
        } else {
            iArr2[iN] = -1;
            int i2 = this.j;
            iArr = this.i;
            if (i2 > 0) {
                iArr[iN] = this.k;
                this.k = iN;
            } else {
                iArr[iN] = -1;
            }
        }
        int i3 = iArr[iN];
        if (i3 != -1) {
            iArr2[i3] = iN;
        }
        l(wj4Var, iN);
    }

    public final void r(wj4 wj4Var) {
        int[] iArr;
        int i;
        int i2 = wj4Var.c;
        int i3 = i2 % this.c;
        int[] iArr2 = this.d;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.f[i4] == i2) {
            int[] iArr3 = this.e;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.e;
            i = iArr[i4];
            if (i == -1 || this.f[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.f[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    public String toString() {
        String strConcat = hashCode() + " { ";
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            wj4 wj4VarB = b(i2);
            if (wj4VarB != null) {
                String str = strConcat + wj4VarB + " = " + h(i2) + " ";
                int iP = p(wj4VarB);
                String strConcat2 = str.concat("[p: ");
                String strConcat3 = (this.h[iP] != -1 ? strConcat2 + this.m.d[this.f[this.h[iP]]] : strConcat2.concat("none")).concat(", n: ");
                strConcat = (this.i[iP] != -1 ? strConcat3 + this.m.d[this.f[this.i[iP]]] : strConcat3.concat("none")).concat("]");
            }
        }
        return strConcat + " }";
    }
}
