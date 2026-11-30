package com.huawei.hms.support.api.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConnectService$c extends PendingResultImpl<ResolveResult<JosGetNoticeResp>, JosGetNoticeResp> {
    public ConnectService$c(ApiClient apiClient, String str, IMessageEntity iMessageEntity) {
        super(apiClient, str, iMessageEntity);
    }

    public ResolveResult<JosGetNoticeResp> a(JosGetNoticeResp josGetNoticeResp) {
        if (josGetNoticeResp == null) {
            HMSLog.e("connectservice", "JosNoticeResp is null");
            return null;
        }
        HMSLog.i("connectservice", "josNoticeResp status code :" + josGetNoticeResp.getStatusCode());
        ResolveResult<JosGetNoticeResp> resolveResult = new ResolveResult<>(josGetNoticeResp);
        resolveResult.setStatus(Status.SUCCESS);
        return resolveResult;
    }

    @Override // com.huawei.hms.support.api.PendingResultImpl
    public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity iMessageEntity) {
        return a((JosGetNoticeResp) iMessageEntity);
    }
}
