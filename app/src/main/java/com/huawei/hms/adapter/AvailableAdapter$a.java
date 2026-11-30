package com.huawei.hms.adapter;

import android.content.Intent;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AvailableAdapter$a implements SystemObserver {
    final /* synthetic */ AvailableAdapter a;

    public AvailableAdapter$a(AvailableAdapter availableAdapter) {
        this.a = availableAdapter;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onNoticeResult(int i) {
        AvailableAdapter$AvailableCallBack availableAdapter$AvailableCallBackA = AvailableAdapter.a(this.a);
        if (availableAdapter$AvailableCallBackA == null) {
            HMSLog.e("AvailableAdapter", "onNoticeResult baseCallBack null");
            return true;
        }
        availableAdapter$AvailableCallBackA.onComplete(i);
        return true;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onSolutionResult(Intent intent, String str) {
        return false;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onUpdateResult(int i) {
        AvailableAdapter$AvailableCallBack availableAdapter$AvailableCallBackA = AvailableAdapter.a(this.a);
        if (availableAdapter$AvailableCallBackA == null) {
            HMSLog.e("AvailableAdapter", "onUpdateResult baseCallBack null");
            return true;
        }
        availableAdapter$AvailableCallBackA.onComplete(i);
        return true;
    }
}
