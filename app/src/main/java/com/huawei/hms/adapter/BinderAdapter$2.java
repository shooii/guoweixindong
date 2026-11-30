package com.huawei.hms.adapter;

import android.os.Handler$Callback;
import android.os.Message;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BinderAdapter$2 implements Handler$Callback {
    final /* synthetic */ BinderAdapter a;

    public BinderAdapter$2(BinderAdapter binderAdapter) {
        this.a = binderAdapter;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != this.a.getMsgDelayDisconnect()) {
            return false;
        }
        HMSLog.i("BinderAdapter", "The serviceConnection has been bind for 1800s, need to unbind.");
        this.a.unBind();
        BinderAdapter$BinderCallBack binderAdapter$BinderCallBackB = BinderAdapter.b(this.a);
        if (binderAdapter$BinderCallBackB == null) {
            return true;
        }
        binderAdapter$BinderCallBackB.onTimedDisconnected();
        return true;
    }
}
