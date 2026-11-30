package com.huawei.hms.support.hianalytics;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HiAnalyticsUtils$b implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ HiAnalyticsUtils d;

    public HiAnalyticsUtils$b(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, String str2) {
        this.d = hiAnalyticsUtils;
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        HiAnalyticsUtils.getInstance().onEvent2(this.a, this.b, this.c);
    }
}
