package com.tencent.liteav.videoconsumer2;

import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;
import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCodec$CodecException;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecInfo$VideoCapabilities;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.Range;
import android.view.Surface;
import android.view.Surface$OutOfResourcesException;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.b.b;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.common.MediaCodecAbility;
import com.tencent.liteav.videobase.utils.d;
import com.tencent.liteav.videoconsumer.a.a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class HardwareVideoDecoder2 implements SurfaceTexture$OnFrameAvailableListener {
    private static final int DRAIN_ERROR = -1;
    private static final int DRAIN_SUCCESS = 0;
    private static final int DRAIN_SUCCESS_MEET_END_OF_STREAM = 1;
    private static final int INVALID_COLOR_FORMAT = 0;
    private int mCodedHeight;
    private int mCodedWidth;
    private Surface mExternalSurface;
    private boolean mIsHevc;
    private boolean mIsRealTime;
    private boolean mIsStarted;
    private long mNativeVideoDecoderImplAndroid;
    private Surface mOutputSurface;
    private SurfaceTexture mSurfaceTexture;
    private final String mTAG;
    private boolean mUseAsyncMode;
    private boolean mUseByteBuffer;
    private boolean mUseSoftwareDecoder;
    private final b mThrottlers = new b();
    private MediaCodec mMediaCodec = null;
    private final Queue<Integer> mInputBufferQueue = new LinkedList();
    private final Queue<Pair<Integer, MediaCodec$BufferInfo>> mOutputBufferQueue = new LinkedList();
    private boolean mEnableLimitMaxDecFrameBufferingInH264Sps = false;
    private final a mSPSModifier = new a();
    private long mLastPresentationTimeUs = 0;

    public HardwareVideoDecoder2(String str, boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, long j) {
        this.mUseSoftwareDecoder = false;
        this.mUseByteBuffer = false;
        this.mUseAsyncMode = false;
        this.mCodedWidth = 0;
        this.mCodedHeight = 0;
        this.mIsHevc = false;
        this.mTAG = str + "HardwareVideoDecoder2";
        this.mIsRealTime = z;
        this.mUseSoftwareDecoder = z3;
        this.mUseByteBuffer = z4;
        this.mUseAsyncMode = z5;
        this.mNativeVideoDecoderImplAndroid = j;
        this.mCodedWidth = i;
        this.mCodedHeight = i2;
        this.mIsHevc = z2;
    }

    public static /* synthetic */ void access$000(HardwareVideoDecoder2 hardwareVideoDecoder2, MediaCodec mediaCodec, int i) {
        hardwareVideoDecoder2.onMediaCodecInputBufferAvailable(mediaCodec, i);
    }

    public static /* synthetic */ void access$100(HardwareVideoDecoder2 hardwareVideoDecoder2, MediaCodec mediaCodec, int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        hardwareVideoDecoder2.onMediaCodecOutputBufferAvailable(mediaCodec, i, mediaCodec$BufferInfo);
    }

    public static /* synthetic */ void access$200(HardwareVideoDecoder2 hardwareVideoDecoder2, MediaCodec mediaCodec, MediaCodec$CodecException mediaCodec$CodecException) {
        hardwareVideoDecoder2.onMediaCodecError(mediaCodec, mediaCodec$CodecException);
    }

    public static /* synthetic */ void access$300(HardwareVideoDecoder2 hardwareVideoDecoder2, MediaCodec mediaCodec, MediaFormat mediaFormat) {
        hardwareVideoDecoder2.onMediaCodecOutputFormatChanged(mediaCodec, mediaFormat);
    }

    private boolean configureDecoder(MediaCodec mediaCodec, MediaFormat mediaFormat, Surface surface) {
        try {
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, 0);
            mediaCodec.setVideoScalingMode(1);
            mediaCodec.start();
            LiteavLog.i(this.mTAG, "Start MediaCodec(%s) success.", mediaCodec.getName());
            return true;
        } catch (Throwable th) {
            LiteavLog.e(this.mTAG, "Configure MediaCodec failed: " + getExceptionInfo(th), th);
            return false;
        }
    }

    private void destroyMediaCodec(MediaCodec mediaCodec) {
        String str;
        StringBuilder sb;
        if (mediaCodec != null) {
            try {
                LiteavLog.i(this.mTAG, "mediaCodec stop");
                mediaCodec.stop();
                try {
                    LiteavLog.i(this.mTAG, "mediaCodec released");
                    mediaCodec.release();
                } catch (Throwable th) {
                    th = th;
                    str = this.mTAG;
                    sb = new StringBuilder("Release MediaCodec failed: ");
                    sb.append(getExceptionInfo(th));
                    LiteavLog.e(str, sb.toString(), th);
                }
            } catch (Throwable th2) {
                try {
                    LiteavLog.e(this.mTAG, "Stop MediaCodec failed: " + getExceptionInfo(th2), th2);
                    try {
                        LiteavLog.i(this.mTAG, "mediaCodec released");
                        mediaCodec.release();
                    } catch (Throwable th3) {
                        th = th3;
                        str = this.mTAG;
                        sb = new StringBuilder("Release MediaCodec failed: ");
                        sb.append(getExceptionInfo(th));
                        LiteavLog.e(str, sb.toString(), th);
                    }
                } catch (Throwable th4) {
                    try {
                        LiteavLog.i(this.mTAG, "mediaCodec released");
                        mediaCodec.release();
                    } catch (Throwable th5) {
                        LiteavLog.e(this.mTAG, "Release MediaCodec failed: " + getExceptionInfo(th5), th5);
                    }
                    throw th4;
                }
            }
        }
    }

    private int drainDecodedFrameAsyncMode() {
        if (this.mOutputBufferQueue.isEmpty()) {
            return -1;
        }
        Pair<Integer, MediaCodec$BufferInfo> pairPoll = this.mOutputBufferQueue.poll();
        int iIntValue = ((Integer) pairPoll.first).intValue();
        MediaCodec$BufferInfo mediaCodec$BufferInfo = (MediaCodec$BufferInfo) pairPoll.second;
        this.mLastPresentationTimeUs = mediaCodec$BufferInfo.presentationTimeUs;
        if ((mediaCodec$BufferInfo.flags & 4) != 0) {
            LiteavLog.i(this.mTAG, "meet end of stream.");
            this.mMediaCodec.releaseOutputBuffer(iIntValue, true);
            return 1;
        }
        int iHandleOutputBuffer = this.mUseByteBuffer ? handleOutputBuffer(iIntValue, mediaCodec$BufferInfo) : 0;
        this.mMediaCodec.releaseOutputBuffer(iIntValue, true);
        if (this.mExternalSurface != null) {
            long j = mediaCodec$BufferInfo.presentationTimeUs / 1000;
            long j2 = this.mNativeVideoDecoderImplAndroid;
            if (j2 != 0) {
                nativeOnDecodedFrameWithSurface(j2, j);
            }
        }
        return iHandleOutputBuffer;
    }

    private int drainDecodedFrameSyncMode() {
        MediaCodec$BufferInfo mediaCodec$BufferInfo;
        int iDequeueOutputBuffer;
        for (int i = 0; i < 3 && (iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer((mediaCodec$BufferInfo = new MediaCodec$BufferInfo()), 10000L)) != -1; i++) {
            if (iDequeueOutputBuffer != -3) {
                if (iDequeueOutputBuffer != -2) {
                    if (iDequeueOutputBuffer < 0) {
                        LiteavLog.d(this.mTAG, "dequeueOutputBuffer get invalid index: %d", Integer.valueOf(iDequeueOutputBuffer));
                        break;
                    }
                    this.mLastPresentationTimeUs = mediaCodec$BufferInfo.presentationTimeUs;
                    if ((mediaCodec$BufferInfo.flags & 4) != 0) {
                        LiteavLog.i(this.mTAG, "meet end of stream.");
                        this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                        return 1;
                    }
                    int iHandleOutputBuffer = this.mUseByteBuffer ? handleOutputBuffer(iDequeueOutputBuffer, mediaCodec$BufferInfo) : 0;
                    this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    if (this.mExternalSurface != null) {
                        long j = mediaCodec$BufferInfo.presentationTimeUs / 1000;
                        long j2 = this.mNativeVideoDecoderImplAndroid;
                        if (j2 != 0) {
                            nativeOnDecodedFrameWithSurface(j2, j);
                        }
                    }
                    return iHandleOutputBuffer;
                }
                outputFormatChange();
            } else {
                LiteavLog.i(this.mTAG, "on output buffers changed");
            }
        }
        return -1;
    }

    private boolean feedDataToMediaCodec(EncodedVideoFrame encodedVideoFrame) {
        ByteBuffer inputBuffer;
        int i;
        ByteBuffer byteBuffer;
        if (this.mMediaCodec == null) {
            LiteavLog.w(this.mTAG, "MediaCodec is stopped.");
            return false;
        }
        if (encodedVideoFrame == null || (!encodedVideoFrame.isEosFrame && ((byteBuffer = encodedVideoFrame.data) == null || byteBuffer.remaining() == 0))) {
            LiteavLog.w(this.mTAG, "receive empty buffer.");
            return true;
        }
        if (!this.mUseAsyncMode) {
            ByteBuffer[] inputBuffers = this.mMediaCodec.getInputBuffers();
            if (inputBuffers == null || inputBuffers.length == 0) {
                LiteavLog.e(this.mTAG, "get invalid input buffers.");
                return false;
            }
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(10000L);
            if (iDequeueInputBuffer < 0) {
                return false;
            }
            inputBuffer = inputBuffers[iDequeueInputBuffer];
            i = iDequeueInputBuffer;
        } else {
            if (this.mInputBufferQueue.isEmpty()) {
                return false;
            }
            int iIntValue = this.mInputBufferQueue.poll().intValue();
            inputBuffer = this.mMediaCodec.getInputBuffer(iIntValue);
            i = iIntValue;
        }
        if (encodedVideoFrame.isEosFrame) {
            LiteavLog.i(this.mTAG, "feedDataToMediaCodec BUFFER_FLAG_END_OF_STREAM");
            this.mMediaCodec.queueInputBuffer(i, 0, 0, 0L, 4);
        } else {
            limitMaxDecFrameBufferingInH264Sps(encodedVideoFrame);
            int iRemaining = encodedVideoFrame.data.remaining();
            inputBuffer.put(encodedVideoFrame.data);
            this.mMediaCodec.queueInputBuffer(i, 0, iRemaining, TimeUnit.MILLISECONDS.toMicros(encodedVideoFrame.pts), 0);
        }
        return true;
    }

    private int getDecoderErrorNO(Throwable th) {
        if (th instanceof MediaCodec$CodecException) {
            return 21;
        }
        return th instanceof IllegalStateException ? 22 : 23;
    }

    private String getExceptionInfo(Throwable th) {
        if (!(th instanceof MediaCodec$CodecException)) {
            return "";
        }
        MediaCodec$CodecException mediaCodec$CodecException = (MediaCodec$CodecException) th;
        return mediaCodec$CodecException.getDiagnosticInfo() + ", error: " + mediaCodec$CodecException.getErrorCode() + ", recoverable: " + mediaCodec$CodecException.isRecoverable() + ", transient: " + mediaCodec$CodecException.isTransient();
    }

    private byte[] getSpsData(byte[] bArr, int[] iArr) {
        int nextNALHeaderPos = 0;
        while (nextNALHeaderPos + 4 < bArr.length && (nextNALHeaderPos = EncodedVideoFrame.getNextNALHeaderPos(nextNALHeaderPos, ByteBuffer.wrap(bArr))) >= 0) {
            if ((bArr[nextNALHeaderPos] & 31) == 7) {
                iArr[0] = nextNALHeaderPos;
                break;
            }
        }
        int i = iArr[0];
        if (i < 0) {
            return null;
        }
        int length = bArr.length - i;
        while (true) {
            int i2 = i + 3;
            if (i2 < bArr.length) {
                byte b = bArr[i];
                if ((b == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 1) || (b == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 0 && bArr[i2] == 1)) {
                    length = i - iArr[0];
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, iArr[0], bArr2, 0, length);
        return bArr2;
    }

    private int getSupportedByteBufferColorFormat(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities) {
        boolean z = false;
        boolean z2 = false;
        for (int i : mediaCodecInfo$CodecCapabilities.colorFormats) {
            if (i == 19) {
                z = true;
            } else if (i == 21) {
                z2 = true;
            }
        }
        if (z) {
            return 19;
        }
        if (z2) {
            return 21;
        }
        LiteavLog.e(this.mTAG, "I420/NV12 not found, formats: " + Arrays.toString(mediaCodecInfo$CodecCapabilities.colorFormats));
        return 0;
    }

    private void handleDecoderError(int i) {
        long j = this.mNativeVideoDecoderImplAndroid;
        if (j != 0) {
            nativeOnDecodedFrameFailed(j, i);
        }
    }

    private int handleOutputBuffer(int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) throws Throwable {
        Throwable th;
        int value;
        HardwareVideoDecoder2 hardwareVideoDecoder2;
        synchronized (this) {
            try {
                try {
                    ByteBuffer outputBuffer = this.mMediaCodec.getOutputBuffer(i);
                    outputBuffer.position(mediaCodec$BufferInfo.offset);
                    outputBuffer.limit(mediaCodec$BufferInfo.offset + mediaCodec$BufferInfo.size);
                    outputBuffer.rewind();
                    MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
                    int integer = outputFormat.getInteger("color-format");
                    if (integer == 19) {
                        try {
                            value = GLConstants$PixelFormatType.I420.getValue();
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        if (integer != 21) {
                            LiteavLog.e(this.mTAG, "Unsupported color format:".concat(String.valueOf(integer)));
                            handleDecoderError(8);
                            return -1;
                        }
                        value = GLConstants$PixelFormatType.NV12.getValue();
                    }
                    int i2 = value;
                    int integer2 = outputFormat.getInteger("width");
                    int integer3 = outputFormat.getInteger("height");
                    int iAbs = (outputFormat.containsKey("crop-right") && outputFormat.containsKey("crop-left")) ? Math.abs(outputFormat.getInteger("crop-right") - outputFormat.getInteger("crop-left")) + 1 : integer2;
                    int iAbs2 = (outputFormat.containsKey("crop-bottom") && outputFormat.containsKey("crop-top")) ? Math.abs(outputFormat.getInteger("crop-bottom") - outputFormat.getInteger("crop-top")) + 1 : integer3;
                    if (outputFormat.containsKey("stride")) {
                        integer2 = outputFormat.getInteger("stride");
                    }
                    int i3 = integer2;
                    if (outputFormat.containsKey("slice-height")) {
                        integer3 = outputFormat.getInteger("slice-height");
                    }
                    int i4 = integer3;
                    long j = mediaCodec$BufferInfo.presentationTimeUs / 1000;
                    long j2 = this.mNativeVideoDecoderImplAndroid;
                    if (j2 != 0) {
                        hardwareVideoDecoder2 = this;
                        hardwareVideoDecoder2.nativeOnByteBuffer(j2, i2, outputBuffer, mediaCodec$BufferInfo.size, iAbs, iAbs2, i3, i4, j);
                    } else {
                        hardwareVideoDecoder2 = this;
                    }
                    return 0;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    private boolean initializeSurface(int i) {
        synchronized (this) {
            try {
                this.mSurfaceTexture = new SurfaceTexture(i);
                this.mOutputSurface = new Surface(this.mSurfaceTexture);
                this.mSurfaceTexture.setOnFrameAvailableListener(this);
            } catch (Surface$OutOfResourcesException e) {
                LiteavLog.e(this.mTAG, "Initialize surface failed: " + getExceptionInfo(e), e);
                return false;
            }
        }
        LiteavLog.i(this.mTAG, "Initialize surface ok.");
        return true;
    }

    private boolean isResolutionSupported(MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities, int i, int i2) {
        MediaCodecInfo$VideoCapabilities videoCapabilities;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21 || (videoCapabilities = mediaCodecInfo$CodecCapabilities.getVideoCapabilities()) == null) {
            return true;
        }
        Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
        Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
        if (supportedWidths == null || supportedHeights == null) {
            return true;
        }
        if (i < ((Integer) supportedWidths.getLower()).intValue() || i2 < ((Integer) supportedHeights.getLower()).intValue()) {
            LiteavLog.e(this.mTAG, "Resolution %dx%d below range: %sx%s", Integer.valueOf(i), Integer.valueOf(i2), supportedWidths.toString(), supportedHeights.toString());
            return false;
        }
        if (i > ((Integer) supportedWidths.getUpper()).intValue() || i2 > ((Integer) supportedHeights.getUpper()).intValue()) {
            LiteavLog.w(this.mTAG, "Resolution %dx%d above range: %sx%s", Integer.valueOf(i), Integer.valueOf(i2), supportedWidths.toString(), supportedHeights.toString());
        }
        return true;
    }

    private void limitMaxDecFrameBufferingInH264Sps(EncodedVideoFrame encodedVideoFrame) {
        byte[] bArrA;
        ByteBuffer byteBufferB;
        byte[] bArr;
        boolean z;
        byte b;
        if (encodedVideoFrame.isIDRFrame() && encodedVideoFrame.codecType == CodecType.H264 && this.mEnableLimitMaxDecFrameBufferingInH264Sps && (bArrA = d.a(encodedVideoFrame.data.remaining())) != null) {
            encodedVideoFrame.data.get(bArrA);
            encodedVideoFrame.data.rewind();
            int[] iArr = {-1};
            byte[] spsData = getSpsData(bArrA, iArr);
            if (spsData == null || iArr[0] < 0) {
                return;
            }
            byte[] bArrA2 = null;
            try {
                a aVar = this.mSPSModifier;
                byte[] bArr2 = new byte[spsData.length];
                int i = 0;
                int i2 = 0;
                while (i < spsData.length) {
                    if (i < spsData.length - 3 && (b = spsData[i]) == 0) {
                        int i3 = i + 1;
                        if (spsData[i3] == 0 && spsData[i + 2] == 3) {
                            int i4 = i + 3;
                            if (spsData[i4] <= 3) {
                                int i5 = i2 + 1;
                                bArr2[i2] = b;
                                i2 += 2;
                                bArr2[i5] = spsData[i3];
                                i = i4;
                            }
                        }
                    }
                    bArr2[i2] = spsData[i];
                    i++;
                    i2++;
                }
                if (i2 != spsData.length) {
                    bArr = new byte[i2];
                    System.arraycopy(bArr2, 0, bArr, 0, i2);
                } else {
                    bArr = null;
                }
                if (bArr != null) {
                    z = true;
                } else {
                    bArr = spsData;
                    z = false;
                }
                byte[] bArrA3 = aVar.a(new ByteArrayInputStream(bArr));
                bArrA2 = (bArrA3 == null || !z) ? bArrA3 : a.a(bArrA3);
            } catch (Throwable th) {
                LiteavLog.e(this.mTAG, "Modify dec buffer error: " + getExceptionInfo(th), th);
            }
            if (bArrA2 == null || (byteBufferB = d.b((bArrA.length - spsData.length) + bArrA2.length)) == null) {
                return;
            }
            encodedVideoFrame.data = byteBufferB;
            int i6 = iArr[0];
            if (i6 > 0) {
                byteBufferB.put(bArrA, 0, i6);
            }
            encodedVideoFrame.data.put(bArrA2);
            ByteBuffer byteBuffer = encodedVideoFrame.data;
            int i7 = iArr[0];
            byteBuffer.put(bArrA, spsData.length + i7, (bArrA.length - i7) - spsData.length);
            encodedVideoFrame.data.rewind();
        }
    }

    private native void nativeOnByteBuffer(long j, int i, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, int i6, long j2);

    private native void nativeOnDecodedFrameFailed(long j, int i);

    private native void nativeOnDecodedFrameWithSurface(long j, long j2);

    private native void nativeOnFrameAvailable(long j, long j2);

    private native void nativeOnInputBufferAvailable(long j);

    private native void nativeOnOutputBufferAvailable(long j);

    private void onMediaCodecError(MediaCodec mediaCodec, MediaCodec$CodecException mediaCodec$CodecException) {
        MediaCodec mediaCodec2 = this.mMediaCodec;
        String str = this.mTAG;
        if (mediaCodec != mediaCodec2) {
            LiteavLog.w(str, "onMediaCodecOutputBufferAvailable: MediaCodec changed.");
            return;
        }
        LiteavLog.e(str, "onMediaCodecError: " + getExceptionInfo(mediaCodec$CodecException), mediaCodec$CodecException);
        handleDecoderError(21);
    }

    private void onMediaCodecInputBufferAvailable(MediaCodec mediaCodec, int i) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecInputBufferAvailable: MediaCodec changed.");
            return;
        }
        this.mInputBufferQueue.offer(Integer.valueOf(i));
        long j = this.mNativeVideoDecoderImplAndroid;
        if (j != 0) {
            nativeOnInputBufferAvailable(j);
        }
    }

    private void onMediaCodecOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        if (mediaCodec != this.mMediaCodec) {
            LiteavLog.w(this.mTAG, "onMediaCodecOutputBufferAvailable: MediaCodec changed.");
            return;
        }
        this.mOutputBufferQueue.offer(new Pair<>(Integer.valueOf(i), mediaCodec$BufferInfo));
        long j = this.mNativeVideoDecoderImplAndroid;
        if (j != 0) {
            nativeOnOutputBufferAvailable(j);
        }
    }

    private void onMediaCodecOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        MediaCodec mediaCodec2 = this.mMediaCodec;
        String str = this.mTAG;
        if (mediaCodec != mediaCodec2) {
            LiteavLog.w(str, "onMediaCodecOutputFormatChanged: MediaCodec changed.");
        } else {
            LiteavLog.i(str, "onMediaCodecOutputFormatChanged: ".concat(String.valueOf(mediaFormat)));
        }
    }

    private void outputFormatChange() {
        LiteavLog.i(this.mTAG, "decode output format changed: ".concat(String.valueOf(this.mMediaCodec.getOutputFormat())));
    }

    private void setCallback(MediaCodec mediaCodec) {
        HardwareVideoDecoder2$1 hardwareVideoDecoder2$1 = new HardwareVideoDecoder2$1(this);
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            mediaCodec.setCallback(hardwareVideoDecoder2$1);
        } else {
            mediaCodec.setCallback(hardwareVideoDecoder2$1, new Handler(Looper.myLooper()));
        }
    }

    private int startInternal() {
        Surface surface;
        int i;
        try {
            String str = this.mIsHevc ? "video/hevc" : "video/avc";
            MediaCodec mediaCodecCreateMediaCodecInternal = createMediaCodecInternal(this.mUseSoftwareDecoder, str);
            this.mMediaCodec = mediaCodecCreateMediaCodecInternal;
            MediaCodecInfo$CodecCapabilities capabilitiesForType = mediaCodecCreateMediaCodecInternal.getCodecInfo().getCapabilitiesForType(str);
            int i2 = this.mCodedWidth;
            if (i2 > 0 && (i = this.mCodedHeight) > 0 && !isResolutionSupported(capabilitiesForType, i2, i)) {
                return 6;
            }
            com.tencent.liteav.videobase.utils.b bVar = new com.tencent.liteav.videobase.utils.b();
            bVar.c = str;
            bVar.a = this.mCodedWidth;
            bVar.b = this.mCodedHeight;
            bVar.e = capabilitiesForType;
            bVar.d = this.mIsRealTime;
            MediaFormat mediaFormatA = bVar.a();
            if (this.mUseByteBuffer) {
                int supportedByteBufferColorFormat = getSupportedByteBufferColorFormat(capabilitiesForType);
                if (supportedByteBufferColorFormat == 0) {
                    return 8;
                }
                mediaFormatA.setInteger("color-format", supportedByteBufferColorFormat);
            }
            if (this.mUseAsyncMode) {
                setCallback(this.mMediaCodec);
            }
            LiteavLog.i(this.mTAG, "Start with media format: ".concat(String.valueOf(mediaFormatA)));
            if (this.mUseByteBuffer) {
                surface = null;
            } else {
                surface = this.mExternalSurface;
                if (surface == null) {
                    surface = this.mOutputSurface;
                }
            }
            if (!configureDecoder(this.mMediaCodec, mediaFormatA, surface)) {
                return 3;
            }
            this.mIsStarted = true;
            return 0;
        } catch (Throwable th) {
            LiteavLog.e(this.mTAG, "Start MediaCodec failed: " + getExceptionInfo(th), th);
            return 3;
        }
    }

    private void uninitializeSurface() {
        LiteavLog.i(this.mTAG, "Uninitialize surface");
        synchronized (this) {
            try {
                Surface surface = this.mOutputSurface;
                if (surface != null) {
                    surface.release();
                    this.mOutputSurface = null;
                }
                SurfaceTexture surfaceTexture = this.mSurfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.mSurfaceTexture = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public MediaCodec createMediaCodecInternal(boolean z, String str) throws IOException {
        if (!z) {
            return MediaCodec.createDecoderByType(str);
        }
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
            if (!mediaCodecInfo.isEncoder()) {
                for (String str2 : supportedTypes) {
                    if (str2.contains(str) && MediaCodecAbility.isSoftOnlyDecoder(mediaCodecInfo)) {
                        LiteavLog.i(this.mTAG, "Use soft only decoder:%s", mediaCodecInfo.getName());
                        return MediaCodec.createByCodecName(mediaCodecInfo.getName());
                    }
                }
            }
        }
        return MediaCodec.createDecoderByType(str);
    }

    public boolean decodeFrame(EncodedVideoFrame encodedVideoFrame) {
        if (encodedVideoFrame == null) {
            return true;
        }
        try {
            if (this.mMediaCodec == null) {
                LiteavLog.w(this.mTAG, "MediaCodec is stopped.");
                encodedVideoFrame.release();
                return false;
            }
            boolean zFeedDataToMediaCodec = feedDataToMediaCodec(encodedVideoFrame);
            encodedVideoFrame.release();
            return zFeedDataToMediaCodec;
        } catch (Throwable th) {
            try {
                LiteavLog.e(this.mTAG, "Feed data failed: " + getExceptionInfo(th), th);
                handleDecoderError(getDecoderErrorNO(th));
                return false;
            } finally {
                encodedVideoFrame.release();
            }
        }
    }

    public int drainDecodedFrame() {
        try {
            return this.mUseAsyncMode ? drainDecodedFrameAsyncMode() : drainDecodedFrameSyncMode();
        } catch (Throwable th) {
            LiteavLog.e(this.mTAG, "Drain frame failed: " + getExceptionInfo(th), th);
            handleDecoderError(getDecoderErrorNO(th));
            return -1;
        }
    }

    public void enableVuiModify(boolean z) {
        if (this.mEnableLimitMaxDecFrameBufferingInH264Sps != z) {
            LiteavLog.i(this.mTAG, "Enable VUI modify: ".concat(String.valueOf(z)));
            this.mEnableLimitMaxDecFrameBufferingInH264Sps = z;
        }
    }

    public int getValidInputBufferCount() {
        return this.mInputBufferQueue.size();
    }

    public int getValidOutputBufferCount() {
        return this.mOutputBufferQueue.size();
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            SurfaceTexture surfaceTexture2 = this.mSurfaceTexture;
            if (surfaceTexture2 != null && surfaceTexture2 == surfaceTexture) {
                long j = this.mLastPresentationTimeUs / 1000;
                long j2 = this.mNativeVideoDecoderImplAndroid;
                if (j2 != 0) {
                    nativeOnFrameAvailable(j2, j);
                }
            }
        }
    }

    public void resetNativeHandle() {
        this.mNativeVideoDecoderImplAndroid = 0L;
    }

    public int start(int i) {
        if (this.mIsStarted) {
            return 0;
        }
        LiteavLog.i(this.mTAG, "Start: texture_id = %d", Integer.valueOf(i));
        if (!this.mUseByteBuffer && !initializeSurface(i)) {
            return 5;
        }
        int iStart = start();
        if (iStart != 0) {
            uninitializeSurface();
        }
        return iStart;
    }

    public void stop() {
        LiteavLog.i(this.mTAG, "stop");
        if (this.mIsStarted) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
            uninitializeSurface();
            this.mIsStarted = false;
            this.mExternalSurface = null;
        }
    }

    public float[] updateTexImage() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture == null) {
            return null;
        }
        try {
            float[] fArr = new float[16];
            surfaceTexture.updateTexImage();
            this.mSurfaceTexture.getTransformMatrix(fArr);
            return fArr;
        } catch (Throwable th) {
            LiteavLog.w(this.mThrottlers.a("updateImage"), this.mTAG, "updateTexImage exception: ".concat(String.valueOf(th)), new Object[0]);
            return null;
        }
    }

    public int start(Surface surface) {
        if (this.mIsStarted) {
            return 0;
        }
        LiteavLog.i(this.mTAG, "Start with surface ".concat(String.valueOf(surface)));
        if (surface == null) {
            return 20;
        }
        this.mExternalSurface = surface;
        return start();
    }

    private int start() {
        int iStartInternal = startInternal();
        if (iStartInternal != 0 && this.mIsRealTime) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
            this.mIsRealTime = false;
            iStartInternal = startInternal();
        }
        if (iStartInternal != 0) {
            destroyMediaCodec(this.mMediaCodec);
            this.mMediaCodec = null;
        }
        return iStartInternal;
    }
}
