package defpackage;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ah4$a extends WebSocketListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ ah4 b;

    public ah4$a(ah4 ah4Var, String str) {
        this.b = ah4Var;
        this.a = str;
    }

    public static /* synthetic */ void a(ah4$a ah4_a, String str) {
        ah4_a.b(str);
    }

    public final /* synthetic */ void b(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("language", str);
        this.b.g(jSONObject.toJSONString());
        ah4.b(this.b, true);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        Log.e("AABB", "连接失败: " + response);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        JSONObject object = JSON.parseObject(str);
        if (object == null || !object.getBooleanValue("is_final")) {
            return;
        }
        String string = object.getString("text");
        if (ah4.a(this.b) != null) {
            ah4.a(this.b).c(string);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        new Thread(new zg4(this, this.a)).start();
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString byteString) {
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i, String str) {
    }
}
