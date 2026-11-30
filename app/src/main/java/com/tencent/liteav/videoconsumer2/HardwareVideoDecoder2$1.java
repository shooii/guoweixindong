package com.tencent.liteav.videoconsumer2;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$Callback;
import android.media.MediaCodec$CodecException;
import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareVideoDecoder2$1 extends MediaCodec$Callback {
    final /* synthetic */ HardwareVideoDecoder2 a;

    public HardwareVideoDecoder2$1(HardwareVideoDecoder2 hardwareVideoDecoder2) {
        this.a = hardwareVideoDecoder2;
    }

    @Override // android.media.MediaCodec$Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec$CodecException mediaCodec$CodecException) {
        HardwareVideoDecoder2.access$200(this.a, mediaCodec, mediaCodec$CodecException);
    }

    @Override // android.media.MediaCodec$Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        HardwareVideoDecoder2.access$000(this.a, mediaCodec, i);
    }

    @Override // android.media.MediaCodec$Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        HardwareVideoDecoder2.access$100(this.a, mediaCodec, i, mediaCodec$BufferInfo);
    }

    @Override // android.media.MediaCodec$Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        HardwareVideoDecoder2.access$300(this.a, mediaCodec, mediaFormat);
    }
}
