package com.huawei.hms.utils;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AnalyticsSwitchHolder$b implements Runnable {
    final /* synthetic */ Context a;

    public AnalyticsSwitchHolder$b(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        HMSLog.i("AnalyticsSwitchHolder", "enter setAnalyticsStateAndTimestamp");
        AnalyticsSwitchHolder.a(this.a);
        HMSLog.i("AnalyticsSwitchHolder", "quit setAnalyticsStateAndTimestamp");
    }
}
