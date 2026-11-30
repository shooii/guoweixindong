package com.huawei.hms.common;

import android.text.TextUtils;
import com.huawei.hms.common.internal.AnyClient$CallBack;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TaskApiCallWrapper;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.hianalytics.HiAnalyticsInnerClient;
import com.huawei.hms.support.log.HMSLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler$1 implements AnyClient$CallBack {
    private AtomicBoolean a = new AtomicBoolean(true);
    final /* synthetic */ TaskApiCallWrapper b;
    final /* synthetic */ HuaweiApi$RequestHandler c;

    public HuaweiApi$RequestHandler$1(HuaweiApi$RequestHandler huaweiApi$RequestHandler, TaskApiCallWrapper taskApiCallWrapper) {
        this.c = huaweiApi$RequestHandler;
        this.b = taskApiCallWrapper;
    }

    @Override // com.huawei.hms.common.internal.AnyClient$CallBack
    public void onCallback(IMessageEntity iMessageEntity, String str) {
        if (!(iMessageEntity instanceof ResponseHeader)) {
            HMSLog.e("HuaweiApi", "header is not instance of ResponseHeader");
            return;
        }
        ResponseHeader responseHeader = (ResponseHeader) iMessageEntity;
        if (responseHeader.getErrorCode() == 11) {
            this.c.a();
            HMSLog.i("HuaweiApi", "unbind service");
        }
        if (!TextUtils.isEmpty(responseHeader.getResolution())) {
            HMSLog.e("HuaweiApi", "Response has resolution: " + responseHeader.getResolution());
        }
        if (this.a.compareAndSet(true, false)) {
            HiAnalyticsInnerClient.reportEntryExit(HuaweiApi$RequestHandler.a(this.c).getContext(), responseHeader, String.valueOf(HuaweiApi$RequestHandler.a(this.c).getKitSdkVersion()));
        }
        this.b.getTaskApiCall().onResponse(HuaweiApi$RequestHandler.c(this.c), responseHeader, str, this.b.getTaskCompletionSource());
    }
}
