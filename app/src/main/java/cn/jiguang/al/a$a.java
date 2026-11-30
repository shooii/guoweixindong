package cn.jiguang.al;

import android.content.Context;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    private static long a;

    public static /* synthetic */ void a(Context context) {
        c(context);
    }

    private static synchronized void b(Context context, int i) {
        f.c("ColdStartMonitorManager", "setColdStartCount:" + i);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.G().a(Integer.valueOf(i))});
    }

    private static synchronized void c(Context context) {
        if (cn.jiguang.av.a.b(context)) {
            if (a == 0) {
                a = JCoreManager.getStartId(context);
                b(context, d(context) + 1);
            }
        }
    }

    private static synchronized int d(Context context) {
        return ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.G())).intValue();
    }

    public static /* synthetic */ void a(Context context, int i) {
        b(context, i);
    }

    public static /* synthetic */ int b(Context context) {
        return d(context);
    }
}
