package cn.jpush.android.ups;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class UPSPushHelper$a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        TokenResult tokenResult;
        try {
            if (intent.getAction().equals(context.getPackageName() + UPSPushHelper.ACTION_UPS)) {
                int intExtra = intent.getIntExtra(UPSPushHelper.KEY_RID, 0);
                int intExtra2 = intent.getIntExtra(UPSPushHelper.KEY_CODE, -1);
                String stringExtra = intent.getStringExtra(UPSPushHelper.KEY_TTOKEN);
                String stringExtra2 = intent.getStringExtra(UPSPushHelper.KEY_ACTION);
                Logger.dd("UPSPushHelper", "intenalAction:" + stringExtra2 + ",rid:" + intExtra + ",code:" + intExtra2 + ",token:" + stringExtra);
                if (intExtra > 0) {
                    ICallbackResult iCallbackResultRemoveMapping = UPSPushHelper.removeMapping(intExtra);
                    if (iCallbackResultRemoveMapping != null) {
                        iCallbackResultRemoveMapping.onResult(new TokenResult(stringExtra, intExtra2, stringExtra2));
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(stringExtra2)) {
                    return;
                }
                if (stringExtra2.equals("ups.register") || stringExtra2.equals("ups.unregister")) {
                    Iterator it = UPSPushHelper.access$000().values().iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        ICallbackResult iCallbackResultAccess$100 = UPSPushHelper.access$100(next);
                        if (iCallbackResultAccess$100 != null) {
                            if ((next instanceof UPSRegisterCallBack) && stringExtra2.equals("ups.register")) {
                                it.remove();
                                tokenResult = new TokenResult(stringExtra, intExtra2, stringExtra2);
                            } else if ((next instanceof UPSUnRegisterCallBack) && stringExtra2.equals("ups.unregister")) {
                                it.remove();
                                tokenResult = new TokenResult(stringExtra, intExtra2, stringExtra2);
                            }
                            iCallbackResultAccess$100.onResult(tokenResult);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
