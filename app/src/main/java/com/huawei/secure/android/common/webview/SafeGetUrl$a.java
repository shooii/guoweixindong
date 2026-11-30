package com.huawei.secure.android.common.webview;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SafeGetUrl$a implements Runnable {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ SafeGetUrl b;

    public SafeGetUrl$a(SafeGetUrl safeGetUrl, CountDownLatch countDownLatch) {
        this.b = safeGetUrl;
        this.a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        SafeGetUrl safeGetUrl = this.b;
        safeGetUrl.setUrl(SafeGetUrl.a(safeGetUrl).getUrl());
        this.a.countDown();
    }
}
