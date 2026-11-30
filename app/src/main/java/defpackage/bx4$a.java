package defpackage;

import android.util.Log;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class bx4$a extends WebSocketListener {
    public final /* synthetic */ bx4 a;

    public bx4$a(bx4 bx4Var) {
        this.a = bx4Var;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
        bx4.b(this.a, false);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        StringBuilder sb = new StringBuilder("腾讯 ASR 连接失败: ");
        sb.append(response != null ? Integer.valueOf(response.code()) : "");
        sb.append(", ");
        sb.append(th.getMessage());
        Log.e("AABB", sb.toString(), th);
        bx4.b(this.a, false);
        if (bx4.a(this.a) != null) {
            bx4.a(this.a).onError(-3, "连接失败: " + th.getMessage());
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        bx4.c(this.a, str);
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        bx4.b(this.a, true);
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString byteString) {
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i, String str) {
    }
}
