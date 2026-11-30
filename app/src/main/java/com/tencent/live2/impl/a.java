package com.tencent.live2.impl;

import android.content.Context;
import com.tencent.liteav.LiveSettingJni;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.LiteavLog$b;
import com.tencent.liteav.live.V2TXLivePremierJni;
import com.tencent.liteav.sdk.common.HouseBuilder;
import com.tencent.liteav.sdk.common.HouseBuilder$c;
import com.tencent.live2.V2TXLiveDef$V2TXLiveAudioFrameObserverFormat;
import com.tencent.live2.V2TXLiveDef$V2TXLiveLogConfig;
import com.tencent.live2.V2TXLiveDef$V2TXLiveSocks5ProxyConfig;
import com.tencent.live2.V2TXLivePremier$V2TXLivePremierObserver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a {
    public static final a$a a = new a$a();
    private static volatile V2TXLivePremier$V2TXLivePremierObserver b;

    public static void a(V2TXLiveDef$V2TXLiveLogConfig v2TXLiveDef$V2TXLiveLogConfig) {
        LiteavLog$b liteavLog$b;
        if (v2TXLiveDef$V2TXLiveLogConfig != null) {
            LiteavLog.nativeSetConsoleLogEnabled(v2TXLiveDef$V2TXLiveLogConfig.enableConsole);
            LiteavLog.nativeSetLogToFileEnabled(v2TXLiveDef$V2TXLiveLogConfig.enableLogFile);
            String str = v2TXLiveDef$V2TXLiveLogConfig.logPath;
            if (str != null) {
                LiteavLog.nativeSetLogFilePath(str);
            }
            int i = v2TXLiveDef$V2TXLiveLogConfig.logLevel;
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
            a$a a_a = a;
            boolean z = v2TXLiveDef$V2TXLiveLogConfig.enableObserver;
            if (!z) {
                a_a = null;
            }
            LiteavLog.setCallback(a_a);
            LiteavLog.nativeSetLogCallbackEnabled(z);
        }
    }

    public static void b(boolean z, V2TXLiveDef$V2TXLiveAudioFrameObserverFormat v2TXLiveDef$V2TXLiveAudioFrameObserverFormat) {
        V2TXLivePremierJni.enableAudioPlayoutObserver(z, v2TXLiveDef$V2TXLiveAudioFrameObserverFormat);
    }

    public static int c(String str) {
        return V2TXLivePremierJni.callExperimentalAPI(str);
    }

    public static /* synthetic */ V2TXLivePremier$V2TXLivePremierObserver b() {
        return b;
    }

    public static void b(String str) {
        LiveSettingJni.setUserId(str);
    }

    public static void a(V2TXLivePremier$V2TXLivePremierObserver v2TXLivePremier$V2TXLivePremierObserver) {
        b = v2TXLivePremier$V2TXLivePremierObserver;
        a.a = v2TXLivePremier$V2TXLivePremierObserver;
        V2TXLivePremierJni.setObserver(v2TXLivePremier$V2TXLivePremierObserver);
    }

    public static String a() {
        return CommonUtil.getSDKVersionStr();
    }

    public static void a(String str) {
        CommonUtil.setGlobalEnv(str);
    }

    public static void a(Context context, String str, String str2) {
        if (context == null) {
            LiteavLog.e("V2TXLivePremierImpl", "setLicence error, context cannot be empty.");
            return;
        }
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        HouseBuilder.getInstance().setListener(new a$1());
        HouseBuilder.getInstance().setHouse(HouseBuilder$c.LIVE, str, str2);
    }

    public static void a(String str, int i, String str2, String str3, V2TXLiveDef$V2TXLiveSocks5ProxyConfig v2TXLiveDef$V2TXLiveSocks5ProxyConfig) {
        CommonUtil.setSocks5Proxy(str, i, str2, str3, v2TXLiveDef$V2TXLiveSocks5ProxyConfig.supportHttps, v2TXLiveDef$V2TXLiveSocks5ProxyConfig.supportTcp, v2TXLiveDef$V2TXLiveSocks5ProxyConfig.supportUdp);
    }

    public static void a(boolean z, V2TXLiveDef$V2TXLiveAudioFrameObserverFormat v2TXLiveDef$V2TXLiveAudioFrameObserverFormat) {
        V2TXLivePremierJni.enableAudioCaptureObserver(z, v2TXLiveDef$V2TXLiveAudioFrameObserverFormat);
    }

    public static void a(boolean z) {
        V2TXLivePremierJni.enableVoiceEarMonitorObserver(z);
    }
}
