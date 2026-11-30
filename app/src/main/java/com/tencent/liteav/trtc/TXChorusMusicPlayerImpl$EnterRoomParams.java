package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXChorusMusicPlayerImpl$EnterRoomParams {
    private final TRTCCloudDef$TRTCParams a;

    public TXChorusMusicPlayerImpl$EnterRoomParams(TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams) {
        this.a = tRTCCloudDef$TRTCParams;
    }

    public String getBusinessInfo() {
        return this.a.businessInfo;
    }

    public String getPrivateMapKey() {
        return this.a.privateMapKey;
    }

    public int getRole() {
        return this.a.role;
    }

    public int getRoomId() {
        return this.a.roomId;
    }

    public int getSdkAppId() {
        return this.a.sdkAppId;
    }

    public String getStrRoomId() {
        return this.a.strRoomId;
    }

    public String getStreamId() {
        return this.a.streamId;
    }

    public String getUserDefineRecordId() {
        return this.a.userDefineRecordId;
    }

    public String getUserId() {
        return this.a.userId;
    }

    public String getUserSig() {
        return this.a.userSig;
    }
}
