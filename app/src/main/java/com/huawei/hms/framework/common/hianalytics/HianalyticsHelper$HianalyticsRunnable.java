package com.huawei.hms.framework.common.hianalytics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HianalyticsHelper$HianalyticsRunnable implements Runnable {
    private final HianalyticsBaseData data;
    private final String event;

    public HianalyticsHelper$HianalyticsRunnable(HianalyticsBaseData hianalyticsBaseData, String str) {
        this.data = hianalyticsBaseData;
        this.event = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        HianalyticsHelper.getInstance().onEvent(this.data.get(), this.event);
    }
}
