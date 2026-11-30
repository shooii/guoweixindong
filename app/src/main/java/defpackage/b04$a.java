package defpackage;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.util.Base64;
import java.util.concurrent.ConcurrentLinkedQueue;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class b04$a extends WebSocketListener {
    public final /* synthetic */ b04 a;

    public b04$a(b04 b04Var) {
        this.a = b04Var;
    }

    public static /* synthetic */ ConcurrentLinkedQueue a(String str) {
        return new ConcurrentLinkedQueue();
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
        b04.d(this.a, false);
        b04.c(this.a).set(false);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        Log.e("AABB", "连接失败: " + response);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                String string = object.getString("type");
                if ("session.created".equals(string)) {
                    this.a.r();
                    return;
                }
                if ("session.updated".equals(string)) {
                    b04.d(this.a, true);
                    return;
                }
                if ("conversation.item.input_audio_transcription.text".equals(string)) {
                    String string2 = object.getString("text");
                    String string3 = object.getString("stash");
                    object.getString("language");
                    String string4 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).b(string4, string2 + string3);
                        return;
                    }
                    return;
                }
                if ("conversation.item.input_audio_transcription.completed".equals(string)) {
                    String string5 = object.getString("transcript");
                    object.getString("language");
                    String string6 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).a(string6, string5);
                        return;
                    }
                    return;
                }
                if ("response.text.text".equals(string)) {
                    String string7 = object.getString("text");
                    String string8 = object.getString("stash");
                    String string9 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).d(string9, string7 + string8);
                        return;
                    }
                    return;
                }
                if ("response.text.done".equals(string)) {
                    String string10 = object.getString("text");
                    String string11 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).c(string11, string10);
                        return;
                    }
                    return;
                }
                if ("response.audio_transcript.text".equals(string)) {
                    String string12 = object.getString("text");
                    String string13 = object.getString("stash");
                    String string14 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).d(string14, string12 + string13);
                        return;
                    }
                    return;
                }
                if ("response.audio_transcript.done".equals(string)) {
                    String string15 = object.getString("transcript");
                    String string16 = object.getString("item_id");
                    if (b04.b(this.a) != null) {
                        b04.b(this.a).c(string16, string15);
                        return;
                    }
                    return;
                }
                if ("response.audio.delta".equals(string)) {
                    String string17 = object.getString("delta");
                    ((ConcurrentLinkedQueue) b04.a(this.a).computeIfAbsent(object.getString("item_id"), new a04())).add(Base64.getDecoder().decode(string17));
                    return;
                }
                if ("response.audio.done".equals(string)) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) b04.a(this.a).remove(object.getString("item_id"));
                    if (concurrentLinkedQueue != null) {
                        b04.e(this.a, b04.p(b04.f(this.a, concurrentLinkedQueue)));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        b04.c(this.a).set(true);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString byteString) {
        byteString.toString();
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i, String str) {
    }
}
