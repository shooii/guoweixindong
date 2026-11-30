package com.umeng.ccg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.analytics.pro.ac;
import com.umeng.analytics.pro.ad;
import com.umeng.analytics.pro.ae;
import com.umeng.analytics.pro.af;
import com.umeng.analytics.pro.ag;
import com.umeng.analytics.pro.ah;
import com.umeng.analytics.pro.ai;
import com.umeng.analytics.pro.aj;
import com.umeng.analytics.pro.al;
import com.umeng.analytics.pro.an;
import com.umeng.analytics.pro.ap;
import com.umeng.analytics.pro.ar;
import com.umeng.analytics.pro.as;
import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.be;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.bz;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.o;
import com.umeng.analytics.pro.o$b;
import com.umeng.analytics.pro.o$c;
import com.umeng.analytics.pro.o$d;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d implements c$a {
    private static final String a = "iucc";
    private static final String b = be.b().b(be.C);
    private static JSONObject c = null;
    private static final String[] d = {a.f, a.g, a.h};
    private static final String[] e = {a.f, a.g, a.h, a.i, a.n};
    private static ArrayList<ad> f = null;
    private static ArrayList<ad> g = null;
    private static ArrayList<ad> h = null;
    private static ArrayList<ad> i = null;
    private static ac j = null;
    private static volatile boolean m = false;
    private static d$f o = new d$f();
    private volatile String k = "";
    private volatile boolean l = false;
    private Map<String, d$c> n = new HashMap();

    private void b(o$d o_d) {
        JSONObject jSONObjectA;
        if (o_d == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", "$$_po_resume");
            String strA = o_d.a();
            if (!TextUtils.isEmpty(strA)) {
                jSONObject2.put("sid", strA);
            }
            jSONObject2.put("cls", o_d.b());
            jSONObject2.put("ts", o_d.c());
            jSONObject2.put("dur", o_d.d());
            jSONObject2.put("r", o_d.e());
            jSONArray.put(jSONObject2);
            jSONObject.put("ekv", jSONArray);
            JSONObject jSONObjectA2 = ap.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            if (jSONObjectA2 == null || (jSONObjectA = ap.a(jSONObjectA2, jSONObject)) == null) {
                return;
            }
            aw.a(new ar(ar.d, jSONObjectA), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(a.a)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(a.a);
            ac acVarA = jSONObjectOptJSONObject.has(a.b) ? a(a.b, jSONObjectOptJSONObject.optJSONObject(a.b)) : null;
            ac acVarA2 = jSONObjectOptJSONObject.has(a.c) ? a(a.c, jSONObjectOptJSONObject.optJSONObject(a.c)) : null;
            ac acVarA3 = jSONObjectOptJSONObject.has(a.d) ? a(a.d, jSONObjectOptJSONObject.optJSONObject(a.d)) : null;
            ac acVarA4 = jSONObjectOptJSONObject.has(a.e) ? a(a.e, jSONObjectOptJSONObject.optJSONObject(a.e)) : null;
            ac acVarA5 = jSONObjectOptJSONObject.has(a.f) ? a(a.f, jSONObjectOptJSONObject.optJSONObject(a.f)) : null;
            ac acVarA6 = jSONObjectOptJSONObject.has(a.g) ? a(a.g, jSONObjectOptJSONObject.optJSONObject(a.g)) : null;
            ac acVarA7 = jSONObjectOptJSONObject.has(a.h) ? a(a.h, jSONObjectOptJSONObject.optJSONObject(a.h)) : null;
            ac acVarA8 = jSONObjectOptJSONObject.has(a.n) ? a(a.n, jSONObjectOptJSONObject.optJSONObject(a.n)) : null;
            ArrayList arrayList = new ArrayList();
            if (acVarA != null) {
                arrayList.add(acVarA);
            }
            if (acVarA2 != null) {
                arrayList.add(acVarA2);
            }
            if (acVarA3 != null) {
                arrayList.add(acVarA3);
            }
            if (acVarA4 != null) {
                arrayList.add(acVarA4);
            }
            if (acVarA5 != null) {
                arrayList.add(acVarA5);
            }
            if (acVarA6 != null) {
                arrayList.add(acVarA6);
            }
            if (acVarA7 != null) {
                arrayList.add(acVarA7);
            }
            if (acVarA8 != null) {
                arrayList.add(acVarA8);
            }
            c.a(UMGlobalContext.getAppContext(), 202, a(), arrayList);
        } catch (Throwable unused) {
        }
    }

    private Long d(Context context) {
        long j2 = 0L;
        try {
            SharedPreferences sharedPreferencesA = av.a(context);
            return sharedPreferencesA != null ? Long.valueOf(sharedPreferencesA.getLong(av.d, 0L)) : j2;
        } catch (Throwable unused) {
            return j2;
        }
    }

    private String e(Context context) {
        try {
            SharedPreferences sharedPreferencesA = av.a(context);
            return sharedPreferencesA != null ? sharedPreferencesA.getString(av.e, "") : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static /* synthetic */ ac f() {
        return j;
    }

    public static /* synthetic */ ArrayList g() {
        return i;
    }

    private boolean h() {
        SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            String string = sharedPreferencesA.getString(av.f, "");
            if (TextUtils.isEmpty(string)) {
                i();
                return false;
            }
            try {
                if (!at.a().keySet().equals(at.a(new JSONObject(string)).keySet())) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private void i() {
        try {
            SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putString(av.f, new JSONObject(at.a()).toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private boolean j() {
        try {
            SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
            return (sharedPreferencesA == null || TextUtils.isEmpty(sharedPreferencesA.getString(av.g, ""))) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private JSONObject k() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ay.b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ay.a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:294:0x079c A[Catch: all -> 0x07e9, TryCatch #4 {all -> 0x07e9, blocks: (B:268:0x070b, B:270:0x0713, B:272:0x071d, B:274:0x0725, B:276:0x072d, B:293:0x0799, B:294:0x079c, B:295:0x079f, B:297:0x07a5, B:298:0x07c6, B:277:0x0730, B:279:0x073a, B:281:0x0742, B:283:0x0755, B:285:0x075b, B:287:0x0772, B:289:0x0778, B:290:0x078e, B:291:0x0796), top: B:402:0x070b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x087c  */
    @Override // com.umeng.ccg.c$a
    public void a(Object obj, int i2) {
        JSONObject jSONObjectB;
        int i3;
        ArrayList arrayList;
        int size;
        JSONObject jSONObject;
        JSONObject jSONObjectD;
        d$c d_c;
        d$c d_c2;
        d$c d_c3;
        JSONObject jSONObjectA;
        JSONObject jSONObjectA2;
        try {
            if (i2 == 401) {
                if (this.l) {
                    Context appContext = UMGlobalContext.getAppContext();
                    int iIsAirplaneModeOn = DeviceConfig.isAirplaneModeOn(appContext);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferencesA = av.a(appContext);
                    if (sharedPreferencesA != null) {
                        int i4 = sharedPreferencesA.getInt(av.i, 0);
                        long j2 = sharedPreferencesA.getLong(av.j, 0L);
                        if (i4 != iIsAirplaneModeOn) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> APMode value changed, current value: " + j2 + "; new value: " + iIsAirplaneModeOn);
                            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesA.edit();
                            if (sharedPreferences$EditorEdit != null) {
                                sharedPreferences$EditorEdit.putInt(av.i, iIsAirplaneModeOn);
                                sharedPreferences$EditorEdit.putLong(av.j, jCurrentTimeMillis);
                                sharedPreferences$EditorEdit.commit();
                            }
                            if (i4 == 1 && iIsAirplaneModeOn == 0) {
                                c.a(appContext, c.C, a(), new d$a(this, j2, jCurrentTimeMillis), 0L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (i2 == 402) {
                if (this.l && obj != null && (obj instanceof d$a)) {
                    d$a d_a = (d$a) obj;
                    long jA = d_a.a();
                    long jB = d_a.b();
                    if (jB <= jA) {
                        return;
                    }
                    long j3 = jB - jA;
                    if (j3 >= 1000) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> APMode: 上报退出飞行模式事件：ts1 = " + jA + "; ts2 = " + jB + "; 停留: " + (j3 / 1000) + "秒");
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> APMode: 上报退出飞行模式事件：ts1 = " + jA + "; ts2 = " + jB + "; 停留: " + j3 + "毫秒");
                    }
                    JSONObject jSONObjectA3 = ap.a(UMGlobalContext.getAppContext(), 4, new JSONArray("[\"uapp\"]"), "uapp", this.l);
                    jSONObjectA3.put("ts1", jA);
                    jSONObjectA3.put("ts2", jB);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "APMode event param: " + jSONObjectA3);
                    aw.a(new ar(ar.a, jSONObjectA3), 0L, timeUnit);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = null;
            switch (i2) {
                case 101:
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_NEW_CONFIG msg. source iucc is: ".concat(str));
                        JSONObject jSONObjectA4 = ap.a(UMGlobalContext.getAppContext(), str);
                        if (jSONObjectA4 != null) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "[imprint] send request. body: " + jSONObjectA4.toString());
                            aw.a(new as(as.a, jSONObjectA4, str), 0L, timeUnit);
                        }
                        if (j()) {
                            c(UMGlobalContext.getAppContext());
                            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), a, "");
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty);
                            a(strImprintProperty);
                        }
                        break;
                    }
                    break;
                case 102:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_RESPONSE msg.");
                    this.k = "";
                    if (obj == null || !(obj instanceof JSONObject)) {
                        c.a(UMGlobalContext.getAppContext(), 104, a(), null);
                    } else {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (a(jSONObject3.optJSONObject("config"))) {
                            c.a(UMGlobalContext.getAppContext(), 103, a(), jSONObject3);
                        } else {
                            c.a(UMGlobalContext.getAppContext(), 104, a(), null);
                        }
                    }
                    break;
                case 103:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_SUCCESS msg.");
                    Context appContext2 = UMGlobalContext.getAppContext();
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("config");
                        String strOptString = jSONObject4.optString("sourceIucc");
                        if (jSONObjectOptJSONObject != null) {
                            if (j()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 成功拉取云配参数后，检测到should fetch标志，清除此标志。更新SDK类型集缓存值");
                                i();
                                a(false);
                            }
                            a(appContext2, jSONObjectOptJSONObject, strOptString);
                            CcgAgent.notifyConfigChanged(jSONObjectOptJSONObject);
                        }
                        break;
                    }
                    break;
                case 104:
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_FAILED msg.");
                    break;
                case 105:
                    for (String str2 : CcgAgent.getCollectItemList()) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "[forbid_sdk] 采集项: " + str2 + "; 值: " + CcgAgent.getForbidSdkArray(str2).toString());
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "[workEvent]: recv LOAD_CONFIG msg.");
                    try {
                        jSONObjectB = b(UMGlobalContext.getAppContext());
                        if (jSONObjectB != null) {
                            try {
                                if (a(jSONObjectB)) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                            } catch (Throwable unused) {
                                JSONObject jSONObject5 = new JSONObject();
                                try {
                                    jSONObject5.put("result", (Object) 0);
                                    if (jSONObjectB != null) {
                                        jSONObject5.put("config", jSONObjectB);
                                    }
                                    break;
                                } catch (Throwable unused2) {
                                }
                                c.a(UMGlobalContext.getAppContext(), 106, a(), jSONObject5);
                                return;
                            }
                        } else {
                            i3 = 0;
                        }
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("result", i3);
                            if (jSONObjectB != null) {
                                jSONObject6.put("config", jSONObjectB);
                            }
                            break;
                        } catch (Throwable unused3) {
                        }
                        c.a(UMGlobalContext.getAppContext(), 106, a(), jSONObject6);
                    } catch (Throwable unused4) {
                        jSONObjectB = null;
                    }
                    break;
                case 106:
                    if (obj != null && (obj instanceof JSONObject)) {
                        try {
                            JSONObject jSONObject7 = (JSONObject) obj;
                            if (jSONObject7.has("result")) {
                                if ((jSONObject7.optInt("result") & 1) == 0 || !jSONObject7.has("config")) {
                                    CcgAgent.notifyConfigReady(null);
                                } else {
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("config");
                                    c = jSONObjectOptJSONObject2;
                                    if (jSONObjectOptJSONObject2 != null) {
                                        CcgAgent.notifyConfigReady(jSONObjectOptJSONObject2);
                                        try {
                                            JSONObject jSONObjectOptJSONObject3 = c.optJSONObject(a.a);
                                            if (jSONObjectOptJSONObject3 == null) {
                                                m = false;
                                            } else if (jSONObjectOptJSONObject3.has(a.m)) {
                                                m = true;
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: cloud switch is ON.");
                                                o oVarA = o.a(UMGlobalContext.getAppContext());
                                                if (oVarA != null && oVarA.h()) {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: found pending items, trigger report.");
                                                    c.a(UMGlobalContext.getAppContext(), c.v, a(), null, 0L);
                                                }
                                                if (oVarA != null && oVarA.k()) {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: found pending lc items, trigger report.");
                                                    c.a(UMGlobalContext.getAppContext(), c.A, a(), null, 0L);
                                                }
                                            } else {
                                                m = false;
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: cloud switch is OFF.");
                                            }
                                        } catch (Throwable unused5) {
                                            m = false;
                                        }
                                    } else {
                                        CcgAgent.notifyConfigReady(null);
                                    }
                                }
                            }
                            if (h()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 检测到集成的SDK类型集合发生变化，发起云配参数拉取请求(设置本地should fetch标志).");
                                String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), a, "");
                                a(true);
                                c.a(UMGlobalContext.getAppContext(), 101, a(), strImprintProperty2);
                            } else {
                                c(UMGlobalContext.getAppContext());
                                String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), a, "");
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty3);
                                a(strImprintProperty3);
                            }
                        } catch (Throwable unused6) {
                        }
                        if (new File(UMGlobalContext.getAppContext().getFilesDir().getAbsolutePath() + File.separator + bz.n).exists()) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: flag file exist, start process.");
                            c.a(UMGlobalContext.getAppContext(), c.u, a(), null, 0L);
                        }
                        break;
                    }
                    break;
                case 107:
                    if (obj != null) {
                        try {
                            if (obj instanceof String) {
                                String str3 = (String) obj;
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "[IMPRINT_IUCC_CHANGED] iucc : ".concat(str3));
                                a(str3);
                            }
                        } catch (Throwable th) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th.getMessage());
                            return;
                        }
                    }
                    break;
                default:
                    switch (i2) {
                        case 201:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv PARSE_CONFIG msg.");
                            if (obj != null && (obj instanceof JSONObject)) {
                                c((JSONObject) obj);
                                break;
                            }
                            break;
                        case 202:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "recv COLLECTION_JUDGMENT msg.");
                            if (obj != null && (obj instanceof ArrayList) && (size = (arrayList = (ArrayList) obj).size()) > 0) {
                                int i5 = 0;
                                while (i5 < size) {
                                    ac acVar = (ac) arrayList.get(i5);
                                    String strA = acVar.a();
                                    if (a.i.equalsIgnoreCase(strA)) {
                                        jSONObject = new JSONObject();
                                        jSONObject.put(a.j, 202);
                                    } else {
                                        jSONObject = jSONObject2;
                                    }
                                    JSONObject jSONObjectA5 = acVar.a(strA, jSONObject);
                                    if (jSONObjectA5 != null) {
                                        long jOptLong = !Arrays.asList(d).contains(acVar.a()) ? jSONObjectA5.optLong("delay") * 1000 : 0L;
                                        if (a.i.equalsIgnoreCase(acVar.a()) && jSONObjectA5.optInt(a.C) == 0) {
                                            jOptLong = jSONObjectA5.optLong("delay") * 1000;
                                        }
                                        int iOptInt = jSONObjectA5.optInt(a.B);
                                        jSONObjectA5.remove("delay");
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "send START_COLLECT msg, delayTs = " + jOptLong);
                                        c.a(UMGlobalContext.getAppContext(), (a.i.equalsIgnoreCase(acVar.a()) && iOptInt == 2) ? 204 : 203, a(), jSONObjectA5, jOptLong);
                                    }
                                    i5++;
                                    arrayList = arrayList;
                                    jSONObject2 = jSONObject;
                                }
                                break;
                            }
                            break;
                        case 203:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject8 = (JSONObject) obj;
                                String strOptString2 = jSONObject8.optString("actionName");
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv START_COLLECT msg. name is : " + strOptString2);
                                if (b.a(strOptString2)) {
                                    String string = jSONObject8.toString();
                                    if (Arrays.asList(e).contains(strOptString2)) {
                                        if (a.f.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_ON");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", o);
                                        }
                                        if (a.g.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_OFF");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_OFF", o);
                                        }
                                        if (a.h.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_USER_PRESENT");
                                            a(UMGlobalContext.getAppContext(), "android.intent.action.USER_PRESENT", o);
                                        }
                                        if (a.i.equalsIgnoreCase(strOptString2)) {
                                            int actUpFlag = CcgAgent.getActUpFlag();
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag);
                                            if (actUpFlag > 0) {
                                                break;
                                            } else if (jSONObject8.has(a.C)) {
                                                int iOptInt2 = jSONObject8.optInt(a.C);
                                                if (iOptInt2 == 0) {
                                                    a(UMGlobalContext.getAppContext(), strOptString2, jSONObject8);
                                                } else if (iOptInt2 == 1) {
                                                    a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", new d$b());
                                                }
                                            }
                                        }
                                        if (a.n.equalsIgnoreCase(strOptString2)) {
                                            b(strOptString2);
                                            this.l = true;
                                            c.a(UMGlobalContext.getAppContext(), 401, a(), null, 0L);
                                        }
                                    } else {
                                        b(strOptString2);
                                        if (CcgAgent.hasRegistedActionInfo()) {
                                            boolean z = CcgAgent.getActionInfo("anti") != null;
                                            String strOptString3 = jSONObject8.optString(a.v);
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "忽略 本次采集项[" + strOptString2 + "]采集请求.");
                                            } else {
                                                ActionInfo actionInfo = CcgAgent.getActionInfo(strOptString3);
                                                if (actionInfo != null) {
                                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "调用[" + strOptString3 + "] onCommand接口方法, 参数: " + jSONObject8.toString());
                                                    actionInfo.onCommand(UMGlobalContext.getAppContext(), strOptString2, jSONObject8);
                                                }
                                            }
                                            if (!z) {
                                                at.a(UMGlobalContext.getAppContext(), string);
                                            }
                                        } else {
                                            at.a(UMGlobalContext.getAppContext(), string);
                                        }
                                    }
                                } else {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString2 + "] is off, ignore this command.");
                                }
                                break;
                            }
                            break;
                        case 204:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject9 = (JSONObject) obj;
                                String strOptString4 = jSONObject9.optString("actionName");
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv ACTUP_EVENT msg. name is : " + strOptString4);
                                if (!b.a(strOptString4)) {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString4 + "] is off, ignore this command.");
                                    break;
                                } else if (a.i.equalsIgnoreCase(strOptString4)) {
                                    int actUpFlag2 = CcgAgent.getActUpFlag();
                                    int iOptInt3 = jSONObject9.has(a.H) ? jSONObject9.optInt(a.H) : 0;
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag2);
                                    if ((actUpFlag2 <= 0 || iOptInt3 != 0) && jSONObject9.has(a.C)) {
                                        int iOptInt4 = jSONObject9.optInt(a.C);
                                        int iOptInt5 = jSONObject9.optInt(a.B);
                                        if (iOptInt4 == 0 && iOptInt5 == 2) {
                                            a(UMGlobalContext.getAppContext(), strOptString4, jSONObject9);
                                            ac acVar2 = j;
                                            if (acVar2 != null && (acVar2 instanceof af) && (jSONObjectD = ((af) acVar2).d(a.i)) != null) {
                                                c.a(UMGlobalContext.getAppContext(), 204, a(), jSONObjectD, jSONObjectD.has("delay") ? jSONObjectD.optInt("delay") * 1000 : 0L);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            switch (i2) {
                                case 301:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_ON msg.");
                                    b(a.f);
                                    if (this.n.containsKey(a.f) && (d_c = this.n.get(a.f)) != null) {
                                        JSONObject jSONObjectA6 = ap.a(UMGlobalContext.getAppContext(), 1, d_c.a(), d_c.b(), this.l);
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_on event param: " + jSONObjectA6.toString());
                                        aw.a(new ar(ar.a, jSONObjectA6), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case c.q /* 302 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_OFF msg.");
                                    b(a.g);
                                    if (this.n.containsKey(a.g) && (d_c2 = this.n.get(a.g)) != null) {
                                        JSONObject jSONObjectA7 = ap.a(UMGlobalContext.getAppContext(), 3, d_c2.a(), d_c2.b(), this.l);
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_off event param: " + jSONObjectA7.toString());
                                        aw.a(new ar(ar.a, jSONObjectA7), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case c.r /* 303 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_UNLOCK msg.");
                                    b(a.h);
                                    if (this.n.containsKey(a.h) && (d_c3 = this.n.get(a.h)) != null) {
                                        JSONObject jSONObjectA8 = ap.a(UMGlobalContext.getAppContext(), 2, d_c3.a(), d_c3.b(), this.l);
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "screen_unlock event param: " + jSONObjectA8.toString());
                                        aw.a(new ar(ar.a, jSONObjectA8), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case c.s /* 304 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "recv INVOKE_APPACT_WHEN_SC_ON msg.");
                                    if (b.a(a.i)) {
                                        JSONObject jSONObject10 = new JSONObject();
                                        jSONObject10.put(a.j, c.s);
                                        ac acVar3 = j;
                                        JSONObject jSONObjectA9 = acVar3.a(acVar3.a(), jSONObject10);
                                        if (jSONObjectA9 != null) {
                                            a(UMGlobalContext.getAppContext(), a.i, jSONObjectA9);
                                        } else {
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "appActAction.process return null !");
                                        }
                                    } else {
                                        UMRTLog.i(UMRTLog.RTLOG_TAG, "Local switch of [umc_cfg] is off, ignore this command.");
                                    }
                                    break;
                                case 305:
                                    d$d d_d = (d$d) obj;
                                    JSONObject jSONObjectA10 = a(d_d.a, d_d.b, d_d.c);
                                    if (jSONObjectA10 != null) {
                                        aw.a(new ar(ar.b, jSONObjectA10), 0L, timeUnit);
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case c.u /* 310 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: recv GET_PI_INFO msg.");
                                            o oVarA2 = o.a(UMGlobalContext.getAppContext());
                                            if (oVarA2 != null) {
                                                ArrayList<o$b> arrayListF = oVarA2.f();
                                                for (int i6 = 0; i6 < arrayListF.size(); i6++) {
                                                    c.a(UMGlobalContext.getAppContext(), c.w, a(), arrayListF.get(i6), 0L);
                                                }
                                            }
                                            break;
                                        case c.v /* 311 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: recv GET_PO_INFO msg.");
                                            if (m) {
                                                o oVarA3 = o.a(UMGlobalContext.getAppContext());
                                                if (oVarA3 != null) {
                                                    ArrayList<o$c> arrayListG = oVarA3.g();
                                                    for (int i7 = 0; i7 < arrayListG.size(); i7++) {
                                                        c.a(UMGlobalContext.getAppContext(), c.x, a(), arrayListG.get(i7), 3000L);
                                                    }
                                                }
                                            } else {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: cloud switch is OFF, skip consumption.");
                                            }
                                            break;
                                        case c.w /* 312 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: recv REPORT_PI_INFO msg.");
                                            if (obj != null && (obj instanceof o$b)) {
                                                o$b o_b = (o$b) obj;
                                                String strA2 = o_b.a();
                                                if (!TextUtils.isEmpty(strA2)) {
                                                    JSONObject jSONObject11 = new JSONObject();
                                                    JSONArray jSONArray = new JSONArray();
                                                    JSONObject jSONObject12 = new JSONObject();
                                                    jSONObject12.put("id", "$$_pi");
                                                    jSONObject12.put("pkg", strA2);
                                                    jSONObject12.put("ts", o_b.b());
                                                    String strC = o_b.c();
                                                    if (!TextUtils.isEmpty(strC)) {
                                                        jSONObject12.put("args", strC);
                                                    }
                                                    jSONArray.put(jSONObject12);
                                                    jSONObject11.put("ekv", jSONArray);
                                                    JSONObject jSONObjectA11 = ap.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
                                                    if (jSONObjectA11 != null && (jSONObjectA = ap.a(jSONObjectA11, jSONObject11)) != null) {
                                                        aw.a(new ar(ar.d, jSONObjectA), 0L, timeUnit);
                                                        Thread.sleep(1000L);
                                                        break;
                                                    }
                                                }
                                            }
                                            break;
                                        case c.x /* 313 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: recv REPORT_PO_INFO msg.");
                                            if (obj != null && (obj instanceof o$c)) {
                                                o$c o_c = (o$c) obj;
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>PO: po: " + o_c.a() + "; ts: " + o_c.d());
                                                String strA3 = o_c.a();
                                                String strB = o_c.b();
                                                if (!TextUtils.isEmpty(strA3)) {
                                                    JSONObject jSONObject13 = new JSONObject();
                                                    JSONArray jSONArray2 = new JSONArray();
                                                    JSONObject jSONObject14 = new JSONObject();
                                                    jSONObject14.put("id", "$$_po");
                                                    jSONObject14.put("pkg", strA3);
                                                    jSONObject14.put("cls", strB);
                                                    jSONObject14.put("ts", o_c.d());
                                                    jSONObject14.put(bv.aH, o_c.e());
                                                    String strG = o_c.g();
                                                    if (!TextUtils.isEmpty(strG)) {
                                                        jSONObject14.put("sid", strG);
                                                    }
                                                    if (o.c()) {
                                                        jSONObject14.put("stat", "fg");
                                                    } else {
                                                        jSONObject14.put("stat", "bg");
                                                    }
                                                    String strF = o_c.f();
                                                    if (!TextUtils.isEmpty(strF)) {
                                                        jSONObject14.put("args", strF);
                                                    }
                                                    jSONArray2.put(jSONObject14);
                                                    jSONObject13.put("ekv", jSONArray2);
                                                    JSONObject jSONObjectA12 = ap.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
                                                    if (jSONObjectA12 != null && (jSONObjectA2 = ap.a(jSONObjectA12, jSONObject13)) != null) {
                                                        aw.a(new ar(ar.d, jSONObjectA2), 0L, timeUnit);
                                                        Thread.sleep(1000L);
                                                        break;
                                                    }
                                                }
                                            }
                                            break;
                                        case c.y /* 314 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: recv REPORT_PO_STOP msg.");
                                            if (m && obj != null && (obj instanceof o$d)) {
                                                a((o$d) obj);
                                            }
                                            break;
                                        case c.z /* 315 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: recv REPORT_PO_RESUME msg.");
                                            if (m && obj != null && (obj instanceof o$d)) {
                                                b((o$d) obj);
                                            }
                                            break;
                                        case c.A /* 316 */:
                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: recv GET_PO_LC_INFO msg.");
                                            if (m) {
                                                o oVarA4 = o.a(UMGlobalContext.getAppContext());
                                                if (oVarA4 != null) {
                                                    ArrayList<o$d> arrayListI = oVarA4.i();
                                                    for (int i8 = 0; i8 < arrayListI.size(); i8++) {
                                                        c.a(UMGlobalContext.getAppContext(), c.y, a(), arrayListI.get(i8), 0L);
                                                    }
                                                    ArrayList<o$d> arrayListJ = oVarA4.j();
                                                    for (int i9 = 0; i9 < arrayListJ.size(); i9++) {
                                                        c.a(UMGlobalContext.getAppContext(), c.z, a(), arrayListJ.get(i9), 0L);
                                                    }
                                                }
                                            } else {
                                                UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: cloud switch is OFF, skip lc consumption.");
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (Throwable unused7) {
        }
    }

    public static /* synthetic */ ArrayList e() {
        return h;
    }

    public static /* synthetic */ ArrayList d() {
        return g;
    }

    public synchronized JSONObject b(Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            File filesDir = context.getFilesDir();
            String str = b;
            if (!new File(filesDir, str).exists()) {
                return null;
            }
            try {
                fileInputStreamOpenFileInput = context.openFileInput(str);
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(ay.a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
                    try {
                        at.a(fileInputStreamOpenFileInput);
                    } catch (Throwable unused) {
                    }
                    jSONObject = jSONObject2;
                } catch (Throwable unused2) {
                    at.a(fileInputStreamOpenFileInput);
                }
            } catch (Throwable unused3) {
                fileInputStreamOpenFileInput = null;
            }
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    private void b(String str) {
        String str2 = "interval_" + str;
        SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
        if (sharedPreferencesA != null) {
            sharedPreferencesA.edit().putLong(str2, System.currentTimeMillis()).commit();
        }
    }

    public static boolean b() {
        return m;
    }

    private long b(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("ts")) {
            return 0L;
        }
        try {
            return jSONObject.optLong("ts");
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private void c(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(a, new d$1(this));
    }

    public static /* synthetic */ ArrayList c() {
        return f;
    }

    public static void a(Context context, String str, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static d a() {
        return d$e.a();
    }

    public void a(Context context) {
        c.a(context, 105, a(), null);
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(cl.g)) {
            return false;
        }
        try {
            return 200 == jSONObject.optInt(cl.g) && jSONObject.has(a.a) && jSONObject.has("ts");
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void a(Context context, JSONObject jSONObject, String str) {
        try {
            long jB = b(jSONObject);
            byte[] bArrA = ay.a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
            if (bArrA != null && bArrA.length > 1) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), b));
                try {
                    fileOutputStream.write(bArrA);
                    fileOutputStream.flush();
                    at.a(fileOutputStream);
                    a(context, str, jB);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "saveConfigFile success.");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(a.a);
                    if (jSONObjectOptJSONObject != null) {
                        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + bz.n);
                        if (jSONObjectOptJSONObject.has(a.l)) {
                            if (!file.exists()) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: cfg is on, flag not exist, create it.");
                                file.createNewFile();
                            }
                        } else if (file.exists()) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "PI: cfg is off, flag exist, delete it.");
                            file.delete();
                        }
                    }
                } catch (Throwable th) {
                    at.a(fileOutputStream);
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void a(String str, ad adVar) {
        if (a.f.equalsIgnoreCase(str)) {
            ArrayList<ad> arrayList = f;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                f = arrayList;
            }
            arrayList.add(adVar);
        }
        if (a.g.equalsIgnoreCase(str)) {
            ArrayList<ad> arrayList2 = g;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                g = arrayList2;
            }
            arrayList2.add(adVar);
        }
        if (a.h.equalsIgnoreCase(str)) {
            ArrayList<ad> arrayList3 = h;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
                h = arrayList3;
            }
            arrayList3.add(adVar);
        }
        if (a.i.equalsIgnoreCase(str)) {
            ArrayList<ad> arrayList4 = i;
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
                i = arrayList4;
            }
            arrayList4.add(adVar);
        }
    }

    private ac a(String str, JSONObject jSONObject) {
        ac acVar;
        JSONArray jSONArrayOptJSONArray;
        ac acVar2;
        JSONArray jSONArrayOptJSONArray2;
        String str2 = a.x;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has(a.o) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(a.o)) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
            boolean zHas = jSONObject2.has(a.p);
            boolean zHas2 = jSONObject2.has(a.s);
            boolean zHas3 = jSONObject2.has(a.t);
            if (!zHas || !zHas2 || !zHas3) {
                return null;
            }
            int iOptInt = jSONObject2.optInt(a.p);
            long jOptLong = jSONObject2.optLong(a.s);
            long jOptLong2 = jSONObject2.optLong(a.t);
            String strOptString = jSONObject2.optString(a.u);
            ArrayList arrayList = new ArrayList();
            acVar = null;
            if (!jSONObject2.has(a.q)) {
                str2 = a.x;
            } else {
                try {
                    JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray(a.q);
                    HashSet hashSet = new HashSet();
                    if (jSONArrayOptJSONArray3 != null) {
                        int i2 = 0;
                        for (int length = jSONArrayOptJSONArray3.length(); i2 < length; length = length) {
                            hashSet.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i2)));
                            i2++;
                        }
                    }
                    if (hashSet.size() > 0) {
                        an anVar = new an(hashSet);
                        if (Arrays.asList(d).contains(str)) {
                            a(str, anVar);
                        } else {
                            arrayList.add(anVar);
                            if (a.i.equalsIgnoreCase(str)) {
                                a(str, anVar);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (jSONObject2.has(a.r)) {
                String strOptString2 = jSONObject2.optString(a.r);
                if (!TextUtils.isEmpty(strOptString2)) {
                    al alVar = new al(strOptString2);
                    HashSet hashSet2 = new HashSet();
                    for (int i3 = 1; i3 <= 24; i3++) {
                        if (alVar.a(i3)) {
                            hashSet2.add(Integer.valueOf(i3));
                        }
                    }
                    if (hashSet2.size() > 0) {
                        ah ahVar = new ah(hashSet2);
                        if (Arrays.asList(d).contains(str)) {
                            a(str, ahVar);
                        } else {
                            arrayList.add(ahVar);
                        }
                        if (a.i.equalsIgnoreCase(str)) {
                            a(str, ahVar);
                        }
                    }
                }
            }
            arrayList.add(new aj(iOptInt));
            ai aiVar = new ai(str, jOptLong);
            String[] strArr = d;
            if (Arrays.asList(strArr).contains(str)) {
                a(str, aiVar);
            } else {
                arrayList.add(aiVar);
            }
            if (a.i.equalsIgnoreCase(str)) {
                a(str, aiVar);
            }
            ag agVar = new ag(jOptLong2);
            if (Arrays.asList(strArr).contains(str)) {
                a(str, agVar);
                arrayList.add(agVar);
            } else {
                arrayList.add(agVar);
            }
            if (a.i.equalsIgnoreCase(str)) {
                a(str, agVar);
            }
            if (a.e.equals(str)) {
                acVar2 = new ae(str, arrayList);
            } else if (a.i.equals(str)) {
                acVar2 = new af(str, arrayList);
            } else {
                acVar2 = new ac(str, arrayList);
            }
            ac acVar3 = acVar2;
            try {
                acVar3.b(str, jSONObject2);
                acVar3.a(strOptString);
                String str3 = "";
                String str4 = str2;
                if (jSONObject.has(str4) && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str4)) != null) {
                    Map<String, d$c> map = this.n;
                    if (map != null && !map.containsKey(str)) {
                        this.n.put(str, new d$c(this, new JSONArray(jSONArrayOptJSONArray2.toString()), strOptString));
                    }
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                        String str5 = str3 + jSONArrayOptJSONArray2.getString(i4);
                        if (i4 < length2 - 1) {
                            str5 = str5 + ",";
                        }
                        str3 = str5;
                    }
                }
                acVar3.b(str3);
                return acVar3;
            } catch (Throwable unused2) {
                return acVar3;
            }
        } catch (Throwable unused3) {
            acVar = null;
        }
        return acVar;
    }

    private void a(Context context, String str, long j2) {
        SharedPreferences sharedPreferencesA;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4 || (sharedPreferencesA = av.a(context)) == null) {
                return;
            }
            long j3 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesA.edit();
            sharedPreferences$EditorEdit.putLong("config_ts", j2);
            sharedPreferences$EditorEdit.putLong(av.d, j3);
            sharedPreferences$EditorEdit.putString(av.e, str2).commit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "updateTsS1S2 : ts = " + j2 + "; s1 = " + j3 + "; s2 = " + str2);
        } catch (Throwable unused) {
        }
    }

    private void a(String str) {
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4) {
                return;
            }
            long j2 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            if (!TextUtils.isEmpty(this.k)) {
                String[] strArrSplit2 = this.k.split("@");
                if (strArrSplit2.length == 2) {
                    long j3 = Long.parseLong(strArrSplit2[0]);
                    String str3 = strArrSplit2[1];
                    if (j3 == j2 && str3.equalsIgnoreCase(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "重复的iucc S1 and S2, 忽略本次更新，不发起fetch。");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                if (sharedPreferencesA.getLong("config_ts", 0L) != j2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "local config ts != iuccS1, send FETCH_NEW_CONFIG msg.");
                    this.k = String.valueOf(j2) + "@" + str2;
                    c.a(UMGlobalContext.getAppContext(), 101, a(), str);
                    return;
                }
                d(UMGlobalContext.getAppContext());
                if (e(UMGlobalContext.getAppContext()).equalsIgnoreCase(str2)) {
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "local S2 != iuccS2, send FETCH_NEW_CONFIG msg.");
                this.k = String.valueOf(j2) + "@" + str2;
                c.a(UMGlobalContext.getAppContext(), 101, a(), str);
            }
        } catch (Throwable unused) {
        }
    }

    private void a(boolean z) {
        try {
            SharedPreferences sharedPreferencesA = av.a(UMGlobalContext.getAppContext());
            if (sharedPreferencesA != null) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesA.edit();
                if (z) {
                    sharedPreferences$EditorEdit.putString(av.g, SdkVersion.MINI_VERSION).commit();
                } else {
                    sharedPreferences$EditorEdit.putString(av.g, "").commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject a(String str, int i2, int i3) {
        d$c d_c;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("tt", str);
            jSONObject.put(a.G, i2);
            jSONObject.put("result", i3);
            if (!this.n.containsKey(a.i) || (d_c = this.n.get(a.i)) == null) {
                return null;
            }
            JSONObject jSONObjectA = ap.a(UMGlobalContext.getAppContext(), d_c.a(), d_c.b());
            JSONObject jSONObjectA2 = ap.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ap.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject a(String str, String str2, String str3, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", j2);
            jSONObject.put("tt", str);
            jSONObject.put("flag", str2);
            jSONObject.put("ss", str3);
            if (z) {
                jSONObject.put("cd", 1);
            } else {
                jSONObject.put("cd", 0);
            }
            JSONObject jSONObjectA = ap.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectA2 = ap.a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectA == null || jSONObjectA2 == null) {
                return null;
            }
            return ap.a(jSONObjectA, jSONObjectA2);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a(o$d o_d) {
        JSONObject jSONObjectA;
        if (o_d == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", "$$_po_stop");
            String strA = o_d.a();
            if (!TextUtils.isEmpty(strA)) {
                jSONObject2.put("sid", strA);
            }
            jSONObject2.put("cls", o_d.b());
            jSONObject2.put("ts", o_d.c());
            jSONArray.put(jSONObject2);
            jSONObject.put("ekv", jSONArray);
            JSONObject jSONObjectA2 = ap.a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            if (jSONObjectA2 == null || (jSONObjectA = ap.a(jSONObjectA2, jSONObject)) == null) {
                return;
            }
            aw.a(new ar(ar.d, jSONObjectA), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    private void a(Context context, String str, JSONObject jSONObject) {
    }
}
