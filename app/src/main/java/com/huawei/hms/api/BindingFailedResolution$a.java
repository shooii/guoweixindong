package com.huawei.hms.api;

import android.os.Handler$Callback;
import android.os.Message;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BindingFailedResolution$a implements Handler$Callback {
    final /* synthetic */ BindingFailedResolution a;

    public BindingFailedResolution$a(BindingFailedResolution bindingFailedResolution) {
        this.a = bindingFailedResolution;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 3) {
            return false;
        }
        HMSLog.i("BindingFailedResolution", "selfDestroyHandle：MSG_SELF_DESTROY_TIMEOUT");
        BindingFailedResolution.access$000(this.a);
        BindingFailedResolution.access$100(this.a, 8);
        return true;
    }
}
