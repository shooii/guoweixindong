package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cn.jiguang.api.JCoreManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m {
    private static volatile Boolean a;

    private static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectA = cn.jiguang.d.a.a(context, jSONObject, "wake_launch");
            synchronized ("wake_launch_cache.json") {
                try {
                    JSONObject jSONObjectA2 = cn.jiguang.av.i.a("wake_launch_cache.json");
                    if (jSONObjectA2 == null) {
                        jSONObjectA2 = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(jSONObjectA);
                    jSONObjectA2.put("content", jSONArrayOptJSONArray);
                    cn.jiguang.av.i.a("wake_launch_cache.json", jSONObjectA2);
                    a = Boolean.TRUE;
                    cn.jiguang.w.f.c("WakeLaunchHelper", "save wake launch data : " + jSONObjectA2.toString());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.w.f.b("WakeLaunchHelper", "saveCachedData failed:" + th2.getMessage(), th2);
        }
    }

    public static void b(Context context) {
        if (!a()) {
            cn.jiguang.w.f.c("WakeLaunchHelper", "no cached data to report");
            return;
        }
        if (cn.jiguang.d.a.f(context) <= 0) {
            cn.jiguang.w.f.c("WakeLaunchHelper", "UID not available, skip report cached data");
            return;
        }
        JSONArray jSONArrayC = c(context);
        if (jSONArrayC == null || jSONArrayC.length() == 0) {
            cn.jiguang.w.f.c("WakeLaunchHelper", "no cached data to report");
            return;
        }
        try {
            cn.jiguang.z.b.a(context, jSONArrayC);
            cn.jiguang.w.f.c("WakeLaunchHelper", "report cached wake launch data, count: " + jSONArrayC.length());
            d(context);
        } catch (Throwable th) {
            cn.jiguang.w.f.b("WakeLaunchHelper", "reportCachedData failed:" + th.getMessage(), th);
        }
    }

    private static JSONArray c(Context context) {
        JSONArray jSONArrayOptJSONArray;
        if (!a()) {
            cn.jiguang.w.f.c("WakeLaunchHelper", "no cached wake launch data");
            return null;
        }
        synchronized ("wake_launch_cache.json") {
            try {
                JSONObject jSONObjectA = cn.jiguang.av.i.a("wake_launch_cache.json");
                if (jSONObjectA != null && (jSONArrayOptJSONArray = jSONObjectA.optJSONArray("content")) != null && jSONArrayOptJSONArray.length() != 0) {
                    cn.jiguang.w.f.c("WakeLaunchHelper", "get cached wake launch data, count: " + jSONArrayOptJSONArray.length());
                    return jSONArrayOptJSONArray;
                }
                a = Boolean.FALSE;
                String str = "WakeLaunchHelper";
                String str2 = "no cached wake launch data";
                cn.jiguang.w.f.c(str, str2);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(Context context) {
        synchronized ("wake_launch_cache.json") {
            cn.jiguang.av.i.d("wake_launch_cache.json");
            a = Boolean.FALSE;
            cn.jiguang.w.f.c("WakeLaunchHelper", "clean cached wake launch data");
        }
    }

    public static void a(Context context, int i, long j, long j2) {
        m$a m_aA = m$a.a(i, j, j2);
        if (cn.jiguang.d.a.f(context) <= 0) {
            a(context, m$a.a(m_aA));
            return;
        }
        a(context, "");
        cn.jiguang.z.b.b(context, m$a.a(m_aA), "wake_launch");
        b(context);
    }

    private static void a(Context context, String str) {
        if (cn.jiguang.d.a.f(context) <= 0) {
            cn.jiguang.w.f.c("WakeLaunchHelper", "triggerSceneCheck aborted: invalid UID");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("scence", 5);
        cn.jiguang.c.b.a(context, str, "notification_state", bundle);
    }

    public static void a(Context context) {
        a(context, 1, JCoreManager.getStartId(context), SystemClock.elapsedRealtime());
    }

    private static boolean a() {
        Boolean boolValueOf;
        Boolean bool;
        boolean zBooleanValue;
        if (a != null) {
            return a.booleanValue();
        }
        synchronized ("wake_launch_cache.json") {
            try {
                if (a != null) {
                    bool = a;
                } else {
                    JSONObject jSONObjectA = cn.jiguang.av.i.a("wake_launch_cache.json");
                    if (jSONObjectA != null) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("content");
                        boolValueOf = Boolean.valueOf(jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0);
                    } else {
                        boolValueOf = Boolean.FALSE;
                    }
                    a = boolValueOf;
                    bool = a;
                }
                zBooleanValue = bool.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }
}
