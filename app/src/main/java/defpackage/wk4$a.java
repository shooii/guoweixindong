package defpackage;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class wk4$a extends WebSocketListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ wk4 c;

    public wk4$a(wk4 wk4Var, String str, String str2) {
        this.c = wk4Var;
        this.a = str;
        this.b = str2;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
        super.onClosed(webSocket, i, str);
        wk4.a(this.c).set(false);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        super.onFailure(webSocket, th, response);
        Log.e("AABB", "【WebSocket错误】" + th.getMessage());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        super.onMessage(webSocket, str);
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                String string = object.getString("type");
                switch (string.hashCode()) {
                    case 864376083:
                        if (string.equals("speech_recognized")) {
                            wk4.c(this.c, object.getJSONObject("data"));
                        }
                        break;
                    case 1025859054:
                        if (string.equals("speech_recognizing")) {
                            wk4.d(this.c, object.getJSONObject("data"));
                        }
                        break;
                    case 1991688185:
                        if (string.equals("recognition_started")) {
                            wk4.b(this.c, true);
                        }
                        break;
                    case 2122036151:
                        if (string.equals("connection_established")) {
                            wk4.e(this.c, this.a, this.b);
                        }
                        break;
                }
            }
        } catch (Exception unused) {
            str.substring(0, Math.min(50, str.length()));
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        super.onOpen(webSocket, response);
        wk4.a(this.c).set(true);
    }
}
