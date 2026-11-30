package com.tencent.trtc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCParams {
    public String businessInfo;
    public String privateMapKey;
    public int role;
    public int roomId;
    public int sdkAppId;
    public String strRoomId;
    public String streamId;
    public String userDefineRecordId;
    public String userId;
    public String userSig;

    public TRTCCloudDef$TRTCParams(TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams) {
        this.sdkAppId = 0;
        this.userId = "";
        this.userSig = "";
        this.roomId = 0;
        this.strRoomId = "";
        this.role = 20;
        this.streamId = "";
        this.userDefineRecordId = "";
        this.privateMapKey = "";
        this.businessInfo = "";
        this.sdkAppId = tRTCCloudDef$TRTCParams.sdkAppId;
        this.userId = tRTCCloudDef$TRTCParams.userId;
        this.userSig = tRTCCloudDef$TRTCParams.userSig;
        this.roomId = tRTCCloudDef$TRTCParams.roomId;
        this.strRoomId = tRTCCloudDef$TRTCParams.strRoomId;
        this.role = tRTCCloudDef$TRTCParams.role;
        this.streamId = tRTCCloudDef$TRTCParams.streamId;
        this.userDefineRecordId = tRTCCloudDef$TRTCParams.userDefineRecordId;
        this.privateMapKey = tRTCCloudDef$TRTCParams.privateMapKey;
        this.businessInfo = tRTCCloudDef$TRTCParams.businessInfo;
    }

    public TRTCCloudDef$TRTCParams(int i, String str, String str2, int i2, String str3, String str4) {
        this.role = 20;
        this.streamId = "";
        this.userDefineRecordId = "";
        this.sdkAppId = i;
        this.userId = str;
        this.userSig = str2;
        this.roomId = i2;
        this.strRoomId = "";
        this.privateMapKey = str3;
        this.businessInfo = str4;
    }

    public TRTCCloudDef$TRTCParams(int i, String str, String str2, String str3, String str4, String str5) {
        this.roomId = 0;
        this.role = 20;
        this.streamId = "";
        this.userDefineRecordId = "";
        this.sdkAppId = i;
        this.userId = str;
        this.userSig = str2;
        this.strRoomId = str3;
        this.privateMapKey = str4;
        this.businessInfo = str5;
    }

    public TRTCCloudDef$TRTCParams() {
        this.sdkAppId = 0;
        this.userId = "";
        this.userSig = "";
        this.roomId = 0;
        this.strRoomId = "";
        this.role = 20;
        this.streamId = "";
        this.userDefineRecordId = "";
        this.privateMapKey = "";
        this.businessInfo = "";
    }
}
