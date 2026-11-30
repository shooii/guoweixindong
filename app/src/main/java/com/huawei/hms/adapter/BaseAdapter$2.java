package com.huawei.hms.adapter;

import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.adapter.sysobs.SystemObserver;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseAdapter$2 implements SystemObserver {
    final /* synthetic */ BaseAdapter a;

    public BaseAdapter$2(BaseAdapter baseAdapter) {
        this.a = baseAdapter;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onNoticeResult(int i) {
        return false;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onSolutionResult(Intent intent, String str) {
        if (TextUtils.isEmpty(str)) {
            HMSLog.e("BaseAdapter", "onSolutionResult but id is null");
            BaseAdapter$BaseCallBack baseAdapter$BaseCallBackA = BaseAdapter.a(this.a);
            if (baseAdapter$BaseCallBackA == null) {
                HMSLog.e("BaseAdapter", "onSolutionResult baseCallBack null");
                return true;
            }
            baseAdapter$BaseCallBackA.onError(BaseAdapter.a(this.a, -6));
            return true;
        }
        if (!str.equals(BaseAdapter.c(this.a))) {
            return false;
        }
        HMSLog.i("BaseAdapter", "onSolutionResult + id is :".concat(str));
        BaseAdapter$BaseCallBack baseAdapter$BaseCallBackA2 = BaseAdapter.a(this.a);
        if (baseAdapter$BaseCallBackA2 == null) {
            HMSLog.e("BaseAdapter", "onResult baseCallBack null");
            return true;
        }
        if (intent == null) {
            HMSLog.e("BaseAdapter", "onSolutionResult but data is null");
            String strA = BaseAdapter.a(this.a, -7);
            BaseAdapter baseAdapter = this.a;
            BaseAdapter.a(baseAdapter, BaseAdapter.e(baseAdapter), BaseAdapter.d(this.a), 0L);
            baseAdapter$BaseCallBackA2.onError(strA);
            return true;
        }
        if (BaseAdapter.a(this.a, intent, baseAdapter$BaseCallBackA2) || BaseAdapter.b(this.a, intent, baseAdapter$BaseCallBackA2)) {
            return true;
        }
        HMSLog.e("BaseAdapter", "onComplete for on activity result");
        BaseAdapter.c(this.a, intent, baseAdapter$BaseCallBackA2);
        return true;
    }

    @Override // com.huawei.hms.adapter.sysobs.SystemObserver
    public boolean onUpdateResult(int i) {
        return false;
    }
}
