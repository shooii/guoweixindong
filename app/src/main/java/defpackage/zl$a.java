package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zl$a extends WebSocketListener {
    public final /* synthetic */ zl$b a;
    public final /* synthetic */ zl b;

    public zl$a(zl zlVar, zl$b zl_b) {
        this.b = zlVar;
        this.a = zl_b;
    }

    public static /* synthetic */ void a(zl$a zl_a) {
        zl_a.b();
    }

    public final /* synthetic */ void b() {
        zl.b(this.b);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        Log.e("AABB", "error", th);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        zl$b zl_b;
        zl$b zl_b2;
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                String string = object.getString("type");
                if ("session.updated".equals(string)) {
                    this.b.c = true;
                    return;
                }
                if ("conversation.item.input_audio_transcription.completed".equals(string)) {
                    String string2 = object.getString("transcript");
                    if (TextUtils.isEmpty(string2) || (zl_b2 = this.a) == null) {
                        return;
                    }
                    zl_b2.b(string2);
                    return;
                }
                if ("response.audio_transcript.done".equals(string)) {
                    String string3 = object.getString("transcript");
                    if (TextUtils.isEmpty(string3) || (zl_b = this.a) == null) {
                        return;
                    }
                    zl_b.a(string3);
                    return;
                }
                if ("response.audio.delta".equals(string)) {
                    String string4 = object.getString("delta");
                    if (TextUtils.isEmpty(string4)) {
                        return;
                    }
                    zl.a(this.b).b(Base64.decode(string4, 2));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        new Handler(Looper.getMainLooper()).postDelayed(new yl(this), 200L);
    }
}
