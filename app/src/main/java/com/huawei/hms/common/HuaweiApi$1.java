package com.huawei.hms.common;

import com.huawei.hmf.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$1 implements Runnable {
    final /* synthetic */ HuaweiApi a;
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ HuaweiApi c;

    public HuaweiApi$1(HuaweiApi huaweiApi, HuaweiApi huaweiApi2, TaskCompletionSource taskCompletionSource) {
        this.c = huaweiApi;
        this.a = huaweiApi2;
        this.b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApi.a(this.c, this.a, this.b);
    }
}
