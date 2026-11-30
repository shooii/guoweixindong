package com.iflytek.sparkchain.core;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class QAParam$Payload {

    @SerializedName(CrashHianalyticsData.MESSAGE)
    private QAParam$Message message;

    public QAParam$Message getMessage() {
        return this.message;
    }

    public void setMessage(QAParam$Message qAParam$Message) {
        this.message = qAParam$Message;
    }
}
