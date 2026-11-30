package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.c$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class VideoEncoderDef$b {
    public void onBitrateModeUpdated(VideoEncoderDef$BitrateMode videoEncoderDef$BitrateMode) {
    }

    public void onEncodedFail(c$a c_a) {
    }

    public void onOutputFormatChanged(MediaFormat mediaFormat) {
    }

    public void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z) {
    }
}
