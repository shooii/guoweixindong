package cn.jiguang.y;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.av.i;
import cn.jiguang.av.k;
import cn.jiguang.av.m;
import cn.jiguang.av.n;
import cn.jiguang.av.t;
import cn.jiguang.av.v;
import cn.jiguang.av.x;
import cn.jiguang.h.c$a;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    public static final String e;
    public static final String f;
    public static String g;
    public static String h;
    public static boolean i;
    private static LinkedList<String> p;
    private static boolean q;
    private static Map<String, Long> r;
    private static final String j = k.b(new byte[]{62, 82, Command.COMMAND_IN_EAR_DETECT, 113, Command.INFO_ANC_GAIN_NUM, 93, 73, 85, 84, 2, Command.INFO_PRODUCT_COLOR, 92, 58, 34, Command.COMMAND_NOTIFY, 115, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_CLEAR_PAIR_RECORD, 78, 84, 32, 3, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_NOTIFY, 57, 83, 32, 114, Command.INFO_PRODUCT_COLOR, 93, Command.COMMAND_TRANSPARENCY_GAIN, 82});
    private static String k = "";
    private static String l = "/ver/v4/report";
    public static final String a = k.b(new byte[]{33, 1, Command.INFO_FW_CHECKSUM, Command.COMMAND_AUTO_ANSWER, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_WORK_MODE, 33, 4, Command.INFO_FW_CHECKSUM, Command.COMMAND_ANC_MODE, Command.COMMAND_LE_AUDIO_BIS_SELECT, 32, 33, 7, Command.INFO_FW_CHECKSUM, 33});
    public static final String b = k.b(new byte[]{120, 95, 80, Command.COMMAND_AUTO_ANSWER, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_WORK_MODE, 33, 4, Command.INFO_FW_CHECKSUM, Command.COMMAND_ANC_MODE, Command.COMMAND_LE_AUDIO_BIS_SELECT, 32, 112, 96, 75, Command.COMMAND_LE_AUDIO_BIS_SELECT});
    public static JSONObject c = null;
    public static boolean d = true;
    private static boolean m = true;
    private static ConcurrentHashMap<String, g$b> n = new ConcurrentHashMap<>();
    private static Handler o = new Handler(c());

    static {
        String strB = k.b(new byte[]{123, 98, 112, 68, 83, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120});
        e = strB;
        String strB2 = k.b(new byte[]{106, 124, 119, 101, 67, Command.INFO_IS_TWS, 112, 120, 96, Command.COMMAND_DEVICE_INFO, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        f = strB2;
        g = "";
        h = "";
        LinkedList<String> linkedList = new LinkedList<>();
        p = linkedList;
        linkedList.clear();
        p.add(strB);
        p.add(strB2);
        q = false;
        i = true;
        r = new HashMap();
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack, String str) {
        int iA;
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    if (!n.a()) {
                        cn.jiguang.w.f.i("ReportUtils", "no network, give up upload");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    if (!cn.jiguang.al.c.a().a(context)) {
                        cn.jiguang.w.f.i("NetDataMonitorManager", "report sdk limit");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    jSONObject.put("g_r_time", cn.jiguang.d.b.b(context));
                    g$a g_aA = g$a.a(context, jSONObject.toString(), set, true);
                    if (g_aA == null) {
                        cn.jiguang.w.f.i("ReportUtils", "package body failed, give up upload");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                        return -1;
                    }
                    cn.jiguang.w.f.c("ReportUtils", "will upload reportData=" + g_aA);
                    cn.jiguang.w.f.c("ReportUtils", "will upload length=" + g_aA.b().length);
                    if (a(context, set, g_aA.b().length, cn.jiguang.ab.c.g(context))) {
                        cn.jiguang.ad.h.a().a(context, cn.jiguang.ad.h.a().a(context, jSONObject, g_aA, file, set, reportCallBack, str));
                        return 1;
                    }
                    iA = a(context, g_aA.a(), set);
                    if (iA == 0) {
                        try {
                            cn.jiguang.w.f.c("ReportUtils", "http upload success json=" + m.a(jSONObject));
                            if (TextUtils.isEmpty(str)) {
                                i.b(file);
                            } else {
                                a(str, true);
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                cn.jiguang.w.f.i("ReportUtils", "upload failed, error:" + th);
                                a(str, false);
                                if (TextUtils.isEmpty(str)) {
                                    e.a(file);
                                }
                                if (reportCallBack != null) {
                                    reportCallBack.onFinish(-1);
                                }
                                return -1;
                            } catch (Throwable th2) {
                                if (iA != 1) {
                                    if (iA == 0) {
                                        a(str, true);
                                    } else {
                                        a(str, false);
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        e.a(file);
                                    }
                                    if (reportCallBack != null) {
                                        reportCallBack.onFinish(iA);
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    if (iA != 1) {
                        if (iA == 0) {
                            a(str, true);
                        } else {
                            a(str, false);
                        }
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(iA);
                        }
                    }
                    return iA;
                }
            } catch (Throwable th3) {
                th = th3;
                iA = 0;
            }
        }
        cn.jiguang.w.f.i("ReportUtils", "upload content is empty, do nothing");
        a(str, false);
        if (TextUtils.isEmpty(str)) {
            e.a(file);
        }
        if (reportCallBack != null) {
            reportCallBack.onFinish(-1);
        }
        return -1;
    }

    public static LinkedHashSet<String> b(Context context, Set<String> set) {
        StringBuilder sb;
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        LinkedList<String> linkedListD = d();
        if (JCoreManager.isTestEnv() && linkedListD != null) {
            linkedHashSet.addAll(linkedListD);
            return linkedHashSet;
        }
        Set<String> setB = a.b().a(context, true).b(set);
        if (setB != null) {
            for (String str : setB) {
                if (!TextUtils.isEmpty(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        String str2 = c$a.d;
        for (String str3 : linkedListD) {
            if (!TextUtils.isEmpty(str3)) {
                linkedHashSet.add(str2 + str3);
            }
        }
        String str4 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.a(true));
        if (!TextUtils.isEmpty(str4)) {
            for (String str5 : str4.split(",")) {
                if (v.g(str5)) {
                    if (i) {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(str5);
                        linkedHashSet.add(sb.toString());
                    }
                } else if (!v.h(str5) || !i) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(str5);
                    linkedHashSet.add(sb.toString());
                }
            }
        }
        LinkedHashSet<String> linkedHashSetA = x.a(context, linkedHashSet);
        cn.jiguang.w.f.c("ReportUtils", "types=" + set + " find after urls=" + linkedHashSetA);
        return linkedHashSetA;
    }

    private static void c(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String strA = a.b().b(context).a(set);
            JSONObject jSONObjectA = a(context);
            int i2 = 0;
            boolean z = jSONObjectA != null;
            StringBuilder sb = new StringBuilder();
            String str = File.separator;
            sb.append(str);
            sb.append(strA);
            sb.append(str);
            sb.append(z ? "tmp" : "nowrap");
            String string = sb.toString();
            ArrayList<JSONArray> arrayListA = a(jSONArray, 40960, 204800);
            int size = arrayListA.size();
            Integer numValueOf = null;
            while (i2 < size) {
                JSONArray jSONArray2 = arrayListA.get(i2);
                i2++;
                try {
                    JSONObject jSONObjectA2 = a(jSONArray2, jSONObjectA);
                    File fileA = e.a(context, string, jSONObjectA2, z);
                    if (z) {
                        numValueOf = Integer.valueOf(a(context, set, jSONObjectA2, fileA, null));
                    }
                } catch (Throwable th) {
                    cn.jiguang.w.f.c("ReportUtils", "buildReport [for item]", th);
                }
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            e.b(context);
        } catch (Throwable th2) {
            cn.jiguang.w.f.l("ReportUtils", "report exception:" + th2);
        }
    }

    private static void d(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            Set<String> set2 = set;
            String strA = a.b().b(context).a(set2);
            JSONObject jSONObjectA = a(context);
            boolean z = jSONObjectA != null;
            StringBuilder sb = new StringBuilder();
            String str = File.separator;
            sb.append(str);
            sb.append(strA);
            sb.append(str);
            sb.append(z ? "tmp" : "nowrap");
            String string = sb.toString();
            ArrayList<JSONArray> arrayListA = a(jSONArray, 40960, 204800);
            int size = arrayListA.size();
            Integer numValueOf = null;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                try {
                    JSONObject jSONObjectA2 = a(arrayListA.get(i2), jSONObjectA);
                    if (z) {
                        String string2 = UUID.randomUUID().toString();
                        a(string, jSONObjectA2, string2);
                        numValueOf = Integer.valueOf(a(context, set2, jSONObjectA2, null, null, string2));
                    } else {
                        e.a(context, string, jSONObjectA2, false);
                    }
                } catch (Throwable th) {
                    cn.jiguang.w.f.c("ReportUtils", "buildReport [for item]", th);
                }
                set2 = set;
                i2 = i3;
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            e.b(context);
        } catch (Throwable th2) {
            cn.jiguang.w.f.l("ReportUtils", "report exception:" + th2);
        }
    }

    private static void e() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map$Entry<String, Long>> it = r.entrySet().iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().getValue().longValue() > 600000) {
                    it.remove();
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.d("ReportUtils", "clean expired failed urls error", th);
        }
    }

    public static String c(String str) {
        try {
            return t.b(str, cn.jiguang.av.f.b(), cn.jiguang.av.f.b);
        } catch (Throwable unused) {
            cn.jiguang.w.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    private static Set<String> c(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strB = b(jSONArray.optJSONObject(i2));
                if (strB == null) {
                    strB = "";
                }
                hashSet.add(strB);
            }
        }
        return hashSet;
    }

    private static JSONArray c(Object obj) {
        JSONArray jSONArrayPut;
        try {
            if (obj instanceof String) {
                try {
                    try {
                        jSONArrayPut = new JSONArray((String) obj);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    jSONArrayPut = new JSONArray().put(new JSONObject((String) obj));
                }
            } else if (obj instanceof JSONObject) {
                jSONArrayPut = new JSONArray().put(obj);
            } else {
                jSONArrayPut = obj instanceof JSONArray ? (JSONArray) obj : null;
            }
            JSONArray jSONArrayB = b(jSONArrayPut);
            if (jSONArrayB == null || jSONArrayB.length() <= 0) {
                return null;
            }
            return jSONArrayB;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportUtils", "adapt JSONArray e:" + th);
        }
    }

    private static Looper c() {
        g$2 g_2 = new g$2("jg_timer");
        g_2.start();
        return g_2.getLooper();
    }

    private static boolean c(Set<String> set) {
        return set.contains("sdk_jid") && set.size() == 1;
    }

    private static LinkedList<String> d() {
        return p;
    }

    private static String b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("type");
        }
        return null;
    }

    public static String b(String str) {
        try {
            return t.b(str, cn.jiguang.av.f.a(), cn.jiguang.av.f.a);
        } catch (Throwable unused) {
            cn.jiguang.w.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    public static /* synthetic */ ConcurrentHashMap b() {
        return n;
    }

    private static JSONArray b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    public static /* synthetic */ void b(Context context, JSONArray jSONArray, Set set) {
        d(context, jSONArray, set);
    }

    private static void b(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    JSONObject jSONObjectA = a(context);
                    if (jSONObjectA == null) {
                        cn.jiguang.w.f.l("ReportUtils", "wrap data failed");
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                            return;
                        }
                        return;
                    }
                    String strB = b(jSONObject);
                    JSONObject jSONObjectA2 = a(new JSONArray().put(jSONObject), jSONObjectA);
                    HashSet hashSet = new HashSet();
                    hashSet.add(strB);
                    if (a(context, hashSet, jSONObjectA2, null, reportCallBack) != 0) {
                        return;
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.l("ReportUtils", "reportWithoutStore exception:" + th);
                return;
            }
        }
        e.b(context);
    }

    private static boolean b(Object obj) {
        if (obj instanceof String) {
            return ((String) obj).length() > 2;
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).length() > 0;
        }
        return (obj instanceof JSONArray) && b((JSONArray) obj).length() > 0;
    }

    private static boolean b(Set<String> set) {
        if (set == null) {
            return false;
        }
        return set.contains(PushSA.REPORT_ACTIVE_LAUNCH) || set.contains(PushSA.REPORT_ACTIVE_TERMINATE) || set.contains("sdk_type") || set.contains("android_notification_state") || set.contains("sc_status") || set.contains("scenarios_state") || set.contains("scenarios_msg") || set.contains("operate_event");
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack) {
        return a(context, set, jSONObject, file, reportCallBack, "");
    }

    private static int a(Context context, String str, Set<String> set) {
        StringBuilder sb;
        String strB;
        g$a g_aA = g$a.a(context, str, set, false);
        if (g_aA == null) {
            cn.jiguang.w.f.i("ReportUtils", "package body failed, give up upload");
            return -1;
        }
        LinkedHashSet<String> linkedHashSetA = a(context, set);
        if (linkedHashSetA == null || linkedHashSetA.isEmpty()) {
            cn.jiguang.w.f.i("ReportUtils", "can't get url, give up upload");
            return -2;
        }
        if (c(set)) {
            cn.jiguang.w.f.c("ReportUtils", "types=" + set + " support tcp report only");
            return -2;
        }
        String str2 = " type=" + set;
        for (String str3 : linkedHashSetA) {
            if (TextUtils.isEmpty(str3)) {
                cn.jiguang.w.f.i("ReportUtils", "can't get url, give up upload");
            } else if (str3.startsWith(c$a.d)) {
                String str4 = str3.endsWith(l) ? str3 : str3 + l;
                cn.jiguang.w.f.c("ReportUtils", "upload" + str2 + " to url:" + str4);
                h hVarA = c.a(context, str4, g_aA, 3, set);
                cn.jiguang.w.f.c("ReportUtils", "Uploading" + str2 + " to url: " + str4 + ". Response : " + hVarA);
                int iA = hVarA.a();
                if (iA == -3) {
                    e.a(context, cn.jiguang.d.a.e(context));
                    return -2;
                }
                if (iA == -1) {
                    sb = new StringBuilder("upload");
                    sb.append(str2);
                    sb.append(" error:");
                    strB = hVarA.b();
                } else {
                    if (iA == 0) {
                        return 0;
                    }
                    sb = new StringBuilder("upload");
                    sb.append(str2);
                    strB = " failed";
                }
                sb.append(strB);
                cn.jiguang.w.f.c("ReportUtils", sb.toString());
                a(str3);
            } else {
                cn.jiguang.w.f.i("ReportUtils", "won't use http at device since 28");
            }
        }
        return -1;
    }

    public static String a(Context context, String str, String str2, boolean z) {
        String strF;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
        if (jLongValue == 0) {
            cn.jiguang.w.f.c("ReportUtils", " miss uid,generate report token failed");
            return null;
        }
        if (z) {
            strF = j;
        } else {
            String str3 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.P());
            if (TextUtils.isEmpty(str3)) {
                str3 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.Q());
            }
            strF = v.f(str3);
        }
        String strL = v.l(jLongValue + strF + str);
        if (v.a(strL)) {
            return null;
        }
        try {
            return Base64.encodeToString((jLongValue + ":" + strL + ":" + str2).getBytes(), 10);
        } catch (Exception unused) {
            cn.jiguang.w.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    private static ArrayList<JSONArray> a(JSONArray jSONArray, int i2, int i3) {
        ArrayList<JSONArray> arrayList = new ArrayList<>();
        if (jSONArray != null && jSONArray.length() != 0) {
            if (jSONArray.length() == 1) {
                arrayList.add(jSONArray);
                return arrayList;
            }
            JSONArray jSONArray2 = new JSONArray();
            int i4 = 0;
            int i5 = 0;
            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(length);
                try {
                    int iB = m.b(jSONObjectOptJSONObject);
                    if (iB != 0) {
                        int i6 = i4 + iB;
                        if (i6 > i3) {
                            break;
                        }
                        int i7 = i5 + iB;
                        if (i7 > i2) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            try {
                                jSONArray3.put(jSONObjectOptJSONObject);
                                jSONArray2 = jSONArray3;
                            } catch (Throwable th) {
                                th = th;
                                jSONArray2 = jSONArray3;
                                cn.jiguang.w.f.i("ReportUtils", "partition exception:" + th);
                            }
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                            iB = i7;
                        }
                        i5 = iB;
                        i4 = i6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (jSONArray2.length() > 0) {
                arrayList.add(jSONArray2);
            }
        }
        return arrayList;
    }

    public static LinkedHashSet<String> a(Context context, Set<String> set) {
        return a(b(context, set));
    }

    private static LinkedHashSet<String> a(LinkedHashSet<String> linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.isEmpty()) {
            return linkedHashSet;
        }
        e();
        LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<>();
        for (String str : linkedHashSet) {
            if (!r.containsKey(str)) {
                linkedHashSet2.add(str);
            }
        }
        if (linkedHashSet2.isEmpty()) {
            cn.jiguang.w.f.c("ReportUtils", "all urls are in blacklist, return original urls");
            return linkedHashSet;
        }
        cn.jiguang.w.f.c("ReportUtils", "removed " + (linkedHashSet.size() - linkedHashSet2.size()) + " failed urls from " + linkedHashSet.size() + " total urls");
        return linkedHashSet2;
    }

    public static /* synthetic */ Set a(JSONArray jSONArray) {
        return c(jSONArray);
    }

    public static Set<String> a(JSONObject jSONObject) {
        return jSONObject == null ? new HashSet() : c(jSONObject.optJSONArray("content"));
    }

    public static /* synthetic */ JSONArray a(Object obj) {
        return c(obj);
    }

    public static JSONObject a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue();
            if (jLongValue == 0) {
                cn.jiguang.w.f.i("ReportUtils", "miss uid when wrap container info");
                return null;
            }
            jSONObject.put("uid", jLongValue);
            String strE = cn.jiguang.d.a.e(context);
            if (v.a(strE)) {
                cn.jiguang.w.f.l("ReportUtils", "miss app_key when wrap container info");
                return null;
            }
            jSONObject.put("app_key", strE);
            ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
            jSONObject.put("core_sdk_ver", cn.jiguang.a.a.c);
            String strH = cn.jiguang.d.a.h(context);
            if (v.a(strH)) {
                cn.jiguang.w.f.j("ReportUtils", "miss channel when wrap container info,but continue report...");
            } else {
                jSONObject.put("channel", strH);
            }
            String strA = cn.jiguang.c.b.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.w.f.j("ReportUtils", "miss app version when wrap container info,but continue report...");
            } else {
                jSONObject.put("app_version", strA);
            }
            String strC = n.c(context);
            if (TextUtils.isEmpty(strC)) {
                strC = n.a(context);
            }
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put("network_type", strC);
            }
            jSONObject.put("g_sdk_type", cn.jiguang.ad.b.a().a(context));
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportUtils", "wrapContainerInfo exception:" + th);
            return null;
        }
    }

    private static JSONObject a(JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("content", jSONArray);
        } catch (JSONException unused) {
        }
        m.a(jSONObject2, jSONObject);
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048 A[Catch: all -> 0x0083, PHI: r5
  0x0048: PHI (r5v3 int) = (r5v0 int), (r5v6 int) binds: [B:16:0x005c, B:9:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0083, blocks: (B:3:0x0004, B:6:0x0032, B:8:0x003c, B:10:0x0044, B:12:0x004b, B:11:0x0048, B:13:0x004f, B:14:0x0052, B:15:0x0056, B:18:0x005f), top: B:38:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public static void a(Context context, int i2, JSONObject jSONObject, g$a g_a, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        try {
            cn.jiguang.w.f.c("ReportUtils", "onTcpReportResult, types=" + set + " code=" + i2 + " id=" + str + " ,store:" + file);
            if (i2 != -3) {
                if (i2 != 0) {
                    i2 = a(context, g_a.a(), set);
                    if (i2 == 0) {
                        String str2 = JConstants.APP_KEY;
                        if (TextUtils.isEmpty(str)) {
                            i.b(file);
                        } else {
                            a(str, true);
                        }
                    } else {
                        a(str, false);
                    }
                } else {
                    String str3 = JConstants.APP_KEY;
                    if (TextUtils.isEmpty(str)) {
                        i.b(file);
                    } else {
                        a(str, true);
                    }
                }
                e.b(context);
                if (i2 == 0) {
                    a(str, true);
                } else {
                    a(str, false);
                }
                if (reportCallBack != null) {
                    reportCallBack.onFinish(i2);
                }
                if (TextUtils.isEmpty(str)) {
                    e.a(file);
                }
            }
            e.a(context, cn.jiguang.d.a.e(context));
            e.a(true);
            if (i2 == 0) {
                a(str, true);
            } else {
                a(str, false);
            }
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (TextUtils.isEmpty(str)) {
                e.a(file);
            }
        } catch (Throwable unused) {
            if (i2 == 0) {
                a(str, true);
            } else {
                a(str, false);
            }
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (TextUtils.isEmpty(str)) {
                e.a(file);
            }
        }
    }

    public static void a(Context context, Object obj) {
        try {
            if (b(obj)) {
                cn.jiguang.au.d.a("UPLOAD_REPORT", new g$1("ReportUtils#report", obj, context));
            } else {
                cn.jiguang.w.f.c("ReportUtils", "data is invalid or empty");
                e.b(context);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportUtils", "report e:" + th);
        }
    }

    public static void a(Context context, String str, Object obj) {
        try {
            cn.jiguang.w.f.c("ReportUtils", "going to report data at push service");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("sdk_type", str);
            }
            if (b(obj)) {
                bundle.putString("report_data", obj.toString());
            }
            cn.jiguang.a.a.a(context, "a1", bundle);
        } catch (Throwable th) {
            try {
                cn.jiguang.w.f.d("ReportUtils", "reportAtPushService", th);
            } catch (Throwable th2) {
                cn.jiguang.w.f.d("ReportUtils", "reportAtPushService", th2);
            }
        }
    }

    public static /* synthetic */ void a(Context context, JSONArray jSONArray, Set set) {
        c(context, jSONArray, set);
    }

    public static void a(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        b(context, jSONObject, reportCallBack);
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        r.put(str, Long.valueOf(System.currentTimeMillis()));
        cn.jiguang.w.f.c("ReportUtils", "add failed http url to blacklist: " + str);
    }

    private static void a(String str, JSONObject jSONObject, String str2) {
        Context contextA = cn.jiguang.av.c.a(null);
        if (contextA == null) {
            return;
        }
        try {
            g$b g_b = new g$b(contextA, str2, str, jSONObject);
            n.put(g_b.b, g_b);
            o.postDelayed(g_b, 500L);
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, boolean z) {
        g$b g_b;
        if (TextUtils.isEmpty(str) || (g_b = n.get(str)) == null) {
            return;
        }
        o.removeCallbacks(g_b);
        if (z) {
            g_b.b();
        } else {
            g_b.c();
        }
        n.remove(g_b.b);
    }

    public static boolean a() {
        return m;
    }

    private static boolean a(Context context, Set<String> set, int i2, boolean z) {
        return d && ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.p())).booleanValue() && i2 < (z ? 30650 : 30680) && set != null && !set.contains("crash_log") && !set.contains("operate_event");
    }

    public static /* synthetic */ boolean a(Set set) {
        return b((Set<String>) set);
    }
}
