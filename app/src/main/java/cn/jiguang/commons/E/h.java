package cn.jiguang.commons.E;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h extends cn.jiguang.commons.p000a.c {
    private h() {
    }

    public static h c() {
        return h$b.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        String str;
        try {
            List listA = cn.jiguang.commons.L.c.a(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, z, true);
            StringBuilder sb = new StringBuilder("installed app list size:");
            int i = 0;
            sb.append(listA == null ? 0 : listA.size());
            cn.jiguang.commons.w.a.a("JAppPermission", sb.toString());
            if (listA == null || listA.isEmpty()) {
                str = "installed app list empty";
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectC = ((cn.jiguang.commons.p001c.e) it.next()).c(128);
                    if (jSONObjectC != null) {
                        jSONArray.put(jSONObjectC);
                    }
                }
                cn.jiguang.commons.w.a.a("JAppPermission", "data size:" + jSONArray.length());
                if (jSONArray.length() == 0) {
                    str = "app permission data empty";
                } else {
                    ArrayList arrayListA = ad.a(jSONArray);
                    if (arrayListA != null && !arrayListA.isEmpty()) {
                        int size = arrayListA.size();
                        while (i < size) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray2 = (JSONArray) arrayListA.get(i);
                            i++;
                            jSONObject.put("slice_index", i);
                            jSONObject.put("slice_count", size);
                            jSONObject.put("pers_data", jSONArray2);
                            p.e().a(jSONObject, "android_permissions");
                        }
                        super.d("JAppPermission");
                        cn.jiguang.commons.w.a.a("JAppPermission", "report app permission data ok");
                        return;
                    }
                    str = "partition app permission data failed";
                }
            }
            cn.jiguang.commons.w.a.f("JAppPermission", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JAppPermission", "pers err:" + e.getMessage());
        }
    }

    public /* synthetic */ h(h$a h_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppPermission";
    }
}
