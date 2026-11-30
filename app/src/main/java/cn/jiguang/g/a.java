package cn.jiguang.g;

import android.content.Context;
import cn.jiguang.ad.b;
import cn.jiguang.w.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static long a;

    public static void a(Context context, int i) {
        f.c("JAnalytics", "sendStartAPP:" + i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a < 2000) {
            f.c("JAnalytics", "sendStartAPP return:" + i);
        } else {
            a = jCurrentTimeMillis;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", i);
            } catch (Throwable unused) {
            }
            a(context, 2021, "Start the APP", jSONObject);
        }
    }

    public static void b(Context context, int i, String str, JSONObject jSONObject) {
        if (context == null) {
            f.l("JAnalytics", "reportPushAnylysis NULL context");
            return;
        }
        try {
            if (cn.jiguang.a.a.a()) {
                b.a().a(context, 2008, i, "");
            } else {
                b.a().a(context, 2009, i, "");
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i, String str, JSONObject jSONObject) {
        b(context, i, str, jSONObject);
    }
}
