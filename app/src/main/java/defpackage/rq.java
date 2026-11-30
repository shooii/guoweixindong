package defpackage;

import android.text.TextUtils;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rq {
    public WebSocket a;
    public OkHttpClient b;
    public rq$b d;
    public boolean c = false;
    public final ScheduledExecutorService e = Executors.newSingleThreadScheduledExecutor();

    public static /* bridge */ /* synthetic */ rq$b a(rq rqVar) {
        return rqVar.d;
    }

    public static /* bridge */ /* synthetic */ void b(rq rqVar, boolean z) {
        rqVar.c = z;
    }

    public void c() {
        try {
            this.c = false;
            this.e.shutdown();
            if (this.a != null) {
                e("{\"action\": \"stop\"}");
                this.a.close(1000, "close");
                this.a = null;
            }
            this.b.dispatcher().executorService().shutdown();
            this.b.connectionPool().evictAll();
            if (this.b.cache() != null) {
                try {
                    this.b.cache().close();
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(cl4.q) || TextUtils.isEmpty(cl4.r)) {
            return;
        }
        String strB = gj2.n;
        if (strB == null) {
            strB = gj2.b();
        }
        this.b = new OkHttpClient().newBuilder().pingInterval(30L, TimeUnit.SECONDS).build();
        this.a = this.b.newWebSocket(new Request$Builder().url(cl4.q).header("Authorization", "Bearer " + cl4.r).header("content-language", strB).build(), new rq$a(this));
    }

    public void e(String str) {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    public void f(byte[] bArr) {
        WebSocket webSocket;
        if (this.c && (webSocket = this.a) != null) {
            webSocket.send(ByteString.of(bArr));
        }
    }

    public void g(rq$b rq_b) {
        this.d = rq_b;
    }
}
