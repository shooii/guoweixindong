package com.huawei.hms.api;

import android.app.Activity;
import android.content.Intent;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$g implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
    final /* synthetic */ HuaweiApiClientImpl a;

    private HuaweiApiClientImpl$g(HuaweiApiClientImpl huaweiApiClientImpl) {
        this.a = huaweiApiClientImpl;
    }

    public void a(ResolveResult<JosGetNoticeResp> resolveResult) {
        JosGetNoticeResp value;
        Intent noticeIntent;
        if (resolveResult == null || !resolveResult.getStatus().isSuccess() || (noticeIntent = (value = resolveResult.getValue()).getNoticeIntent()) == null || value.getStatusCode() != 0) {
            return;
        }
        HMSLog.i("HuaweiApiClientImpl", "get notice has intent.");
        Activity validActivity = Util.getValidActivity((Activity) HuaweiApiClientImpl.c(this.a).get(), this.a.getTopActivity());
        if (validActivity == null) {
            HMSLog.e("HuaweiApiClientImpl", "showNotice no valid activity!");
        } else {
            HuaweiApiClientImpl.a(this.a, true);
            validActivity.startActivity(noticeIntent);
        }
    }

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public /* bridge */ /* synthetic */ void onResult(ResolveResult<JosGetNoticeResp> resolveResult) {
        a(resolveResult);
    }

    public /* synthetic */ HuaweiApiClientImpl$g(HuaweiApiClientImpl huaweiApiClientImpl, HuaweiApiClientImpl$a huaweiApiClientImpl$a) {
        this(huaweiApiClientImpl);
    }
}
