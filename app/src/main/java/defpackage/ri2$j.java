package defpackage;

import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$j implements ToLongFunction {
    public final Method a;

    public ri2$j(Method method) {
        this.a = method;
    }

    @Override // java.util.function.ToLongFunction
    public long applyAsLong(Object obj) {
        try {
            return ((Long) this.a.invoke(obj, null)).longValue();
        } catch (Exception e) {
            od2.a("applyAsLong error", e);
            return 0L;
        }
    }
}
