package cn.jiguang.al;

import android.text.TextUtils;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$2 extends cn.jiguang.au.b {
    final /* synthetic */ String a;
    final /* synthetic */ c b;

    public c$2(c cVar, String str) {
        this.b = cVar;
        this.a = str;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        JSONArray jSONArray;
        int i;
        JSONObject jSONObjectOptJSONObject;
        long j;
        try {
            synchronized (c.class) {
                try {
                    JSONObject jSONObject = new JSONObject(this.a);
                    String strOptString = jSONObject.optString("moniter_type");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
                    String strOptString2 = jSONObjectOptJSONObject2.optString("type");
                    String strOptString3 = jSONObjectOptJSONObject2.optString("url");
                    long jOptLong = jSONObjectOptJSONObject2.optLong("count");
                    long jOptLong2 = jSONObjectOptJSONObject2.optLong("req");
                    long jOptLong3 = jSONObjectOptJSONObject2.optLong("res");
                    f.c("NetDataMonitorManager", "save new data:" + jSONObject);
                    c.a(this.b, jOptLong2, jOptLong3, jOptLong, strOptString2);
                    JSONObject jSONObjectC = c.c(this.b);
                    if (jSONObjectC == null || !jSONObjectC.has(JThirdPlatFormInterface.KEY_DATA)) {
                        jSONObjectC = new JSONObject();
                        jSONObjectC.put("type", "sdk_moniter");
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = jSONObjectC.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            jSONObject.put("uuid", "");
                            jSONObject.put("moniter_id", "");
                            jSONArray.put(jSONObject);
                            break;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject3 == null) {
                            i = i2;
                        } else {
                            i = i2;
                            if (TextUtils.equals(strOptString, jSONObjectOptJSONObject3.optString("moniter_type")) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA)) != null) {
                                String strOptString4 = jSONObjectOptJSONObject.optString("type");
                                strOptString = strOptString;
                                String strOptString5 = jSONObjectOptJSONObject.optString("url");
                                j = jOptLong2;
                                long jOptLong4 = jSONObjectOptJSONObject.optLong("req");
                                long jOptLong5 = jSONObjectOptJSONObject.optLong("res");
                                long jOptLong6 = jSONObjectOptJSONObject.optLong("count");
                                if (TextUtils.equals(strOptString2, strOptString4) && TextUtils.equals(strOptString5, strOptString3)) {
                                    jSONObjectOptJSONObject.put("req", jOptLong4 + j);
                                    jSONObjectOptJSONObject.put("res", jOptLong5 + jOptLong3);
                                    jSONObjectOptJSONObject.put("count", jOptLong6 + jOptLong);
                                    break;
                                }
                            }
                            i2 = i + 1;
                            strOptString = strOptString;
                            jOptLong2 = j;
                        }
                        j = jOptLong2;
                        i2 = i + 1;
                        strOptString = strOptString;
                        jOptLong2 = j;
                    }
                    jSONObjectC.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
                    c.a(this.b, jSONObjectC);
                    c cVar = this.b;
                    c.a(cVar, c.b(cVar), c.d(this.b));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.i("NetDataMonitorManager", "save data failed, " + th2.getMessage());
        }
    }
}
