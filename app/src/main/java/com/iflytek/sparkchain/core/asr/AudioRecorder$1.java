package com.iflytek.sparkchain.core.asr;

import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioRecorder$1 implements Runnable {
    final /* synthetic */ AudioRecorder this$0;

    public AudioRecorder$1(AudioRecorder audioRecorder) {
        this.this$0 = audioRecorder;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                if (AudioRecorder.access$000(this.this$0) != null) {
                    Process.setThreadPriority(-19);
                    byte[] bArr = new byte[AudioRecorder.access$100(this.this$0)];
                    int state = AudioRecorder.access$000(this.this$0).getState();
                    AudioRecorder audioRecorder = this.this$0;
                    if (state != 1) {
                        audioRecorder.stopRecord();
                        if (AudioRecorder.access$000(this.this$0) != null) {
                            AudioRecorder.access$000(this.this$0).stop();
                            AudioRecorder.access$000(this.this$0).release();
                            AudioRecorder.access$002(this.this$0, null);
                            return;
                        }
                        return;
                    }
                    AudioRecorder.access$000(audioRecorder).startRecording();
                    while (AudioRecorder.access$200(this.this$0).get()) {
                        synchronized (this) {
                            try {
                                if (AudioRecorder.access$000(this.this$0) != null) {
                                    int i = AudioRecorder.access$000(this.this$0).read(bArr, 0, AudioRecorder.access$100(this.this$0));
                                    if (i != -3 && i != -2) {
                                        if (i != 0 && i != -1 && AudioRecorder.access$200(this.this$0).get()) {
                                            int i2 = i / 2;
                                            double d = 0.0d;
                                            for (int i3 = 0; i3 < i; i3 += 2) {
                                                double d2 = (short) ((bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8));
                                                d += d2 * d2;
                                            }
                                            double dSqrt = Math.sqrt(d / ((double) i2));
                                            double dLog10 = dSqrt > 1.0E-10d ? Math.log10(dSqrt / 32767.0d) * 20.0d : -120.0d;
                                            AudioRecorder.access$300(this.this$0).onAudioVolume(dLog10, dLog10 > -60.0d ? (int) Math.min(9.0d, Math.max(0.0d, ((60.0d + dLog10) * 9.0d) / 40.0d)) : 0);
                                            AudioRecorder.access$300(this.this$0).onAudioData(bArr, i);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                if (AudioRecorder.access$000(this.this$0) == null) {
                    return;
                }
            } catch (Exception e) {
                Log.w("AudioRecorder", "录音异常:" + e.toString());
                e.printStackTrace();
                if (AudioRecorder.access$000(this.this$0) == null) {
                    return;
                }
            }
            AudioRecorder.access$000(this.this$0).stop();
            AudioRecorder.access$000(this.this$0).release();
            AudioRecorder.access$002(this.this$0, null);
        } catch (Throwable th2) {
            if (AudioRecorder.access$000(this.this$0) != null) {
                AudioRecorder.access$000(this.this$0).stop();
                AudioRecorder.access$000(this.this$0).release();
                AudioRecorder.access$002(this.this$0, null);
            }
            throw th2;
        }
    }
}
