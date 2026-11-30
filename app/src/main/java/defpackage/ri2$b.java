package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri2$b implements Function {
    public final Constructor a;

    public ri2$b(Constructor constructor) {
        this.a = constructor;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        try {
            return this.a.newInstance(obj);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            od2.a("invoke error", e);
            return null;
        }
    }
}
