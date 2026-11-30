package com.huawei.hms.adapter;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter$a extends PendingResultImpl<ResolveResult<CoreBaseResponse>, CoreBaseResponse> {
    public BaseAdapter$a(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
        super(apiClient, str, iMessageEntity);
    }

    public ResolveResult<CoreBaseResponse> a(CoreBaseResponse coreBaseResponse) {
        ResolveResult<CoreBaseResponse> resolveResult = new ResolveResult<>(coreBaseResponse);
        resolveResult.setStatus(Status.SUCCESS);
        return resolveResult;
    }

    @Override // com.huawei.hms.support.api.PendingResultImpl
    public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity iMessageEntity) {
        return a((CoreBaseResponse) iMessageEntity);
    }
}
