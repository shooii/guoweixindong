package cn.jiguang.api;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.av.b;
import cn.jiguang.av.p;
import cn.jiguang.d.a;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jiguang.v.h;
import cn.jiguang.w.f;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JCoreManager {
    private static final String TAG = "JCoreManager";
    public static final /* synthetic */ int a = 0;
    private static final AtomicBoolean isInited = new AtomicBoolean();
    private static int DEFAULT_CMD = -1;

    public static void addActivityLifeCallback(Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks) {
        a.a(application$ActivityLifecycleCallbacks);
    }

    public static void addDispatchAction(String str, String str2) {
        a.a(str, str2);
    }

    public static Context getAppContext(Context context) {
        return JConstants.getAppContext(context);
    }

    @Deprecated
    public static boolean getConnectionState(Context context) {
        Object objOnEvent = JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 67, false, null, null, new Object[0]);
        if (objOnEvent instanceof Boolean) {
            return ((Boolean) objOnEvent).booleanValue();
        }
        return false;
    }

    public static boolean getDebugMode() {
        return JConstants.DEBUG_MODE;
    }

    public static long getStartId(Context context) {
        return JCoreInternalHelper.getInstance().getStartId();
    }

    public static void init(Context context, int i, Bundle bundle) {
        Context appContext = JConstants.getAppContext(context);
        if (appContext == null) {
            return;
        }
        if (!b.a()) {
            f.l(TAG, "user don't auth, so return init");
            return;
        }
        JConstants.isCallInit.set(true);
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        bundle2.putLong("jg_init_start_time", System.currentTimeMillis());
        f.d(TAG, "init cmd:" + i);
        AtomicBoolean atomicBoolean = isInited;
        if (atomicBoolean.get()) {
            if (96 == i) {
                JCoreInternalHelper.getInstance().onEvent(appContext, JConstants.SDK_TYPE, 10, true, "tcp_a1", bundle2, new Object[0]);
                return;
            }
            return;
        }
        atomicBoolean.set(true);
        try {
            if (h.a(appContext)) {
                atomicBoolean.set(false);
                JConstants.isCallInit.set(false);
            } else {
                a.a(appContext);
                JCoreInternalHelper.getInstance().onEvent(appContext, JConstants.SDK_TYPE, 10, true, "tcp_a1", bundle2, new Object[0]);
            }
        } catch (Throwable unused) {
        }
    }

    public static void initCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 70, true, null, null, new Object[0]);
    }

    public static boolean isInternal() {
        return false;
    }

    public static boolean isTestEnv() {
        return JConstants.isTestEnv();
    }

    public static Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        boolean z;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 18:
            case 19:
            case 20:
            case JSONToken.SET /* 21 */:
            case JSONToken.DOT /* 25 */:
            case JSONToken.HEX /* 26 */:
            case 32:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 34:
            case 42:
            case 43:
            case 45:
            case 46:
            case 47:
            case 49:
            case 52:
            case 53:
            case 58:
            case 60:
            case 63:
            case 64:
            case 67:
            case 68:
            case 69:
            case 75:
            case 76:
            case 77:
            case 78:
            case 82:
            case 83:
            case 90:
            case 91:
            case 92:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 108:
            case 109:
            case 110:
            case 119:
            case 120:
            case 121:
            case 123:
            case 130:
            case 133:
                z = false;
                break;
            default:
                z = true;
                break;
        }
        return onEvent(context, str, i, z, str2, bundle, objArr);
    }

    public static void register(Context context, String str, Bundle bundle) {
        try {
            String strB = cn.jiguang.v.a.b(context);
            if (TextUtils.isEmpty(strB) || strB.equals(str)) {
                JConstants.APP_KEY = str;
            } else {
                f.j(TAG, "[register] not same appkey with manifest,please check it");
            }
            f.e(TAG, "[register]  appkey =" + JConstants.APP_KEY + " originKep=" + str);
            if (h.a(context)) {
                JConstants.isCallInit.set(false);
                return;
            }
            JConstants.isCallInit.set(true);
            a.a(context);
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            bundle2.putString("appkey", str);
            bundle2.putLong("jg_init_start_time", System.currentTimeMillis());
            JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "a5", bundle2, new Object[0]);
        } catch (Throwable unused) {
        }
    }

    public static void removeActivityLifeCallback(Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks) {
        a.b(application$ActivityLifecycleCallbacks);
    }

    public static void reportWakedData(Context context, Bundle bundle, int i) {
        if (context == null) {
            f.j(TAG, "[reportWakedData] context was null");
            return;
        }
        if (bundle == null) {
            f.j(TAG, "[reportWakedData] bundle was null");
            return;
        }
        int i2 = bundle.getInt("type", -1);
        if (i2 != -1) {
            i = i2;
        }
        if (i != 1 && i != 2 && i != 4 && i != 8 && i != 16 && i != 32) {
            f.j(TAG, "[reportWakedData] wrong type:" + i);
        } else {
            bundle.putInt("type", i);
            f.c(TAG, "action - reportWakedData" + bundle.toString());
            onEvent(context, null, 74, null, bundle, new Object[0]);
        }
    }

    public static void requestPermission(Context context) {
        String str;
        if (context == null) {
            str = "[requestPermission] context was null";
        } else if (!(context instanceof Activity)) {
            str = "[requestPermission] context must instanceof Activity";
        } else if (context.getApplicationInfo().targetSdkVersion < 23) {
            str = "[requestPermission] app targetSdkVersion<23";
        } else {
            if (context.getApplicationInfo().targetSdkVersion < 23) {
                return;
            }
            try {
                LinkedList linkedList = new LinkedList();
                linkedList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                linkedList.add("android.permission.READ_EXTERNAL_STORAGE");
                linkedList.add("android.permission.ACCESS_FINE_LOCATION");
                linkedList.add("android.permission.READ_PHONE_STATE");
                if (JConstants.isAndroidQ(context, false, "will request background location permission")) {
                    linkedList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                }
                List<String> listA = p.a(context, linkedList);
                if (listA != null && !listA.isEmpty()) {
                    f.a(TAG, "lackPermissions:" + listA);
                    Class.forName("android.app.Activity").getDeclaredMethod("requestPermissions", String[].class, Integer.TYPE).invoke(context, listA.toArray(new String[listA.size()]), 1);
                    return;
                }
                return;
            } catch (Exception e) {
                str = "#unexcepted - requestPermission e:" + e;
            }
        }
        f.j(TAG, str);
    }

    public static void setAnalysisAction(JAnalyticsAction jAnalyticsAction) {
        JConstants.jAnalyticsAction = jAnalyticsAction;
    }

    public static void setDebugMode(boolean z) {
        JConstants.DEBUG_MODE = z;
    }

    public static void setLBSEnable(Context context, boolean z) {
        f.c(TAG, "action - setLBSEnable-control:" + z);
        f.j(TAG, "Since the SDK has provided a new geographical location control interface, part of the control logic has become invalid, and this interface will be gradually deprecated. Please adapt to the new interface as soon as possible.");
        if (!z) {
            try {
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ap().a(Boolean.FALSE)});
            } catch (Throwable unused) {
            }
        }
        onEvent(context, null, 27, null, null, Boolean.valueOf(z));
    }

    public static void setSDKConfigs(Context context, Bundle bundle) {
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 55, true, null, bundle, new Object[0]);
    }

    public static void setStartId(Context context) {
        JCoreInternalHelper.getInstance().setStartId(context);
    }

    public static void stopCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 71, true, null, null, new Object[0]);
    }

    public static void unRegister(Context context) {
        JConstants.isCallInit.set(true);
        a.a(context);
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "tcp_a23", null, new Object[0]);
    }

    public static Object onEvent(Context context, String str, int i, boolean z, String str2, Bundle bundle, Object... objArr) {
        if (96 == i) {
            try {
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                f.d(TAG, "saveAuth：" + zBooleanValue);
                b.a(zBooleanValue, true);
            } catch (Throwable unused) {
            }
        }
        if (!cn.jiguang.c.b.a.contains(Integer.valueOf(i))) {
            init(context, i, bundle);
        }
        return JCoreInternalHelper.getInstance().onEvent(context, str, i, z, str2, bundle, objArr);
    }

    public static void changeLiveStatus(boolean z) {
    }

    public static void register(Context context, String str) {
        try {
            register(context, str, null);
        } catch (Throwable unused) {
        }
    }

    public static void init(Context context) {
        init(context, null);
    }

    public static void init(Context context, Bundle bundle) {
        init(context, DEFAULT_CMD, bundle);
    }
}
