package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class gt1 {
    public static final sh4 a = new sh4();

    public static boolean b(ClassLoader classLoader, String str) {
        try {
            return ws1.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Class c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        sh4 sh4Var = a;
        sh4 sh4Var2 = (sh4) sh4Var.get(classLoader);
        if (sh4Var2 == null) {
            sh4Var2 = new sh4();
            sh4Var.put(classLoader, sh4Var2);
        }
        Class cls = (Class) sh4Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        sh4Var2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e) {
            us1.a(str, ": make sure class is a valid subclass of Fragment", e);
            return null;
        } catch (ClassNotFoundException e2) {
            us1.a(str, ": make sure class name exists", e2);
            return null;
        }
    }

    public abstract ws1 a(ClassLoader classLoader, String str);
}
