package com.huawei.hms.common;

import com.huawei.hms.common.internal.AnyClient$CallBack;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.RequestManager;
import com.huawei.hms.core.aidl.IMessageEntity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler$2 implements AnyClient$CallBack {
    final /* synthetic */ HuaweiApi$TaskApiCallbackWrapper a;
    final /* synthetic */ RequestHeader b;
    final /* synthetic */ HuaweiApi$RequestHandler c;

    public HuaweiApi$RequestHandler$2(HuaweiApi$RequestHandler huaweiApi$RequestHandler, HuaweiApi$TaskApiCallbackWrapper huaweiApi$TaskApiCallbackWrapper, RequestHeader requestHeader) {
        this.c = huaweiApi$RequestHandler;
        this.a = huaweiApi$TaskApiCallbackWrapper;
        this.b = requestHeader;
    }

    @Override // com.huawei.hms.common.internal.AnyClient$CallBack
    public void onCallback(IMessageEntity iMessageEntity, String str) {
        AnyClient$CallBack anyClient$CallBackB = this.a.b();
        if (anyClient$CallBackB != null) {
            anyClient$CallBackB.onCallback(iMessageEntity, str);
        }
        RequestManager.removeReqByTransId(this.b.getTransactionId());
        RequestManager.getHandler().post(new HuaweiApi$RequestHandler$2$1(this));
    }
}
