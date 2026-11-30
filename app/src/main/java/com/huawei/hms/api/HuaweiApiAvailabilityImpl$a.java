package com.huawei.hms.api;

import android.app.Activity;
import android.content.Intent;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.common.api.AvailabilityException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiAvailabilityImpl$a implements BusResponseCallback {
    final /* synthetic */ TaskCompletionSource[] a;
    final /* synthetic */ HuaweiApiAvailabilityImpl b;

    public HuaweiApiAvailabilityImpl$a(HuaweiApiAvailabilityImpl huaweiApiAvailabilityImpl, TaskCompletionSource[] taskCompletionSourceArr) {
        this.b = huaweiApiAvailabilityImpl;
        this.a = taskCompletionSourceArr;
    }

    @Override // com.huawei.hms.activity.internal.BusResponseCallback
    public BusResponseResult innerError(Activity activity, int i, String str) {
        HMSLog.e("HuaweiApiAvailabilityImpl", "Test foreground bus error: resultCode " + i + ", errMessage" + str);
        this.a[0].setException(new AvailabilityException());
        return null;
    }

    @Override // com.huawei.hms.activity.internal.BusResponseCallback
    public BusResponseResult succeedReturn(Activity activity, int i, Intent intent) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Test foreground bus success: resultCode " + i + ", data" + intent);
        return null;
    }
}
