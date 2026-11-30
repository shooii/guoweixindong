package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCLocalRecordingParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$LocalRecordingParams {
    private final TRTCCloudDef$TRTCLocalRecordingParams a;

    public TrtcCloudJni$LocalRecordingParams(TRTCCloudDef$TRTCLocalRecordingParams tRTCCloudDef$TRTCLocalRecordingParams) {
        this.a = tRTCCloudDef$TRTCLocalRecordingParams;
    }

    public String getFilePath() {
        return this.a.filePath;
    }

    public int getInterval() {
        return this.a.interval;
    }

    public int getMaxDurationPerFile() {
        return this.a.maxDurationPerFile;
    }

    public int getRecordType() {
        return this.a.recordType;
    }
}
