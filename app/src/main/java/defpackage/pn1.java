package defpackage;

import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pn1 extends on1 {
    public final Function y;

    public pn1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, Short.class, null, method);
        this.y = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }
}
