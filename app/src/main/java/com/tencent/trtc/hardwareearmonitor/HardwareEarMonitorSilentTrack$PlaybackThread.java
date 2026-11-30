package com.tencent.trtc.hardwareearmonitor;

import android.media.AudioTrack;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HardwareEarMonitorSilentTrack$PlaybackThread extends Thread {
    private boolean isStop = false;
    final /* synthetic */ HardwareEarMonitorSilentTrack this$0;

    public HardwareEarMonitorSilentTrack$PlaybackThread(HardwareEarMonitorSilentTrack hardwareEarMonitorSilentTrack) {
        this.this$0 = hardwareEarMonitorSilentTrack;
    }

    public synchronized void closeThread() {
        this.isStop = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int minBufferSize = AudioTrack.getMinBufferSize(48000, HardwareEarMonitorSilentTrack.access$000(this.this$0), HardwareEarMonitorSilentTrack.access$100(this.this$0));
        AudioTrack audioTrack = new AudioTrack(3, 48000, HardwareEarMonitorSilentTrack.access$000(this.this$0), HardwareEarMonitorSilentTrack.access$100(this.this$0), minBufferSize, 1);
        if (audioTrack.getState() == 1) {
            audioTrack.play();
            byte[] bArr = new byte[minBufferSize];
            for (int i = 0; i < minBufferSize; i++) {
                bArr[i] = 0;
            }
            while (!this.isStop && !isInterrupted()) {
                try {
                    audioTrack.write(bArr, 0, minBufferSize);
                } catch (Throwable th) {
                    LiteavLog.e("HardwareEarMonitorSilentTrack", "audioTrack write,Throwable ex : %s", th.getMessage());
                }
            }
            audioTrack.stop();
            audioTrack.flush();
        }
        audioTrack.release();
    }
}
