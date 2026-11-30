package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qd implements al2$a {
    public qd$a e;
    public wj4 a = null;
    public float b = BitmapDescriptorFactory.HUE_RED;
    public boolean c = false;
    public ArrayList d = new ArrayList();
    public boolean f = false;

    public qd(iv ivVar) {
        this.e = new md(this, ivVar);
    }

    public void A(al2 al2Var, wj4 wj4Var, boolean z) {
        if (wj4Var == null || !wj4Var.g) {
            return;
        }
        this.b += wj4Var.f * this.e.e(wj4Var);
        this.e.i(wj4Var, z);
        if (z) {
            wj4Var.d(this);
        }
        if (al2.t && this.e.f() == 0) {
            this.f = true;
            al2Var.a = true;
        }
    }

    public void B(al2 al2Var, qd qdVar, boolean z) {
        this.b += qdVar.b * this.e.d(qdVar, z);
        if (z) {
            qdVar.a.d(this);
        }
        if (al2.t && this.a != null && this.e.f() == 0) {
            this.f = true;
            al2Var.a = true;
        }
    }

    public void C(al2 al2Var, wj4 wj4Var, boolean z) {
        if (wj4Var == null || !wj4Var.n) {
            return;
        }
        float fE = this.e.e(wj4Var);
        this.b += wj4Var.p * fE;
        this.e.i(wj4Var, z);
        if (z) {
            wj4Var.d(this);
        }
        this.e.g(al2Var.n.d[wj4Var.o], fE, z);
        if (al2.t && this.e.f() == 0) {
            this.f = true;
            al2Var.a = true;
        }
    }

    public void D(al2 al2Var) {
        ArrayList arrayList;
        if (al2Var.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iF = this.e.f();
            for (int i = 0; i < iF; i++) {
                wj4 wj4VarB = this.e.b(i);
                if (wj4VarB.d != -1 || wj4VarB.g || wj4VarB.n) {
                    this.d.add(wj4VarB);
                }
            }
            int size = this.d.size();
            if (size > 0) {
                int i2 = 0;
                while (true) {
                    arrayList = this.d;
                    if (i2 >= size) {
                        break;
                    }
                    wj4 wj4Var = (wj4) arrayList.get(i2);
                    if (wj4Var.g) {
                        A(al2Var, wj4Var, true);
                    } else if (wj4Var.n) {
                        C(al2Var, wj4Var, true);
                    } else {
                        B(al2Var, al2Var.g[wj4Var.d], true);
                    }
                    i2++;
                }
                arrayList.clear();
            } else {
                z = true;
            }
        }
        if (al2.t && this.a != null && this.e.f() == 0) {
            this.f = true;
            al2Var.a = true;
        }
    }

    @Override // defpackage.al2$a
    public void a(wj4 wj4Var) {
        int i = wj4Var.e;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.e.k(wj4Var, f);
    }

    @Override // defpackage.al2$a
    public wj4 b(al2 al2Var, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // defpackage.al2$a
    public void c(al2$a al2_a) {
        if (al2_a instanceof qd) {
            qd qdVar = (qd) al2_a;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < qdVar.e.f(); i++) {
                this.e.g(qdVar.e.b(i), qdVar.e.h(i), true);
            }
        }
    }

    @Override // defpackage.al2$a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = BitmapDescriptorFactory.HUE_RED;
    }

    public qd d(al2 al2Var, int i) {
        this.e.k(al2Var.o(i, "ep"), 1.0f);
        this.e.k(al2Var.o(i, "em"), -1.0f);
        return this;
    }

    public qd e(wj4 wj4Var, int i) {
        this.e.k(wj4Var, i);
        return this;
    }

    public boolean f(al2 al2Var) {
        boolean z;
        wj4 wj4VarG = g(al2Var);
        if (wj4VarG == null) {
            z = true;
        } else {
            x(wj4VarG);
            z = false;
        }
        if (this.e.f() == 0) {
            this.f = true;
        }
        return z;
    }

    public wj4 g(al2 al2Var) {
        int iF = this.e.f();
        wj4 wj4Var = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        wj4 wj4Var2 = null;
        for (int i = 0; i < iF; i++) {
            float fH = this.e.h(i);
            wj4 wj4VarB = this.e.b(i);
            if (wj4VarB.j == wj4$a.UNRESTRICTED) {
                if (wj4Var == null || f > fH) {
                    boolean zU = u(wj4VarB, al2Var);
                    z = zU;
                    f = fH;
                    wj4Var = wj4VarB;
                } else if (!z && u(wj4VarB, al2Var)) {
                    f = fH;
                    wj4Var = wj4VarB;
                    z = true;
                }
            } else if (wj4Var == null && fH < BitmapDescriptorFactory.HUE_RED) {
                if (wj4Var2 == null || f2 > fH) {
                    boolean zU2 = u(wj4VarB, al2Var);
                    z2 = zU2;
                    f2 = fH;
                    wj4Var2 = wj4VarB;
                } else if (!z2 && u(wj4VarB, al2Var)) {
                    f2 = fH;
                    wj4Var2 = wj4VarB;
                    z2 = true;
                }
            }
        }
        return wj4Var != null ? wj4Var : wj4Var2;
    }

    @Override // defpackage.al2$a
    public wj4 getKey() {
        return this.a;
    }

    public qd h(wj4 wj4Var, wj4 wj4Var2, int i, float f, wj4 wj4Var3, wj4 wj4Var4, int i2) {
        if (wj4Var2 == wj4Var3) {
            this.e.k(wj4Var, 1.0f);
            this.e.k(wj4Var4, 1.0f);
            this.e.k(wj4Var2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            this.e.k(wj4Var3, -1.0f);
            this.e.k(wj4Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
                return this;
            }
        } else {
            if (f <= BitmapDescriptorFactory.HUE_RED) {
                this.e.k(wj4Var, -1.0f);
                this.e.k(wj4Var2, 1.0f);
                this.b = i;
                return this;
            }
            qd$a qd_a = this.e;
            if (f >= 1.0f) {
                qd_a.k(wj4Var4, -1.0f);
                this.e.k(wj4Var3, 1.0f);
                this.b = -i2;
                return this;
            }
            float f2 = 1.0f - f;
            qd_a.k(wj4Var, f2 * 1.0f);
            this.e.k(wj4Var2, f2 * (-1.0f));
            this.e.k(wj4Var3, (-1.0f) * f);
            this.e.k(wj4Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
                return this;
            }
        }
        return this;
    }

    public qd i(wj4 wj4Var, int i) {
        this.a = wj4Var;
        float f = i;
        wj4Var.f = f;
        this.b = f;
        this.f = true;
        return this;
    }

    @Override // defpackage.al2$a
    public boolean isEmpty() {
        return this.a == null && this.b == BitmapDescriptorFactory.HUE_RED && this.e.f() == 0;
    }

    public qd j(wj4 wj4Var, wj4 wj4Var2, float f) {
        this.e.k(wj4Var, -1.0f);
        this.e.k(wj4Var2, f);
        return this;
    }

    public qd k(wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, wj4 wj4Var4, float f) {
        this.e.k(wj4Var, -1.0f);
        this.e.k(wj4Var2, 1.0f);
        this.e.k(wj4Var3, f);
        this.e.k(wj4Var4, -f);
        return this;
    }

    public qd l(float f, float f2, float f3, wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, wj4 wj4Var4) {
        this.b = BitmapDescriptorFactory.HUE_RED;
        if (f2 == BitmapDescriptorFactory.HUE_RED || f == f3) {
            this.e.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            this.e.k(wj4Var4, 1.0f);
            this.e.k(wj4Var3, -1.0f);
            return this;
        }
        if (f == BitmapDescriptorFactory.HUE_RED) {
            this.e.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            return this;
        }
        qd$a qd_a = this.e;
        if (f3 == BitmapDescriptorFactory.HUE_RED) {
            qd_a.k(wj4Var3, 1.0f);
            this.e.k(wj4Var4, -1.0f);
            return this;
        }
        float f4 = (f / f2) / (f3 / f2);
        qd_a.k(wj4Var, 1.0f);
        this.e.k(wj4Var2, -1.0f);
        this.e.k(wj4Var4, f4);
        this.e.k(wj4Var3, -f4);
        return this;
    }

    public qd m(wj4 wj4Var, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.k(wj4Var, 1.0f);
            return this;
        }
        this.b = i;
        this.e.k(wj4Var, -1.0f);
        return this;
    }

    public qd n(wj4 wj4Var, wj4 wj4Var2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        qd$a qd_a = this.e;
        if (z) {
            qd_a.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            return this;
        }
        qd_a.k(wj4Var, -1.0f);
        this.e.k(wj4Var2, 1.0f);
        return this;
    }

    public qd o(wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        qd$a qd_a = this.e;
        if (z) {
            qd_a.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            this.e.k(wj4Var3, -1.0f);
            return this;
        }
        qd_a.k(wj4Var, -1.0f);
        this.e.k(wj4Var2, 1.0f);
        this.e.k(wj4Var3, 1.0f);
        return this;
    }

    public qd p(wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        qd$a qd_a = this.e;
        if (z) {
            qd_a.k(wj4Var, 1.0f);
            this.e.k(wj4Var2, -1.0f);
            this.e.k(wj4Var3, 1.0f);
            return this;
        }
        qd_a.k(wj4Var, -1.0f);
        this.e.k(wj4Var2, 1.0f);
        this.e.k(wj4Var3, -1.0f);
        return this;
    }

    public qd q(wj4 wj4Var, wj4 wj4Var2, wj4 wj4Var3, wj4 wj4Var4, float f) {
        this.e.k(wj4Var3, 0.5f);
        this.e.k(wj4Var4, 0.5f);
        this.e.k(wj4Var, -0.5f);
        this.e.k(wj4Var2, -0.5f);
        this.b = -f;
        return this;
    }

    public void r() {
        float f = this.b;
        if (f < BitmapDescriptorFactory.HUE_RED) {
            this.b = f * (-1.0f);
            this.e.c();
        }
    }

    public boolean s() {
        wj4 wj4Var = this.a;
        if (wj4Var != null) {
            return wj4Var.j == wj4$a.UNRESTRICTED || this.b >= BitmapDescriptorFactory.HUE_RED;
        }
        return false;
    }

    public boolean t(wj4 wj4Var) {
        return this.e.a(wj4Var);
    }

    public String toString() {
        return z();
    }

    public final boolean u(wj4 wj4Var, al2 al2Var) {
        return wj4Var.m <= 1;
    }

    public wj4 v(wj4 wj4Var) {
        return w(null, wj4Var);
    }

    public final wj4 w(boolean[] zArr, wj4 wj4Var) {
        wj4$a wj4_a;
        int iF = this.e.f();
        wj4 wj4Var2 = null;
        float f = 0.0f;
        for (int i = 0; i < iF; i++) {
            float fH = this.e.h(i);
            if (fH < BitmapDescriptorFactory.HUE_RED) {
                wj4 wj4VarB = this.e.b(i);
                if ((zArr == null || !zArr[wj4VarB.c]) && wj4VarB != wj4Var && (((wj4_a = wj4VarB.j) == wj4$a.SLACK || wj4_a == wj4$a.ERROR) && fH < f)) {
                    f = fH;
                    wj4Var2 = wj4VarB;
                }
            }
        }
        return wj4Var2;
    }

    public void x(wj4 wj4Var) {
        wj4 wj4Var2 = this.a;
        if (wj4Var2 != null) {
            this.e.k(wj4Var2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fI = this.e.i(wj4Var, true) * (-1.0f);
        this.a = wj4Var;
        if (fI == 1.0f) {
            return;
        }
        this.b /= fI;
        this.e.j(fI);
    }

    public void y() {
        this.a = null;
        this.e.clear();
        this.b = BitmapDescriptorFactory.HUE_RED;
        this.f = false;
    }

    public String z() {
        boolean z;
        String strConcat = (this.a == null ? "0" : "" + this.a).concat(" = ");
        if (this.b != BitmapDescriptorFactory.HUE_RED) {
            strConcat = strConcat + this.b;
            z = true;
        } else {
            z = false;
        }
        int iF = this.e.f();
        for (int i = 0; i < iF; i++) {
            wj4 wj4VarB = this.e.b(i);
            if (wj4VarB != null) {
                float fH = this.e.h(i);
                if (fH != BitmapDescriptorFactory.HUE_RED) {
                    String string = wj4VarB.toString();
                    if (z) {
                        if (fH > BitmapDescriptorFactory.HUE_RED) {
                            strConcat = strConcat + " + ";
                        } else {
                            strConcat = strConcat + " - ";
                            fH *= -1.0f;
                        }
                    } else if (fH < BitmapDescriptorFactory.HUE_RED) {
                        strConcat = strConcat + "- ";
                        fH *= -1.0f;
                    }
                    strConcat = fH == 1.0f ? strConcat + string : strConcat + fH + " " + string;
                    z = true;
                }
            }
        }
        if (z) {
            return strConcat;
        }
        return strConcat + "0.0";
    }

    public qd() {
    }
}
