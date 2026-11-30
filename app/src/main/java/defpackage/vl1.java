package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vl1 extends tl1 {
    public vl1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, BiConsumer biConsumer, w63 w63Var) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, null, biConsumer);
        this.w = w63Var;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Type type = this.d;
        if (type == Float.class) {
            obj2 = c55.V(obj2);
        } else if (type == Double.class) {
            obj2 = c55.T(obj2);
        }
        if (obj2 == null && this.c == StackTraceElement[].class) {
            return;
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        this.x.accept(obj, obj2);
    }
}
