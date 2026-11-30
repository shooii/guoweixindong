package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$f$a implements Runnable {
    final /* synthetic */ ResolveResult a;
    final /* synthetic */ HuaweiApiClientImpl$f b;

    public HuaweiApiClientImpl$f$a(HuaweiApiClientImpl$f huaweiApiClientImpl$f, ResolveResult resolveResult) {
        this.b = huaweiApiClientImpl$f;
        this.a = resolveResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApiClientImpl.a(this.b.a, this.a);
    }
}
