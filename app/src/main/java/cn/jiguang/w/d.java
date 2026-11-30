package cn.jiguang.w;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public static synchronized void a(Context context) {
        cn.jiguang.e.c.a(context, 1);
        f.c("LogRefManager", "Log reference count increased to: 1");
    }

    public static synchronized void b(Context context) {
        int iC = cn.jiguang.e.c.c(context);
        if (iC > 0) {
            int i = iC - 1;
            cn.jiguang.e.c.a(context, i);
            f.c("LogRefManager", "Log reference count decreased to: " + i);
        }
    }

    public static synchronized boolean c(Context context) {
        boolean z;
        z = cn.jiguang.e.c.c(context) == 0;
        f.c("LogRefManager", "Can clear log: " + z);
        return z;
    }
}
