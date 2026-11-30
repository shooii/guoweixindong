package cn.jiguang.u;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static final Object a = new Object();
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> b = new ConcurrentHashMap<>();

    public static SimpleDateFormat a(String str) {
        ThreadLocal<SimpleDateFormat> b_a = b.get(str);
        if (b_a == null) {
            synchronized (a) {
                try {
                    b_a = b.get(str);
                    if (b_a == null) {
                        b_a = new b$a(str);
                        b.put(str, b_a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b_a.get();
    }

    public static String a(long j) {
        return a("yyyyMMdd HH:mm:ss.SSS").format(new Date(j));
    }
}
