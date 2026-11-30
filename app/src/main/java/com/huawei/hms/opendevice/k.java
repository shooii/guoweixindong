package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k {
    private ServiceConnection a;
    private Messenger b = null;

    public static /* synthetic */ ServiceConnection b(k kVar) {
        return kVar.a;
    }

    public boolean a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.a = new k$a(this, bundle, applicationContext);
        HMSLog.i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.a, 1);
    }

    public static /* synthetic */ Messenger a(k kVar, Messenger messenger) {
        kVar.b = messenger;
        return messenger;
    }

    public static /* synthetic */ Messenger a(k kVar) {
        return kVar.b;
    }
}
