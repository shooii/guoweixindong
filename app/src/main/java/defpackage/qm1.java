package defpackage;

import java.lang.reflect.Method;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qm1 extends om1 {
    public final Predicate G;

    public qm1(String str, int i, long j, String str2, String str3, Method method, Predicate predicate) {
        super(str, i, j, str2, str3, Boolean.class, Boolean.class, null, method);
        this.G = predicate;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Boolean.valueOf(this.G.test(obj));
    }
}
