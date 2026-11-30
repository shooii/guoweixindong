package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static void a(Context context, String str, String str2, Bundle bundle, Object... objArr) {
        if ("jpush_scenarios".equals(str2)) {
            c$a.a(context, str, bundle, objArr);
            return;
        }
        f.c("JSendCoreHelper", "onEvent: unknown action: " + str2);
    }
}
