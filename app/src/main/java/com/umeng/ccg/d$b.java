package com.umeng.ccg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.umeng.analytics.pro.ad;
import com.umeng.analytics.pro.af;
import com.umeng.analytics.pro.ag;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$b extends BroadcastReceiver {
    public long a(ArrayList<ad> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return 0L;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ad adVar = arrayList.get(i);
            if (adVar instanceof ag) {
                return ((ag) adVar).c();
            }
        }
        return 0L;
    }

    public boolean b(ArrayList<ad> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).b()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && action.equals("android.intent.action.SCREEN_ON") && d.f() != null && (d.f() instanceof af)) {
                if (!b(d.g())) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "don't send INVOKE_APPACT_WHEN_SCREEN_ON msg.");
                } else {
                    c.a(UMGlobalContext.getAppContext(), c.s, d.a(), null, a(d.g()) * 1000);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
