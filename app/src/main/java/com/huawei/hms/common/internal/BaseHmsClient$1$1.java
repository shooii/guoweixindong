package com.huawei.hms.common.internal;

import android.app.PendingIntent;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack$BinderCallBack;
import com.huawei.hms.core.aidl.IAIDLInvoke;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseHmsClient$1$1 implements FailedBinderCallBack$BinderCallBack {
    final /* synthetic */ BaseHmsClient$1 a;

    public BaseHmsClient$1$1(BaseHmsClient$1 baseHmsClient$1) {
        this.a = baseHmsClient$1;
    }

    @Override // com.huawei.hms.api.FailedBinderCallBack$BinderCallBack
    public void binderCallBack(int i) {
        if (i != 0) {
            BaseHmsClient.a(this.a.a, new ConnectionResult(10, (PendingIntent) null));
            BaseHmsClient.a(this.a.a, (IAIDLInvoke) null);
        }
    }
}
