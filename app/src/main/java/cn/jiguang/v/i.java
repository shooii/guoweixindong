package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static long d;
    private static Boolean e;
    private static LinkedList<String> f;

    static {
        String strB = cn.jiguang.av.k.b(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 118, 102, 112, 120, 87, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 1, 15, 111, 109, 100, 98, 89, 79, 119, Command.COMMAND_WORK_MODE, 117, 121, 85, 67, 114});
        a = strB;
        String strB2 = cn.jiguang.av.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, 127, 118, Command.INFO_ANC_FADE_STATUS, 73, 105, 126, 32, Command.COMMAND_GESTURE_DISABLED, 90, 80, 108, 123, 126, Command.COMMAND_GESTURE_DISABLED, 83, 78, Command.COMMAND_BASS_ENGINE, 126, Command.COMMAND_DEVICE_INFO, 62, 70, 69, 107, 123, 127, 126, 94, Command.INFO_IS_TWS, 122, 96, 115, 114, 91});
        b = strB2;
        c = new AtomicBoolean(false);
        d = 0L;
        e = null;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        linkedList.clear();
        f.add(strB);
        f.add(strB2);
    }

    private static void a(Context context, boolean z, long j) {
        b(context, z, j);
        d = j;
        if (c.get() != z) {
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "sdk limit status changed, update status, sdkLimit: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.w.f.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
            cn.jiguang.w.f.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.w.f.f("JSDKDeveloperIdLimitHelper", "sdk limit status, limit: " + z + ", nextTime: " + d);
    }

    private static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z = true;
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) != 1) {
                z = false;
            }
            long jOptLong = jSONObject.optLong("nexttime", 43200L);
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "from server sdk limit status: " + z + ", next request time: " + jOptLong);
            if (jOptLong <= 0) {
                jOptLong = 0;
            }
            if (jOptLong >= 86400) {
                jOptLong = 86400;
            }
            a(context, z, System.currentTimeMillis() + (jOptLong * 1000));
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "parse sdk limit config failed, " + th.getMessage());
        }
    }

    private static boolean c(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_limit_status", "");
            cn.jiguang.w.f.f("JSDKDeveloperIdLimitHelper", "local sdk limit config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(",");
                boolean z = Boolean.parseBoolean(strArrSplit[0]);
                long j = Long.parseLong(strArrSplit[1]);
                cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "local limit config, isLimit: " + z + ", nextReqTime: " + j);
                d = j;
                c = new AtomicBoolean(z);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }

    public static /* synthetic */ LinkedList d() {
        return f;
    }

    public static void b(Context context) {
        if (context == null) {
            cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "updateImmediately failed: context is null");
            return;
        }
        boolean z = e != null || System.currentTimeMillis() <= d;
        cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "updateImmediately: needReset=" + z + ", gIsConfigRequested=" + e + ", gNextReqTime=" + d);
        if (z) {
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "Reset request status and continue update");
            e = null;
            d = 0L;
            a(context, c.get(), d);
        }
        a();
    }

    public static int b() {
        return !TextUtils.isEmpty(cn.jiguang.a.a.e) ? 1 : 0;
    }

    private static void b(Context context, boolean z, long j) {
        try {
            String str = z + "," + j;
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "save sdk limit status: ".concat(str));
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_limit_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKDeveloperIdLimitHelper", "[saveSdkLimitStatus] parse json error, " + th.getMessage());
        }
    }

    public static Integer c() {
        return null;
    }

    public static /* synthetic */ void a(Context context, JSONObject jSONObject) {
        b(context, jSONObject);
    }

    public static /* synthetic */ Boolean a(Boolean bool) {
        e = bool;
        return bool;
    }

    public static boolean a() {
        try {
            Context contextA = cn.jiguang.av.c.a(null);
            if (contextA != null && cn.jiguang.av.b.a() && cn.jiguang.al.c.a().a(contextA)) {
                if (TextUtils.isEmpty(a.a(contextA))) {
                    return c.get();
                }
                if (cn.jiguang.a.a.d == JConstants.SDK_VERSION_INT && e == null) {
                    if (ActionManager.wrapSdkTypeVersionInfo(new JSONObject())) {
                        return a(contextA);
                    }
                    e = Boolean.TRUE;
                }
                return c.get();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "isSDKLimit error:" + th);
        }
    }

    public static boolean a(int i) {
        return i == 1 || i == 4 || i == 5 || i == 3;
    }

    public static synchronized boolean a(Context context) {
        if (e != null) {
            return c.get();
        }
        e = Boolean.TRUE;
        c(context);
        if (System.currentTimeMillis() > d) {
            cn.jiguang.au.d.a("FUTURE_TASK", new i$a(context), 0L, false);
        } else {
            if (c.get()) {
                cn.jiguang.w.f.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
                cn.jiguang.w.f.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
            }
            cn.jiguang.w.f.c("JSDKDeveloperIdLimitHelper", "request sdk limit config not time up, not request");
        }
        return c.get();
    }
}
