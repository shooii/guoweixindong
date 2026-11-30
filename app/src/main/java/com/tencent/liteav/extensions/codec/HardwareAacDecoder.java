package com.tencent.liteav.extensions.codec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.base.Log;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareAacDecoder {
    private final AacMediaCodecWrapper a = new AacMediaCodecWrapper(AacMediaCodecWrapper$a.b);

    public ByteBuffer decode(ByteBuffer byteBuffer) {
        return this.a.processFrame(byteBuffer);
    }

    public int getCacheSize() {
        return this.a.d;
    }

    public int getOutputChannelCount() {
        MediaFormat mediaFormat = this.a.c;
        if (mediaFormat == null) {
            return -1;
        }
        try {
            return mediaFormat.getInteger("channel-count");
        } catch (Exception e) {
            Log.e("HardwareAacDecoder", "getOutputChannelCount failed. ".concat(String.valueOf(e)), new Object[0]);
            return -1;
        }
    }

    public int getOutputSampleRate() {
        MediaFormat mediaFormat = this.a.c;
        if (mediaFormat == null) {
            return -1;
        }
        try {
            return mediaFormat.getInteger("sample-rate");
        } catch (Exception e) {
            Log.e("HardwareAacDecoder", "getOutputSampleRate failed. ".concat(String.valueOf(e)), new Object[0]);
            return -1;
        }
    }

    public boolean init(int i, int i2, ByteBuffer byteBuffer) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, i2);
        mediaFormatCreateAudioFormat.setString("mime", "audio/mp4a-latm");
        mediaFormatCreateAudioFormat.setByteBuffer("csd-0", byteBuffer);
        return this.a.a(mediaFormatCreateAudioFormat);
    }

    public void reset() {
        AacMediaCodecWrapper aacMediaCodecWrapper = this.a;
        MediaCodec mediaCodec = aacMediaCodecWrapper.b;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                aacMediaCodecWrapper.b.reset();
            } catch (Exception e) {
                Log.e(aacMediaCodecWrapper.a, "codec stop failed.".concat(String.valueOf(e)), new Object[0]);
                aacMediaCodecWrapper.a();
            }
            aacMediaCodecWrapper.d = 0;
            aacMediaCodecWrapper.c = null;
        }
    }

    public void unInit() {
        this.a.a();
    }
}
