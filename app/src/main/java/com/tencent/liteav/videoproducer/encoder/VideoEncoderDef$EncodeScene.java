package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum VideoEncoderDef$EncodeScene {
    kCameraRealTime(0),
    kScreenRealTime(1);

    int mValue;

    VideoEncoderDef$EncodeScene(int i) {
        this.mValue = i;
    }

    public static VideoEncoderDef$EncodeScene a(int i) {
        for (VideoEncoderDef$EncodeScene videoEncoderDef$EncodeScene : values()) {
            if (videoEncoderDef$EncodeScene.mValue == i) {
                return videoEncoderDef$EncodeScene;
            }
        }
        return kCameraRealTime;
    }
}
