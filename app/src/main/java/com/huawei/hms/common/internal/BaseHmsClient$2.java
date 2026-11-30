package com.huawei.hms.common.internal;

import com.huawei.hms.adapter.AvailableAdapter$AvailableCallBack;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseHmsClient$2 implements AvailableAdapter$AvailableCallBack {
    final /* synthetic */ BaseHmsClient a;

    public BaseHmsClient$2(BaseHmsClient baseHmsClient) {
        this.a = baseHmsClient;
    }

    @Override // com.huawei.hms.adapter.AvailableAdapter$AvailableCallBack
    public void onComplete(int i) {
        BaseHmsClient.a(this.a, i);
    }
}
