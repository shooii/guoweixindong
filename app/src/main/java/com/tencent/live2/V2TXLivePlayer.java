package com.tencent.live2;

import android.view.SurfaceView;
import android.view.TextureView;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class V2TXLivePlayer {
    public abstract int enableObserveAudioFrame(boolean z);

    public abstract int enableObserveVideoFrame(boolean z, V2TXLiveDef$V2TXLivePixelFormat v2TXLiveDef$V2TXLivePixelFormat, V2TXLiveDef$V2TXLiveBufferType v2TXLiveDef$V2TXLiveBufferType);

    public abstract int enableReceiveSeiMessage(boolean z, int i);

    public abstract int enableVolumeEvaluation(int i);

    public abstract ArrayList<V2TXLiveDef$V2TXLiveStreamInfo> getStreamList();

    public abstract int isPlaying();

    public abstract int pauseAudio();

    public abstract int pauseVideo();

    public abstract int resumeAudio();

    public abstract int resumeVideo();

    public abstract int setCacheParams(float f, float f2);

    public abstract void setObserver(V2TXLivePlayerObserver v2TXLivePlayerObserver);

    public abstract int setPlayoutVolume(int i);

    public abstract int setProperty(String str, Object obj);

    public abstract int setRenderFillMode(V2TXLiveDef$V2TXLiveFillMode v2TXLiveDef$V2TXLiveFillMode);

    public abstract int setRenderMirrorMode(boolean z);

    public abstract int setRenderRotation(V2TXLiveDef$V2TXLiveRotation v2TXLiveDef$V2TXLiveRotation);

    public abstract int setRenderView(SurfaceView surfaceView);

    public abstract int setRenderView(TextureView textureView);

    public abstract int setRenderView(TXCloudVideoView tXCloudVideoView);

    public abstract void showDebugView(boolean z);

    public abstract int snapshot();

    public abstract int startLivePlay(String str);

    public abstract int startLocalRecording(V2TXLiveDef$V2TXLiveLocalRecordingParams v2TXLiveDef$V2TXLiveLocalRecordingParams);

    public abstract void stopLocalRecording();

    public abstract int stopPlay();

    public abstract int switchStream(String str);
}
