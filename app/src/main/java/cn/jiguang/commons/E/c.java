package cn.jiguang.commons.E;

import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c extends cn.jiguang.commons.p000a.c {
    private JSONArray a(List list) {
        JSONObject jSONObjectA;
        if (list == null || list.isEmpty()) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.d dVar = (cn.jiguang.commons.p001c.d) it.next();
            if (dVar != null && (jSONObjectA = dVar.a(128)) != null) {
                jSONArray.put(jSONObjectA);
            }
        }
        return jSONArray;
    }

    private void d(List list) {
        try {
            int size = list.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                p.e().a(a(i2, size, (JSONArray) list.get(i)), "app_active");
                i = i2;
            }
            super.d(a());
            cn.jiguang.commons.w.a.a(a(), "all active data slices reported");
        } catch (Throwable unused) {
        }
    }

    public final void c(List list) {
        String strA;
        String str;
        if (list == null || list.isEmpty()) {
            cn.jiguang.commons.w.a.a(a(), "no active info to report");
            return;
        }
        try {
            JSONArray jSONArrayA = a(list);
            if (jSONArrayA.length() == 0) {
                strA = a();
                str = "no active data to report";
            } else {
                ArrayList arrayListA = ad.a(jSONArrayA);
                if (arrayListA != null && !arrayListA.isEmpty()) {
                    d(arrayListA);
                    return;
                }
                strA = a();
                str = "no active data after partitioning";
            }
            cn.jiguang.commons.w.a.a(strA, str);
        } catch (Throwable unused) {
        }
    }

    private JSONObject a(int i, int i2, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slice_index", i);
            jSONObject.put("slice_count", i2);
            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }
}
