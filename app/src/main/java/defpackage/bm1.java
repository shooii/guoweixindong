package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bm1 extends ri1 {
    public final BiConsumer w;
    public final String x;
    public final boolean y;

    public bm1(String str, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, BiConsumer biConsumer) {
        super(str, cls, cls, i, j, str2, locale, obj, eg2Var, method, null);
        this.w = biConsumer;
        this.x = str2;
        this.y = "trim".equals(str2) || (j & xf2$d.TrimString.mask) != 0;
    }

    @Override // defpackage.ri1
    public boolean B(Class cls) {
        return true;
    }

    @Override // defpackage.ri1
    public void a(Object obj, int i) {
        c(obj, Integer.toString(i));
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        c(obj, Long.toString(j));
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        String string = ((obj2 instanceof String) || obj2 == null) ? (String) obj2 : obj2.toString();
        if (this.y && string != null) {
            string = string.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(string);
        }
        try {
            this.w.accept(obj, string);
        } catch (Exception e) {
            sj1.a("set ", super.toString(), e);
        }
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.E2();
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        String strE2 = xf2Var.E2();
        if (this.y && strE2 != null) {
            strE2 = strE2.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(strE2);
        }
        this.w.accept(obj, strE2);
    }
}
