package com.tencent.liteav.videoproducer2;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$Callback;
import android.media.MediaCodec$CodecException;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.c;
import com.tencent.liteav.videoproducer.encoder.VideoEncodeParams;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef$BitrateMode;
import com.tencent.liteav.videoproducer.encoder.a;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class VideoMediaCodecJni {
    public static final int DRAIN_CODEC_CONFIG_ONLY = 2;
    public static final int DRAIN_ERROR = -1;
    public static final int DRAIN_KEY_FRAME_WITH_CODEC_CONFIG = 1;
    public static final int DRAIN_SUCCESS = 0;
    public static final int DRAIN_TRY_AGAIN_LATER = 4;
    public static final int DRAIN_TRY_AGAIN_ONCE = 3;
    public static final int EXCEPTION_NORMAL_ERROR = -1;
    public static final int EXCEPTION_NOT_SUPPORT_HARDWARE_ENCODER = -3;
    public static final int EXCEPTION_THROWABLE_ERROR = -2;
    public static final int FEED_ERROR = -1;
    public static final int FEED_SUCCESS = 0;
    public static final int FEED_TRY_AGAIN_LATER = 1;
    private static final String TAG = "VideoMediaCodecJni";

    public static MediaFormat configureMediaCodec(MediaCodecExceptionJni mediaCodecExceptionJni, MediaCodec mediaCodec, VideoEncodeParams videoEncodeParams, boolean z, int i, boolean z2, int i2) {
        MediaFormat mediaFormatA;
        a aVar = new a(mediaCodec, videoEncodeParams.codecType == CodecType.H265 ? "video/hevc" : "video/avc", videoEncodeParams);
        aVar.a = videoEncodeParams.bitrateMode == VideoEncoderDef$BitrateMode.CBR;
        aVar.b = z;
        aVar.c = i2;
        if (z2) {
            mediaFormatA = aVar.b();
            if (mediaFormatA == null) {
                mediaFormatA = null;
            } else {
                aVar.a(mediaFormatA);
            }
        } else {
            mediaFormatA = aVar.a();
        }
        if (mediaFormatA == null) {
            return null;
        }
        try {
            setMaxBFramesToMediaFormat(mediaFormatA, i);
            mediaCodec.configure(mediaFormatA, (Surface) null, (MediaCrypto) null, 1);
            LiteavLog.i(TAG, "Configure MediaCodec success, MediaFormat: ".concat(String.valueOf(mediaFormatA)));
            return mediaFormatA;
        } catch (Exception e) {
            handleException(mediaCodecExceptionJni, e);
            LiteavLog.e(TAG, "MediaCodec configure failed.".concat(String.valueOf(e)));
            return null;
        } catch (Throwable th) {
            handleThrowable(mediaCodecExceptionJni, th);
            LiteavLog.e(TAG, "MediaCodec configure failed.".concat(String.valueOf(th)));
            return null;
        }
    }

    public static Surface createInputSurface(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return null;
        }
        try {
            return mediaCodec.createInputSurface();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "MediaCodec create input surface failed.".concat(String.valueOf(th)));
            return null;
        }
    }

    public static MediaCodec createMediaCodec(MediaCodecExceptionJni mediaCodecExceptionJni, String str) {
        MediaCodec mediaCodecCreateEncoderByType;
        try {
            mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
            try {
                LiteavLog.i(TAG, "Use mediacodec name:%s", mediaCodecCreateEncoderByType.getName());
                if (!isSoftOnlyEncoder(mediaCodecCreateEncoderByType.getCodecInfo())) {
                    return mediaCodecCreateEncoderByType;
                }
                mediaCodecExceptionJni.hasException = true;
                mediaCodecExceptionJni.systemErrorCode = -3;
                mediaCodecExceptionJni.isErrorRecoverable = false;
            } catch (Exception e) {
                e = e;
                handleException(mediaCodecExceptionJni, e);
                LiteavLog.e(TAG, "create MediaCodec failed.".concat(String.valueOf(e)));
            } catch (Throwable th) {
                th = th;
                handleThrowable(mediaCodecExceptionJni, th);
                LiteavLog.e(TAG, "create MediaCodec failed.".concat(String.valueOf(th)));
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodecCreateEncoderByType = null;
        } catch (Throwable th2) {
            th = th2;
            mediaCodecCreateEncoderByType = null;
        }
        destroyMediaCodec(mediaCodecCreateEncoderByType);
        return null;
    }

    public static void destroyMediaCodec(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Throwable th) {
            LiteavLog.e(TAG, "Stop MediaCodec failed.".concat(String.valueOf(th)));
        }
        try {
            mediaCodec.release();
        } catch (Throwable th2) {
            LiteavLog.e(TAG, "Destroy MediaCodec failed.".concat(String.valueOf(th2)));
        }
        LiteavLog.i(TAG, "Destroy MediaCodec success: ".concat(String.valueOf(mediaCodec)));
    }

    public static int drainOutputBuffer(MediaCodecExceptionJni mediaCodecExceptionJni, MediaCodec mediaCodec, MediaCodecFrameJni mediaCodecFrameJni, int i) {
        try {
            MediaCodec$BufferInfo mediaCodec$BufferInfo = new MediaCodec$BufferInfo();
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(mediaCodec$BufferInfo, TimeUnit.MILLISECONDS.toMicros(i));
            if (iDequeueOutputBuffer == -1) {
                return 4;
            }
            if (iDequeueOutputBuffer == -2) {
                try {
                    LiteavLog.i(TAG, "encoder output buffers changed %s", mediaCodec.getOutputFormat());
                } catch (Throwable unused) {
                }
                return 3;
            }
            if (iDequeueOutputBuffer == -3) {
                return 3;
            }
            if (iDequeueOutputBuffer < 0) {
                return -1;
            }
            if (mediaCodec$BufferInfo.size == 0 && (4 & mediaCodec$BufferInfo.flags) == 0) {
                LiteavLog.e(TAG, "size is zero, but it isn't end of stream");
                return -1;
            }
            ByteBuffer outputBuffer = LiteavSystemInfo.getSystemOSVersionInt() >= 21 ? mediaCodec.getOutputBuffer(iDequeueOutputBuffer) : mediaCodec.getOutputBuffers()[iDequeueOutputBuffer];
            if (outputBuffer == null) {
                return -1;
            }
            outputBuffer.position(mediaCodec$BufferInfo.offset);
            outputBuffer.limit(mediaCodec$BufferInfo.offset + mediaCodec$BufferInfo.size);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(mediaCodec$BufferInfo.size);
            mediaCodecFrameJni.data = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(outputBuffer);
            int i2 = mediaCodec$BufferInfo.flags;
            boolean z = (i2 & 1) > 0;
            boolean z2 = (i2 & 2) > 0;
            mediaCodecFrameJni.nalType = z ? c.IDR : c.P;
            mediaCodecFrameJni.pts = mediaCodec$BufferInfo.presentationTimeUs / 1000;
            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            if (z2 && z) {
                return 1;
            }
            return z2 ? 2 : 0;
        } catch (Exception e) {
            handleException(mediaCodecExceptionJni, e);
            LiteavLog.e(TAG, "Drain output from MediaCodec failed.", e);
            return -1;
        } catch (Throwable th) {
            handleThrowable(mediaCodecExceptionJni, th);
            LiteavLog.e(TAG, "Drain output from MediaCodec failed.", th);
            return -1;
        }
    }

    public static int feedYuvBufferToMediaCodec(MediaCodecExceptionJni mediaCodecExceptionJni, MediaCodec mediaCodec, ByteBuffer byteBuffer, long j, int i) {
        try {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(timeUnit.toMicros(i));
            if (iDequeueInputBuffer < 0) {
                return 1;
            }
            ByteBuffer byteBuffer2 = mediaCodec.getInputBuffers()[iDequeueInputBuffer];
            byteBuffer2.clear();
            byteBuffer2.put(byteBuffer);
            mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.capacity(), timeUnit.toMicros(j), 0);
            return 0;
        } catch (Exception e) {
            handleException(mediaCodecExceptionJni, e);
            LiteavLog.e(TAG, "Feed yuv buffer to MediaCodec failed.".concat(String.valueOf(e)));
            return -1;
        } catch (Throwable th) {
            handleThrowable(mediaCodecExceptionJni, th);
            LiteavLog.e(TAG, "Feed yuv buffer to MediaCodec failed.".concat(String.valueOf(th)));
            return -1;
        }
    }

    public static int getIntFromMediaFormat(MediaFormat mediaFormat, String str, int i) {
        if (mediaFormat != null) {
            try {
                return mediaFormat.getInteger(str);
            } catch (Throwable th) {
                LiteavLog.e(TAG, "Get %s from MediaFormat failed.".concat(String.valueOf(th)));
            }
        }
        return i;
    }

    private static void handleException(MediaCodecExceptionJni mediaCodecExceptionJni, Exception exc) {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            mediaCodecExceptionJni.hasException = true;
            mediaCodecExceptionJni.systemErrorCode = -1;
            mediaCodecExceptionJni.isErrorRecoverable = false;
        } else if (!(exc instanceof MediaCodec$CodecException)) {
            mediaCodecExceptionJni.hasException = true;
            mediaCodecExceptionJni.systemErrorCode = -1;
            mediaCodecExceptionJni.isErrorRecoverable = false;
        } else {
            mediaCodecExceptionJni.hasException = true;
            MediaCodec$CodecException mediaCodec$CodecException = (MediaCodec$CodecException) exc;
            mediaCodecExceptionJni.systemErrorCode = mediaCodec$CodecException.getErrorCode();
            mediaCodecExceptionJni.isErrorRecoverable = mediaCodec$CodecException.isRecoverable() || mediaCodec$CodecException.isTransient();
        }
    }

    public static void handleThrowable(MediaCodecExceptionJni mediaCodecExceptionJni, Throwable th) {
        mediaCodecExceptionJni.hasException = true;
        mediaCodecExceptionJni.systemErrorCode = -2;
        mediaCodecExceptionJni.isErrorRecoverable = false;
    }

    private static boolean isSoftOnlyEncoder(MediaCodecInfo mediaCodecInfo) {
        if (LiteavSystemInfo.getSystemOSVersionInt() > 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        return mediaCodecInfo.getName().contains("android") || mediaCodecInfo.getName().contains("google");
    }

    public static void releaseSurface(Surface surface) {
        if (surface != null) {
            try {
                surface.release();
            } catch (Throwable th) {
                LiteavLog.e(TAG, "Release surface failed.".concat(String.valueOf(th)));
            }
        }
    }

    public static void requestKeyFrame(MediaCodec mediaCodec) {
        if (LiteavSystemInfo.getSystemOSVersionInt() <= 19 || mediaCodec == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            mediaCodec.setParameters(bundle);
        } catch (Throwable th) {
            LiteavLog.e(TAG, "requestSyncFrame failed.", th);
        }
    }

    public static void setCallBack(MediaCodecExceptionJni mediaCodecExceptionJni, MediaCodec mediaCodec, MediaCodec$Callback mediaCodec$Callback) {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21 || mediaCodec == null || mediaCodec$Callback == null) {
            return;
        }
        try {
            mediaCodec.setCallback(mediaCodec$Callback);
        } catch (Throwable th) {
            handleThrowable(mediaCodecExceptionJni, th);
            LiteavLog.e(TAG, "MediaCodec set callback failed.".concat(String.valueOf(th)));
        }
    }

    private static void setMaxBFramesToMediaFormat(MediaFormat mediaFormat, int i) {
        if (i <= 0 || LiteavSystemInfo.getSystemOSVersionInt() < 29) {
            return;
        }
        mediaFormat.setInteger("max-bframes", i);
    }

    public static boolean startMediaCodec(MediaCodecExceptionJni mediaCodecExceptionJni, MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return false;
        }
        try {
            mediaCodec.start();
            return true;
        } catch (Exception e) {
            handleException(mediaCodecExceptionJni, e);
            LiteavLog.e(TAG, "MediaCodec start failed.".concat(String.valueOf(e)));
            return false;
        } catch (Throwable th) {
            handleThrowable(mediaCodecExceptionJni, th);
            LiteavLog.e(TAG, "MediaCodec start failed.".concat(String.valueOf(th)));
            return false;
        }
    }

    public static void stopMediaCodec(MediaCodec mediaCodec) {
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Throwable th) {
                LiteavLog.e(TAG, "Stop MediaCodec failed.".concat(String.valueOf(th)));
            }
        }
    }

    public static boolean updateBitrate(MediaCodec mediaCodec, int i) {
        if (mediaCodec != null && LiteavSystemInfo.getSystemOSVersionInt() >= 19) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", i);
                mediaCodec.setParameters(bundle);
                return true;
            } catch (Throwable th) {
                LiteavLog.e(TAG, "update bitrate to MediaCodec failed.".concat(String.valueOf(th)));
            }
        }
        return false;
    }
}
