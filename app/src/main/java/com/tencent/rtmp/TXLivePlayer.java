package com.tencent.rtmp;

import android.content.Context;
import android.view.Surface;
import com.tencent.liteav.base.util.SoLoader;
import com.tencent.liteav.live.TXLivePlayerJni;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon$ITXVideoRecordListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXLivePlayer {
    public static final int PLAY_TYPE_LIVE_FLV = 1;
    public static final int PLAY_TYPE_LIVE_HLS = 7;
    public static final int PLAY_TYPE_LIVE_RTMP = 0;
    public static final int PLAY_TYPE_LIVE_RTMP_ACC = 5;
    public static final String TAG = "TXLivePlayer";
    private a mImpl;

    static {
        SoLoader.loadAllLibraries();
    }

    public TXLivePlayer(Context context) {
        this.mImpl = new TXLivePlayerJni(context);
    }

    public void callExperimentalAPI(String str) {
        this.mImpl.callExperimentalAPI(str);
    }

    public void enableAudioVolumeEvaluation(int i) {
        this.mImpl.enableAudioVolumeEvaluation(i);
    }

    public boolean enableHardwareDecode(boolean z) {
        return this.mImpl.enableHardwareDecode(z);
    }

    public long getCurrentRenderPts() {
        return this.mImpl.getCurrentRenderPts();
    }

    public boolean isPlaying() {
        return this.mImpl.isPlaying();
    }

    public void pause() {
        this.mImpl.pause();
    }

    public void resume() {
        this.mImpl.resume();
    }

    public void setAudioRawDataListener(TXLivePlayer$ITXAudioRawDataListener tXLivePlayer$ITXAudioRawDataListener) {
        this.mImpl.setAudioRawDataListener(tXLivePlayer$ITXAudioRawDataListener);
    }

    public void setAudioRoute(int i) {
        this.mImpl.setAudioRoute(i);
    }

    public void setAudioVolumeEvaluationListener(TXLivePlayer$ITXAudioVolumeEvaluationListener tXLivePlayer$ITXAudioVolumeEvaluationListener) {
        this.mImpl.setAudioVolumeEvaluationListener(tXLivePlayer$ITXAudioVolumeEvaluationListener);
    }

    public void setConfig(TXLivePlayConfig tXLivePlayConfig) {
        this.mImpl.setConfig(tXLivePlayConfig);
    }

    public void setMute(boolean z) {
        this.mImpl.setMute(z);
    }

    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.mImpl.setPlayListener(iTXLivePlayListener);
    }

    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        this.mImpl.setPlayerView(tXCloudVideoView);
    }

    public void setRenderMode(int i) {
        this.mImpl.setRenderMode(i);
    }

    public void setRenderRotation(int i) {
        this.mImpl.setRenderRotation(i);
    }

    public void setSurface(Surface surface) {
        this.mImpl.setSurface(surface);
    }

    public void setSurfaceSize(int i, int i2) {
        this.mImpl.setSurfaceSize(i, i2);
    }

    public void setVideoRawDataListener(TXLivePlayer$ITXVideoRawDataListener tXLivePlayer$ITXVideoRawDataListener) {
        this.mImpl.setVideoRawDataListener(tXLivePlayer$ITXVideoRawDataListener);
    }

    public void setVideoRecordListener(TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener) {
        this.mImpl.setVideoRecordListener(tXRecordCommon$ITXVideoRecordListener);
    }

    public int setVideoRenderListener(TXLivePlayer$ITXLivePlayVideoRenderListener tXLivePlayer$ITXLivePlayVideoRenderListener, Object obj) {
        return this.mImpl.setVideoRenderListener(tXLivePlayer$ITXLivePlayVideoRenderListener, obj);
    }

    public void setVolume(int i) {
        this.mImpl.setVolume(i);
    }

    public void showDebugView(boolean z) {
        this.mImpl.showDebugView(z);
    }

    public void snapshot(TXLivePlayer$ITXSnapshotListener tXLivePlayer$ITXSnapshotListener) {
        this.mImpl.snapshot(tXLivePlayer$ITXSnapshotListener);
    }

    public int startLivePlay(String str, int i) {
        return this.mImpl.startLivePlay(str, i);
    }

    public int startRecord(int i) {
        return this.mImpl.startRecord(i);
    }

    public int stopPlay(boolean z) {
        return this.mImpl.stopPlay(z);
    }

    public int stopRecord() {
        return this.mImpl.stopRecord();
    }

    public int switchStream(String str) {
        return this.mImpl.switchStream(str);
    }

    private TXLivePlayer(Context context, String str) {
        this.mImpl = new TXLivePlayerJni(context, str);
    }
}
