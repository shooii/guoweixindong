package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gl1 extends ri1 {
    public final BiConsumer w;

    public gl1(String str, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, BiConsumer biConsumer) {
        super(str, cls, cls, i, j, str2, locale, obj, eg2Var, method, null);
        this.w = biConsumer;
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        Byte bQ = c55.Q(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bQ);
        }
        this.w.accept(obj, bQ);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.S1();
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) throws Exception {
        Byte bValueOf = null;
        try {
            Integer numS1 = xf2Var.S1();
            if (numS1 != null) {
                bValueOf = Byte.valueOf(numS1.byteValue());
            }
        } catch (Exception e) {
            if ((xf2Var.Y(this.e) & xf2$d.NullOnError.mask) == 0) {
                throw e;
            }
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bValueOf);
        }
        this.w.accept(obj, bValueOf);
    }
}
