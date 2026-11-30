package com.huawei.hms.support.hianalytics;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HiAnalyticsUtils$c implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ Map c;
    final /* synthetic */ HiAnalyticsUtils d;

    public HiAnalyticsUtils$c(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, Map map) {
        this.d = hiAnalyticsUtils;
        this.a = context;
        this.b = str;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        HiAnalyticsUtils.getInstance().onNewEvent(this.a, this.b, this.c);
    }
}
