package com.tencent.rtmp;

import android.content.Context;
import com.tencent.liteav.LiveSettingJni;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.HttpDnsUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.LiteavLog$b;
import com.tencent.liteav.base.util.SoLoader;
import com.tencent.liteav.sdk.common.HouseBuilder;
import com.tencent.liteav.sdk.common.HouseBuilder$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXLiveBase {
    private static final String TAG = "TXLiveBase";
    private static TXLiveBase instance = new TXLiveBase();
    private static TXLiveBase$b networkTimeCallback = new TXLiveBase$b((byte) 0);
    private static volatile TXLiveBaseListener sListener;

    static {
        if (SoLoader.loadAllLibraries()) {
            CommonUtil.setUpdateNetworkTimeCallback(networkTimeCallback);
        }
    }

    private TXLiveBase() {
    }

    public static /* synthetic */ TXLiveBaseListener access$100() {
        return sListener;
    }

    public static void enableCustomHttpDNS(boolean z) {
        if (z) {
            HttpDnsUtil.enableCustomHttpDNS(true, new TXLiveBase$2());
        } else {
            HttpDnsUtil.enableCustomHttpDNS(false, null);
        }
    }

    public static TXLiveBase getInstance() {
        return instance;
    }

    public static long getNetworkTimestamp() {
        return CommonUtil.getNetworkTimestamp();
    }

    public static String getPituSDKVersion() {
        return "";
    }

    public static String getSDKVersionStr() {
        return CommonUtil.getSDKVersionStr();
    }

    public static boolean isLibraryPathValid(String str) {
        return false;
    }

    public static void onUpdateNetworkTime(int i, String str) {
        TXLiveBaseListener tXLiveBaseListener = sListener;
        if (tXLiveBaseListener != null) {
            tXLiveBaseListener.onUpdateNetworkTime(i, str);
        }
    }

    public static void setAppID(String str) {
        LiveSettingJni.setAppId(str);
    }

    public static void setAppVersion(String str) {
        LiteavLog.i(TAG, "Set app version:".concat(String.valueOf(str)));
        LiveSettingJni.setAppVersion(str);
    }

    public static void setConsoleEnabled(boolean z) {
        LiteavLog.nativeSetConsoleLogEnabled(z);
    }

    public static boolean setExtID(String str, String str2) {
        return LiteavSystemInfo.setExtID(str, str2);
    }

    public static int setGlobalEnv(String str) {
        return CommonUtil.setGlobalEnv(str);
    }

    public static boolean setLibraryPath(String str) {
        SoLoader.setLibraryPath(str);
        boolean zLoadAllLibraries = SoLoader.loadAllLibraries();
        if (zLoadAllLibraries) {
            CommonUtil.setUpdateNetworkTimeCallback(networkTimeCallback);
        }
        return zLoadAllLibraries;
    }

    public static void setListener(TXLiveBaseListener tXLiveBaseListener) {
        LiteavLog.setCallback(new TXLiveBase$a((byte) 0));
        LiteavLog.nativeSetLogCallbackEnabled(tXLiveBaseListener != null);
        sListener = tXLiveBaseListener;
    }

    public static void setLogLevel(int i) {
        LiteavLog$b liteavLog$b;
        LiteavLog$b liteavLog$b2 = LiteavLog$b.kAll;
        if (i == 2) {
            liteavLog$b = LiteavLog$b.kInfo;
        } else if (i == 3) {
            liteavLog$b = LiteavLog$b.kWarning;
        } else if (i == 4) {
            liteavLog$b = LiteavLog$b.kError;
        } else if (i != 5) {
            liteavLog$b = i != 6 ? LiteavLog$b.kAll : LiteavLog$b.kNone;
        } else {
            liteavLog$b = LiteavLog$b.kFatal;
        }
        LiteavLog.nativeSetLogLevel(liteavLog$b.mNativeValue);
    }

    public static void setRootDirectory(String str) {
        TXLiveBaseJni.nativeSetRootDirectory(str);
    }

    public static void setUserId(String str) {
        LiveSettingJni.setUserId(str);
    }

    public static int updateNetworkTime() {
        return CommonUtil.updateNetworkTime();
    }

    public String getLicenceInfo(Context context) {
        if (context == null) {
            LiteavLog.e(TAG, "getLicenceInfo error, context cannot be empty.");
            return "";
        }
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        return HouseBuilder.getInstance().getHouse(HouseBuilder$c.LIVE);
    }

    public void setLicence(Context context, String str, String str2) {
        if (context == null) {
            LiteavLog.e(TAG, "setLicence error, Context cannot be empty.");
            return;
        }
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        HouseBuilder.getInstance().setListener(new TXLiveBase$1(this));
        HouseBuilder.getInstance().setHouse(HouseBuilder$c.LIVE, str, str2);
    }

    public static void setPituLicencePath(String str) {
    }
}
