package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sl1 extends ri1 {
    public final BiConsumer w;

    public sl1(String str, Class cls, int i, long j, String str2, Locale locale, Number number, eg2 eg2Var, Method method, BiConsumer biConsumer) {
        super(str, cls, cls, i, j, str2, locale, number, eg2Var, method, null);
        this.w = biConsumer;
    }

    @Override // defpackage.ri1
    public void a(Object obj, int i) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(i);
        }
        this.w.accept(obj, Integer.valueOf(i));
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        this.w.accept(obj, Long.valueOf(j));
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        this.w.accept(obj, obj2);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.w2();
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) throws Exception {
        Number numberW2;
        try {
            numberW2 = xf2Var.w2();
        } catch (Exception e) {
            if ((xf2Var.Y(this.e) & xf2$d.NullOnError.mask) == 0) {
                throw e;
            }
            numberW2 = null;
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(numberW2);
        }
        this.w.accept(obj, numberW2);
    }
}
