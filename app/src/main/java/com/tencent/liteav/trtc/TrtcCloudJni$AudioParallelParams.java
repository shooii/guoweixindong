package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCAudioParallelParams;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$AudioParallelParams {
    private TRTCCloudDef$TRTCAudioParallelParams a;

    public TrtcCloudJni$AudioParallelParams(TRTCCloudDef$TRTCAudioParallelParams tRTCCloudDef$TRTCAudioParallelParams) {
        this.a = tRTCCloudDef$TRTCAudioParallelParams;
    }

    public String[] getIncludeUsers() {
        ArrayList<String> arrayList = this.a.includeUsers;
        return arrayList != null ? (String[]) arrayList.toArray(new String[arrayList.size()]) : new String[0];
    }

    public int getMaxCount() {
        return this.a.maxCount;
    }
}
