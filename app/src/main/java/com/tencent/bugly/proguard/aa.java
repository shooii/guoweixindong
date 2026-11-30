package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class aa {
    public boolean E;
    public String F;
    public String G;
    public String H;
    public String I;
    public boolean K;
    public final SharedPreferences P;
    public final SharedPreferences Q;
    private String Y;
    private String Z;
    public final Context a;
    private String aa;
    private String ab;
    private String ak;
    public String d;
    public final String e;
    public String f;
    public String p;
    public int q;
    public String r;
    public String s;
    public String t;
    public List<String> w;
    private static final Map<String, String> X = new HashMap();
    public static volatile boolean o = true;
    private static volatile boolean am = true;
    private static aa as = null;
    public boolean g = true;
    public final String h = "com.tencent.bugly";
    public String i = "4.1.9.7";
    public final String j = "";
    public final String k = "";
    public String l = SystemUtils.UNKNOWN;
    private String ac = SystemUtils.UNKNOWN;
    private String ad = "";
    public long m = 0;
    private String ae = null;
    private long af = -1;
    private long ag = -1;
    private long ah = -1;
    private String ai = null;
    private String aj = null;
    private Map<String, PlugInBean> al = null;
    public boolean n = false;
    private String an = null;
    private Boolean ao = null;
    private String ap = null;
    public String u = null;
    public String v = null;
    private Map<String, PlugInBean> aq = null;
    private Map<String, PlugInBean> ar = null;
    public int x = -1;
    public int y = -1;
    private final Map<String, String> at = new HashMap();
    private final Map<String, String> au = new HashMap();
    private final Map<String, String> av = new HashMap();
    public String z = SystemUtils.UNKNOWN;
    public long A = 0;
    public long B = 0;
    public long C = 0;
    public long D = 0;
    public boolean J = false;
    public HashMap<String, String> L = new HashMap<>();
    public List<String> M = new ArrayList();
    public boolean N = false;
    public q O = null;
    public boolean R = true;
    public boolean S = true;
    public boolean T = false;
    private final Object aw = new Object();
    public final Object U = new Object();
    private final Object ax = new Object();
    private final Object ay = new Object();
    public final Object V = new Object();
    public final Object W = new Object();
    private final Object az = new Object();
    private final List<Integer> aA = new ArrayList();
    public final long b = System.currentTimeMillis();
    public final byte c = 1;

    private aa(Context context) {
        this.ak = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.w = null;
        this.E = false;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = "";
        this.K = false;
        this.a = ap.a(context);
        PackageInfo packageInfoB = z.b(context);
        if (packageInfoB != null) {
            try {
                String str = packageInfoB.versionName;
                this.p = str;
                this.F = str;
                this.G = Integer.toString(packageInfoB.versionCode);
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        this.d = z.a(context);
        this.e = z.a(Process.myPid());
        this.r = z.c(context);
        Map<String, String> mapD = z.d(context);
        if (mapD != null) {
            try {
                this.w = z.a(mapD);
                String str2 = mapD.get("BUGLY_APPID");
                if (str2 != null) {
                    this.s = str2;
                    b("APP_ID", str2);
                }
                String str3 = mapD.get("BUGLY_APP_VERSION");
                if (str3 != null) {
                    this.p = str3;
                }
                String str4 = mapD.get("BUGLY_APP_CHANNEL");
                if (str4 != null) {
                    this.t = str4;
                }
                String str5 = mapD.get("BUGLY_ENABLE_DEBUG");
                if (str5 != null) {
                    this.E = str5.equalsIgnoreCase("true");
                }
                String str6 = mapD.get("com.tencent.rdm.uuid");
                if (str6 != null) {
                    this.H = str6;
                }
                String str7 = mapD.get("BUGLY_APP_BUILD_NO");
                if (!TextUtils.isEmpty(str7)) {
                    this.q = Integer.parseInt(str7);
                }
                String str8 = mapD.get("BUGLY_AREA");
                if (str8 != null) {
                    this.I = str8;
                }
            } catch (Throwable th2) {
                if (!al.a(th2)) {
                    th2.printStackTrace();
                }
            }
        }
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.K = true;
                al.c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th3) {
            if (p.c) {
                th3.printStackTrace();
            }
        }
        this.P = ap.a("BUGLY_COMMON_VALUES", context);
        this.Q = ap.a("BUGLY_RESERVED_VALUES", context);
        this.ak = ab.a(context);
        H();
        al.c("com info create end", new Object[0]);
    }

    public static int E() {
        if (o) {
            return ab.c();
        }
        al.c("not allow collect personal info, api level use default value", new Object[0]);
        return -1;
    }

    @Deprecated
    public static boolean F() {
        al.a("Detect if the emulator is unavailable", new Object[0]);
        return false;
    }

    @Deprecated
    public static boolean G() {
        al.a("Detect if the device hook is unavailable", new Object[0]);
        return false;
    }

    private void H() {
        try {
            for (Map$Entry<String, ?> map$Entry : this.Q.getAll().entrySet()) {
                al.c("put reserved request data from sp, key:%s value:%s", map$Entry.getKey(), map$Entry.getValue());
                a(map$Entry.getKey(), map$Entry.getValue().toString(), false);
            }
            for (Map$Entry<String, String> map$Entry2 : X.entrySet()) {
                al.c("put reserved request data from cache, key:%s value:%s", map$Entry2.getKey(), map$Entry2.getValue());
                a(map$Entry2.getKey(), map$Entry2.getValue(), true);
            }
            X.clear();
        } catch (Throwable th) {
            al.b(th);
        }
    }

    private String I() {
        if (TextUtils.isEmpty(this.ae)) {
            this.ae = ap.d("androidid", null);
        }
        return this.ae;
    }

    private static String J() {
        String string = UUID.randomUUID().toString();
        return !ap.b(string) ? string.replaceAll("-", "") : string;
    }

    private void a(String str, String str2, boolean z) {
        if (ap.b(str)) {
            al.d("key should not be empty %s", str);
            return;
        }
        al.c("putExtraRequestData key:%s value:%s save:%s", str, str2, Boolean.valueOf(z));
        synchronized (this.az) {
            try {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                Map<String, String> map = this.au;
                if (zIsEmpty) {
                    map.remove(str);
                    this.Q.edit().remove(str).apply();
                } else {
                    map.put(str, str2);
                    if (z) {
                        this.Q.edit().putString(str, str2).apply();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean h() {
        return o;
    }

    public static boolean i() {
        return am;
    }

    @Deprecated
    public static String q() {
        return "";
    }

    public final Map<String, String> A() {
        synchronized (this.az) {
            try {
                if (this.au.size() <= 0) {
                    return null;
                }
                return new HashMap(this.au);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Map<String, String> B() {
        synchronized (this.ay) {
            try {
                if (this.av.size() <= 0) {
                    return null;
                }
                return new HashMap(this.av);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int C() {
        int i;
        synchronized (this.V) {
            i = this.x;
        }
        return i;
    }

    public final synchronized Map<String, PlugInBean> D() {
        Map<String, PlugInBean> map;
        map = this.aq;
        Map<String, PlugInBean> map2 = this.ar;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public final void b(String str, String str2) {
        if (ap.b(str) || ap.b(str2)) {
            al.d("server key&value should not be empty %s %s", String.valueOf(str), String.valueOf(str2));
            return;
        }
        synchronized (this.ay) {
            this.av.put(str, str2);
        }
    }

    public final String c() {
        if (!o) {
            al.c("not allow collect personal info, os version use default value", new Object[0]);
            return SystemUtils.UNKNOWN;
        }
        String str = this.aa;
        if (str != null) {
            return str;
        }
        String str2 = "Android " + ab.b() + ",level " + ab.c();
        this.aa = str2;
        return str2;
    }

    public final void d() {
        synchronized (this.aw) {
            this.Y = UUID.randomUUID().toString();
        }
    }

    public final String e() {
        String str;
        synchronized (this.aw) {
            try {
                if (this.Y == null) {
                    d();
                }
                str = this.Y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final String f(String str) {
        String strRemove;
        if (ap.b(str)) {
            al.d("key should not be empty %s", String.valueOf(str));
            return null;
        }
        synchronized (this.ax) {
            strRemove = this.at.remove(str);
        }
        return strRemove;
    }

    public final String g(String str) {
        String str2;
        if (ap.b(str)) {
            al.d("key should not be empty %s", String.valueOf(str));
            return null;
        }
        synchronized (this.ax) {
            str2 = this.at.get(str);
        }
        return str2;
    }

    public final String j() {
        String str = this.ab;
        if (str != null) {
            return str;
        }
        String strD = ap.d("deviceId", null);
        this.ab = strD;
        if (strD != null) {
            return strD;
        }
        String strI = I();
        this.ab = strI;
        if (TextUtils.isEmpty(strI)) {
            this.ab = J();
        }
        String str2 = this.ab;
        if (str2 == null) {
            return "";
        }
        ap.c("deviceId", str2);
        return this.ab;
    }

    public final synchronized String k() {
        if (!this.n) {
            al.c("not allow collect privacy info, device model use default value", new Object[0]);
            return "fail";
        }
        if (!o) {
            al.c("not allow collect personal info, device model use default value", new Object[0]);
            return SystemUtils.UNKNOWN;
        }
        String str = this.Z;
        if (str != null) {
            return str;
        }
        String strD = ap.d("deviceModel", null);
        this.Z = strD;
        if (strD != null) {
            al.c("collect device model from sp:%s", strD);
            return this.Z;
        }
        String strA = ab.a();
        this.Z = strA;
        al.c("collect device model:%s", strA);
        ap.c("deviceModel", this.Z);
        return this.Z;
    }

    public final synchronized String l() {
        return this.ad;
    }

    public final long m() {
        if (!o) {
            al.c("not allow collect personal info, total rom use default value", new Object[0]);
            return -1L;
        }
        long j = this.af;
        if (j > 0) {
            return j;
        }
        long jE = ab.e();
        this.af = jE;
        return jE;
    }

    public final long n() {
        if (!o) {
            al.c("not allow collect personal info, total ram use default value", new Object[0]);
            return -1L;
        }
        long j = this.ag;
        if (j > 0) {
            return j;
        }
        long jI = ab.i();
        this.ag = jI;
        return jI;
    }

    public final long o() {
        if (!o) {
            al.c("not allow collect personal info, total sdcard use default value", new Object[0]);
            return -1L;
        }
        long j = this.ah;
        if (j > 0) {
            return j;
        }
        long jK = ab.k();
        this.ah = jK;
        return jK;
    }

    public final String p() {
        if (!o) {
            al.c("not allow collect personal info, running cpu type use default value", new Object[0]);
            return SystemUtils.UNKNOWN;
        }
        if (!TextUtils.isEmpty(this.aj)) {
            al.c("get cpu type from so:%s", this.aj);
            return this.aj;
        }
        if (TextUtils.isEmpty(this.ak)) {
            return SystemUtils.UNKNOWN;
        }
        al.c("get cpu type from lib dir:%s", this.ak);
        return this.ak;
    }

    public final String r() {
        try {
            Map<String, ?> all = this.a.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.U) {
                    try {
                        for (Map$Entry<String, ?> map$Entry : all.entrySet()) {
                            try {
                                this.L.put(map$Entry.getKey(), map$Entry.getValue().toString());
                            } catch (Throwable th) {
                                al.a(th);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            al.a(th3);
        }
        if (this.L.isEmpty()) {
            al.c("SDK_INFO is empty", new Object[0]);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry<String, String> map$Entry2 : this.L.entrySet()) {
            sb.append("[");
            sb.append(map$Entry2.getKey());
            sb.append(",");
            sb.append(map$Entry2.getValue());
            sb.append("] ");
        }
        al.c("SDK_INFO = %s", sb.toString());
        b("SDK_INFO", sb.toString());
        return sb.toString();
    }

    public final synchronized Map<String, PlugInBean> s() {
        Map<String, PlugInBean> map = this.al;
        if (map != null && map.size() > 0) {
            HashMap map2 = new HashMap(this.al.size());
            map2.putAll(this.al);
            return map2;
        }
        return null;
    }

    public final String t() {
        String str = this.an;
        if (str != null) {
            return str;
        }
        String strM = ab.m();
        this.an = strM;
        return strM;
    }

    public final Boolean u() {
        if (!o) {
            al.c("not allow collect personal info, is rooted use default value", new Object[0]);
            return Boolean.FALSE;
        }
        Boolean bool = this.ao;
        if (bool != null) {
            return bool;
        }
        Boolean boolValueOf = Boolean.valueOf(ab.q());
        this.ao = boolValueOf;
        return boolValueOf;
    }

    public final String v() {
        if (!o) {
            al.c("not allow collect personal info, rom id use default value", new Object[0]);
            return SystemUtils.UNKNOWN;
        }
        if (this.ap == null) {
            String str = ab.n();
            this.ap = str;
            al.a("ROM ID: %s", str);
        }
        return this.ap;
    }

    public final Map<String, String> w() {
        synchronized (this.ax) {
            try {
                if (this.at.size() <= 0) {
                    return null;
                }
                return new HashMap(this.at);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x() {
        synchronized (this.ax) {
            this.at.clear();
        }
    }

    public final int y() {
        int size;
        synchronized (this.ax) {
            size = this.at.size();
        }
        return size;
    }

    public final Set<String> z() {
        Set<String> setKeySet;
        synchronized (this.ax) {
            setKeySet = this.at.keySet();
        }
        return setKeySet;
    }

    public final synchronized void d(String str) {
        this.ad = String.valueOf(str);
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.aj = str.trim();
    }

    public final String f() {
        if (!ap.b(this.f)) {
            return this.f;
        }
        return this.s;
    }

    public final String g() {
        String str;
        synchronized (this.W) {
            str = this.l;
        }
        return str;
    }

    public static void b(boolean z) {
        am = z;
    }

    public final void b(String str) {
        al.a("change deviceModel，old:%s new:%s", this.Z, str);
        this.Z = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ap.c("deviceModel", str);
    }

    public static synchronized aa b() {
        return as;
    }

    public final synchronized void c(String str) {
        this.ac = String.valueOf(str);
    }

    public final void a(int i, boolean z) {
        al.c("setActivityForeState, hash:%s isFore:%s", Integer.valueOf(i), Boolean.valueOf(z));
        List<Integer> list = this.aA;
        if (z) {
            list.add(Integer.valueOf(i));
        } else {
            list.remove(Integer.valueOf(i));
            this.aA.remove((Object) 0);
        }
        q qVar = this.O;
        if (qVar != null) {
            qVar.setNativeIsAppForeground(this.aA.size() > 0);
        }
    }

    public static synchronized aa a(Context context) {
        aa aaVar;
        aaVar = as;
        if (aaVar == null) {
            aaVar = new aa(context);
            as = aaVar;
        }
        return aaVar;
    }

    public static void a(boolean z) {
        o = z;
    }

    public final void a(String str) {
        this.ab = str;
        if (!TextUtils.isEmpty(str)) {
            ap.c("deviceId", str);
        }
        synchronized (this.az) {
            this.au.put("E8", str);
        }
    }

    public final void a(String str, String str2) {
        if (!ap.b(str) && !ap.b(str2)) {
            synchronized (this.ax) {
                this.at.put(str, str2);
            }
            return;
        }
        al.d("key&value should not be empty %s %s", String.valueOf(str), String.valueOf(str2));
    }

    public final boolean a() {
        boolean z = this.aA.size() > 0;
        al.c("isAppForeground:%s", Boolean.valueOf(z));
        return z;
    }
}
