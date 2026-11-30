package cn.jiguang.commons.L;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import cn.jiguang.commons.p000a.d$a;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c {
    private static final byte[] a = {111, 115, 101, 121, 78, 106, 124, 119, 125, 92, 69, 125, 88, 119, 114, 91, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 126, 109, 101};
    public static int c = 1;
    public static int d = 2;
    public static int e = 2;
    private static volatile List f = null;
    private static volatile List g = null;
    private static List h = null;
    private static List i = null;
    private static final FilenameFilter j = new c$a();

    private static List a(boolean z, boolean z2) {
        List listD;
        cn.jiguang.commons.E.e eVarC;
        int i2;
        cn.jiguang.commons.E.e eVarC2;
        int i3;
        if (z2) {
            listD = c(z);
            eVarC = cn.jiguang.commons.E.e.c();
            i2 = cn.jiguang.commons.E.e.c;
        } else {
            listD = d(z);
            eVarC = cn.jiguang.commons.E.e.c();
            i2 = cn.jiguang.commons.E.e.a;
        }
        eVarC.a(i2);
        boolean z3 = true;
        if (listD != null && !listD.isEmpty() && (!z2 || listD.size() != 1)) {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder("first try:");
        sb.append(z2 ? "api" : "cmd");
        sb.append(", apps:");
        sb.append(listD != null ? listD.size() : 0);
        sb.append(", needFallback:");
        sb.append(z3);
        cn.jiguang.commons.w.a.a("AppUtils", sb.toString());
        if (z3) {
            StringBuilder sb2 = new StringBuilder(z2 ? "api" : "cmd");
            sb2.append(" failed, try ");
            sb2.append(z2 ? "cmd" : "api");
            cn.jiguang.commons.w.a.f("AppUtils", sb2.toString());
            if (z2) {
                listD = d(z);
                eVarC2 = cn.jiguang.commons.E.e.c();
                i3 = cn.jiguang.commons.E.e.a;
            } else {
                listD = c(z);
                eVarC2 = cn.jiguang.commons.E.e.c();
                i3 = cn.jiguang.commons.E.e.c;
            }
            eVarC2.a(i3);
        }
        StringBuilder sb3 = new StringBuilder("final result:");
        sb3.append(listD != null ? listD.size() : 0);
        sb3.append(" apps");
        cn.jiguang.commons.w.a.a("AppUtils", sb3.toString());
        return listD;
    }

    private static String c(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pkg", g(eVar.c));
                jSONObject.put("name", g(eVar.a));
                jSONObject.put("vn", g(eVar.d));
                jSONObject.put("vc", eVar.e);
                jSONObject.put("it", eVar.f);
                jSONObject.put("ts", eVar.g);
                jSONObject.put("fit", eVar.k);
                jSONObject.put("lut", eVar.l);
                jSONObject.put("sm", g(eVar.h));
                jSONObject.put("ss", g(eVar.i));
                jSONObject.put("sa", g(eVar.j));
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "convert basic json failed: " + e2.getMessage(), e2);
            return "[]";
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    private static boolean d(int i2, List list) {
        List list2;
        int size;
        try {
            String strC = c(list);
            String strD = d(list);
            StringBuilder sb = new StringBuilder("save key=");
            sb.append(i2);
            sb.append(",basicSize=");
            sb.append(strC != null ? strC.length() : 0);
            sb.append(",serviceSize=");
            sb.append(strD != null ? strD.length() : 0);
            cn.jiguang.commons.w.a.a("AppUtils", sb.toString());
            e(i2, list);
            StringBuilder sb2 = new StringBuilder("me ca up, configId=");
            sb2.append(i2);
            sb2.append(", s=");
            if (1100 == i2) {
                if (f != null) {
                    list2 = f;
                    size = list2.size();
                } else {
                    size = 0;
                }
            } else if (g != null) {
                list2 = g;
                size = list2.size();
            } else {
                size = 0;
            }
            sb2.append(size);
            cn.jiguang.commons.w.a.a("AppUtils", sb2.toString());
            String strE = e(i2);
            String strF = f(i2);
            boolean zC = m.c(strE, strC);
            boolean zC2 = m.c(strF, strD);
            boolean z = zC && zC2;
            cn.jiguang.commons.w.a.a("AppUtils", "save c al, configId=" + i2 + ", bs=" + zC + ", ss=" + zC2 + ", als=" + z);
            return z;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "save failed:key=" + i2 + "," + e2.getMessage(), e2);
            return false;
        }
    }

    public static List e() {
        try {
            String strJ = m.j(d$a.i);
            if (TextUtils.isEmpty(strJ)) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(strJ);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
                eVar.c = jSONObject.optString("pkg", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("svcs");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    String[] strArr = new String[jSONArrayOptJSONArray.length()];
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        strArr[i3] = jSONArrayOptJSONArray.optString(i3, "");
                    }
                    eVar.n = strArr;
                }
                arrayList.add(eVar);
            }
            cn.jiguang.commons.w.a.a("AppUtils", "service info loaded: " + arrayList.size() + " apps");
            return arrayList;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "load service info failed: " + e2.getMessage(), e2);
            return Collections.EMPTY_LIST;
        }
    }

    public static List f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return Collections.EMPTY_LIST;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    cn.jiguang.commons.p001c.e eVarA = a(jSONArray.getJSONObject(i2));
                    if (eVarA != null) {
                        arrayList.add(eVarA);
                    }
                } catch (Exception e2) {
                    cn.jiguang.commons.w.a.a("AppUtils", "parse app info failed at index " + i2 + ": " + e2.getMessage(), e2);
                }
            }
            cn.jiguang.commons.w.a.a("AppUtils", "parsed app list: " + arrayList.size() + " items");
            return arrayList;
        } catch (Exception e3) {
            cn.jiguang.commons.w.a.a("AppUtils", "json parse failed: " + e3.getMessage(), e3);
            return a();
        }
    }

    private static String g(String str) {
        return str != null ? str : "";
    }

    private static String f(int i2) {
        return 1110 == i2 ? d$a.l : d$a.i;
    }

    private static String e(int i2) {
        return 1110 == i2 ? d$a.k : d$a.h;
    }

    private static List e(String str) {
        try {
            String strJ = m.j(str);
            if (TextUtils.isEmpty(strJ)) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(strJ);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
                eVar.c = jSONObject.optString("pkg", "");
                eVar.a = jSONObject.optString("name", "");
                eVar.d = jSONObject.optString("vn", "");
                eVar.e = jSONObject.optInt("vc", 0);
                eVar.f = jSONObject.optInt("it", 0);
                eVar.g = jSONObject.optInt("ts", 0);
                eVar.k = jSONObject.optLong("fit", 0L);
                eVar.l = jSONObject.optLong("lut", 0L);
                eVar.h = jSONObject.optString("sm", "");
                eVar.i = jSONObject.optString("ss", "");
                eVar.j = jSONObject.optString("sa", "");
                arrayList.add(eVar);
            }
            return arrayList;
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static List e(boolean z) {
        int iA;
        ArrayList arrayList = new ArrayList();
        try {
            if (u.j()) {
                String strA = m.a();
                if (!TextUtils.isEmpty(strA)) {
                    File file = new File(strA);
                    if (file.exists() && file.isDirectory()) {
                        String[] list = file.list(j);
                        if (list != null && list.length > 0) {
                            boolean zA = cn.jiguang.commons.p005g.l.a().a(1105, z);
                            if (zA) {
                                try {
                                    iA = t.a(z);
                                } catch (Throwable th) {
                                    cn.jiguang.commons.w.a.c("AppUtils", "throwable=" + th);
                                    iA = 0;
                                }
                            } else {
                                iA = 0;
                            }
                            for (String str : list) {
                                arrayList.add(a(str, zA, iA));
                            }
                        }
                    }
                }
                return arrayList;
            }
            cn.jiguang.commons.w.a.f("AppUtils", "No permission to read external storage");
        } catch (Exception unused) {
        }
        if (arrayList.size() > 0) {
            c(1110, arrayList);
        }
        return arrayList;
    }

    public static Map e(List list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(a(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (eVar != null && !TextUtils.isEmpty(eVar.c)) {
                map.put(eVar.c, eVar);
            }
        }
        return map;
    }

    private static void e(int i2, List list) {
        if (1110 == i2) {
            g = list;
        } else {
            f = list;
        }
    }

    public static cn.jiguang.commons.p001c.e c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
        eVar.c = str;
        eVar.a = "";
        eVar.d = "";
        eVar.e = 0;
        eVar.f = 0;
        eVar.g = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        eVar.k = jCurrentTimeMillis;
        eVar.l = jCurrentTimeMillis;
        eVar.h = "";
        eVar.i = "";
        eVar.j = "";
        eVar.m = new String[0];
        eVar.n = new String[0];
        return eVar;
    }

    public static List c(int i2) {
        if (1100 == i2) {
            if (f == null || f.size() <= 0) {
                f = e(d$a.h);
            }
            return f;
        }
        if (1110 != i2) {
            return null;
        }
        if (g == null || g.size() <= 0) {
            g = e(d$a.k);
        }
        return g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d A[Catch: all -> 0x0058, TryCatch #1 {all -> 0x0058, blocks: (B:11:0x0047, B:13:0x004d, B:17:0x0067, B:16:0x005d), top: B:22:0x0047 }] */
    private static List c(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i2;
        List list = null;
        try {
            if (!cn.jiguang.commons.p005g.l.a().a(1108, z)) {
                cn.jiguang.commons.w.a.f("AppUtils", "App list API collection is disabled by user or server config");
                return null;
            }
            PackageManager packageManager = h.a().getPackageManager();
            List list2 = (List) packageManager.getClass().getDeclaredMethod(n.c(a), Integer.TYPE).invoke(packageManager, Integer.valueOf(t.a(z)));
            if (list2 != null) {
                try {
                    if (list2.isEmpty()) {
                        aVarF = cn.jiguang.commons.A.a.f();
                        i2 = 3027;
                    } else {
                        aVarF = cn.jiguang.commons.A.a.f();
                        i2 = 3025;
                    }
                } catch (Throwable th) {
                    list = list2;
                    th = th;
                    cn.jiguang.commons.w.a.f("AppUtils", "getInstalledAppsFromApi failed: " + th.getMessage());
                    cn.jiguang.commons.A.a.f().d((Object) 3002);
                    return list;
                }
            } else {
                aVarF = cn.jiguang.commons.A.a.f();
                i2 = 3027;
            }
            aVarF.d(i2);
            return list2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static Map c() {
        try {
            List<cn.jiguang.commons.p001c.e> listC = c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR);
            if (listC != null && !listC.isEmpty()) {
                HashMap map = new HashMap(a(listC.size()));
                for (cn.jiguang.commons.p001c.e eVar : listC) {
                    if (eVar != null && !TextUtils.isEmpty(eVar.c)) {
                        map.put(eVar.c, eVar);
                    }
                }
                cn.jiguang.commons.w.a.a("AppUtils", "loaded cached app map: " + map.size() + " apps");
                return map;
            }
            cn.jiguang.commons.w.a.a("AppUtils", "no cached app list for signature comparison");
            return Collections.EMPTY_MAP;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "load cached app map failed: " + e2.getMessage(), e2);
            return Collections.EMPTY_MAP;
        }
    }

    private static void c(int i2, List list) {
        try {
            StringBuilder sb = new StringBuilder("save app list files only start, configId=");
            sb.append(i2);
            sb.append(", size=");
            sb.append(list != null ? list.size() : 0);
            cn.jiguang.commons.w.a.a("AppUtils", sb.toString());
            a(i2, list);
            cn.jiguang.commons.w.a.a("AppUtils", "save app list files only end, configId=" + i2 + ", success=" + d(i2, list));
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "save app list files only failed:key=" + i2 + "," + e2.getMessage(), e2);
        }
    }

    public static cn.jiguang.commons.p001c.e a(PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        try {
            cn.jiguang.commons.p005g.l lVarA = cn.jiguang.commons.p005g.l.a();
            try {
                return a(packageInfo, lVarA.a(1300, z), lVarA.a(1038, z), lVarA.a(1034, z), lVarA.a(1039, z), lVarA.a(1033, z), lVarA.a(AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT, z));
            } catch (Exception e2) {
                e = e2;
                packageInfo2 = packageInfo;
                cn.jiguang.commons.w.a.c("AppUtils", "get config err:" + e.getMessage());
                return a(packageInfo2, false, false, false, false, false, false);
            }
        } catch (Exception e3) {
            e = e3;
            packageInfo2 = packageInfo;
        }
    }

    private static cn.jiguang.commons.p001c.e a(PackageInfo packageInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (packageInfo == null) {
            return null;
        }
        try {
            cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
            eVar.c = packageInfo.packageName;
            eVar.d = packageInfo.versionName;
            eVar.e = packageInfo.versionCode;
            eVar.k = t.a(packageInfo, z3);
            eVar.l = t.d(packageInfo, z4);
            try {
                eVar.a = t.a(packageInfo);
            } catch (Exception unused) {
                eVar.a = packageInfo.packageName;
            }
            eVar.f = t.c(packageInfo, z5);
            eVar.m = t.f(packageInfo, z);
            eVar.h = t.e(packageInfo, z2);
            eVar.i = t.g(packageInfo, z2);
            eVar.j = t.h(packageInfo, z2);
            eVar.n = t.d(packageInfo);
            eVar.g = t.c(packageInfo.packageName, z6);
            return eVar;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "Error converting package info: " + packageInfo.packageName, e2);
            return null;
        }
    }

    private static cn.jiguang.commons.p001c.e a(String str, boolean z, int i2) {
        cn.jiguang.commons.p001c.e eVarA;
        if (!z) {
            return d(str);
        }
        try {
            PackageInfo packageInfoA = t.a(str, false, i2, true);
            if (packageInfoA != null && (eVarA = a(packageInfoA, false)) != null) {
                return eVarA;
            }
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.c("AppUtils", "create app info from pkg err:" + e2.getMessage());
        }
        return d(str);
    }

    private static cn.jiguang.commons.p001c.e a(JSONObject jSONObject) {
        try {
            cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
            eVar.a = jSONObject.optString("name", "");
            eVar.c = jSONObject.optString("pkg", "");
            eVar.d = jSONObject.optString("vn", "");
            eVar.e = jSONObject.optInt("vc", 0);
            eVar.f = jSONObject.optInt("it", 0);
            eVar.g = jSONObject.optInt("ts", 0);
            eVar.k = jSONObject.optLong("fit", 0L);
            eVar.l = jSONObject.optLong("lut", 0L);
            eVar.h = jSONObject.optString("sm", "");
            eVar.i = jSONObject.optString("ss", "");
            eVar.j = jSONObject.optString("sa", "");
            return eVar;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "parse app info from json failed: " + e2.getMessage(), e2);
            return null;
        }
    }

    private static String a(String str, String str2) {
        return (TextUtils.equals(str, str2) || WakedResultReceiver.CONTEXT_KEY.equals(str2)) ? WakedResultReceiver.CONTEXT_KEY : str;
    }

    public static String a(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
                if (eVar != null && !TextUtils.isEmpty(eVar.c)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", g(eVar.a));
                    jSONObject.put("pkg", g(eVar.c));
                    jSONObject.put("vn", g(eVar.d));
                    jSONObject.put("vc", eVar.e);
                    jSONObject.put("it", eVar.f);
                    jSONObject.put("ts", eVar.g);
                    jSONObject.put("fit", eVar.k);
                    jSONObject.put("lut", eVar.l);
                    jSONObject.put("sm", g(eVar.h));
                    jSONObject.put("ss", g(eVar.i));
                    jSONObject.put("sa", g(eVar.j));
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString();
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "Error converting app list to JSON", e2);
            return null;
        }
    }

    public static List a() {
        try {
            List list = h;
            if (list != null && list.size() > 0) {
                return h;
            }
            List listF = f(m.j(d$a.j));
            h = listF;
            return listF;
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static List a(int i2, boolean z, boolean z2) {
        try {
            List listA = a(z);
            if (listA != null && !listA.isEmpty()) {
                List listA2 = a(listA, z);
                if (listA2 != null && listA2.size() > 0) {
                    c(i2, listA2);
                }
                if (z2) {
                    cn.jiguang.commons.p002d.c.a().a(i2, listA2);
                }
                return listA2;
            }
            cn.jiguang.commons.w.a.f("AppUtils", "no apps found");
            return Collections.EMPTY_LIST;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "Error getting installed apps info", e2);
            return Collections.EMPTY_LIST;
        }
    }

    public static List a(List list, boolean z) {
        cn.jiguang.commons.p001c.e eVarA;
        if (list == null || list.isEmpty()) {
            cn.jiguang.commons.w.a.f("AppUtils", "PackageInfo list is null or empty");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list.size());
        cn.jiguang.commons.p005g.l lVarA = cn.jiguang.commons.p005g.l.a();
        boolean zA = lVarA.a(1300, z);
        boolean zA2 = lVarA.a(1038, z);
        boolean zA3 = lVarA.a(1034, z);
        boolean zA4 = lVarA.a(1039, z);
        boolean zA5 = lVarA.a(1033, z);
        boolean zA6 = lVarA.a(AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT, z);
        Map mapC = c();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PackageInfo packageInfo = (PackageInfo) it.next();
                if (packageInfo != null && (eVarA = a(packageInfo, zA, zA2, zA3, zA4, zA5, zA6)) != null) {
                    a(eVarA, mapC);
                    arrayList.add(eVarA);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "Error converting package info list", e2);
            return arrayList;
        }
    }

    public static List a(boolean z) {
        try {
            return a(z, e == c);
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.c("AppUtils", "get installed apps err:" + e2.getMessage());
            return null;
        }
    }

    private static int a(int i2) {
        return ((int) (i2 / 0.75f)) + 1;
    }

    private static void a(int i2, List list) {
        try {
            List listE = e(e(i2));
            if (listE == null || listE.isEmpty()) {
                cn.jiguang.commons.w.a.a("AppUtils", "no old cache, sk bk:key=" + i2);
                return;
            }
            cn.jiguang.commons.w.a.a("AppUtils", "bk c :key=" + i2 + ",size=" + listE.size());
            h = listE;
            String strA = a(listE);
            StringBuilder sb = new StringBuilder("bk json data size:key=");
            sb.append(i2);
            sb.append(",size=");
            sb.append(strA != null ? strA.length() : 0);
            cn.jiguang.commons.w.a.a("AppUtils", sb.toString());
            m.c(d(i2), strA);
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "backup err:key=" + i2 + "," + e2.getMessage(), e2);
        }
    }

    private static void a(cn.jiguang.commons.p001c.e eVar, Map map) {
        cn.jiguang.commons.p001c.e eVar2;
        if (eVar != null) {
            try {
                if (!TextUtils.isEmpty(eVar.c) && (eVar2 = (cn.jiguang.commons.p001c.e) map.get(eVar.c)) != null) {
                    eVar.h = a(eVar.h, eVar2.h);
                    eVar.i = a(eVar.i, eVar2.i);
                    eVar.j = a(eVar.j, eVar2.j);
                }
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.c("AppUtils", "process sign cmp failed:" + e2.getMessage());
            }
        }
    }

    public static void a(String str) {
        try {
            f = null;
            g = null;
            ac.a().a(str);
            cn.jiguang.commons.w.a.a("AppUtils", "cache cleared:key=" + str);
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "clear cache err:key=" + str + "," + e2.getMessage(), e2);
        }
    }

    private static String d(int i2) {
        return 1110 == i2 ? d$a.m : d$a.j;
    }

    private static String d(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
                String[] strArr = eVar.n;
                if (strArr != null && strArr.length > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pkg", g(eVar.c));
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str : eVar.n) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONArray2.put(str);
                        }
                    }
                    jSONObject.put("svcs", jSONArray2);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString();
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "convert service json failed: " + e2.getMessage(), e2);
            return "[]";
        }
    }

    public static List d() {
        List list = i;
        if (list != null && list.size() > 0) {
            return i;
        }
        List listE = e();
        i = listE;
        return listE;
    }

    private static List d(boolean z) {
        int iA;
        cn.jiguang.commons.A.a aVarF;
        int i2 = 3028;
        try {
            if (!cn.jiguang.commons.p005g.l.a().a(1109, z)) {
                cn.jiguang.commons.w.a.f("AppUtils", "App list CMD collection is disabled by user or server config");
                return null;
            }
            List<String> listA = aa.a();
            if (listA != null && !listA.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                boolean zA = cn.jiguang.commons.p005g.l.a().a(1105, z);
                if (zA) {
                    try {
                        iA = t.a(z);
                    } catch (Throwable th) {
                        cn.jiguang.commons.w.a.c("AppUtils", "throwable=" + th);
                        iA = 0;
                    }
                } else {
                    iA = 0;
                }
                for (String str : listA) {
                    if (!TextUtils.isEmpty(str)) {
                        PackageInfo packageInfoA = zA ? t.a(str, z, iA, true) : null;
                        if (packageInfoA == null) {
                            packageInfoA = new PackageInfo();
                            packageInfoA.packageName = str;
                        }
                        arrayList.add(packageInfoA);
                    }
                }
                if (arrayList.isEmpty()) {
                    aVarF = cn.jiguang.commons.A.a.f();
                } else {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i2 = 3026;
                }
                aVarF.d(i2);
                return arrayList;
            }
            cn.jiguang.commons.A.a.f().d((Object) 3028);
            return null;
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.a("AppUtils", "Error getting installed apps from shell", e2);
            cn.jiguang.commons.A.a.f().d((Object) 3002);
            return null;
        }
    }

    private static cn.jiguang.commons.p001c.e d(String str) {
        cn.jiguang.commons.p001c.e eVar = new cn.jiguang.commons.p001c.e();
        eVar.c = str;
        return eVar;
    }
}
