package com.huawei.hms.push;

import android.content.Context;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HmsMessageService$a implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ HmsMessageService c;

    public HmsMessageService$a(HmsMessageService hmsMessageService, String str, String str2) {
        this.c = hmsMessageService;
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context applicationContext = this.c.getApplicationContext();
        if (this.b.equals(BaseUtils.getLocalToken(applicationContext, this.a))) {
            return;
        }
        HMSLog.i("HmsMessageService", "receive a new token, refresh the local token");
        BaseUtils.saveToken(applicationContext, this.a, this.b);
    }
}
