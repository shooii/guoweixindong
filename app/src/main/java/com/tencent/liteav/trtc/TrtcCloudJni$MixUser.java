package com.tencent.liteav.trtc;

import android.text.TextUtils;
import com.tencent.trtc.TRTCCloudDef$TRTCMixUser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$MixUser {
    private TRTCCloudDef$TRTCMixUser a;

    private TrtcCloudJni$MixUser(TRTCCloudDef$TRTCMixUser tRTCCloudDef$TRTCMixUser) {
        this.a = tRTCCloudDef$TRTCMixUser;
    }

    public int getCornerRadius() {
        return this.a.cornerRadius;
    }

    public int getHeight() {
        return this.a.height;
    }

    public String getImage() {
        return TextUtils.isEmpty(this.a.image) ? "" : this.a.image;
    }

    public int getInputType() {
        return this.a.inputType;
    }

    public boolean getPureAudio() {
        return this.a.pureAudio;
    }

    public int getRenderMode() {
        return this.a.renderMode;
    }

    public String getRoomId() {
        return TextUtils.isEmpty(this.a.roomId) ? "" : this.a.roomId;
    }

    public int getSoundLevel() {
        return this.a.soundLevel;
    }

    public int getStreamType() {
        return this.a.streamType;
    }

    public String getUserId() {
        return TextUtils.isEmpty(this.a.userId) ? "" : this.a.userId;
    }

    public int getWidth() {
        return this.a.width;
    }

    public int getX() {
        return this.a.x;
    }

    public int getY() {
        return this.a.y;
    }

    public int getZOrder() {
        return this.a.zOrder;
    }

    public /* synthetic */ TrtcCloudJni$MixUser(TRTCCloudDef$TRTCMixUser tRTCCloudDef$TRTCMixUser, byte b) {
        this(tRTCCloudDef$TRTCMixUser);
    }
}
