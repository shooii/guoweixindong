package com.umeng.commonsdk.statistics.common;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReportPolicy$ReportWifiOnly extends ReportPolicy$ReportStrategy {
    private Context mContext;

    public ReportPolicy$ReportWifiOnly(Context context) {
        this.mContext = context;
    }

    @Override // com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy
    public boolean shouldSendMessage(boolean z) {
        return DeviceConfig.isWiFiAvailable(this.mContext);
    }
}
