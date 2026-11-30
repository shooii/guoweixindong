package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCUser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$TRTCUser {
    private TRTCCloudDef$TRTCUser a;

    public TrtcCloudJni$TRTCUser(TRTCCloudDef$TRTCUser tRTCCloudDef$TRTCUser) {
        this.a = tRTCCloudDef$TRTCUser;
    }

    public int getIntRoomId() {
        return this.a.intRoomId;
    }

    public String getStrRoomId() {
        String str = this.a.strRoomId;
        return str != null ? str : "";
    }

    public String getUserId() {
        String str = this.a.userId;
        return str != null ? str : "";
    }
}
