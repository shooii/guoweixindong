package cn.jiguang.f;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.commons.p008j.c;
import cn.jiguang.w.f;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static String a = "DISABLE_DATA";
    public static String b = "ENABLE_DATA";
    public static String c = "KEY_CHANNEL";
    public static String d = "KEY_PLATFORM_TYPE";
    public static String e = "KEY_PLATFORM_REGID";
    private static AtomicBoolean f = new AtomicBoolean();

    public static List<String> A() {
        try {
            Object objA = b$b.a(20, null, null, new Object[0]);
            if (objA instanceof List) {
                return (List) objA;
            }
            f.i("JCommonHelper", "getAppPackageNames() returned non-List object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAppPackageNames: " + th.getMessage());
            return null;
        }
    }

    public static JSONObject B() {
        return d(false);
    }

    public static JSONObject C() {
        try {
            Object objA = a(1029);
            if (objA instanceof JSONObject) {
                return (JSONObject) objA;
            }
            f.i("JCommonHelper", "getNcidBox() returned non-JSONObject object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getNcidBox: " + th.getMessage());
            return null;
        }
    }

    public static JSONArray D() {
        try {
            Object objA = b$b.a(14, null, null, 1022);
            if (objA != null && (objA instanceof JSONArray)) {
                return (JSONArray) objA;
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
            return null;
        }
    }

    public static boolean a(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            f.c("JCommonHelper", String.format("Checking isConfigEnable, params: configId=%d, useUserConfig=%b, useRegisterPro=%b, useForeground=%b, useMethodFrq=%b, useMethodCount=%b", Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
            Object objA = b$b.a(18, null, null, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5));
            if (objA instanceof Boolean) {
                f.c("JCommonHelper", "isConfigEnable result: " + objA);
                return ((Boolean) objA).booleanValue();
            }
            f.i("JCommonHelper", "isConfigEnable returned non-Boolean: " + objA);
            return false;
        } catch (Throwable th) {
            f.i("JCommonHelper", String.format("Exception in isConfigEnable (configId=%d): %s", Integer.valueOf(i), th.getMessage()));
            return false;
        }
    }

    public static String b() {
        try {
            Object objA = a(1013);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getModel() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getModel: " + th.getMessage());
            return "";
        }
    }

    public static String c() {
        try {
            Object objA = a(1013, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getModel() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getModel: " + th.getMessage());
            return "";
        }
    }

    public static JSONObject d(boolean z) {
        try {
            Object objA = b$b.a(21, null, null, Boolean.valueOf(z));
            if (objA instanceof JSONObject) {
                f.c("JCommonHelper", "getDeviceInfo: " + objA);
                return (JSONObject) objA;
            }
            f.i("JCommonHelper", "getDeviceInfo() returned non-JSONObject object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getDeviceInfo: " + th.getMessage());
            return null;
        }
    }

    public static String e() {
        try {
            Object objA = a(1608);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getLocalSsid() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLocalSsid: " + th.getMessage());
            return "";
        }
    }

    public static String f() {
        try {
            Object objA = a(1601);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getLocalBssid() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLocalBssid: " + th.getMessage());
            return "";
        }
    }

    public static JSONObject g(int i) {
        try {
            JSONObject jSONObject = (JSONObject) b$b.a(24, null, null, Integer.valueOf(i));
            f.c("JCommonHelper", "getConfig: " + jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getConfig: " + th.getMessage());
            return null;
        }
    }

    public static String h() {
        try {
            Object objA = a(AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getFingerprint() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getFingerprint: " + th.getMessage());
            return "";
        }
    }

    public static String i() {
        try {
            Object objA = a(1015);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getProduct() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getProduct: " + th.getMessage());
            return "";
        }
    }

    public static String j() {
        try {
            Object objA = a(1010);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getMac() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getMac: " + th.getMessage());
            return "";
        }
    }

    public static boolean k() {
        try {
            Object objA = a(2500);
            if (objA instanceof Boolean) {
                return ((Boolean) objA).booleanValue();
            }
            f.i("JCommonHelper", "getRootState() returned non-Boolean object: " + objA);
            return false;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getRootState: " + th.getMessage());
            return false;
        }
    }

    public static String l() {
        try {
            Object objA = a(1001);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getAndroidId() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAndroidId: " + th.getMessage());
            return "";
        }
    }

    public static String m() {
        return c("");
    }

    public static String n() {
        return d("");
    }

    public static String o() {
        try {
            Object objA = a(1014);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getOsVersionName() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getOsVersionName: " + th.getMessage());
            return "";
        }
    }

    public static String p() {
        try {
            Object objA = a(1026);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getTimeZone() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getTimeZone: " + th.getMessage());
            return "";
        }
    }

    public static String q() {
        try {
            Object objA = a(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getManufacturer() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getManufacturer: " + th.getMessage());
            return "";
        }
    }

    public static String r() {
        try {
            Object objA = a(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getManufacturerApi() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getManufacturerApi: " + th.getMessage());
            return "";
        }
    }

    public static String s() {
        try {
            Object objA = a(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getLanguage() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLanguage: " + th.getMessage());
            return "";
        }
    }

    public static String t() {
        try {
            Object objA = a(1002);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getBrand() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getBrand: " + th.getMessage());
            return "";
        }
    }

    public static String u() {
        try {
            Object objA = a(1019);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getRomVersion() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getRomVersion: " + th.getMessage());
            return "";
        }
    }

    public static String v() {
        try {
            Object objA = a(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getOaid() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getOaid: " + th.getMessage());
            return "";
        }
    }

    public static String w() {
        try {
            Object objA = a(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getGaid() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getGaid: " + th.getMessage());
            return "";
        }
    }

    public static String x() {
        return e("");
    }

    public static int y() {
        return d(-1);
    }

    public static Bundle z() {
        try {
            Object objA = b$b.a(19, null, null, Boolean.FALSE);
            if (objA instanceof Bundle) {
                return (Bundle) objA;
            }
            f.i("JCommonHelper", "getGps() returned non-Bundle object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getGps: " + th.getMessage());
            return null;
        }
    }

    public static String b(String str) {
        try {
            Object objA = a(wt3.ERROR_CODE_IO_FILE_NOT_FOUND);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getImsi() returned non-String object: " + objA);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getImsi: " + th.getMessage());
            return str;
        }
    }

    public static String e(String str) {
        try {
            Object objA = a(1506);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getNetworkOperator() returned non-String object: " + objA);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getNetworkOperator: " + th.getMessage());
            return str;
        }
    }

    public static long f(int i) {
        JSONObject jSONObjectG = g(i);
        if (jSONObjectG != null) {
            return jSONObjectG.optLong("sc");
        }
        return 0L;
    }

    public static void h(String str) {
    }

    public static void b(Bundle bundle) {
        try {
            f.c("JCommonHelper", "si");
            b$b.a(15, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in si: " + th.getMessage());
        }
    }

    public static String c(String str) {
        try {
            Object objA = a(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getImei() returned non-String object: " + objA);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getImei: " + th.getMessage());
            return str;
        }
    }

    public static List<String> e(int i) {
        return a(false, i);
    }

    public static String f(String str) {
        try {
            Object objA = a(1504);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getIntNetworkType() returned non-Integer object: " + objA);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getIntNetworkType: " + th.getMessage());
            return str;
        }
    }

    public static String g() {
        try {
            Object objA = a(1017);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getResolutione() returned non-String object: " + objA);
            return "0*0";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getResolutione: " + th.getMessage());
            return "0*0";
        }
    }

    public static void b(boolean z) {
        try {
            f.c("JCommonHelper", "syncConnectedState");
            Bundle bundle = new Bundle();
            bundle.putBoolean("connected", z);
            b$b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncConnectedState: " + th.getMessage());
        }
    }

    public static void c(Bundle bundle) {
        try {
            f.c("JCommonHelper", "cm");
            b$b.a(16, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in cm: " + th.getMessage());
        }
    }

    public static long g(String str) {
        return 0L;
    }

    public static boolean b(int i) {
        return b(i, true);
    }

    public static void c(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("auth", z);
            b$b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncAuthState: " + th.getMessage());
        }
    }

    public static boolean b(int i, boolean z) {
        return a(i, z, true, false, false, false);
    }

    public static boolean c(int i) {
        return b(i, true);
    }

    public static boolean c(int i, boolean z) {
        return a(i, z, true, true, false, false);
    }

    public static String d() {
        try {
            Object objA = a(1020);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getScreenSize() returned non-String object: " + objA);
            return "0";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getScreenSize: " + th.getMessage());
            return "0";
        }
    }

    public static String d(String str) {
        try {
            Object objA = a(1032);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getFirstBoot() returned non-String object: " + objA);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getFirstBoot: " + th.getMessage());
            return str;
        }
    }

    public static int d(int i) {
        try {
            Object objA = b$b.a(27, null, null, new Object[0]);
            if (objA instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objA;
                if (jSONObject.optBoolean("isCharging")) {
                    return jSONObject.optInt("plugged", -1);
                }
                return -1;
            }
            f.i("JCommonHelper", "getChargedStatus() returned non-Integer object: " + objA);
            return i;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getChargedStatus: " + th.getMessage());
            return i;
        }
    }

    public static Object a(int i) {
        try {
            return b$b.a(14, null, null, Integer.valueOf(i));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getData: " + th.getMessage());
            return null;
        }
    }

    public static Object a(int i, boolean z) {
        try {
            return b$b.a(14, null, null, Integer.valueOf(i), Boolean.valueOf(z));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getData: " + th.getMessage());
            return null;
        }
    }

    public static Object a(Bundle bundle, Object... objArr) {
        try {
            return b$b.a(26, null, bundle, objArr);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
            return null;
        }
    }

    public static String a() {
        try {
            Object objA = a(2001);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getBaseBand() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getBaseBand: " + th.getMessage());
            return "";
        }
    }

    public static List<String> a(boolean z, int i) {
        try {
            Object objA = b$b.a(22, null, null, Boolean.valueOf(z), Integer.valueOf(i));
            if (objA != null && (objA instanceof List)) {
                return (List) objA;
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAppList: " + th.getMessage());
            return null;
        }
    }

    public static void a(long j) {
        try {
            f.c("JCommonHelper", "onLogin");
            Bundle bundle = new Bundle();
            bundle.putLong("serverTime", j);
            b$b.a(13, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in onLogin: " + th.getMessage());
        }
    }

    public static void a(long j, String str, String str2) {
        try {
            f.c("JCommonHelper", "onRegister");
            Bundle bundle = new Bundle();
            bundle.putLong("uid", j);
            bundle.putString("regId", str2);
            bundle.putString("password", str);
            b$b.a(12, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in onRegister: " + th.getMessage());
        }
    }

    public static void a(Context context) {
        try {
            f.c("JCommonHelper", "initServerConfig");
            String strA = cn.jiguang.v.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                f.i("JCommonHelper", "initServerConfig appKey: " + strA);
            } else {
                if (f.get()) {
                    return;
                }
                f.set(true);
                a(new a());
                a(context, strA, cn.jiguang.a.a.c, cn.jiguang.a.a.d);
            }
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in initServerConfig: " + th.getMessage());
        }
    }

    private static void a(Context context, String str, String str2, int i) {
        try {
            f.c("JCommonHelper", "initServerConfig imp");
            Bundle bundle = new Bundle();
            bundle.putString("appKey", str);
            bundle.putString("jversion_name", str2);
            bundle.putInt("jversion", i);
            b$b.a(context, 10, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in init: " + th.getMessage());
        }
    }

    public static void a(Bundle bundle) {
        try {
            f.c("JCommonHelper", "syncUserConfig");
            b$b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncUserConfig: " + th.getMessage());
        }
    }

    private static void a(c cVar) {
        try {
            b$b.a(cVar);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in addCallback: " + th.getMessage());
        }
    }

    public static void a(String str) {
        try {
            f.c("JCommonHelper", "syncChannel");
            Bundle bundle = new Bundle();
            bundle.putString(c, str);
            b$b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncChannel: " + th.getMessage());
        }
    }

    public static void a(String str, Bundle bundle) {
        try {
            b$b.a(25, str, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
        }
    }

    public static void a(boolean z) {
        try {
            f.c("JCommonHelper", "syncForegroundState");
            Bundle bundle = new Bundle();
            bundle.putBoolean("isForeground", z);
            b$b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncForegroundState: " + th.getMessage());
        }
    }

    public static PackageInfo a(String str, int i) {
        try {
            return (PackageInfo) b$b.a(17, null, null, str, Integer.valueOf(i));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getPackageInfo: " + th.getMessage());
            return null;
        }
    }
}
