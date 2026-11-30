package com.huawei.hms.support.api.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode$MapKey;
import com.huawei.hms.push.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.r;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.log.HMSLog;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.g;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PushReceiver$b implements Runnable {
    private Context a;
    private Intent b;

    private PushReceiver$b(Context context, Intent intent) {
        this.a = context;
        this.b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        intent.setPackage(this.b.getPackage());
        try {
            JSONObject jSONObjectA = PushReceiver.a(this.b);
            String string = JsonUtil.getString(jSONObjectA, "moduleName", "");
            int i = JsonUtil.getInt(jSONObjectA, "msgType", 0);
            int internalCode = JsonUtil.getInt(jSONObjectA, cl.i, 0);
            if (ErrorEnum.SUCCESS.getInternalCode() != internalCode) {
                internalCode = ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode();
            }
            Bundle bundle = new Bundle();
            if ("Push".equals(string) && i == 1) {
                bundle.putString(RemoteMessageConst.MSGTYPE, "delivery");
                bundle.putString("message_id", JsonUtil.getString(jSONObjectA, RemoteMessageConst.MSGID, ""));
                bundle.putInt(g.U, internalCode);
                bundle.putString(CommonCode$MapKey.TRANSACTION_ID, JsonUtil.getString(jSONObjectA, "transactionId", ""));
            } else {
                if (this.b.getExtras() != null) {
                    bundle.putAll(this.b.getExtras());
                }
                bundle.putString(RemoteMessageConst.MSGTYPE, "received_message");
                bundle.putString("message_id", this.b.getStringExtra("msgIdStr"));
                bundle.putByteArray(RemoteMessageConst.MSGBODY, this.b.getByteArrayExtra("msg_data"));
                bundle.putString(RemoteMessageConst.DEVICE_TOKEN, a.a(this.b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN)));
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, 1);
                bundle.putString("message_proxy_type", this.b.getStringExtra("message_proxy_type"));
            }
            if (new r().a(this.a, bundle, intent)) {
                HMSLog.i("PushReceiver", "receive " + this.b.getAction() + " and start service success");
                return;
            }
            HMSLog.e("PushReceiver", "receive " + this.b.getAction() + " and start service failed");
        } catch (RuntimeException unused) {
            HMSLog.e("PushReceiver", "handle push message occur exception.");
        }
    }

    public /* synthetic */ PushReceiver$b(Context context, Intent intent, PushReceiver$a pushReceiver$a) {
        this(context, intent);
    }
}
