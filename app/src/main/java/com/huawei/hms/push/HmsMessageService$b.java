package com.huawei.hms.push;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HmsMessageService$b implements f$a {
    final /* synthetic */ HmsMessageService a;

    private HmsMessageService$b(HmsMessageService hmsMessageService) {
        this.a = hmsMessageService;
    }

    @Override // com.huawei.hms.push.f$a
    public void a(Message message) {
        if (message == null) {
            HMSLog.e("HmsMessageService", "receive message is null");
            return;
        }
        HMSLog.i("HmsMessageService", "handle message start...");
        Bundle data = Message.obtain(message).getData();
        if (data != null) {
            Intent intent = new Intent();
            intent.putExtras(data);
            intent.putExtra(RemoteMessageConst.INPUT_TYPE, data.getInt(RemoteMessageConst.INPUT_TYPE, -1));
            this.a.handleIntentMessage(intent);
        }
    }

    public /* synthetic */ HmsMessageService$b(HmsMessageService hmsMessageService, HmsMessageService$a hmsMessageService$a) {
        this(hmsMessageService);
    }
}
