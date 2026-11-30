package cn.jiguang.p;

import android.content.Context;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.av.i;
import cn.jiguang.av.k;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import cn.jiguang.h.c$a;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static String a = "";
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String strB = k.b(new byte[]{72, 109, 124, 102, 98, 10, 15, Command.COMMAND_BASS_ENGINE, 106, 124, 100, 67, 69, 107, Command.COMMAND_IN_EAR_DETECT, 124, 97, 69, 83, 113, Command.COMMAND_IN_EAR_DETECT, 117, 127, Command.INFO_BASS_ENGINE_VALUE, 86, Command.COMMAND_AUTO_ANSWER, Command.COMMAND_DEVICE_INFO, 119, 97, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 110, 105, 125, 116, Command.INFO_BASS_ENGINE_VALUE, 83, 109, 105, 98, 100, 67});
        b = strB;
        String strB2 = k.b(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 123, 98, 99, 98, 85, 82, Command.COMMAND_VOICE_RECOGNITION, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 2, 15, 120, 120, 102, 112, 71, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 114, 109, 57, 98, 68, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, 125, 101});
        c = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(strB);
        d.add(strB2);
    }

    public static cn.jiguang.n.a a(Context context, JSONObject jSONObject) {
        String str;
        String str2;
        String str3 = "disable";
        String str4 = "JWakeConfigHelper";
        cn.jiguang.n.a aVar = new cn.jiguang.n.a();
        if (jSONObject != null) {
            try {
                int iOptInt = jSONObject.optInt("app_wakeup_stat", -1);
                if (iOptInt >= 0) {
                    int iOptInt2 = jSONObject.optInt("app_wakeup_threshold", -1) * 1000;
                    if (iOptInt2 > 0) {
                        aVar.g = iOptInt2;
                    }
                    int iOptInt3 = jSONObject.optInt("app_get_threshold", -1) * 1000;
                    if (iOptInt3 > 0) {
                        aVar.l = iOptInt3;
                    }
                    int iOptInt4 = jSONObject.optInt("app_report_threshold", -1) * 1000;
                    if (iOptInt4 > 0) {
                        long j = iOptInt4;
                        aVar.m = j;
                        cn.jiguang.h.b.b(context, "JWakeReport", j);
                    }
                    int iOptInt5 = jSONObject.optInt("app_account_wakeup_threshold", -1) * 1000;
                    if (iOptInt5 > 0) {
                        aVar.q = iOptInt5;
                    }
                    int iOptInt6 = jSONObject.optInt("app_activity_wakeup_threshold", -1) * 1000;
                    if (iOptInt6 > 0) {
                        aVar.s = iOptInt6;
                    }
                    int iOptInt7 = jSONObject.optInt("app_dactivity_wakeup_threshold", -1) * 1000;
                    if (iOptInt7 > 0) {
                        aVar.r = iOptInt7;
                    }
                    int iOptInt8 = jSONObject.optInt("app_service_wakeup_threshold", -1) * 1000;
                    if (iOptInt8 > 0) {
                        aVar.t = iOptInt8;
                    }
                    int iOptInt9 = jSONObject.optInt("app_provider_wakeup_threshold", -1) * 1000;
                    if (iOptInt9 > 0) {
                        aVar.u = iOptInt9;
                    }
                    int iOptInt10 = jSONObject.optInt("app_instrument_wakeup_threshold", -1) * 1000;
                    if (iOptInt10 > 0) {
                        aVar.v = iOptInt10;
                    }
                    if (iOptInt == 0 || iOptInt == 1) {
                        aVar.c = true;
                    } else if (iOptInt == 2) {
                        aVar.c = false;
                    } else {
                        cn.jiguang.w.f.i("JWakeConfigHelper", "parseWakeConfigJson error: " + jSONObject.optString("errmsg"));
                    }
                    int iOptInt11 = jSONObject.optInt("app_wakeup_disable", -1);
                    if (iOptInt11 == 0) {
                        aVar.d = true;
                    } else if (iOptInt11 == 1) {
                        aVar.d = false;
                    } else if (iOptInt11 == 2) {
                        aVar.d = true;
                    }
                    aVar.e = jSONObject.optInt("app_ignore_local", 0) == 1;
                    aVar.j = jSONObject.optInt("app_wakeup_api_type", 0);
                    aVar.f = jSONObject.optInt("app_wakeup_count", 5);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("app_wakeup_time");
                    if (jSONArrayOptJSONArray != null) {
                        if (jSONArrayOptJSONArray.length() > 0) {
                            aVar.i = false;
                            aVar.h = false;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String str5 = "";
                        int i = 0;
                        long j2 = 0;
                        while (i < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            long j3 = jCurrentTimeMillis;
                            long jA = a(jSONObjectOptJSONObject.optLong("start"));
                            long jA2 = a(jSONObjectOptJSONObject.optLong("end"));
                            if (jA != 0 && jA2 != 0 && jA >= j2 && j3 >= jA && j3 < jA2) {
                                aVar.i = false;
                                int iOptInt12 = jSONObjectOptJSONObject.optInt("max_count");
                                String str6 = jA + "" + jA2;
                                int i2 = cn.jiguang.h.b.i(context, str6);
                                if (iOptInt12 == 0 || i2 < iOptInt12) {
                                    aVar.h = true;
                                } else {
                                    aVar.h = false;
                                }
                                str5 = str6;
                                int iOptInt13 = jSONObjectOptJSONObject.optInt("interval", -1) * 1000;
                                if (iOptInt13 > 0) {
                                    str2 = str4;
                                    try {
                                        aVar.g = iOptInt13;
                                    } catch (JSONException e) {
                                        e = e;
                                        str4 = str2;
                                        cn.jiguang.w.f.i(str4, "parseWakeConfig exception:" + e.toString());
                                        return aVar;
                                    }
                                } else {
                                    str2 = str4;
                                }
                                str4 = str2;
                                cn.jiguang.w.f.c(str4, "wakeTimeEnable:" + aVar.h + ",at starttime:" + jSONObjectOptJSONObject.optLong("start") + "and endtime:" + jSONObjectOptJSONObject.optLong("end") + ",wakeInterval=" + iOptInt13);
                                cn.jiguang.w.f.c(str4, "wakeTimeEnable:" + aVar.h + ",current wakeCount:" + i2 + "and Max wake count:" + iOptInt12);
                                j2 = jA;
                            }
                            i++;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            jCurrentTimeMillis = j3;
                            str3 = str3;
                        }
                        str = str3;
                        if (!v.a(str5)) {
                            cn.jiguang.h.b.h(context, str5);
                        }
                    } else {
                        str = "disable";
                    }
                    aVar.y = jSONObject.optInt("app_unsupported_wakeup_type", 0);
                    cn.jiguang.w.f.c(str4, "wakeTimeEnable:" + aVar.h + ", app unsupported_wakeup_type: " + aVar.y);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("app_wakeup_list");
                    if (jSONArrayOptJSONArray2 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        TreeMap treeMap = new TreeMap(new b$1());
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                            cn.jiguang.n.d dVar = new cn.jiguang.n.d();
                            dVar.b = jSONObjectOptJSONObject2.optString("pkg_name");
                            dVar.a = jSONObjectOptJSONObject2.optInt("be_waked_type");
                            dVar.c = jSONObjectOptJSONObject2.optInt("priority", 10);
                            dVar.i = jSONObjectOptJSONObject2.optInt("delay_time");
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("extra_cfg");
                            if (jSONObjectOptJSONObject3 != null) {
                                dVar.e = jSONObjectOptJSONObject3.optString("authen_type");
                                String strOptString = jSONObjectOptJSONObject3.optString("activity_uri");
                                dVar.d = jSONObjectOptJSONObject3.optBoolean("force_wake", false);
                                if (!v.a(strOptString)) {
                                    dVar.f = strOptString;
                                }
                                String strOptString2 = jSONObjectOptJSONObject3.optString("service_name");
                                if (!v.a(strOptString2)) {
                                    dVar.j = strOptString2;
                                }
                                String strOptString3 = jSONObjectOptJSONObject3.optString("provider_auth");
                                if (!v.a(strOptString3)) {
                                    dVar.k = strOptString3;
                                }
                                String strOptString4 = jSONObjectOptJSONObject3.optString("instrument_name");
                                if (!v.a(strOptString4)) {
                                    dVar.l = strOptString4;
                                }
                                String strOptString5 = jSONObjectOptJSONObject3.optString("check_alive_provider");
                                if (!v.a(strOptString5)) {
                                    dVar.g = strOptString5;
                                }
                                String strOptString6 = jSONObjectOptJSONObject3.optString("u_extra");
                                if (!v.a(strOptString6)) {
                                    dVar.h = strOptString6;
                                }
                            }
                            ArrayList arrayList = (ArrayList) treeMap.get(Integer.valueOf(dVar.c));
                            if (arrayList == null) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(dVar);
                                treeMap.put(Integer.valueOf(dVar.c), arrayList2);
                            } else {
                                arrayList.add(dVar);
                            }
                        }
                        Iterator it = treeMap.keySet().iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList3 = (ArrayList) treeMap.get((Integer) it.next());
                            Collections.shuffle(arrayList3);
                            int size = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList3.get(i4);
                                i4++;
                                cn.jiguang.n.d dVar2 = (cn.jiguang.n.d) obj;
                                linkedHashMap.put(dVar2.b, dVar2);
                            }
                        }
                        aVar.k = linkedHashMap;
                    }
                    String str7 = str;
                    aVar.a = !str7.equals(jSONObject.optString("app_wakeup_config", "enable"));
                    aVar.b = !str7.equals(jSONObject.optString("app_wakeuped_config", "enable"));
                    String strOptString7 = jSONObject.optString("app_package_config", str7);
                    aVar.n = strOptString7.isEmpty() ? str7 : strOptString7;
                    aVar.o = a(jSONObject, "app_package_list");
                    aVar.p = a(jSONObject, "app_blacklist");
                    aVar.w = jSONObject.optInt("app_wakeup_report_enable", 0) == 1;
                    aVar.x = jSONObject.optInt("app_bewakeup_report_enable", 0) == 1;
                    aVar.z = a(jSONObject, "app_blacklist_third_package");
                    return aVar;
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        return aVar;
    }

    public static cn.jiguang.n.a b(Context context) {
        cn.jiguang.n.a aVarA = null;
        try {
            String strE = i.e("bwc.catch");
            if (strE != null) {
                aVarA = a(context, new JSONObject(x.a(strE)));
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeConfigHelper", "read config json from cache failed !! error:" + th);
        }
        return aVarA == null ? new cn.jiguang.n.a() : aVarA;
    }

    private static long a(long j) {
        Date date = new Date();
        Date date2 = new Date(j);
        date.setHours(date2.getHours());
        date.setMinutes(date2.getMinutes());
        date.setSeconds(date2.getSeconds());
        return (date.getTime() / 1000) * 1000;
    }

    private static String a(byte[] bArr) {
        return v.d(bArr);
    }

    private static List<String> a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(jSONArrayOptJSONArray.get(i).toString());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    public static JSONObject a(Context context) {
        String str;
        long j;
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            if (!cn.jiguang.d.b.a(context)) {
                cn.jiguang.w.f.i("JWakeConfigHelper", "request wakeConfig failed because is not validRegistered");
                return null;
            }
            String strA = cn.jiguang.v.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.i("JWakeConfigHelper", "request wakeConfig failed because can't get appKey");
                return null;
            }
            long jF = cn.jiguang.d.a.f(context);
            if (jF == 0) {
                cn.jiguang.w.f.i("JWakeConfigHelper", "request wakeConfig failed because can't get uid");
                return null;
            }
            String strJ = cn.jiguang.d.a.j(context);
            if (TextUtils.isEmpty(strJ)) {
                cn.jiguang.w.f.i("JWakeConfigHelper", "request wakeConfig failed because need register first");
                return null;
            }
            v.a(context, d);
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                String next = it.next();
                cn.jiguang.n.a aVarB = b(context);
                String str2 = String.format(Locale.ENGLISH, Build$VERSION.RELEASE, new Object[0]);
                String strA2 = cn.jiguang.c.b.a(context);
                String str3 = cn.jiguang.a.a.c;
                String strB = cn.jiguang.ad.b.a().b(0);
                JSONObject jSONObject3 = new JSONObject();
                String str4 = strJ;
                jSONObject3.put("appkey", strA);
                jSONObject3.put("uid", jF);
                String strB2 = cn.jiguang.i.c.a().b(context);
                if (!TextUtils.isEmpty(strB2)) {
                    jSONObject3.put("manufacturer", strB2);
                }
                String strA3 = cn.jiguang.i.c.a().a(context);
                if (!TextUtils.isEmpty(strA3)) {
                    jSONObject3.put("model", strA3);
                }
                String strC = cn.jiguang.i.c.a().c(context);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject3.put("rom", strC);
                }
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject3.put("android_ver", str2);
                }
                if (!TextUtils.isEmpty(strA2)) {
                    jSONObject3.put("app_ver", strA2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject3.put("jcore_ver", str3);
                }
                if (!TextUtils.isEmpty(strB)) {
                    jSONObject3.put("jpush_ver", strB);
                }
                jSONObject3.put("version", 1);
                Bundle bundleZ = cn.jiguang.f.b.z();
                if (bundleZ != null) {
                    try {
                        if (bundleZ.getDouble("lat", 200.0d) != 200.0d) {
                            jSONObject = new JSONObject();
                            str = strA;
                            j = jF;
                            try {
                                jSONObject.put("lat", bundleZ.getDouble("lat", 200.0d));
                                jSONObject.put("lng", bundleZ.getDouble("lot", 200.0d));
                            } catch (Throwable unused) {
                            }
                        } else {
                            str = strA;
                            j = jF;
                            jSONObject = null;
                        }
                    } catch (Throwable unused2) {
                    }
                } else {
                    str = strA;
                    j = jF;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject3.put("loc_info", jSONObject);
                }
                List<String> listE = cn.jiguang.f.b.e(10);
                if (listE != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it2 = listE.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(it2.next());
                    }
                    jSONObject3.put("wifi_info", jSONArray);
                }
                jSONObject3.put("apitype", aVarB.j);
                if (aVarB.j == 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    HashMap<String, cn.jiguang.n.c> mapA = cn.jiguang.f.b.c(AMapException.CODE_AMAP_NEARBY_INVALID_USERID) ? c.a(context, (HashMap<String, cn.jiguang.n.c>) null) : null;
                    if (mapA != null) {
                        Set<String> setKeySet = mapA.keySet();
                        if (mapA.size() > 10) {
                            ArrayList arrayList = new ArrayList(setKeySet);
                            Collections.shuffle(arrayList);
                            setKeySet = new HashSet<>(arrayList);
                        }
                        Iterator<String> it3 = setKeySet.iterator();
                        for (int i = 0; it3.hasNext() && i < 10; i++) {
                            jSONArray2.put(it3.next());
                        }
                    }
                    jSONObject3.put("pkglist", jSONArray2);
                }
                cn.jiguang.w.f.c("JWakeConfigHelper", "url:" + next + ", param json:" + jSONObject3.toString());
                String strA4 = a(jSONObject3.toString().getBytes("UTF-8"));
                String strB3 = cn.jiguang.d.a.b(jSONObject3.toString());
                cn.jiguang.w.f.c("JWakeConfigHelper", " request data after encrypt:" + strB3);
                if (TextUtils.isEmpty(strB3)) {
                    return null;
                }
                String strF = v.f(str4);
                StringBuilder sb = new StringBuilder();
                long j2 = j;
                sb.append(j2);
                sb.append(strF);
                sb.append(strA4);
                String strF2 = v.f(sb.toString());
                if (TextUtils.isEmpty(strF2)) {
                    return null;
                }
                String strEncodeToString = Base64.encodeToString((j2 + ":" + strF2).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    return null;
                }
                HttpRequest httpRequest = new HttpRequest(next);
                httpRequest.setRequestProperty("Content-Type", "text/plain");
                httpRequest.setRequestProperty("Accept", "application/json");
                httpRequest.setRequestProperty("X-Http-Platform", "android");
                httpRequest.setRequestProperty("X-Http-Appkey", str);
                httpRequest.setRequestProperty("X-Http-Type", "B");
                httpRequest.setRequestProperty("Authorization", "Basic " + strEncodeToString);
                httpRequest.setRequestProperty("Charset", "UTF-8");
                httpRequest.setBody(strB3);
                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpResponseHttpPost.getResponseCode();
                String responseBody = httpResponseHttpPost.getResponseBody();
                cn.jiguang.w.f.c("JWakeConfigHelper", "responseBody:" + responseBody);
                if (200 == responseCode && !TextUtils.isEmpty(responseBody)) {
                    String strC2 = cn.jiguang.d.a.c(responseBody);
                    if (!TextUtils.isEmpty(strC2)) {
                        cn.jiguang.w.f.c("JWakeConfigHelper", "responseBody after decrypt:" + strC2);
                        cn.jiguang.h.b.b(context, "JWakeConfigHelper");
                        return new JSONObject(strC2);
                    }
                }
                jF = j2;
                strA = str;
                strJ = str4;
                it = it;
                jSONObject2 = null;
            }
            return jSONObject2;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeConfigHelper", "request wakeConfig exception:" + th.getMessage());
            return null;
        }
    }

    public static void a(Context context, String str) {
        if (str != null) {
            cn.jiguang.w.f.c("JWakeConfigHelper", "write wakeConfigJson:".concat(str));
            i.a("bwc.catch", str);
        }
    }

    public static void a(LinkedList<String> linkedList) {
        if (!c$a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.w.f.c("JWakeConfigHelper", "setTestUrls use wake url :" + linkedList);
        d.clear();
        d.addAll(linkedList);
    }
}
