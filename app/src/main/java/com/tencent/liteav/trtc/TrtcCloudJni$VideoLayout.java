package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCVideoLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$VideoLayout {
    private TRTCCloudDef$TRTCVideoLayout a;

    public TrtcCloudJni$VideoLayout(TRTCCloudDef$TRTCVideoLayout tRTCCloudDef$TRTCVideoLayout) {
        this.a = tRTCCloudDef$TRTCVideoLayout;
    }

    public int getBackgroundColor() {
        return this.a.backgroundColor;
    }

    public int getCornerRadius() {
        return this.a.cornerRadius;
    }

    public int getFillMode() {
        return this.a.fillMode;
    }

    public int getHeight() {
        return this.a.height;
    }

    public String getPlaceHolderImage() {
        String str = this.a.placeHolderImage;
        return str != null ? str : "";
    }

    public TrtcCloudJni$TRTCUser getTRTCUser() {
        return new TrtcCloudJni$TRTCUser(this.a.fixedVideoUser);
    }

    public int getVideoStreamType() {
        return this.a.fixedVideoStreamType;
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
}
