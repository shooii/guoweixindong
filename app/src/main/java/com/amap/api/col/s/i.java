package com.amap.api.col.s;

import com.amap.api.services.core.ServiceSettings;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i {
    public static final String[] a = {"com.amap.api.services", "com.amap.api.search.admic"};

    public static cc a(boolean z) {
        try {
            return new cc$a("sea", "9.4.0", "AMAP SDK Android Search 9.4.0").a(a).a(z).a("9.4.0").a();
        } catch (bq e) {
            j.a(e, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }

    public static String b() {
        return ServiceSettings.getInstance().getProtocol() == 1 ? "http://restsdk.amap.com/v4" : "https://restsdk.amap.com/v4";
    }

    public static String c() {
        return ServiceSettings.getInstance().getProtocol() == 1 ? "http://restsdk.amap.com/v5" : "https://restsdk.amap.com/v5";
    }

    public static String d() {
        return ServiceSettings.getInstance().getProtocol() == 1 ? "http://yuntuapi.amap.com" : "https://yuntuapi.amap.com";
    }

    public static String e() {
        return ServiceSettings.getInstance().getProtocol() == 1 ? "http://restsdk.amap.com/rest/me/cpoint" : "https://restsdk.amap.com/rest/me/cpoint";
    }

    public static String f() {
        return ServiceSettings.getInstance().getProtocol() == 1 ? "http://m5.amap.com/ws/mapapi/shortaddress/transform" : "https://m5.amap.com/ws/mapapi/shortaddress/transform";
    }

    public static String a() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v3";
        }
        return "https://restsdk.amap.com/v3";
    }
}
