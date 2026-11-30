package defpackage;

import java.util.Formatter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ux0 {
    public final rt a;
    public final ad0[] b;

    public ux0(rt rtVar) {
        this.a = new rt(rtVar);
        this.b = new ad0[(rtVar.e() - rtVar.g()) + 1];
    }

    public final rt a() {
        return this.a;
    }

    public final ad0 b(int i) {
        return this.b[e(i)];
    }

    public final ad0 c(int i) {
        ad0 ad0Var;
        ad0 ad0Var2;
        ad0 ad0VarB = b(i);
        if (ad0VarB != null) {
            return ad0VarB;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int iE = e(i) - i2;
            if (iE >= 0 && (ad0Var2 = this.b[iE]) != null) {
                return ad0Var2;
            }
            int iE2 = e(i) + i2;
            ad0[] ad0VarArr = this.b;
            if (iE2 < ad0VarArr.length && (ad0Var = ad0VarArr[iE2]) != null) {
                return ad0Var;
            }
        }
        return null;
    }

    public final ad0[] d() {
        return this.b;
    }

    public final int e(int i) {
        return i - this.a.g();
    }

    public final void f(int i, ad0 ad0Var) {
        this.b[e(i)] = ad0Var;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (ad0 ad0Var : this.b) {
                if (ad0Var == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(ad0Var.c()), Integer.valueOf(ad0Var.e()));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
