package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.util.Date;
import net.bitdynamic.bitdynamicapp.model.MessageModel;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cz4$a extends WebSocketListener {
    public final /* synthetic */ cz4$b a;
    public final /* synthetic */ cz4 b;

    public cz4$a(cz4 cz4Var, cz4$b cz4_b) {
        this.b = cz4Var;
        this.a = cz4_b;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
        super.onClosed(webSocket, i, str);
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i, String str) {
        super.onClosing(webSocket, i, str);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        super.onFailure(webSocket, th, response);
        th.getMessage();
        cz4.d(this.b, false);
        if (cz4.a(this.b) < 2) {
            cz4 cz4Var = this.b;
            cz4.c(cz4Var, cz4.a(cz4Var) + 1);
            this.b.f(this.a);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        super.onMessage(webSocket, str);
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                String string = object.getString("type");
                if ("system".equals(string)) {
                    String[] strArrSplit = object.getString("content").split("=");
                    if (strArrSplit.length == 2) {
                        cz4.e(this.b, strArrSplit[1]);
                        cz4.b(this.b);
                        return;
                    }
                    return;
                }
                if (!"message".equals(string)) {
                    "error".equals(string);
                    return;
                }
                String string2 = object.getString("content");
                long jLongValue = object.getLong("timestamp").longValue();
                String string3 = object.getString("fileUrl");
                String string4 = object.getString("senderId");
                String str2 = "20";
                if (!TextUtils.isEmpty(string4) && string4.equals(cz4.b(this.b))) {
                    str2 = "10";
                }
                String strU = g85.u(new Date(jLongValue));
                this.a.a(!TextUtils.isEmpty(string3) ? new MessageModel(str2, string2, string3, strU) : new MessageModel(str2, string2, null, strU));
            }
        } catch (Exception e) {
            Log.e("AABB", "留言socket onMessage：" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        super.onOpen(webSocket, response);
        cz4.d(this.b, true);
        cz4.c(this.b, 0);
        response.toString();
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString byteString) {
        super.onMessage(webSocket, byteString);
        byteString.toString();
    }
}
