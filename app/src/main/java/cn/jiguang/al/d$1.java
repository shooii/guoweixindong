package cn.jiguang.al;

import cn.jiguang.av.i;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$1 extends cn.jiguang.au.b {
    final /* synthetic */ cn.jiguang.am.a a;
    final /* synthetic */ d b;

    public d$1(d dVar, cn.jiguang.am.a aVar) {
        this.b = dVar;
        this.a = aVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        JSONArray jSONArray;
        try {
            synchronized (d.class) {
                try {
                    JSONObject jSONObjectB = this.a.b();
                    f.c("NetMoniterManager", "save moniter data:" + jSONObjectB);
                    JSONObject jSONObjectA = i.a(d.a(this.b));
                    if (jSONObjectA == null || !jSONObjectA.has(JThirdPlatFormInterface.KEY_DATA)) {
                        jSONObjectA = new JSONObject();
                        jSONObjectA.put("type", "sdk_moniter");
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = jSONObjectA.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                    }
                    jSONArray.put(jSONObjectB);
                    jSONObjectA.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                    i.a(d.a(this.b), jSONObjectA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("NetMoniterManager", "save data error:" + th2.getMessage());
        }
    }
}
