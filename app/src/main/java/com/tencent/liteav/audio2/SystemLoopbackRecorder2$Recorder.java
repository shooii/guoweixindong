package com.tencent.liteav.audio2;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioFormat$Builder;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioPlaybackCaptureConfiguration$Builder;
import android.media.AudioRecord;
import android.media.AudioRecord$Builder;
import android.media.projection.MediaProjection;
import android.os.Process;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SystemLoopbackRecorder2$Recorder {
    private AudioRecord a;
    private AudioManager b;

    public SystemLoopbackRecorder2$Recorder() {
        Context applicationContext = ContextUtils.getApplicationContext();
        ContextUtils.getApplicationContext();
        this.b = (AudioManager) applicationContext.getSystemService("audio");
    }

    private static AudioRecord a(MediaProjection mediaProjection, int i, int i2, int i3) {
        AudioPlaybackCaptureConfiguration$Builder audioPlaybackCaptureConfiguration$Builder = new AudioPlaybackCaptureConfiguration$Builder(mediaProjection);
        audioPlaybackCaptureConfiguration$Builder.addMatchingUsage(1);
        audioPlaybackCaptureConfiguration$Builder.addMatchingUsage(14);
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = audioPlaybackCaptureConfiguration$Builder.build();
        if (audioPlaybackCaptureConfigurationBuild == null) {
            return null;
        }
        int i4 = i2 == 1 ? 16 : 12;
        AudioFormat audioFormatBuild = new AudioFormat$Builder().setEncoding(2).setSampleRate(i).setChannelMask(i4).build();
        int minBufferSize = AudioRecord.getMinBufferSize(i, i4, 2);
        AudioRecord audioRecordBuild = null;
        for (int i5 = 1; i5 <= 2 && audioRecordBuild == null; i5++) {
            int i6 = minBufferSize * i5;
            if (i6 >= i3 * 4 || i5 >= 2) {
                try {
                    audioRecordBuild = new AudioRecord$Builder().setAudioFormat(audioFormatBuild).setBufferSizeInBytes(i6).setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).build();
                    if (audioRecordBuild.getState() != 1) {
                        Log.e("SystemLoopbackRecorder2", "Audio record state error", new Object[0]);
                        a(audioRecordBuild);
                        audioRecordBuild = null;
                    } else {
                        audioRecordBuild.startRecording();
                        Log.i("SystemLoopbackRecorder2", "Create audio record success", new Object[0]);
                    }
                } catch (Throwable th) {
                    Log.w("SystemLoopbackRecorder2", "Create record error " + th.getMessage(), new Object[0]);
                    a(audioRecordBuild);
                }
            }
        }
        return audioRecordBuild;
    }

    public int read(ByteBuffer byteBuffer, int i) {
        if (this.a == null) {
            return -1;
        }
        byteBuffer.position(0);
        int i2 = this.a.read(byteBuffer, i);
        if (i2 > 0) {
            return i2;
        }
        Log.e("SystemLoopbackRecorder2", "Read failed ".concat(String.valueOf(i2)), new Object[0]);
        return -1;
    }

    public int startRecording(MediaProjection mediaProjection, int i, int i2, int i3, int i4) {
        if (i4 == 0) {
            try {
                AudioManager audioManager = this.b;
                if (audioManager != null) {
                    audioManager.setAllowedCapturePolicy(3);
                }
            } catch (Throwable th) {
                Log.e("SystemLoopbackRecorder2", "ForbidCaptureAudioFromCurrentApp error " + th.getMessage(), new Object[0]);
            }
        }
        AudioManager audioManager2 = this.b;
        int mode = audioManager2 != null ? audioManager2.getMode() : 0;
        a(0);
        this.a = a(mediaProjection, i, i2, i3);
        a(mode);
        if (this.a == null) {
            return -1;
        }
        Process.setThreadPriority(-19);
        return 0;
    }

    public void stopRecording() {
        a(this.a);
        this.a = null;
    }

    private static void a(AudioRecord audioRecord) {
        if (audioRecord == null) {
            return;
        }
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
            audioRecord.release();
        } catch (Throwable th) {
            Log.e("SystemLoopbackRecorder2", "Destroy AudioRecord failed." + th.getMessage(), new Object[0]);
        }
    }

    private void a(int i) {
        try {
            AudioManager audioManager = this.b;
            if (audioManager != null) {
                audioManager.setMode(i);
            }
        } catch (Throwable th) {
            Log.e("SystemLoopbackRecorder2", "Set audio mode exception " + th.getMessage(), new Object[0]);
        }
    }
}
