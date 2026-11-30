package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sz2 {
    public String a = "";
    public String b = "";
    public String c = "";
    public final OkHttpClient d;

    public sz2() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.d = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).build();
    }

    public final JSONObject a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("language", str2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.add(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("text", str3);
        jSONObject2.put("targets", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.add(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("inputs", jSONArray2);
        return jSONObject3;
    }

    public void b(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public String c(String str, String str2, String str3) {
        JSONObject object;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        try {
            if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c)) {
                Response responseExecute = this.d.newCall(new Request$Builder().url(this.c).post(RequestBody.create(a(str, str2, str3).toString(), MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).addHeader("Ocp-Apim-Subscription-Key", this.a).addHeader("Ocp-Apim-Subscription-Region", this.b).addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).addHeader("Accept", "*/*").addHeader("Connection", "keep-alive").build()).execute();
                if (responseExecute.body() != null && (object = JSON.parseObject(responseExecute.body().string())) != null && (jSONArray = object.getJSONArray("value")) != null && !jSONArray.isEmpty()) {
                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                    if (jSONObject != null && (jSONArray2 = jSONObject.getJSONArray("translations")) != null && !jSONArray2.isEmpty()) {
                        for (int i = 0; i < jSONArray2.size(); i++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
                            if (jSONObject2 != null && str2.equals(jSONObject2.getString("language"))) {
                                return jSONObject2.getString("text");
                            }
                        }
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            Log.e("AABB", "translate error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
