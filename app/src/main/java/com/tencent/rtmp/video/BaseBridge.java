package com.tencent.rtmp.video;

import android.content.Context;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseBridge {
    public static final String SCREEN_CAPTURE_SDK_VERSION = "0.0.0.0";
    public static BaseBridge$BaseBridgeCallback mBaseBridgeCallback;

    public static Context getAppContext() {
        BaseBridge$BaseBridgeCallback baseBridge$BaseBridgeCallback = mBaseBridgeCallback;
        if (baseBridge$BaseBridgeCallback != null) {
            return baseBridge$BaseBridgeCallback.getAppContext();
        }
        return null;
    }

    public static int getSystemOSVersion() {
        BaseBridge$BaseBridgeCallback baseBridge$BaseBridgeCallback = mBaseBridgeCallback;
        return baseBridge$BaseBridgeCallback != null ? baseBridge$BaseBridgeCallback.getSystemOSVersion() : Build$VERSION.SDK_INT;
    }

    public static void printLog(String str, String str2) {
        BaseBridge$BaseBridgeCallback baseBridge$BaseBridgeCallback = mBaseBridgeCallback;
        if (baseBridge$BaseBridgeCallback != null) {
            baseBridge$BaseBridgeCallback.printLog(str, str2);
        }
    }

    public static void setBaseBridgeCallback(BaseBridge$BaseBridgeCallback baseBridge$BaseBridgeCallback) {
        mBaseBridgeCallback = baseBridge$BaseBridgeCallback;
    }
}
