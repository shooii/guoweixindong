package com.huawei.hms.stats;

import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$a implements Runnable {
    final /* synthetic */ a a;

    public a$a(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        HMSLog.i("AnalyticsCacheManager", "Timeout execCacheBi.");
        boolean initFlag = HiAnalyticsUtils.getInstance().getInitFlag();
        a aVar = this.a;
        if (initFlag) {
            aVar.b();
        } else {
            aVar.a();
        }
    }
}
