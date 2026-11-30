package com.tencent.trtc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Handler;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.TimeUtil;
import com.tencent.liteav.beauty.TXBeautyManager;
import com.tencent.liteav.device.TXDeviceManager;
import com.tencent.liteav.transcriber.AITranscriberManager;
import com.tencent.liteav.trtc.TRTCCloudImpl;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class TRTCCloud extends DeprecatedTRTCCloud {
    private static volatile TRTCCloud$a mTXLogListener;
    static WeakReference<TRTCCloud> sInstance;

    public static void destroySharedInstance() {
        TRTCCloudImpl.a();
    }

    public static long generateCustomPTS() {
        return TimeUtil.a();
    }

    public static String getSDKVersion() {
        return CommonUtil.getSDKVersionStr();
    }

    public static void setConsoleEnabled(boolean z) {
        TRTCCloudImpl.a(z);
    }

    public static void setLogCompressEnabled(boolean z) {
        TRTCCloudImpl.b(z);
    }

    public static void setLogDirPath(String str) {
        TRTCCloudImpl.a(str);
    }

    public static void setLogLevel(int i) {
        TRTCCloudImpl.a(i);
    }

    public static void setLogListener(TRTCCloudListener$TRTCLogListener tRTCCloudListener$TRTCLogListener) {
        if (mTXLogListener != null) {
            mTXLogListener.a = null;
        }
        if (tRTCCloudListener$TRTCLogListener != null) {
            TRTCCloud$a tRTCCloud$a = new TRTCCloud$a();
            mTXLogListener = tRTCCloud$a;
            tRTCCloud$a.a = tRTCCloudListener$TRTCLogListener;
        } else {
            mTXLogListener = null;
        }
        LiteavLog.setCallback(mTXLogListener);
        LiteavLog.nativeSetLogCallbackEnabled(mTXLogListener != null);
    }

    public static TRTCCloud sharedInstance(Context context) {
        return TRTCCloudImpl.a(context);
    }

    public abstract void ConnectOtherRoom(String str);

    public abstract void DisconnectOtherRoom();

    public abstract void addListener(TRTCCloudListener tRTCCloudListener);

    public abstract String callExperimentalAPI(String str);

    public abstract TRTCCloud createSubCloud();

    public abstract void destroySubCloud(TRTCCloud tRTCCloud);

    public abstract void enable3DSpatialAudioEffect(boolean z);

    public abstract void enableAudioVolumeEvaluation(boolean z, TRTCCloudDef$TRTCAudioVolumeEvaluateParams tRTCCloudDef$TRTCAudioVolumeEvaluateParams);

    public abstract void enableCustomAudioCapture(boolean z);

    public abstract void enableCustomAudioRendering(boolean z);

    public abstract void enableCustomVideoCapture(int i, boolean z);

    public abstract int enableEncSmallVideoStream(boolean z, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam);

    public abstract void enableMixExternalAudioFrame(boolean z, boolean z2);

    public abstract int enablePayloadPrivateEncryption(boolean z, TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig);

    public abstract void enterRoom(TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams, int i);

    public abstract void exitRoom();

    public abstract AITranscriberManager getAITranscriberManager();

    public abstract int getAudioCaptureVolume();

    public abstract TXAudioEffectManager getAudioEffectManager();

    public abstract int getAudioPlayoutVolume();

    public abstract TXBeautyManager getBeautyManager();

    public abstract void getCustomAudioRenderingFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame);

    public abstract TXDeviceManager getDeviceManager();

    public abstract int mixExternalAudioFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame);

    public abstract void muteAllRemoteAudio(boolean z);

    public abstract void muteAllRemoteVideoStreams(boolean z);

    public abstract void muteLocalAudio(boolean z);

    public abstract void muteLocalVideo(int i, boolean z);

    public abstract void muteRemoteAudio(String str, boolean z);

    public abstract void muteRemoteVideoStream(String str, int i, boolean z);

    public abstract void pauseScreenCapture();

    public abstract void removeListener(TRTCCloudListener tRTCCloudListener);

    public abstract void resumeScreenCapture();

    public abstract void sendCustomAudioData(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame);

    public abstract boolean sendCustomCmdMsg(int i, byte[] bArr, boolean z, boolean z2);

    public abstract void sendCustomVideoData(int i, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame);

    public abstract boolean sendSEIMsg(byte[] bArr, int i);

    public abstract void set3DSpatialReceivingRange(String str, int i);

    public abstract void setAudioCaptureVolume(int i);

    public abstract void setAudioFrameListener(TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener);

    public abstract void setAudioPlayoutVolume(int i);

    public abstract void setAudioRoute(int i);

    public abstract int setCapturedAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat);

    public abstract void setDebugViewMargin(String str, TRTCCloud$TRTCViewMargin tRTCCloud$TRTCViewMargin);

    public abstract void setDefaultStreamRecvMode(boolean z, boolean z2);

    public abstract void setGravitySensorAdaptiveMode(int i);

    public abstract void setListenerHandler(Handler handler);

    public abstract int setLocalProcessedAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat);

    public abstract void setLocalRenderParams(TRTCCloudDef$TRTCRenderParams tRTCCloudDef$TRTCRenderParams);

    public abstract int setLocalVideoProcessListener(int i, int i2, TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener);

    public abstract int setLocalVideoRenderListener(int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener);

    public abstract void setMixExternalAudioVolume(int i, int i2);

    public abstract int setMixedPlayAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat);

    public abstract void setNetworkQosParam(TRTCCloudDef$TRTCNetworkQosParam tRTCCloudDef$TRTCNetworkQosParam);

    public abstract void setPerspectiveCorrectionPoints(String str, PointF[] pointFArr, PointF[] pointFArr2);

    public abstract void setRemoteAudioParallelParams(TRTCCloudDef$TRTCAudioParallelParams tRTCCloudDef$TRTCAudioParallelParams);

    public abstract void setRemoteAudioVolume(String str, int i);

    public abstract void setRemoteRenderParams(String str, int i, TRTCCloudDef$TRTCRenderParams tRTCCloudDef$TRTCRenderParams);

    public abstract int setRemoteVideoRenderListener(String str, int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener);

    public abstract int setRemoteVideoStreamType(String str, int i);

    public abstract void setSubStreamEncoderParam(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam);

    public abstract void setSystemAudioLoopbackVolume(int i);

    public abstract void setVideoEncoderParam(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam);

    public abstract void setVideoMuteImage(Bitmap bitmap, int i);

    public abstract void setWatermark(Bitmap bitmap, int i, float f, float f2, float f3);

    public abstract void showDebugView(int i);

    public abstract void snapshotVideo(String str, int i, int i2, TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener);

    public abstract int startAudioRecording(TRTCCloudDef$TRTCAudioRecordingParams tRTCCloudDef$TRTCAudioRecordingParams);

    public abstract void startLocalAudio(int i);

    public abstract void startLocalPreview(boolean z, TXCloudVideoView tXCloudVideoView);

    public abstract void startLocalRecording(TRTCCloudDef$TRTCLocalRecordingParams tRTCCloudDef$TRTCLocalRecordingParams);

    public abstract void startPublishMediaStream(TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig);

    public abstract void startRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView);

    public abstract void startScreenCapture(int i, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams);

    public abstract int startSpeedTest(TRTCCloudDef$TRTCSpeedTestParams tRTCCloudDef$TRTCSpeedTestParams);

    public abstract void startSystemAudioLoopback();

    public abstract void stopAllRemoteView();

    public abstract void stopAudioRecording();

    public abstract void stopLocalAudio();

    public abstract void stopLocalPreview();

    public abstract void stopLocalRecording();

    public abstract void stopPublishMediaStream(String str);

    public abstract void stopRemoteView(String str, int i);

    public abstract void stopScreenCapture();

    public abstract void stopSpeedTest();

    public abstract void stopSystemAudioLoopback();

    public abstract void switchRole(int i);

    public abstract void switchRole(int i, String str);

    public abstract void switchRoom(TRTCCloudDef$TRTCSwitchRoomConfig tRTCCloudDef$TRTCSwitchRoomConfig);

    public abstract void updateLocalView(TXCloudVideoView tXCloudVideoView);

    public abstract void updateOtherRoomForwardMode(String str);

    public abstract void updatePublishMediaStream(String str, TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig);

    public abstract void updateRemote3DSpatialPosition(String str, int[] iArr);

    public abstract void updateRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView);

    public abstract void updateSelf3DSpatialPosition(int[] iArr, float[] fArr, float[] fArr2, float[] fArr3);
}
