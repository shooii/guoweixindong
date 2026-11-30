package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.zip.Deflater;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.bitdynamic.bitdynamicapp.model.NodeServiceModel;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class bx4 {
    public WebSocket a;
    public OkHttpClient b;
    public bx4$b d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public boolean c = false;
    public ex4 j = null;

    public static /* bridge */ /* synthetic */ bx4$b a(bx4 bx4Var) {
        return bx4Var.d;
    }

    public static /* bridge */ /* synthetic */ void b(bx4 bx4Var, boolean z) {
        bx4Var.c = z;
    }

    public static /* bridge */ /* synthetic */ void c(bx4 bx4Var, String str) {
        bx4Var.l(str);
    }

    public final byte[] d(byte[] bArr) {
        byte[] bArrEncode = Base64.encode(bArr, 2);
        for (int i = 0; i < bArrEncode.length; i++) {
            byte b = bArrEncode[i];
            if (b == 43) {
                bArrEncode[i] = 42;
            } else if (b == 47) {
                bArrEncode[i] = 45;
            } else if (b == 61) {
                bArrEncode[i] = 95;
            }
        }
        return bArrEncode;
    }

    public final String e(String[] strArr) {
        return (strArr == null || strArr.length <= 0) ? "bigmodel" : strArr[0];
    }

    public void f() {
        try {
            this.c = false;
            ex4 ex4Var = this.j;
            if (ex4Var != null) {
                ex4Var.m();
                this.j = null;
            }
            WebSocket webSocket = this.a;
            if (webSocket != null) {
                webSocket.close(1000, "close");
                this.a = null;
            }
            OkHttpClient okHttpClient = this.b;
            if (okHttpClient != null) {
                okHttpClient.dispatcher().executorService().shutdown();
                this.b.connectionPool().evictAll();
                if (this.b.cache() != null) {
                    this.b.cache().close();
                }
            }
        } catch (Exception e) {
            Log.e("AABB", "腾讯 ASR 关闭异常: " + e.getMessage(), e);
        }
    }

    public void g(String str, String str2) {
        i(str, str2, null, null);
    }

    public void h(String str, String str2, String[] strArr) {
        i(str, str2, strArr, null);
    }

    public void i(String str, String str2, String[] strArr, String str3) {
        if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.i) || TextUtils.isEmpty(this.g) || TextUtils.isEmpty(this.h)) {
            Log.e("AABB", "腾讯 ASR 配置不完整，请提供 AppID / SecretId / SecretKey / SdkAppId");
            bx4$b bx4_b = this.d;
            if (bx4_b != null) {
                bx4_b.onError(-1, "腾讯 ASR 配置不完整");
                return;
            }
            return;
        }
        try {
            String string = UUID.randomUUID().toString();
            String strK = k(string, this.h, this.g);
            if (TextUtils.isEmpty(strK)) {
                Log.e("AABB", "生成 UserSig 失败，请检查 SdkAppId 和 SecretKey");
                bx4$b bx4_b2 = this.d;
                if (bx4_b2 != null) {
                    bx4_b2.onError(-2, "生成 UserSig 失败");
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String str4 = "secretid=" + s(this.f) + "&sdkappid=" + s(this.h) + "&usersig=" + s(strK) + "&signature=" + s(strK) + "&timestamp=" + jCurrentTimeMillis + "&expired=" + (3600 + jCurrentTimeMillis) + "&lang_id_mode=1&nonce=" + ((int) (Math.random() * 1.0E9d)) + "&voice_id=" + s(string) + "&engine_model_type=" + e(strArr);
            if (!TextUtils.isEmpty(str)) {
                str4 = (str4 + "&language=" + s(str)) + "&language_b47=" + s(str2);
            }
            if (!this.i.endsWith("/")) {
                this.i += "/";
            }
            String str5 = this.i + this.e + "?" + str4;
            this.b = new OkHttpClient$Builder().pingInterval(30L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MILLISECONDS).build();
            Request$Builder request$BuilderUrl = new Request$Builder().url(str5);
            if (strArr != null && strArr.length > 0) {
                request$BuilderUrl.addHeader("X-TRTC-AlternativeLanguages", TextUtils.join(",", strArr));
            }
            this.a = this.b.newWebSocket(request$BuilderUrl.build(), new bx4$a(this));
        } catch (Exception e) {
            Log.e("AABB", "腾讯 ASR 连接异常", e);
            bx4$b bx4_b3 = this.d;
            if (bx4_b3 != null) {
                bx4_b3.onError(-4, "连接异常: " + e.getMessage());
            }
        }
    }

    public final String j(long j, String str, long j2, byte[] bArr, String str2) {
        String strEncodeToString;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("TLS.ver", "2.0");
            jSONObject.put("TLS.identifier", str);
            jSONObject.put("TLS.sdkappid", j);
            jSONObject.put("TLS.expire", j2);
            jSONObject.put("TLS.time", jCurrentTimeMillis);
            if (bArr != null) {
                strEncodeToString = Base64.encodeToString(bArr, 2);
                try {
                    jSONObject.put("TLS.userbuf", strEncodeToString);
                } catch (JSONException e) {
                    Log.e("AABB", "添加 TLS.userbuf 失败", e);
                }
            } else {
                strEncodeToString = null;
            }
            String strM = m(j, str, jCurrentTimeMillis, j2, str2, strEncodeToString);
            if (TextUtils.isEmpty(strM)) {
                return "";
            }
            try {
                jSONObject.put("TLS.sig", strM);
                Deflater deflater = new Deflater();
                deflater.setInput(jSONObject.toString().getBytes(Charset.forName("UTF-8")));
                deflater.finish();
                byte[] bArr2 = new byte[2048];
                int iDeflate = deflater.deflate(bArr2);
                deflater.end();
                return new String(d(Arrays.copyOfRange(bArr2, 0, iDeflate)));
            } catch (JSONException e2) {
                Log.e("AABB", "添加 TLS.sig 失败", e2);
                return "";
            }
        } catch (JSONException e3) {
            Log.e("AABB", "构建签名 JSON 失败", e3);
            return "";
        }
    }

    public final String k(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return "";
        }
        try {
            return j(Long.parseLong(str2), str, 3600L, null, str3);
        } catch (NumberFormatException unused) {
            Log.e("AABB", "SDKAppID 格式错误: " + str2);
            return "";
        }
    }

    public final void l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code", -1);
            if (iOptInt != 0) {
                Log.e("AABB", "腾讯 ASR 返回错误: code=" + iOptInt + ", message=" + jSONObject.optString("message"));
                bx4$b bx4_b = this.d;
                if (bx4_b != null) {
                    bx4_b.onError(iOptInt, jSONObject.optString("message"));
                    return;
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("voice_text_str", "");
                String strOptString2 = jSONObjectOptJSONObject.optString("language_b47", "");
                int iOptInt2 = jSONObjectOptJSONObject.optInt("slice_type", -1);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                bx4$b bx4_b2 = this.d;
                if (iOptInt2 == 2) {
                    if (bx4_b2 != null) {
                        bx4_b2.a(strOptString2, strOptString);
                    }
                } else if (bx4_b2 != null) {
                    bx4_b2.b(strOptString2, strOptString);
                }
            }
        } catch (JSONException e) {
            Log.e("AABB", "腾讯 ASR 解析消息失败: " + str, e);
        }
    }

    public final String m(long j, String str, long j2, long j3, String str2, String str3) {
        String str4 = "TLS.identifier:" + str + "\nTLS.sdkappid:" + j + "\nTLS.time:" + j2 + "\nTLS.expire:" + j3 + "\n";
        if (str3 != null) {
            str4 = str4 + "TLS.userbuf:" + str3 + "\n";
        }
        try {
            byte[] bytes = str2.getBytes(Charset.forName("UTF-8"));
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
            return new String(Base64.encode(mac.doFinal(str4.getBytes(Charset.forName("UTF-8"))), 2));
        } catch (Exception e) {
            Log.e("AABB", "HMAC-SHA256 签名失败", e);
            return "";
        }
    }

    public void n(String str, String str2, String str3, String str4, String str5) {
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
    }

    public void o(NodeServiceModel nodeServiceModel) {
        try {
            String nodeDesc = nodeServiceModel.getNodeDesc();
            this.j = new ex4(Integer.parseInt(nodeDesc), nodeServiceModel.getNodeSecrest(), nodeServiceModel.getNodeKey());
            this.j.o(nodeServiceModel.getNodeEndpoint());
            this.j.p(nodeServiceModel.getNodeOther());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p(byte[] bArr) {
        WebSocket webSocket;
        if (!this.c || bArr == null || bArr.length == 0 || (webSocket = this.a) == null) {
            return;
        }
        webSocket.send(ByteString.of(bArr));
    }

    public void q(bx4$b bx4_b) {
        this.d = bx4_b;
    }

    public void r(int i, String str) {
        ex4 ex4Var = this.j;
        if (ex4Var != null) {
            ex4Var.r(str, i);
        }
    }

    public final String s(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }
}
