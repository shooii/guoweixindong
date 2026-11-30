package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n25 {
    public final int a;
    public final k54[] b;
    public final xc1[] c;
    public final o25 d;
    public final Object e;

    public n25(k54[] k54VarArr, xc1[] xc1VarArr, o25 o25Var, Object obj) {
        fw3.d(k54VarArr.length == xc1VarArr.length);
        this.b = k54VarArr;
        this.c = (xc1[]) xc1VarArr.clone();
        this.d = o25Var;
        this.e = obj;
        this.a = k54VarArr.length;
    }

    public boolean a(n25 n25Var) {
        if (n25Var == null || n25Var.c.length != this.c.length) {
            return false;
        }
        for (int i = 0; i < this.c.length; i++) {
            if (!b(n25Var, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(n25 n25Var, int i) {
        return n25Var != null && Objects.equals(this.b[i], n25Var.b[i]) && Objects.equals(this.c[i], n25Var.c[i]);
    }

    public boolean c(int i) {
        return this.b[i] != null;
    }
}
