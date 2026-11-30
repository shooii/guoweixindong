package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Map;
import java.util.Map$Entry;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class e34 {
    public String a;
    public String b;
    public String c;
    public WebSocket f;
    public e34$b h;
    public final String d = "wss://office-api-ast-dx.iflyaisol.com/ast/communicate/v1";
    public final OkHttpClient e = new OkHttpClient();
    public final AtomicBoolean g = new AtomicBoolean(false);

    public static /* bridge */ /* synthetic */ AtomicBoolean a(e34 e34Var) {
        return e34Var.g;
    }

    public static /* bridge */ /* synthetic */ void b(e34 e34Var, String str) {
        e34Var.j(str);
    }

    public final String c(Map map) {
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

    public final String d(Map map) {
        try {
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            for (Map$Entry map$Entry : map.entrySet()) {
                String str = (String) map$Entry.getKey();
                String str2 = (String) map$Entry.getValue();
                if (!"signature".equals(str) && str2 != null && !str2.trim().isEmpty()) {
                    if (!z) {
                        sb.append("&");
                    }
                    Charset charset = StandardCharsets.UTF_8;
                    sb.append(URLEncoder.encode(str, charset.name()));
                    sb.append("=");
                    sb.append(URLEncoder.encode(str2, charset.name()));
                    z = false;
                }
            }
            Mac mac = Mac.getInstance("HmacSHA1");
            String str3 = this.c;
            Charset charset2 = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(str3.getBytes(charset2), "HmacSHA1"));
            return Base64.getEncoder().encodeToString(mac.doFinal(sb.toString().getBytes(charset2)));
        } catch (Exception e) {
            uy4.a("计算签名失败", e);
            return null;
        }
    }

    public void e() {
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
        try {
            this.e.dispatcher().executorService().shutdown();
            this.e.connectionPool().evictAll();
            if (this.e.cache() != null) {
                try {
                    this.e.cache().close();
                } catch (Exception unused2) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean f() {
        return g(null);
    }

    public boolean g(String str) {
        if (str != null) {
            try {
                if (str.startsWith("zh")) {
                    str = "cn";
                } else if (str.startsWith("fr")) {
                    str = "fr";
                } else if (str.startsWith("pt")) {
                    str = "pt";
                }
            } catch (Exception e) {
                Log.e("AABB", "【连接失败】" + e.getMessage());
                e.printStackTrace();
                return false;
            }
        } else {
            str = "autominor_pgs";
        }
        this.f = this.e.newWebSocket(new Request$Builder().url("wss://office-api-ast-dx.iflyaisol.com/ast/communicate/v1?" + c(h(str))).build(), new e34$a(this));
        return this.g.get();
    }

    public final Map h(String str) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("audio_encode", "pcm_s16le");
        treeMap.put("lang", str);
        treeMap.put("samplerate", "16000");
        treeMap.put("accessKeyId", this.b);
        treeMap.put("appId", this.a);
        treeMap.put("utc", i());
        treeMap.put("signature", d(treeMap));
        return treeMap;
    }

    public final String i() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(new Date());
    }

    public final void j(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("msg_type");
            if ("action".equals(strOptString)) {
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject4 == null || !jSONObjectOptJSONObject4.has("sessionId")) {
                    return;
                }
                jSONObjectOptJSONObject4.getString("sessionId");
                return;
            }
            if ("result".equals(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && jSONObjectOptJSONObject.has("cn") && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cn")) != null && jSONObjectOptJSONObject2.has("st") && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("st")) != null && jSONObjectOptJSONObject3.has("type")) {
                int i = jSONObjectOptJSONObject3.getInt("type");
                StringBuilder sb = new StringBuilder();
                String strOptString2 = "";
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("rt");
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i2).optJSONArray("ws");
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.getJSONObject(i3).optJSONArray("cw");
                                if (jSONArrayOptJSONArray3 != null) {
                                    for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i4);
                                        String string = jSONObject2.getString("w");
                                        strOptString2 = jSONObject2.optString("lg");
                                        sb.append(string);
                                    }
                                }
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    return;
                }
                if (i == 1) {
                    e34$b e34_b = this.h;
                    if (e34_b != null) {
                        e34_b.b(sb.toString().trim(), strOptString2);
                        return;
                    }
                    return;
                }
                e34$b e34_b2 = this.h;
                if (e34_b2 != null) {
                    e34_b2.a(sb.toString().trim(), strOptString2);
                }
            }
        } catch (Exception unused) {
            str.substring(0, Math.min(50, str.length()));
        }
    }

    public void k(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public void l(e34$b e34_b) {
        this.h = e34_b;
    }

    public void m(byte[] bArr) {
        WebSocket webSocket;
        try {
            if (!this.g.get() || (webSocket = this.f) == null) {
                return;
            }
            webSocket.send(ByteString.of(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }
}
