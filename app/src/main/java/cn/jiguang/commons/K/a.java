package cn.jiguang.commons.K;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest$Builder;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.commons.C.a$g;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.k;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.L.u;
import cn.jiguang.commons.L.z;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.x.c;
import cn.jiguang.commons.x.d;
import cn.jiguang.commons.x.e;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.v84;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static final String g = n.c(new byte[]{88, 99, Command.INFO_PRODUCT_COLOR, 33, 91, 70, 122, 67, 18, 113, 127, 85, 75, 114, 108, 120});
    private static final String h = n.c(new byte[]{Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 8, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 72, 109, 123, 93, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 118, 122, 88, 68, 82, 67, 76, Command.COMMAND_AUTO_ANSWER});
    private static final String i;
    private static final String j;
    private static final String k;
    private static LinkedList l;
    private static final a$c m;
    private String a;
    private String c;
    private Context d;
    private long e;
    private long f;

    static {
        String strC = n.c(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 122, 109, Command.COMMAND_WORK_MODE, 116, 7, Command.INFO_ALL_EQ_SETTINGS, 125, 61, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 110, 97, 57});
        i = strC;
        String strC2 = n.c(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 71, 73, Command.COMMAND_BASS_ENGINE});
        j = strC2;
        k = strC;
        l = new LinkedList();
        m = new a$c(null);
        l.clear();
        l.add(strC);
        l.add(strC2);
    }

    private a() {
        this.a = g() + n.c(new byte[]{82, 120, Command.COMMAND_LE_AUDIO_BIS_SELECT, 117, 117, 85});
        this.c = g() + n.c(new byte[]{66, 125, Command.COMMAND_LE_AUDIO_BIS_SELECT, 100, 32, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT});
        this.e = 0L;
        this.f = JConstants.DAY;
    }

    private JSONObject a(String str, JSONObject jSONObject, boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        try {
            String strOptString = jSONObject.optString("uid");
            String upperCase = k.d(strOptString + k.d(p.e().j()).toUpperCase()).toUpperCase();
            if (TextUtils.isEmpty(upperCase)) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString((strOptString + ":" + upperCase).getBytes(), 10);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return null;
            }
            int i3 = 0;
            String strReplace = str;
            boolean z2 = false;
            while (i3 < l.size()) {
                if (z2) {
                    strReplace = (z2 || i3 != l.size() - 1) ? str : str.replace(i, j);
                } else {
                    strReplace = strReplace.replace(i, j);
                    z2 = true;
                }
                cn.jiguang.commons.w.a.a("JUaidManager", "url:" + strReplace + ", param json:" + jSONObject.toString());
                c cVar = new c(strReplace);
                cVar.a("Content-Type", "application/json");
                cVar.a("Accept", "application/json");
                cVar.a("X-Http-Platform", "android");
                cVar.a("X-Http-Appkey", jSONObject.optString("appkey"));
                cVar.a("Authorization", "Basic " + strEncodeToString);
                cVar.a("Charset", "UTF-8");
                cVar.a(c(jSONObject.toString()));
                d dVarE = e.e(cVar);
                int iD = dVarE.d();
                cn.jiguang.commons.w.a.a("JUaidManager", "responseCode:" + iD);
                String strA = dVarE.a();
                cn.jiguang.commons.w.a.a("JUaidManager", "response:" + strA);
                if (200 != iD) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = z ? 1016 : 1018;
                } else if (TextUtils.isEmpty(strA)) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = z ? 1019 : 1032;
                } else {
                    String strA2 = a(strA);
                    cn.jiguang.commons.w.a.a("JUaidManager", "request success,response body:" + strA2);
                    JSONObject jSONObject2 = new JSONObject(strA2);
                    if (2000 == jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE)) {
                        return jSONObject2;
                    }
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = z ? 1020 : 1033;
                }
                aVarF.m(Integer.valueOf(i2));
                i3++;
            }
        } catch (Throwable unused) {
            cn.jiguang.commons.A.a.f().m(Integer.valueOf(z ? 1036 : 1037));
        }
        return null;
    }

    public static a e() {
        return a$d.a();
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            String strD = p.e().d();
            if (TextUtils.isEmpty(strD)) {
                cn.jiguang.commons.w.a.f("JUaidManager", "appKey is null, no need req");
                cn.jiguang.commons.A.a.f().m(1013);
                return null;
            }
            long jL = p.e().l();
            if (0 == jL) {
                cn.jiguang.commons.w.a.f("JUaidManager", "uid is 0,no need req");
                cn.jiguang.commons.A.a.f().m(1014);
                return null;
            }
            jSONObject.put("appkey", strD);
            jSONObject.put("uid", jL);
            jSONObject.put("os_ver", cn.jiguang.commons.p005g.n.a().d(1014));
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            return jSONObject;
        } catch (Throwable unused) {
        }
    }

    private static String g() {
        return k;
    }

    private void h() {
        cn.jiguang.commons.A.a.f().m(1029);
    }

    private void i() {
        SharedPreferences sharedPreferences;
        if ((this.e <= 0 || this.f <= 0) && (sharedPreferences = this.d.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            this.e = sharedPreferences.getLong("uaid_last_time", 0L);
            this.f = sharedPreferences.getLong("uaid_internal_time", JConstants.DAY);
        }
    }

    private JSONObject j() {
        try {
            JSONObject jSONObjectF = f();
            if (jSONObjectF == null) {
                cn.jiguang.commons.A.a.f().m(1035);
                return null;
            }
            jSONObjectF.put("core_sdk_ver", p.e().g());
            cn.jiguang.commons.w.a.a("JUaidManager", "start to reqUrlInternal paramJson=" + jSONObjectF);
            return a(this.c, jSONObjectF, true);
        } catch (Throwable unused) {
            cn.jiguang.commons.A.a.f().m(1017);
            return null;
        }
    }

    public void c() {
        cn.jiguang.commons.A.a aVarF;
        Integer numValueOf;
        cn.jiguang.commons.A.a aVarF2;
        int iValueOf;
        try {
            if (this.f == JConstants.DAY) {
                cn.jiguang.commons.A.a.f().m(1056);
            } else {
                cn.jiguang.commons.A.a.f().m("stime" + this.f);
            }
            boolean zC = u.c("android.permission.CHANGE_NETWORK_STATE");
            cn.jiguang.commons.A.a.f().m(Integer.valueOf(zC ? 1045 : 1046));
            ConnectivityManager connectivityManagerD = d();
            if (connectivityManagerD == null) {
                cn.jiguang.commons.A.a.f().m(1003);
                cn.jiguang.commons.w.a.a("JUaidManager", "no connectivityManager hadChangePermission= " + zC);
                a(zC);
                return;
            }
            Network activeNetwork = connectivityManagerD.getActiveNetwork();
            if (activeNetwork == null) {
                aVarF2 = cn.jiguang.commons.A.a.f();
                iValueOf = 1004;
            } else {
                NetworkCapabilities networkCapabilities = connectivityManagerD.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    boolean z = false;
                    boolean zHasTransport = networkCapabilities.hasTransport(0);
                    try {
                        boolean zHasTransport2 = networkCapabilities.hasTransport(1);
                        StringBuilder sb = new StringBuilder("n");
                        if (zHasTransport2) {
                            sb.append(1);
                            cn.jiguang.commons.A.a.f().m(1043);
                        }
                        if (zHasTransport) {
                            sb.append(0);
                            cn.jiguang.commons.A.a.f().m(1042);
                        }
                        if (networkCapabilities.hasTransport(3)) {
                            sb.append(3);
                        }
                        if (networkCapabilities.hasTransport(2)) {
                            sb.append(2);
                        }
                        if (networkCapabilities.hasTransport(4)) {
                            sb.append(4);
                        }
                        if (networkCapabilities.hasTransport(5)) {
                            sb.append(5);
                        }
                        if (networkCapabilities.hasTransport(6)) {
                            sb.append(6);
                        }
                        cn.jiguang.commons.A.a.f().m(sb.toString());
                    } catch (Throwable unused) {
                        cn.jiguang.commons.A.a.f().m(1044);
                    }
                    boolean zHasCapability = networkCapabilities.hasCapability(12);
                    boolean zHasCapability2 = networkCapabilities.hasCapability(16);
                    if (!zHasCapability) {
                        aVarF = cn.jiguang.commons.A.a.f();
                        numValueOf = Integer.valueOf(AMapException.CODE_AMAP_INVALID_USER_IP);
                    } else {
                        if (zHasCapability2) {
                            cn.jiguang.commons.A.a.f().m(1048);
                            cn.jiguang.commons.w.a.a("JUaidManager", "new network, hadChangePermission= " + zC + " hasTransportCell=" + zHasTransport);
                            if (zC && !zHasTransport) {
                                z = true;
                            }
                            a(z);
                            return;
                        }
                        aVarF = cn.jiguang.commons.A.a.f();
                        numValueOf = Integer.valueOf(AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
                    }
                    aVarF.m(numValueOf);
                    a(connectivityManagerD, zC);
                    return;
                }
                aVarF2 = cn.jiguang.commons.A.a.f();
                iValueOf = Integer.valueOf(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
            }
            aVarF2.m(iValueOf);
            a(connectivityManagerD, zC);
        } catch (Throwable unused2) {
            cn.jiguang.commons.A.a.f().m(1044);
        }
    }

    public ConnectivityManager d() {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        Context contextA = h.a();
        if (contextA == null) {
            aVarF = cn.jiguang.commons.A.a.f();
            i2 = 1001;
        } else {
            if (u.a("android.permission.ACCESS_NETWORK_STATE")) {
                return (ConnectivityManager) contextA.getSystemService("connectivity");
            }
            aVarF = cn.jiguang.commons.A.a.f();
            i2 = 1002;
        }
        aVarF.m(Integer.valueOf(i2));
        return null;
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    private String c(String str) {
        try {
            return Base64.encodeToString(z.a(str.getBytes("UTF-8"), h, g, true), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public void c(Context context) {
        if (context == null) {
            cn.jiguang.commons.w.a.f("JUaidManager", "updateImmediately failed: context is null");
            return;
        }
        boolean zA = cn.jiguang.commons.y.a.a("JUaidManager", this.e, this.f);
        cn.jiguang.commons.w.a.a("JUaidManager", "updateImmediately: businessCondition=" + zA);
        if (!zA) {
            cn.jiguang.commons.w.a.a("JUaidManager", "Reset request time and continue update");
            a(0L, this.f);
        }
        a(context);
    }

    private void c(String str, String str2, JSONObject jSONObject, String str3, String str4) {
        try {
            ConnectivityManager connectivityManagerD = d();
            if (connectivityManagerD == null) {
                cn.jiguang.commons.w.a.a("JUaidManager", "No connectivity manager available");
                a(str, str2, jSONObject, str3, str4);
                return;
            }
            NetworkRequest$Builder networkRequest$Builder = new NetworkRequest$Builder();
            networkRequest$Builder.addCapability(12);
            networkRequest$Builder.addTransportType(0);
            try {
                connectivityManagerD.requestNetwork(networkRequest$Builder.build(), new a$b(this, str, str2, jSONObject, str3, str4, connectivityManagerD), 15000);
            } catch (Throwable unused) {
                this = this;
                this.h();
            }
        } catch (Throwable unused2) {
        }
    }

    private d a(Network network, String str, String str2, JSONObject jSONObject, String str3) {
        c cVar = new c(str2);
        cVar.c(str);
        if (network != null) {
            cVar.a(network);
        }
        str.getClass();
        switch (str) {
            case "GET":
                return e.a(cVar);
            case "PUT":
            case "POST":
                a(cVar, jSONObject);
                cVar.a(str3);
                return e.a(cVar);
            default:
                cn.jiguang.commons.A.a.f().m(1038);
                return null;
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(z.a(Base64.decode(str, 2), h, g, false));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static /* synthetic */ a$c a() {
        return m;
    }

    private JSONObject a(Map map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map$Entry map$Entry : map.entrySet()) {
                String str = (String) map$Entry.getKey();
                String str2 = (String) map$Entry.getValue();
                if (TextUtils.isEmpty(str)) {
                    str = TextUtils.isEmpty(str2) ? "空key" : str2;
                }
                jSONObject.put(str, str2);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private void a(long j2) {
        a(System.currentTimeMillis(), j2);
    }

    private void a(long j2, long j3) {
        this.e = j2;
        if (j3 <= 0) {
            j3 = JConstants.DAY;
        }
        SharedPreferences sharedPreferences = this.d.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("uaid_last_time", this.e).putLong("uaid_internal_time", j3).apply();
        }
        this.f = j3;
        cn.jiguang.commons.w.a.a("JUaidManager", "save reqTime requestTime=" + this.e + " next_time=" + this.f);
    }

    public void a(Context context) {
        if (this.d == null) {
            this.d = context;
        }
        i();
        cn.jiguang.commons.w.a.a("JUaidManager", "getUaidAsyn");
        cn.jiguang.commons.A.a.f().m(Integer.valueOf(v84.MAX_BIND_PARAMETER_CNT));
        if (!cn.jiguang.commons.p004f.k.a().a(AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL)) {
            cn.jiguang.commons.A.a.f().m(1026);
            return;
        }
        cn.jiguang.commons.A.a.f().m(1025);
        if (!cn.jiguang.commons.y.a.a("JUaidManager", this.e, this.f)) {
            cn.jiguang.commons.A.a.f().m(1012);
        } else {
            if (cn.jiguang.commons.y.a.a("JUaidManager", this.e, this.f, new a$a(this))) {
                return;
            }
            cn.jiguang.commons.C.a.c().a(m, a$g.DEVICE_INFO);
        }
    }

    private void a(ConnectivityManager connectivityManager, boolean z) {
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                cn.jiguang.commons.A.a.f().m(Integer.valueOf(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH));
                cn.jiguang.commons.w.a.a("JUaidManager", "old network no activeNetworkInfo, hadChangePermission= " + z);
                a(z);
                return;
            }
            int type = activeNetworkInfo.getType();
            boolean zA = a(type);
            boolean z2 = false;
            boolean z3 = 1 == type;
            if (zA) {
                try {
                    cn.jiguang.commons.A.a.f().m(1040);
                } catch (Throwable unused) {
                    cn.jiguang.commons.A.a.f().m(1044);
                }
            }
            if (z3) {
                cn.jiguang.commons.A.a.f().m(1041);
            }
            cn.jiguang.commons.A.a.f().m("o" + type);
            if (!activeNetworkInfo.isConnected()) {
                cn.jiguang.commons.A.a.f().m(1010);
                return;
            }
            cn.jiguang.commons.A.a.f().m(1048);
            cn.jiguang.commons.w.a.a("JUaidManager", "old network no activeNetworkInfo, hadChangePermission= " + z + " mobileNetworkType=" + zA);
            if (z && !zA) {
                z2 = true;
            }
            a(z2);
        } catch (Throwable unused2) {
            cn.jiguang.commons.A.a.f().m(1044);
        }
    }

    private void a(Network network, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        d dVarA = a(network, str, str2, jSONObject, str3);
        cn.jiguang.commons.w.a.a("JUaidManager", "performRequest httpResponse=" + dVarA);
        a(dVarA, str4);
    }

    public static /* synthetic */ void a(a aVar) {
        aVar.h();
    }

    public static /* synthetic */ void a(a aVar, Network network, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        aVar.a(network, str, str2, jSONObject, str3, str4);
    }

    public static /* synthetic */ void a(a aVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        aVar.a(str, str2, jSONObject, str3, str4);
    }

    private void a(c cVar, JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                cVar.a(next, jSONObject.getString(next));
            }
        } catch (Throwable unused) {
        }
    }

    private void a(d dVar, String str) {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        try {
            if (dVar != null) {
                int iD = dVar.d();
                String strA = dVar.a();
                cn.jiguang.commons.w.a.a("JUaidManager", "token code:" + iD);
                cn.jiguang.commons.w.a.a("JUaidManager", "tokenResponse:" + strA);
                if (200 != iD) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 1030;
                } else if (TextUtils.isEmpty(strA)) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 1031;
                } else {
                    JSONObject jSONObjectF = f();
                    if (jSONObjectF == null) {
                        aVarF = cn.jiguang.commons.A.a.f();
                        i2 = 1015;
                    } else {
                        jSONObjectF.put("channelId", str);
                        jSONObjectF.put("core_sdk_ver", p.e().g());
                        jSONObjectF.put("respBody", strA);
                        jSONObjectF.put("respHeader", a(dVar.e()));
                        cn.jiguang.commons.w.a.a("JUaidManager", "start to reportToken paramJson=" + jSONObjectF);
                        JSONObject jSONObjectA = a(this.a, jSONObjectF, false);
                        cn.jiguang.commons.w.a.a("JUaidManager", "reportToken response=" + jSONObjectA);
                        if (jSONObjectA == null) {
                            aVarF = cn.jiguang.commons.A.a.f();
                            i2 = 1032;
                        } else if (jSONObjectA.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                            cn.jiguang.commons.w.a.a("JUaidManager", "reportToken success");
                            aVarF = cn.jiguang.commons.A.a.f();
                            i2 = 1000;
                        } else {
                            cn.jiguang.commons.w.a.a("JUaidManager", "reportToken fail");
                            aVarF = cn.jiguang.commons.A.a.f();
                            i2 = 1033;
                        }
                    }
                }
            } else {
                aVarF = cn.jiguang.commons.A.a.f();
                i2 = 1028;
            }
            aVarF.m(i2);
        } catch (Throwable unused) {
            cn.jiguang.commons.A.a.f().m(1034);
        }
    }

    private void a(String str, String str2, JSONObject jSONObject, String str3, String str4) {
        a((Network) null, str, str2, jSONObject, str3, str4);
    }

    private void a(JSONObject jSONObject, boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        cn.jiguang.commons.A.a aVarF2;
        int i3;
        try {
            boolean zA = l.a().a(1037);
            int i4 = 0;
            boolean z2 = zA && z;
            cn.jiguang.commons.w.a.a("JUaidManager", "first enable=" + z + " server enable=" + zA + " final enable=" + z2);
            StringBuilder sb = new StringBuilder("startReqTokenFromOperator startReqTokenFromOperator= ");
            sb.append(jSONObject);
            cn.jiguang.commons.w.a.a("JUaidManager", sb.toString());
            if (jSONObject == null) {
                aVarF2 = cn.jiguang.commons.A.a.f();
                i3 = 1023;
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray != null) {
                    while (i4 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                        String strOptString = jSONObject2.optString("channelId");
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("headers");
                        String strOptString2 = jSONObject2.optString("method");
                        String strOptString3 = jSONObject2.optString("requestBody");
                        String strOptString4 = jSONObject2.optString("url");
                        String upperCase = strOptString2.toUpperCase();
                        cn.jiguang.commons.A.a.f().m(1055);
                        a aVar = this;
                        if (z2) {
                            aVar.c(upperCase, strOptString4, jSONObjectOptJSONObject, strOptString3, strOptString);
                            aVarF = cn.jiguang.commons.A.a.f();
                            i2 = 1051;
                        } else {
                            aVar.a(upperCase, strOptString4, jSONObjectOptJSONObject, strOptString3, strOptString);
                            aVarF = cn.jiguang.commons.A.a.f();
                            i2 = 1052;
                        }
                        aVarF.m(i2);
                        i4++;
                        this = aVar;
                    }
                    return;
                }
                aVarF2 = cn.jiguang.commons.A.a.f();
                i3 = 1027;
            }
            aVarF2.m(i3);
        } catch (Throwable unused) {
            cn.jiguang.commons.A.a.f().m(1029);
        }
    }

    private void a(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        try {
            JSONObject jSONObjectJ = j();
            if (jSONObjectJ == null) {
                aVarF = cn.jiguang.commons.A.a.f();
                i2 = 1022;
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObjectJ.optJSONObject(JThirdPlatFormInterface.KEY_DATA);
                if (jSONObjectOptJSONObject != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("token_switch");
                    long jOptLong = jSONObjectOptJSONObject.optLong("next_time") * 1000;
                    cn.jiguang.commons.w.a.a("JUaidManager", "mSwitch=" + zOptBoolean + " internalTime=" + jOptLong);
                    a(jOptLong);
                    cn.jiguang.commons.y.a.c("JUaidManager");
                    if (zOptBoolean) {
                        cn.jiguang.commons.A.a.f().m(1053);
                        a(jSONObjectOptJSONObject, z);
                        return;
                    } else {
                        aVarF = cn.jiguang.commons.A.a.f();
                        i2 = 1021;
                    }
                } else {
                    a(this.f);
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 1023;
                }
            }
            aVarF.m(i2);
        } catch (Throwable th) {
            cn.jiguang.commons.A.a.f().m(Integer.valueOf(DataUtil.SIZE_1K));
            cn.jiguang.commons.w.a.f("JUaidManager", "startReq throwable:" + th);
        }
    }

    private boolean a(int i2) {
        return i2 == 0 || i2 == 4 || i2 == 5 || i2 == 2 || i2 == 6 || i2 == 3;
    }
}
