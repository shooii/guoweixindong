package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import com.huawei.hms.adapter.BinderAdapter$BinderCallBack;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.api.FailedBinderCallBack;
import com.huawei.hms.common.HuaweiApi$RequestHandler;
import com.huawei.hms.core.aidl.IAIDLInvoke;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.sql.Timestamp;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseHmsClient$1 implements BinderAdapter$BinderCallBack {
    final /* synthetic */ BaseHmsClient a;

    public BaseHmsClient$1(BaseHmsClient baseHmsClient) {
        this.a = baseHmsClient;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onBinderFailed(int i, Intent intent) {
        if (intent == null) {
            HMSLog.i("BaseHmsClient", "onBinderFailed: intent is null!");
            BaseHmsClient.a(this.a, new ConnectionResult(10, (PendingIntent) null));
            BaseHmsClient.a(this.a, (IAIDLInvoke) null);
            return;
        }
        Activity activeActivity = Util.getActiveActivity(this.a.getClientSettings().getCpActivity(), this.a.getContext());
        if (activeActivity == null) {
            HMSLog.i("BaseHmsClient", "onBinderFailed: return pendingIntent to kit and cp");
            BaseHmsClient.a(this.a, new ConnectionResult(10, PendingIntent.getActivity(BaseHmsClient.a(this.a), 11, intent, 67108864)));
            BaseHmsClient.a(this.a, (IAIDLInvoke) null);
            return;
        }
        HMSLog.i("BaseHmsClient", "onBinderFailed: SDK try to resolve and reConnect!");
        long time = new Timestamp(System.currentTimeMillis()).getTime();
        FailedBinderCallBack.getInstance().setCallBack(Long.valueOf(time), new BaseHmsClient$1$1(this));
        intent.putExtra(FailedBinderCallBack.CALLER_ID, time);
        activeActivity.startActivity(intent);
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onNullBinding(ComponentName componentName) {
        this.a.b(1);
        BaseHmsClient.a(this.a, 10);
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("BaseHmsClient", "Enter onServiceConnected.");
        this.a.connectedInternal(iBinder);
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("BaseHmsClient", "Enter onServiceDisconnected.");
        this.a.b(1);
        RequestManager.getHandler().sendEmptyMessage(RequestManager.NOTIFY_CONNECT_SUSPENDED);
        if (BaseHmsClient.b(this.a) == null || (BaseHmsClient.b(this.a) instanceof HuaweiApi$RequestHandler)) {
            return;
        }
        BaseHmsClient.b(this.a).onConnectionSuspended(1);
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onTimedDisconnected() {
        this.a.b(6);
        if (BaseHmsClient.b(this.a) == null || (BaseHmsClient.b(this.a) instanceof HuaweiApi$RequestHandler)) {
            return;
        }
        BaseHmsClient.b(this.a).onConnectionSuspended(1);
    }

    @Override // com.huawei.hms.adapter.BinderAdapter$BinderCallBack
    public void onBinderFailed(int i) {
        onBinderFailed(i, null);
    }
}
