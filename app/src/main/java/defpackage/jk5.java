package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jk5 {
    public al5 a;

    public jk5(Context context) {
        this.a = null;
        try {
            yq5.b().c(context);
        } catch (Throwable unused) {
        }
        this.a = al5.b();
    }

    public static Map e(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap map = new HashMap(16);
        map.put("key", tq5.j(context));
        if (!TextUtils.isEmpty(str)) {
            map.put("keywords", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("types", str2);
        }
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            map.put("location", str6 + "," + str5);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("city", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put("offset", str4);
        }
        if (!TextUtils.isEmpty(str7)) {
            map.put("radius", str7);
        }
        return map;
    }

    public final String a(Context context, String str, String str2) {
        Map mapE = e(context, str2, null, null, null, null, null, null);
        mapE.put("extensions", "all");
        mapE.put("subdistrict", "0");
        return d(context, str, mapE);
    }

    public final String b(Context context, String str, String str2, String str3, String str4, String str5) {
        Map mapE = e(context, str2, str3, str4, str5, null, null, null);
        mapE.put("children", SdkVersion.MINI_VERSION);
        mapE.put("page", SdkVersion.MINI_VERSION);
        mapE.put("extensions", "base");
        return d(context, str, mapE);
    }

    public final String c(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Map mapE = e(context, str2, str3, null, str4, str5, str6, str7);
        mapE.put("children", SdkVersion.MINI_VERSION);
        mapE.put("page", SdkVersion.MINI_VERSION);
        mapE.put("extensions", "base");
        return d(context, str, mapE);
    }

    public final String d(Context context, String str, Map map) {
        try {
            HashMap map2 = new HashMap(16);
            qp5 qp5Var = new qp5();
            map2.clear();
            map2.put("Content-Type", "application/x-www-form-urlencoded");
            map2.put("Connection", "Keep-Alive");
            map2.put("User-Agent", "AMAP_Location_SDK_Android 6.4.9");
            String strA = vq5.a();
            String strC = vq5.c(context, strA, fr5.p(map));
            map.put("ts", strA);
            map.put("scode", strC);
            qp5Var.M(map);
            qp5Var.J(map2);
            qp5Var.L(str);
            qp5Var.h(dr5.a(context));
            qp5Var.c(xp5.j);
            qp5Var.l(xp5.j);
            try {
                return new String(al5.c(qp5Var).a, "utf-8");
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
