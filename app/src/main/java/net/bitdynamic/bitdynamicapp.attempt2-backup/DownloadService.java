package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import defpackage.f31;
import defpackage.fy1;
import defpackage.g31;
import defpackage.g85;
import defpackage.h31;
import defpackage.i31;
import defpackage.j31;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.bitdynamic.bitdynamicapp.view.MoreTranslateActivity;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Request.Builder;
import okhttp3.Response;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DownloadService extends Service {
    public NotificationManager i;
    public h53$d j;
    public ExecutorService k;
    public Handler l;
    public DownloadService$a m;
    public final String a = "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/sherpa-onnx-qwen3-asr-0.6B.zip";
    public final String b = "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/Hy-MT1.5-1.8B-1.25bit.gguf";
    public final String c = "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/supertonic-3.zip";
    public final String d = "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/matcha-icefall-zh-en.zip";
    public final String[] e = fy1.M;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final AtomicLong g = new AtomicLong(0);
    public long h = 0;
    public final IBinder n = new DownloadService$b(this);
    public long o = 0;

    public static /* synthetic */ void a(DownloadService downloadService) {
        downloadService.l();
    }

    public static /* synthetic */ void b(DownloadService downloadService, String str) {
        downloadService.o(str);
    }

    public static /* synthetic */ void c(DownloadService downloadService, String str) {
        downloadService.m(str);
    }

    public static /* synthetic */ void d(DownloadService downloadService) {
        downloadService.p();
    }

    public static /* synthetic */ void e(DownloadService downloadService, int i, String str) {
        downloadService.n(i, str);
    }

    public final void A(String str) {
        h53$d h53_d = this.j;
        if (h53_d == null || this.i == null) {
            return;
        }
        h53_d.i(getString(R.string.h1)).h(str).n(0, 0, false).l(false).e(true);
        this.i.notify(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, this.j.b());
    }

    public final void B(int i, String str) {
        h53$d h53_d = this.j;
        if (h53_d == null || this.i == null) {
            return;
        }
        h53_d.n(100, i, false).i(getString(R.string.L)).h(str);
        this.i.notify(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, this.j.b());
    }

    public final void C(String str) {
        h53$d h53_d = this.j;
        if (h53_d == null || this.i == null) {
            return;
        }
        h53_d.h(str);
        this.i.notify(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, this.j.b());
    }

    public final void f() {
        NotificationChannel notificationChannel = new NotificationChannel("offline_download_channel", getString(R.string.f1), 3);
        notificationChannel.setShowBadge(false);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setVibrationPattern(new long[]{0});
        NotificationManager notificationManager = this.i;
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public final void g(Response response, File file, long j) throws IOException {
        InputStream inputStreamByteStream = response.body().byteStream();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(j);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamByteStream.read(bArr);
                    if (i == -1) {
                        randomAccessFile.close();
                        inputStreamByteStream.close();
                        return;
                    } else if (this.f.get()) {
                        randomAccessFile.close();
                        inputStreamByteStream.close();
                        return;
                    } else {
                        randomAccessFile.write(bArr, 0, i);
                        this.g.addAndGet(i);
                        t();
                    }
                    inputStreamByteStream.close();
                    throw th;
                }
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            inputStreamByteStream.close();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0115, please report this as an issue */
    public final void h(OkHttpClient okHttpClient, String str, File file, long j, long j2) throws Throwable {
        Throwable th;
        long length = j;
        int i = 0;
        while (i < 5 && !this.f.get()) {
            try {
                Request.Builder request$Builder = new Request.Builder().url(str).get();
                if (length > 0 && j2 > 0 && length < j2) {
                    request$Builder.header("Range", "bytes=" + length + "-");
                }
                Response responseExecute = okHttpClient.newCall(request$Builder.build()).execute();
                try {
                    if (!responseExecute.isSuccessful() && responseExecute.code() != 206) {
                        if (length > 0) {
                            file.delete();
                            this.g.set(0L);
                        }
                        Response responseExecute2 = okHttpClient.newCall(new Request.Builder().url(str).get().build()).execute();
                        try {
                            if (!responseExecute2.isSuccessful() || responseExecute2.body() == null) {
                                throw new IOException(getString(R.string.I, Integer.valueOf(responseExecute2.code())));
                            }
                            g(responseExecute2, file, 0L);
                            responseExecute2.close();
                            responseExecute.close();
                            return;
                        } catch (Throwable th2) {
                            if (responseExecute2 == null) {
                                throw th2;
                            }
                            try {
                                responseExecute2.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                            if (responseExecute == null) {
                                throw th;
                            }
                            responseExecute.close();
                            throw th;
                        }
                    }
                    if (responseExecute.body() == null) {
                        throw new IOException(getString(R.string.H));
                    }
                    try {
                        g(responseExecute, file, length);
                        try {
                            responseExecute.close();
                            return;
                        } catch (IOException e) {
                            e = e;
                            i = 0;
                            if (this.f.get()) {
                                return;
                            }
                            if (file.exists()) {
                                length = file.length();
                            } else {
                                length = 0;
                            }
                            i++;
                            if (i < 5) {
                                throw e;
                            }
                            long jMin = Math.min(((long) i) * 2000, 10000L);
                            String string = getString(R.string.K, Long.valueOf(jMin / 1000), Integer.valueOf(i), 5);
                            Log.e("AABB", "下载失败: " + string);
                            u(string);
                            try {
                                Thread.sleep(jMin);
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i = 0;
                        if (responseExecute == null) {
                            throw th;
                        }
                        try {
                            responseExecute.close();
                            throw th;
                        } catch (Throwable th5) {
                            th.addSuppressed(th5);
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                if (responseExecute == null) {
                    throw th;
                }
                responseExecute.close();
                throw th;
            } catch (IOException e2) {
                e = e2;
                if (this.f.get()) {
                    return;
                }
                if (file.exists()) {
                    length = file.length();
                } else {
                    length = 0;
                }
                i++;
                if (i < 5) {
                    throw e;
                }
                long jMin2 = Math.min(((long) i) * 2000, 10000L);
                String string2 = getString(R.string.K, Long.valueOf(jMin2 / 1000), Integer.valueOf(i), 5);
                Log.e("AABB", "下载失败: " + string2);
                u(string2);
                Thread.sleep(jMin2);
            }
        }
    }

    public final String i(long j) {
        if (j >= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            if (j < 1048576) {
                return String.format("%.1f KB", Double.valueOf(j / 1024.0d));
            }
            return j < 1073741824 ? String.format("%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format("%.2f GB", Double.valueOf(j / 1.073741824E9d));
        }
        return j + " B";
    }

    public final File j() {
        return g85.j(this);
    }

    public final long k(OkHttpClient okHttpClient, String str) throws IOException {
        Response responseExecute;
        String strHeader;
        try {
            Response responseExecute2 = okHttpClient.newCall(new Request.Builder().url(str).head().build()).execute();
            try {
                try {
                    if (responseExecute2.isSuccessful() && (strHeader = responseExecute2.header("Content-Length")) != null) {
                        long j = Long.parseLong(strHeader);
                        responseExecute2.close();
                        return j;
                    }
                    responseExecute2.close();
                    responseExecute = okHttpClient.newCall(new Request.Builder().url(str).get().build()).execute();
                    if (responseExecute.isSuccessful() || responseExecute.body() == null) {
                        responseExecute.close();
                        return -1L;
                    }
                    long jContentLength = responseExecute.body().contentLength();
                    responseExecute.body().close();
                    responseExecute.close();
                    return jContentLength;
                    if (responseExecute.isSuccessful()) {
                    }
                    responseExecute.close();
                    return -1L;
                } catch (Throwable th) {
                    if (responseExecute != null) {
                        try {
                            responseExecute.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
                responseExecute = okHttpClient.newCall(new Request.Builder().url(str).get().build()).execute();
            } catch (Throwable th3) {
                if (responseExecute2 != null) {
                    try {
                        responseExecute2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void l() {
        DownloadService$a downloadService$a = this.m;
        if (downloadService$a != null) {
            downloadService$a.y();
        }
        stopForeground(1);
        stopSelf();
    }

    public final /* synthetic */ void m(String str) {
        DownloadService$a downloadService$a = this.m;
        if (downloadService$a != null) {
            downloadService$a.k(str);
        }
    }

    public final /* synthetic */ void n(int i, String str) {
        DownloadService$a downloadService$a = this.m;
        if (downloadService$a != null) {
            downloadService$a.c(i, str);
        }
        B(i, str);
    }

    public final /* synthetic */ void o(String str) {
        DownloadService$a downloadService$a = this.m;
        if (downloadService$a != null) {
            downloadService$a.v(str);
        }
        C(str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.n;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.l = new Handler(Looper.getMainLooper());
        this.k = Executors.newSingleThreadExecutor();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f.set(true);
        ExecutorService executorService = this.k;
        if (executorService != null && !executorService.isShutdown()) {
            this.k.shutdown();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null || !"START_DOWNLOAD".equals(intent.getAction())) {
            return 2;
        }
        this.f.set(false);
        w();
        x();
        return 2;
    }

    public final /* synthetic */ void p() throws Throwable {
        try {
            String[] strArr = {"https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/sherpa-onnx-qwen3-asr-0.6B.zip", "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/supertonic-3.zip", "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/matcha-icefall-zh-en.zip", "https://us-east-offline-package-1253405767.cos.na-ashburn.myqcloud.com/Hy-MT1.5-1.8B-1.25bit.gguf"};
            OkHttpClient.Builder okHttpClient$Builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient okHttpClientBuild = okHttpClient$Builder.connectTimeout(30L, timeUnit).readTimeout(300L, timeUnit).writeTimeout(60L, timeUnit).build();
            String[] strArr2 = this.e;
            long[] jArr = new long[strArr2.length];
            long[] jArr2 = new long[strArr2.length];
            boolean[] zArr = new boolean[strArr2.length];
            boolean z = false;
            long j = 0;
            for (int i = 0; i < this.e.length; i++) {
                File file = new File(j(), this.e[i]);
                jArr2[i] = file.exists() ? file.length() : 0L;
                jArr[i] = k(okHttpClientBuild, strArr[i]);
                file.getAbsolutePath();
                long j2 = jArr2[i];
                long j3 = jArr[i];
                long j4 = jArr[i];
                if (j4 <= 0 || jArr2[i] != j4) {
                    z = true;
                    zArr[i] = true;
                    j += j4 > 0 ? j4 - jArr2[i] : 0L;
                } else {
                    zArr[i] = false;
                }
            }
            if (!z) {
                r();
                return;
            }
            this.h = j;
            this.g.set(0L);
            for (int i2 = 0; i2 < this.e.length; i2++) {
                if (zArr[i2]) {
                    if (this.f.get()) {
                        q();
                        return;
                    }
                    h(okHttpClientBuild, strArr[i2], new File(j(), this.e[i2]), jArr2[i2], jArr[i2]);
                }
            }
            if (this.f.get()) {
                return;
            }
            r();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("AABB", "Service 下载失败: " + e.getMessage());
            s(e.getMessage());
        }
    }

    public final void q() {
        y();
        stopForeground(1);
        stopSelf();
    }

    public final void r() {
        u(getString(R.string.G));
        z();
        this.l.postDelayed(new h31(this), 500L);
    }

    public final void s(String str) {
        u(getString(R.string.J, str));
        A(str);
        this.l.post(new i31(this, str));
        stopForeground(2);
        stopSelf();
    }

    public final void t() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.o < 150) {
            return;
        }
        this.o = jCurrentTimeMillis;
        long j = this.g.get();
        long j2 = this.h;
        if (j2 <= 0) {
            return;
        }
        this.l.post(new j31(this, (int) ((100 * j) / j2), getString(R.string.M, i(j), i(this.h))));
    }

    public final void u(String str) {
        this.l.post(new g31(this, str));
    }

    public void v(DownloadService$a downloadService$a) {
        this.m = downloadService$a;
    }

    public final void w() {
        this.i = (NotificationManager) getSystemService("notification");
        f();
        h53$d h53_dG = new h53$d(this, "offline_download_channel").o(R.mipmap.c).i(getString(R.string.L)).h(getString(R.string.K1)).n(100, 0, false).l(true).g(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MoreTranslateActivity.class), 201326592));
        this.j = h53_dG;
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, h53_dG.b(), 1);
        } else {
            startForeground(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, h53_dG.b());
        }
    }

    public void x() {
        ExecutorService executorService = this.k;
        if (executorService == null || executorService.isShutdown()) {
            this.k = Executors.newSingleThreadExecutor();
        }
        this.k.execute(new f31(this));
    }

    public final void y() {
        h53$d h53_d = this.j;
        if (h53_d == null || this.i == null) {
            return;
        }
        h53_d.i(getString(R.string.F)).n(0, 0, false).l(false).e(true);
        this.i.notify(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, this.j.b());
    }

    public final void z() {
        h53$d h53_d = this.j;
        if (h53_d == null || this.i == null) {
            return;
        }
        h53_d.i(getString(R.string.g1)).h(getString(R.string.G)).n(0, 0, false).l(false).e(true);
        this.i.notify(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, this.j.b());
    }
}
