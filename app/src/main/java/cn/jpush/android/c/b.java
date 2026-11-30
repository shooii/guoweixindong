package cn.jpush.android.c;

import android.content.Context;
import cn.jpush.android.f.c;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static boolean a(Context context) {
        return c.a(context);
    }

    public static void b(Context context) {
        c.a(context, "ups.turnOn", -1L, null);
    }

    public static void c(Context context) {
        c.a(context, "ups.turnOff", -1L, null);
    }

    public static String d(Context context) {
        return cn.jpush.android.a.b.b(context);
    }

    public static void a(Context context, String str, cn.jpush.android.e.c cVar) {
        cn.jpush.android.h.a.a(context, str, cVar);
    }
}
