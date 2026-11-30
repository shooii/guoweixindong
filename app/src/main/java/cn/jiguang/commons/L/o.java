package cn.jiguang.commons.L;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o {
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final Handler c = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap d = new ConcurrentHashMap(32);

    private o() {
    }

    public static o c() {
        return o$b.a();
    }

    public void a(String str, Runnable runnable, long j) {
        if (runnable == null || str == null || j < 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = d;
        o$c o_c = (o$c) concurrentHashMap.get(str);
        if (o_c != null) {
            o_c.a();
            c.removeCallbacks(o_c);
        }
        o$c o_c2 = new o$c(runnable, str);
        concurrentHashMap.put(str, o_c2);
        c.postDelayed(o_c2, j);
    }

    public /* synthetic */ o(o$a o_a) {
        this();
    }

    public static /* synthetic */ ConcurrentHashMap a() {
        return d;
    }

    public boolean a(String str) {
        return !TextUtils.isEmpty(str) && d.containsKey(str);
    }
}
