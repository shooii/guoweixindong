package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.concurrent.atomic.AtomicBoolean;
import net.bitdynamic.bitdynamicapp.model.SynthesizerBuffer;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class wk4 {
    public WebSocket b;
    public wk4$b d;
    public final OkHttpClient a = new OkHttpClient();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public String e = "wss://eastasia-s-hfgya4h6gga6bvea.eastasia-01.azurewebsites.net/speech-translation";
    public boolean f = false;
    public wh g = null;

    public static /* bridge */ /* synthetic */ AtomicBoolean a(wk4 wk4Var) {
        return wk4Var.c;
    }

    public static /* bridge */ /* synthetic */ void b(wk4 wk4Var, boolean z) {
        wk4Var.f = z;
    }

    public static /* bridge */ /* synthetic */ void c(wk4 wk4Var, JSONObject jSONObject) {
        wk4Var.j(jSONObject);
    }

    public static /* bridge */ /* synthetic */ void d(wk4 wk4Var, JSONObject jSONObject) {
        wk4Var.k(jSONObject);
    }

    public static /* bridge */ /* synthetic */ void e(wk4 wk4Var, String str, String str2) {
        wk4Var.m(str, str2);
    }

    public void f() {
        try {
            this.f = false;
            if (this.c.get() && this.b != null) {
                this.c.set(false);
                this.b.close(1000, "close");
                this.b = null;
            }
            wh whVar = this.g;
            if (whVar != null) {
                whVar.h();
                this.g = null;
            }
            this.a.dispatcher().executorService().shutdown();
            this.a.connectionPool().evictAll();
            if (this.a.cache() != null) {
                try {
                    this.a.cache().close();
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean g(String str, String str2) {
        try {
            this.b = this.a.newWebSocket(new Request$Builder().url(this.e).build(), new wk4$a(this, str, str2));
            return this.c.get();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final String h(String str) {
        str.getClass();
        switch (str) {
            case "ja":
                return "ja-JP-NanamiNeural";
            case "ko":
                return "ko-KR-SunHiNeural";
            case "zh-CN":
                return "zh-CN-XiaoxiaoNeural";
            default:
                return "en-US-JennyNeural";
        }
    }

    public void i() {
        this.f = false;
        wh whVar = this.g;
        if (whVar == null) {
            whVar = new wh();
            this.g = whVar;
        }
        whVar.b();
    }

    public final void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString("sourceText");
                String string2 = jSONObject.getString("translatedText");
                if (this.d != null && !TextUtils.isEmpty(string)) {
                    this.d.a(string, string2);
                }
                String string3 = jSONObject.getString("audioData");
                if (TextUtils.isEmpty(string3)) {
                    return;
                }
                this.g.a(new SynthesizerBuffer(0, ByteBuffer.wrap(Base64.getDecoder().decode(string3))));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void k(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString("sourceText");
                if (this.d == null || TextUtils.isEmpty(string)) {
                    return;
                }
                this.d.b(string);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void l(String str) {
        try {
            if (!this.c.get() || this.b == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.b.send(str);
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }

    public final void m(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "start_recognition");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("key", cl4.b);
            jSONObject3.put("region", cl4.d);
            jSONObject2.put("speechRecognition", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("key", cl4.g);
            jSONObject4.put("region", cl4.f);
            jSONObject2.put("translation", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("key", cl4.c);
            jSONObject5.put("region", cl4.e);
            jSONObject2.put("tts", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("source", str);
            jSONObject6.put("target", str2);
            jSONObject2.put("languages", jSONObject6);
            jSONObject2.put("ttsVoice", h(str2));
            jSONObject.put("data", jSONObject2);
            l(jSONObject.toJSONString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void n(wk4$b wk4_b) {
        this.d = wk4_b;
    }

    public void o(byte[] bArr) {
        WebSocket webSocket;
        try {
            if (!this.f || !this.c.get() || (webSocket = this.b) == null || bArr == null) {
                return;
            }
            webSocket.send(ByteString.of(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
        }
    }
}
