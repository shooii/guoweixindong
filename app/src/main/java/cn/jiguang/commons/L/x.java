package cn.jiguang.commons.L;

import android.app.Application;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class x {
    private static void a(Class[] clsArr, Object[] objArr) throws Exception {
        if ((objArr != null ? objArr.length : 0) != (clsArr != null ? clsArr.length : 0)) {
            throw new Exception("argClasses' size is not equal to args' size");
        }
    }

    private static Object c() {
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("ReflectUtils", "getActivityThreadInActivityThreadStaticField: " + th.getMessage());
            return null;
        }
    }

    private static Object d() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("ReflectUtils", "getActivityThreadInActivityThreadStaticMethod: " + th.getMessage());
            return null;
        }
    }

    public static Application e() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", null).invoke(a(), null);
            if (objInvoke == null) {
                return null;
            }
            return (Application) objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object a(Object obj, String str, Object[] objArr, Class[] clsArr) throws Exception {
        a(obj);
        a(clsArr, objArr);
        return obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
    }

    private static void a(Object obj) throws Exception {
        if (obj == null) {
            throw new Exception("owner can not be null");
        }
    }

    public static Object a() {
        Object objC = c();
        return objC != null ? objC : d();
    }
}
