package com.tencent.liteav.audio2;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::audio")
public class LiteavAudioTrack3 {
    private static final int DEFAULT_LATENCY_MS = 160;
    private static final int HARDWARE_LATENCY_MS = 20;
    private static final long LATENCY_THRESHOLD_MS = 1000;
    private static final long NANOS_PER_MS = 1000000;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final String TAG = "LiteavAudioTrack3";
    private AudioTrack mAudioTrack;
    private byte[] mPlayBuffer;
    private int mSampleRate = 0;
    private int mBufferSize = 0;
    private int mSystemOSVersion = 0;
    private int mWriteFrameIndex = 0;
    private int mBytesPerFrame = 0;

    private AudioTrack createStartedAudioTrack(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        AudioTrack audioTrack;
        try {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            try {
                audioTrack = new AudioTrack(i8, i5, i6, 2, i7, 1);
                try {
                    if (audioTrack.getState() != 1) {
                        throw new RuntimeException("AudioTrack is not initialized.");
                    }
                    this.mWriteFrameIndex = 0;
                    audioTrack.play();
                    Log.i(TAG, "create AudioTrack success. sampleRate: %d, channelConfig: %d, bufferSize: %d, streamType: %s", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), streamTypeToString(i8));
                    return audioTrack;
                } catch (Throwable unused) {
                    Log.w(TAG, "create AudioTrack failed. sampleRate: %d, channelConfig: %d, bufferSize: %d, streamType: %s", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), streamTypeToString(i8));
                    destroyAudioTrack(audioTrack);
                    return null;
                }
            } catch (Throwable unused2) {
                audioTrack = null;
                Log.w(TAG, "create AudioTrack failed. sampleRate: %d, channelConfig: %d, bufferSize: %d, streamType: %s", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), streamTypeToString(i8));
                destroyAudioTrack(audioTrack);
                return null;
            }
        } catch (Throwable unused3) {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
    }

    private void destroyAudioTrack(AudioTrack audioTrack) {
        if (audioTrack == null) {
            return;
        }
        try {
            if (audioTrack.getPlayState() == 3) {
                audioTrack.stop();
                audioTrack.flush();
            }
            audioTrack.release();
        } catch (Throwable th) {
            Log.e(TAG, "stop AudioTrack failed.", th);
        }
    }

    private int getLatencyByTimestamp() {
        AudioTimestamp audioTimestamp = new AudioTimestamp();
        if (this.mAudioTrack.getTimestamp(audioTimestamp)) {
            int iLengthBytesToNano = ((int) (((audioTimestamp.nanoTime + lengthBytesToNano(((long) this.mWriteFrameIndex) - audioTimestamp.framePosition)) - System.nanoTime()) / 1000000)) + 20;
            return (iLengthBytesToNano <= 0 || ((long) iLengthBytesToNano) >= 1000) ? DEFAULT_LATENCY_MS : iLengthBytesToNano;
        }
        Log.w(TAG, "fail to get AudioTrack timestamp", new Object[0]);
        return DEFAULT_LATENCY_MS;
    }

    private long lengthBytesToNano(long j) {
        return (j * NANOS_PER_SECOND) / ((long) this.mSampleRate);
    }

    private static String streamTypeToString(int i) {
        if (i == 0) {
            return "STREAM_VOICE_CALL";
        }
        if (i == 1) {
            return "STREAM_SYSTEM";
        }
        if (i == 2) {
            return "STREAM_RING";
        }
        if (i == 3) {
            return "STREAM_MUSIC";
        }
        if (i != 4) {
            return i != 5 ? "STREAM_INVALID" : "STREAM_NOTIFICATION";
        }
        return "STREAM_ALARM";
    }

    public int getBufferSize() {
        return this.mBufferSize;
    }

    public int getPlayoutLatencyMs() {
        if (this.mAudioTrack == null || this.mSystemOSVersion < 23) {
            return DEFAULT_LATENCY_MS;
        }
        try {
            return getLatencyByTimestamp();
        } catch (Throwable th) {
            Log.w(TAG, "get latency exception " + th.getMessage(), new Object[0]);
            return DEFAULT_LATENCY_MS;
        }
    }

    public int getUnderrunCount() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null) {
            return 0;
        }
        try {
            if (this.mSystemOSVersion >= 24) {
                return audioTrack.getUnderrunCount();
            }
            return 0;
        } catch (Throwable th) {
            Log.w(TAG, "get under run count exception " + th.getMessage(), new Object[0]);
            return 0;
        }
    }

    public int startPlayout(int i, int i2, int i3, int i4) {
        this.mBytesPerFrame = i3 * 2;
        this.mSampleRate = i2;
        int i5 = i3 == 1 ? 4 : 12;
        int minBufferSize = AudioTrack.getMinBufferSize(i2, i5, 2);
        if (minBufferSize <= 0) {
            Log.e(TAG, "AudioTrack.getMinBufferSize return error: ".concat(String.valueOf(minBufferSize)), new Object[0]);
            return -2;
        }
        int[] iArr = {i, 0, 3, 1};
        for (int i6 = 0; i6 < 4 && this.mAudioTrack == null; i6++) {
            int i7 = iArr[i6];
            for (int i8 = 1; i8 <= 2 && this.mAudioTrack == null; i8++) {
                int i9 = minBufferSize * i8;
                this.mBufferSize = i9;
                if (i9 >= i4 * 4 || i8 >= 2) {
                    this.mAudioTrack = createStartedAudioTrack(i2, i5, i9, i7);
                }
            }
        }
        if (this.mAudioTrack == null) {
            return -1;
        }
        this.mSystemOSVersion = LiteavSystemInfo.getSystemOSVersionInt();
        Process.setThreadPriority(-19);
        return 0;
    }

    public void stopPlayout() {
        destroyAudioTrack(this.mAudioTrack);
        this.mAudioTrack = null;
    }

    public int write(ByteBuffer byteBuffer, int i, int i2) {
        int iWrite;
        if (this.mAudioTrack == null) {
            return -1;
        }
        byteBuffer.position(i);
        if (this.mSystemOSVersion >= 21) {
            iWrite = this.mAudioTrack.write(byteBuffer, i2, 1);
        } else {
            byte[] bArr = this.mPlayBuffer;
            if (bArr == null || bArr.length < i2) {
                bArr = new byte[i2];
                this.mPlayBuffer = bArr;
            }
            byteBuffer.get(bArr, 0, i2);
            iWrite = this.mAudioTrack.write(this.mPlayBuffer, 0, i2);
        }
        if (iWrite < 0) {
            Log.e(TAG, "write audio data to AudioTrack failed. ".concat(String.valueOf(iWrite)), new Object[0]);
            return -1;
        }
        this.mWriteFrameIndex += iWrite / this.mBytesPerFrame;
        return iWrite;
    }
}
