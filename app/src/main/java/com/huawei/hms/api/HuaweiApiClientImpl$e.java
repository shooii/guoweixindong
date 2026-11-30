package com.huawei.hms.api;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.entity.core.ConnectResp;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$e implements ResultCallback<ResolveResult<ConnectResp>> {
    final /* synthetic */ HuaweiApiClientImpl a;

    private HuaweiApiClientImpl$e(HuaweiApiClientImpl huaweiApiClientImpl) {
        this.a = huaweiApiClientImpl;
    }

    public void a(ResolveResult<ConnectResp> resolveResult) {
        new Handler(Looper.getMainLooper()).post(new HuaweiApiClientImpl$e$a(this, resolveResult));
    }

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public /* bridge */ /* synthetic */ void onResult(ResolveResult<ConnectResp> resolveResult) {
        a(resolveResult);
    }

    public /* synthetic */ HuaweiApiClientImpl$e(HuaweiApiClientImpl huaweiApiClientImpl, HuaweiApiClientImpl$a huaweiApiClientImpl$a) {
        this(huaweiApiClientImpl);
    }
}
