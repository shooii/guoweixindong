package com.umeng.commonsdk.statistics.common;

import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.internal.StatTracer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReportPolicy$ReportByInterval extends ReportPolicy$ReportStrategy {
    private static long MAX_REPORT_INTERVAL = 86400000;
    private static long MIN_REPORT_INTERVAL = 90000;
    private long mReportInterval;
    private StatTracer mTracer;

    public ReportPolicy$ReportByInterval(StatTracer statTracer, long j) {
        this.mTracer = statTracer;
        setReportInterval(j);
    }

    public static boolean isValidValue(int i) {
        return ((long) i) >= MIN_REPORT_INTERVAL;
    }

    public long getReportInterval() {
        return this.mReportInterval;
    }

    public void setReportInterval(long j) {
        long j2 = MIN_REPORT_INTERVAL;
        if (j < j2 || j > MAX_REPORT_INTERVAL) {
            this.mReportInterval = j2;
        } else {
            this.mReportInterval = j;
        }
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean shouldSendMessage(boolean z) {
        return z || System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= this.mReportInterval;
    }
}
