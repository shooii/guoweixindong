package com.tencent.liteav.base.http;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HttpClientAndroid$1 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ boolean d;
    final /* synthetic */ int e;
    final /* synthetic */ int f;
    final /* synthetic */ String g;
    final /* synthetic */ String h;
    final /* synthetic */ String i;
    final /* synthetic */ int j;
    final /* synthetic */ HttpClientAndroid k;

    public HttpClientAndroid$1(HttpClientAndroid httpClientAndroid, int i, int i2, int i3, boolean z, int i4, int i5, String str, String str2, String str3, int i6) {
        this.k = httpClientAndroid;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = i4;
        this.f = i5;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpClientAndroid.access$002(this.k, new HttpClientAndroid$b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, HttpClientAndroid$d.a(this.j)));
        HttpClientAndroid.access$102(this.k, HttpClientAndroid$d.DEFAULT);
        if (this.e > 0) {
            HttpClientAndroid.access$202(this.k, 0L);
            HttpClientAndroid.access$302(this.k, SystemClock.elapsedRealtime());
        }
    }
}
