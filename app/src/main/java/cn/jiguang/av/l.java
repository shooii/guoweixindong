package cn.jiguang.av;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    private static volatile Handler b;
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final ConcurrentHashMap<String, l$b> c = new ConcurrentHashMap<>(32);

    private l() {
        b = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ ConcurrentHashMap c() {
        return c;
    }

    public void a(String str, Runnable runnable, long j) {
        if (runnable == null || str == null) {
            return;
        }
        b.postDelayed(c.compute(str, new l$1(this, runnable, str)), j);
    }

    public boolean b(String str) {
        return c.containsKey(str);
    }

    public static /* synthetic */ Handler b() {
        return b;
    }

    public /* synthetic */ l(l$1 l_1) {
        this();
    }

    public static l a() {
        return l$a.a();
    }

    public boolean a(String str) {
        l$b l_bRemove = c.remove(str);
        if (l_bRemove == null) {
            return false;
        }
        l_bRemove.a();
        b.removeCallbacks(l_bRemove);
        return true;
    }
}
