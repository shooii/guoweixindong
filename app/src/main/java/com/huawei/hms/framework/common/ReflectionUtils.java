package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionUtils {
    private static final int DISABLE = 1;
    private static final int ENABLE = 2;
    private static final String TAG = "ReflectionUtils";
    private static final int UNCHECK = 0;
    private static int abtestStatus;

    public static boolean checkCompatible(String str, String str2, Class<?>... clsArr) {
        try {
            if (str == null || str2 == null) {
                Logger.w(TAG, "targetClass is  null or name is null:");
                return false;
            }
            Class.forName(str).getDeclaredMethod(str2, clsArr);
            Logger.v(TAG, "has method : ".concat(str2));
            return true;
        } catch (RuntimeException unused) {
            Logger.w(TAG, str + " RuntimeException");
            return false;
        } catch (Exception unused2) {
            Logger.w(TAG, str2 + " NoSuchMethodException");
            return false;
        }
    }

    private static Class<?> getClass(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Field getField(Object obj, String str) {
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                Field declaredField = obj.getClass().getDeclaredField(str);
                AccessController.doPrivileged(new ReflectionUtils$2(declaredField));
                return declaredField;
            } catch (IllegalArgumentException e) {
                Logger.e(TAG, "Exception in getField :: IllegalArgumentException:", e);
            } catch (NoSuchFieldException e2) {
                Logger.e(TAG, "Exception in getField :: NoSuchFieldException:", e2);
            } catch (SecurityException e3) {
                Logger.e(TAG, "not security int method getField,SecurityException:", e3);
            }
        }
        return null;
    }

    public static Object getFieldObj(Object obj, String str) {
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                Field declaredField = obj.getClass().getDeclaredField(str);
                AccessController.doPrivileged(new ReflectionUtils$1(declaredField));
                return declaredField.get(obj);
            } catch (IllegalAccessException e) {
                Logger.e(TAG, "Exception in getFieldObj :: IllegalAccessException:", e);
            } catch (IllegalArgumentException e2) {
                Logger.e(TAG, "Exception in getFieldObj :: IllegalArgumentException:", e2);
            } catch (NoSuchFieldException e3) {
                Logger.e(TAG, "Exception in getFieldObj :: NoSuchFieldException:", e3);
            } catch (SecurityException e4) {
                Logger.e(TAG, "not security int method getFieldObj,SecurityException:", e4);
            }
        }
        return null;
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null || str == null) {
            Logger.w(TAG, "targetClass is  null pr name is null:");
            return null;
        }
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            Logger.e(TAG, "NoSuchMethodException:", e);
            return null;
        } catch (SecurityException e2) {
            Logger.e(TAG, "SecurityException:", e2);
            return null;
        }
    }

    public static Object getStaticFieldObj(String str, String str2) {
        Class<?> cls;
        if (str != null && (cls = getClass(str)) != null && !TextUtils.isEmpty(str2)) {
            try {
                Field declaredField = cls.getDeclaredField(str2);
                AccessController.doPrivileged(new ReflectionUtils$3(declaredField));
                return declaredField.get(cls);
            } catch (IllegalAccessException e) {
                Logger.e(TAG, "Exception in getFieldObj :: IllegalAccessException:", e);
            } catch (IllegalArgumentException e2) {
                Logger.e(TAG, "Exception in getFieldObj :: IllegalArgumentException:", e2);
            } catch (NoSuchFieldException e3) {
                Logger.e(TAG, "Exception in getFieldObj :: NoSuchFieldException:", e3);
            } catch (SecurityException e4) {
                Logger.e(TAG, "not security int method getStaticFieldObj,SecurityException:", e4);
            }
        }
        return null;
    }

    private static Object invoke(Object obj, Method method, Object... objArr) throws UnsupportedOperationException {
        if (method == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (RuntimeException e) {
            Logger.e(TAG, "RuntimeException in invoke:", e);
            return null;
        } catch (Exception e2) {
            Logger.e(TAG, "Exception in invoke:", e2);
            return null;
        }
    }

    public static Object invokeStaticMethod(String str, String str2, Object... objArr) {
        Class[] clsArr;
        if (str == null) {
            return null;
        }
        if (objArr != null) {
            int length = objArr.length;
            clsArr = new Class[length];
            for (int i = 0; i < length; i++) {
                setClassType(clsArr, objArr[i], i);
            }
        } else {
            clsArr = null;
        }
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }

    public static boolean isAbTestEnable() {
        int i = abtestStatus;
        if (i != 0) {
            return i == 2;
        }
        boolean zCheckCompatible = checkCompatible("com.huawei.hms.network.abtest.ABHelper");
        abtestStatus = zCheckCompatible ? 2 : 1;
        return zCheckCompatible;
    }

    private static void setClassType(Class<?>[] clsArr, Object obj, int i) {
        if (obj instanceof Integer) {
            clsArr[i] = Integer.TYPE;
            return;
        }
        if (obj instanceof Long) {
            clsArr[i] = Long.TYPE;
            return;
        }
        if (obj instanceof Double) {
            clsArr[i] = Double.TYPE;
            return;
        }
        if (obj instanceof Float) {
            clsArr[i] = Float.TYPE;
            return;
        }
        if (obj instanceof Boolean) {
            clsArr[i] = Boolean.TYPE;
            return;
        }
        if (obj instanceof Character) {
            clsArr[i] = Character.TYPE;
            return;
        }
        if (obj instanceof Byte) {
            clsArr[i] = Byte.TYPE;
            return;
        }
        if (obj instanceof Void) {
            clsArr[i] = Void.TYPE;
        } else if (obj instanceof Short) {
            clsArr[i] = Short.TYPE;
        } else {
            clsArr[i] = obj.getClass();
        }
    }

    private static void tryLoadClass(String str) throws ClassNotFoundException {
        ClassLoader classLoader = ReflectionUtils.class.getClassLoader();
        if (classLoader == null) {
            throw new ClassNotFoundException("not found classloader");
        }
        classLoader.loadClass(str);
    }

    public static Object invokeStaticMethod(String str, String str2, Class<?>[] clsArr, Object... objArr) {
        Method method = getMethod(getClass(str), str2, clsArr);
        if (method == null) {
            return null;
        }
        return invoke(null, method, objArr);
    }

    public static boolean checkCompatible(String str) {
        try {
            tryLoadClass(str);
            return true;
        } catch (Exception unused) {
            Logger.w(TAG, str + "ClassNotFoundException");
            return false;
        }
    }
}
