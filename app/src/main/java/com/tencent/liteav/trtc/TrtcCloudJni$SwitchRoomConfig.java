package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCSwitchRoomConfig;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$SwitchRoomConfig {
    private TRTCCloudDef$TRTCSwitchRoomConfig a;

    public TrtcCloudJni$SwitchRoomConfig(TRTCCloudDef$TRTCSwitchRoomConfig tRTCCloudDef$TRTCSwitchRoomConfig) {
        this.a = tRTCCloudDef$TRTCSwitchRoomConfig;
    }

    public String getPrivateMapKey() {
        String str = this.a.privateMapKey;
        return str != null ? str : "";
    }

    public int getRoomId() {
        return this.a.roomId;
    }

    public String getStringRoomId() {
        String str = this.a.strRoomId;
        return str != null ? str : "";
    }

    public String getUserSig() {
        String str = this.a.userSig;
        return str != null ? str : "";
    }
}
