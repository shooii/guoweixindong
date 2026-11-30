package com.tencent.liteav.videoproducer2;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$Callback;
import android.media.MediaCodec$CodecException;
import android.media.MediaFormat;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.c;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class MediaCodecCallbackJni extends MediaCodec$Callback {
    private static final String TAG = "MediaCodecCallbackJni";
    private MediaCodec mMediaCodec;
    private long mNativeHandler;

    public MediaCodecCallbackJni(MediaCodec mediaCodec, long j) {
        this.mMediaCodec = mediaCodec;
        this.mNativeHandler = j;
        LiteavLog.i(TAG, "Create callback for:".concat(String.valueOf(mediaCodec)));
    }

    private native void nativeOnError(long j, MediaCodec mediaCodec, MediaCodecExceptionJni mediaCodecExceptionJni);

    private native void nativeOnOutputBufferAvailable(long j, MediaCodec mediaCodec, MediaCodecFrameJni mediaCodecFrameJni, int i);

    private native void nativeOnOutputFormatChanged(long j, MediaCodec mediaCodec, MediaFormat mediaFormat);

    public void destroy() {
        LiteavLog.i(TAG, "Destroy callback for:" + this.mMediaCodec);
        this.mMediaCodec = null;
        this.mNativeHandler = 0L;
    }

    @Override // android.media.MediaCodec$Callback
    public void onError(MediaCodec mediaCodec, MediaCodec$CodecException mediaCodec$CodecException) {
        if (this.mMediaCodec != mediaCodec || this.mNativeHandler == 0) {
            return;
        }
        MediaCodecExceptionJni mediaCodecExceptionJniCreateException = MediaCodecExceptionJni.createException();
        boolean z = true;
        mediaCodecExceptionJniCreateException.hasException = true;
        mediaCodecExceptionJniCreateException.systemErrorCode = mediaCodec$CodecException.getErrorCode();
        if (!mediaCodec$CodecException.isRecoverable() && !mediaCodec$CodecException.isTransient()) {
            z = false;
        }
        mediaCodecExceptionJniCreateException.isErrorRecoverable = z;
        nativeOnError(this.mNativeHandler, mediaCodec, mediaCodecExceptionJniCreateException);
    }

    @Override // android.media.MediaCodec$Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        if (this.mMediaCodec != mediaCodec || this.mNativeHandler == 0) {
            return;
        }
        if (mediaCodec$BufferInfo.size == 0 && (mediaCodec$BufferInfo.flags & 4) == 0) {
            LiteavLog.e(TAG, "size is zero, but it isn't end of stream");
            return;
        }
        ByteBuffer outputBuffer = LiteavSystemInfo.getSystemOSVersionInt() >= 21 ? mediaCodec.getOutputBuffer(i) : mediaCodec.getOutputBuffers()[i];
        if (outputBuffer == null) {
            return;
        }
        outputBuffer.position(mediaCodec$BufferInfo.offset);
        outputBuffer.limit(mediaCodec$BufferInfo.offset + mediaCodec$BufferInfo.size);
        MediaCodecFrameJni mediaCodecFrameJni = new MediaCodecFrameJni();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaCodec$BufferInfo.size);
        mediaCodecFrameJni.data = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(outputBuffer);
        mediaCodecFrameJni.nalType = (mediaCodec$BufferInfo.flags & 1) > 0 ? c.IDR : c.P;
        mediaCodecFrameJni.pts = mediaCodec$BufferInfo.presentationTimeUs / 1000;
        mediaCodec.releaseOutputBuffer(i, false);
        nativeOnOutputBufferAvailable(this.mNativeHandler, mediaCodec, mediaCodecFrameJni, mediaCodec$BufferInfo.flags);
    }

    @Override // android.media.MediaCodec$Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        if (this.mMediaCodec != mediaCodec || this.mNativeHandler == 0) {
            return;
        }
        LiteavLog.i(TAG, "encoder output format changed %s", mediaFormat);
        nativeOnOutputFormatChanged(this.mNativeHandler, mediaCodec, mediaFormat);
    }

    @Override // android.media.MediaCodec$Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
    }
}
