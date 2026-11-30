package defpackage;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class an2 {
    public static xm2 a(xm2 xm2Var, xm2 xm2Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < xm2Var.f() + xm2Var2.f()) {
            Locale localeC = i < xm2Var.f() ? xm2Var.c(i) : xm2Var2.c(i - xm2Var.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i++;
        }
        return xm2.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static xm2 b(xm2 xm2Var, xm2 xm2Var2) {
        return (xm2Var == null || xm2Var.e()) ? xm2.d() : a(xm2Var, xm2Var2);
    }
}
