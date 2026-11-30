package com.umeng.commonsdk.statistics.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReportPolicy$LatentPolicy extends ReportPolicy$ReportStrategy {
    private long latency;
    private long start;

    public ReportPolicy$LatentPolicy(int i) {
        this.start = 0L;
        this.latency = i;
        this.start = System.currentTimeMillis();
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean isValid() {
        return System.currentTimeMillis() - this.start < this.latency;
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean shouldSendMessage(boolean z) {
        return System.currentTimeMillis() - this.start >= this.latency;
    }
}
