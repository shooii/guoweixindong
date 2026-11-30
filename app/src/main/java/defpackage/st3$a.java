package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class st3$a {
    public static final st3$a a = new st3$a();
    public static final Method b;
    public static final Method c;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i];
            if (nc2.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (nc2.a(be.E(parameterTypes), Throwable.class)) {
                    break;
                }
            }
            i++;
        }
        b = method2;
        for (Method method3 : methods) {
            if (nc2.a(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
        }
        c = method;
    }
}
