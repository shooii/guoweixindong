package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static long d;
    private static Boolean e;
    private static LinkedList<String> f;
    private static Boolean g;
    private static int h;
    private static int i;

    static {
        String strB = cn.jiguang.av.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, 127, 118, 30, 74, 105, 125, 101, 121, 30, 67, 119, Command.COMMAND_DEVICE_INFO, 96, 32, Command.INFO_BASS_ENGINE_VALUE, 83, 109, 105, 98, 100, 67});
        a = strB;
        String strB2 = cn.jiguang.av.k.b(new byte[]{96, 98, 101, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 83, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_DEVICE_INFO, 57, 114, 95, 78, 127, 97, 113, Command.COMMAND_RECORD_STATE, 89, 80, 111, 62, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 111, 57, 57, 98, 68, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, 125, 101});
        b = strB2;
        c = new AtomicBoolean(false);
        d = 0L;
        e = null;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        g = null;
        h = 1;
        i = 2;
        linkedList.clear();
        f.add(strB);
        f.add(strB2);
    }

    public static synchronized boolean a(Context context) {
        if (!cn.jiguang.av.b.a()) {
            return c.get();
        }
        if (TextUtils.isEmpty(a.a(context))) {
            return c.get();
        }
        if (e != null) {
            return c.get();
        }
        e = Boolean.TRUE;
        cn.jiguang.w.f.c("JSDKBannedHelper", "[isSDKBanned] first request banned config");
        c(context);
        if (System.currentTimeMillis() > d) {
            cn.jiguang.au.d.a("FUTURE_TASK", new h$a(context), 0L, false);
        } else {
            if (c.get()) {
                cn.jiguang.w.f.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
            }
            cn.jiguang.w.f.c("JSDKBannedHelper", "request sdk banned config not time up, not request");
        }
        return c.get();
    }

    private static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
            if (jSONObjectOptJSONObject != null) {
                boolean zEquals = "banned".equals(jSONObjectOptJSONObject.optString("status"));
                long jOptLong = jSONObjectOptJSONObject.optLong("nexttime", 43200L);
                cn.jiguang.w.f.c("JSDKBannedHelper", "from server sdk banned status: " + zEquals + ", next request time: " + jOptLong);
                if (jOptLong <= 0) {
                    jOptLong = 0;
                }
                if (jOptLong >= 86400) {
                    jOptLong = 86400;
                }
                a(context, zEquals, System.currentTimeMillis() + (jOptLong * 1000));
            }
            int iOptInt = jSONObject.optInt("reg_finger", i);
            b(context, iOptInt);
            a(context, iOptInt);
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "parse sdk banned config failed, " + th.getMessage());
        }
    }

    private static boolean c(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_banned_status", "");
            cn.jiguang.w.f.f("JSDKBannedHelper", "local sdk banned config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(",");
                boolean z = Boolean.parseBoolean(strArrSplit[0]);
                long j = Long.parseLong(strArrSplit[1]);
                cn.jiguang.w.f.c("JSDKBannedHelper", "local banned config, isBanned: " + z + ", nextReqTime: " + j);
                d = j;
                c = new AtomicBoolean(z);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }

    public static /* synthetic */ LinkedList d() {
        return f;
    }

    public static Integer c() {
        return 2;
    }

    private static void a(Context context, int i2) {
        g = Boolean.valueOf(i2 == h);
    }

    public static /* synthetic */ void a(Context context, JSONObject jSONObject) {
        b(context, jSONObject);
    }

    private static void a(Context context, boolean z, long j) {
        b(context, z, j);
        d = j;
        if (c.get() != z) {
            cn.jiguang.w.f.c("JSDKBannedHelper", "sdk banned status changed, update status, sdkBanned: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.w.f.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.w.f.f("JSDKBannedHelper", "sdk banned status, banned: " + z + ", nextTime: " + d);
    }

    public static boolean a() {
        if (g == null) {
            Context contextA = cn.jiguang.av.c.a(null);
            if (contextA == null) {
                return false;
            }
            a(contextA, contextA.getSharedPreferences("cn.jiguang.prefs", 0).getInt("sdk_reg_finger", i));
        }
        Boolean bool = g;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static /* synthetic */ Boolean a(Boolean bool) {
        e = bool;
        return bool;
    }

    private static void b(Context context, int i2) {
        try {
            cn.jiguang.w.f.c("JSDKBannedHelper", "save sdk regFinger: " + i2);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putInt("sdk_reg_finger", i2).apply();
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "[saveSdkRegFinger] error, " + th);
        }
    }

    public static void b(Context context) {
        cn.jiguang.w.f.c("JSDKBannedHelper", "updateImmediately start");
        if (context == null) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "updateImmediately failed: context is null");
            return;
        }
        try {
            boolean z = e != null || System.currentTimeMillis() <= d;
            cn.jiguang.w.f.c("JSDKBannedHelper", "updateImmediately: needReset=" + z + ", gIsConfigRequested=" + e + ", gNextReqTime=" + d);
            if (z) {
                cn.jiguang.w.f.c("JSDKBannedHelper", "Reset request status and continue update");
                e = null;
                d = 0L;
                a(context, c.get(), d);
            }
            a(context);
        } catch (Throwable th) {
            cn.jiguang.w.f.l("JSDKBannedHelper", "updateImmediately failed: " + th.getMessage());
        }
    }

    private static void b(Context context, boolean z, long j) {
        try {
            String str = z + "," + j;
            cn.jiguang.w.f.c("JSDKBannedHelper", "save sdk banned status: ".concat(str));
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_banned_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JSDKBannedHelper", "[saveBannedConfigJson] parse json error, " + th.getMessage());
        }
    }

    public static boolean b() {
        Context contextA = cn.jiguang.av.c.a(null);
        if (contextA != null && cn.jiguang.av.b.a() && cn.jiguang.al.c.a().a(contextA)) {
            return e == null ? a(contextA) : c.get();
        }
        return false;
    }
}
