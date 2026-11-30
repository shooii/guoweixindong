package cn.jiguang.commons.w;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.commons.L.r;
import com.bluetrum.utils.BluetoothUtils;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static volatile Class g;
    private static volatile Method h;
    private static final AtomicLong a = new AtomicLong(0);
    private static final ConcurrentHashMap c = new ConcurrentHashMap();
    private static volatile boolean d = false;
    private static final ThreadLocal e = new a$a();
    private static String f = "[key-step]";
    private static final Object i = new Object();

    public static Object a(Context context, String str, int i2, String str2, Bundle bundle, Object... objArr) {
        try {
            if (g == null) {
                synchronized (i) {
                    try {
                        if (g == null) {
                            int i3 = JCoreManager.a;
                            g = JCoreManager.class;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (h == null) {
                h = g.getDeclaredMethod("onEvent", Context.class, String.class, Integer.TYPE, String.class, Bundle.class, Object[].class);
            }
            if (h != null) {
                Object[] objArr2 = (Object[]) e.get();
                objArr2[0] = context;
                objArr2[1] = str;
                objArr2[2] = Integer.valueOf(i2);
                objArr2[3] = str2;
                objArr2[4] = bundle;
                objArr2[5] = objArr;
                return h.invoke(null, objArr2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static void c(int i2, boolean z, String str, String str2, Throwable th) {
        String message;
        if (str2 == null) {
            str2 = "";
        }
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        int iHashCode2 = str2.hashCode();
        int iHashCode3 = 0;
        if (th != null && (message = th.getMessage()) != null) {
            iHashCode3 = message.hashCode();
        }
        if (a(Long.valueOf(((long) (((iHashCode >>> 16) | (iHashCode2 >>> 24)) | (iHashCode3 >>> 16))) ^ ((((((long) (iHashCode & 65535)) << 48) | (((long) (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) << 40)) | (((long) (16777215 & iHashCode2)) << 16)) | ((long) (65535 & iHashCode3)))))) {
            a(i2, z, str, str2, th);
        }
    }

    public static void d(String str, String str2) {
        c(4, true, str, str2, null);
    }

    public static void e(String str, String str2) {
        c(3, false, str, f + str2, null);
    }

    public static void f(String str, String str2) {
        c(5, true, str, str2, null);
    }

    public static void c() {
        a.incrementAndGet();
        c.clear();
    }

    public static void c(String str, String str2) {
        c(6, true, str, str2, null);
    }

    public static void c(String str, String str2, Throwable th) {
        c(5, true, str, str2, th);
    }

    private static void a() {
        ConcurrentHashMap concurrentHashMap = c;
        if (concurrentHashMap.size() >= 1000) {
            r.a(concurrentHashMap, 1000, 0.5d);
        }
    }

    private static void a(int i2, boolean z, String str, String str2, Throwable th) {
        if (th != null) {
            str2 = str2 + ":" + th;
        }
        a(null, "JCommon", 18, str, null, Integer.valueOf(i2), Boolean.valueOf(z), str2, th);
    }

    public static void a(String str, String str2) {
        c(3, true, str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        c(6, true, str, str2, th);
    }

    private static boolean a(Long l) {
        if (d) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = c;
        Long l2 = (Long) r.a(concurrentHashMap, l, (Object) null);
        if (l2 != null && jCurrentTimeMillis - l2.longValue() <= 285000) {
            return false;
        }
        a();
        concurrentHashMap.put(l, Long.valueOf(jCurrentTimeMillis));
        return true;
    }
}
