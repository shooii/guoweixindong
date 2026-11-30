package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.g;
import com.umeng.commonsdk.statistics.SdkVersion;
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
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class uq5 {
    public static volatile boolean D = false;
    public static int a = -1;
    public static String b = "";
    public static String c = "6";
    public static String d = "4";
    public static String e = "9";
    public static String f = "8";
    public static Context g = null;
    public static volatile boolean h = true;
    public static Vector i = new Vector();
    public static Map j = new HashMap();
    public static String k = null;
    public static long l = 0;
    public static volatile boolean m = false;
    public static volatile ConcurrentHashMap n = new ConcurrentHashMap(8);
    public static volatile ConcurrentHashMap o = new ConcurrentHashMap(8);
    public static volatile ConcurrentHashMap p = new ConcurrentHashMap(8);
    public static boolean q = false;
    public static boolean r = false;
    public static int s = 5000;
    public static boolean t = true;
    public static boolean u = false;
    public static int v = 3;
    public static boolean w = true;
    public static boolean x = false;
    public static int y = 3;
    public static boolean z = false;
    public static ConcurrentHashMap A = new ConcurrentHashMap();
    public static ConcurrentHashMap B = new ConcurrentHashMap();
    public static ArrayList C = new ArrayList();
    public static Queue E = new LinkedList();

    public static er5 A(String str) {
        uq5$e uq5_e = (uq5$e) p.get(str);
        if (uq5_e != null) {
            return uq5_e.a;
        }
        return null;
    }

    public static void B(Context context) {
        if (context == null) {
            return;
        }
        h = gk5.l(context, "open_common", "a2", true);
    }

    public static void C(dl5$c dl5_c) {
        synchronized (C) {
            boolean z2 = false;
            for (int i2 = 0; i2 < C.size(); i2++) {
                try {
                    dl5$a dl5_a = (dl5$a) C.get(i2);
                    if (dl5_c.c.equals(dl5_a.b) && dl5_c.d.equals(dl5_a.e)) {
                        int i3 = dl5_c.m;
                        int i4 = dl5_a.f;
                        if (i3 == i4) {
                            z2 = true;
                            if (i4 == 1) {
                                dl5_a.i = ((((long) dl5_a.j.get()) * dl5_a.i) + dl5_c.f) / ((long) (dl5_a.j.get() + 1));
                            }
                            dl5_a.j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                C.add(new dl5$a(dl5_c));
            }
            dl5.h();
        }
    }

    public static synchronized void D(String str, boolean z2) {
        o(str, z2, null, null, null);
    }

    public static boolean E() {
        Integer num;
        Context context = g;
        if (context == null) {
            return false;
        }
        String strU = wq5.U(context);
        return (TextUtils.isEmpty(strU) || (num = (Integer) j.get(strU.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static String F(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ";15K;16H;17I;1A4;17S;183";
    }

    public static void G(Context context) {
        if (context == null) {
            return;
        }
        t = gk5.l(context, "open_common", "a13", true);
        w = gk5.l(context, "open_common", "a6", true);
        u = gk5.l(context, "open_common", "a7", false);
        s = gk5.a(context, "open_common", "a8", 5000);
        v = gk5.a(context, "open_common", "a9", 3);
        x = gk5.l(context, "open_common", "a10", false);
        y = gk5.a(context, "open_common", "a11", 3);
        z = gk5.l(context, "open_common", "a12", false);
    }

    public static void H(dl5$c dl5_c) {
        if (dl5_c != null && z) {
            synchronized (E) {
                E.offer(dl5_c);
                dl5.h();
            }
        }
    }

    public static boolean I() {
        Integer num;
        Context context = g;
        if (context == null) {
            return false;
        }
        String strU = wq5.U(context);
        return (TextUtils.isEmpty(strU) || (num = (Integer) j.get(strU.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    public static void J() {
        try {
            uq5$f uq5_fD = d(g, "IPV6_CONFIG_NAME", "open_common");
            String strB = fr5.b(System.currentTimeMillis(), "yyyyMMdd");
            if (!strB.equals(uq5$f.b(uq5_fD))) {
                uq5_fD.c(strB);
                uq5$f.e(uq5_fD).set(0);
            }
            uq5$f.e(uq5_fD).incrementAndGet();
            g(g, "IPV6_CONFIG_NAME", "open_common", uq5_fD);
        } catch (Throwable unused) {
        }
    }

    public static void K(Context context) {
        try {
            if (q) {
                return;
            }
            hj5.e = gk5.l(context, "open_common", "a4", true);
            hj5.f = gk5.l(context, "open_common", "a5", true);
            q = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized boolean L(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (p == null) {
                return false;
            }
            if (o == null) {
                o = new ConcurrentHashMap(8);
            }
            if (p.containsKey(str) && !o.containsKey(str)) {
                o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "cslct");
        }
        return false;
    }

    public static void M() {
        if (m) {
            return;
        }
        try {
            Context context = g;
            if (context == null) {
                return;
            }
            m = true;
            yq5.b().c(context);
            B(context);
            G(context);
            uq5$g.a = gk5.l(context, "open_common", "ucf", uq5$g.a);
            uq5$g.b = gk5.l(context, "open_common", "fsv2", uq5$g.b);
            uq5$g.c = gk5.l(context, "open_common", "usc", uq5$g.c);
            uq5$g.d = gk5.a(context, "open_common", "umv", uq5$g.d);
            uq5$g.e = gk5.l(context, "open_common", "ust", uq5$g.e);
            uq5$g.f = gk5.a(context, "open_common", "ustv", uq5$g.f);
        } catch (Throwable unused) {
        }
    }

    public static void N(Context context) {
        try {
            if (r) {
                return;
            }
            gr5.d = v(gk5.o(context, "open_common", "a16", ""), true);
            gr5.b = gk5.b(context, "open_common", "a17", gr5.a);
            r = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void O(String str) {
        if (o == null) {
            return;
        }
        if (o.containsKey(str)) {
            o.remove(str);
        }
    }

    public static dl5$a P() {
        dl5$a dl5_aA = null;
        if (D) {
            return null;
        }
        synchronized (C) {
            try {
                if (!D) {
                    Collections.sort(C);
                    if (C.size() > 0) {
                        dl5_aA = ((dl5$a) C.get(0)).a();
                        D = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dl5_aA;
    }

    public static synchronized uq5$h Q(String str) {
        try {
            if (n == null) {
                n = new ConcurrentHashMap(8);
            }
            if (n.containsKey(str)) {
                return (uq5$h) n.get(str);
            }
            return new uq5$h(0L, "");
        } catch (Throwable th) {
            xj5.c(th, "at", "glcut");
        }
        throw th;
    }

    public static dl5$c R() {
        synchronized (E) {
            try {
                dl5$c dl5_c = (dl5$c) E.poll();
                if (dl5_c != null) {
                    return dl5_c;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean S(String str) {
        Context context;
        uq5$f uq5_fD;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            return t && A.get(str) == null && ((context = g) == null || (uq5_fD = d(context, x(str, "a14"), "open_common")) == null || uq5_fD.a() < v);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static /* synthetic */ ConcurrentHashMap T() {
        return p;
    }

    public static boolean U(String str) {
        Context context;
        uq5$f uq5_fD;
        try {
            return !TextUtils.isEmpty(str) && x && B.get(str) == null && ((context = g) == null || (uq5_fD = d(context, x(str, "a15"), "open_common")) == null || uq5_fD.a() < y);
        } catch (Throwable unused) {
        }
    }

    public static void V() {
        try {
            Context context = g;
            if (context != null) {
                String strU = wq5.U(context);
                if (!TextUtils.isEmpty(k) && !TextUtils.isEmpty(strU) && k.equals(strU) && System.currentTimeMillis() - l < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strU)) {
                    k = strU;
                }
            } else if (System.currentTimeMillis() - l < 10000) {
                return;
            }
            l = System.currentTimeMillis();
            j.clear();
            if (!a0.a()) {
                j.put("WIFI", 3);
                j.put("MOBILE", 3);
                return;
            }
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
                            if (!w((Inet6Address) address)) {
                                i3 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!w(inet4Address) && !inet4Address.getHostAddress().startsWith(fr5.t("FMTkyLjE2OC40My4"))) {
                                i3 |= 1;
                            }
                        }
                    }
                    if (i3 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            j.put("WIFI", Integer.valueOf(i3));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            j.put("MOBILE", Integer.valueOf(i3));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "ipstack");
        }
    }

    public static long a(List list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = (String) list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static String b(String str) {
        uq5$e uq5_e;
        if (!p.containsKey(str) || (uq5_e = (uq5$e) p.get(str)) == null) {
            return null;
        }
        return uq5_e.b;
    }

    public static uq5$c c(Context context, er5 er5Var, String str, String str2, String str3, String str4) {
        return z(context, er5Var, str, str2, str3, str4);
    }

    public static synchronized uq5$f d(Context context, String str, String str2) {
        uq5$f uq5_f;
        if (!TextUtils.isEmpty(str)) {
            int i2 = 0;
            while (true) {
                if (i2 >= i.size()) {
                    uq5_f = null;
                    break;
                }
                uq5_f = (uq5$f) i.get(i2);
                if (uq5_f != null && str.equals(uq5$f.g(uq5_f))) {
                    break;
                }
                i2++;
            }
        } else {
            uq5_f = null;
            break;
        }
        if (uq5_f != null) {
            return uq5_f;
        }
        if (context == null) {
            return null;
        }
        uq5$f uq5_fF = uq5$f.f(gk5.o(context, str2, str, ""));
        String strB = fr5.b(System.currentTimeMillis(), "yyyyMMdd");
        if (uq5_fF == null) {
            uq5_fF = new uq5$f(str, strB, 0);
        }
        if (!strB.equals(uq5$f.b(uq5_fF))) {
            uq5_fF.c(strB);
            uq5$f.e(uq5_fF).set(0);
        }
        i.add(uq5_fF);
        return uq5_fF;
    }

    public static void e(Context context) {
        if (context != null) {
            g = context.getApplicationContext();
        }
    }

    public static void f(Context context, String str) {
        tq5.b(context, str);
    }

    public static void g(Context context, String str, String str2, uq5$f uq5_f) {
        if (uq5_f == null || TextUtils.isEmpty(uq5$f.g(uq5_f))) {
            return;
        }
        String strD = uq5_f.d();
        if (TextUtils.isEmpty(strD) || context == null) {
            return;
        }
        SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(context, str2);
        sharedPreferences$EditorC.putString(str, strD);
        gk5.f(sharedPreferences$EditorC);
    }

    public static void h(Context context, er5 er5Var, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", SdkVersion.MINI_VERSION);
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", er5Var.a());
        map.put("amap_sdk_version", er5Var.f());
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ll5 ll5Var = new ll5(context, "core", "2.0", "O001");
            ll5Var.a(string);
            ml5.d(ll5Var, context);
        } catch (sq5 unused) {
        }
    }

    public static synchronized void i(Context context, er5 er5Var, String str, uq5$b uq5_b) {
        if (context == null || er5Var == null) {
            return;
        }
        try {
            if (g == null) {
                g = context.getApplicationContext();
            }
            String strA = er5Var.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            q(er5Var);
            if (p == null) {
                p = new ConcurrentHashMap(8);
            }
            if (o == null) {
                o = new ConcurrentHashMap(8);
            }
            if (n == null) {
                n = new ConcurrentHashMap(8);
            }
            if (!p.containsKey(strA)) {
                uq5$e uq5_e = new uq5$e((byte) 0);
                uq5_e.a = er5Var;
                uq5_e.b = str;
                uq5_e.c = uq5_b;
                p.put(strA, uq5_e);
                n.put(strA, new uq5$h(Long.valueOf(gk5.b(g, "open_common", strA, 0L)), gk5.o(g, "open_common", strA + "lct-info", "")));
                K(g);
                N(g);
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "rglc");
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0217 A[Catch: all -> 0x026a, TryCatch #5 {all -> 0x026a, blocks: (B:106:0x0211, B:108:0x0217, B:110:0x0255, B:112:0x0259, B:114:0x025d, B:116:0x0261, B:118:0x0265, B:123:0x026e), top: B:159:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0255 A[Catch: all -> 0x026a, TryCatch #5 {all -> 0x026a, blocks: (B:106:0x0211, B:108:0x0217, B:110:0x0255, B:112:0x0259, B:114:0x025d, B:116:0x0261, B:118:0x0265, B:123:0x026e), top: B:159:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:159:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0307 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    public static void j(Context context, er5 er5Var, String str, uq5$c uq5_c, JSONObject jSONObject) {
        String str2;
        String str3;
        String str4;
        boolean zV;
        Context context2;
        JSONObject jSONObject2;
        boolean zV2;
        boolean zV3;
        boolean zV4;
        int iOptInt;
        boolean zV5;
        int iOptInt2;
        uq5$c$a uq5_c_a = new uq5$c$a();
        uq5_c_a.a = false;
        uq5_c_a.b = false;
        uq5_c.g = uq5_c_a;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i2 = 0;
                while (i2 < length) {
                    String str5 = strArrSplit[i2];
                    if (jSONObject.has(str5)) {
                        uq5_c.f.putOpt(str5, jSONObject.get(str5));
                    }
                    i2++;
                    strArrSplit = strArrSplit;
                }
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "co");
        }
        if (fr5.l(jSONObject, "16H")) {
            try {
                uq5$c.a(uq5_c, v(jSONObject.getJSONObject("16H").optString("able"), false));
            } catch (Throwable th2) {
                xj5.c(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (fr5.l(jSONObject, "11K")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("11K");
                uq5_c_a.a = v(jSONObject3.getString("able"), false);
                if (jSONObject3.has("off")) {
                    uq5_c_a.c = jSONObject3.getJSONObject("off");
                }
            } catch (Throwable th3) {
                xj5.c(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (fr5.l(jSONObject, "145")) {
            try {
                uq5_c.a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                xj5.c(th4, "AuthConfigManager", "load 145");
            }
        }
        if (fr5.l(jSONObject, "14D")) {
            try {
                uq5_c.b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                xj5.c(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (fr5.l(jSONObject, "151")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("151");
                uq5$c$b uq5_c_b = new uq5$c$b();
                if (jSONObject4 != null) {
                    uq5_c_b.a = v(jSONObject4.optString("able"), false);
                }
                uq5_c.h = uq5_c_b;
            } catch (Throwable th6) {
                xj5.c(th6, "AuthConfigManager", "load 151");
            }
        }
        if (fr5.l(jSONObject, "17S")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("17S");
                if (jSONObject5 != null && (zV = v(jSONObject5.optString("able"), false)) != h) {
                    h = zV;
                    if (context != null) {
                        SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(context, "open_common");
                        gk5.k(sharedPreferences$EditorC, "a2", zV);
                        gk5.f(sharedPreferences$EditorC);
                    }
                }
                if (jSONObject5 != null) {
                    boolean zV6 = v(jSONObject5.optString("static_enable"), true);
                    boolean zV7 = v(jSONObject5.optString("static_ip_direct_enable"), false);
                    int iOptInt3 = jSONObject5.optInt("static_timeout", 5) * 1000;
                    int iOptInt4 = jSONObject5.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zV8 = v(jSONObject5.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zV9 = v(jSONObject5.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt5 = jSONObject5.optInt("bgp_retry", 3);
                                boolean zV10 = v(jSONObject5.optString("perf_data_upload_enable"), false);
                                if (zV6 != t || zV7 != u || iOptInt3 != s || iOptInt4 != v || zV8 != w || zV9 != x || iOptInt5 != y || zV10 != z) {
                                    t = zV6;
                                    u = zV7;
                                    s = iOptInt3;
                                    v = iOptInt4;
                                    w = zV8;
                                    x = zV9;
                                    y = iOptInt5;
                                    z = zV10;
                                    if (context != null) {
                                        SharedPreferences$Editor sharedPreferences$EditorC2 = gk5.c(context, "open_common");
                                        gk5.k(sharedPreferences$EditorC2, "a13", zV6);
                                        gk5.k(sharedPreferences$EditorC2, "a6", zV8);
                                        gk5.k(sharedPreferences$EditorC2, "a7", zV7);
                                        gk5.h(sharedPreferences$EditorC2, "a8", iOptInt3);
                                        gk5.h(sharedPreferences$EditorC2, "a9", iOptInt4);
                                        gk5.k(sharedPreferences$EditorC2, "a10", zV9);
                                        gk5.h(sharedPreferences$EditorC2, "a11", iOptInt5);
                                        gk5.k(sharedPreferences$EditorC2, "a12", zV10);
                                        gk5.f(sharedPreferences$EditorC2);
                                    }
                                }
                                dl5.h();
                                dl5.h();
                                dl5.h();
                                dl5.h();
                                dl5.h();
                            } catch (Throwable th7) {
                                th = th7;
                                xj5.c(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            xj5.c(th, "AuthConfigManager", "load 17S");
                            if (fr5.l(jSONObject, "15K")) {
                                try {
                                    jSONObject2 = jSONObject.getJSONObject("15K");
                                    if (jSONObject2 != null) {
                                        zV2 = v(jSONObject2.optString("ucf"), uq5$g.a);
                                        zV3 = v(jSONObject2.optString("fsv2"), uq5$g.b);
                                        zV4 = v(jSONObject2.optString("usc"), uq5$g.c);
                                        String str6 = str4;
                                        iOptInt = jSONObject2.optInt(str6, uq5$g.d);
                                        String str7 = str3;
                                        zV5 = v(jSONObject2.optString(str7), uq5$g.e);
                                        String str8 = str2;
                                        iOptInt2 = jSONObject2.optInt(str8, uq5$g.f);
                                        if (zV2 != uq5$g.a) {
                                        }
                                        uq5$g.a = zV2;
                                        uq5$g.b = zV3;
                                        uq5$g.c = zV4;
                                        uq5$g.d = iOptInt;
                                        uq5$g.e = zV5;
                                        uq5$g.f = iOptInt2;
                                        context2 = context;
                                        try {
                                            SharedPreferences$Editor sharedPreferences$EditorC3 = gk5.c(context2, "open_common");
                                            gk5.k(sharedPreferences$EditorC3, "ucf", uq5$g.a);
                                            gk5.k(sharedPreferences$EditorC3, "fsv2", uq5$g.b);
                                            gk5.k(sharedPreferences$EditorC3, "usc", uq5$g.c);
                                            gk5.h(sharedPreferences$EditorC3, str6, uq5$g.d);
                                            gk5.k(sharedPreferences$EditorC3, str7, uq5$g.e);
                                            gk5.h(sharedPreferences$EditorC3, str8, uq5$g.f);
                                            gk5.f(sharedPreferences$EditorC3);
                                        } catch (Throwable unused) {
                                        }
                                    } else {
                                        context2 = context;
                                    }
                                } catch (Throwable th9) {
                                    context2 = context;
                                    xj5.c(th9, "AuthConfigManager", "load 15K");
                                }
                            } else {
                                context2 = context;
                            }
                            if (fr5.l(jSONObject, "183")) {
                                try {
                                    cl5.i(er5Var, jSONObject.getJSONObject("183"));
                                } catch (Throwable th10) {
                                    xj5.c(th10, "AuthConfigManager", "load 183");
                                }
                            }
                            if (fr5.l(jSONObject, "17I")) {
                                try {
                                    JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                                    boolean zV11 = v(jSONObject6.optString("na"), false);
                                    boolean zV12 = v(jSONObject6.optString("aa"), false);
                                    hj5.e = zV11;
                                    hj5.f = zV12;
                                    SharedPreferences$Editor sharedPreferences$EditorC4 = gk5.c(context2, "open_common");
                                    gk5.k(sharedPreferences$EditorC4, "a4", zV11);
                                    gk5.k(sharedPreferences$EditorC4, "a5", zV12);
                                    gk5.f(sharedPreferences$EditorC4);
                                } catch (Throwable th11) {
                                    xj5.c(th11, "AuthConfigManager", "load 17I");
                                }
                            }
                            if (fr5.l(jSONObject, "1A4")) {
                                try {
                                    JSONObject jSONObject7 = jSONObject.getJSONObject("1A4");
                                    String strOptString = jSONObject7.optString("ada");
                                    boolean zV13 = v(strOptString, gr5.c);
                                    long jOptLong = jSONObject7.optLong("iv", gr5.a);
                                    gr5.d = zV13;
                                    gr5.b = jOptLong;
                                    SharedPreferences$Editor sharedPreferences$EditorC5 = gk5.c(context2, "open_common");
                                    gk5.j(sharedPreferences$EditorC5, "a16", strOptString);
                                    gk5.i(sharedPreferences$EditorC5, "a17", jOptLong);
                                    gk5.f(sharedPreferences$EditorC5);
                                } catch (Throwable th12) {
                                    xj5.c(th12, "AuthConfigManager", "load 1A4");
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        str3 = "ust";
                        str4 = "umv";
                        xj5.c(th, "AuthConfigManager", "load 17S");
                        if (fr5.l(jSONObject, "15K")) {
                            jSONObject2 = jSONObject.getJSONObject("15K");
                            if (jSONObject2 != null) {
                                zV2 = v(jSONObject2.optString("ucf"), uq5$g.a);
                                zV3 = v(jSONObject2.optString("fsv2"), uq5$g.b);
                                zV4 = v(jSONObject2.optString("usc"), uq5$g.c);
                                String str9 = str4;
                                iOptInt = jSONObject2.optInt(str9, uq5$g.d);
                                String str10 = str3;
                                zV5 = v(jSONObject2.optString(str10), uq5$g.e);
                                String str11 = str2;
                                iOptInt2 = jSONObject2.optInt(str11, uq5$g.f);
                                if (zV2 != uq5$g.a) {
                                }
                                uq5$g.a = zV2;
                                uq5$g.b = zV3;
                                uq5$g.c = zV4;
                                uq5$g.d = iOptInt;
                                uq5$g.e = zV5;
                                uq5$g.f = iOptInt2;
                                context2 = context;
                                SharedPreferences$Editor sharedPreferences$EditorC6 = gk5.c(context2, "open_common");
                                gk5.k(sharedPreferences$EditorC6, "ucf", uq5$g.a);
                                gk5.k(sharedPreferences$EditorC6, "fsv2", uq5$g.b);
                                gk5.k(sharedPreferences$EditorC6, "usc", uq5$g.c);
                                gk5.h(sharedPreferences$EditorC6, str9, uq5$g.d);
                                gk5.k(sharedPreferences$EditorC6, str10, uq5$g.e);
                                gk5.h(sharedPreferences$EditorC6, str11, uq5$g.f);
                                gk5.f(sharedPreferences$EditorC6);
                            } else {
                                context2 = context;
                            }
                        } else {
                            context2 = context;
                        }
                        if (fr5.l(jSONObject, "183")) {
                            cl5.i(er5Var, jSONObject.getJSONObject("183"));
                        }
                        if (fr5.l(jSONObject, "17I")) {
                            JSONObject jSONObject8 = jSONObject.getJSONObject("17I");
                            boolean zV14 = v(jSONObject8.optString("na"), false);
                            boolean zV15 = v(jSONObject8.optString("aa"), false);
                            hj5.e = zV14;
                            hj5.f = zV15;
                            SharedPreferences$Editor sharedPreferences$EditorC7 = gk5.c(context2, "open_common");
                            gk5.k(sharedPreferences$EditorC7, "a4", zV14);
                            gk5.k(sharedPreferences$EditorC7, "a5", zV15);
                            gk5.f(sharedPreferences$EditorC7);
                        }
                        if (fr5.l(jSONObject, "1A4")) {
                            JSONObject jSONObject9 = jSONObject.getJSONObject("1A4");
                            String strOptString2 = jSONObject9.optString("ada");
                            boolean zV16 = v(strOptString2, gr5.c);
                            long jOptLong2 = jSONObject9.optLong("iv", gr5.a);
                            gr5.d = zV16;
                            gr5.b = jOptLong2;
                            SharedPreferences$Editor sharedPreferences$EditorC8 = gk5.c(context2, "open_common");
                            gk5.j(sharedPreferences$EditorC8, "a16", strOptString2);
                            gk5.i(sharedPreferences$EditorC8, "a17", jOptLong2);
                            gk5.f(sharedPreferences$EditorC8);
                        }
                    }
                } else {
                    str2 = "ustv";
                    str3 = "ust";
                    str4 = "umv";
                }
            } catch (Throwable th14) {
                th = th14;
                str2 = "ustv";
            }
        } else {
            str2 = "ustv";
            str3 = "ust";
            str4 = "umv";
        }
        if (fr5.l(jSONObject, "15K")) {
            jSONObject2 = jSONObject.getJSONObject("15K");
            if (jSONObject2 != null) {
                zV2 = v(jSONObject2.optString("ucf"), uq5$g.a);
                zV3 = v(jSONObject2.optString("fsv2"), uq5$g.b);
                zV4 = v(jSONObject2.optString("usc"), uq5$g.c);
                String str12 = str4;
                iOptInt = jSONObject2.optInt(str12, uq5$g.d);
                String str13 = str3;
                zV5 = v(jSONObject2.optString(str13), uq5$g.e);
                String str14 = str2;
                iOptInt2 = jSONObject2.optInt(str14, uq5$g.f);
                if (zV2 != uq5$g.a && zV3 == uq5$g.b && zV4 == uq5$g.c && iOptInt == uq5$g.d && zV5 == uq5$g.e && iOptInt2 == uq5$g.d) {
                    context2 = context;
                } else {
                    uq5$g.a = zV2;
                    uq5$g.b = zV3;
                    uq5$g.c = zV4;
                    uq5$g.d = iOptInt;
                    uq5$g.e = zV5;
                    uq5$g.f = iOptInt2;
                    context2 = context;
                    SharedPreferences$Editor sharedPreferences$EditorC9 = gk5.c(context2, "open_common");
                    gk5.k(sharedPreferences$EditorC9, "ucf", uq5$g.a);
                    gk5.k(sharedPreferences$EditorC9, "fsv2", uq5$g.b);
                    gk5.k(sharedPreferences$EditorC9, "usc", uq5$g.c);
                    gk5.h(sharedPreferences$EditorC9, str12, uq5$g.d);
                    gk5.k(sharedPreferences$EditorC9, str13, uq5$g.e);
                    gk5.h(sharedPreferences$EditorC9, str14, uq5$g.f);
                    gk5.f(sharedPreferences$EditorC9);
                }
            } else {
                context2 = context;
            }
        } else {
            context2 = context;
        }
        if (fr5.l(jSONObject, "183")) {
            cl5.i(er5Var, jSONObject.getJSONObject("183"));
        }
        if (fr5.l(jSONObject, "17I")) {
            JSONObject jSONObject10 = jSONObject.getJSONObject("17I");
            boolean zV17 = v(jSONObject10.optString("na"), false);
            boolean zV18 = v(jSONObject10.optString("aa"), false);
            hj5.e = zV17;
            hj5.f = zV18;
            SharedPreferences$Editor sharedPreferences$EditorC10 = gk5.c(context2, "open_common");
            gk5.k(sharedPreferences$EditorC10, "a4", zV17);
            gk5.k(sharedPreferences$EditorC10, "a5", zV18);
            gk5.f(sharedPreferences$EditorC10);
        }
        if (fr5.l(jSONObject, "1A4")) {
            JSONObject jSONObject11 = jSONObject.getJSONObject("1A4");
            String strOptString3 = jSONObject11.optString("ada");
            boolean zV19 = v(strOptString3, gr5.c);
            long jOptLong3 = jSONObject11.optLong("iv", gr5.a);
            gr5.d = zV19;
            gr5.b = jOptLong3;
            SharedPreferences$Editor sharedPreferences$EditorC11 = gk5.c(context2, "open_common");
            gk5.j(sharedPreferences$EditorC11, "a16", strOptString3);
            gk5.i(sharedPreferences$EditorC11, "a17", jOptLong3);
            gk5.f(sharedPreferences$EditorC11);
        }
    }

    public static void k(Context context, er5 er5Var, Throwable th) {
        h(context, er5Var, th.getMessage());
    }

    public static void l(dl5$c dl5_c) {
        if (dl5_c == null || g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", dl5_c.c);
        map.put("hostname", dl5_c.e);
        map.put("path", dl5_c.d);
        map.put("csid", dl5_c.a);
        map.put("degrade", String.valueOf(dl5_c.b.a()));
        map.put("errorcode", String.valueOf(dl5_c.m));
        map.put("errorsubcode", String.valueOf(dl5_c.n));
        map.put("connecttime", String.valueOf(dl5_c.h));
        map.put("writetime", String.valueOf(dl5_c.i));
        map.put("readtime", String.valueOf(dl5_c.j));
        map.put("datasize", String.valueOf(dl5_c.l));
        map.put("totaltime", String.valueOf(dl5_c.f));
        String string = new JSONObject(map).toString();
        "--埋点--".concat(String.valueOf(string));
        dl5.h();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ll5 ll5Var = new ll5(g, "core", "2.0", "O008");
            ll5Var.a(string);
            ml5.d(ll5Var, g);
        } catch (sq5 unused) {
        }
    }

    public static synchronized void m(String str, long j2, String str2) {
        try {
            if (p != null && p.containsKey(str)) {
                if (n == null) {
                    n = new ConcurrentHashMap(8);
                }
                n.put(str, new uq5$h(Long.valueOf(j2), str2));
                Context context = g;
                if (context != null) {
                    SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(context, "open_common");
                    gk5.i(sharedPreferences$EditorC, str, j2);
                    gk5.j(sharedPreferences$EditorC, str + "lct-info", str2);
                    gk5.f(sharedPreferences$EditorC);
                }
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "ucut");
        }
    }

    public static void n(String str, String str2) {
        uq5$f uq5_fD = d(g, str, str2);
        String strB = fr5.b(System.currentTimeMillis(), "yyyyMMdd");
        if (!strB.equals(uq5$f.b(uq5_fD))) {
            uq5_fD.c(strB);
            uq5$f.e(uq5_fD).set(0);
        }
        uq5$f.e(uq5_fD).incrementAndGet();
        g(g, str, str2, uq5_fD);
    }

    public static synchronized void o(String str, boolean z2, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (o == null) {
                o = new ConcurrentHashMap(8);
            }
            o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (p == null) {
                return;
            }
            if (p.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z2) {
                    cl5.j(true, str);
                }
                jm5.f().d(new uq5$a(str, str2, str3, str4));
            }
        } catch (Throwable th) {
            xj5.c(th, "at", "lca");
        }
    }

    public static void p(String str, boolean z2, boolean z3, boolean z4) {
        String str2;
        if (TextUtils.isEmpty(str) || g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(RemoteMessageConst$Notification.URL, str);
        map.put("downLevel", String.valueOf(z2));
        int iK = wq5.K(g);
        String str3 = SdkVersion.MINI_VERSION;
        map.put("ant", iK == 0 ? "0" : SdkVersion.MINI_VERSION);
        if (z4) {
            str2 = z2 ? e : f;
        } else {
            str2 = z2 ? c : d;
        }
        map.put(g.y, str2);
        if (z3) {
            str3 = "0";
        }
        map.put(cl.i, str3);
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            ll5 ll5Var = new ll5(g, "core", "2.0", "O002");
            ll5Var.a(string);
            ml5.d(ll5Var, g);
        } catch (sq5 unused) {
        }
    }

    public static void q(er5 er5Var) {
        if (er5Var != null) {
            try {
                if (TextUtils.isEmpty(er5Var.a())) {
                    return;
                }
                String strF = er5Var.f();
                if (TextUtils.isEmpty(strF)) {
                    strF = er5Var.e();
                }
                if (TextUtils.isEmpty(strF)) {
                    return;
                }
                hj5.b(er5Var.a(), strF);
            } catch (Throwable unused) {
            }
        }
    }

    public static void r(boolean z2, dl5$a dl5_a) {
        if (!D || dl5_a == null) {
            return;
        }
        synchronized (C) {
            if (z2) {
                try {
                    Iterator it = C.iterator();
                    while (it.hasNext()) {
                        dl5$a dl5_a2 = (dl5$a) it.next();
                        if (dl5_a2.b.equals(dl5_a.b) && dl5_a2.e.equals(dl5_a.e) && dl5_a2.f == dl5_a.f) {
                            if (dl5_a2.j == dl5_a.j) {
                                it.remove();
                            } else {
                                dl5_a2.j.set(dl5_a2.j.get() - dl5_a.j.get());
                            }
                            dl5.h();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D = false;
            Iterator it2 = C.iterator();
            while (true) {
                dl5.h();
                if (it2.hasNext()) {
                    dl5$a dl5_a3 = (dl5$a) it2.next();
                    String str = dl5_a3.e;
                    Objects.toString(dl5_a3.j);
                } else {
                    dl5.h();
                }
            }
        }
    }

    public static void s(boolean z2, String str) {
        String str2;
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            dl5.h();
            if (t || z2) {
                if ((x || !z2) && !TextUtils.isEmpty(str)) {
                    if (z2) {
                        if (B.get(str) != null) {
                            return;
                        }
                        B.put(str, Boolean.TRUE);
                        str2 = "a15";
                    } else {
                        if (A.get(str) != null) {
                            return;
                        }
                        A.put(str, Boolean.TRUE);
                        str2 = "a14";
                    }
                    n(x(str, str2), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean t() {
        uq5$f uq5_fD;
        if (g != null) {
            V();
            if (!I()) {
                return false;
            }
            if (E()) {
                return true;
            }
        }
        return h && (uq5_fD = d(g, "IPV6_CONFIG_NAME", "open_common")) != null && uq5_fD.a() < 5;
    }

    public static synchronized boolean u(String str, long j2) {
        boolean z2 = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            uq5$h uq5_hQ = Q(str);
            long jLongValue = 0;
            if (j2 != (uq5_hQ != null ? uq5_hQ.a : 0L)) {
                if (o != null && o.containsKey(str)) {
                    jLongValue = ((Long) o.get(str)).longValue();
                }
                if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                    z2 = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z2;
    }

    public static boolean v(String str, boolean z2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = URLDecoder.decode(str).split("/");
                return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
            }
        } catch (Throwable unused) {
        }
        return z2;
    }

    public static boolean w(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    public static String x(String str, String str2) {
        return str2 + BundleUtil.UNDERLINE_TAG + ar5.b(str.getBytes());
    }

    public static String y(List list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            String str = (String) list.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e9 A[Catch: all -> 0x01de, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01fc A[Catch: all -> 0x01de, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x020a A[Catch: all -> 0x01de, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x021e A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0229 A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #14 {all -> 0x0230, blocks: (B:112:0x0223, B:114:0x0229), top: B:133:0x0223, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x023f A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0263 A[Catch: all -> 0x0275, TryCatch #17 {all -> 0x0275, blocks: (B:123:0x0246, B:125:0x0263, B:126:0x026a), top: B:136:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x026a A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #17 {all -> 0x0275, blocks: (B:123:0x0246, B:125:0x0263, B:126:0x026a), top: B:136:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3 A[Catch: all -> 0x01de, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01da A[Catch: all -> 0x01de, TryCatch #20 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x01e3  */
    public static uq5$c z(Context context, er5 er5Var, String str, String str2, String str3, String str4) {
        er5 er5Var2;
        String str5;
        String strF;
        gl5 gl5VarC;
        byte[] bArr;
        String str6;
        String str7;
        JSONObject jSONObject;
        int i2;
        String str8;
        String str9;
        String str10;
        JSONObject jSONObject2;
        boolean zV;
        String str11;
        gl5 gl5Var;
        uq5$c uq5_c = new uq5$c();
        uq5_c.f = new JSONObject();
        if (context != null) {
            g = context.getApplicationContext();
        }
        M();
        Context context2 = null;
        String strF2 = null;
        try {
            q(er5Var);
            new al5();
            boolean zIsEmpty = TextUtils.isEmpty(str);
            try {
                if (zIsEmpty) {
                    strF = str;
                } else {
                    try {
                        strF = F(str);
                    } catch (sq5 e2) {
                        e = e2;
                        throw e;
                    } catch (Throwable unused) {
                        throw new sq5("未知的错误");
                    }
                }
                try {
                    K(context);
                    N(context);
                    er5Var2 = er5Var;
                    str5 = "result";
                    context2 = context;
                    try {
                        gl5VarC = al5.c(new uq5$d(context2, er5Var2, strF, str2, str3, str4));
                        if (!zIsEmpty) {
                            if (gl5VarC != null) {
                                try {
                                    bArr = gl5VarC.a;
                                    try {
                                        Map map = gl5VarC.b;
                                        if (map == null || !map.containsKey("lct")) {
                                            str11 = strF;
                                            gl5Var = gl5VarC;
                                        } else {
                                            List list = (List) map.get("lct");
                                            List list2 = (List) map.get("lct-info");
                                            uq5_c.e = a(list);
                                            String strY = y(list2);
                                            if (uq5_c.e == 0 || er5Var2 == null) {
                                                str11 = strF;
                                                gl5Var = gl5VarC;
                                            } else {
                                                String strA = er5Var2.a();
                                                if (TextUtils.isEmpty(strA)) {
                                                    str11 = strF;
                                                    gl5Var = gl5VarC;
                                                } else {
                                                    str11 = strF;
                                                    gl5Var = gl5VarC;
                                                    try {
                                                        m(strA, uq5_c.e, strY);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        try {
                                                            th.printStackTrace();
                                                            ak5.l(th, "at", "lct");
                                                        } catch (sq5 e3) {
                                                            e = e3;
                                                            strF = str11;
                                                            gl5VarC = gl5Var;
                                                            uq5_c.c = e.a();
                                                            h(context2, er5Var2, e.a());
                                                            ak5.j(er5Var2, "/v3/iasdkauth", e);
                                                            str6 = strF;
                                                        } catch (IllegalBlockSizeException e4) {
                                                            e = e4;
                                                            strF = str11;
                                                            gl5VarC = gl5Var;
                                                            k(context2, er5Var2, e);
                                                            str6 = strF;
                                                        } catch (Throwable th2) {
                                                            e = th2;
                                                            strF = str11;
                                                            gl5VarC = gl5Var;
                                                            ak5.l(e, "at", "lc");
                                                            k(context2, er5Var2, e);
                                                            str6 = strF;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str11 = strF;
                                        gl5Var = gl5VarC;
                                    }
                                } catch (IllegalBlockSizeException e5) {
                                    e = e5;
                                    bArr = null;
                                    k(context2, er5Var2, e);
                                    str6 = strF;
                                } catch (sq5 e6) {
                                    e = e6;
                                    bArr = null;
                                    uq5_c.c = e.a();
                                    h(context2, er5Var2, e.a());
                                    ak5.j(er5Var2, "/v3/iasdkauth", e);
                                    str6 = strF;
                                } catch (Throwable th4) {
                                    e = th4;
                                    bArr = null;
                                    ak5.l(e, "at", "lc");
                                    k(context2, er5Var2, e);
                                    str6 = strF;
                                }
                            } else {
                                str11 = strF;
                                gl5Var = gl5VarC;
                                bArr = null;
                            }
                            byte[] bArr2 = new byte[16];
                            byte[] bArr3 = new byte[bArr.length - 16];
                            System.arraycopy(bArr, 0, bArr2, 0, 16);
                            System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, fr5.t("EQUVT"));
                            Cipher cipher = Cipher.getInstance(fr5.t("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
                            cipher.init(2, secretKeySpec, new IvParameterSpec(fr5.u()));
                            strF2 = fr5.f(cipher.doFinal(bArr3));
                            str6 = str11;
                            gl5VarC = gl5Var;
                            if (bArr != null) {
                                if (TextUtils.isEmpty(strF2)) {
                                    strF2 = fr5.f(bArr);
                                }
                                str7 = strF2;
                                if (TextUtils.isEmpty(str7)) {
                                    h(context2, er5Var2, "result is null");
                                }
                                try {
                                    jSONObject = new JSONObject(str7);
                                    if (jSONObject.has(cl.i)) {
                                        i2 = jSONObject.getInt(cl.i);
                                        try {
                                            if (i2 == 1) {
                                                a = 1;
                                            } else {
                                                if (i2 == 0) {
                                                    str8 = "authcsid";
                                                    str9 = "authgsid";
                                                    if (gl5VarC != null) {
                                                        str8 = gl5VarC.c;
                                                        str9 = gl5VarC.d;
                                                    }
                                                    String str12 = str8;
                                                    String str13 = str9;
                                                    fr5.i(context2, str12, str13, jSONObject);
                                                    a = 0;
                                                    if (jSONObject.has("info")) {
                                                        b = jSONObject.getString("info");
                                                    }
                                                    ak5.i(er5Var, "/v3/iasdkauth", b, str13, str12, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                                    er5Var2 = er5Var;
                                                    if (a == 0) {
                                                        uq5_c.c = b;
                                                    }
                                                }
                                                if (jSONObject.has("ver")) {
                                                    uq5_c.d = jSONObject.getInt("ver");
                                                }
                                                str10 = str5;
                                                if (fr5.l(jSONObject, str10)) {
                                                    JSONObject jSONObject3 = jSONObject.getJSONObject(str10);
                                                    j(context2, er5Var2, str6, uq5_c, jSONObject3);
                                                    try {
                                                        jSONObject2 = jSONObject3.getJSONObject("15K");
                                                        zV = v(jSONObject2.optString("isTargetAble"), false);
                                                        if (v(jSONObject2.optString("able"), false)) {
                                                            yq5.b().d(context2, zV);
                                                        } else {
                                                            yq5.b();
                                                            yq5.f(context2);
                                                        }
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                            }
                                            if (jSONObject.has("ver")) {
                                                uq5_c.d = jSONObject.getInt("ver");
                                            }
                                        } catch (Throwable th5) {
                                            xj5.c(th5, "at", "lc");
                                        }
                                        str10 = str5;
                                        if (fr5.l(jSONObject, str10)) {
                                            JSONObject jSONObject4 = jSONObject.getJSONObject(str10);
                                            j(context2, er5Var2, str6, uq5_c, jSONObject4);
                                            jSONObject2 = jSONObject4.getJSONObject("15K");
                                            zV = v(jSONObject2.optString("isTargetAble"), false);
                                            if (v(jSONObject2.optString("able"), false)) {
                                                yq5.b();
                                                yq5.f(context2);
                                            } else {
                                                yq5.b().d(context2, zV);
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    xj5.c(th6, "at", "lc");
                                }
                            }
                        }
                    } catch (sq5 e7) {
                        throw e7;
                    } catch (Throwable unused3) {
                        str = strF;
                        throw new sq5("未知的错误");
                    }
                } catch (sq5 e8) {
                    e = e8;
                    throw e;
                } catch (Throwable unused4) {
                    str = strF;
                    throw new sq5("未知的错误");
                }
            } catch (IllegalBlockSizeException e9) {
                e = e9;
                gl5VarC = null;
                bArr = null;
                k(context2, er5Var2, e);
                str6 = strF;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strF2)) {
                        strF2 = fr5.f(bArr);
                    }
                    str7 = strF2;
                    if (TextUtils.isEmpty(str7)) {
                        h(context2, er5Var2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has(cl.i)) {
                        i2 = jSONObject.getInt(cl.i);
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (gl5VarC != null) {
                                    str8 = gl5VarC.c;
                                    str9 = gl5VarC.d;
                                }
                                String str14 = str8;
                                String str15 = str9;
                                fr5.i(context2, str14, str15, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                if (jSONObject.has("infocode")) {
                                }
                                ak5.i(er5Var, "/v3/iasdkauth", b, str15, str14, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                er5Var2 = er5Var;
                                if (a == 0) {
                                    uq5_c.c = b;
                                }
                            }
                            if (jSONObject.has("ver")) {
                                uq5_c.d = jSONObject.getInt("ver");
                            }
                            str10 = str5;
                            if (fr5.l(jSONObject, str10)) {
                                JSONObject jSONObject5 = jSONObject.getJSONObject(str10);
                                j(context2, er5Var2, str6, uq5_c, jSONObject5);
                                jSONObject2 = jSONObject5.getJSONObject("15K");
                                zV = v(jSONObject2.optString("isTargetAble"), false);
                                if (v(jSONObject2.optString("able"), false)) {
                                    yq5.b();
                                    yq5.f(context2);
                                } else {
                                    yq5.b().d(context2, zV);
                                }
                            }
                        }
                        if (jSONObject.has("ver")) {
                            uq5_c.d = jSONObject.getInt("ver");
                        }
                        str10 = str5;
                        if (fr5.l(jSONObject, str10)) {
                            JSONObject jSONObject6 = jSONObject.getJSONObject(str10);
                            j(context2, er5Var2, str6, uq5_c, jSONObject6);
                            jSONObject2 = jSONObject6.getJSONObject("15K");
                            zV = v(jSONObject2.optString("isTargetAble"), false);
                            if (v(jSONObject2.optString("able"), false)) {
                                yq5.b();
                                yq5.f(context2);
                            } else {
                                yq5.b().d(context2, zV);
                            }
                        }
                    }
                }
                return uq5_c;
            } catch (sq5 e10) {
                e = e10;
                gl5VarC = null;
                bArr = null;
                uq5_c.c = e.a();
                h(context2, er5Var2, e.a());
                ak5.j(er5Var2, "/v3/iasdkauth", e);
                str6 = strF;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strF2)) {
                        strF2 = fr5.f(bArr);
                    }
                    str7 = strF2;
                    if (TextUtils.isEmpty(str7)) {
                        h(context2, er5Var2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has(cl.i)) {
                        i2 = jSONObject.getInt(cl.i);
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (gl5VarC != null) {
                                    str8 = gl5VarC.c;
                                    str9 = gl5VarC.d;
                                }
                                String str16 = str8;
                                String str17 = str9;
                                fr5.i(context2, str16, str17, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                if (jSONObject.has("infocode")) {
                                }
                                ak5.i(er5Var, "/v3/iasdkauth", b, str17, str16, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                er5Var2 = er5Var;
                                if (a == 0) {
                                    uq5_c.c = b;
                                }
                            }
                            if (jSONObject.has("ver")) {
                                uq5_c.d = jSONObject.getInt("ver");
                            }
                            str10 = str5;
                            if (fr5.l(jSONObject, str10)) {
                                JSONObject jSONObject7 = jSONObject.getJSONObject(str10);
                                j(context2, er5Var2, str6, uq5_c, jSONObject7);
                                jSONObject2 = jSONObject7.getJSONObject("15K");
                                zV = v(jSONObject2.optString("isTargetAble"), false);
                                if (v(jSONObject2.optString("able"), false)) {
                                    yq5.b();
                                    yq5.f(context2);
                                } else {
                                    yq5.b().d(context2, zV);
                                }
                            }
                        }
                        if (jSONObject.has("ver")) {
                            uq5_c.d = jSONObject.getInt("ver");
                        }
                        str10 = str5;
                        if (fr5.l(jSONObject, str10)) {
                            JSONObject jSONObject8 = jSONObject.getJSONObject(str10);
                            j(context2, er5Var2, str6, uq5_c, jSONObject8);
                            jSONObject2 = jSONObject8.getJSONObject("15K");
                            zV = v(jSONObject2.optString("isTargetAble"), false);
                            if (v(jSONObject2.optString("able"), false)) {
                                yq5.b();
                                yq5.f(context2);
                            } else {
                                yq5.b().d(context2, zV);
                            }
                        }
                    }
                }
                return uq5_c;
            } catch (Throwable th7) {
                e = th7;
                gl5VarC = null;
                bArr = null;
                ak5.l(e, "at", "lc");
                k(context2, er5Var2, e);
                str6 = strF;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strF2)) {
                        strF2 = fr5.f(bArr);
                    }
                    str7 = strF2;
                    if (TextUtils.isEmpty(str7)) {
                        h(context2, er5Var2, "result is null");
                    }
                    jSONObject = new JSONObject(str7);
                    if (jSONObject.has(cl.i)) {
                        i2 = jSONObject.getInt(cl.i);
                        if (i2 == 1) {
                            a = 1;
                        } else {
                            if (i2 == 0) {
                                str8 = "authcsid";
                                str9 = "authgsid";
                                if (gl5VarC != null) {
                                    str8 = gl5VarC.c;
                                    str9 = gl5VarC.d;
                                }
                                String str18 = str8;
                                String str19 = str9;
                                fr5.i(context2, str18, str19, jSONObject);
                                a = 0;
                                if (jSONObject.has("info")) {
                                    b = jSONObject.getString("info");
                                }
                                if (jSONObject.has("infocode")) {
                                }
                                ak5.i(er5Var, "/v3/iasdkauth", b, str19, str18, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                er5Var2 = er5Var;
                                if (a == 0) {
                                    uq5_c.c = b;
                                }
                            }
                            if (jSONObject.has("ver")) {
                                uq5_c.d = jSONObject.getInt("ver");
                            }
                            str10 = str5;
                            if (fr5.l(jSONObject, str10)) {
                                JSONObject jSONObject9 = jSONObject.getJSONObject(str10);
                                j(context2, er5Var2, str6, uq5_c, jSONObject9);
                                jSONObject2 = jSONObject9.getJSONObject("15K");
                                zV = v(jSONObject2.optString("isTargetAble"), false);
                                if (v(jSONObject2.optString("able"), false)) {
                                    yq5.b();
                                    yq5.f(context2);
                                } else {
                                    yq5.b().d(context2, zV);
                                }
                            }
                        }
                        if (jSONObject.has("ver")) {
                            uq5_c.d = jSONObject.getInt("ver");
                        }
                        str10 = str5;
                        if (fr5.l(jSONObject, str10)) {
                            JSONObject jSONObject10 = jSONObject.getJSONObject(str10);
                            j(context2, er5Var2, str6, uq5_c, jSONObject10);
                            jSONObject2 = jSONObject10.getJSONObject("15K");
                            zV = v(jSONObject2.optString("isTargetAble"), false);
                            if (v(jSONObject2.optString("able"), false)) {
                                yq5.b();
                                yq5.f(context2);
                            } else {
                                yq5.b().d(context2, zV);
                            }
                        }
                    }
                }
                return uq5_c;
            }
        } catch (sq5 e11) {
            e = e11;
            context2 = context;
            er5Var2 = er5Var;
            str5 = "result";
            strF = str;
        } catch (IllegalBlockSizeException e12) {
            e = e12;
            context2 = context;
            er5Var2 = er5Var;
            str5 = "result";
            strF = str;
        } catch (Throwable th8) {
            e = th8;
            context2 = context;
            er5Var2 = er5Var;
            str5 = "result";
            strF = str;
        }
        return uq5_c;
    }
}
