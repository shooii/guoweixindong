package cn.jiguang.d;

import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.analytics.page.ActivityLifecycle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.av.e;
import cn.jiguang.av.g;
import cn.jiguang.av.t;
import cn.jiguang.e.c;
import cn.jiguang.h.c$a;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.d;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static ActivityLifecycle a = new ActivityLifecycle();

    public static void a(Context context, JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("log_enable");
                int iOptInt2 = jSONObjectOptJSONObject.optInt("log_print");
                int iOptInt3 = jSONObjectOptJSONObject.optInt("upload_enable");
                if (z) {
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("server_upload_state", 1);
                    c.b(context, iOptInt4);
                    f.c("JBridgeHelper", "server_upload_state: " + iOptInt4 + ", sp state: " + c.e(context));
                }
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aL().a(Integer.valueOf(iOptInt))});
                JConstants.CMD_TO_PRINT_ALL_LOG = iOptInt2 == 1;
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aM().a(Integer.valueOf(iOptInt2))});
                int iOptInt5 = jSONObjectOptJSONObject.optInt("expire");
                if (iOptInt5 <= 0) {
                    iOptInt5 = 7;
                }
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aN().a(Long.valueOf(e.a(iOptInt5)))});
                f.c("JBridgeHelper", "dealCommandInternalDebug: content: " + jSONObjectOptJSONObject + ", fromCmd: " + z);
                if (iOptInt == 1) {
                    cn.jiguang.a.a.h = true;
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aO().a(Integer.valueOf(Math.max(jSONObjectOptJSONObject.optInt("delay_upload"), 10)))});
                    if (iOptInt3 == 1) {
                        cn.jiguang.w.b.a(context);
                    }
                    if (!z || c.e(context) != 1) {
                        return;
                    } else {
                        f.c("JBridgeHelper", "dealCommandInternalDebug: server cmd upload log to server");
                    }
                } else {
                    cn.jiguang.a.a.h = false;
                    if (!d.c(context)) {
                        return;
                    }
                    if (!c.d(context)) {
                        cn.jiguang.au.d.a("FUTURE_TASK", new a$1());
                        return;
                    }
                }
                cn.jiguang.w.b.b(context);
            }
        } catch (Throwable th) {
            f.l("JBridgeHelper", "dealCommandInternalDebug failed: " + th.getMessage());
        }
    }

    public static String b(Context context) {
        return (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.N());
    }

    public static int c() {
        try {
            Map<Integer, Bundle> mapD = cn.jiguang.ad.b.a().d();
            f.c("JBridgeHelper", "map is " + mapD.toString());
            if (!mapD.containsKey(2)) {
                return 0;
            }
            String string = mapD.get(2).getString(JThirdPlatFormInterface.KEY_CODE);
            if (TextUtils.isDigitsOnly(string)) {
                return Integer.parseInt(string);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String d(Context context) {
        return (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aa());
    }

    public static String e(Context context) {
        return cn.jiguang.v.a.a(context);
    }

    public static long f(Context context) {
        return ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
    }

    public static long g(Context context) {
        return ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.O())).longValue();
    }

    public static String h(Context context) {
        return cn.jiguang.v.a.c(context);
    }

    public static String i(Context context) {
        return g.b(context);
    }

    public static String j(Context context) {
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.P());
        return TextUtils.isEmpty(str) ? (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.Q()) : str;
    }

    public static int k(Context context) {
        return ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.R())).intValue();
    }

    public static boolean l(Context context) {
        f.c("JBridgeHelper", "canShowLbsPermissionDialog");
        Boolean bool = (Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ap());
        if (bool != null && !bool.booleanValue()) {
            f.d("JBridgeHelper", "lbs disable");
            return false;
        }
        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ao())).longValue();
        long jLongValue2 = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.am())).longValue();
        f.c("JBridgeHelper", "lbs permission dialog shield, firstInit=" + jLongValue2 + ", delay=" + jLongValue);
        if (jLongValue2 > 0) {
            return jLongValue <= 0 || System.currentTimeMillis() > jLongValue2 + jLongValue;
        }
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.am().a(Long.valueOf(System.currentTimeMillis()))});
        return jLongValue <= 0;
    }

    public static Integer m(Context context) {
        Object objA = cn.jiguang.ad.b.a().a(context, JPushConstants.SDK_TYPE, 30006);
        if (objA instanceof Integer) {
            return (Integer) objA;
        }
        return null;
    }

    public static Object b() {
        return ActionManager.getActionMap();
    }

    public static String b(String str) {
        return t.a(str, c$a.j);
    }

    public static void b(Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks) {
        a.removeActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks);
    }

    public static String c(Context context) {
        return (String) cn.jiguang.e.b.b(context, cn.jiguang.e.a.Z());
    }

    public static String c(String str) {
        return t.b(str, c$a.j);
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(TextUtils.equals(str, "app_list") ? "it" : "itime", b.b(context));
            jSONObject.put("type", str);
            String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aa());
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("account_id", str2);
            }
            return jSONObject;
        } catch (JSONException e) {
            f.i("JBridgeHelper", "fillBase exception:" + e);
            return jSONObject;
        }
    }

    public static void a(Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks) {
        a.addActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks);
    }

    public static synchronized void a(Context context) {
        a(context, true);
    }

    public static void a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, obj);
    }

    public static void a(Context context, JSONObject jSONObject) {
        a(context, jSONObject, false);
    }

    public static ActivityLifecycle a() {
        return a;
    }

    public static synchronized void a(Context context, boolean z) {
        String str;
        String str2;
        try {
            if (JConstants.isInstrumentationHookFailed) {
                Context applicationContext = context.getApplicationContext();
                String packageName = applicationContext.getPackageName();
                String strA = z ? cn.jiguang.av.a.a(applicationContext) : packageName;
                if (TextUtils.isEmpty(strA) || !TextUtils.equals(packageName, strA)) {
                    str = "JBridgeHelper";
                    str2 = "need not registerActivityLifecycleCallbacks in other process :" + strA;
                } else {
                    try {
                        JConstants.isInstrumentationHookFailed = false;
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(a);
                        f.c("JBridgeHelper", "registerActivityLifecycleCallbacks in main process,packageName:" + packageName + ",currentProcessName:" + strA);
                    } catch (Throwable th) {
                        f.j("JBridgeHelper", "initPageLifecycle throwable=" + th);
                    }
                }
            } else {
                str = "JBridgeHelper";
                str2 = "need not registerActivityLifecycleCallbacks";
            }
            f.c(str, str2);
        } catch (Throwable th2) {
            f.j("JBridgeHelper", "registerActivityLifecycleCallbacks failed:" + th2);
            JConstants.isInstrumentationHookFailed = true;
        }
    }

    public static void a(String str, String str2) {
        ActionManager.addAction(str, str2);
    }

    public static boolean a(String str) {
        return cn.jiguang.ad.b.a().a(str);
    }
}
