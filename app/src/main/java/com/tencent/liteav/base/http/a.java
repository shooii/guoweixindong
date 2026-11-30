package com.tencent.liteav.base.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class a implements Runnable {
    private final HttpClientAndroid a;
    private final HttpClientAndroid$e b;

    private a(HttpClientAndroid httpClientAndroid, HttpClientAndroid$e httpClientAndroid$e) {
        this.a = httpClientAndroid;
        this.b = httpClientAndroid$e;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, HttpClientAndroid$e httpClientAndroid$e) {
        return new a(httpClientAndroid, httpClientAndroid$e);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$sendInternal$0(this.a, this.b);
    }
}
