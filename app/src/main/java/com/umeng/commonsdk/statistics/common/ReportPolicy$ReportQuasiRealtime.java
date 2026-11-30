package com.umeng.commonsdk.statistics.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReportPolicy$ReportQuasiRealtime extends ReportPolicy$ReportStrategy {
    private static long DEFAULT_REPORT_INTERVAL = 15000;
    private static long MAX_REPORT_INTERVAL = 90000;
    private static long MIN_REPORT_INTERVAL = 3000;
    private long mReportInterval;

    public long getReportInterval() {
        return this.mReportInterval;
    }

    public void setReportInterval(long j) {
        if (j < MIN_REPORT_INTERVAL || j > MAX_REPORT_INTERVAL) {
            this.mReportInterval = DEFAULT_REPORT_INTERVAL;
        } else {
            this.mReportInterval = j;
        }
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean shouldSendMessage(boolean z) {
        return true;
    }
}
