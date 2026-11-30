package defpackage;

import java.lang.reflect.Constructor;
import java.util.function.LongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$f implements LongFunction {
    public final Constructor a;

    public ri2$f(Constructor constructor) {
        this.a = constructor;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j) {
        try {
            return this.a.newInstance(Long.valueOf(j));
        } catch (Exception e) {
            od2.a("createInstance error", e);
            return null;
        }
    }
}
