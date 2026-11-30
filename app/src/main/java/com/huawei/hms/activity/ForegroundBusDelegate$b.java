package com.huawei.hms.activity;

import com.huawei.hms.adapter.AvailableAdapter$AvailableCallBack;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ForegroundBusDelegate$b implements AvailableAdapter$AvailableCallBack {
    final /* synthetic */ ForegroundBusDelegate a;

    private ForegroundBusDelegate$b(ForegroundBusDelegate foregroundBusDelegate) {
        this.a = foregroundBusDelegate;
    }

    @Override // com.huawei.hms.adapter.AvailableAdapter$AvailableCallBack
    public void onComplete(int i) {
        if (i == 0) {
            ForegroundBusDelegate.a(this.a);
        } else {
            HMSLog.i("ForegroundBusDelegate", "version check failed");
            ForegroundBusDelegate.a(this.a, 0, "apk version is invalid");
        }
    }

    public /* synthetic */ ForegroundBusDelegate$b(ForegroundBusDelegate foregroundBusDelegate, ForegroundBusDelegate$a foregroundBusDelegate$a) {
        this(foregroundBusDelegate);
    }
}
