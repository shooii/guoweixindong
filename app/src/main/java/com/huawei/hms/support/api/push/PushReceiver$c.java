package com.huawei.hms.support.api.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode$MapKey;
import com.huawei.hms.push.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.r;
import com.huawei.hms.support.log.HMSLog;
import com.umeng.analytics.pro.g;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PushReceiver$c implements Runnable {
    private Context a;
    private Intent b;

    private PushReceiver$c(Context context, Intent intent) {
        this.a = context;
        this.b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] byteArrayExtra = this.b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN);
            if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                HMSLog.i("PushReceiver", "receive a push token: " + this.a.getPackageName());
                Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                intent.setPackage(this.b.getPackage());
                Bundle bundle = new Bundle();
                bundle.putString(RemoteMessageConst.MSGTYPE, "new_token");
                bundle.putString(RemoteMessageConst.DEVICE_TOKEN, a.a(byteArrayExtra));
                bundle.putString(CommonCode$MapKey.TRANSACTION_ID, this.b.getStringExtra(CommonCode$MapKey.TRANSACTION_ID));
                bundle.putString("subjectId", this.b.getStringExtra("subjectId"));
                bundle.putInt(g.U, this.b.getIntExtra(g.U, ErrorEnum.SUCCESS.getInternalCode()));
                bundle.putString("belongId", this.b.getStringExtra("belongId"));
                if (new r().a(this.a, bundle, intent)) {
                    return;
                }
                HMSLog.e("PushReceiver", "receive " + this.b.getAction() + " and start service failed");
                return;
            }
            HMSLog.i("PushReceiver", "get a deviceToken, but it is null or empty");
        } catch (RejectedExecutionException unused) {
            HMSLog.e("PushReceiver", "execute task error");
        } catch (Exception unused2) {
            HMSLog.e("PushReceiver", "handle push token error");
        }
    }

    public /* synthetic */ PushReceiver$c(Context context, Intent intent, PushReceiver$a pushReceiver$a) {
        this(context, intent);
    }
}
