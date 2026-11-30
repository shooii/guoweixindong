package cn.jiguang.k;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.ad.g;
import cn.jiguang.f.b;
import cn.jiguang.w.f;
import com.amap.api.services.core.AMapException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static void a(Context context, int i) {
        boolean z;
        boolean z2;
        f.c("JNotificationState", "triggerScene:" + i);
        if (b.b(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING)) {
            boolean z3 = true;
            if (1 == i && !g.a().d()) {
                f.e("JNotificationState", "ismLoggedIn is false, triggerScene:" + i);
                return;
            }
            String strE = cn.jiguang.h.b.e(context);
            boolean zA = a(context);
            if (!zA) {
                f.e("JNotificationState", "notification trigger is off, will not show notification");
            }
            if (!TextUtils.isEmpty(strE)) {
                if (TextUtils.equals("ON", strE)) {
                    z2 = true;
                    z = false;
                } else if (TextUtils.equals("OFF", strE)) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                if (z) {
                    f.c("JNotificationState", "notification state do not changed");
                    z3 = z;
                } else if (z2 == zA) {
                    z3 = false;
                }
            }
            f.c("JNotificationState", "lastCacheNotificationState:" + strE + ",currentNotificationSate:" + zA + ",isNeedReport:" + z3 + ",triggerScene:" + i);
            if (!z3) {
                f.c("JNotificationState", "do not need report notification state");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notification_state", zA);
                if (b.b(AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL)) {
                    jSONObject.put("imei", cn.jiguang.av.a.a().c(context, ""));
                }
                if (b.b(AMapException.CODE_AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION)) {
                    jSONObject.put("device_id", cn.jiguang.av.g.b(context));
                }
                jSONObject.put("trigger_scene", i);
                cn.jiguang.z.b.a(context, jSONObject, "android_notification_state");
                cn.jiguang.h.b.m(context, zA ? "ON" : "OFF");
            } catch (Throwable th) {
                f.i("JNotificationState", "report notification state failed, error:" + th.getMessage());
            }
        }
    }

    private static boolean b(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        } catch (Throwable th) {
            f.i("JNotificationState", "invoke areNotificationsEnabled method failed, error:" + th.getMessage());
            return true;
        }
    }

    private static boolean c(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        } catch (Throwable th) {
            f.i("JNotificationState", "getNotificationStateCommon failed, other error:" + th.getMessage());
            return true;
        }
    }

    public static boolean a(Context context) {
        return b(context);
    }
}
