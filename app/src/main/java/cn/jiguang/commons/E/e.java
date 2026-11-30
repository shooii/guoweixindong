package cn.jiguang.commons.E;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.u;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends cn.jiguang.commons.p000a.c {
    public static int a = 0;
    public static int c = 1;
    public static int d = 0;
    private static int e = 0;
    private static int f = 1;

    public static e c() {
        return e$a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v2, types: [cn.jiguang.commons.g.p] */
    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i;
        try {
            List listC = n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, z);
            StringBuilder sb = new StringBuilder("app list data size:");
            int i2 = 0;
            sb.append(listC == null ? 0 : listC.size());
            sb.append(", isCmd:");
            sb.append(z);
            cn.jiguang.commons.w.a.a("JAppList", sb.toString());
            if (listC == null || listC.isEmpty()) {
                cn.jiguang.commons.w.a.f("JAppList", "app list empty");
                aVarF = cn.jiguang.commons.A.a.f();
                i = 3001;
            } else {
                JSONArray jSONArrayA = a(listC);
                if (jSONArrayA == null || jSONArrayA.length() != 0) {
                    ArrayList arrayListA = ad.a(jSONArrayA);
                    if (!arrayListA.isEmpty()) {
                        cn.jiguang.commons.w.a.a("JAppList", "partition size:" + arrayListA.size() + ", isCmd:" + z);
                        boolean zL = u.l();
                        ?? r0 = zL;
                        if (zL) {
                            r0 = zL;
                            if (arrayListA.size() == 1) {
                                r0 = 2;
                            }
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(z ? f : e);
                        jSONArray.put(d);
                        int size = arrayListA.size();
                        while (i2 < size) {
                            ?? jSONObject = new JSONObject();
                            JSONArray jSONArray2 = (JSONArray) arrayListA.get(i2);
                            i2++;
                            jSONObject.put("si", i2);
                            jSONObject.put("sc", size);
                            jSONObject.put("s", jSONArray);
                            jSONObject.put("q", r0);
                            jSONObject.put("pv", 1);
                            jSONObject.put("da", jSONArray2);
                            p.e().a(jSONObject, "app_list");
                        }
                        cn.jiguang.commons.A.a.f().d(Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE));
                        super.d("JAppList");
                        cn.jiguang.commons.w.a.a("JAppList", "app list data reported ok");
                        return;
                    }
                    cn.jiguang.commons.w.a.f("JAppList", "app list partition empty");
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3030;
                } else {
                    cn.jiguang.commons.w.a.f("JAppList", "app list json array empty");
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3029;
                }
            }
            aVarF.d(i);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppList", "app list err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().d((Object) 3002);
        }
    }

    private JSONArray a(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectD = ((cn.jiguang.commons.p001c.e) it.next()).d(128);
                if (jSONObjectD != null) {
                    jSONArray.put(jSONObjectD);
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppList", "packageJson failed: " + th.getMessage());
            return new JSONArray();
        }
    }

    public void a(int i) {
        d = i;
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppList";
    }
}
