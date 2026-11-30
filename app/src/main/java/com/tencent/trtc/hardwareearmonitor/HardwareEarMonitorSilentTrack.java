package com.tencent.trtc.hardwareearmonitor;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::extensions")
public class HardwareEarMonitorSilentTrack {
    private static final int DEFAULT_SAMPLE_RATE = 48000;
    private static final String TAG = "HardwareEarMonitorSilentTrack";
    private HardwareEarMonitorSilentTrack$PlaybackThread mPlaybackThread;
    private int mChannelConfig = 12;
    private int mAudioFormat = 2;
    private boolean mIsPlaying = false;

    public static /* synthetic */ int access$000(HardwareEarMonitorSilentTrack hardwareEarMonitorSilentTrack) {
        return hardwareEarMonitorSilentTrack.mChannelConfig;
    }

    public static /* synthetic */ int access$100(HardwareEarMonitorSilentTrack hardwareEarMonitorSilentTrack) {
        return hardwareEarMonitorSilentTrack.mAudioFormat;
    }

    public static HardwareEarMonitorSilentTrack create() {
        return new HardwareEarMonitorSilentTrack();
    }

    public void StartAudioTrack() {
        if (this.mIsPlaying || this.mPlaybackThread != null) {
            return;
        }
        this.mIsPlaying = true;
        HardwareEarMonitorSilentTrack$PlaybackThread hardwareEarMonitorSilentTrack$PlaybackThread = new HardwareEarMonitorSilentTrack$PlaybackThread(this);
        this.mPlaybackThread = hardwareEarMonitorSilentTrack$PlaybackThread;
        hardwareEarMonitorSilentTrack$PlaybackThread.start();
    }

    public void StopAudioTrack() {
        HardwareEarMonitorSilentTrack$PlaybackThread hardwareEarMonitorSilentTrack$PlaybackThread = this.mPlaybackThread;
        if (hardwareEarMonitorSilentTrack$PlaybackThread != null) {
            this.mIsPlaying = false;
            hardwareEarMonitorSilentTrack$PlaybackThread.closeThread();
            try {
                this.mPlaybackThread.join();
            } catch (Throwable th) {
                LiteavLog.e(TAG, "mPlaybackThread join,Throwable ex : %s", th.getMessage());
            }
            this.mPlaybackThread = null;
        }
    }
}
