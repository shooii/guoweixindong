package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCWatermark;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$Watermark {
    private TRTCCloudDef$TRTCWatermark a;

    public TrtcCloudJni$Watermark(TRTCCloudDef$TRTCWatermark tRTCCloudDef$TRTCWatermark) {
        this.a = tRTCCloudDef$TRTCWatermark;
    }

    public int getHeight() {
        return this.a.height;
    }

    public String getWatermarkUrl() {
        String str = this.a.watermarkUrl;
        return str != null ? str : "";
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
