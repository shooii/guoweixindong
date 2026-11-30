package com.tencent.liteav.base.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final HttpClientAndroid a;
    private final long b;

    private d(HttpClientAndroid httpClientAndroid, long j) {
        this.a = httpClientAndroid;
        this.b = j;
    }

    public static Runnable a(HttpClientAndroid httpClientAndroid, long j) {
        return new d(httpClientAndroid, j);
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.lambda$resumeRepeatDownload$3(this.a, this.b);
    }
}
