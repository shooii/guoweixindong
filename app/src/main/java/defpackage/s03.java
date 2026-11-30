package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class s03 {
    public static final s03 a = new s03();
    public static final s03$a b = new s03$a(null, null, null);
    public static s03$a c;

    public final s03$a a(mn mnVar) {
        try {
            s03$a s03_a = new s03$a(Class.class.getDeclaredMethod("getModule", null), mnVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), mnVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            c = s03_a;
            return s03_a;
        } catch (Exception unused) {
            s03$a s03_a2 = b;
            c = s03_a2;
            return s03_a2;
        }
    }

    public final String b(mn mnVar) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        mnVar.getClass();
        s03$a s03_aA = c;
        if (s03_aA == null) {
            s03_aA = a(mnVar);
        }
        if (s03_aA != b && (method = s03_aA.a) != null && (objInvoke = method.invoke(mnVar.getClass(), null)) != null && (method2 = s03_aA.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = s03_aA.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
