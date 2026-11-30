package cn.jiguang.u;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private static Long a;
    private static Boolean b;
    private static Boolean c;
    private static String d;
    private static volatile Class<?> e;
    private static volatile Method f;
    private static Boolean h;
    private static volatile Class<?> i;
    private static LinkedList<String> k;
    private static final Object g = new Object();
    private static final Object j = new Object();

    public static Object a(Context context, String str, int i2, String str2, Bundle bundle, Object... objArr) {
        try {
            if (e == null) {
                synchronized (g) {
                    try {
                        if (e == null) {
                            int i3 = JCoreManager.a;
                            e = JCoreManager.class;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (f == null) {
                f = e.getDeclaredMethod("onEvent", Context.class, String.class, Integer.TYPE, String.class, Bundle.class, Object[].class);
            }
            if (f != null) {
                return f.invoke(null, context, str, Integer.valueOf(i2), str2, bundle, objArr);
            }
        } catch (Throwable th2) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when invokeOnEvent." + th2.getMessage());
        }
        return null;
    }

    public static int b() {
        try {
            Field declaredField = f().getDeclaredField("SDK_VERSION_INT");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return 0;
        } catch (Throwable th) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when getJCoreSDKVersion." + th.getMessage());
            return 0;
        }
    }

    public static String c() {
        try {
            Field declaredField = f().getDeclaredField("APP_KEY");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            return obj instanceof String ? (String) obj : "";
        } catch (Throwable th) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when getJCoreSDKVersion." + th.getMessage());
            return "";
        }
    }

    public static boolean d() {
        try {
            Boolean bool = h;
            if (bool == null) {
                Field field = f().getField("INTERNAL_USE");
                field.setAccessible(true);
                Object obj = field.get(null);
                if (obj instanceof Boolean) {
                    h = (Boolean) obj;
                }
                bool = h;
            }
            return bool.booleanValue();
        } catch (Throwable th) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when isInternalUse." + th.getMessage());
            return false;
        }
    }

    public static LinkedList<String> e() {
        try {
            LinkedList<String> linkedList = k;
            if (linkedList != null && linkedList.size() > 0) {
                return k;
            }
            Field declaredField = f().getDeclaredField("TUU");
            declaredField.setAccessible(true);
            LinkedList<String> linkedList2 = (LinkedList) declaredField.get(null);
            k = linkedList2;
            return linkedList2;
        } catch (Throwable th) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when isDebugModel." + th.getMessage());
            return null;
        }
    }

    private static Class<?> f() {
        try {
            if (i == null) {
                synchronized (j) {
                    try {
                        if (i == null) {
                            String str = JConstants.APP_KEY;
                            i = JConstants.class;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.t.b.e("JCoreBridge", "error occured when getJConstants." + th2.getMessage());
        }
        return i;
    }

    public static boolean c(Context context) {
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        Object objA = a(context, null, 121, null, null, new Object[0]);
        if (!(objA instanceof Boolean)) {
            return false;
        }
        Boolean bool2 = (Boolean) objA;
        c = bool2;
        return bool2.booleanValue();
    }

    public static boolean b(Context context) {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Object objA = a(context, null, 123, null, null, new Object[0]);
        if (!(objA instanceof Boolean)) {
            return false;
        }
        Boolean bool2 = (Boolean) objA;
        b = bool2;
        return bool2.booleanValue();
    }

    public static String d(Context context) {
        String str = d;
        if (str != null) {
            return str;
        }
        Object objA = a(context, null, 6, null, null, new Object[0]);
        if (!(objA instanceof String)) {
            return null;
        }
        String str2 = (String) objA;
        d = str2;
        return str2;
    }

    public static PackageInfo a(Context context, Object... objArr) {
        Object objA = a(context, null, 98, null, null, objArr);
        if (objA instanceof PackageInfo) {
            return (PackageInfo) objA;
        }
        return null;
    }

    public static long a(Context context) {
        Long l = a;
        if (l != null) {
            return l.longValue();
        }
        Object objA = a(context, null, 20, null, null, new Object[0]);
        if (objA instanceof Long) {
            Long l2 = (Long) objA;
            if (l2.longValue() > 0) {
                a = l2;
                return l2.longValue();
            }
        }
        return 0L;
    }

    public static Map<Integer, Bundle> a() {
        try {
            int i2 = ActionManager.a;
            Object objInvoke = ActionManager.class.getDeclaredMethod("loadPInfo", null).invoke(ActionManager.class.getDeclaredMethod("getInstance", null).invoke(null, null), null);
            if (objInvoke instanceof Map) {
                return (Map) objInvoke;
            }
        } catch (Throwable th) {
            cn.jiguang.t.b.b("JCoreBridge", "error occured when getUid." + th.getMessage());
        }
        return null;
    }

    public static void a(Context context, String str, long j2, int i2) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("type", "dy");
        bundle.putLong("req", j2);
        bundle.putLong("res", i2);
        a(context, null, 122, null, bundle, new Object[0]);
    }
}
