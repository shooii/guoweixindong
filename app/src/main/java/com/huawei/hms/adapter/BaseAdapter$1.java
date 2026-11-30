package com.huawei.hms.adapter;

import com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter$1 implements Runnable {
    final /* synthetic */ CoreBaseResponse a;
    final /* synthetic */ BaseAdapter b;

    public BaseAdapter$1(BaseAdapter baseAdapter, CoreBaseResponse coreBaseResponse) {
        this.b = baseAdapter;
        this.a = coreBaseResponse;
    }

    @Override // java.lang.Runnable
    public void run() {
        HMSLog.i("BaseAdapter", "postResolutionTimeoutHandle handle");
        SystemManager.getSystemNotifier().unRegisterObserver(BaseAdapter.b(this.b));
        ApkResolutionFailedManager.getInstance().removeValueOnly(BaseAdapter.c(this.b));
        BaseAdapter$BaseCallBack baseAdapter$BaseCallBackA = BaseAdapter.a(this.b);
        if (baseAdapter$BaseCallBackA == null) {
            HMSLog.e("BaseAdapter", "timeoutRunnable callBack is null");
        } else {
            BaseAdapter.a(this.b, baseAdapter$BaseCallBackA, this.a);
        }
    }
}
