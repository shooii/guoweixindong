package com.amap.api.location;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class UmidtokenInfo {
    private static AMapLocationClient d;
    static Handler a = new Handler();
    static String b = null;
    private static long e = 30000;
    static boolean c = true;

    public static /* synthetic */ AMapLocationClient a() {
        return d;
    }

    public static String getUmidtoken() {
        return b;
    }

    public static void setLocAble(boolean z) {
        c = z;
    }

    public static synchronized void setUmidtoken(Context context, String str) {
        try {
            b = str;
            wq5.q(str);
            if (d == null && c) {
                UmidtokenInfo$a umidtokenInfo$a = new UmidtokenInfo$a();
                d = new AMapLocationClient(context);
                AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                aMapLocationClientOption.setOnceLocation(true);
                aMapLocationClientOption.setNeedAddress(false);
                d.setLocationOption(aMapLocationClientOption);
                d.setLocationListener(umidtokenInfo$a);
                d.startLocation();
                a.postDelayed(new UmidtokenInfo$1(), 30000L);
            }
        } catch (Throwable th) {
            xp5.h(th, "UmidListener", "setUmidtoken");
        }
    }
}
