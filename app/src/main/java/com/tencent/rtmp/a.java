package com.tencent.rtmp;

import android.view.Surface;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon$ITXVideoRecordListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface a {
    void callExperimentalAPI(String str);

    void enableAudioVolumeEvaluation(int i);

    boolean enableHardwareDecode(boolean z);

    long getCurrentRenderPts();

    boolean isPlaying();

    void pause();

    void resume();

    void setAudioRawDataListener(TXLivePlayer$ITXAudioRawDataListener tXLivePlayer$ITXAudioRawDataListener);

    void setAudioRoute(int i);

    void setAudioVolumeEvaluationListener(TXLivePlayer$ITXAudioVolumeEvaluationListener tXLivePlayer$ITXAudioVolumeEvaluationListener);

    void setConfig(TXLivePlayConfig tXLivePlayConfig);

    void setMute(boolean z);

    void setPlayListener(ITXLivePlayListener iTXLivePlayListener);

    void setPlayerView(TXCloudVideoView tXCloudVideoView);

    void setRenderMode(int i);

    void setRenderRotation(int i);

    void setSurface(Surface surface);

    void setSurfaceSize(int i, int i2);

    void setVideoRawDataListener(TXLivePlayer$ITXVideoRawDataListener tXLivePlayer$ITXVideoRawDataListener);

    void setVideoRecordListener(TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener);

    int setVideoRenderListener(TXLivePlayer$ITXLivePlayVideoRenderListener tXLivePlayer$ITXLivePlayVideoRenderListener, Object obj);

    void setVolume(int i);

    void showDebugView(boolean z);

    void snapshot(TXLivePlayer$ITXSnapshotListener tXLivePlayer$ITXSnapshotListener);

    int startLivePlay(String str, int i);

    int startRecord(int i);

    int stopPlay(boolean z);

    int stopRecord();

    int switchStream(String str);
}
