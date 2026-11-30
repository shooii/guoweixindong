package defpackage;

import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class v83 implements Function {
    public final /* synthetic */ Method a;

    public /* synthetic */ v83(Method method) {
        this.a = method;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return x83.f(this.a, obj);
    }
}
