package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class rm5$a {
    public byte a;
    public String b;
    public xn5 c;
    public xn5 d;
    public xn5 e;
    public List f = new ArrayList();
    public List g = new ArrayList();

    public static boolean c(xn5 xn5Var, xn5 xn5Var2) {
        if (xn5Var == null || xn5Var2 == null) {
            return (xn5Var == null) == (xn5Var2 == null);
        }
        if ((xn5Var instanceof ao5) && (xn5Var2 instanceof ao5)) {
            ao5 ao5Var = (ao5) xn5Var;
            ao5 ao5Var2 = (ao5) xn5Var2;
            return ao5Var.j == ao5Var2.j && ao5Var.k == ao5Var2.k;
        }
        if ((xn5Var instanceof yn5) && (xn5Var2 instanceof yn5)) {
            yn5 yn5Var = (yn5) xn5Var;
            yn5 yn5Var2 = (yn5) xn5Var2;
            return yn5Var.l == yn5Var2.l && yn5Var.k == yn5Var2.k && yn5Var.j == yn5Var2.j;
        }
        if ((xn5Var instanceof bo5) && (xn5Var2 instanceof bo5)) {
            bo5 bo5Var = (bo5) xn5Var;
            bo5 bo5Var2 = (bo5) xn5Var2;
            return bo5Var.j == bo5Var2.j && bo5Var.k == bo5Var2.k;
        }
        if ((xn5Var instanceof co5) && (xn5Var2 instanceof co5)) {
            co5 co5Var = (co5) xn5Var;
            co5 co5Var2 = (co5) xn5Var2;
            if (co5Var.j == co5Var2.j && co5Var.k == co5Var2.k) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        this.a = (byte) 0;
        this.b = "";
        this.c = null;
        this.d = null;
        this.e = null;
        this.f.clear();
        this.g.clear();
    }

    public final void b(byte b, String str, List list) {
        a();
        this.a = b;
        this.b = str;
        if (list != null) {
            this.f.addAll(list);
            for (xn5 xn5Var : this.f) {
                boolean z = xn5Var.i;
                if (!z && xn5Var.h) {
                    this.d = xn5Var;
                } else if (z && xn5Var.h) {
                    this.e = xn5Var;
                }
            }
        }
        xn5 xn5Var2 = this.d;
        if (xn5Var2 == null) {
            xn5Var2 = this.e;
        }
        this.c = xn5Var2;
    }

    public final String toString() {
        return "CellInfo{radio=" + ((int) this.a) + ", operator='" + this.b + "', mainCell=" + this.c + ", mainOldInterCell=" + this.d + ", mainNewInterCell=" + this.e + ", cells=" + this.f + ", historyMainCellList=" + this.g + '}';
    }
}
