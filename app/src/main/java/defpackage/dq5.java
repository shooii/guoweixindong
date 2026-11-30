package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.analytics.pro.g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dq5 {
    public static List g = new ArrayList();
    public static JSONArray h = null;
    public static AMapLocation i = null;
    public static boolean j = false;
    public SparseArray a = new SparseArray();
    public int b = -1;
    public long c = 0;
    public String[] d = {"ol", "cl", "gl", "ha", "bs", "ds"};
    public int e = -1;
    public long f = -1;

    public static String a(int i2) {
        if (i2 == 2011) {
            return "ContextIsNull";
        }
        if (i2 == 2031) {
            return "CreateApsReqException";
        }
        if (i2 == 2041) {
            return "ResponseResultIsNull";
        }
        if (i2 == 2081) {
            return "LocalLocException";
        }
        if (i2 == 2091) {
            return "InitException";
        }
        if (i2 == 2111) {
            return "ErrorCgiInfo";
        }
        if (i2 == 2121) {
            return "NotLocPermission";
        }
        if (i2 == 2141) {
            return "NoEnoughStatellites";
        }
        if (i2 == 2021) {
            return "OnlyMainWifi";
        }
        if (i2 == 2022) {
            return "OnlyOneWifiButNotMain";
        }
        if (i2 == 2061) {
            return "ServerRetypeError";
        }
        if (i2 == 2062) {
            return "ServerLocFail";
        }
        switch (i2) {
            case 2051:
                return "NeedLoginNetWork\t";
            case 2052:
                return "MaybeIntercepted";
            case 2053:
                return "DecryptResponseException";
            case 2054:
                return "ParserDataException";
            default:
                switch (i2) {
                    case 2101:
                        return "BindAPSServiceException";
                    case 2102:
                        return "AuthClientScodeFail";
                    case TXLiveConstants.PLAY_WARNING_RECONNECT /* 2103 */:
                        return "NotConfigAPSService";
                    default:
                        switch (i2) {
                            case 2131:
                                return "NoCgiOAndWifiInfo";
                            case 2132:
                                return "AirPlaneModeAndWifiOff";
                            case 2133:
                                return "NoCgiAndWifiOff";
                            default:
                                switch (i2) {
                                    case 2151:
                                        return "MaybeMockNetLoc";
                                    case 2152:
                                        return "MaybeMockGPSLoc";
                                    case 2153:
                                        return "UNSUPPORT_COARSE_LBSLOC";
                                    case 2154:
                                        return "UNSUPPORT_CONTINUE_LOC";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    public static void b(long j2, long j3) {
        try {
            if (j) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("gpsTime:");
            stringBuffer.append(gq5.j(j2, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",sysTime:");
            stringBuffer.append(gq5.j(j3, "yyyy-MM-dd HH:mm:ss.SSS"));
            stringBuffer.append(",");
            long jL = wp5.L();
            String strJ = 0 != jL ? gq5.j(jL, "yyyy-MM-dd HH:mm:ss.SSS") : "0";
            stringBuffer.append("serverTime:");
            stringBuffer.append(strJ);
            q("checkgpstime", stringBuffer.toString());
            if (0 != jL && Math.abs(j2 - jL) < 31536000000L) {
                stringBuffer.append(", correctError");
                q("checkgpstimeerror", stringBuffer.toString());
            }
            stringBuffer.delete(0, stringBuffer.length());
            j = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void c(Context context) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    List list = g;
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(g);
                        ml5.h(arrayList, context);
                        g.clear();
                    }
                    z(context);
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "destroy");
            }
        }
    }

    public static void e(Context context, int i2, int i3, long j2, long j3) {
        if (i2 == -1 || i3 == -1) {
            return;
        }
        try {
            k(context, "O012", i2, i3, j2, j3);
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "reportServiceAliveTime");
        }
    }

    public static void f(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    g(context, j2, z, "O015");
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "reportGPSLocUseTime");
            }
        }
    }

    public static void g(Context context, long j2, boolean z, String str) {
        l(context, str, !z ? "abroad" : "domestic", Long.valueOf(j2).intValue());
    }

    public static synchronized void h(Context context, AMapLocation aMapLocation) {
        int i2;
        try {
            if (gq5.q(aMapLocation)) {
                int locationType = aMapLocation.getLocationType();
                int i3 = 0;
                if (locationType == 1) {
                    i2 = i3;
                    i3 = 1;
                } else if (locationType == 2 || locationType == 4) {
                    i2 = 1;
                    i3 = 1;
                } else {
                    if (locationType == 11) {
                        i2 = 4;
                    } else if (locationType == 8) {
                        i3 = 3;
                        i2 = i3;
                    } else if (locationType != 9) {
                        i2 = 0;
                    } else {
                        i2 = 2;
                    }
                    i3 = 1;
                }
                if (i3 != 0) {
                    int iL = wp5.l();
                    if (iL != 0) {
                        if (i2 == 0 || i2 == 4) {
                            if (iL == 2) {
                                return;
                            }
                        } else if (iL == 1) {
                            return;
                        }
                    }
                    if (h == null) {
                        h = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lon", gq5.z(aMapLocation.getLongitude()));
                    jSONObject.put(g.C, gq5.z(aMapLocation.getLatitude()));
                    jSONObject.put(g.y, i2);
                    jSONObject.put("timestamp", gq5.g());
                    if (aMapLocation.getCoordType().equalsIgnoreCase("WGS84")) {
                        jSONObject.put("coordType", 1);
                    } else {
                        jSONObject.put("coordType", 2);
                    }
                    if (i2 == 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("accuracy", gq5.I(aMapLocation.getAccuracy()));
                        jSONObject2.put("altitude", gq5.I(aMapLocation.getAltitude()));
                        jSONObject2.put("bearing", gq5.I(aMapLocation.getBearing()));
                        jSONObject2.put("speed", gq5.I(aMapLocation.getSpeed()));
                        jSONObject.put("extension", jSONObject2);
                    }
                    JSONArray jSONArrayPut = h.put(jSONObject);
                    h = jSONArrayPut;
                    if (jSONArrayPut.length() >= wp5.i()) {
                        z(context);
                    }
                }
            }
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "recordOfflineLocLog");
        }
    }

    public static void i(Context context, AMapLocation aMapLocation, ro5 ro5Var) {
        int i2;
        if (aMapLocation == null) {
            return;
        }
        try {
            if (!"gps".equalsIgnoreCase(aMapLocation.getProvider()) && aMapLocation.getLocationType() != 1) {
                String str = t(aMapLocation) ? "abroad" : "domestic";
                String str2 = "net";
                if (aMapLocation.getErrorCode() != 0) {
                    int errorCode = aMapLocation.getErrorCode();
                    if (errorCode != 4 && errorCode != 5 && errorCode != 6 && errorCode != 11) {
                        str2 = "cache";
                    }
                    i2 = 0;
                } else {
                    int locationType = aMapLocation.getLocationType();
                    if (locationType != 5 && locationType != 6) {
                        str2 = "cache";
                    }
                    i2 = 1;
                }
                m(context, "O016", str2, str, i2, aMapLocation.getErrorCode(), ro5Var);
            }
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "reportBatting");
        }
    }

    public static void k(Context context, String str, int i2, int i3, long j2, long j3) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("param_int_first", i2);
                    jSONObject.put("param_int_second", i3);
                    jSONObject.put("param_long_first", j2);
                    jSONObject.put("param_long_second", j3);
                    n(context, str, jSONObject);
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static void l(Context context, String str, String str2, int i2) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("param_string_second", (Object) null);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    n(context, str, jSONObject);
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static void m(Context context, String str, String str2, String str3, int i2, int i3, ro5 ro5Var) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("param_string_first", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("param_string_second", str3);
                    }
                    if (i2 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_first", i2);
                    }
                    if (i3 != Integer.MAX_VALUE) {
                        jSONObject.put("param_int_second", i3);
                    }
                    if (ro5Var != null) {
                        if (!TextUtils.isEmpty(ro5Var.j())) {
                            jSONObject.put("dns", ro5Var.j());
                        }
                        if (!TextUtils.isEmpty(ro5Var.m())) {
                            jSONObject.put("domain", ro5Var.m());
                        }
                        if (!TextUtils.isEmpty(ro5Var.o())) {
                            jSONObject.put(g.y, ro5Var.o());
                        }
                        if (!TextUtils.isEmpty(ro5Var.q())) {
                            jSONObject.put("reason", ro5Var.q());
                        }
                        if (!TextUtils.isEmpty(ro5Var.g())) {
                            jSONObject.put("ip", ro5Var.g());
                        }
                        if (!TextUtils.isEmpty(ro5Var.d())) {
                            jSONObject.put("stack", ro5Var.d());
                        }
                        if (ro5Var.r() > 0) {
                            jSONObject.put("ctime", String.valueOf(ro5Var.r()));
                        }
                        if (ro5Var.a() > 0) {
                            jSONObject.put("ntime", String.valueOf(ro5Var.a()));
                        }
                    }
                    n(context, str, jSONObject);
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "applyStatisticsEx");
            }
        }
    }

    public static synchronized void n(Context context, String str, JSONObject jSONObject) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    ll5 ll5Var = new ll5(context, "loc", "6.4.9", str);
                    if (jSONObject != null) {
                        ll5Var.a(jSONObject.toString());
                    }
                    g.add(ll5Var);
                    if (g.size() >= 30) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(g);
                        ml5.h(arrayList, context);
                        g.clear();
                    }
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "applyStatistics");
            }
        }
    }

    public static void o(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        try {
            AMapLocation aMapLocationClone = i;
            if (aMapLocationClone != null) {
                if (gq5.q(aMapLocationClone) || !gq5.q(aMapLocation2)) {
                    return;
                }
                aMapLocation2 = aMapLocation2.clone();
                if (i.getLocationType() != 1 && i.getLocationType() != 9 && !"gps".equalsIgnoreCase(i.getProvider()) && i.getLocationType() != 7 && aMapLocation2.getLocationType() != 1 && aMapLocation2.getLocationType() != 9 && !"gps".equalsIgnoreCase(aMapLocation2.getProvider()) && aMapLocation2.getLocationType() != 7) {
                    long jAbs = Math.abs(aMapLocation2.getTime() - i.getTime()) / 1000;
                    if (jAbs <= 0) {
                        jAbs = 1;
                    }
                    if (jAbs <= 1800) {
                        float fC = gq5.c(i, aMapLocation2);
                        float f = fC / jAbs;
                        if (fC > 30000.0f && f > 1000.0f) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(i.getLatitude());
                            sb.append(",");
                            sb.append(i.getLongitude());
                            sb.append(",");
                            sb.append(i.getAccuracy());
                            sb.append(",");
                            sb.append(i.getLocationType());
                            sb.append(",");
                            if (aMapLocation.getTime() != 0) {
                                sb.append(gq5.j(i.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(i.getTime());
                            }
                            sb.append("#");
                            sb.append(aMapLocation2.getLatitude());
                            sb.append(",");
                            sb.append(aMapLocation2.getLongitude());
                            sb.append(",");
                            sb.append(aMapLocation2.getAccuracy());
                            sb.append(",");
                            sb.append(aMapLocation2.getLocationType());
                            sb.append(",");
                            if (aMapLocation2.getTime() != 0) {
                                sb.append(gq5.j(aMapLocation2.getTime(), "yyyyMMdd_HH:mm:ss:SS"));
                            } else {
                                sb.append(aMapLocation2.getTime());
                            }
                            q("bigshiftstatistics", sb.toString());
                            sb.delete(0, sb.length());
                        }
                    }
                }
            } else if (gq5.q(aMapLocation)) {
                aMapLocationClone = aMapLocation.clone();
                i = aMapLocationClone;
                if (gq5.q(aMapLocationClone)) {
                    return;
                } else {
                    return;
                }
            }
            i = aMapLocation2;
        } catch (Throwable unused) {
        }
    }

    public static void p(String str, int i2) {
        r(str, String.valueOf(i2), a(i2));
    }

    public static void q(String str, String str2) {
        try {
            ak5.m(xp5.q(), str2, str);
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "reportLog");
        }
    }

    public static void r(String str, String str2, String str3) {
        try {
            ak5.h(xp5.q(), "/mobile/binary", str3, str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void s(String str, Throwable th) {
        try {
            if (th instanceof sq5) {
                ak5.j(xp5.q(), str, (sq5) th);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean t(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation)) {
            return !xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude());
        }
        return "http://abroad.apilocate.amap.com/mobile/binary".equals(xp5.c);
    }

    public static void v(Context context, long j2, boolean z) {
        if (context != null) {
            try {
                if (wp5.e()) {
                    g(context, j2, z, "O024");
                }
            } catch (Throwable th) {
                xp5.h(th, "ReportUtil", "reportCoarseLocUseTime");
            }
        }
    }

    public static void z(Context context) {
        try {
            JSONArray jSONArray = h;
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            kl5.d(new jl5(context, xp5.q(), h.toString()), context);
            h = null;
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "writeOfflineLocLog");
        }
    }

    public final void d(Context context, int i2) {
        try {
            int i3 = this.b;
            if (i3 == i2) {
                return;
            }
            if (i3 != -1 && i3 != i2) {
                this.a.append(this.b, Long.valueOf((gq5.B() - this.c) + ((Long) this.a.get(this.b, 0L)).longValue()));
            }
            this.c = gq5.B() - eq5.b(context, "pref1", this.d[i2], 0L);
            this.b = i2;
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "setLocationType");
        }
    }

    public final void j(Context context, AMapLocationClientOption aMapLocationClientOption) {
        int i2;
        try {
            int i3 = dq5$a.a[aMapLocationClientOption.getLocationMode().ordinal()];
            if (i3 == 1) {
                i2 = 4;
            } else if (i3 != 2) {
                i2 = 3;
                if (i3 != 3) {
                    i2 = -1;
                }
            } else {
                i2 = 5;
            }
            int i4 = this.e;
            if (i4 == i2) {
                return;
            }
            if (i4 != -1 && i4 != i2) {
                this.a.append(this.e, Long.valueOf((gq5.B() - this.f) + ((Long) this.a.get(this.e, 0L)).longValue()));
            }
            this.f = gq5.B() - eq5.b(context, "pref1", this.d[i2], 0L);
            this.e = i2;
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "setLocationMode");
        }
    }

    public final void u(Context context) {
        try {
            long jB = gq5.B() - this.c;
            int i2 = this.b;
            if (i2 != -1) {
                this.a.append(this.b, Long.valueOf(jB + ((Long) this.a.get(i2, 0L)).longValue()));
            }
            long jB2 = gq5.B() - this.f;
            int i3 = this.e;
            if (i3 != -1) {
                this.a.append(this.e, Long.valueOf(jB2 + ((Long) this.a.get(i3, 0L)).longValue()));
            }
            SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(context, "pref1");
            for (int i4 = 0; i4 < this.d.length; i4++) {
                long jLongValue = ((Long) this.a.get(i4, 0L)).longValue();
                if (jLongValue > 0 && jLongValue > eq5.b(context, "pref1", this.d[i4], 0L)) {
                    eq5.i(sharedPreferences$EditorC, this.d[i4], jLongValue);
                }
            }
            eq5.f(sharedPreferences$EditorC);
        } catch (Throwable th) {
            xp5.h(th, "ReportUtil", "saveLocationTypeAndMode");
        }
    }

    public final int w(Context context) {
        try {
            long jB = eq5.b(context, "pref1", this.d[2], 0L);
            long jB2 = eq5.b(context, "pref1", this.d[0], 0L);
            long jB3 = eq5.b(context, "pref1", this.d[1], 0L);
            if (jB == 0 && jB2 == 0 && jB3 == 0) {
                return -1;
            }
            long j2 = jB2 - jB;
            long j3 = jB3 - jB;
            if (jB > j2) {
                return jB > j3 ? 2 : 1;
            }
            return j2 > j3 ? 0 : 1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final int x(Context context) {
        try {
            long jB = eq5.b(context, "pref1", this.d[3], 0L);
            long jB2 = eq5.b(context, "pref1", this.d[4], 0L);
            long jB3 = eq5.b(context, "pref1", this.d[5], 0L);
            if (jB == 0 && jB2 == 0 && jB3 == 0) {
                return -1;
            }
            if (jB > jB2) {
                return jB > jB3 ? 3 : 5;
            }
            return jB2 > jB3 ? 4 : 5;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void y(Context context) {
        try {
            SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(context, "pref1");
            int i2 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    eq5.f(sharedPreferences$EditorC);
                    return;
                } else {
                    eq5.i(sharedPreferences$EditorC, strArr[i2], 0L);
                    i2++;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
