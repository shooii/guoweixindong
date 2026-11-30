package defpackage;

import android.util.Base64;
import android.util.Log;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zl {
    public WebSocket a;
    public OkHttpClient b;
    public boolean c = false;
    public xl d = null;
    public String e = "en";
    public String f = "en";

    public static /* bridge */ /* synthetic */ xl a(zl zlVar) {
        return zlVar.d;
    }

    public static /* bridge */ /* synthetic */ void b(zl zlVar) {
        zlVar.h();
    }

    public void c() {
        try {
            WebSocket webSocket = this.a;
            if (webSocket != null) {
                webSocket.close(1000, "close");
            }
        } catch (Exception unused) {
        }
        this.a = null;
    }

    public void d(zl$b zl_b) {
        this.b = new OkHttpClient();
        Request requestBuild = new Request$Builder().url("wss://voicelivetestsoutheastasia.openai.azure.com/voice-live/realtime?api-version=2025-10-01&model=gpt-5-nano").addHeader("api-key", "8xrqWAwOrUJytQ5xFofkBxLzKOfJO0aR0vAEDcIai1YfAL2GUtXzJQQJ99CCACqBBLyXJ3w3AAAAACOGB4a9").build();
        xl xlVar = new xl();
        this.d = xlVar;
        xlVar.d();
        this.a = this.b.newWebSocket(requestBuild, new zl$a(this, zl_b));
    }

    public void e(String str, String str2) {
        this.e = str;
        this.f = str2;
    }

    public void f() {
        c();
        xl xlVar = this.d;
        if (xlVar != null) {
            xlVar.e();
            this.d = null;
        }
    }

    public void g(byte[] bArr) {
        if (this.c) {
            try {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "input_audio_buffer.append");
                jSONObject.put("audio", strEncodeToString);
                this.a.send(jSONObject.toString());
            } catch (Exception e) {
                Log.e("AABB", "send error", e);
                e.printStackTrace();
            }
        }
    }

    public final void h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "session.update");
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("text");
            jSONArray.put("audio");
            jSONObject2.put("modalities", jSONArray);
            jSONObject2.put("instructions", String.format("You are a simultaneous interpreter.\nTarget language: %s.\nRules:\n1) Translate sentence by sentence (output each sentence as it completes).\n2) Keep context consistent across turns (pronouns, terms, tone, references).\n3) Preserve meaning faithfully; do not add explanations or extra content.\n4) Keep proper nouns, numbers, and code as-is unless a standard translation is obvious.\n5) Output translation text only.", this.e));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", "en-US-AvaMultilingualNeural");
            jSONObject3.put("type", "azure-standard");
            jSONObject2.put("voice", jSONObject3);
            jSONObject2.put("input_audio_format", "pcm16");
            jSONObject2.put("output_audio_format", "pcm16");
            jSONObject2.put("input_audio_sampling_rate", 16000);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", "azure_semantic_vad");
            jSONObject4.put("threshold", 0.5d);
            jSONObject4.put("prefix_padding_ms", 300);
            jSONObject4.put("silence_duration_ms", 200);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("model", "semantic_detection_v1");
            jSONObject5.put("threshold_level", "default");
            jSONObject5.put("timeout_ms", 1000);
            jSONObject4.put("end_of_utterance_detection", jSONObject5);
            jSONObject4.put("speech_duration_ms", 80);
            jSONObject4.put("remove_filler_words", false);
            jSONObject4.put("create_response", true);
            jSONObject4.put("interrupt_response", false);
            jSONObject2.put("turn_detection", jSONObject4);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("model", "azure-speech");
            jSONObject2.put("input_audio_transcription", jSONObject6);
            jSONObject.put("session", jSONObject2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.a.send(jSONObject.toString());
    }
}
