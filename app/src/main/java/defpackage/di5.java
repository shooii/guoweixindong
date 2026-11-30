package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.sparkchain.core.SparkChain;
import com.iflytek.sparkchain.core.SparkChainConfig;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.model.XunfeiKeyModel;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class di5 {
    public String a;
    public String b;
    public String c;
    public WebSocket f;
    public e34$b j;
    public final String d = "iat.cn-huabei-1.xf-yun.com";
    public final OkHttpClient e = new OkHttpClient();
    public final AtomicBoolean g = new AtomicBoolean(false);
    public int h = 0;
    public String i = null;

    public static /* bridge */ /* synthetic */ AtomicBoolean a(di5 di5Var) {
        return di5Var.g;
    }

    public static /* bridge */ /* synthetic */ void b(di5 di5Var, String str) {
        di5Var.k(str);
    }

    public String c(byte[] bArr) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("app_id", this.a);
            jSONObject2.put("status", Integer.valueOf(this.h));
            jSONObject.put("header", jSONObject2);
            if (this.h == 0) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("domain", "slm");
                jSONObject4.put("language", "mul_cn");
                jSONObject4.put("accent", "mandarin");
                jSONObject4.put("eos", 60000);
                jSONObject4.put("vinfo", 1);
                if (!TextUtils.isEmpty(this.i)) {
                    jSONObject4.put("ln", this.i);
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("encoding", "utf8");
                jSONObject5.put("compress", "raw");
                jSONObject5.put("format", "json");
                jSONObject4.put("result", jSONObject5);
                jSONObject3.put("iat", jSONObject4);
                jSONObject.put("parameter", jSONObject3);
                this.h = 1;
            }
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("encoding", "raw");
            jSONObject7.put("sample_rate", 16000);
            if (this.h == 0) {
                jSONObject7.put("channels", 1);
                jSONObject7.put("bit_depth", 16);
                jSONObject7.put(RtspHeaders$Values.SEQ, 1);
            }
            jSONObject7.put("status", Integer.valueOf(this.h));
            jSONObject7.put("audio", Base64.getEncoder().encodeToString(bArr));
            jSONObject6.put("audio", jSONObject7);
            jSONObject.put("payload", jSONObject6);
            return jSONObject.toJSONString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String d(Map map) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map$Entry map$Entry : map.entrySet()) {
            if (!z) {
                sb.append("&");
            }
            try {
                String str = (String) map$Entry.getKey();
                Charset charset = StandardCharsets.UTF_8;
                sb.append(URLEncoder.encode(str, charset.name()));
                sb.append("=");
                sb.append(URLEncoder.encode((String) map$Entry.getValue(), charset.name()));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            z = false;
        }
        return sb.toString();
    }

    public final String e(String str) {
        try {
            String str2 = "host: iat.cn-huabei-1.xf-yun.com\ndate: " + str + "\nGET /v1 HTTP/1.1";
            Mac mac = Mac.getInstance("hmacsha256");
            String str3 = this.c;
            Charset charset = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(str3.getBytes(charset), "hmacsha256"));
            return Base64.getEncoder().encodeToString(mac.doFinal(str2.getBytes(charset)));
        } catch (Exception e) {
            uy4.a("计算签名失败", e);
            return null;
        }
    }

    public void f() {
        if (this.g.get()) {
            this.g.set(false);
            try {
                WebSocket webSocket = this.f;
                if (webSocket != null) {
                    webSocket.close(1000, "close");
                }
            } catch (Exception unused) {
            }
            this.f = null;
        }
    }

    public boolean g() {
        try {
            if (this.a == null || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
                if (!l()) {
                    return false;
                }
            }
            this.h = 0;
            this.f = this.e.newWebSocket(new Request$Builder().url("wss://iat.cn-huabei-1.xf-yun.com/v1?" + d(h())).build(), new di5$a(this));
            return this.g.get();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final Map h() {
        TreeMap treeMap = new TreeMap();
        String strJ = j();
        treeMap.put("authorization", Base64.getEncoder().encodeToString(String.format("api_key=\"%s\", algorithm=\"%s\", headers=\"%s\", signature=\"%s\"", this.b, "hmac-sha256", "host date request-line", e(strJ)).getBytes(StandardCharsets.UTF_8)));
        treeMap.put("date", strJ);
        treeMap.put("host", "iat.cn-huabei-1.xf-yun.com");
        return treeMap;
    }

    public final String i(Map map) {
        String str = null;
        try {
            int iIntValue = Integer.MIN_VALUE;
            for (Map$Entry map$Entry : map.entrySet()) {
                Integer num = (Integer) map$Entry.getValue();
                if (num != null && num.intValue() > iIntValue) {
                    iIntValue = num.intValue();
                    str = (String) map$Entry.getKey();
                }
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public final String j() {
        return ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US));
    }

    public final void k(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null || (jSONObject = object.getJSONObject("payload")) == null || (jSONObject2 = jSONObject.getJSONObject("result")) == null) {
                return;
            }
            String string = jSONObject2.getString("text");
            int intValue = jSONObject2.getIntValue("status");
            StringBuilder sb = new StringBuilder();
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(string)) {
                JSONArray jSONArray = JSON.parseObject(new String(Base64.getDecoder().decode(string), StandardCharsets.UTF_8)).getJSONArray("ws");
                for (int i = 0; i < jSONArray.size(); i++) {
                    JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("cw");
                    for (int i2 = 0; i2 < jSONArray2.size(); i2++) {
                        String string2 = jSONArray2.getJSONObject(i2).getString("w");
                        String string3 = jSONArray2.getJSONObject(i2).getString("lg");
                        Integer num = (Integer) map.getOrDefault(string3, 0);
                        int iIntValue = 1;
                        if (num != null) {
                            iIntValue = 1 + num.intValue();
                        }
                        map.put(string3, Integer.valueOf(iIntValue));
                        if (!TextUtils.isEmpty(string2)) {
                            sb.append(string2);
                        }
                    }
                }
            }
            e34$b e34_b = this.j;
            if (intValue == 2) {
                if (e34_b != null) {
                    e34_b.a(sb.toString(), i(map));
                }
            } else if (e34_b != null) {
                e34_b.b(sb.toString(), i(map));
            }
        } catch (Exception unused) {
            str.substring(0, Math.min(50, str.length()));
        }
    }

    public boolean l() {
        XunfeiKeyModel xunfeiKeyModel = fy1.x;
        if (xunfeiKeyModel == null) {
            return false;
        }
        this.a = xunfeiKeyModel.getAppId();
        this.b = fy1.x.getApiKey();
        this.c = fy1.x.getApiSecret();
        SparkChain.getInst().init(MyApplication.c, SparkChainConfig.builder().appID(fy1.x.getAppId()).apiKey(fy1.x.getApiKey()).apiSecret(fy1.x.getApiSecret()));
        return true;
    }

    public void m() {
        try {
            f();
            this.e.dispatcher().executorService().shutdown();
            this.e.connectionPool().evictAll();
            if (this.e.cache() != null) {
                try {
                    this.e.cache().close();
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void n(String str) {
        this.i = str;
    }

    public void o(e34$b e34_b) {
        this.j = e34_b;
    }

    public void p(byte[] bArr) {
        String strC;
        try {
            if (!this.g.get() || this.f == null || (strC = c(bArr)) == null) {
                return;
            }
            this.f.send(strC);
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }
}
