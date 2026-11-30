package cn.jiguang.commons.E;

import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.p001c.l;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j extends cn.jiguang.commons.p000a.c {
    private j() {
    }

    private List c(boolean z, int i) {
        if (i <= 0) {
            return null;
        }
        return n.a().c(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, z);
    }

    private List d(boolean z, int i) {
        cn.jiguang.commons.p001c.e eVar;
        List<l> listC = n.a().c(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, z);
        if (listC == null || listC.isEmpty()) {
            return new ArrayList();
        }
        List listC2 = n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, z);
        if (listC2 == null || listC2.isEmpty()) {
            return new ArrayList();
        }
        Map mapA = a(listC2);
        HashSet hashSet = new HashSet();
        for (l lVar : listC) {
            if (a(lVar) && (eVar = (cn.jiguang.commons.p001c.e) mapA.get(lVar.e)) != null) {
                hashSet.add(eVar);
            }
        }
        return new ArrayList(hashSet);
    }

    public static int e() {
        return ac.a().a("rrpt", 1);
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            int iD = d();
            int iE = e();
            cn.jiguang.commons.w.a.a("JAppRunning", "report running app type:" + iD);
            cn.jiguang.commons.w.a.a("JAppRunning", "report running process type:" + iE);
            List listA = a(z, iD);
            List listC = c(z, iE);
            StringBuilder sb = new StringBuilder("collected running apps:");
            sb.append(listA != null ? listA.size() : 0);
            cn.jiguang.commons.w.a.a("JAppRunning", sb.toString());
            StringBuilder sb2 = new StringBuilder("collected running processes:");
            sb2.append(listC != null ? listC.size() : 0);
            cn.jiguang.commons.w.a.a("JAppRunning", sb2.toString());
            JSONObject jSONObjectA = a(listA, listC);
            if (jSONObjectA == null) {
                cn.jiguang.commons.w.a.f("JAppRunning", "no running data to report");
                return;
            }
            cn.jiguang.commons.w.a.a("JAppRunning", "reporting running data ok");
            p.e().a(jSONObjectA, "app_running");
            super.d("JAppRunning");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppRunning", "running err:" + e.getMessage());
        }
    }

    public /* synthetic */ j(j$a j_a) {
        this();
    }

    public static j c() {
        return j$b.a();
    }

    public static void c(int i) {
        ac.a().c("rrpt", i);
    }

    public static int d() {
        return ac.a().a("rrat", 1);
    }

    private List a(boolean z, int i) {
        if (i <= 0) {
            return null;
        }
        return d(z, i);
    }

    public Map a(List list) {
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (a(eVar)) {
                map.put(eVar.c, eVar);
            }
        }
        return map;
    }

    private JSONArray a(List list, boolean z) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObjectA = a(it.next(), z);
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                }
            } catch (Exception unused) {
            }
        }
        if (jSONArray.length() > 0) {
            return jSONArray;
        }
        return null;
    }

    private JSONObject a(Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        if (z) {
            try {
                if (obj instanceof cn.jiguang.commons.p001c.e) {
                    return ((cn.jiguang.commons.p001c.e) obj).e(128);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        if (z || !(obj instanceof l)) {
            return null;
        }
        return ((l) obj).a(128);
    }

    private JSONObject a(List list, List list2) {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = true;
            JSONArray jSONArrayA = a(list, true);
            if (jSONArrayA == null || jSONArrayA.length() <= 0) {
                z = false;
            } else {
                jSONObject.put("app", jSONArrayA);
                z = true;
            }
            JSONArray jSONArrayA2 = a(list2, false);
            if (jSONArrayA2 == null || jSONArrayA2.length() <= 0) {
                z2 = z;
            } else {
                jSONObject.put("process", jSONArrayA2);
            }
            if (z2) {
                return jSONObject;
            }
            return null;
        } catch (JSONException unused) {
        }
    }

    public static void a(int i) {
        ac.a().c("rrat", i);
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppRunning";
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("app_type", 0);
            int iOptInt2 = jSONObjectOptJSONObject.optInt("process_type", 0);
            a(iOptInt);
            c(iOptInt2);
            a(z);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppRunning", "doBusiness with command err: " + th.getMessage());
        }
    }

    private boolean a(cn.jiguang.commons.p001c.e eVar) {
        return (eVar == null || TextUtils.isEmpty(eVar.c)) ? false : true;
    }

    private boolean a(l lVar) {
        return (lVar == null || TextUtils.isEmpty(lVar.e)) ? false : true;
    }
}
