package cn.jiguang.av;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static final Object b = new Object();
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> c = new ConcurrentHashMap<>();
    public static String a = "yyyyMMdd_HHmm";
    private static final TimeZone d = TimeZone.getTimeZone("UTC");
    private static final ThreadLocal<SimpleDateFormat> e = new e$1();

    public static SimpleDateFormat a(String str) {
        ThreadLocal<SimpleDateFormat> e_a = c.get(str);
        if (e_a == null) {
            synchronized (b) {
                try {
                    e_a = c.get(str);
                    if (e_a == null) {
                        e_a = new e$a(str);
                        c.put(str, e_a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e_a.get();
    }

    public static String b() {
        return a("yyyy-MM-dd_HH:mm:ss").format(new Date());
    }

    public static Date c() {
        return Calendar.getInstance(d).getTime();
    }

    public static /* synthetic */ TimeZone d() {
        return d;
    }

    public static String a() {
        return a("yyyyMMdd HH:mm:ss.SSS").format(new Date());
    }

    public static String a(Date date) {
        return e.get().format(date);
    }

    public static long a(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, i);
        return calendar.getTime().getTime();
    }
}
