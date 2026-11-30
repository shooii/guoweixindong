package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.agconnect.exception.AGCServerException;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bv;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wp5 {
    public static volatile boolean a = false;
    public static boolean b = true;
    public static int c = 1000;
    public static int d = 200;
    public static boolean e = false;
    public static int f = 20;
    public static int g;
    public static volatile int h;
    public static ArrayList i = new ArrayList();
    public static ArrayList j = new ArrayList();
    public static volatile boolean k = false;
    public static boolean l = true;
    public static long m = 300000;
    public static boolean n = false;
    public static double o = 0.618d;
    public static boolean p = true;
    public static int q = 80;
    public static int r = 5;
    public static long s = 3600000;
    public static boolean t = false;
    public static boolean u = true;
    public static boolean v = false;
    public static volatile long w = 0;
    public static boolean x = false;
    public static boolean y = true;
    public static long z = -1;
    public static boolean A = true;
    public static int B = 1;
    public static boolean C = false;
    public static int D = 5;
    public static boolean E = false;
    public static String F = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    public static long G = 0;
    public static boolean H = false;
    public static boolean I = false;
    public static int J = 20480;
    public static int K = 10800000;
    public static boolean L = false;

    public static int A() {
        return r;
    }

    public static boolean B() {
        return u;
    }

    public static boolean C() {
        return v;
    }

    public static boolean D() {
        return x;
    }

    public static boolean E() {
        return y;
    }

    public static long F() {
        return z;
    }

    public static boolean G() {
        return E;
    }

    public static boolean H() {
        return C;
    }

    public static String I() {
        return fr5.t(F);
    }

    public static boolean J() {
        return A && B > 0;
    }

    public static int K() {
        return B;
    }

    public static long L() {
        return G;
    }

    public static void a(Context context) {
        if (a) {
            return;
        }
        a = true;
        uq5.i(context, xp5.q(), xp5.s(), new wp5$a(context));
    }

    public static void b(Context context, JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13S");
            if (jSONObjectOptJSONObject != null) {
                try {
                    long jOptInt = jSONObjectOptJSONObject.optInt("at", 123) * 60000;
                    s = jOptInt;
                    eq5.i(sharedPreferences$Editor, "13S_at", jOptInt);
                } catch (Throwable th) {
                    xp5.h(th, "AuthUtil", "requestSdkAuthInterval");
                }
                q(jSONObjectOptJSONObject, sharedPreferences$Editor);
                try {
                    boolean zV = uq5.v(jSONObjectOptJSONObject.optString("nla"), true);
                    u = zV;
                    eq5.k(sharedPreferences$Editor, "13S_nla", zV);
                } catch (Throwable unused) {
                }
                try {
                    boolean zV2 = uq5.v(jSONObjectOptJSONObject.optString("asw"), true);
                    y = zV2;
                    eq5.k(sharedPreferences$Editor, "asw", zV2);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mlpl");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || context == null) {
                        v = false;
                        eq5.g(sharedPreferences$Editor, "13S_mlpl");
                    } else {
                        eq5.j(sharedPreferences$Editor, "13S_mlpl", fr5.o(jSONArrayOptJSONArray.toString()));
                        v = h(context, jSONArrayOptJSONArray);
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    public static void c(uq5$c uq5_c, SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            uq5$c$a uq5_c_a = uq5_c.g;
            if (uq5_c_a != null) {
                boolean z2 = uq5_c_a.a;
                b = z2;
                eq5.k(sharedPreferences$Editor, "exception", z2);
                JSONObject jSONObject = uq5_c_a.c;
                if (jSONObject != null) {
                    c = jSONObject.optInt("fn", c);
                    int iOptInt = jSONObject.optInt("mpn", d);
                    d = iOptInt;
                    if (iOptInt > 500) {
                        d = AGCServerException.UNKNOW_EXCEPTION;
                        iOptInt = 500;
                    }
                    if (iOptInt < 30) {
                        d = 30;
                    }
                    e = uq5.v(jSONObject.optString("igu"), false);
                    f = jSONObject.optInt("ms", f);
                    h = jSONObject.optInt("rot", 0);
                    g = jSONObject.optInt("pms", 0);
                }
                kl5.b(c, e, f, g);
                ml5.f(e, g);
                eq5.h(sharedPreferences$Editor, "fn", c);
                eq5.h(sharedPreferences$Editor, "mpn", d);
                eq5.k(sharedPreferences$Editor, "igu", e);
                eq5.h(sharedPreferences$Editor, "ms", f);
                eq5.h(sharedPreferences$Editor, "rot", h);
                eq5.h(sharedPreferences$Editor, "pms", g);
            }
        } catch (Throwable th) {
            xp5.h(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    public static void d(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("11G");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = uq5.v(jSONObjectOptJSONObject.optString("able"), true);
                l = zV;
                if (zV) {
                    m = jSONObjectOptJSONObject.optInt(bv.aF, zz2.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE) * 1000;
                }
                n = uq5.v(jSONObjectOptJSONObject.optString("fa"), false);
                o = Math.min(1.0d, Math.max(0.2d, jSONObjectOptJSONObject.optDouble("ms", 0.618d)));
                eq5.k(sharedPreferences$Editor, "ca", l);
                eq5.i(sharedPreferences$Editor, "ct", m);
                eq5.k(sharedPreferences$Editor, "11G_fa", n);
                eq5.j(sharedPreferences$Editor, "11G_ms", String.valueOf(o));
            }
        } catch (Throwable th) {
            xp5.h(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean e() {
        return b;
    }

    public static boolean f(long j2) {
        if (!l) {
            return false;
        }
        long jG = gq5.g() - j2;
        long j3 = m;
        return j3 < 0 || jG < j3;
    }

    public static boolean g(Context context, uq5$c uq5_c) {
        SharedPreferences$Editor sharedPreferences$EditorC;
        try {
            sharedPreferences$EditorC = eq5.c(context, "pref");
            try {
                c(uq5_c, sharedPreferences$EditorC);
                m(context);
                JSONObject jSONObject = uq5_c.f;
                if (jSONObject == null) {
                    if (sharedPreferences$EditorC != null) {
                        try {
                            eq5.f(sharedPreferences$EditorC);
                        } catch (Throwable unused) {
                        }
                    }
                    return true;
                }
                b(context, jSONObject, sharedPreferences$EditorC);
                d(jSONObject, sharedPreferences$EditorC);
                p(jSONObject, sharedPreferences$EditorC);
                s(jSONObject, sharedPreferences$EditorC);
                w(jSONObject, sharedPreferences$EditorC);
                v(jSONObject, sharedPreferences$EditorC);
                z(jSONObject, sharedPreferences$EditorC);
                k(jSONObject, sharedPreferences$EditorC);
                n(jSONObject, sharedPreferences$EditorC);
                if (sharedPreferences$EditorC != null) {
                    try {
                        eq5.f(sharedPreferences$EditorC);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            } catch (Throwable unused3) {
                if (sharedPreferences$EditorC == null) {
                    return false;
                }
                try {
                    eq5.f(sharedPreferences$EditorC);
                    return false;
                } catch (Throwable unused4) {
                    return false;
                }
            }
        } catch (Throwable unused5) {
            sharedPreferences$EditorC = null;
        }
    }

    public static boolean h(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (gq5.F(context, jSONArray.getString(i2))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int i() {
        return d;
    }

    public static void j(Context context) {
        if (k) {
            return;
        }
        k = true;
        try {
            b = eq5.l(context, "pref", "exception", b);
            m(context);
        } catch (Throwable th) {
            xp5.h(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            c = eq5.a(context, "pref", "fn", c);
            d = eq5.a(context, "pref", "mpn", d);
            e = eq5.l(context, "pref", "igu", e);
            f = eq5.a(context, "pref", "ms", f);
            h = eq5.a(context, "pref", "rot", 0);
            int iA = eq5.a(context, "pref", "pms", 0);
            g = iA;
            kl5.b(c, e, f, iA);
            ml5.f(e, g);
        } catch (Throwable th2) {
            xp5.h(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            l = eq5.l(context, "pref", "ca", l);
            m = eq5.b(context, "pref", "ct", m);
            n = eq5.l(context, "pref", "11G_fa", n);
            double dDoubleValue = Double.valueOf(eq5.e(context, "pref", "11G_ms", String.valueOf(o))).doubleValue();
            o = dDoubleValue;
            o = Math.max(0.2d, dDoubleValue);
        } catch (Throwable th3) {
            xp5.h(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            x = eq5.l(context, "pref", "fr", x);
        } catch (Throwable th4) {
            xp5.h(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            y = eq5.l(context, "pref", "asw", y);
        } catch (Throwable th5) {
            xp5.h(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            z = eq5.b(context, "pref", "awsi", z);
        } catch (Throwable th6) {
            xp5.h(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            A = eq5.l(context, "pref", "15ua", A);
            B = eq5.a(context, "pref", "15un", B);
            G = eq5.b(context, "pref", "15ust", G);
        } catch (Throwable th7) {
            xp5.h(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            C = eq5.l(context, "pref", "ok9", C);
            D = eq5.a(context, "pref", "ok10", D);
            F = eq5.e(context, "pref", "ok11", F);
        } catch (Throwable th8) {
            xp5.h(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            H = eq5.l(context, "pref", "17ya", false);
            I = eq5.l(context, "pref", "17ym", false);
            K = eq5.a(context, "pref", "17yi", 2) * 3600000;
            J = eq5.a(context, "pref", "17yx", 100) * Encrypter.BUFFER_SIZE;
        } catch (Throwable th9) {
            xp5.h(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            w = gq5.B();
            s = eq5.b(context, "pref", "13S_at", s);
            u = eq5.l(context, "pref", "13S_nla", u);
            p = eq5.l(context, "pref", "13J_able", p);
            q = eq5.a(context, "pref", "13J_c", q);
            r = eq5.a(context, "pref", "13J_t", r);
        } catch (Throwable th10) {
            xp5.h(th10, "AuthUtil", "loadLastAbleState p10");
        }
        uq5.B(context);
        try {
            String strE = eq5.e(context, "pref", "13S_mlpl", null);
            if (!TextUtils.isEmpty(strE)) {
                v = h(context, new JSONArray(fr5.t(strE)));
            }
        } catch (Throwable th11) {
            xp5.h(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean zL = eq5.l(context, "pref", "197a", false);
            String strE2 = eq5.e(context, "pref", "197dv", "");
            String strE3 = eq5.e(context, "pref", "197tv", "");
            if (zL && xp5.a.equals(strE2)) {
                for (String str : xp5.b) {
                    if (str.equals(strE3)) {
                        xp5.a = strE3;
                    }
                }
            }
        } catch (Throwable th12) {
            xp5.h(th12, "AuthUtil", "loadLastAbleState p12");
        }
        try {
            L = eq5.l(context, "pref", "1A6", L);
        } catch (Throwable th13) {
            xp5.h(th13, "AuthUtil", "loadSdkEnableConfig p13");
        }
    }

    public static void k(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean zV = uq5.v(jSONObject2.optString("able"), false);
                eq5.k(sharedPreferences$Editor, "197a", zV);
                if (zV) {
                    eq5.j(sharedPreferences$Editor, "197dv", jSONObject2.optString("sv", ""));
                    eq5.j(sharedPreferences$Editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    eq5.j(sharedPreferences$Editor, "197dv", "");
                    eq5.j(sharedPreferences$Editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static int l() {
        if (h < 0) {
            h = 0;
        }
        return h;
    }

    public static void m(Context context) {
        try {
            er5 er5VarQ = xp5.q();
            er5VarQ.c(b);
            ak5.g(context, er5VarQ);
        } catch (Throwable unused) {
        }
    }

    public static void n(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("1A6");
            if (jSONObject2 != null) {
                boolean zV = uq5.v(jSONObject2.optString("ic"), false);
                eq5.k(sharedPreferences$Editor, "1A6", zV);
                L = zV;
            }
        } catch (Throwable unused) {
        }
    }

    public static long o() {
        return m;
    }

    public static void p(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13J");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = uq5.v(jSONObjectOptJSONObject.optString("able"), true);
                p = zV;
                if (zV) {
                    q = jSONObjectOptJSONObject.optInt(bv.aF, q);
                    r = jSONObjectOptJSONObject.optInt(bv.aI, r);
                }
                eq5.k(sharedPreferences$Editor, "13J_able", p);
                eq5.h(sharedPreferences$Editor, "13J_c", q);
                eq5.h(sharedPreferences$Editor, "13J_t", r);
            }
        } catch (Throwable th) {
            xp5.h(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    public static void q(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zV = uq5.v(jSONObject.optString("re"), false);
            x = zV;
            eq5.k(sharedPreferences$Editor, "fr", zV);
        } catch (Throwable th) {
            xp5.h(th, "AuthUtil", "checkReLocationAble");
        }
    }

    public static boolean r() {
        return l;
    }

    public static void s(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        long jOptInt;
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15O");
            if (jSONObjectOptJSONObject != null) {
                if (uq5.v(jSONObjectOptJSONObject.optString("able"), false) && ((jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fl")) == null || jSONArrayOptJSONArray.length() <= 0 || jSONArrayOptJSONArray.toString().contains(Build.MANUFACTURER))) {
                    jOptInt = jSONObjectOptJSONObject.optInt("iv", 30) * 1000;
                    z = jOptInt;
                } else {
                    jOptInt = -1;
                    z = -1L;
                }
                eq5.i(sharedPreferences$Editor, "awsi", jOptInt);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean t() {
        return n;
    }

    public static double u() {
        return o;
    }

    public static void v(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean zV = uq5.v(jSONObject2.optString("able"), false);
                H = zV;
                eq5.k(sharedPreferences$Editor, "17ya", zV);
                boolean zV2 = uq5.v(jSONObject2.optString("mup"), false);
                I = zV2;
                eq5.k(sharedPreferences$Editor, "17ym", zV2);
                int iOptInt = jSONObject2.optInt("max", 20);
                if (iOptInt > 0) {
                    eq5.h(sharedPreferences$Editor, "17yx", iOptInt);
                    J = iOptInt * Encrypter.BUFFER_SIZE;
                }
                int iOptInt2 = jSONObject2.optInt("inv", 3);
                if (iOptInt2 > 0) {
                    eq5.h(sharedPreferences$Editor, "17yi", iOptInt2);
                    K = iOptInt2 * 3600000;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void w(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15U");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = uq5.v(jSONObjectOptJSONObject.optString("able"), true);
                int iOptInt = jSONObjectOptJSONObject.optInt("yn", B);
                G = jSONObjectOptJSONObject.optLong("sysTime", G);
                eq5.k(sharedPreferences$Editor, "15ua", zV);
                eq5.h(sharedPreferences$Editor, "15un", iOptInt);
                eq5.i(sharedPreferences$Editor, "15ust", G);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean x() {
        return p;
    }

    public static int y() {
        return q;
    }

    public static void z(JSONObject jSONObject, SharedPreferences$Editor sharedPreferences$Editor) {
        int i2;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("17J");
            if (jSONObjectOptJSONObject != null) {
                boolean zV = uq5.v(jSONObjectOptJSONObject.optString("able"), false);
                C = zV;
                eq5.k(sharedPreferences$Editor, "ok9", zV);
                if (zV) {
                    String strOptString = jSONObjectOptJSONObject.optString("auth");
                    String strOptString2 = jSONObjectOptJSONObject.optString("ht");
                    F = strOptString2;
                    eq5.j(sharedPreferences$Editor, "ok11", strOptString2);
                    uq5.v(strOptString, false);
                    E = uq5.v(jSONObjectOptJSONObject.optString("nr"), false);
                    String strOptString3 = jSONObjectOptJSONObject.optString("tm");
                    if (TextUtils.isEmpty(strOptString3) || (i2 = Integer.parseInt(strOptString3)) <= 0 || i2 >= 20) {
                        return;
                    }
                    D = i2;
                    eq5.h(sharedPreferences$Editor, "ok10", i2);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
