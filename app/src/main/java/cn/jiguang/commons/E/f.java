package cn.jiguang.commons.E;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f extends cn.jiguang.commons.p000a.c {
    public static f c() {
        return f$a.a();
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        String str;
        try {
            List listC = n.a().c(1110, z);
            if (listC == null || listC.isEmpty()) {
                str = "app list file empty";
            } else {
                JSONArray jSONArrayA = a(listC);
                if (jSONArrayA == null || jSONArrayA.length() != 0) {
                    ArrayList arrayListA = ad.a(jSONArrayA);
                    if (!arrayListA.isEmpty()) {
                        int size = arrayListA.size();
                        int i = 0;
                        while (i < size) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = (JSONArray) arrayListA.get(i);
                            i++;
                            jSONObject.put("slice_index", i);
                            jSONObject.put("slice_count", size);
                            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                            p.e().a(jSONObject, "package_list");
                        }
                        super.d("JAppListFile");
                        cn.jiguang.commons.w.a.a("JAppListFile", "app list file report ok");
                        return;
                    }
                    str = "app list file partition empty";
                } else {
                    str = "app list file json array empty";
                }
            }
            cn.jiguang.commons.w.a.f("JAppListFile", str);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppListFile", "app list file err:" + th.getMessage());
        }
    }

    private JSONArray a(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA = ((cn.jiguang.commons.p001c.e) it.next()).a(128);
            if (jSONObjectA != null) {
                jSONArray.put(jSONObjectA);
            }
        }
        return jSONArray;
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppListFile";
    }
}
