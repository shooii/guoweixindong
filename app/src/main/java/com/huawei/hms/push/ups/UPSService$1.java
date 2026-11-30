package com.huawei.hms.push.ups;

import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.push.ups.entity.CodeResult;
import com.huawei.hms.push.ups.entity.UPSTurnCallBack;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UPSService$1 implements OnCompleteListener<Void> {
    final /* synthetic */ UPSTurnCallBack a;

    public UPSService$1(UPSTurnCallBack uPSTurnCallBack) {
        this.a = uPSTurnCallBack;
    }

    @Override // com.huawei.hmf.tasks.OnCompleteListener
    public void onComplete(Task<Void> task) {
        if (task.isSuccessful()) {
            this.a.onResult(new CodeResult());
        } else {
            ApiException apiException = (ApiException) task.getException();
            this.a.onResult(new CodeResult(apiException.getStatusCode(), apiException.getMessage()));
        }
    }
}
