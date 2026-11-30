package com.tencent.liteav.audio2;

import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::audio")
class LiteavAudioRecord3 {
    private static final int DEFAULT_LATENCY_MS = 30;
    private static final int HARDWARE_LATENCY_MS = 20;
    private static final long LATENCY_THRESHOLD_MS = 1000;
    private static final long NANOS_PER_MS = 1000000;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final String TAG = "LiteavAudioRecord3";
    private AudioRecord mAudioRecord;
    private int mSampleRate = 0;
    private int mBufferSize = 0;
    private int mReadFrameIndex = 0;
    private int mBytesPerFrame = 0;
    private int mSystemOSVersion = 0;

    private static String audioSourceToString(int i) {
        switch (i) {
            case 0:
                return "DEFAULT";
            case 1:
                return "MIC";
            case 2:
                return "VOICE_UPLINK";
            case 3:
                return "VOICE_DOWNLINK";
            case 4:
                return "VOICE_CALL";
            case 5:
                return "CAMCORDER";
            case 6:
                return "VOICE_RECOGNITION";
            case 7:
                return "VOICE_COMMUNICATION";
            case 8:
            default:
                return "INVALID";
            case 9:
                return "UNPROCESSED";
            case 10:
                return "VOICE_PERFORMANCE";
        }
    }

    private AudioRecord createStartedAudioRecord(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        AudioRecord audioRecord;
        try {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            try {
                audioRecord = new AudioRecord(i5, i6, i7, 2, i8);
                try {
                    if (audioRecord.getState() != 1) {
                        throw new RuntimeException("AudioRecord is not initialized.");
                    }
                    this.mReadFrameIndex = 0;
                    audioRecord.startRecording();
                    Log.i(TAG, "create AudioRecord success. sampleRate: %d, channelConfig: %d, bufferSize: %d, audio source: %s", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), audioSourceToString(i5));
                    return audioRecord;
                } catch (Throwable unused) {
                    Log.w(TAG, "create AudioRecord failed. source: %s, sampleRate: %d, channelConfig: %d, bufferSize: %d", audioSourceToString(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
                    destroyAudioRecord(audioRecord);
                    return null;
                }
            } catch (Throwable unused2) {
                audioRecord = null;
                Log.w(TAG, "create AudioRecord failed. source: %s, sampleRate: %d, channelConfig: %d, bufferSize: %d", audioSourceToString(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
                destroyAudioRecord(audioRecord);
                return null;
            }
        } catch (Throwable unused3) {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
    }

    private static void destroyAudioRecord(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
            audioRecord.release();
        } catch (Throwable th) {
            Log.e(TAG, "stop AudioRecord failed.", th);
        }
    }

    private int getLatencyByTimestamp() {
        AudioTimestamp audioTimestamp = new AudioTimestamp();
        if (this.mAudioRecord.getTimestamp(audioTimestamp, 0) != 0) {
            Log.w(TAG, "fail to get audio record timestamp", new Object[0]);
            return 30;
        }
        int iNanoTime = (int) ((System.nanoTime() - (audioTimestamp.nanoTime + lengthBytesToNano(((long) this.mReadFrameIndex) - audioTimestamp.framePosition))) / 1000000);
        int i = iNanoTime + 20;
        if (iNanoTime <= 0 || iNanoTime > 1000) {
            return 30;
        }
        return i;
    }

    private long lengthBytesToNano(long j) {
        return (j * NANOS_PER_SECOND) / ((long) this.mSampleRate);
    }

    public int getRecordLatencyMs() {
        if (this.mAudioRecord == null || this.mSystemOSVersion < 24) {
            return 30;
        }
        try {
            return getLatencyByTimestamp();
        } catch (Throwable th) {
            Log.w(TAG, "get latency exception " + th.getMessage(), new Object[0]);
            return 30;
        }
    }

    public int getSessionId() {
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord == null) {
            return -1;
        }
        return audioRecord.getAudioSessionId();
    }

    public int read(ByteBuffer byteBuffer, int i) {
        if (this.mAudioRecord == null) {
            return -1;
        }
        byteBuffer.position(0);
        int i2 = this.mAudioRecord.read(byteBuffer, i);
        if (i2 < 0) {
            Log.e(TAG, "read failed, %d", Integer.valueOf(i2));
            return -1;
        }
        this.mReadFrameIndex += i2 / this.mBytesPerFrame;
        return i2;
    }

    public int startRecording(int i, int i2, int i3, int i4) {
        this.mBytesPerFrame = i3 * 2;
        this.mSampleRate = i2;
        int i5 = i3 == 1 ? 16 : 12;
        int minBufferSize = AudioRecord.getMinBufferSize(i2, i5, 2);
        if (minBufferSize <= 0) {
            Log.e(TAG, "AudioRecord.getMinBufferSize return error: ".concat(String.valueOf(minBufferSize)), new Object[0]);
        }
        int i6 = i3 * i2;
        if (minBufferSize < i6) {
            minBufferSize = i6;
        }
        int[] iArr = {i, 1, 5, 0};
        for (int i7 = 0; i7 < 4 && this.mAudioRecord == null; i7++) {
            int i8 = iArr[i7];
            for (int i9 = 1; i9 <= 2 && this.mAudioRecord == null; i9++) {
                int i10 = minBufferSize * i9;
                this.mBufferSize = i10;
                if (i10 >= i4 * 4 || i9 >= 2) {
                    this.mAudioRecord = createStartedAudioRecord(i8, i2, i5, i10);
                }
            }
        }
        if (this.mAudioRecord == null) {
            return -1;
        }
        this.mSystemOSVersion = LiteavSystemInfo.getSystemOSVersionInt();
        Process.setThreadPriority(-19);
        return 0;
    }

    public void stopRecording() {
        destroyAudioRecord(this.mAudioRecord);
        this.mAudioRecord = null;
    }
}
