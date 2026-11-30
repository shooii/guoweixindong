package cn.jiguang.commons.A;

import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.p000a.c;
import cn.jiguang.commons.p005g.p;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$b implements Runnable {
    final /* synthetic */ a a;

    public a$b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            try {
                m.a(a.a(), a.c());
                m.d(a.a());
                cn.jiguang.commons.w.a.a("JEXS", "file copied to temp");
                JSONObject jSONObjectI = m.i(a.c());
                if (jSONObjectI == null) {
                    jSONObjectI = new JSONObject();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectI.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                if (jSONArrayOptJSONArray.length() == 0) {
                    str = "no data to report";
                } else {
                    cn.jiguang.commons.w.a.a("JEXS", "data types to report:" + jSONArrayOptJSONArray.length());
                    a.a(this.a, jSONArrayOptJSONArray);
                    ArrayList arrayListA = ad.a(jSONArrayOptJSONArray);
                    if (arrayListA == null || arrayListA.isEmpty()) {
                        str = "partition failed";
                    } else {
                        cn.jiguang.commons.w.a.a("JEXS", "report slices:" + arrayListA.size());
                        int size = arrayListA.size();
                        int i = 0;
                        while (i < size) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = (JSONArray) arrayListA.get(i);
                            i++;
                            jSONObject.put("slice_index", i);
                            jSONObject.put("slice_count", size);
                            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                            jSONObject.put(InAppSlotParams$SLOT_KEY.SEQ, UUID.randomUUID().toString());
                            p.e().a(jSONObject, "exception_stats");
                            cn.jiguang.commons.w.a.a("JEXS", "report slice " + i + "/" + size);
                        }
                        ac.a().c("exception_report_mills", System.currentTimeMillis());
                        m.d(a.c());
                        c.e("JEXS");
                        str = "report completed";
                    }
                }
                cn.jiguang.commons.w.a.a("JEXS", str);
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JEXS", "file ops err: " + th.getMessage());
            }
        } catch (Throwable th2) {
            cn.jiguang.commons.w.a.f("JEXS", "report err: " + th2.getMessage());
        }
    }
}
