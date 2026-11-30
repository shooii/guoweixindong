package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.maps2d.AMapException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bs {
    private static volatile boolean C = false;
    public static int a = -1;
    public static String b = "";
    public static Context c = null;
    private static String k = "6";
    private static String l = "4";
    private static String m = "9";
    private static String n = "8";
    private static volatile boolean o = true;
    private static Vector<bs$e> p = new Vector<>();
    private static Map<String, Integer> q = new HashMap();
    private static String r = null;
    private static long s = 0;
    public static volatile boolean d = false;
    private static volatile ConcurrentHashMap<String, Long> t = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, Long> u = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, bs$d> v = new ConcurrentHashMap<>(8);
    private static boolean w = false;
    public static int e = 5000;
    public static boolean f = true;
    public static boolean g = false;
    private static int x = 3;
    public static boolean h = true;
    public static boolean i = false;
    private static int y = 3;
    public static boolean j = false;
    private static ConcurrentHashMap<String, Boolean> z = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ArrayList<dj$a> B = new ArrayList<>();
    private static Queue<dj$c> D = new LinkedList();

    /* JADX WARN: Code duplicated, block: B:103:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0217 A[Catch: all -> 0x026a, TryCatch #5 {all -> 0x026a, blocks: (B:106:0x0211, B:108:0x0217, B:110:0x0255, B:112:0x0259, B:114:0x025d, B:116:0x0261, B:118:0x0265, B:123:0x026e), top: B:153:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0255 A[Catch: all -> 0x026a, TryCatch #5 {all -> 0x026a, blocks: (B:106:0x0211, B:108:0x0217, B:110:0x0255, B:112:0x0259, B:114:0x025d, B:116:0x0261, B:118:0x0265, B:123:0x026e), top: B:153:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:153:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    private static void a(Context context, cc ccVar, String str, bs$b bs_b, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        boolean zA;
        Context context2;
        JSONObject jSONObject2;
        boolean zA2;
        boolean zA3;
        boolean zA4;
        int iOptInt;
        boolean zA5;
        int iOptInt2;
        bs$b$a bs_b_a = new bs$b$a();
        bs_b_a.a = false;
        bs_b_a.b = false;
        bs_b.g = bs_b_a;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i2 = 0;
                while (i2 < length) {
                    String str5 = strArrSplit[i2];
                    if (jSONObject.has(str5)) {
                        bs_b.f.putOpt(str5, jSONObject.get(str5));
                    }
                    i2++;
                    strArrSplit = strArrSplit;
                }
            }
        } catch (Throwable th) {
            cp.a(th, "at", "co");
        }
        if (cd.a(jSONObject, "16H")) {
            try {
                bs$b.a(bs_b, a(jSONObject.getJSONObject("16H").optString("able"), false));
            } catch (Throwable th2) {
                cp.a(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (cd.a(jSONObject, "11K")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("11K");
                bs_b_a.a = a(jSONObject3.getString("able"), false);
                if (jSONObject3.has("off")) {
                    bs_b_a.c = jSONObject3.getJSONObject("off");
                }
            } catch (Throwable th3) {
                cp.a(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (cd.a(jSONObject, "145")) {
            try {
                bs_b.a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                cp.a(th4, "AuthConfigManager", "load 145");
            }
        }
        if (cd.a(jSONObject, "14D")) {
            try {
                bs_b.b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                cp.a(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (cd.a(jSONObject, "151")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("151");
                bs$b$b bs_b_b = new bs$b$b();
                if (jSONObject4 != null) {
                    bs_b_b.a = a(jSONObject4.optString("able"), false);
                }
                bs_b.h = bs_b_b;
            } catch (Throwable th6) {
                cp.a(th6, "AuthConfigManager", "load 151");
            }
        }
        if (cd.a(jSONObject, "17S")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("17S");
                if (jSONObject5 != null && (zA = a(jSONObject5.optString("able"), false)) != o) {
                    o = zA;
                    if (context != null) {
                        SharedPreferences$Editor sharedPreferences$EditorA = cv.a(context, "open_common");
                        cv.a(sharedPreferences$EditorA, "a2", zA);
                        cv.a(sharedPreferences$EditorA);
                    }
                }
                if (jSONObject5 != null) {
                    boolean zA6 = a(jSONObject5.optString("static_enable"), true);
                    boolean zA7 = a(jSONObject5.optString("static_ip_direct_enable"), false);
                    int iOptInt3 = jSONObject5.optInt("static_timeout", 5) * 1000;
                    int iOptInt4 = jSONObject5.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zA8 = a(jSONObject5.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zA9 = a(jSONObject5.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt5 = jSONObject5.optInt("bgp_retry", 3);
                                boolean zA10 = a(jSONObject5.optString("perf_data_upload_enable"), false);
                                if (zA6 != f || zA7 != g || iOptInt3 != e || iOptInt4 != x || zA8 != h || zA9 != i || iOptInt5 != y || zA10 != j) {
                                    f = zA6;
                                    g = zA7;
                                    e = iOptInt3;
                                    x = iOptInt4;
                                    h = zA8;
                                    i = zA9;
                                    y = iOptInt5;
                                    j = zA10;
                                    if (context != null) {
                                        SharedPreferences$Editor sharedPreferences$EditorA2 = cv.a(context, "open_common");
                                        cv.a(sharedPreferences$EditorA2, "a13", zA6);
                                        cv.a(sharedPreferences$EditorA2, "a6", zA8);
                                        cv.a(sharedPreferences$EditorA2, "a7", zA7);
                                        cv.a(sharedPreferences$EditorA2, "a8", iOptInt3);
                                        cv.a(sharedPreferences$EditorA2, "a9", iOptInt4);
                                        cv.a(sharedPreferences$EditorA2, "a10", zA9);
                                        cv.a(sharedPreferences$EditorA2, "a11", iOptInt5);
                                        cv.a(sharedPreferences$EditorA2, "a12", zA10);
                                        cv.a(sharedPreferences$EditorA2);
                                    }
                                }
                                dj.a();
                                dj.a();
                                dj.a();
                                dj.a();
                                dj.a();
                            } catch (Throwable th7) {
                                th = th7;
                                cp.a(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            cp.a(th, "AuthConfigManager", "load 17S");
                            if (cd.a(jSONObject, "15K")) {
                                try {
                                    jSONObject2 = jSONObject.getJSONObject("15K");
                                    if (jSONObject2 != null) {
                                        zA2 = a(jSONObject2.optString("ucf"), bs$f.a);
                                        zA3 = a(jSONObject2.optString("fsv2"), bs$f.b);
                                        zA4 = a(jSONObject2.optString("usc"), bs$f.c);
                                        String str6 = str4;
                                        iOptInt = jSONObject2.optInt(str6, bs$f.d);
                                        String str7 = str3;
                                        zA5 = a(jSONObject2.optString(str7), bs$f.e);
                                        String str8 = str2;
                                        iOptInt2 = jSONObject2.optInt(str8, bs$f.f);
                                        if (zA2 != bs$f.a) {
                                        }
                                        bs$f.a = zA2;
                                        bs$f.b = zA3;
                                        bs$f.c = zA4;
                                        bs$f.d = iOptInt;
                                        bs$f.e = zA5;
                                        bs$f.f = iOptInt2;
                                        context2 = context;
                                        try {
                                            SharedPreferences$Editor sharedPreferences$EditorA3 = cv.a(context2, "open_common");
                                            cv.a(sharedPreferences$EditorA3, "ucf", bs$f.a);
                                            cv.a(sharedPreferences$EditorA3, "fsv2", bs$f.b);
                                            cv.a(sharedPreferences$EditorA3, "usc", bs$f.c);
                                            cv.a(sharedPreferences$EditorA3, str6, bs$f.d);
                                            cv.a(sharedPreferences$EditorA3, str7, bs$f.e);
                                            cv.a(sharedPreferences$EditorA3, str8, bs$f.f);
                                            cv.a(sharedPreferences$EditorA3);
                                        } catch (Throwable unused) {
                                        }
                                    } else {
                                        context2 = context;
                                    }
                                } catch (Throwable th9) {
                                    context2 = context;
                                    cp.a(th9, "AuthConfigManager", "load 15K");
                                }
                            } else {
                                context2 = context;
                            }
                            if (cd.a(jSONObject, "183")) {
                                try {
                                    di.a(ccVar, jSONObject.getJSONObject("183"));
                                } catch (Throwable th10) {
                                    cp.a(th10, "AuthConfigManager", "load 183");
                                }
                            }
                            if (cd.a(jSONObject, "17I")) {
                                try {
                                    JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                                    boolean zA11 = a(jSONObject6.optString("na"), false);
                                    boolean zA12 = a(jSONObject6.optString("aa"), false);
                                    cm.d = zA11;
                                    cm.e = zA12;
                                    SharedPreferences$Editor sharedPreferences$EditorA4 = cv.a(context2, "open_common");
                                    cv.a(sharedPreferences$EditorA4, "a4", zA11);
                                    cv.a(sharedPreferences$EditorA4, "a5", zA12);
                                    cv.a(sharedPreferences$EditorA4);
                                } catch (Throwable th11) {
                                    cp.a(th11, "AuthConfigManager", "load 17I");
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        str3 = "ust";
                        str4 = "umv";
                        cp.a(th, "AuthConfigManager", "load 17S");
                        if (cd.a(jSONObject, "15K")) {
                            jSONObject2 = jSONObject.getJSONObject("15K");
                            if (jSONObject2 != null) {
                                zA2 = a(jSONObject2.optString("ucf"), bs$f.a);
                                zA3 = a(jSONObject2.optString("fsv2"), bs$f.b);
                                zA4 = a(jSONObject2.optString("usc"), bs$f.c);
                                String str9 = str4;
                                iOptInt = jSONObject2.optInt(str9, bs$f.d);
                                String str10 = str3;
                                zA5 = a(jSONObject2.optString(str10), bs$f.e);
                                String str11 = str2;
                                iOptInt2 = jSONObject2.optInt(str11, bs$f.f);
                                if (zA2 != bs$f.a) {
                                }
                                bs$f.a = zA2;
                                bs$f.b = zA3;
                                bs$f.c = zA4;
                                bs$f.d = iOptInt;
                                bs$f.e = zA5;
                                bs$f.f = iOptInt2;
                                context2 = context;
                                SharedPreferences$Editor sharedPreferences$EditorA5 = cv.a(context2, "open_common");
                                cv.a(sharedPreferences$EditorA5, "ucf", bs$f.a);
                                cv.a(sharedPreferences$EditorA5, "fsv2", bs$f.b);
                                cv.a(sharedPreferences$EditorA5, "usc", bs$f.c);
                                cv.a(sharedPreferences$EditorA5, str9, bs$f.d);
                                cv.a(sharedPreferences$EditorA5, str10, bs$f.e);
                                cv.a(sharedPreferences$EditorA5, str11, bs$f.f);
                                cv.a(sharedPreferences$EditorA5);
                            } else {
                                context2 = context;
                            }
                        } else {
                            context2 = context;
                        }
                        if (cd.a(jSONObject, "183")) {
                            di.a(ccVar, jSONObject.getJSONObject("183"));
                        }
                        if (cd.a(jSONObject, "17I")) {
                            JSONObject jSONObject7 = jSONObject.getJSONObject("17I");
                            boolean zA13 = a(jSONObject7.optString("na"), false);
                            boolean zA14 = a(jSONObject7.optString("aa"), false);
                            cm.d = zA13;
                            cm.e = zA14;
                            SharedPreferences$Editor sharedPreferences$EditorA6 = cv.a(context2, "open_common");
                            cv.a(sharedPreferences$EditorA6, "a4", zA13);
                            cv.a(sharedPreferences$EditorA6, "a5", zA14);
                            cv.a(sharedPreferences$EditorA6);
                        }
                    }
                } else {
                    str2 = "ustv";
                    str3 = "ust";
                    str4 = "umv";
                }
            } catch (Throwable th13) {
                th = th13;
                str2 = "ustv";
            }
        } else {
            str2 = "ustv";
            str3 = "ust";
            str4 = "umv";
        }
        if (cd.a(jSONObject, "15K")) {
            jSONObject2 = jSONObject.getJSONObject("15K");
            if (jSONObject2 != null) {
                zA2 = a(jSONObject2.optString("ucf"), bs$f.a);
                zA3 = a(jSONObject2.optString("fsv2"), bs$f.b);
                zA4 = a(jSONObject2.optString("usc"), bs$f.c);
                String str12 = str4;
                iOptInt = jSONObject2.optInt(str12, bs$f.d);
                String str13 = str3;
                zA5 = a(jSONObject2.optString(str13), bs$f.e);
                String str14 = str2;
                iOptInt2 = jSONObject2.optInt(str14, bs$f.f);
                if (zA2 != bs$f.a && zA3 == bs$f.b && zA4 == bs$f.c && iOptInt == bs$f.d && zA5 == bs$f.e && iOptInt2 == bs$f.d) {
                    context2 = context;
                } else {
                    bs$f.a = zA2;
                    bs$f.b = zA3;
                    bs$f.c = zA4;
                    bs$f.d = iOptInt;
                    bs$f.e = zA5;
                    bs$f.f = iOptInt2;
                    context2 = context;
                    SharedPreferences$Editor sharedPreferences$EditorA7 = cv.a(context2, "open_common");
                    cv.a(sharedPreferences$EditorA7, "ucf", bs$f.a);
                    cv.a(sharedPreferences$EditorA7, "fsv2", bs$f.b);
                    cv.a(sharedPreferences$EditorA7, "usc", bs$f.c);
                    cv.a(sharedPreferences$EditorA7, str12, bs$f.d);
                    cv.a(sharedPreferences$EditorA7, str13, bs$f.e);
                    cv.a(sharedPreferences$EditorA7, str14, bs$f.f);
                    cv.a(sharedPreferences$EditorA7);
                }
            } else {
                context2 = context;
            }
        } else {
            context2 = context;
        }
        if (cd.a(jSONObject, "183")) {
            di.a(ccVar, jSONObject.getJSONObject("183"));
        }
        if (cd.a(jSONObject, "17I")) {
            JSONObject jSONObject8 = jSONObject.getJSONObject("17I");
            boolean zA15 = a(jSONObject8.optString("na"), false);
            boolean zA16 = a(jSONObject8.optString("aa"), false);
            cm.d = zA15;
            cm.e = zA16;
            SharedPreferences$Editor sharedPreferences$EditorA8 = cv.a(context2, "open_common");
            cv.a(sharedPreferences$EditorA8, "a4", zA15);
            cv.a(sharedPreferences$EditorA8, "a5", zA16);
            cv.a(sharedPreferences$EditorA8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e3 A[Catch: all -> 0x01f1, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ea A[Catch: all -> 0x01f1, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fc A[Catch: all -> 0x01f1, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x020e A[Catch: all -> 0x01f1, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x021c A[Catch: all -> 0x01f1, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0230 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x023b A[Catch: all -> 0x0242, TRY_LEAVE, TryCatch #13 {all -> 0x0242, blocks: (B:128:0x0235, B:130:0x023b), top: B:150:0x0235, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0251 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #6 {all -> 0x01f1, blocks: (B:105:0x01d8, B:107:0x01e3, B:109:0x01ea, B:136:0x024b, B:138:0x0251, B:135:0x0247, B:117:0x01fc, B:118:0x0200, B:120:0x020e, B:121:0x0214, B:123:0x021c, B:124:0x0220, B:126:0x0230, B:128:0x0235, B:130:0x023b), top: B:149:0x01d8, inners: #13 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0275 A[Catch: all -> 0x0287, TryCatch #16 {all -> 0x0287, blocks: (B:139:0x0258, B:141:0x0275, B:142:0x027c), top: B:153:0x0258 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x027c A[Catch: all -> 0x0287, TRY_LEAVE, TryCatch #16 {all -> 0x0287, blocks: (B:139:0x0258, B:141:0x0275, B:142:0x027c), top: B:153:0x0258 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v32 */
    /* JADX WARN: Type inference failed for: r17v33 */
    /* JADX WARN: Type inference failed for: r17v34 */
    /* JADX WARN: Type inference failed for: r17v35 */
    /* JADX WARN: Type inference failed for: r17v36 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v38 */
    /* JADX WARN: Type inference failed for: r17v39 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v40 */
    /* JADX WARN: Type inference failed for: r17v41 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.json.JSONObject] */
    private static bs$b b(Context context, cc ccVar, String str, String str2, String str3, String str4) {
        cc ccVar2;
        String str5;
        ?? IsEmpty;
        String string;
        dn dnVarA;
        byte[] bArr;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r110;
        String str6;
        String str7;
        ?? jSONObject;
        int i2;
        String str8;
        String str9;
        cc ccVar3;
        ?? r2;
        String str10;
        JSONObject jSONObject2;
        boolean zA;
        Object obj;
        List<String> list;
        bs$b bs_b = new bs$b();
        bs_b.f = new JSONObject();
        if (context != null) {
            c = context.getApplicationContext();
        }
        d();
        Context context2 = null;
        String strA = null;
        try {
            a(ccVar);
            new dg();
            IsEmpty = TextUtils.isEmpty(str);
            try {
                if (IsEmpty == 0) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        try {
                            sb.append(str);
                            sb.append(";15K;16H;17I;17S;183");
                            string = sb.toString();
                        } catch (bq e2) {
                            e = e2;
                            throw e;
                        } catch (Throwable unused) {
                            throw new bq(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (bq e3) {
                        e = e3;
                    } catch (Throwable unused2) {
                    }
                } else {
                    string = str;
                }
                try {
                    d(context);
                    str5 = "result";
                    context2 = context;
                    try {
                        ccVar2 = ccVar;
                        try {
                            dnVarA = dg.a(new bs$c(context2, ccVar, string, str2, str3, str4));
                            if (IsEmpty == 0) {
                                if (dnVarA != null) {
                                    try {
                                        bArr = dnVarA.a;
                                        try {
                                            Map<String, List<String>> map = dnVarA.b;
                                            if (map == null || !map.containsKey("lct") || (list = map.get("lct")) == null || list.size() <= 0) {
                                                obj = "ver";
                                            } else {
                                                String str11 = list.get(0);
                                                if (TextUtils.isEmpty(str11)) {
                                                    obj = "ver";
                                                } else {
                                                    obj = "ver";
                                                    try {
                                                        long jLongValue = Long.valueOf(str11).longValue();
                                                        bs_b.e = jLongValue;
                                                        obj = obj;
                                                        if (ccVar2 != null) {
                                                            obj = obj;
                                                            if (jLongValue != 0) {
                                                                String strB = ccVar2.b();
                                                                obj = obj;
                                                                if (!TextUtils.isEmpty(strB)) {
                                                                    b(strB, bs_b.e);
                                                                    obj = obj;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        try {
                                                            cs.c(th, "at", "lct");
                                                            obj = obj;
                                                        } catch (bq e4) {
                                                            e = e4;
                                                            r19 = obj;
                                                            bs_b.c = e.a();
                                                            a(context2, ccVar2, e.a());
                                                            cs.a(ccVar2, "/v3/iasdkauth", e);
                                                            r110 = r19;
                                                        } catch (IllegalBlockSizeException e5) {
                                                            e = e5;
                                                            r18 = obj;
                                                            a(context2, ccVar2, e);
                                                            r110 = r18;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            r17 = obj;
                                                            cs.c(th, "at", "lc");
                                                            a(context2, ccVar2, th);
                                                            r110 = r17;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            obj = "ver";
                                        }
                                    } catch (bq e6) {
                                        e = e6;
                                        r19 = "ver";
                                        bArr = null;
                                        bs_b.c = e.a();
                                        a(context2, ccVar2, e.a());
                                        cs.a(ccVar2, "/v3/iasdkauth", e);
                                        r110 = r19;
                                    } catch (IllegalBlockSizeException e7) {
                                        e = e7;
                                        r18 = "ver";
                                        bArr = null;
                                        a(context2, ccVar2, e);
                                        r110 = r18;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r17 = "ver";
                                        bArr = null;
                                        cs.c(th, "at", "lc");
                                        a(context2, ccVar2, th);
                                        r110 = r17;
                                    }
                                } else {
                                    obj = "ver";
                                    bArr = null;
                                }
                                byte[] bArr2 = new byte[16];
                                byte[] bArr3 = new byte[bArr.length - 16];
                                System.arraycopy(bArr, 0, bArr2, 0, 16);
                                System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
                                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, cd.c("EQUVT"));
                                Cipher cipher = Cipher.getInstance(cd.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
                                cipher.init(2, secretKeySpec, new IvParameterSpec(cd.c()));
                                strA = cd.a(cipher.doFinal(bArr3));
                                r110 = obj;
                                str6 = string;
                                if (bArr != null) {
                                    if (TextUtils.isEmpty(strA)) {
                                        strA = cd.a(bArr);
                                    }
                                    str7 = strA;
                                    if (TextUtils.isEmpty(str7)) {
                                        a(context2, ccVar2, "result is null");
                                    }
                                    try {
                                        jSONObject = new JSONObject(str7);
                                        if (jSONObject.has("status")) {
                                            i2 = jSONObject.getInt("status");
                                            try {
                                                if (i2 == 1) {
                                                    a = 1;
                                                } else {
                                                    if (i2 == 0) {
                                                        str8 = "authcsid";
                                                        str9 = "authgsid";
                                                        if (dnVarA != null) {
                                                            str8 = dnVarA.c;
                                                            str9 = dnVarA.d;
                                                        }
                                                        String str12 = str8;
                                                        cd.a(context2, str12, str9, jSONObject);
                                                        a = 0;
                                                        if (jSONObject.has("info")) {
                                                            b = jSONObject.getString("info");
                                                        }
                                                        ccVar3 = ccVar;
                                                        cs.a(ccVar3, "/v3/iasdkauth", b, str9, str12, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                                        if (a == 0) {
                                                            bs_b.c = b;
                                                        }
                                                    }
                                                    r2 = r110;
                                                    if (jSONObject.has(r2)) {
                                                        bs_b.d = jSONObject.getInt(r2);
                                                    }
                                                    str10 = str5;
                                                    if (cd.a((JSONObject) jSONObject, str10)) {
                                                        JSONObject jSONObject3 = jSONObject.getJSONObject(str10);
                                                        a(context2, ccVar3, str6, bs_b, jSONObject3);
                                                        try {
                                                            jSONObject2 = jSONObject3.getJSONObject("15K");
                                                            zA = a(jSONObject2.optString("isTargetAble"), false);
                                                            if (a(jSONObject2.optString("able"), false)) {
                                                                bx.a().a(context2, zA);
                                                            } else {
                                                                bx.a();
                                                                bx.b(context2);
                                                            }
                                                        } catch (Throwable unused3) {
                                                        }
                                                    }
                                                }
                                                if (jSONObject.has(r2)) {
                                                    bs_b.d = jSONObject.getInt(r2);
                                                }
                                            } catch (Throwable th5) {
                                                cp.a(th5, "at", "lc");
                                            }
                                            ccVar3 = ccVar2;
                                            r2 = r110;
                                            str10 = str5;
                                            if (cd.a((JSONObject) jSONObject, str10)) {
                                                JSONObject jSONObject4 = jSONObject.getJSONObject(str10);
                                                a(context2, ccVar3, str6, bs_b, jSONObject4);
                                                jSONObject2 = jSONObject4.getJSONObject("15K");
                                                zA = a(jSONObject2.optString("isTargetAble"), false);
                                                if (a(jSONObject2.optString("able"), false)) {
                                                    bx.a();
                                                    bx.b(context2);
                                                } else {
                                                    bx.a().a(context2, zA);
                                                }
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        cp.a(th6, "at", "lc");
                                    }
                                }
                            }
                        } catch (bq e8) {
                            e = e8;
                            throw e;
                        } catch (Throwable unused4) {
                            throw new bq(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (bq e9) {
                        e = e9;
                    } catch (Throwable unused5) {
                    }
                } catch (bq e10) {
                    e = e10;
                } catch (Throwable unused6) {
                }
            } catch (bq e11) {
                e = e11;
                string = str;
                dnVarA = null;
                bArr = null;
                r19 = IsEmpty;
                bs_b.c = e.a();
                a(context2, ccVar2, e.a());
                cs.a(ccVar2, "/v3/iasdkauth", e);
                r110 = r19;
                str6 = string;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strA)) {
                        strA = cd.a(bArr);
                    }
                    str7 = strA;
                    if (TextUtils.isEmpty(str7)) {
                        a(context2, ccVar2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has("status")) {
                        i2 = jSONObject.getInt("status");
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (dnVarA != null) {
                                    str8 = dnVarA.c;
                                    str9 = dnVarA.d;
                                }
                                String str13 = str8;
                                cd.a(context2, str13, str9, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                ccVar3 = ccVar;
                                cs.a(ccVar3, "/v3/iasdkauth", b, str9, str13, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                if (a == 0) {
                                    bs_b.c = b;
                                }
                            }
                            r2 = r110;
                            if (jSONObject.has(r2)) {
                                bs_b.d = jSONObject.getInt(r2);
                            }
                            str10 = str5;
                            if (cd.a((JSONObject) jSONObject, str10)) {
                                JSONObject jSONObject5 = jSONObject.getJSONObject(str10);
                                a(context2, ccVar3, str6, bs_b, jSONObject5);
                                jSONObject2 = jSONObject5.getJSONObject("15K");
                                zA = a(jSONObject2.optString("isTargetAble"), false);
                                if (a(jSONObject2.optString("able"), false)) {
                                    bx.a();
                                    bx.b(context2);
                                } else {
                                    bx.a().a(context2, zA);
                                }
                            }
                        }
                        ccVar3 = ccVar2;
                        r2 = r110;
                        if (jSONObject.has(r2)) {
                            bs_b.d = jSONObject.getInt(r2);
                        }
                        str10 = str5;
                        if (cd.a((JSONObject) jSONObject, str10)) {
                            JSONObject jSONObject6 = jSONObject.getJSONObject(str10);
                            a(context2, ccVar3, str6, bs_b, jSONObject6);
                            jSONObject2 = jSONObject6.getJSONObject("15K");
                            zA = a(jSONObject2.optString("isTargetAble"), false);
                            if (a(jSONObject2.optString("able"), false)) {
                                bx.a();
                                bx.b(context2);
                            } else {
                                bx.a().a(context2, zA);
                            }
                        }
                    }
                }
                return bs_b;
            } catch (IllegalBlockSizeException e12) {
                e = e12;
                string = str;
                dnVarA = null;
                bArr = null;
                r18 = IsEmpty;
                a(context2, ccVar2, e);
                r110 = r18;
                str6 = string;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strA)) {
                        strA = cd.a(bArr);
                    }
                    str7 = strA;
                    if (TextUtils.isEmpty(str7)) {
                        a(context2, ccVar2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has("status")) {
                        i2 = jSONObject.getInt("status");
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (dnVarA != null) {
                                    str8 = dnVarA.c;
                                    str9 = dnVarA.d;
                                }
                                String str14 = str8;
                                cd.a(context2, str14, str9, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                ccVar3 = ccVar;
                                cs.a(ccVar3, "/v3/iasdkauth", b, str9, str14, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                if (a == 0) {
                                    bs_b.c = b;
                                }
                            }
                            r2 = r110;
                            if (jSONObject.has(r2)) {
                                bs_b.d = jSONObject.getInt(r2);
                            }
                            str10 = str5;
                            if (cd.a((JSONObject) jSONObject, str10)) {
                                JSONObject jSONObject7 = jSONObject.getJSONObject(str10);
                                a(context2, ccVar3, str6, bs_b, jSONObject7);
                                jSONObject2 = jSONObject7.getJSONObject("15K");
                                zA = a(jSONObject2.optString("isTargetAble"), false);
                                if (a(jSONObject2.optString("able"), false)) {
                                    bx.a();
                                    bx.b(context2);
                                } else {
                                    bx.a().a(context2, zA);
                                }
                            }
                        }
                        ccVar3 = ccVar2;
                        r2 = r110;
                        if (jSONObject.has(r2)) {
                            bs_b.d = jSONObject.getInt(r2);
                        }
                        str10 = str5;
                        if (cd.a((JSONObject) jSONObject, str10)) {
                            JSONObject jSONObject8 = jSONObject.getJSONObject(str10);
                            a(context2, ccVar3, str6, bs_b, jSONObject8);
                            jSONObject2 = jSONObject8.getJSONObject("15K");
                            zA = a(jSONObject2.optString("isTargetAble"), false);
                            if (a(jSONObject2.optString("able"), false)) {
                                bx.a();
                                bx.b(context2);
                            } else {
                                bx.a().a(context2, zA);
                            }
                        }
                    }
                }
                return bs_b;
            } catch (Throwable th7) {
                th = th7;
                string = str;
                dnVarA = null;
                bArr = null;
                r17 = IsEmpty;
                cs.c(th, "at", "lc");
                a(context2, ccVar2, th);
                r110 = r17;
                str6 = string;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strA)) {
                        strA = cd.a(bArr);
                    }
                    str7 = strA;
                    if (TextUtils.isEmpty(str7)) {
                        a(context2, ccVar2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has("status")) {
                        i2 = jSONObject.getInt("status");
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (dnVarA != null) {
                                    str8 = dnVarA.c;
                                    str9 = dnVarA.d;
                                }
                                String str15 = str8;
                                cd.a(context2, str15, str9, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                ccVar3 = ccVar;
                                cs.a(ccVar3, "/v3/iasdkauth", b, str9, str15, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                if (a == 0) {
                                    bs_b.c = b;
                                }
                            }
                            r2 = r110;
                            if (jSONObject.has(r2)) {
                                bs_b.d = jSONObject.getInt(r2);
                            }
                            str10 = str5;
                            if (cd.a((JSONObject) jSONObject, str10)) {
                                JSONObject jSONObject9 = jSONObject.getJSONObject(str10);
                                a(context2, ccVar3, str6, bs_b, jSONObject9);
                                jSONObject2 = jSONObject9.getJSONObject("15K");
                                zA = a(jSONObject2.optString("isTargetAble"), false);
                                if (a(jSONObject2.optString("able"), false)) {
                                    bx.a();
                                    bx.b(context2);
                                } else {
                                    bx.a().a(context2, zA);
                                }
                            }
                        }
                        ccVar3 = ccVar2;
                        r2 = r110;
                        if (jSONObject.has(r2)) {
                            bs_b.d = jSONObject.getInt(r2);
                        }
                        str10 = str5;
                        if (cd.a((JSONObject) jSONObject, str10)) {
                            JSONObject jSONObject10 = jSONObject.getJSONObject(str10);
                            a(context2, ccVar3, str6, bs_b, jSONObject10);
                            jSONObject2 = jSONObject10.getJSONObject("15K");
                            zA = a(jSONObject2.optString("isTargetAble"), false);
                            if (a(jSONObject2.optString("able"), false)) {
                                bx.a();
                                bx.b(context2);
                            } else {
                                bx.a().a(context2, zA);
                            }
                        }
                    }
                }
                return bs_b;
            }
        } catch (bq e13) {
            e = e13;
            context2 = context;
            ccVar2 = ccVar;
            str5 = "result";
            IsEmpty = "ver";
        } catch (IllegalBlockSizeException e14) {
            e = e14;
            context2 = context;
            ccVar2 = ccVar;
            str5 = "result";
            IsEmpty = "ver";
        } catch (Throwable th8) {
            th = th8;
            context2 = context;
            ccVar2 = ccVar;
            str5 = "result";
            IsEmpty = "ver";
        }
        return bs_b;
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        f = cv.a(context, "open_common", "a13", true);
        h = cv.a(context, "open_common", "a6", true);
        g = cv.a(context, "open_common", "a7", false);
        e = cv.a(context, "open_common", "a8", 5000);
        x = cv.a(context, "open_common", "a9", 3);
        i = cv.a(context, "open_common", "a10", false);
        y = cv.a(context, "open_common", "a11", 3);
        j = cv.a(context, "open_common", "a12", false);
    }

    public static void d() {
        if (d) {
            return;
        }
        try {
            Context context = c;
            if (context == null) {
                return;
            }
            d = true;
            bx.a().a(context);
            b(context);
            c(context);
            bs$f.a = cv.a(context, "open_common", "ucf", bs$f.a);
            bs$f.b = cv.a(context, "open_common", "fsv2", bs$f.b);
            bs$f.c = cv.a(context, "open_common", "usc", bs$f.c);
            bs$f.d = cv.a(context, "open_common", "umv", bs$f.d);
            bs$f.e = cv.a(context, "open_common", "ust", bs$f.e);
            bs$f.f = cv.a(context, "open_common", "ustv", bs$f.f);
        } catch (Throwable unused) {
        }
    }

    public static boolean e(String str) {
        Context context;
        bs$e bs_eA;
        try {
            return !TextUtils.isEmpty(str) && i && A.get(str) == null && ((context = c) == null || (bs_eA = a(context, b(str, "a15"), "open_common")) == null || bs_eA.a() < y);
        } catch (Throwable unused) {
        }
    }

    public static dj$c f() {
        synchronized (D) {
            try {
                dj$c dj_cPoll = D.poll();
                if (dj_cPoll != null) {
                    return dj_cPoll;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ ConcurrentHashMap g() {
        return v;
    }

    private static void h() {
        try {
            Context context = c;
            if (context != null) {
                String strP = bv.p(context);
                if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(strP) && r.equals(strP) && System.currentTimeMillis() - s < JConstants.MIN) {
                    return;
                }
                if (!TextUtils.isEmpty(strP)) {
                    r = strP;
                }
            } else if (System.currentTimeMillis() - s < 10000) {
                return;
            }
            s = System.currentTimeMillis();
            q.clear();
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = list.get(i2);
                i2++;
                NetworkInterface networkInterface = (NetworkInterface) obj;
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        InetAddress address = it.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!a((Inet6Address) address)) {
                                i3 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !inet4Address.getHostAddress().startsWith(cd.c("FMTkyLjE2OC40My4"))) {
                                i3 |= 1;
                            }
                        }
                    }
                    if (i3 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            q.put("WIFI", Integer.valueOf(i3));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            q.put("MOBILE", Integer.valueOf(i3));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            cp.a(th, "at", "ipstack");
        }
    }

    private static boolean i() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strP = bv.p(context);
        return (TextUtils.isEmpty(strP) || (num = q.get(strP.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static dj$a e() {
        if (C) {
            return null;
        }
        synchronized (B) {
            try {
                if (C) {
                    return null;
                }
                Collections.sort(B);
                if (B.size() <= 0) {
                    return null;
                }
                dj$a dj_aA = B.get(0).a();
                C = true;
                return dj_aA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c() {
        try {
            bs$e bs_eA = a(c, "IPV6_CONFIG_NAME", "open_common");
            String strA = cd.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strA.equals(bs$e.a(bs_eA))) {
                bs_eA.a(strA);
                bs$e.b(bs_eA).set(0);
            }
            bs$e.b(bs_eA).incrementAndGet();
            a(c, "IPV6_CONFIG_NAME", "open_common", bs_eA);
        } catch (Throwable unused) {
        }
    }

    public static synchronized long c(String str) {
        try {
            if (t == null) {
                t = new ConcurrentHashMap<>(8);
            }
            if (t.containsKey(str)) {
                return t.get(str).longValue();
            }
        } catch (Throwable th) {
            cp.a(th, "at", "glcut");
        }
        return 0L;
    }

    public static void c(dj$c dj_c) {
        if (dj_c != null && j) {
            synchronized (D) {
                D.offer(dj_c);
                dj.a();
            }
        }
    }

    private static void d(Context context) {
        try {
            if (w) {
                return;
            }
            cm.d = cv.a(context, "open_common", "a4", true);
            cm.e = cv.a(context, "open_common", "a5", true);
            w = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean d(String str) {
        Context context;
        bs$e bs_eA;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            return f && z.get(str) == null && ((context = c) == null || (bs_eA = a(context, b(str, "a14"), "open_common")) == null || bs_eA.a() < x);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean b() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strP = bv.p(context);
        return (TextUtils.isEmpty(strP) || (num = q.get(strP.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    private static void b(Context context) {
        if (context == null) {
            return;
        }
        o = cv.a(context, "open_common", "a2", true);
    }

    public static synchronized void b(String str, boolean z2) {
        a(str, z2, (String) null, (String) null, (String) null);
    }

    public static synchronized void b(String str) {
        if (u == null) {
            return;
        }
        if (u.containsKey(str)) {
            u.remove(str);
        }
    }

    private static synchronized void b(String str, long j2) {
        try {
            if (v != null && v.containsKey(str)) {
                if (t == null) {
                    t = new ConcurrentHashMap<>(8);
                }
                t.put(str, Long.valueOf(j2));
                Context context = c;
                if (context != null) {
                    SharedPreferences$Editor sharedPreferences$EditorA = cv.a(context, "open_common");
                    cv.a(sharedPreferences$EditorA, str, j2);
                    cv.a(sharedPreferences$EditorA);
                }
            }
        } catch (Throwable th) {
            cp.a(th, "at", "ucut");
        }
    }

    private static String b(String str, String str2) {
        return str2 + "_" + bz.a(str.getBytes());
    }

    public static void b(dj$c dj_c) {
        synchronized (B) {
            boolean z2 = false;
            for (int i2 = 0; i2 < B.size(); i2++) {
                try {
                    dj$a dj_a = B.get(i2);
                    if (dj_c.c.equals(dj_a.b) && dj_c.d.equals(dj_a.e)) {
                        int i3 = dj_c.m;
                        int i4 = dj_a.f;
                        if (i3 == i4) {
                            z2 = true;
                            if (i4 == 1) {
                                dj_a.i = ((((long) dj_a.j.get()) * dj_a.i) + dj_c.f) / ((long) (dj_a.j.get() + 1));
                            }
                            dj_a.j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                B.add(new dj$a(dj_c));
            }
            dj.a();
        }
    }

    public static bs$b a(Context context, cc ccVar, String str, String str2, String str3, String str4) {
        return b(context, ccVar, str, str2, str3, str4);
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    public static boolean a(String str, boolean z2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = URLDecoder.decode(str).split("/");
                return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
            }
        } catch (Throwable unused) {
        }
        return z2;
    }

    private static void a(Context context, cc ccVar, Throwable th) {
        a(context, ccVar, th.getMessage());
    }

    public static void a(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z2));
        int iN = bv.n(c);
        String str2 = WakedResultReceiver.CONTEXT_KEY;
        map.put("ant", iN == 0 ? "0" : WakedResultReceiver.CONTEXT_KEY);
        if (z4) {
            map.put("type", z2 ? m : n);
        } else {
            map.put("type", z2 ? k : l);
        }
        if (z3) {
            str2 = "0";
        }
        map.put("status", str2);
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ds dsVar = new ds(c, "core", "2.0", "O002");
            dsVar.a(string);
            dt.a(dsVar, c);
        } catch (bq unused) {
        }
    }

    public static void a(dj$c dj_c) {
        if (dj_c == null || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", dj_c.c);
        map.put("hostname", dj_c.e);
        map.put("path", dj_c.d);
        map.put("csid", dj_c.a);
        map.put("degrade", String.valueOf(dj_c.b.a()));
        map.put("errorcode", String.valueOf(dj_c.m));
        map.put("errorsubcode", String.valueOf(dj_c.n));
        map.put("connecttime", String.valueOf(dj_c.h));
        map.put("writetime", String.valueOf(dj_c.i));
        map.put("readtime", String.valueOf(dj_c.j));
        map.put("datasize", String.valueOf(dj_c.l));
        map.put("totaltime", String.valueOf(dj_c.f));
        String string = new JSONObject(map).toString();
        "--埋点--".concat(String.valueOf(string));
        dj.a();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ds dsVar = new ds(c, "core", "2.0", "O008");
            dsVar.a(string);
            dt.a(dsVar, c);
        } catch (bq unused) {
        }
    }

    private static void a(Context context, cc ccVar, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", WakedResultReceiver.CONTEXT_KEY);
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", ccVar.b());
        map.put("amap_sdk_version", ccVar.d());
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ds dsVar = new ds(context, "core", "2.0", "O001");
            dsVar.a(string);
            dt.a(dsVar, context);
        } catch (bq unused) {
        }
    }

    public static boolean a() {
        bs$e bs_eA;
        if (c != null) {
            h();
            if (!b()) {
                return false;
            }
            if (i()) {
                return true;
            }
        }
        return o && (bs_eA = a(c, "IPV6_CONFIG_NAME", "open_common")) != null && bs_eA.a() < 5;
    }

    private static boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    private static void a(Context context, String str, String str2, bs$e bs_e) {
        if (bs_e == null || TextUtils.isEmpty(bs$e.c(bs_e))) {
            return;
        }
        String strB = bs_e.b();
        if (TextUtils.isEmpty(strB) || context == null) {
            return;
        }
        SharedPreferences$Editor sharedPreferences$EditorA = cv.a(context, str2);
        sharedPreferences$EditorA.putString(str, strB);
        cv.a(sharedPreferences$EditorA);
    }

    public static synchronized void a(Context context, cc ccVar, String str, bs$a bs_a) {
        if (context == null || ccVar == null) {
            return;
        }
        try {
            if (c == null) {
                c = context.getApplicationContext();
            }
            String strB = ccVar.b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            a(ccVar);
            if (v == null) {
                v = new ConcurrentHashMap<>(8);
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (t == null) {
                t = new ConcurrentHashMap<>(8);
            }
            if (!v.containsKey(strB)) {
                bs$d bs_d = new bs$d((byte) 0);
                bs_d.a = ccVar;
                bs_d.b = str;
                bs_d.c = bs_a;
                v.put(strB, bs_d);
                t.put(strB, Long.valueOf(cv.b(c, "open_common", strB)));
                d(c);
            }
        } catch (Throwable th) {
            cp.a(th, "at", "rglc");
        }
    }

    public static synchronized boolean a(String str, long j2) {
        boolean z2 = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (j2 > c(str)) {
                if (SystemClock.elapsedRealtime() - ((u == null || !u.containsKey(str)) ? 0L : u.get(str).longValue()) > 30000) {
                    z2 = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z2;
    }

    public static synchronized void a(String str, boolean z2, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (v == null) {
                return;
            }
            if (v.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z2) {
                    di.a(true, str);
                }
                ek.a().b(new bs$1(str, str2, str3, str4));
            }
        } catch (Throwable th) {
            cp.a(th, "at", "lca");
        }
    }

    public static synchronized boolean a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (v == null) {
                return false;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (v.containsKey(str) && !u.containsKey(str)) {
                u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } catch (Throwable th) {
            cp.a(th, "at", "cslct");
        }
        return false;
    }

    private static void a(cc ccVar) {
        if (ccVar != null) {
            try {
                if (TextUtils.isEmpty(ccVar.b())) {
                    return;
                }
                String strD = ccVar.d();
                if (TextUtils.isEmpty(strD)) {
                    strD = ccVar.c();
                }
                if (TextUtils.isEmpty(strD)) {
                    return;
                }
                cm.a(ccVar.b(), strD);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            dj.a();
            if (f || z2) {
                if ((i || !z2) && !TextUtils.isEmpty(str)) {
                    if (!z2) {
                        if (z.get(str) != null) {
                            return;
                        }
                        z.put(str, Boolean.TRUE);
                        a(b(str, "a14"), "open_common");
                        return;
                    }
                    if (A.get(str) != null) {
                        return;
                    }
                    A.put(str, Boolean.TRUE);
                    a(b(str, "a15"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, String str2) {
        bs$e bs_eA = a(c, str, str2);
        String strA = cd.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strA.equals(bs$e.a(bs_eA))) {
            bs_eA.a(strA);
            bs$e.b(bs_eA).set(0);
        }
        bs$e.b(bs_eA).incrementAndGet();
        a(c, str, str2, bs_eA);
    }

    public static void a(boolean z2, dj$a dj_a) {
        if (!C || dj_a == null) {
            return;
        }
        synchronized (B) {
            if (z2) {
                try {
                    Iterator<dj$a> it = B.iterator();
                    while (it.hasNext()) {
                        dj$a next = it.next();
                        if (next.b.equals(dj_a.b) && next.e.equals(dj_a.e) && next.f == dj_a.f) {
                            if (next.j == dj_a.j) {
                                it.remove();
                                dj.a();
                            } else {
                                next.j.set(next.j.get() - dj_a.j.get());
                                dj.a();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C = false;
            dj.a();
            for (dj$a dj_a2 : B) {
                String str = dj_a2.e;
                Objects.toString(dj_a2.j);
                dj.a();
            }
            dj.a();
        }
    }

    private static synchronized bs$e a(Context context, String str, String str2) {
        bs$e bs_e;
        if (!TextUtils.isEmpty(str)) {
            int i2 = 0;
            while (true) {
                if (i2 >= p.size()) {
                    bs_e = null;
                    break;
                }
                bs_e = p.get(i2);
                if (bs_e != null && str.equals(bs$e.c(bs_e))) {
                    break;
                }
                i2++;
            }
        } else {
            bs_e = null;
            break;
        }
        if (bs_e != null) {
            return bs_e;
        }
        if (context == null) {
            return null;
        }
        bs$e bs_eB = bs$e.b(cv.b(context, str2, str, ""));
        String strA = cd.a(System.currentTimeMillis(), "yyyyMMdd");
        if (bs_eB == null) {
            bs_eB = new bs$e(str, strA, 0);
        }
        if (!strA.equals(bs$e.a(bs_eB))) {
            bs_eB.a(strA);
            bs$e.b(bs_eB).set(0);
        }
        p.add(bs_eB);
        return bs_eB;
    }
}
