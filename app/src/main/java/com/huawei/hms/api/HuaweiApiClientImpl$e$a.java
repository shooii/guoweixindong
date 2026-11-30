package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$e$a implements Runnable {
    final /* synthetic */ ResolveResult a;
    final /* synthetic */ HuaweiApiClientImpl$e b;

    public HuaweiApiClientImpl$e$a(HuaweiApiClientImpl$e huaweiApiClientImpl$e, ResolveResult resolveResult) {
        this.b = huaweiApiClientImpl$e;
        this.a = resolveResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApiClientImpl.b(this.b.a, this.a);
    }
}
