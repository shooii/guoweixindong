package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rq$a extends WebSocketListener {
    public final /* synthetic */ rq a;

    public rq$a(rq rqVar) {
        this.a = rqVar;
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        Log.e("AABB", "连接失败: " + response);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        JSONObject object = JSON.parseObject(str);
        if (object != null) {
            String string = object.getString("type");
            if ("final".equals(string)) {
                String string2 = object.getString("text");
                String string3 = object.getString("language");
                if (rq.a(this.a) == null || TextUtils.isEmpty(string2)) {
                    return;
                }
                rq.a(this.a).a(string3, string2);
                return;
            }
            if ("partial".equals(string)) {
                String string4 = object.getString("text");
                String string5 = object.getString("language");
                if (rq.a(this.a) == null || TextUtils.isEmpty(string4)) {
                    return;
                }
                rq.a(this.a).b(string5, string4);
            }
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        rq.b(this.a, true);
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
