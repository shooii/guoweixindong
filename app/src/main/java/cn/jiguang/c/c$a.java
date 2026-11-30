package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.v.m;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a {
    public static void a(Context context, String str, Bundle bundle, Object... objArr) {
        if (bundle == null) {
            f.i("JPushScenarios", "onEvent: bundle is null");
            return;
        }
        String string = bundle.getString("type");
        if (!"start_service".equals(string)) {
            f.c("JPushScenarios", "onEvent: unknown type: " + string);
            return;
        }
        long j = bundle.getLong("jg_time_start_id", 0L);
        long j2 = bundle.getLong("time_id", 0L);
        if (j > 0 && j2 > 0) {
            m.a(context, 0, j, j2);
            return;
        }
        f.i("JPushScenarios", "onEvent: invalid time values, jgTimeStartId=" + j + ", timeId=" + j2);
    }
}
