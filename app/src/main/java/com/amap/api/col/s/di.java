package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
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
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class di {
    public static volatile ConcurrentHashMap<String, di$c> a = new ConcurrentHashMap<>(8);
    public static volatile List<String> b = Collections.synchronizedList(new ArrayList(8));
    private static volatile ConcurrentHashMap<String, di$b> c = new ConcurrentHashMap<>(8);
    private static Random d = new Random();
    private static ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>(8);
    private static List<ds> f = Collections.synchronizedList(new ArrayList(16));

    public static synchronized String a(String str, String str2) throws bq {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = bs.c;
                        try {
                            if (b == null) {
                                b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !b.contains(str2)) {
                                b.add(str2);
                                String strA = cv.a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strA)) {
                                    a(str2, new JSONObject(strA));
                                }
                            }
                        } catch (Throwable th) {
                            cp.a(th, "hlUtil", "llhl");
                        }
                        if (a != null && a.size() > 0) {
                            if (!a.containsKey(str2)) {
                                return str;
                            }
                            di$c di_c = a.get(str2);
                            if (di_c == null) {
                                return str;
                            }
                            if (a(str, di_c, str2)) {
                                throw new bq("服务QPS超限");
                            }
                            return b(str, di_c, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (bq e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                cp.a(th2, "hlUtil", "pcr");
                return str;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static dn b(String str, String str2) {
        Uri uri;
        try {
            if (c == null) {
                return null;
            }
            if (c.containsKey("app")) {
                di$b di_b = c.get("app");
                if (SystemClock.elapsedRealtime() <= di_b.b) {
                    dn dnVar = di_b.a;
                    if (dnVar != null) {
                        dnVar.e = false;
                    }
                    a(true, str2, str, 1);
                    return dnVar;
                }
                c.remove("app");
            } else if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
                String path = uri.getPath();
                if (c.containsKey(path)) {
                    di$b di_b2 = c.get(path);
                    if (SystemClock.elapsedRealtime() <= di_b2.b) {
                        dn dnVar2 = di_b2.a;
                        if (dnVar2 != null) {
                            dnVar2.e = false;
                        }
                        a(true, str2, str, 2);
                        return dnVar2;
                    }
                    c.remove(path);
                }
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    private static void b(di$c di_c, JSONObject jSONObject) {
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
            di_c.b = map;
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "pdr");
        }
    }

    private static String b(String str, di$c di_c, String str2) {
        try {
            Map<String, String> map = di_c.b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (map.containsKey(authority)) {
                    String str3 = map.get(authority);
                    str = uri.buildUpon().authority(str3).toString();
                    a(str2, authority, str3);
                    return str;
                }
            }
            return str;
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "pdr");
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
    private static List<ds> b() {
        ArrayList arrayList;
        Throwable th;
        ArrayList arrayList2 = null;
        try {
            synchronized (f) {
                try {
                    List<ds> list = f;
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

    private static void a(String str, JSONObject jSONObject) {
        try {
            di$c di_c = new di$c((byte) 0);
            a(di_c, jSONObject);
            b(di_c, jSONObject);
            if (di_c.b == null && di_c.a == null) {
                a(str);
            } else {
                a(str, di_c);
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(cc ccVar, JSONObject jSONObject) {
        if (ccVar == null) {
            return;
        }
        try {
            String strB = ccVar.b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            if (jSONObject == null) {
                a(strB);
            }
            if (!bs.a(jSONObject.optString("able", null), false)) {
                a(strB);
            } else {
                cv.a(bs.c, "Yb3Blbl9odHRwX2NvbnRyb2w", strB, jSONObject.toString());
                a(strB, jSONObject);
            }
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "par");
        }
    }

    public static void a(URL url, dn dnVar) {
        List<String> list;
        try {
            if (c == null) {
                c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = dnVar.b;
            if (map != null && map.containsKey("nb") && (list = dnVar.b.get("nb")) != null && list.size() > 0) {
                String[] strArrSplit = list.get(0).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i = Integer.parseInt(strArrSplit[0]);
                long j = Integer.parseInt(strArrSplit[1]);
                di$b di_b = new di$b((byte) 0);
                di_b.a = dnVar;
                if (j <= 0) {
                    j = 30;
                }
                di_b.b = SystemClock.elapsedRealtime() + (j * 1000);
                if (i == 1) {
                    c.put("app", di_b);
                } else {
                    if (i != 2 || url == null) {
                        return;
                    }
                    c.put(url.getPath(), di_b);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, di$c di_c) {
        try {
            if (a == null) {
                a = new ConcurrentHashMap<>(8);
            }
            a.put(str, di_c);
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "ucr");
        }
    }

    private static void a(di$c di_c, JSONObject jSONObject) {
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
                                di$a di_a = new di$a((byte) 0);
                                di_a.a = jSONObjectOptJSONObject2.optString("begin");
                                di_a.b = jSONObjectOptJSONObject2.optInt("duration");
                                di_a.c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(di_a);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            di_c.a = map;
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "pbr");
        }
    }

    private static synchronized void a(String str) {
        try {
            if (a.containsKey(str)) {
                a.remove(str);
            }
            SharedPreferences$Editor sharedPreferences$EditorA = cv.a(bs.c, "Yb3Blbl9odHRwX2NvbnRyb2w");
            cv.a(sharedPreferences$EditorA, str);
            cv.a(sharedPreferences$EditorA);
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "rc");
        }
    }

    private static boolean a(String str, di$c di_c, String str2) {
        try {
            Map<String, List<di$a>> map = di_c.a;
            if (map != null && map.size() > 0) {
                if (map.containsKey("*")) {
                    Iterator<Map$Entry<String, List<di$a>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (a(it.next().getValue())) {
                            a(false, str2, str, 1);
                            return true;
                        }
                    }
                } else {
                    String path = Uri.parse(str).getPath();
                    if (map.containsKey(path) && a(map.get(path))) {
                        a(false, str2, str, 2);
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            cp.a(th, "hlUtil", "inb");
        }
    }

    private static boolean a(List<di$a> list) {
        if (list != null && list.size() > 0) {
            Iterator<di$a> it = list.iterator();
            while (it.hasNext()) {
                if (a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean a(di$a di_a) {
        if (di_a == null || di_a.c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(di_a.a) && di_a.b > 0) {
            long timeInMillis = jCurrentTimeMillis - cd.a(di_a.a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < di_a.b * 1000) {
                if (di_a.c == 0.0d) {
                    return true;
                }
                Random random = d;
                if (random == null) {
                    random = new Random();
                    d = random;
                }
                random.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                if (d.nextDouble() > di_a.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(boolean z, String str) {
        try {
            Context context = bs.c;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    jSONObject.put("type", cm.g);
                } else {
                    jSONObject.put("type", cm.f);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", cm.a(str));
                String string = jSONObject.toString();
                ds dsVar = new ds(context, "core", "2.0", "O005");
                dsVar.a(string);
                dt.a(dsVar, context);
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, String str2, String str3) {
        try {
            Context context = bs.c;
            if (context != null && !TextUtils.isEmpty(str)) {
                ConcurrentHashMap<String, String> concurrentHashMap = e;
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>(8);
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
                        jSONObject.put("type", cm.j);
                        jSONObject.put("name", str);
                        jSONObject.put("version", cm.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        ds dsVar = new ds(context, "core", "2.0", "O005");
                        dsVar.a(string);
                        dt.a(dsVar, context);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(boolean z, String str, String str2, int i) {
        try {
            Context context = bs.c;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strA = cm.a(str);
                if (z) {
                    jSONObject.put("type", cm.i);
                } else {
                    jSONObject.put("type", cm.h);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", strA);
                jSONObject.put("uri", Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ds dsVar = new ds(context, "core", "2.0", "O005");
                dsVar.a(string);
                List<ds> listSynchronizedList = f;
                if (listSynchronizedList == null) {
                    listSynchronizedList = Collections.synchronizedList(new ArrayList(16));
                    f = listSynchronizedList;
                }
                synchronized (listSynchronizedList) {
                    try {
                        f.add(dsVar);
                        if (f.size() >= 15) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a() {
        try {
            Context context = bs.c;
            if (context == null) {
                return;
            }
            dt.a(b(), context);
        } catch (Throwable unused) {
        }
    }
}
