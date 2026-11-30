package com.tencent.trtc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCLocalRecordingParams {
    public String filePath = "";
    public int recordType = 2;
    public int interval = -1;
    public int maxDurationPerFile = 0;

    public String toString() {
        return "filePath=" + this.filePath + ", recordType=" + this.recordType + ", interval=" + this.interval + ", maxDurationPerFile=" + this.maxDurationPerFile;
    }
}
