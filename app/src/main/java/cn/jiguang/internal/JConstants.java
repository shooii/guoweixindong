package cn.jiguang.internal;

import android.content.Context;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.api.JAnalyticsAction;
import cn.jiguang.av.r;
import cn.jiguang.w.f;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JConstants {
    public static final byte AES_CBC = 1;
    public static String APP_KEY = "";
    public static final String DATA_PROVIDER_SUFFIX = ".DataProvider";
    public static final long DAY = 86400000;
    public static final String ENCODING_UTF_8 = "UTF-8";
    public static final long HOUR = 3600000;
    public static final boolean INTERNAL_USE = false;
    public static final boolean IS_FOR_GOOGLE_PLAY_USE = false;
    public static final boolean IS_FOR_GOOGLE_PURE_USE = false;
    public static final boolean IS_FOR_JBASIC = false;
    public static final boolean LOG_ENABLE = true;
    public static final int LOG_ENABLED_LEVEL = 2;
    public static final boolean LOG_FILE_ENABLE = true;
    public static final long MIN = 60000;
    public static final boolean REPORT_SUPPORT_HTTP = false;
    public static final boolean REPORT_USE_HTTPS = true;
    public static final String SDK_TYPE = "JCore";
    public static final long SECOND = 1000;
    public static final byte SM4_CBC = 2;
    public static final boolean SUPPORT_DY = true;
    private static final String TAG = "JConstants";
    public static final String USER_SERVICE_ACTION = "cn.jiguang.user.service.action";
    public static JAnalyticsAction jAnalyticsAction;
    public static int tcpSessionId;
    public static String testJOperateBaseUrl;
    public static LinkedList<String> TUU = new LinkedList<>();
    public static boolean AT_I = false;
    public static String SDK_NAME = "";
    public static String SDK_VERSION = BuildConfig.VERSION_NAME;
    public static int SDK_VERSION_INT = BuildConfig.VERSION_CODE;
    public static boolean DEBUG_MODE = false;
    public static boolean CMD_TO_PRINT_ALL_LOG = false;
    public static boolean isInstrumentationHookFailed = true;
    public static AtomicBoolean isCallInit = new AtomicBoolean();
    public static int DEFAULT_HEARTBEAT_INTERVAL = 285;
    public static int DEFAULT_ALARM_DELAY = 285 + 5;
    public static byte tcpAlgorithm = 1;
    private static boolean testEnv = false;
    public static String testCountry = "";
    public static String testBannedConfigUrl = "";
    public static String testLimitConfigUrl = "";
    private static boolean isTestAndroidQ = false;
    private static final AtomicReference<Context> mApplicationContext = new AtomicReference<>();

    public static Context getAppContext(Context context) {
        AtomicReference<Context> atomicReference = mApplicationContext;
        Context context2 = atomicReference.get();
        if (context2 != null) {
            return context2;
        }
        Context applicationContext = context != null ? context.getApplicationContext() : r.a();
        atomicReference.set(applicationContext);
        return applicationContext;
    }

    public static boolean isAndroidQ(Context context, boolean z, String str) {
        boolean z2 = true;
        if (z && context.getApplicationInfo().targetSdkVersion <= 28) {
            z2 = false;
        }
        if (z2) {
            f.c(TAG, "is Android Q, msg: " + str);
        }
        return z2;
    }

    public static boolean isTestEnv() {
        return false;
    }

    public static void testAndroidQ() {
        f.c(TAG, "call testAndroidQ");
        isTestAndroidQ = true;
    }

    public static void setTestEnv(boolean z) {
    }

    public static Context getAppContext() {
        return getAppContext(null);
    }
}
