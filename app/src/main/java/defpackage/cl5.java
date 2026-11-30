package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.analytics.pro.g;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class cl5 {
    public static volatile ConcurrentHashMap a = new ConcurrentHashMap(8);
    public static volatile List b = Collections.synchronizedList(new ArrayList(8));
    public static volatile ConcurrentHashMap c = new ConcurrentHashMap(8);
    public static Random d = new Random();
    public static ConcurrentHashMap e = new ConcurrentHashMap(8);
    public static List f = Collections.synchronizedList(new ArrayList(16));

    public static synchronized String a(String str, String str2) {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = uq5.g;
                        try {
                            if (b == null) {
                                b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !b.contains(str2)) {
                                b.add(str2);
                                String strD = gk5.d(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strD)) {
                                    g(str2, new JSONObject(strD));
                                }
                            }
                        } catch (Throwable th) {
                            xj5.c(th, "hlUtil", "llhl");
                        }
                        if (a != null && a.size() > 0) {
                            if (!a.containsKey(str2)) {
                                return str;
                            }
                            cl5$c cl5_c = (cl5$c) a.get(str2);
                            if (cl5_c == null) {
                                return str;
                            }
                            if (m(str, cl5_c, str2)) {
                                throw new sq5("服务QPS超限");
                            }
                            return p(str, cl5_c, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (sq5 e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                xj5.c(th2, "hlUtil", "pcr");
                return str;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static void b() {
        try {
            Context context = uq5.g;
            if (context == null) {
                return;
            }
            ml5.e(q(), context);
        } catch (Throwable unused) {
        }
    }

    public static void c(cl5$c cl5_c, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("block");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            HashMap map = new HashMap(8);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("api");
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!strOptString.startsWith("/")) {
                            strOptString = "/".concat(strOptString);
                        }
                        if (strOptString.endsWith("/")) {
                            strOptString = strOptString.substring(0, strOptString.length() - 1);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 != null) {
                                cl5$a cl5_a = new cl5$a((byte) 0);
                                cl5_a.a = jSONObjectOptJSONObject2.optString("begin");
                                cl5_a.b = jSONObjectOptJSONObject2.optInt("duration");
                                cl5_a.c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(cl5_a);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cl5_c.a = map;
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "pbr");
        }
    }

    public static synchronized void d(String str) {
        try {
            if (a.containsKey(str)) {
                a.remove(str);
            }
            SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(uq5.g, "Yb3Blbl9odHRwX2NvbnRyb2w");
            gk5.g(sharedPreferences$EditorC, str);
            gk5.f(sharedPreferences$EditorC);
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "rc");
        }
    }

    public static void e(String str, cl5$c cl5_c) {
        try {
            if (a == null) {
                a = new ConcurrentHashMap(8);
            }
            a.put(str, cl5_c);
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "ucr");
        }
    }

    public static void f(String str, String str2, String str3) {
        try {
            Context context = uq5.g;
            if (context != null && !TextUtils.isEmpty(str)) {
                ConcurrentHashMap concurrentHashMap = e;
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap(8);
                    e = concurrentHashMap;
                }
                synchronized (concurrentHashMap) {
                    try {
                        if (e.containsKey(str2)) {
                            return;
                        }
                        e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put(g.y, hj5.l);
                        jSONObject.put("name", str);
                        jSONObject.put("version", hj5.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        ll5 ll5Var = new ll5(context, "core", "2.0", "O005");
                        ll5Var.a(string);
                        ml5.d(ll5Var, context);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void g(String str, JSONObject jSONObject) {
        try {
            cl5$c cl5_c = new cl5$c((byte) 0);
            c(cl5_c, jSONObject);
            r(cl5_c, jSONObject);
            if (cl5_c.b == null && cl5_c.a == null) {
                d(str);
            } else {
                e(str, cl5_c);
            }
        } catch (Throwable unused) {
        }
    }

    public static void h(URL url, gl5 gl5Var) {
        List list;
        try {
            if (c == null) {
                c = new ConcurrentHashMap(8);
            }
            Map map = gl5Var.b;
            if (map != null && map.containsKey("nb") && (list = (List) gl5Var.b.get("nb")) != null && list.size() > 0) {
                String[] strArrSplit = ((String) list.get(0)).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                long j = Integer.parseInt(strArrSplit[1]);
                cl5$b cl5_b = new cl5$b((byte) 0);
                cl5_b.a = gl5Var;
                if (j <= 0) {
                    j = 30;
                }
                cl5_b.b = SystemClock.elapsedRealtime() + (j * 1000);
                if (i == 1) {
                    c.put("app", cl5_b);
                } else {
                    if (i != 2 || url == null) {
                        return;
                    }
                    c.put(url.getPath(), cl5_b);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized void i(er5 er5Var, JSONObject jSONObject) {
        if (er5Var == null) {
            return;
        }
        try {
            String strA = er5Var.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            if (jSONObject == null) {
                d(strA);
            }
            if (!uq5.v(jSONObject.optString("able", null), false)) {
                d(strA);
            } else {
                gk5.e(uq5.g, "Yb3Blbl9odHRwX2NvbnRyb2w", strA, jSONObject.toString());
                g(strA, jSONObject);
            }
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "par");
        }
    }

    public static void j(boolean z, String str) {
        try {
            Context context = uq5.g;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                jSONObject.put(g.y, z ? hj5.i : hj5.h);
                jSONObject.put("name", str);
                jSONObject.put("version", hj5.a(str));
                String string = jSONObject.toString();
                ll5 ll5Var = new ll5(context, "core", "2.0", "O005");
                ll5Var.a(string);
                ml5.d(ll5Var, context);
            }
        } catch (Throwable unused) {
        }
    }

    public static void k(boolean z, String str, String str2, int i) {
        String str3;
        Integer num;
        try {
            Context context = uq5.g;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strA = hj5.a(str);
                if (z) {
                    str3 = g.y;
                    num = hj5.k;
                } else {
                    str3 = g.y;
                    num = hj5.j;
                }
                jSONObject.put(str3, num);
                jSONObject.put("name", str);
                jSONObject.put("version", strA);
                jSONObject.put("uri", Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ll5 ll5Var = new ll5(context, "core", "2.0", "O005");
                ll5Var.a(string);
                List listSynchronizedList = f;
                if (listSynchronizedList == null) {
                    listSynchronizedList = Collections.synchronizedList(new ArrayList(16));
                    f = listSynchronizedList;
                }
                synchronized (listSynchronizedList) {
                    try {
                        f.add(ll5Var);
                        if (f.size() >= 15) {
                            b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean l(cl5$a cl5_a) {
        if (cl5_a == null || cl5_a.c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(cl5_a.a) && cl5_a.b > 0) {
            long timeInMillis = jCurrentTimeMillis - fr5.g(cl5_a.a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < cl5_a.b * 1000) {
                if (cl5_a.c == 0.0d) {
                    return true;
                }
                Random random = d;
                if (random == null) {
                    random = new Random();
                    d = random;
                }
                random.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                if (d.nextDouble() > cl5_a.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(String str, cl5$c cl5_c, String str2) {
        try {
            Map map = cl5_c.a;
            if (map != null && map.size() > 0) {
                if (map.containsKey("*")) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (n((List) ((Map$Entry) it.next()).getValue())) {
                            k(false, str2, str, 1);
                            return true;
                        }
                    }
                } else {
                    String path = Uri.parse(str).getPath();
                    if (map.containsKey(path) && n((List) map.get(path))) {
                        k(false, str2, str, 2);
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "inb");
        }
    }

    public static boolean n(List list) {
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (l((cl5$a) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static gl5 o(String str, String str2) {
        Uri uri;
        String path = "app";
        try {
            if (c == null) {
                return null;
            }
            if (!c.containsKey("app")) {
                if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
                    path = uri.getPath();
                    if (c.containsKey(path)) {
                        cl5$b cl5_b = (cl5$b) c.get(path);
                        if (SystemClock.elapsedRealtime() <= cl5_b.b) {
                            gl5 gl5Var = cl5_b.a;
                            if (gl5Var != null) {
                                gl5Var.e = false;
                            }
                            k(true, str2, str, 2);
                            return gl5Var;
                        }
                    }
                }
                return null;
            }
            cl5$b cl5_b2 = (cl5$b) c.get("app");
            if (SystemClock.elapsedRealtime() <= cl5_b2.b) {
                gl5 gl5Var2 = cl5_b2.a;
                if (gl5Var2 != null) {
                    gl5Var2.e = false;
                }
                k(true, str2, str, 1);
                return gl5Var2;
            }
            c.remove(path);
            return null;
        } catch (Throwable unused) {
        }
    }

    public static String p(String str, cl5$c cl5_c, String str2) {
        try {
            Map map = cl5_c.b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (map.containsKey(authority)) {
                    String str3 = (String) map.get(authority);
                    str = uri.buildUpon().authority(str3).toString();
                    f(str2, authority, str3);
                    return str;
                }
            }
            return str;
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "pdr");
            return str;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001f */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0028, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List q() {
        ArrayList arrayList;
        Throwable th;
        ArrayList arrayList2 = null;
        try {
            synchronized (f) {
                try {
                    List list = f;
                    if (list != null && list.size() > 0) {
                        arrayList = new ArrayList();
                        arrayList.addAll(f);
                        f.clear();
                        arrayList2 = arrayList;
                    }
                    return arrayList2;
                } catch (Throwable th2) {
                    arrayList = arrayList2;
                    th = th2;
                }
            }
            while (true) {
                try {
                    break;
                } catch (Throwable unused) {
                    return arrayList;
                }
            }
            throw th;
            while (true) {
                break;
                break;
            }
            throw th;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void r(cl5$c cl5_c, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domainMap");
            if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
                return;
            }
            HashMap map = new HashMap(8);
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayNames.optString(i);
                map.put(strOptString, jSONObjectOptJSONObject.optString(strOptString));
            }
            cl5_c.b = map;
        } catch (Throwable th) {
            xj5.c(th, "hlUtil", "pdr");
        }
    }
}
