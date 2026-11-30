package com.tencent.liteav.extensions.codec;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AacMediaCodecWrapper {
    final String a;
    MediaCodec b;
    MediaFormat c;
    int d = 0;
    private final int e;
    private final MediaCodec$BufferInfo f;

    public AacMediaCodecWrapper(int i) {
        this.e = i;
        this.a = i == AacMediaCodecWrapper$a.a ? "HardwareAacEncoder" : "HardwareAacDecoder";
        this.f = new MediaCodec$BufferInfo();
    }

    private ByteBuffer b() {
        try {
            int iDequeueOutputBuffer = this.b.dequeueOutputBuffer(this.f, 5000L);
            if (iDequeueOutputBuffer == -1) {
                return null;
            }
            if (iDequeueOutputBuffer == -3) {
                Log.i(this.a, "codec output buffers changed.", new Object[0]);
                return null;
            }
            if (iDequeueOutputBuffer == -2) {
                this.c = this.b.getOutputFormat();
                Log.i(this.a, "codec output format changed: " + this.c, new Object[0]);
                return null;
            }
            if (iDequeueOutputBuffer < 0) {
                Log.e(this.a, "unexpected result from dequeueOutputBuffer: ".concat(String.valueOf(iDequeueOutputBuffer)), new Object[0]);
                return null;
            }
            int systemOSVersionInt = LiteavSystemInfo.getSystemOSVersionInt();
            MediaCodec mediaCodec = this.b;
            ByteBuffer outputBuffer = systemOSVersionInt >= 21 ? mediaCodec.getOutputBuffer(iDequeueOutputBuffer) : mediaCodec.getOutputBuffers()[iDequeueOutputBuffer];
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f.size);
            byteBufferAllocateDirect.put(outputBuffer);
            this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
            int i = this.d;
            if (i > 0) {
                this.d = i - 1;
            }
            return byteBufferAllocateDirect;
        } catch (Exception e) {
            Log.e(this.a, "dequeueOutputBuffer failed. ".concat(String.valueOf(e)), new Object[0]);
            return null;
        }
    }

    public final boolean a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            return false;
        }
        try {
            int i = this.e == AacMediaCodecWrapper$a.a ? 1 : 0;
            MediaCodec mediaCodecCreateDecoderByType = this.b;
            if (mediaCodecCreateDecoderByType == null) {
                if (i != 0) {
                    mediaCodecCreateDecoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
                    this.b = mediaCodecCreateDecoderByType;
                } else {
                    mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("audio/mp4a-latm");
                    this.b = mediaCodecCreateDecoderByType;
                }
            }
            mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, i);
            this.b.start();
            return true;
        } catch (IOException e) {
            Log.e(this.a, "create codec failed. ".concat(String.valueOf(e)), new Object[0]);
            a();
            return false;
        }
    }

    public ByteBuffer processFrame(ByteBuffer byteBuffer) {
        MediaCodec mediaCodec = this.b;
        if (mediaCodec != null && byteBuffer != null) {
            try {
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                if (inputBuffers == null || inputBuffers.length <= 0) {
                    Log.e(this.a, "get invalid input buffers.", new Object[0]);
                } else {
                    int iDequeueInputBuffer = this.b.dequeueInputBuffer(5000L);
                    if (iDequeueInputBuffer >= 0) {
                        int iRemaining = byteBuffer.remaining();
                        inputBuffers[iDequeueInputBuffer].put(byteBuffer);
                        this.b.queueInputBuffer(iDequeueInputBuffer, 0, iRemaining, 0L, 0);
                        this.d++;
                    }
                }
            } catch (Exception e) {
                Log.e(this.a, "feedData failed. ".concat(String.valueOf(e)), new Object[0]);
            }
            int i = (this.e != AacMediaCodecWrapper$a.b || this.d > 2) ? 3 : 1;
            for (int i2 = 0; i2 < i; i2++) {
                ByteBuffer byteBufferB = b();
                if (byteBufferB != null) {
                    return byteBufferB;
                }
            }
        }
        return null;
    }

    public final void a() {
        MediaCodec mediaCodec = this.b;
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Exception e) {
            Log.e(this.a, "codec stop failed.".concat(String.valueOf(e)), new Object[0]);
        }
        try {
            this.b.release();
        } catch (Exception e2) {
            Log.e(this.a, "codec release failed.".concat(String.valueOf(e2)), new Object[0]);
        }
        this.b = null;
        this.d = 0;
    }
}
