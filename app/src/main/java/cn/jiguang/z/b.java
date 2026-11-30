package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.ad.g;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.au.d;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import cn.jiguang.y.e;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static int a;
    public static AtomicBoolean b = new AtomicBoolean();

    public static void a(Context context, Bundle bundle) {
        if (bundle != null) {
            b.set(bundle.getBoolean("foreground"));
            int i = bundle.getInt("user_type");
            a = i;
            if (i == -1) {
                a = b.get() ? 1 : 0;
            }
            boolean z = JConstants.isCallInit.get();
            f.c("JCoreManagerInternal", "changeForeGroundStat:" + b.get() + ", userActiveType:" + a + " isCallInit=" + z);
            if (b.get()) {
                if (!z) {
                    return;
                }
                if (g.a().f() >= 120) {
                    g.a().i();
                }
            }
            cn.jiguang.i.a.a(context, "foreground_state_change", bundle);
            cn.jiguang.f.b.a(b.get());
        }
    }

    public static void b(Context context, JSONObject jSONObject, String str) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, cn.jiguang.d.a.a(context, jSONObject, str));
    }

    public static void c(Runnable runnable) {
        d.a("NORMAL_TASK", runnable);
    }

    public static void d(Runnable runnable) {
        d.a("FUTURE_TASK", runnable);
    }

    public static void b(Context context) {
        e.a(context);
    }

    public static void b(Runnable runnable) {
        d.a("MAJOR_TASK", runnable);
    }

    public static void a(Context context, int i) {
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.R().a(Integer.valueOf(i))});
    }

    public static void a(Context context, long j) {
        if (j > 0) {
            cn.jiguang.d.b.b(context, j);
        }
    }

    public static void a(Context context, long j, String str, String str2) {
        cn.jiguang.e.b.b(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.M().a(Long.valueOf(j)), cn.jiguang.e.a.P().a(str), cn.jiguang.e.a.N().a(str2), cn.jiguang.e.a.O().a(Long.valueOf(System.currentTimeMillis()))});
    }

    public static void a(Context context) {
        cn.jiguang.e.b.a(context, "cn.jiguang.sdk.user.profile");
    }

    public static void a(Context context, Object obj) {
        cn.jiguang.y.g.a(context, obj);
    }

    public static void a(Context context, String str) {
        cn.jiguang.av.g.a(context, str);
    }

    public static void a(Context context, JSONArray jSONArray) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, jSONArray);
    }

    public static void a(Context context, JSONObject jSONObject) {
        cn.jiguang.y.g.a(context, jSONObject);
    }

    public static void a(Context context, JSONObject jSONObject, String str) {
        cn.jiguang.y.g.a(context, cn.jiguang.d.a.a(context, jSONObject, str));
    }

    public static void a(Runnable runnable) {
        d.a("SCHEDULE_TASK", runnable);
    }

    public static void a(Runnable runnable, long j) {
        d.a("DELAY_TASK", runnable, j);
    }
}
