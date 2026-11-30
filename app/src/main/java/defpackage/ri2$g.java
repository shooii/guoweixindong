package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.ObjIntConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$g implements ObjIntConsumer {
    public final Method a;

    public ri2$g(Method method) {
        this.a = method;
    }

    @Override // java.util.function.ObjIntConsumer
    public void accept(Object obj, int i) {
        try {
            this.a.invoke(obj, Integer.valueOf(i));
        } catch (IllegalAccessException | InvocationTargetException e) {
            od2.a("invoke error", e);
        }
    }
}
