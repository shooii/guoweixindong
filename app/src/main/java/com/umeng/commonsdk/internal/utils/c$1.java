package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 extends BroadcastReceiver {
    final /* synthetic */ c a;

    public c$1(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "ACTION_BATTERY_CHANGED：battery info cc.");
                int i = 0;
                int intExtra = intent.getIntExtra("level", 0);
                int intExtra2 = intent.getIntExtra("voltage", 0);
                int intExtra3 = intent.getIntExtra("temperature", 0);
                int intExtra4 = intent.getIntExtra(cl.i, 0);
                int i2 = -1;
                if (intExtra4 != 1) {
                    if (intExtra4 == 2) {
                        i2 = 1;
                    } else if (intExtra4 == 4) {
                        i2 = 0;
                    } else if (intExtra4 == 5) {
                        i2 = 2;
                    }
                }
                int intExtra5 = intent.getIntExtra("plugged", 0);
                if (intExtra5 == 1) {
                    i = 1;
                } else if (intExtra5 == 2) {
                    i = 2;
                }
                b bVar = new b();
                bVar.a = intExtra;
                bVar.b = intExtra2;
                bVar.d = i2;
                bVar.c = intExtra3;
                bVar.e = i;
                bVar.f = System.currentTimeMillis();
                UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.h, com.umeng.commonsdk.internal.b.a(c.d()).a(), bVar);
                this.a.c();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(c.d(), th);
        }
    }
}
