package com.tencent.live2;

import android.content.Context;
import com.tencent.live2.impl.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class V2TXLivePremier {
    public static int callExperimentalAPI(String str) {
        return a.c(str);
    }

    public static void enableAudioCaptureObserver(boolean z, V2TXLiveDef$V2TXLiveAudioFrameObserverFormat v2TXLiveDef$V2TXLiveAudioFrameObserverFormat) {
        a.a(z, v2TXLiveDef$V2TXLiveAudioFrameObserverFormat);
    }

    public static void enableAudioPlayoutObserver(boolean z, V2TXLiveDef$V2TXLiveAudioFrameObserverFormat v2TXLiveDef$V2TXLiveAudioFrameObserverFormat) {
        a.b(z, v2TXLiveDef$V2TXLiveAudioFrameObserverFormat);
    }

    public static void enableVoiceEarMonitorObserver(boolean z) {
        a.a(z);
    }

    public static String getSDKVersionStr() {
        return a.a();
    }

    public static void setEnvironment(String str) {
        a.a(str);
    }

    public static void setLicence(Context context, String str, String str2) {
        a.a(context, str, str2);
    }

    public static void setLogConfig(V2TXLiveDef$V2TXLiveLogConfig v2TXLiveDef$V2TXLiveLogConfig) {
        a.a(v2TXLiveDef$V2TXLiveLogConfig);
    }

    public static void setObserver(V2TXLivePremier$V2TXLivePremierObserver v2TXLivePremier$V2TXLivePremierObserver) {
        a.a(v2TXLivePremier$V2TXLivePremierObserver);
    }

    public static void setSocks5Proxy(String str, int i, String str2, String str3, V2TXLiveDef$V2TXLiveSocks5ProxyConfig v2TXLiveDef$V2TXLiveSocks5ProxyConfig) {
        a.a(str, i, str2, str3, v2TXLiveDef$V2TXLiveSocks5ProxyConfig);
    }

    public static void setUserId(String str) {
        a.b(str);
    }
}
