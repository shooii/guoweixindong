package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$e implements BiFunction {
    public final Method a;

    public ri2$e(Method method) {
        this.a = method;
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        try {
            boolean zIsStatic = Modifier.isStatic(this.a.getModifiers());
            Method method = this.a;
            return zIsStatic ? method.invoke(null, obj, obj2) : method.invoke(obj, obj2);
        } catch (IllegalAccessException | InvocationTargetException e) {
            od2.a("invoke error", e);
            return null;
        }
    }
}
