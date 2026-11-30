package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.os.Build$VERSION;
import android.provider.Settings$Secure;
import com.iflytek.sparkchain.core.Auth;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DeviceIdUtil {
    public static String fa() {
        return "";
    }

    public static String fb() {
        try {
            return Settings$Secure.getString(getContext().getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String fc() {
        return "";
    }

    public static String fd() {
        return "";
    }

    public static String fe() {
        return "";
    }

    public static boolean ff() {
        return false;
    }

    public static String fg() {
        return "";
    }

    public static String fh() {
        return "";
    }

    public static Context getContext() {
        return Auth.c().a();
    }

    public static int getSDKVersion() {
        return Build$VERSION.SDK_INT;
    }
}
