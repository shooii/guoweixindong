package cn.jiguang.av;

import android.content.Context;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;

    public b$1(Context context) {
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            if (Math.abs(System.currentTimeMillis() - ((Long) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.U())).longValue()) < 432000000) {
                cn.jiguang.w.f.c("AuthUtils", "sync status no need report");
                return;
            }
            cn.jiguang.w.f.c("AuthUtils", "start sync status");
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(System.currentTimeMillis());
            jSONArray2.put(System.currentTimeMillis());
            jSONObject2.put("duration", jSONArray2);
            jSONObject2.put("c_type", "set_auth");
            JSONArray jSONArray3 = new JSONArray();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("result", "" + (!b.c() ? 1 : 0));
            jSONObject3.put("s_type", "set_auth");
            jSONArray3.put(jSONObject3);
            jSONObject2.put("statistics", jSONArray3);
            jSONArray.put(jSONObject2);
            jSONObject.put("slice_index", 1);
            jSONObject.put("slice_count", 1);
            jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
            jSONObject.put(InAppSlotParams$SLOT_KEY.SEQ, UUID.randomUUID().toString());
            cn.jiguang.w.f.c("AuthUtils", "reportJSON=" + jSONObject);
            cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.U().a(Long.valueOf(System.currentTimeMillis()))});
            cn.jiguang.z.b.a(this.a, jSONObject, "collect_statistic");
        } catch (Throwable th) {
            cn.jiguang.w.f.c("AuthUtils", "sync status  throwable=" + th);
        }
    }
}
