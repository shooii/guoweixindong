package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class b04 {
    public Activity a;
    public WebSocket d;
    public OkHttpClient e;
    public b04$b j;
    public wh k;
    public RandomAccessFile s;
    public File t;
    public int u;
    public final String b = "wss://dashscope.aliyuncs.com/api-ws/v1/realtime?model=qwen3.5-livetranslate-flash-realtime";
    public final int c = 16000;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public String g = "zh";
    public String h = "en";
    public boolean i = false;
    public final ByteArrayOutputStream l = new ByteArrayOutputStream();
    public boolean m = true;
    public int n = 0;
    public final Handler o = new Handler(Looper.getMainLooper());
    public int p = 0;
    public final ConcurrentHashMap q = new ConcurrentHashMap();
    public final Object r = new Object();
    public volatile boolean v = false;
    public final Queue w = new LinkedList();

    public b04(Activity activity) {
        this.k = null;
        this.a = activity;
        wh whVar = this.k;
        if (whVar == null) {
            whVar = new wh();
            this.k = whVar;
        }
        whVar.c(16000);
    }

    public static /* bridge */ /* synthetic */ ConcurrentHashMap a(b04 b04Var) {
        return b04Var.q;
    }

    public static /* bridge */ /* synthetic */ b04$b b(b04 b04Var) {
        return b04Var.j;
    }

    public static /* bridge */ /* synthetic */ AtomicBoolean c(b04 b04Var) {
        return b04Var.f;
    }

    public static /* bridge */ /* synthetic */ void d(b04 b04Var, boolean z) {
        b04Var.i = z;
    }

    public static /* bridge */ /* synthetic */ void e(b04 b04Var, byte[] bArr) {
        b04Var.g(bArr);
    }

    public static /* bridge */ /* synthetic */ byte[] f(b04 b04Var, ConcurrentLinkedQueue concurrentLinkedQueue) {
        return b04Var.o(concurrentLinkedQueue);
    }

    public static byte[] i(int i, int i2, int i3, int i4) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put("RIFF".getBytes());
        byteBufferOrder.putInt(i + 36);
        byteBufferOrder.put("WAVE".getBytes());
        byteBufferOrder.put("fmt ".getBytes());
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putShort((short) i3);
        byteBufferOrder.putInt(i2);
        byteBufferOrder.putInt(((i2 * i3) * i4) / 8);
        byteBufferOrder.putShort((short) ((i3 * i4) / 8));
        byteBufferOrder.putShort((short) i4);
        byteBufferOrder.put("data".getBytes());
        byteBufferOrder.putInt(i);
        return byteBufferOrder.array();
    }

    public static short[] j(byte[] bArr) {
        short[] sArr = new short[bArr.length / 2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        return sArr;
    }

    public static byte[] p(byte[] bArr) {
        short[] sArrJ = j(bArr);
        int length = (int) ((((long) sArrJ.length) * 16000) / 24000);
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            float f = i * 1.5f;
            int i2 = (int) f;
            float f2 = f - i2;
            short s = sArrJ[i2];
            int i3 = i2 + 1;
            sArr[i] = (short) (s + (f2 * ((i3 < sArrJ.length ? sArrJ[i3] : s) - s)));
        }
        return w(sArr);
    }

    public static byte[] w(short[] sArr) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(sArr.length * 2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        for (short s : sArr) {
            byteBufferAllocate.putShort(s);
        }
        return byteBufferAllocate.array();
    }

    public final void g(byte[] bArr) {
        synchronized (this.w) {
            this.w.offer(bArr);
        }
    }

    public void h(byte[] bArr) {
        if (this.i && this.d != null) {
            String strEncodeToString = Base64.getEncoder().encodeToString(bArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "input_audio_buffer.append");
            jSONObject.put("audio", strEncodeToString);
            s(jSONObject.toJSONString());
        }
    }

    public void k() {
        try {
            this.f.set(false);
            WebSocket webSocket = this.d;
            if (webSocket != null) {
                webSocket.close(1000, "close");
                this.d = null;
            }
            wh whVar = this.k;
            if (whVar != null) {
                whVar.h();
                this.k = null;
            }
            this.e.dispatcher().executorService().shutdown();
            this.e.connectionPool().evictAll();
            if (this.e.cache() != null) {
                try {
                    this.e.cache().close();
                } catch (Exception unused) {
                }
            }
            m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void l() {
        q();
        this.e = new OkHttpClient().newBuilder().pingInterval(30L, TimeUnit.SECONDS).build();
        String strB = g85.b("7vaw/Piqqq2kpPz/q/v4qfioqaT4rqv//qml/Kqqqqj8+6Q=");
        Request requestBuild = new Request$Builder().url("wss://dashscope.aliyuncs.com/api-ws/v1/realtime?model=qwen3.5-livetranslate-flash-realtime").addHeader("Authorization", "Bearer " + strB).build();
        this.i = false;
        this.d = this.e.newWebSocket(requestBuild, new b04$a(this));
    }

    public final void m() {
        synchronized (this.r) {
            this.v = true;
            RandomAccessFile randomAccessFile = this.s;
            if (randomAccessFile == null) {
                return;
            }
            try {
                try {
                    randomAccessFile.seek(0L);
                    this.s.write(i(this.u, 16000, 1, 16));
                    this.t.getAbsolutePath();
                    try {
                        this.s.close();
                    } catch (IOException unused) {
                    }
                    this.s = null;
                } catch (Throwable th) {
                    try {
                        this.s.close();
                    } catch (IOException unused2) {
                    }
                    this.s = null;
                    this.t = null;
                    this.u = 0;
                    throw th;
                }
            } catch (Exception e) {
                Log.e("AABB", "finishWavSession error", e);
                try {
                    this.s.close();
                } catch (IOException unused3) {
                }
                this.s = null;
            }
            this.t = null;
            this.u = 0;
        }
    }

    public Queue n() {
        return this.w;
    }

    public final byte[] o(ConcurrentLinkedQueue concurrentLinkedQueue) {
        Iterator it = concurrentLinkedQueue.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[length];
        Iterator it2 = concurrentLinkedQueue.iterator();
        int length2 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public final void q() {
        m();
        this.v = false;
    }

    public void r() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("model", "qwen3-asr-flash-realtime");
        jSONObject2.put("language", this.g);
        jSONObject.put("input_audio_transcription", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("language", this.h);
        jSONObject.put("translation", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("type", "server_vad");
        jSONObject4.put("threshold", Double.valueOf(0.5d));
        jSONObject4.put("silence_duration_ms", 1000);
        jSONObject.put("turn_detection", jSONObject4);
        if (this.n == 1) {
            jSONObject.put("modalities", new String[]{"text"});
        } else {
            jSONObject.put("voice", "Tina");
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("type", "session.update");
        jSONObject5.put("session", jSONObject);
        s(jSONObject5.toJSONString());
    }

    public void s(String str) {
        WebSocket webSocket = this.d;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    public void t(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith("zh")) {
                    str = "zh";
                } else if ("no".equals(str)) {
                    str = "nb";
                } else if ("tl".equals(str)) {
                    str = "fil";
                }
                this.g = str;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (str2.startsWith("zh")) {
                str2 = "zh";
            } else if ("no".equals(str2)) {
                str2 = "nb";
            } else if ("tl".equals(str2)) {
                str2 = "fil";
            }
            this.h = str2;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void u(int i) {
        this.p = i;
    }

    public void v(b04$b b04_b) {
        this.j = b04_b;
    }
}
