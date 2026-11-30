package com.umeng.ccg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.umeng.analytics.pro.ad;
import com.umeng.analytics.pro.ag;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$f extends BroadcastReceiver {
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
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (action.equals("android.intent.action.SCREEN_ON")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_ON");
                if (b(d.c())) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_on event.");
                    c.a(UMGlobalContext.getAppContext(), 301, d.a(), null, a(d.c()) * 1000);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_on event.");
                }
            }
            if (action.equals("android.intent.action.SCREEN_OFF")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_OFF");
                if (b(d.d())) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_off event.");
                    c.a(UMGlobalContext.getAppContext(), c.q, d.a(), null, a(d.d()) * 1000);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_off event.");
                }
            }
            if (action.equals("android.intent.action.USER_PRESENT")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_USER_PRESENT");
                if (!b(d.e())) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "don't report screen_unlock event.");
                    return;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "report screen_unlock event.");
                c.a(UMGlobalContext.getAppContext(), c.r, d.a(), null, a(d.e()) * 1000);
            }
        } catch (Throwable unused) {
        }
    }
}
