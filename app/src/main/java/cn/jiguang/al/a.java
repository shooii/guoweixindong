package cn.jiguang.al;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.aj.i;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static void a(Context context, Bundle bundle) {
        if (!i.a()) {
            f.c("ColdStartMonitorManager", "isSentrySample false");
            return;
        }
        a$a.a(context);
        a$b.a(context);
        a$b.a(context, bundle);
    }

    public static void a(Context context, long j, long j2) {
        cn.jiguang.au.d.a("FUTURE_TASK", new a$1(context, j, j2));
    }
}
