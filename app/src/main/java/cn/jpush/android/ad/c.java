package cn.jpush.android.ad;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static final Object a = new Object();
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> b = new ConcurrentHashMap<>();

    public static SimpleDateFormat a(String str) {
        ThreadLocal<SimpleDateFormat> c_a = b.get(str);
        if (c_a == null) {
            synchronized (a) {
                try {
                    c_a = b.get(str);
                    if (c_a == null) {
                        c_a = new c$a(str);
                        b.put(str, c_a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c_a.get();
    }

    public static long b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return a("yyyy-MM-dd HH:mm:ss").parse(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }
}
