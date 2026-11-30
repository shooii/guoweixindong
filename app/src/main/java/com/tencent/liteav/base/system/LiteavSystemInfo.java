package com.tencent.liteav.base.system;

import android.app.ActivityManager;
import android.app.ActivityManager$RunningServiceInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.umeng.analytics.pro.bc;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class LiteavSystemInfo {
    private static final int APP_SYSTEM_METHOD_DEFAULT_GET_INTERVAL_MS = 1000;
    private static final String EXT_KEY_APP_BACKGROUND = "isAppBackground";
    private static final String EXT_KEY_APP_NAME = "appName";
    private static final String EXT_KEY_APP_PACKAGE_NAME = "appPackageName";
    private static final String EXT_KEY_APP_VERSION = "appVersion";
    private static final String EXT_KEY_BUILD_BOARD = "buildBoard";
    private static final String EXT_KEY_BUILD_BRAND = "buildBrand";
    private static final String EXT_KEY_BUILD_HARDWARE = "buildHardware";
    private static final String EXT_KEY_BUILD_MANUFACTURER = "buildManufacturer";
    private static final String EXT_KEY_BUILD_MODEL = "buildModel";
    private static final String EXT_KEY_BUILD_VERSION = "buildVersion";
    private static final String EXT_KEY_BUILD_VERSION_INT = "buildVersionInt";
    private static final int NETWORK_TYPE_2G = 4;
    private static final int NETWORK_TYPE_3G = 3;
    private static final int NETWORK_TYPE_4G = 2;
    private static final int NETWORK_TYPE_5G = 6;
    private static final int NETWORK_TYPE_UNKNOWN = 0;
    private static final int NETWORK_TYPE_WIFI = 1;
    private static final int NETWORK_TYPE_WIRED = 5;
    private static final String TAG = "LiteavBaseSystemInfo";
    private static final com.tencent.liteav.base.util.q<String> sModel = new com.tencent.liteav.base.util.q<>(l.a());
    private static final com.tencent.liteav.base.util.q<String> sBrand = new com.tencent.liteav.base.util.q<>(m.a());
    private static final com.tencent.liteav.base.util.q<String> sManufacturer = new com.tencent.liteav.base.util.q<>(n.a());
    private static final com.tencent.liteav.base.util.q<String> sHardware = new com.tencent.liteav.base.util.q<>(o.a());
    private static final com.tencent.liteav.base.util.q<String> sSystemOSVersion = new com.tencent.liteav.base.util.q<>(p.a());
    private static final com.tencent.liteav.base.util.q<Integer> sSystemOSVersionInt = new com.tencent.liteav.base.util.q<>(q.a());
    private static final com.tencent.liteav.base.util.q<String> sBoard = new com.tencent.liteav.base.util.q<>(r.a());
    private static final com.tencent.liteav.base.util.q<String> sAppPackageName = new com.tencent.liteav.base.util.q<>(s.a());
    private static final com.tencent.liteav.base.util.q<String> sAppName = new com.tencent.liteav.base.util.q<>(d.a());
    private static final com.tencent.liteav.base.util.q<String> sAppVersion = new com.tencent.liteav.base.util.q<>(e.a());
    private static final com.tencent.liteav.base.util.q<String> sUUID = new com.tencent.liteav.base.util.q<>(f.a());
    private static final com.tencent.liteav.base.util.q<String[]> sCpuABIs = new com.tencent.liteav.base.util.q<>(g.a());
    private static final com.tencent.liteav.base.util.q<Long> sApkSize = new com.tencent.liteav.base.util.q<>(h.a());
    private static final com.tencent.liteav.base.util.q<String> sApkMd5 = new com.tencent.liteav.base.util.q<>(i.a());
    private static final com.tencent.liteav.base.util.q<String> sApkSha1 = new com.tencent.liteav.base.util.q<>(j.a());
    private static int sLastNetworkType = 0;
    private static final com.tencent.liteav.base.b.a sNetworkTypeThrottler = new com.tencent.liteav.base.b.a(1000);
    private static int sLastGateway = 0;
    private static final com.tencent.liteav.base.b.a sGatewayThrottler = new com.tencent.liteav.base.b.a(1000);
    private static boolean sLastMicPermission = false;
    private static final com.tencent.liteav.base.b.a sMicPermissionThrottler = new com.tencent.liteav.base.b.a(1000);
    private static boolean sLastIsBackground = false;
    private static final com.tencent.liteav.base.util.q<List<Pair<ActivityManager$RunningServiceInfo, ServiceInfo>>> sForegroundServices = new com.tencent.liteav.base.util.q<>(k.a());

    public static /* synthetic */ long access$lambda$0() {
        return getApkSizeFromSystem();
    }

    public static /* synthetic */ List access$lambda$1() {
        return getForegroundServices();
    }

    private static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    private static String getApkHashFromSystem(String str) {
        ApplicationInfo applicationInfo;
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            if (applicationContext != null && (applicationInfo = applicationContext.getApplicationInfo()) != null && !TextUtils.isEmpty(applicationInfo.sourceDir)) {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                FileInputStream fileInputStream = new FileInputStream(applicationInfo.sourceDir);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            fileInputStream.close();
                            return bytesToHex(messageDigest.digest());
                        }
                        messageDigest.update(bArr, 0, i);
                        LiteavLog.e("LiteavSystemInfo", "getApkHashFromSystem failed.", th);
                        return "";
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        throw th2;
                    }
                }
            }
            return "";
        } catch (Throwable th3) {
            LiteavLog.e("LiteavSystemInfo", "getApkHashFromSystem failed.", th3);
            return "";
        }
    }

    public static String getApkMd5() {
        try {
            return sApkMd5.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getApkMd5 failed.", th);
            return "";
        }
    }

    public static String getApkSha1() {
        try {
            return sApkSha1.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getApkSha1 failed.", th);
            return "";
        }
    }

    public static long getApkSize() {
        try {
            return sApkSize.a().longValue();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getApkSize failed.", th);
            return 0L;
        }
    }

    private static long getApkSizeFromSystem() {
        ApplicationInfo applicationInfo;
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            if (applicationContext != null && (applicationInfo = applicationContext.getApplicationInfo()) != null && !TextUtils.isEmpty(applicationInfo.sourceDir)) {
                return new File(applicationInfo.sourceDir).length();
            }
            return 0L;
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getApkSizeFromSystem failed.", th);
            return 0L;
        }
    }

    public static synchronized int getAppBackgroundState() {
        try {
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAppBackgroundState failed.", th);
            return 0;
        }
        return com.tencent.liteav.base.util.i.a().b() ? 1 : 0;
    }

    public static String getAppName() {
        try {
            return sAppName.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAppName failed.", th);
            return "";
        }
    }

    public static String getAppPackageName() {
        try {
            return sAppPackageName.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAppPackageName failed.", th);
            return "";
        }
    }

    public static synchronized int getAppThreadSize() {
        ThreadGroup threadGroup;
        try {
            threadGroup = Thread.currentThread().getThreadGroup();
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAppThreadSize failed.", th);
            return 1;
        }
        return threadGroup.activeCount();
    }

    public static String getAppVersion() {
        try {
            return sAppVersion.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAppVersion failed.", th);
            return "";
        }
    }

    public static synchronized boolean getAudioRecordPermission() {
        try {
            if (sMicPermissionThrottler.a()) {
                sLastMicPermission = getAudioRecordPermissionFromSystem();
            }
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getAudioRecordPermission failed.", th);
            return false;
        }
        return sLastMicPermission;
    }

    private static boolean getAudioRecordPermissionFromSystem() {
        Context applicationContext = ContextUtils.getApplicationContext();
        return applicationContext != null && applicationContext.checkPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid()) == 0;
    }

    public static String getBoard() {
        return sBoard.a();
    }

    public static String getBrand() {
        return sBrand.a();
    }

    public static String getDeviceUuid() {
        try {
            return sUUID.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getDeviceUuid failed.", th);
            return "";
        }
    }

    private static List<Pair<ActivityManager$RunningServiceInfo, ServiceInfo>> getForegroundServices() {
        ArrayList arrayList = new ArrayList();
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            if (applicationContext == null) {
                Log.e(TAG, "Context is null.", new Object[0]);
                return arrayList;
            }
            List<ActivityManager$RunningServiceInfo> runningServices = ((ActivityManager) applicationContext.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null) {
                PackageManager packageManager = applicationContext.getPackageManager();
                for (ActivityManager$RunningServiceInfo activityManager$RunningServiceInfo : runningServices) {
                    arrayList.add(Pair.create(activityManager$RunningServiceInfo, packageManager.getServiceInfo(activityManager$RunningServiceInfo.service, bc.d)));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Log.e(TAG, "Get foreground services failed. ", th);
            return arrayList;
        }
    }

    public static synchronized int getGateway() {
        try {
            if (sGatewayThrottler.a()) {
                sLastGateway = getGatewayFromSystem();
            }
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getGateway failed.", th);
            return 0;
        }
        return sLastGateway;
    }

    private static int getGatewayFromSystem() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        try {
            return ((WifiManager) applicationContext.getSystemService("wifi")).getDhcpInfo().gateway;
        } catch (Throwable th) {
            Log.e(TAG, "getGateway error " + th.getMessage(), new Object[0]);
            return 0;
        }
    }

    public static String getHardware() {
        try {
            return sHardware.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getHardware failed.", th);
            return "";
        }
    }

    public static String getManufacturer() {
        try {
            return sManufacturer.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getManufacturer failed.", th);
            return "";
        }
    }

    public static String getModel() {
        try {
            return sModel.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getModel failed.", th);
            return "";
        }
    }

    public static synchronized int getNetworkType() {
        try {
            if (sNetworkTypeThrottler.a()) {
                sLastNetworkType = getNetworkTypeFromSystem();
            }
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getNetworkType failed.", th);
            return 0;
        }
        return sLastNetworkType;
    }

    private static int getNetworkTypeFromSystem() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null || (connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return 0;
        }
        if (activeNetworkInfo.getType() == 9) {
            return 5;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 1;
        }
        if (activeNetworkInfo.getType() != 0) {
            return 0;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
            if (telephonyManager == null) {
                return 0;
            }
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 4;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return 3;
                default:
                    if (getSystemOSVersionInt() >= 29 && networkType == 20) {
                        return 6;
                    }
                case 13:
                    return 2;
            }
        } catch (Exception unused2) {
            return 2;
        }
    }

    public static synchronized String getProperty(String str) {
        String property;
        try {
            property = System.getProperty(str);
            try {
                Log.i(TAG, "Get " + str + " property is " + property, new Object[0]);
            } catch (Throwable th) {
                th = th;
                Log.e(TAG, "Get property failed. ".concat(String.valueOf(th)), new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
            property = null;
        }
        return property;
    }

    public static int[] getScreenSizeInPixels() {
        try {
            int[] iArr = {0, 0};
            Context applicationContext = ContextUtils.getApplicationContext();
            if (applicationContext == null) {
                Log.e(TAG, "Context is null.", new Object[0]);
                return iArr;
            }
            WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
            if (windowManager == null) {
                Log.e(TAG, "WindowManager is null.", new Object[0]);
                return iArr;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            iArr[0] = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            iArr[1] = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            return iArr;
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getScreenSizeInPixels failed.", th);
            return null;
        }
    }

    public static String[] getSupportABIs() {
        try {
            return sCpuABIs.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getSupportABIs failed.", th);
            return null;
        }
    }

    public static String getSystemOSVersion() {
        try {
            return sSystemOSVersion.a();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getSystemOSVersion failed.", th);
            return "";
        }
    }

    public static int getSystemOSVersionInt() {
        try {
            return sSystemOSVersionInt.a().intValue();
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "getSystemOSVersionInt failed.", th);
            return 0;
        }
    }

    public static synchronized String getSystemProperty(String str) {
        String str2;
        str2 = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                String str3 = (String) objInvoke;
                try {
                    Log.i(TAG, "Get " + str + " property is " + str3, new Object[0]);
                    str2 = str3;
                } catch (Throwable th) {
                    th = th;
                    str2 = str3;
                    Log.e(TAG, "Get system property failed. ".concat(String.valueOf(th)), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str2;
    }

    public static boolean isForegroundServiceRunning(int i) {
        try {
            boolean zB = com.tencent.liteav.base.util.i.a().b();
            if (zB != sLastIsBackground) {
                sLastIsBackground = zB;
                sForegroundServices.a(getForegroundServices());
            }
            List<Pair<ActivityManager$RunningServiceInfo, ServiceInfo>> listA = sForegroundServices.a();
            if (listA == null) {
                return false;
            }
            for (Pair<ActivityManager$RunningServiceInfo, ServiceInfo> pair : listA) {
                if (((ActivityManager$RunningServiceInfo) pair.first).foreground && (getSystemOSVersionInt() < 29 || i == 0 || (((ServiceInfo) pair.second).getForegroundServiceType() & i) != 0)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            Log.e(TAG, "Get foreground service running failed. ", th);
        }
        return false;
    }

    public static boolean isVPNActive() {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            if (applicationContext == null || (connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity")) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "isVPNActive failed.", th);
            return false;
        }
    }

    public static /* synthetic */ void lambda$listenAppBackgroundState$11(boolean z) {
        onAppBackgroundStateChanged(z);
    }

    public static /* synthetic */ String lambda$static$0() throws Exception {
        return Build.MODEL;
    }

    public static /* synthetic */ String lambda$static$1() throws Exception {
        return Build.BRAND;
    }

    public static /* synthetic */ String lambda$static$10() throws Exception {
        return getApkHashFromSystem("SHA-1");
    }

    public static /* synthetic */ String lambda$static$2() throws Exception {
        return Build.MANUFACTURER;
    }

    public static /* synthetic */ String lambda$static$3() throws Exception {
        return Build.HARDWARE;
    }

    public static /* synthetic */ String lambda$static$4() throws Exception {
        return Build$VERSION.RELEASE;
    }

    public static /* synthetic */ Integer lambda$static$5() throws Exception {
        return Integer.valueOf(Build$VERSION.SDK_INT);
    }

    public static /* synthetic */ String lambda$static$6() throws Exception {
        return Build.BOARD;
    }

    public static /* synthetic */ String lambda$static$7() throws Exception {
        return t.a(sAppPackageName.a());
    }

    public static /* synthetic */ String[] lambda$static$8() throws Exception {
        return Build.SUPPORTED_ABIS;
    }

    public static /* synthetic */ String lambda$static$9() throws Exception {
        return getApkHashFromSystem("MD5");
    }

    public static synchronized void listenAppBackgroundState() {
        try {
            com.tencent.liteav.base.util.i.a().a(c.a());
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "listenAppBackgroundState failed.", th);
        }
    }

    private static native void nativeOnAppBackgroundStateChanged(int i);

    public static void onAppBackgroundStateChanged(boolean z) {
        nativeOnAppBackgroundStateChanged(z ? 1 : 0);
    }

    public static boolean setExtID(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            str.getClass();
            switch (str) {
                case "isAppBackground":
                    try {
                        com.tencent.liteav.base.util.i.a(Integer.parseInt(str2) == 1);
                        return true;
                    } catch (Exception e) {
                        Log.e(TAG, "set app background state failed. ".concat(String.valueOf(e)), new Object[0]);
                        break;
                    }
                    break;
                case "buildVersion":
                    sSystemOSVersion.a(str2);
                    return true;
                case "appName":
                    sAppName.a(str2);
                    return true;
                case "buildManufacturer":
                    sManufacturer.a(str2);
                    return true;
                case "buildBoard":
                    sBoard.a(str2);
                    return true;
                case "buildBrand":
                    sBrand.a(str2);
                    return true;
                case "buildModel":
                    sModel.a(str2);
                    return true;
                case "appPackageName":
                    sAppPackageName.a(str2);
                    return true;
                case "buildHardware":
                    sHardware.a(str2);
                    return true;
                case "buildVersionInt":
                    try {
                        sSystemOSVersionInt.a(Integer.valueOf(Integer.parseInt(str2)));
                        break;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return true;
                case "appVersion":
                    sAppVersion.a(str2);
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    public static void setSDKWorking(boolean z) {
        try {
            com.tencent.liteav.base.util.i.a().a = z;
        } catch (Throwable th) {
            LiteavLog.e("LiteavSystemInfo", "setSDKWorking failed.", th);
        }
    }
}
