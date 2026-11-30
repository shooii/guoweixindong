package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qk1 extends ri1 {
    public final BiConsumer w;

    public qk1(String str, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, BiConsumer biConsumer) {
        super(str, cls, cls, i, j, str2, locale, obj, eg2Var, method, null);
        this.w = biConsumer;
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        Integer numZ = c55.Z(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.h(numZ);
        }
        this.w.accept(obj, numZ);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.S1();
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) throws Exception {
        Integer numS1;
        try {
            numS1 = xf2Var.S1();
        } catch (Exception e) {
            if ((xf2Var.Y(this.e) & xf2$d.NullOnError.mask) == 0) {
                throw e;
            }
            numS1 = null;
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.h(numS1);
        }
        this.w.accept(obj, numS1);
    }
}
