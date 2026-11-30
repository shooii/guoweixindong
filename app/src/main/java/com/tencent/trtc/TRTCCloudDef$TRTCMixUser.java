package com.tencent.trtc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCMixUser {
    public int cornerRadius;
    public int height;
    public String image;
    public int inputType;
    public boolean pureAudio;
    public int renderMode;
    public String roomId;
    public int soundLevel;
    public int streamType;
    public String userId;
    public int width;
    public int x;
    public int y;
    public int zOrder;

    public TRTCCloudDef$TRTCMixUser(TRTCCloudDef$TRTCMixUser tRTCCloudDef$TRTCMixUser) {
        this.userId = tRTCCloudDef$TRTCMixUser.userId;
        this.roomId = tRTCCloudDef$TRTCMixUser.roomId;
        this.x = tRTCCloudDef$TRTCMixUser.x;
        this.y = tRTCCloudDef$TRTCMixUser.y;
        this.width = tRTCCloudDef$TRTCMixUser.width;
        this.height = tRTCCloudDef$TRTCMixUser.height;
        this.zOrder = tRTCCloudDef$TRTCMixUser.zOrder;
        this.streamType = tRTCCloudDef$TRTCMixUser.streamType;
        this.pureAudio = tRTCCloudDef$TRTCMixUser.pureAudio;
        this.inputType = tRTCCloudDef$TRTCMixUser.inputType;
        this.renderMode = tRTCCloudDef$TRTCMixUser.renderMode;
        this.cornerRadius = tRTCCloudDef$TRTCMixUser.cornerRadius;
        this.soundLevel = tRTCCloudDef$TRTCMixUser.soundLevel;
        this.image = tRTCCloudDef$TRTCMixUser.image;
    }

    public String toString() {
        return "userId=" + this.userId + ", roomId=" + this.roomId + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ", zOrder=" + this.zOrder + ", streamType=" + this.streamType + ", pureAudio=" + this.pureAudio + ", inputType=" + this.inputType + ", renderMode=" + this.renderMode + ", cornerRadius=" + this.cornerRadius + ", soundLevel=" + this.soundLevel + ", image=" + this.image;
    }

    public TRTCCloudDef$TRTCMixUser(String str, int i, int i2, int i3, int i4, int i5) {
        this.userId = str;
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
        this.zOrder = i5;
        this.streamType = 0;
        this.inputType = 0;
        this.renderMode = 0;
        this.cornerRadius = 0;
        this.soundLevel = 100;
        this.image = null;
    }

    public TRTCCloudDef$TRTCMixUser() {
        this.userId = "";
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
        this.zOrder = 0;
        this.streamType = 0;
        this.inputType = 0;
        this.renderMode = 0;
        this.cornerRadius = 0;
        this.soundLevel = 100;
        this.image = null;
    }
}
