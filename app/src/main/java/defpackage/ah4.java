package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ah4 {
    public WebSocket b;
    public OkHttpClient c;
    public ah4$b e;
    public final String a = "wss://dev.asr.bitdynamic.net/ws/asr";
    public boolean d = false;
    public final ScheduledExecutorService f = Executors.newSingleThreadScheduledExecutor();

    public static /* bridge */ /* synthetic */ ah4$b a(ah4 ah4Var) {
        return ah4Var.e;
    }

    public static /* bridge */ /* synthetic */ void b(ah4 ah4Var, boolean z) {
        ah4Var.d = z;
    }

    public void c() {
        try {
            this.d = false;
            this.f.shutdown();
            WebSocket webSocket = this.b;
            if (webSocket != null) {
                webSocket.close(1000, "close");
                this.b = null;
            }
            this.c.dispatcher().executorService().shutdown();
            this.c.connectionPool().evictAll();
            if (this.c.cache() != null) {
                try {
                    this.c.cache().close();
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(pw3.c())) {
            return;
        }
        this.c = new OkHttpClient().newBuilder().pingInterval(30L, TimeUnit.SECONDS).build();
        String str2 = "wss://dev.asr.bitdynamic.net/ws/asr?token=" + pw3.c();
        Log.e("AABB", "url: ".concat(str2));
        this.b = this.c.newWebSocket(new Request$Builder().url(str2).build(), new ah4$a(this, str));
    }

    public byte[] e(float[] fArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(fArr.length * 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        for (float f : fArr) {
            byteBufferAllocate.putFloat(f);
        }
        return byteBufferAllocate.array();
    }

    public float[] f(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int length = bArr.length / 2;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = byteBufferWrap.getShort() / 32768.0f;
        }
        return fArr;
    }

    public void g(String str) {
        WebSocket webSocket = this.b;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    public void h(byte[] bArr) {
        WebSocket webSocket;
        if (this.d && (webSocket = this.b) != null) {
            webSocket.send(ByteString.of(e(f(bArr))));
        }
    }

    public void i(ah4$b ah4_b) {
        this.e = ah4_b;
    }
}
