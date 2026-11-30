package defpackage;

import java.lang.reflect.Method;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$i implements ToIntFunction {
    public final Method a;

    public ri2$i(Method method) {
        this.a = method;
    }

    @Override // java.util.function.ToIntFunction
    public int applyAsInt(Object obj) {
        try {
            return ((Integer) this.a.invoke(obj, null)).intValue();
        } catch (Exception e) {
            od2.a("applyAsInt error", e);
            return 0;
        }
    }
}
