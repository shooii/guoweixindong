package com.huawei.hms.api;

import android.os.Handler$Callback;
import android.os.Message;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$a implements Handler$Callback {
    final /* synthetic */ HuaweiApiClientImpl a;

    public HuaweiApiClientImpl$a(HuaweiApiClientImpl huaweiApiClientImpl) {
        this.a = huaweiApiClientImpl;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 2) {
            return false;
        }
        HMSLog.e("HuaweiApiClientImpl", "In connect, bind core service time out");
        if (HuaweiApiClientImpl.a(this.a).get() == 5) {
            HuaweiApiClientImpl.a(this.a, 1);
            HuaweiApiClientImpl.b(this.a);
        }
        return true;
    }
}
