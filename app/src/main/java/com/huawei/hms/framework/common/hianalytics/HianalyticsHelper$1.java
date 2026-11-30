package com.huawei.hms.framework.common.hianalytics;

import com.huawei.hms.framework.common.StringUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HianalyticsHelper$1 implements Runnable {
    final /* synthetic */ HianalyticsHelper this$0;
    final /* synthetic */ Throwable val$e;
    final /* synthetic */ String val$eventId;
    final /* synthetic */ String val$threadName;

    public HianalyticsHelper$1(HianalyticsHelper hianalyticsHelper, String str, Throwable th, String str2) {
        this.this$0 = hianalyticsHelper;
        this.val$threadName = str;
        this.val$e = th;
        this.val$eventId = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        CrashHianalyticsData crashHianalyticsData = new CrashHianalyticsData();
        crashHianalyticsData.put("sdk_version", "8.0.1.304");
        crashHianalyticsData.put(CrashHianalyticsData.CRASH_TYPE, "exception");
        crashHianalyticsData.put(CrashHianalyticsData.THREAD_NAME, this.val$threadName);
        crashHianalyticsData.put(CrashHianalyticsData.EXCEPTION_NAME, this.val$e.getClass().getName());
        crashHianalyticsData.put(CrashHianalyticsData.MESSAGE, StringUtils.anonymizeMessage(this.val$e.getMessage()));
        crashHianalyticsData.put(CrashHianalyticsData.STACK_TRACE, StringUtils.getTraceInfo(this.val$e));
        HianalyticsHelper.getInstance().onEvent(crashHianalyticsData.get(), this.val$eventId);
    }
}
