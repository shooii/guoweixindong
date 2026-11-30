package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ao1 extends yn1 {
    public ao1(String str, int i, long j, String str2, String str3, Method method, Class cls) {
        super(str, i, j, str2, str3, cls, null, method);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        try {
            return this.j.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("invoke getter method error, ", this.a, e);
            return null;
        } catch (InvocationTargetException e2) {
            e = e2;
            Throwable cause = e.getCause();
            String str = "invoke getter method error, " + this.a;
            if (cause != null) {
                e = cause;
            }
            throw new ae2(str, e);
        }
    }
}
