package com.amap.api.maps2d;

import android.content.Context;
import android.os.RemoteException;
import com.amap.api.mapcore2d.ar;
import com.amap.api.mapcore2d.cs;
import com.amap.api.mapcore2d.cw;
import com.amap.api.mapcore2d.q;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MapsInitializer {
    public static final int HTTP = 1;
    public static final int HTTPS = 2;
    private static boolean a = true;
    private static boolean b = false;
    private static int c = 1;
    public static String sdcardDir = "";

    public static boolean getNetworkEnable() {
        return a;
    }

    public static int getProtocol() {
        return c;
    }

    public static boolean getUpdateDataActiveEnable() {
        return b;
    }

    public static String getVersion() {
        return "6.0.0";
    }

    public static void initialize(Context context) throws RemoteException {
        if (context != null) {
            ar.a = context.getApplicationContext();
        }
    }

    public static void loadWorldGridMap(boolean z) {
        q.i = !z ? 1 : 0;
    }

    public static void replaceURL(String str, String str2) {
        if (str == null || str.equals("")) {
            return;
        }
        q.h = str;
        q.g = str2 + "DIY";
        if (str.contains("openstreetmap")) {
            q.c = 19;
        }
    }

    public static void setApiKey(String str) {
        cs.a(str);
    }

    public static void setNetworkEnable(boolean z) {
        a = z;
    }

    public static void setProtocol(int i) {
        c = i;
        cw.a().a(c == 2);
    }

    public static void setUpdateDataActiveEnable(boolean z) {
        b = z;
    }
}
