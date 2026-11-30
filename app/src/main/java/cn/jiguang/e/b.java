package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.os.Looper;
import android.text.TextUtils;
import cn.jiguang.av.t;
import cn.jiguang.commons.utils.ContextUtils;
import cn.jiguang.w.f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static final Map<String, SharedPreferences> a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T a(SharedPreferences sharedPreferences, String str, T t, boolean z) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                if (z) {
                    return (T) a(sharedPreferences, str, t);
                }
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
    private static <T> void b(SharedPreferences$Editor sharedPreferences$Editor, String str, T t, boolean z) {
        if (sharedPreferences$Editor != null) {
            if (t == 0) {
                sharedPreferences$Editor.remove(str);
                return;
            }
            if (z) {
                String strValueOf = String.valueOf(t);
                if (strValueOf.length() > 0) {
                    strValueOf = t.a(strValueOf, cn.jiguang.a.a.j);
                }
                sharedPreferences$Editor.putString(str, strValueOf);
                return;
            }
            if (t instanceof Boolean) {
                sharedPreferences$Editor.putBoolean(str, ((Boolean) t).booleanValue());
                return;
            }
            if (t instanceof String) {
                sharedPreferences$Editor.putString(str, (String) t);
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

    private static void c(Context context, String str) {
        String str2 = (String) a(context, a.al());
        if (!TextUtils.isEmpty(str2)) {
            str2.startsWith("1.");
        }
        if (((Integer) a(context, a.ak())).intValue() == 0) {
            a(context, a$a$a.a(), a$a$a.b());
            a(context, a$a$a.c(), a$a$a.d());
        }
        a(context, (a<?>[]) new a[]{a.ak().a(1)});
    }

    private static SharedPreferences d(Context context, String str) {
        if (context == null) {
            return null;
        }
        context.getSharedPreferences(str, 4);
        return context.getSharedPreferences(str, 0);
    }

    private static SharedPreferences e(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context == null) {
            context = ContextUtils.getAppContext();
        }
        Map<String, SharedPreferences> map = a;
        SharedPreferences sharedPreferences = map.get(str);
        if (sharedPreferences != null || context == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(str, 0);
        map.put(str, sharedPreferences2);
        c(context, str);
        return sharedPreferences2;
    }

    public static <T> T b(Context context, a<T> aVar) {
        T t = (T) a(e(context, aVar.b), aVar.c, aVar.d, aVar.f);
        if (t == null && aVar.e) {
            t = (T) a(d(context, aVar.b), aVar.c, aVar.d, aVar.f);
        }
        if (t == null) {
            return null;
        }
        aVar.a(t);
        return t;
    }

    public static void b(Context context, a<?>... aVarArr) {
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        a(context, false, aVarArr);
    }

    public static /* synthetic */ SharedPreferences b(Context context, String str) {
        return e(context, str);
    }

    private static <T> T a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                String str2 = (T) sharedPreferences.getString(str, null);
                Object obj = str2;
                if (str2 != null) {
                    int length = str2.length();
                    obj = str2;
                    if (length > 0) {
                        obj = (T) t.b(str2, cn.jiguang.a.a.j);
                    }
                }
                if (obj == null) {
                    return t;
                }
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf((String) obj);
                }
                if (t instanceof String) {
                    return (T) obj;
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf((String) obj);
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf((String) obj);
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf((String) obj);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static <T> T a(Context context, a<T> aVar) {
        T t = (T) b(context, aVar);
        return t != null ? t : aVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(Context context, a<T> aVar, a<T> aVar2) {
        Object objB;
        if (b(context, aVar) != null || (objB = b(context, aVar2)) == null) {
            return;
        }
        a(context, (a<?>[]) new a[]{aVar.a(objB)});
        a(context, (a<?>[]) new a[]{aVar2.a((Object) null)});
    }

    public static void a(Context context, String str) {
        SharedPreferences sharedPreferencesE = e(context, str);
        if (sharedPreferencesE != null) {
            sharedPreferencesE.edit().clear().apply();
        }
    }

    private static void a(Context context, boolean z, a<?>... aVarArr) {
        try {
            b$1 b_1 = new b$1(aVarArr, context);
            if (z) {
                b$a.a(b_1, false);
            } else {
                b_1.run();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, a<?>... aVarArr) {
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        if (!a()) {
            b(context, aVarArr);
        } else {
            f.c("Sp", "main thread, async sp set");
            a(context, true, aVarArr);
        }
    }

    public static /* synthetic */ void a(SharedPreferences$Editor sharedPreferences$Editor, String str, Object obj, boolean z) {
        b(sharedPreferences$Editor, str, obj, z);
    }

    private static boolean a() {
        try {
            return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
        } catch (Throwable th) {
            f.i("Sp", "[isMainThread] failed:" + th.getMessage());
            return true;
        }
    }
}
