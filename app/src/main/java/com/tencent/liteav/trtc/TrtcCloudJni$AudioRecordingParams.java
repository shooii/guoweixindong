package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCAudioRecordingParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$AudioRecordingParams {
    private final TRTCCloudDef$TRTCAudioRecordingParams a;

    public TrtcCloudJni$AudioRecordingParams(TRTCCloudDef$TRTCAudioRecordingParams tRTCCloudDef$TRTCAudioRecordingParams) {
        this.a = tRTCCloudDef$TRTCAudioRecordingParams;
    }

    public int getContent() {
        return this.a.recordingContent;
    }

    public String getFilePath() {
        return this.a.filePath;
    }

    public int getMaxDurationPerFile() {
        return this.a.maxDurationPerFile;
    }
}
