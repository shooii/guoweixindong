package com.huawei.hms.adapter;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter$BaseRequestResultCallback$1 implements AvailableAdapter$AvailableCallBack {
    final /* synthetic */ BaseAdapter$BaseCallBack a;
    final /* synthetic */ BaseAdapter$BaseRequestResultCallback b;

    public BaseAdapter$BaseRequestResultCallback$1(BaseAdapter$BaseRequestResultCallback baseAdapter$BaseRequestResultCallback, BaseAdapter$BaseCallBack baseAdapter$BaseCallBack) {
        this.b = baseAdapter$BaseRequestResultCallback;
        this.a = baseAdapter$BaseCallBack;
    }

    @Override // com.huawei.hms.adapter.AvailableAdapter$AvailableCallBack
    public void onComplete(int i) {
        HMSLog.i("BaseAdapter", "complete handleSolutionForHMS, result: " + i);
        BaseAdapter$BaseRequestResultCallback baseAdapter$BaseRequestResultCallback = this.b;
        if (i == 0) {
            BaseAdapter.a(baseAdapter$BaseRequestResultCallback.b, this.a);
            return;
        }
        BaseAdapter baseAdapter = baseAdapter$BaseRequestResultCallback.b;
        this.a.onError(BaseAdapter.a(baseAdapter, i, BaseAdapter.b(baseAdapter, i)).toJson());
    }
}
