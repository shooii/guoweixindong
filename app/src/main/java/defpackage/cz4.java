package defpackage;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cz4 {
    public WebSocket b;
    public OkHttpClient c;
    public String d;
    public final String a = "bitdynamic/ws/chat";
    public int e = 0;
    public boolean f = false;

    public static /* bridge */ /* synthetic */ int a(cz4 cz4Var) {
        return cz4Var.e;
    }

    public static /* bridge */ /* synthetic */ String b(cz4 cz4Var) {
        return cz4Var.d;
    }

    public static /* bridge */ /* synthetic */ void c(cz4 cz4Var, int i) {
        cz4Var.e = i;
    }

    public static /* bridge */ /* synthetic */ void d(cz4 cz4Var, boolean z) {
        cz4Var.f = z;
    }

    public static /* bridge */ /* synthetic */ void e(cz4 cz4Var, String str) {
        cz4Var.d = str;
    }

    public void f(cz4$b cz4_b) {
        String strC = pw3.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        Request requestBuild = new Request$Builder().url(m42.V.replaceAll("https", "wss") + "bitdynamic/ws/chat?token=" + strC).build();
        OkHttpClient okHttpClientBuild = new OkHttpClient().newBuilder().pingInterval(30L, TimeUnit.SECONDS).protocols(Collections.singletonList(Protocol.HTTP_1_1)).build();
        this.c = okHttpClientBuild;
        this.b = okHttpClientBuild.newWebSocket(requestBuild, new cz4$a(this, cz4_b));
    }

    public boolean g(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "message");
            String strB = gj2.n;
            if (strB == null) {
                strB = gj2.b();
            }
            jSONObject.put("sourceLanguage", strB);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("content", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("fileId", str2);
            }
            return this.b.send(jSONObject.toJSONString());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
