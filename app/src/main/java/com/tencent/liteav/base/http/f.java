package com.tencent.liteav.base.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class f implements Runnable {
    private final HttpClientAndroid a;
    private final HttpClientAndroid$f b;
    private final long c;

    private f(HttpClientAndroid httpClientAndroid, HttpClientAndroid$f httpClientAndroid$f, long j) {
        this.a = httpClientAndroid;
        this.b = httpClientAndroid$f;
        this.c = j;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, HttpClientAndroid$f httpClientAndroid$f, long j) {
        return new f(httpClientAndroid, httpClientAndroid$f, j);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$doReadData$5(this.a, this.b, this.c);
    }
}
