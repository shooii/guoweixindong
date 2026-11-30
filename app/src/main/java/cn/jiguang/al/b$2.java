package cn.jiguang.al;

import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.av.x;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 extends cn.jiguang.au.b {
    final /* synthetic */ cn.jiguang.am.a a;
    final /* synthetic */ b b;

    public b$2(b bVar, cn.jiguang.am.a aVar) {
        this.b = bVar;
        this.a = aVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        JSONArray jSONArray;
        try {
            synchronized (b.class) {
                try {
                    JSONObject jSONObjectB = this.a.b();
                    String strOptString = jSONObjectB.optString("moniter_type");
                    long jOptLong = jSONObjectB.optLong("timestamp");
                    String strOptString2 = jSONObjectB.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA).optString("sdk_type");
                    f.c("ExceptMonitorManager", "save exception data:" + jSONObjectB);
                    JSONObject jSONObjectA = i.a(b.c());
                    if (jSONObjectA == null || !jSONObjectA.has(JThirdPlatFormInterface.KEY_DATA)) {
                        jSONObjectA = new JSONObject();
                        jSONObjectA.put("type", "sdk_moniter");
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = jSONObjectA.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                    }
                    int i = 0;
                    while (true) {
                        if (i >= jSONArray.length()) {
                            jSONArray.put(jSONObjectB);
                            break;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && TextUtils.equals(strOptString, jSONObjectOptJSONObject.optString("moniter_type"))) {
                            long jOptLong2 = jSONObjectOptJSONObject.optLong("timestamp");
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
                            if (jSONObjectOptJSONObject2 != null && TextUtils.equals(strOptString2, jSONObjectOptJSONObject2.optString("sdk_type"))) {
                                int iOptInt = jSONObjectOptJSONObject2.optInt("count");
                                if (x.a(jOptLong, jOptLong2)) {
                                    jSONObjectOptJSONObject2.put("count", iOptInt + 1);
                                    break;
                                }
                            }
                        }
                        i++;
                    }
                    jSONObjectA.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                    i.a(b.c(), jSONObjectA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("ExceptMonitorManager", "save data failed, " + th2.getMessage());
        }
    }
}
