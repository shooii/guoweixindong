package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor$Chain;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ci5 {
    public final String a = "AABB";
    public final String b = "http://userapi.dhefeng.com/userapi/xunfei/getXunFeiKeyList";
    public OkHttpClient c;

    public ci5() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new ai5()).build();
    }

    public static /* synthetic */ Response a(Interceptor$Chain interceptor$Chain) {
        return interceptor$Chain.proceed(interceptor$Chain.request().newBuilder().addHeader("Connection", "Upgrade, HTTP2-Settings").build());
    }

    public static /* bridge */ /* synthetic */ void b(ci5 ci5Var) {
        ci5Var.d();
    }

    public void c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", 1);
            jSONObject.put("pid", 34);
            jSONObject.put("mac", TextUtils.isEmpty(pw3.x()) ? "A1:60:11:D0:92:7C" : pw3.x());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.c.newCall(new Request$Builder().url("http://userapi.dhefeng.com/userapi/xunfei/getXunFeiKeyList").addHeader("appKey", "cc62f25658840b2912481e0c32256d11").addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).post(RequestBody.create(jSONObject.toString(), MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build()).enqueue(new ci5$a(this));
    }

    public final void d() {
        if (fy1.y.isEmpty()) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("cn", "zh-CN");
            map.put("en", "en-US");
            map.put("fr", "fr-FR");
            map.put("de", "de-DE");
            map.put("it", "it-IT");
            map.put("es", "es-ES");
            map.put("pt", "pt-PT");
            map.put("ru", "ru-RU");
            map.put("ja", "ja-JP");
            map.put("ko", "ko-KR");
            map.put("th", "th-TH");
            map.put("vi", "vi-VN");
            map.put("id", "id-ID");
            map.put("hi", "hi-IN");
            map.put("ar", "ar-SA");
            map.put("fil", "fil-PH");
            map.put("ms", "ms-MY");
            map.put("tr", "tr-TR");
            map.put("el", "el-GR");
            map.put("nl", "nl-NL");
            map.put("pl", "pl-PL");
            map.put("cs", "cs-CZ");
            map.put("ur", "ur-IN");
            map.put("bn", "bn-IN");
            map.put("ta", "ta-IN");
            map.put("uk", "uk-UA");
            map.put("uz", "uz-UZ");
            map.put("sw", "sw-KE");
            map.put("fa", "fa-IR");
            map.put("sv", "sv-SE");
            map.put("ro", "ro-RO");
            map.put("bg", "bg-BG");
            gj2.e = new ArrayList();
            for (String str : fy1.y.keySet()) {
                String str2 = (String) map.getOrDefault(str, str);
                if (gj2.g.containsKey(str2)) {
                    gj2.e.add((cj2) gj2.g.get(str2));
                }
            }
            gj2.e.size();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
