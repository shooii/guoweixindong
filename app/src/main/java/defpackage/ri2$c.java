package defpackage;

import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$c implements Function {
    public final Method a;

    public ri2$c(Method method) {
        this.a = method;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        try {
            return this.a.invoke(null, obj);
        } catch (Exception e) {
            od2.a("createInstance error", e);
            return null;
        }
    }
}
