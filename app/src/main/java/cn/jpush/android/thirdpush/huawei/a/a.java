package cn.jpush.android.thirdpush.huawei.a;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage$Notification;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static String a = "";
    private static boolean b = false;
    private static boolean c = false;
    private static Bundle d = null;
    private static String e = "[^0-9]";
    private static String f = "";
    private static Bundle g;
    private static Boolean h;

    public static void a(Context context, RemoteMessage$Notification remoteMessage$Notification, String str) {
        try {
            if (remoteMessage$Notification == null) {
                Logger.d("HWPushHelper", "notification is null");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String intentUri = remoteMessage$Notification.getIntentUri();
            if (TextUtils.isEmpty(intentUri)) {
                Logger.ww("HWPushHelper", "intentUri is null");
                return;
            }
            Logger.dd("HWPushHelper", "intentUri is :" + intentUri);
            Intent uri = Intent.parseUri(intentUri, 0);
            Intent intent = new Intent(uri);
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setComponent(null);
            uri.setSelector(null);
            String dataString = intent.getDataString();
            if (TextUtils.isEmpty(dataString)) {
                Logger.ww("HWPushHelper", "content is null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 2);
            bundle.putInt(JThirdPlatFormInterface.KEY_NOTI_ID, remoteMessage$Notification.getNotifyId());
            bundle.putString(JThirdPlatFormInterface.KEY_DATA, dataString);
            JThirdPlatFormInterface.doAction(context, str, bundle);
        } catch (Throwable th) {
            Logger.ww("HWPushHelper", "doHWPushMessage error:" + th.getMessage());
        }
    }

    private static String b(Context context, String str) {
        try {
            Bundle bundle = g;
            if (bundle == null) {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if (applicationInfo == null) {
                    Logger.w("HWPushHelper", "metadata: Can not get metaData from ApplicationInfo");
                    return null;
                }
                bundle = applicationInfo.metaData;
                g = bundle;
            }
            if (bundle != null) {
                Object obj = bundle.get(str);
                return obj != null ? String.valueOf(obj) : "";
            }
            Logger.w("HWPushHelper", "NO meta data defined in manifest.");
            return "";
        } catch (Throwable th) {
            Logger.ww("HWPushHelper", "get  meta error:" + th);
            return "";
        }
    }

    public static String c(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        if (context == null) {
            Logger.ww("HWPushHelper", "getAppID error context was null");
            return null;
        }
        Bundle bundle = d;
        if (bundle != null) {
            a = bundle.getString("HW_APPID");
            Logger.d("HWPushHelper", "use config data, app_id: " + a);
            n(context);
        }
        if (TextUtils.isEmpty(a)) {
            String strL = l(context);
            a = strL;
            if (TextUtils.isEmpty(strL)) {
                a = m(context);
            }
        }
        return a;
    }

    public static void d(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TTOKEN, str);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 2);
            JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_RREGISTER_TTOKEN, bundle);
        } catch (Throwable th) {
            Logger.w("HWPushHelper", "sendToken error:" + th.getMessage());
        }
    }

    public static byte e(Context context) {
        return (byte) 2;
    }

    public static String f(Context context) {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        try {
            f = String.valueOf(b(context, "com.huawei.hms.client.service.name:push")).split(":")[1];
        } catch (Throwable th) {
            Logger.ww("HWPushHelper", "get huawei version from meta error:" + th);
        }
        return f;
    }

    public static synchronized void g(Context context) {
        if (b) {
            return;
        }
        if (context == null) {
            Logger.d("HWPushHelper", "context is null");
            return;
        }
        boolean zJ = j(context);
        c = zJ;
        Logger.kd("HWPushHelper", (zJ ? "support " : "not support ").concat("huawei"));
        b = true;
    }

    public static boolean h(Context context) {
        String appKey = JCoreHelper.getAppKey(context);
        if (TextUtils.isEmpty(appKey)) {
            Logger.ii("HWPushHelper", "jpush appkey is empty,need not clear plugin rid");
            return false;
        }
        String str = (String) Sp.get(context, Key.ThirdPush_ClearFlag());
        String hash = JThirdPlatFormInterface.toHash(appKey + JCoreHelper.getJCoreSDKVersionInt() + JCoreHelper.getJPushSDKVersionInt());
        if (TextUtils.isEmpty(str)) {
            Sp.set(context, Key.ThirdPush_ClearFlag().set(hash));
            return false;
        }
        if (TextUtils.isEmpty(hash)) {
            return true;
        }
        if (TextUtils.equals(str, hash)) {
            return false;
        }
        Sp.set(context, Key.ThirdPush_ClearFlag().set(hash));
        return true;
    }

    public static boolean i(Context context) {
        g(context);
        return c;
    }

    private static boolean j(Context context) {
        String lowerCase;
        try {
            lowerCase = Build.MANUFACTURER;
            try {
                lowerCase = lowerCase.toLowerCase();
            } catch (Throwable th) {
                th = th;
                Logger.ww("HWPushHelper", "get manufacturer error:" + th);
            }
        } catch (Throwable th2) {
            th = th2;
            lowerCase = "";
        }
        if (!TextUtils.isEmpty(lowerCase)) {
            if ("huawei".equals(lowerCase) || ("honor".equals(lowerCase) && !k(context) && b())) {
                boolean z = a() && a(context) && b(context);
                if (z) {
                    AutoInitHelper.setAutoInitEnabled(context, false);
                }
                return z;
            }
            if (!TextUtils.equals(lowerCase, "meizu") && !TextUtils.equals(lowerCase, "honor") && !TextUtils.equals(lowerCase, "oppo") && !TextUtils.equals(lowerCase, "realme") && !TextUtils.equals(lowerCase, "oneplus") && !TextUtils.equals(lowerCase, "vivo") && !TextUtils.equals(lowerCase, "xiaomi") && !TextUtils.equals(lowerCase, "blackshark") && !k(context) && a(context) && b(context)) {
                AutoInitHelper.setAutoInitEnabled(context, false);
                a(context, JThirdPlatFormInterface.KEY_VENDOR_PUSH_MANUFACTURE_UNKNOWN, "hw: " + lowerCase);
                return true;
            }
        }
        return false;
    }

    private static boolean k(Context context) {
        try {
            Class<?> cls = Class.forName("com.hihonor.push.sdk.HonorPushClient");
            boolean zBooleanValue = ((Boolean) cls.getMethod("checkSupportHonorPush", Context.class).invoke(cls.getMethod("getInstance", null).invoke(null, null), context)).booleanValue();
            Logger.d("HWPushHelper", "isSupportHonorPush =" + zBooleanValue);
            return zBooleanValue;
        } catch (Throwable th) {
            Logger.e("HWPushHelper", " isSupportHonorPush error:" + th);
            return false;
        }
    }

    private static String l(Context context) {
        String string = "";
        try {
            string = AGConnectServicesConfig.fromContext(context).getString("client/app_id");
            Logger.kd("HWPushHelper", "get huawei appId from json:" + string);
            return string;
        } catch (Throwable th) {
            Logger.kw("HWPushHelper", "get huawei appId from json error:" + th);
            return string;
        }
    }

    private static String m(Context context) {
        String strB;
        String str = "";
        try {
            strB = b(context, "com.huawei.hms.client.appid");
            try {
                if (!TextUtils.isEmpty(strB) && strB.startsWith("appid=")) {
                    strB = strB.replace("appid=", "");
                }
            } catch (Throwable th) {
                th = th;
                str = strB;
                Logger.ww("HWPushHelper", "get huawei appId from meta error:" + th);
                strB = str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Logger.kd("HWPushHelper", "get huawei appId from meta - com.huawei.hms.client.appid value:" + strB);
        return strB;
    }

    private static void n(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        if (TextUtils.isEmpty(a) || (sharedPreferences = context.getSharedPreferences("push_config_huawei", 0)) == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        sharedPreferences$EditorEdit.putString("com.huawei.hms.client.appid", a);
        sharedPreferences$EditorEdit.apply();
        Logger.d("HWPushHelper", "update appkey config success");
    }

    private static synchronized boolean d(Context context) {
        Boolean bool = h;
        if (bool != null) {
            return bool.booleanValue();
        }
        h = Boolean.TRUE;
        if ("false".equals(b(context, "hw_check_app_installed"))) {
            h = Boolean.FALSE;
        }
        return h.booleanValue();
    }

    private static String b(Throwable th) {
        try {
            return Pattern.compile(e).matcher(th.getMessage()).replaceAll("").trim();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean b() {
        String strA = a("ro.build.version.emui");
        Logger.kd("HWPushHelper", "isEmotionOs name:" + strA);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        String lowerCase = strA.toLowerCase();
        if (!lowerCase.contains("magicui") && !lowerCase.contains("magicos")) {
            return false;
        }
        Logger.kd("HWPushHelper", "isEmotionOs true");
        return true;
    }

    private static boolean b(Context context) {
        try {
            ServiceInfo serviceInfoA = a(context, context.getPackageName(), HmsMessageService.class);
            if (serviceInfoA != null) {
                Logger.dd("HWPushHelper", "found service:" + serviceInfoA.name);
                return true;
            }
            Logger.ww("HWPushHelper", "AndroidManifest.xml missing service extends huawei's PushService");
            return false;
        } catch (Throwable th) {
            Logger.ww("HWPushHelper", "checkService error:" + th);
            return false;
        }
    }

    private static void c(Context context, String str) {
        a(context, str, "");
    }

    public static /* synthetic */ String a(Throwable th) {
        return b(th);
    }

    private static void a(Context context, String str, String str2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, String.valueOf(2));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLUGIN_SDK_VER, "6.0.0");
            jSONObject.put(JThirdPlatFormInterface.KEY_VENDOR_SDK_VER, f(context));
            jSONObject.put(JThirdPlatFormInterface.KEY_EXTRA, str2);
            bundle.putString(JThirdPlatFormInterface.KEY_EXTRA, jSONObject.toString());
            JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_SEND_EXCEPTION, bundle);
        } catch (Throwable unused) {
        }
    }

    private static String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            Logger.d("HWPushHelper", "get " + str + " version is:" + str2);
            return str2;
        } catch (Throwable th) {
            Logger.e("HWPushHelper", " get " + str + "wrong error:" + th.getMessage());
            return "";
        }
    }

    private static ServiceInfo a(Context context, String str, Class cls) {
        ServiceInfo[] serviceInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            Logger.w("HWPushHelper", "Action - hasComponent, invalid param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            PackageInfo packageInfo = JCoreHelper.getPackageInfo(context, str, 4);
            if (packageInfo != null && (serviceInfoArr = packageInfo.services) != null && serviceInfoArr.length != 0) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    try {
                        if (cls.isAssignableFrom(Class.forName(serviceInfo.name, false, cls.getClassLoader())) && serviceInfo.enabled) {
                            return serviceInfo;
                        }
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Logger.ww("HWPushHelper", "getReceiver error:" + th);
        }
    }

    public static void a(Context context, Bundle bundle) {
        d = bundle;
        g(context);
    }

    public static String a(Context context, boolean z) {
        try {
            if (context == null) {
                Logger.d("HWPushHelper", "context is null");
                return null;
            }
            if (JCoreHelper.getJCoreSDKVersionInt() >= 238 && JCoreHelper.getJPushSDKVersionInt() >= 366) {
                JCoreHelper.futureExecutor(context.getApplicationContext(), new a$a(context, z));
            } else {
                new Thread(new a$a(context, z)).start();
            }
            return null;
        } catch (Throwable th) {
            Logger.w("HWPushHelper", "get token error:" + th.getMessage());
        }
    }

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            Logger.i("HWPushHelper", "get EMUI version is:" + str);
            return !TextUtils.isEmpty(str) && a(str.toLowerCase().replace("emotionui_", ""), "4.1") >= 0;
        } catch (Throwable th) {
            Logger.e("HWPushHelper", " getEMUIVersion error:" + th);
        }
        return false;
    }

    private static boolean a(Context context) {
        try {
            if (d(context)) {
                return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) == 0;
            }
            Logger.ww("HWPushHelper", "checkAppInstalled is false");
            return true;
        } catch (Throwable th) {
            Logger.ee("HWPushHelper", "Please check *.jar files your project depends on, can't load class - com.huawei.hms.api.HuaweiApiAvailability \nerror:" + th);
            uy4.a("Please check *.jar files your project depends on.", th);
            return false;
        }
    }

    private static int a(String str, String str2) {
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] strArrSplit = str.split("[._]");
            String[] strArrSplit2 = str2.split("[._]");
            if (strArrSplit.length > strArrSplit2.length) {
                strArrSplit2 = (String[]) Arrays.copyOf(strArrSplit2, strArrSplit.length);
            } else if (strArrSplit.length < strArrSplit2.length) {
                strArrSplit = (String[]) Arrays.copyOf(strArrSplit, strArrSplit2.length);
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                long j = (TextUtils.isEmpty(strArrSplit[i]) ? 0L : Long.parseLong(strArrSplit[i])) - (TextUtils.isEmpty(strArrSplit2[i]) ? 0L : Long.parseLong(strArrSplit2[i]));
                if (j > 0) {
                    return 1;
                }
                if (j < 0) {
                    return -1;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return str.compareTo(str2);
        }
    }

    public static /* synthetic */ void a(Context context, String str) {
        c(context, str);
    }
}
