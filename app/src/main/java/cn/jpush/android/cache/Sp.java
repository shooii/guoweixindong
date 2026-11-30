package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.os.Looper;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Sp {
    private static final Map<String, SharedPreferences> a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
                }
                if (t instanceof String) {
                    return (T) sharedPreferences.getString(str, (String) t);
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Integer) t).intValue()));
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf(sharedPreferences.getLong(str, ((Long) t).longValue()));
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v7 */
    private static <T> void b(SharedPreferences$Editor sharedPreferences$Editor, String str, T t, boolean z) {
        if (sharedPreferences$Editor != null) {
            if (t == 0) {
                sharedPreferences$Editor.remove(str);
                return;
            }
            if (t instanceof Boolean) {
                sharedPreferences$Editor.putBoolean(str, ((Boolean) t).booleanValue());
                return;
            }
            if (t instanceof String) {
                String str2 = (String) t;
                ?? r3 = t;
                if (z) {
                    r3 = t;
                    if (str2.length() > 0) {
                        r3 = (T) n.a(str2, p.a);
                    }
                }
                sharedPreferences$Editor.putString(str, (String) r3);
                return;
            }
            if (t instanceof Integer) {
                sharedPreferences$Editor.putInt(str, ((Integer) t).intValue());
            } else if (t instanceof Long) {
                sharedPreferences$Editor.putLong(str, ((Long) t).longValue());
            } else if (t instanceof Float) {
                sharedPreferences$Editor.putFloat(str, ((Float) t).floatValue());
            }
        }
    }

    public static void clear(Context context, String str) {
        SharedPreferences sharedPreferencesB = b(context, str);
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().clear().apply();
        }
    }

    public static <T> T get(Context context, Key<T> key) {
        T t = (T) getWithNull(context, key);
        return t != null ? t : key.c;
    }

    public static <T> T getWithNull(Context context, Key<T> key) {
        Object objA = a(b(context, key.a), key.b, key.c);
        if (objA == null && key.d) {
            objA = (T) a(reload(context, key.a), key.b, key.c);
        }
        if (objA == null) {
            return null;
        }
        if (key.e && (objA instanceof String)) {
            String str = objA;
            if (str.length() > 0) {
                objA = (T) n.b(str, p.a);
            }
        }
        key.set(objA);
        return (T) objA;
    }

    public static void read(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        for (Key<?> key : keyArr) {
            get(context, key);
        }
    }

    public static SharedPreferences reload(Context context, String str) {
        Context appContext = JPushConstants.getAppContext(context);
        if (appContext == null) {
            return null;
        }
        appContext.getSharedPreferences(str, 4);
        return appContext.getSharedPreferences(str, 0);
    }

    public static void set(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        if (!a()) {
            sync_set(context, keyArr);
        } else {
            Logger.d("Sp", "main thread, async sp set");
            a(context, true, keyArr);
        }
    }

    public static void sync_set(Context context, Key<?>... keyArr) {
        if (keyArr == null || keyArr.length <= 0) {
            return;
        }
        a(context, false, keyArr);
    }

    private static void c(Context context, String str) {
    }

    private static SharedPreferences b(Context context, String str) {
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, SharedPreferences> map = a;
        SharedPreferences sharedPreferences = map.get(str);
        if (sharedPreferences != null || (appContext = JPushConstants.getAppContext(context)) == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = appContext.getSharedPreferences(str, 0);
        map.put(str, sharedPreferences2);
        c(appContext, str);
        return sharedPreferences2;
    }

    public static /* synthetic */ SharedPreferences a(Context context, String str) {
        return b(context, str);
    }

    private static void a(Context context, boolean z, Key<?>... keyArr) {
        Sp$1 sp$1 = new Sp$1(keyArr, context);
        try {
            if (z) {
                Sp$a.a(context, sp$1, false);
            } else {
                sp$1.run();
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(SharedPreferences$Editor sharedPreferences$Editor, String str, Object obj, boolean z) {
        b(sharedPreferences$Editor, str, obj, z);
    }

    private static boolean a() {
        return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
    }
}
