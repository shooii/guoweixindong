package cn.jpush.android.ad;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m {
    public static Object a(Object obj, String str, Class[] clsArr, Object[] objArr) throws Exception {
        Object objInvoke;
        Exception exc = null;
        if ((objArr != null ? objArr.length : 0) != (clsArr != null ? clsArr.length : 0)) {
            xm5.a("argClasses' size is not equal to args' size");
            return null;
        }
        Method method = obj.getClass().getMethod(str, clsArr);
        boolean zIsAccessible = method.isAccessible();
        if (!zIsAccessible) {
            method.setAccessible(true);
        }
        try {
            objInvoke = method.invoke(obj, objArr);
        } catch (Exception e) {
            exc = e;
            objInvoke = null;
        }
        if (!zIsAccessible) {
            method.setAccessible(false);
        }
        if (exc == null) {
            return objInvoke;
        }
        throw exc;
    }
}
