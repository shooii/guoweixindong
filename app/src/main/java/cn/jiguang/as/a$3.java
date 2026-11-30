package cn.jiguang.as;

import cn.jiguang.av.i;
import cn.jiguang.w.f;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$3 extends cn.jiguang.au.b {
    final /* synthetic */ a a;

    public a$3(a aVar) {
        this.a = aVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        String str;
        try {
            if (a.e(this.a) == null) {
                str = "context is null,return";
            } else if (a.f(this.a)) {
                i.c("e_s.catch", "e_s.temp");
                i.d("e_s.catch");
                f.c("ExceptionStatsManager", "start to  report");
                JSONObject jSONObjectA = i.a("e_s.temp");
                f.c("ExceptionStatsManager", "local cache=" + jSONObjectA);
                if (jSONObjectA == null) {
                    jSONObjectA = new JSONObject();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                if (jSONArrayOptJSONArray.length() != 0) {
                    ArrayList arrayListA = a.a(jSONArrayOptJSONArray);
                    if (arrayListA != null && !arrayListA.isEmpty()) {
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
                            cn.jiguang.z.b.a(a.e(this.a), jSONObject, "exception_stats");
                        }
                        cn.jiguang.e.b.a(a.e(this.a), (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.an().a(Long.valueOf(System.currentTimeMillis()))});
                        i.d("e_s.temp");
                        return;
                    }
                    return;
                }
                str = " report content is  null";
            } else {
                str = "no report";
            }
            f.c("ExceptionStatsManager", str);
        } catch (Throwable unused) {
        }
    }
}
