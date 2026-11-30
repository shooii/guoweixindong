package defpackage;

import android.text.TextUtils;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.Interceptor$Chain;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sp0 {
    public static boolean g = false;
    public static boolean h = false;
    public static boolean i = false;
    public static String j = "";
    public static String k = "";
    public static String l = "";
    public static String m = "";
    public static String n = "";
    public static String o = "";
    public static String p = "";
    public static String q = "";
    public static String r = "";
    public static int s = 2;
    public static String t;
    public static String u;
    public static String v;
    public final OkHttpClient d;
    public String a = j;
    public String b = l;
    public String c = n;
    public JSONArray e = new JSONArray();
    public Dns f = new qp0();

    public sp0() {
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.d = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).addInterceptor(new rp0()).build();
    }

    public static /* synthetic */ Response a(Interceptor$Chain interceptor$Chain) {
        return interceptor$Chain.proceed(interceptor$Chain.request().newBuilder().addHeader("Connection", "Upgrade, HTTP2-Settings").build());
    }

    public static /* synthetic */ List b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(Arrays.asList(InetAddress.getAllByName(str + ".cdn.deepseek.cn")));
            return arrayList;
        } catch (UnknownHostException unused) {
            arrayList.addAll(Dns.SYSTEM.lookup(str));
            return arrayList;
        }
    }

    public static void i(String str, String str2, String str3) {
        j = str2;
        l = str;
        n = str3;
    }

    public static void j(String str, String str2, String str3) {
        k = str2;
        m = str;
        o = str3;
    }

    public static void k(String str, String str2, String str3) {
        p = str2;
        q = str;
        r = str3;
    }

    public static void l(int i2, String str, String str2, String str3) {
        s = i2;
        t = str2;
        u = str;
        v = str3;
    }

    public void c(int i2, String str, Callback callback) {
        String str2;
        if (i2 == 1) {
            this.b = m;
            str2 = k;
            this.a = str2;
            this.c = o;
        } else {
            this.b = l;
            str2 = j;
            this.a = str2;
            this.c = n;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            return;
        }
        d(str, true, callback);
    }

    public void d(String str, boolean z, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("role", "user");
            jSONObject2.put("content", "请简单回答下面问题: " + str);
            this.e.put(jSONObject2);
            jSONObject.put("model", this.c);
            jSONObject.put("messages", this.e);
            jSONObject.put("stream", z);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.d.newCall(new Request$Builder().url(this.a).addHeader("Authorization", "Bearer " + this.b).addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).post(RequestBody.create(jSONObject.toString(), MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build()).enqueue(callback);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void e(String str, boolean z, Callback callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("role", "user");
            jSONObject2.put("content", str);
            this.e.put(jSONObject2);
            jSONObject.put("model", this.c);
            jSONObject.put("input", this.e);
            jSONObject.put("stream", z);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.d.newCall(new Request$Builder().url(this.a).addHeader("Authorization", "Bearer " + this.b).addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).post(RequestBody.create(jSONObject.toString(), MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build()).enqueue(callback);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void f(String str, Callback callback) {
        this.b = u;
        String str2 = t;
        this.a = str2;
        this.c = v;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(u) || TextUtils.isEmpty(v)) {
            return;
        }
        if (s == 3) {
            e(str, false, callback);
        } else {
            d(str, true, callback);
        }
    }

    public void g(String str, String str2, Callback callback) {
        String str3 = "请帮我用" + str + "来总结这份会议记录，突出会议目标、讨论的主要问题及解决方案、关键决策、待办事项和重要行动点。按决策事项、责任人、完成时间的结构进行梳理。会议记录如下";
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("role", "system").put("content", str3));
            jSONArray.put(new JSONObject().put("role", "user").put("content", str2));
            jSONObject.put("model", "deepseek-chat");
            jSONObject.put("messages", jSONArray);
            jSONObject.put("stream", false);
            jSONObject.put("max_tokens", 1000);
            jSONObject.put("temperature", 0.7d);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Request$Builder request$BuilderAddHeader = new Request$Builder().url(this.a + "chat/completions").post(RequestBody.create(jSONObject.toString(), MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).addHeader("Content-Length", String.valueOf(jSONObject.toString().length()));
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(this.b);
        this.d.newCall(request$BuilderAddHeader.addHeader("Authorization", sb.toString()).addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).build()).enqueue(callback);
    }

    public void h(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("role", "assistant");
                jSONObject.put("content", str);
                this.e.put(jSONObject);
            } catch (JSONException e) {
                t42.a(e);
            }
        }
    }
}
