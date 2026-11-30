package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class al5 {
    public static int a = 0;
    public static String b = "";
    public static HashMap c;
    public static HashMap d;
    public static HashMap e;
    public static al5 f;

    public al5() {
        uq5.M();
    }

    public static int a(fl5 fl5Var, long j) {
        try {
            k(fl5Var);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int iW = fl5Var.w();
            if (fl5Var.y() != fl5$a.FIX && fl5Var.y() != fl5$a.SINGLE) {
                long j2 = iW;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(1000, fl5Var.w());
            }
            return iW;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static al5 b() {
        al5 al5Var = f;
        if (al5Var != null) {
            return al5Var;
        }
        al5 al5Var2 = new al5();
        f = al5Var2;
        return al5Var2;
    }

    public static gl5 c(fl5 fl5Var) {
        return e(fl5Var, fl5Var.B());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public static gl5 d(fl5 fl5Var, fl5$b fl5_b, int i) throws sq5 {
        try {
            k(fl5Var);
            fl5Var.e(fl5_b);
            fl5Var.o(i);
            return new dl5().c(fl5Var);
        } catch (sq5 e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new sq5("未知的错误");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public static gl5 e(fl5 fl5Var, boolean z) throws sq5 {
        byte[] bArr;
        k(fl5Var);
        fl5Var.f(z ? fl5$c.HTTPS : fl5$c.HTTP);
        gl5 gl5VarD = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (g(fl5Var)) {
            boolean zI = i(fl5Var);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                gl5VarD = d(fl5Var, f(fl5Var, zI), j(fl5Var, zI));
            } catch (sq5 e2) {
                if ((e2.f() == 21 && fl5Var.y() == fl5$a.INTERRUPT_IO) || !zI) {
                    throw e2;
                }
                z2 = true;
            }
        }
        return (gl5VarD == null || (bArr = gl5VarD.a) == null || bArr.length <= 0) ? d(fl5Var, h(fl5Var, z2), a(fl5Var, jElapsedRealtime)) : gl5VarD;
    }

    public static fl5$b f(fl5 fl5Var, boolean z) {
        if (fl5Var.y() == fl5$a.FIX) {
            return fl5$b.FIX_NONDEGRADE;
        }
        if (fl5Var.y() == fl5$a.SINGLE) {
            return fl5$b.NEVER_GRADE;
        }
        return z ? fl5$b.FIRST_NONDEGRADE : fl5$b.NEVER_GRADE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public static boolean g(fl5 fl5Var) throws sq5 {
        k(fl5Var);
        try {
            String strM = fl5Var.m();
            if (TextUtils.isEmpty(strM)) {
                return false;
            }
            String host = new URL(strM).getHost();
            if (!TextUtils.isEmpty(fl5Var.s())) {
                host = fl5Var.s();
            }
            return uq5.S(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static fl5$b h(fl5 fl5Var, boolean z) {
        if (fl5Var.y() == fl5$a.FIX) {
            return z ? fl5$b.FIX_DEGRADE_BYERROR : fl5$b.FIX_DEGRADE_ONLY;
        }
        return z ? fl5$b.DEGRADE_BYERROR : fl5$b.DEGRADE_ONLY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public static boolean i(fl5 fl5Var) throws sq5 {
        k(fl5Var);
        try {
            if (!g(fl5Var)) {
                return true;
            }
            if (fl5Var.j().equals(fl5Var.m()) || fl5Var.y() == fl5$a.SINGLE || !uq5.w) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public static int j(fl5 fl5Var, boolean z) {
        try {
            k(fl5Var);
            int iW = fl5Var.w();
            int i = uq5.s;
            return (fl5Var.y() == fl5$a.FIX || fl5Var.y() == fl5$a.SINGLE || iW < i || !z) ? iW : i;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public static void k(fl5 fl5Var) throws sq5 {
        if (fl5Var == null) {
            throw new sq5("requeust is null");
        }
        if (fl5Var.j() == null || "".equals(fl5Var.j())) {
            throw new sq5("request url is empty");
        }
    }
}
