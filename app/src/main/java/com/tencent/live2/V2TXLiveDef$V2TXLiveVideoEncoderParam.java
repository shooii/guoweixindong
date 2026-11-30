package com.tencent.live2;

import com.tencent.live2.impl.V2TXLiveUtils;
import com.tencent.live2.impl.V2TXLiveUtils$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class V2TXLiveDef$V2TXLiveVideoEncoderParam {
    public int minVideoBitrate;
    public int videoBitrate;
    public V2TXLiveDef$V2TXLiveVideoResolution videoResolution;
    public V2TXLiveDef$V2TXLiveVideoResolutionMode videoResolutionMode = V2TXLiveDef$V2TXLiveVideoResolutionMode.V2TXLiveVideoResolutionModePortrait;
    public int videoFps = 15;

    public V2TXLiveDef$V2TXLiveVideoEncoderParam(V2TXLiveDef$V2TXLiveVideoResolution v2TXLiveDef$V2TXLiveVideoResolution) {
        this.videoResolution = v2TXLiveDef$V2TXLiveVideoResolution;
        V2TXLiveUtils$a bitrateByResolution = V2TXLiveUtils.getBitrateByResolution(v2TXLiveDef$V2TXLiveVideoResolution);
        this.videoBitrate = bitrateByResolution.b;
        this.minVideoBitrate = bitrateByResolution.a;
    }

    public final String toString() {
        return "V2TXLiveVideoEncoderParam{videoResolution=" + this.videoResolution + ", videoResolutionMode=" + this.videoResolutionMode + ", videoFps=" + this.videoFps + ", videoBitrate=" + this.videoBitrate + ", minVideoBitrate=" + this.minVideoBitrate + '}';
    }
}
