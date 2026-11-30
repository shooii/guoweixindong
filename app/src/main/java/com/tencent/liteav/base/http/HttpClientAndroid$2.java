package com.tencent.liteav.base.http;

import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.util.LiteavLog;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HttpClientAndroid$2 extends ConnectivityManager$NetworkCallback {
    final /* synthetic */ Proxy a;
    final /* synthetic */ HttpURLConnection[] b;
    final /* synthetic */ URL c;
    final /* synthetic */ CountDownLatch d;
    final /* synthetic */ HttpClientAndroid e;

    public HttpClientAndroid$2(HttpClientAndroid httpClientAndroid, Proxy proxy, HttpURLConnection[] httpURLConnectionArr, URL url, CountDownLatch countDownLatch) {
        this.e = httpClientAndroid;
        this.a = proxy;
        this.b = httpURLConnectionArr;
        this.c = url;
        this.d = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.CountDownLatch] */
    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onAvailable(Network network) {
        HttpClientAndroid httpClientAndroid = this.e;
        HttpClientAndroid.access$102(httpClientAndroid, HttpClientAndroid.access$000(httpClientAndroid).j);
        LiteavLog.i("HttpClientAndroid", "(" + this.e.hashCode() + ")createConnectionSpecifyNetwork onAvailable.");
        try {
            try {
                Proxy proxy = this.a;
                HttpURLConnection[] httpURLConnectionArr = this.b;
                if (proxy == null) {
                    httpURLConnectionArr[0] = (HttpURLConnection) network.openConnection(this.c);
                } else {
                    httpURLConnectionArr[0] = (HttpURLConnection) network.openConnection(this.c, proxy);
                }
            } catch (IOException e) {
                LiteavLog.w("HttpClientAndroid", "(" + this.e.hashCode() + ")createConnectionSpecifyNetwork failed. error: " + Log.getStackTraceString(e));
            }
        } finally {
            this.d.countDown();
        }
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onLost(Network network) {
        LiteavLog.w("HttpClientAndroid", "(" + this.e.hashCode() + ")createConnectionSpecifyNetwork onLost.");
        this.d.countDown();
    }
}
