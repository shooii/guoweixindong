package defpackage;

import android.media.AudioAttributes$Builder;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.model.SynthesizerBuffer;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ex4 {
    public static String n = "trtc.tencentcloudapi.com";
    public static String o = "trtc";
    public static String p = "ap-guangzhou";
    public static final char[] q = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final int a;
    public final String b;
    public final String c;
    public final OkHttpClient d;
    public AudioTrack e;
    public int g;
    public boolean h;
    public boolean i;
    public boolean k;
    public String m;
    public int f = 24000;
    public final Queue j = new LinkedList();
    public String l = "flow_02_turbo";

    public ex4(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.d = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).build();
    }

    public static /* synthetic */ void a(ex4 ex4Var, String str, String str2, String str3, int i, ex4$b ex4_b) {
        ex4Var.l(str, str2, str3, i, ex4_b);
    }

    public static /* synthetic */ void b(ex4 ex4Var) {
        ex4Var.k();
    }

    public static /* bridge */ /* synthetic */ Queue c(ex4 ex4Var) {
        return ex4Var.j;
    }

    public static /* bridge */ /* synthetic */ void d(ex4 ex4Var) {
        ex4Var.t();
    }

    public final Request e(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strG = g(jCurrentTimeMillis, "yyyy-MM-dd");
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        String str2 = "POST\n/\n\n" + ("content-type:application/json; charset=utf-8\nhost:" + n + "\nx-tc-action:" + "TextToSpeech".toLowerCase() + "\n") + "\ncontent-type;host;x-tc-action\n" + q(str);
        String str3 = strG + "/" + o + "/tc3_request";
        String str4 = "TC3-HMAC-SHA256 Credential=" + this.b + "/" + str3 + ", SignedHeaders=content-type;host;x-tc-action, Signature=" + f(i(i(i(i(("TC3" + this.c).getBytes(StandardCharsets.UTF_8), strG), o), "tc3_request"), "TC3-HMAC-SHA256\n" + strValueOf + "\n" + str3 + "\n" + q(str2))).toLowerCase();
        return new Request$Builder().url("https://" + n + "/").addHeader("Authorization", str4).addHeader("Content-Type", HttpHeaders$Values.APPLICATION_JSON).addHeader("Host", n).addHeader("X-TC-Action", "TextToSpeech").addHeader("X-TC-Version", "2019-07-22").addHeader("X-TC-Timestamp", strValueOf).addHeader("X-TC-Region", p).post(RequestBody.create(str, MediaType.parse(HttpHeaders$Values.APPLICATION_JSON))).build();
    }

    public final String f(byte[] bArr) {
        if (bArr == null) {
            lj5.a("bytes");
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = q;
            cArr[i] = cArr2[(b & 255) >>> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public final String g(long j, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(j * 1000));
    }

    public final void h(String str, ex4$b ex4_b) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("Response")) {
                if (ex4_b != null) {
                    ex4_b.onError(-1, "响应格式异常");
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("Response");
            if (!jSONObject2.has("Error")) {
                String strOptString = jSONObject2.optString("RequestId", "");
                String strOptString2 = jSONObject2.optString("Audio", "");
                jSONObject2.optInt("TotalDurationMs", 0);
                if (!TextUtils.isEmpty(strOptString2)) {
                    byte[] bArrDecode = Base64.decode(strOptString2, 0);
                    int length = bArrDecode.length;
                    if (ex4_b != null) {
                        ex4_b.b(bArrDecode, this.f, 2);
                    }
                }
                if (ex4_b != null) {
                    ex4_b.a(strOptString);
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("Error");
            String strOptString3 = jSONObject3.optString("Code", "Unknown");
            String strOptString4 = jSONObject3.optString("Message", "未知错误");
            Log.e("AABB", "TextToSpeech API 错误: " + strOptString3 + ", " + strOptString4);
            if (ex4_b != null) {
                ex4_b.onError(-1, strOptString3 + ": " + strOptString4);
            }
        } catch (JSONException e) {
            Log.e("AABB", "解析响应 JSON 失败", e);
            if (ex4_b != null) {
                ex4_b.onError(-1, "解析响应失败: " + e.getMessage());
            }
        }
    }

    public final byte[] i(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return mac.doFinal(str.getBytes(StandardCharsets.UTF_8));
    }

    public final void j(SynthesizerBuffer synthesizerBuffer) {
        try {
            n();
            this.g = AudioTrack.getMinBufferSize(this.f, 4, 2);
            this.e = new AudioTrack(synthesizerBuffer.getAudioUsage() == 1 ? new AudioAttributes$Builder().setUsage(2).setContentType(2).build() : new AudioAttributes$Builder().setUsage(1).setContentType(2).build(), new AudioFormat$Builder().setEncoding(2).setSampleRate(this.f).setChannelMask(4).build(), this.g, 1, 0);
            if (synthesizerBuffer.isTypeSpeaker()) {
                for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) MyApplication.c.getSystemService("audio")).getDevices(2)) {
                    if (audioDeviceInfo.getType() == 2) {
                        this.e.setPreferredDevice(audioDeviceInfo);
                        break;
                    }
                }
            }
            if (synthesizerBuffer.getSide() == 1) {
                this.e.setStereoVolume(1.0f, 0.0f);
            } else if (synthesizerBuffer.getSide() == 2) {
                this.e.setStereoVolume(0.0f, 1.0f);
            }
            this.e.play();
            this.i = false;
        } catch (Exception e) {
            Log.e("AABB", "初始化 AudioTrack 失败", e);
        }
    }

    public final /* synthetic */ void k() {
        SynthesizerBuffer synthesizerBuffer;
        while (!this.i) {
            synchronized (this.j) {
                synthesizerBuffer = (SynthesizerBuffer) this.j.poll();
            }
            if (synthesizerBuffer == null || synthesizerBuffer.getBuffer() == null) {
                this.k = false;
                break;
            }
            w(synthesizerBuffer);
        }
        this.k = false;
    }

    public final /* synthetic */ void l(String str, String str2, String str3, int i, ex4$b ex4_b) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("SdkAppId", this.a);
            jSONObject.put("Text", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("VoiceId", str2);
            jSONObject.put("Voice", jSONObject2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("Language", str3);
            } else if (!TextUtils.isEmpty(this.m)) {
                jSONObject.put("Language", this.m);
            }
            if (i > 0) {
                jSONObject.put("AlignmentMode", i);
            }
            if (!TextUtils.isEmpty(this.l)) {
                jSONObject.put("Model", this.l);
            }
            Response responseExecute = this.d.newCall(e(jSONObject.toString())).execute();
            if (responseExecute.code() == 200 && responseExecute.body() != null) {
                h(responseExecute.body().string(), ex4_b);
                return;
            }
            Log.e("AABB", "TextToSpeech 请求失败: code=" + responseExecute.code() + ", body=" + (responseExecute.body() != null ? responseExecute.body().string() : ""));
            if (ex4_b != null) {
                ex4_b.onError(responseExecute.code(), "HTTP 请求失败: " + responseExecute.code());
            }
        } catch (IOException e) {
            Log.e("AABB", "网络请求失败", e);
            if (ex4_b != null) {
                ex4_b.onError(-1, "网络请求失败: " + e.getMessage());
            }
        } catch (JSONException e2) {
            Log.e("AABB", "构建请求 JSON 失败", e2);
            if (ex4_b != null) {
                ex4_b.onError(-1, "构建请求失败: " + e2.getMessage());
            }
        } catch (Exception e3) {
            Log.e("AABB", "合成异常", e3);
            if (ex4_b != null) {
                ex4_b.onError(-1, "合成异常: " + e3.getMessage());
            }
        }
    }

    public void m() {
        u();
    }

    public final void n() {
        AudioTrack audioTrack = this.e;
        if (audioTrack != null) {
            try {
                audioTrack.stop();
                this.e.release();
            } catch (Exception e) {
                Log.e("AABB", "释放 AudioTrack 异常", e);
            }
            this.e = null;
        }
    }

    public void o(String str) {
        if (str.startsWith("http")) {
            str = str.split("//")[1];
        }
        n = str;
        o = str.split("\\.")[0];
    }

    public void p(String str) {
        p = str;
    }

    public final String q(String str) {
        return f(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8))).toLowerCase();
    }

    public void r(String str, int i) {
        s(str, "v-female-xiaoxinl", i, null);
    }

    public void s(String str, String str2, int i, String str3) {
        v(str, str2, str3, 0, new ex4$a(this, i));
    }

    public final void t() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.i = false;
        new Thread(new dx4(this), "TtsQueuePlayback").start();
    }

    public void u() {
        this.i = true;
        this.h = false;
        synchronized (this.j) {
            this.j.clear();
        }
        this.k = false;
        n();
    }

    public void v(String str, String str2, String str3, int i, ex4$b ex4_b) {
        if (TextUtils.isEmpty(str)) {
            if (ex4_b != null) {
                ex4_b.onError(-1, "合成文本不能为空");
            }
        } else if (TextUtils.isEmpty(str2)) {
            if (ex4_b != null) {
                ex4_b.onError(-1, "音色ID不能为空");
            }
        } else if (this.a > 0 && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c)) {
            new Thread(new cx4(this, str, str2, str3, i, ex4_b)).start();
        } else if (ex4_b != null) {
            ex4_b.onError(-1, "请先配置 SdkAppId、SecretId 和 SecretKey");
        }
    }

    public final void w(SynthesizerBuffer synthesizerBuffer) {
        int iWrite;
        if (synthesizerBuffer.getBuffer() == null || this.i) {
            return;
        }
        byte[] bArrArray = synthesizerBuffer.getBuffer().array();
        if (bArrArray.length == 0) {
            return;
        }
        try {
            j(synthesizerBuffer);
            if (this.e == null) {
                return;
            }
            yh.a(bArrArray);
            int i = 0;
            while (i < bArrArray.length) {
                int iMin = Math.min(this.g, bArrArray.length - i);
                if (this.i || (iWrite = this.e.write(bArrArray, i, iMin)) < 0) {
                    break;
                    break;
                }
                i += iWrite;
            }
            this.h = true;
        } catch (Exception e) {
            Log.e("AABB", "写入音频数据失败", e);
        }
    }
}
