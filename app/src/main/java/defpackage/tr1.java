package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class tr1 {
    public static final sp2 a = new sp2(16);
    public static final ExecutorService b = t54.a("fonts-androidx", 10, 10000);
    public static final Object c = new Object();
    public static final sh4 d = new sh4();

    public static String a(rr1 rr1Var, int i) {
        return rr1Var.d() + "-" + i;
    }

    public static int b(vr1$a vr1_a) {
        int i = 1;
        if (vr1_a.c() != 0) {
            return vr1_a.c() != 1 ? -3 : -2;
        }
        vr1$b[] vr1_bArrB = vr1_a.b();
        if (vr1_bArrB != null && vr1_bArrB.length != 0) {
            i = 0;
            for (vr1$b vr1_b : vr1_bArrB) {
                int iB = vr1_b.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i;
    }

    public static tr1$e c(String str, Context context, rr1 rr1Var, int i) {
        sp2 sp2Var = a;
        Typeface typeface = (Typeface) sp2Var.c(str);
        if (typeface != null) {
            return new tr1$e(typeface);
        }
        try {
            vr1$a vr1_aE = qr1.e(context, rr1Var, null);
            int iB = b(vr1_aE);
            if (iB != 0) {
                return new tr1$e(iB);
            }
            Typeface typefaceB = f55.b(context, null, vr1_aE.b(), i);
            if (typefaceB == null) {
                return new tr1$e(-3);
            }
            sp2Var.d(str, typefaceB);
            return new tr1$e(typefaceB);
        } catch (PackageManager$NameNotFoundException unused) {
            return new tr1$e(-1);
        }
    }

    public static Typeface d(Context context, rr1 rr1Var, int i, Executor executor, jy jyVar) {
        String strA = a(rr1Var, i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            jyVar.b(new tr1$e(typeface));
            return typeface;
        }
        tr1$b tr1_b = new tr1$b(jyVar);
        synchronized (c) {
            try {
                sh4 sh4Var = d;
                ArrayList arrayList = (ArrayList) sh4Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(tr1_b);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tr1_b);
                sh4Var.put(strA, arrayList2);
                tr1$c tr1_c = new tr1$c(strA, context, rr1Var, i);
                if (executor == null) {
                    executor = b;
                }
                t54.b(executor, tr1_c, new tr1$d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface e(Context context, rr1 rr1Var, jy jyVar, int i, int i2) {
        String strA = a(rr1Var, i);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            jyVar.b(new tr1$e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            tr1$e tr1_eC = c(strA, context, rr1Var, i);
            jyVar.b(tr1_eC);
            return tr1_eC.a;
        }
        try {
            tr1$e tr1_e = (tr1$e) t54.c(b, new tr1$a(strA, context, rr1Var, i), i2);
            jyVar.b(tr1_e);
            return tr1_e.a;
        } catch (InterruptedException unused) {
            jyVar.b(new tr1$e(-3));
            return null;
        }
    }
}
