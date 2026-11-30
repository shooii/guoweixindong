package defpackage;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import io.netty.handler.codec.http.HttpHeaders$Values;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class n35 {
    public OkHttpClient a = new OkHttpClient();

    public String a(String str) {
        try {
            JSONArray array = JSON.parseArray(this.a.newCall(new Request$Builder().url(cl4.h + "/detect?api-version=3.0").post(RequestBody.create(MediaType.parse(HttpHeaders$Values.APPLICATION_JSON), "[{\n\t\"Text\": \"" + str + "\"\n}]")).addHeader("Ocp-Apim-Subscription-Key", cl4.g).addHeader("Ocp-Apim-Subscription-Region", cl4.f).addHeader("Content-type", HttpHeaders$Values.APPLICATION_JSON).build()).execute().body().string());
            if (array != null) {
                return array.getJSONObject(0).getString("language");
            }
            return null;
        } catch (Exception e) {
            Log.e("AABB", "检测语言异常: " + e.getMessage());
            return null;
        }
    }

    public String b(String str, String str2, String str3) {
        String str4;
        JSONArray array;
        try {
            RequestBody requestBodyCreate = RequestBody.create("[{\"Text\": \"" + str + "\"}]", MediaType.parse(HttpHeaders$Values.APPLICATION_JSON));
            if (cl4.h.endsWith("/")) {
                str4 = cl4.h;
            } else {
                str4 = cl4.h + "/";
            }
            JSONArray array2 = JSON.parseArray(this.a.newCall(new Request$Builder().url(str4 + "translate?api-version=3.0&to=" + str3).post(requestBodyCreate).addHeader("Ocp-Apim-Subscription-Key", cl4.g).addHeader("Ocp-Apim-Subscription-Region", cl4.f).addHeader("Content-type", HttpHeaders$Values.APPLICATION_JSON).build()).execute().body().string());
            if (array2 == null || (array = JSON.parseArray(array2.getJSONObject(0).getString("translations"))) == null) {
                return null;
            }
            return array.getJSONObject(0).getString("text");
        } catch (Exception e) {
            Log.e("微软翻译异常", e.getMessage());
            return null;
        }
    }
}
