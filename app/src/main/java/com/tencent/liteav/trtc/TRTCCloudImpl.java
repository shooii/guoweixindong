package com.tencent.liteav.trtc;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.opengl.GLES20;
import android.os.Handler;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.liteav.audio.TXAudioEffectManager$AudioMusicParam;
import com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver;
import com.tencent.liteav.audio.TXAudioEffectManagerImpl;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.e;
import com.tencent.liteav.base.util.i;
import com.tencent.liteav.beauty.TXBeautyManager;
import com.tencent.liteav.beauty.TXBeautyManagerImpl;
import com.tencent.liteav.device.TXDeviceManager;
import com.tencent.liteav.device.TXDeviceManagerImpl;
import com.tencent.liteav.transcriber.AITranscriberManager;
import com.tencent.liteav.transcriber.AITranscriberManagerImpl;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloud$BGMNotify;
import com.tencent.trtc.TRTCCloud$TRTCViewMargin;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioEffectParam;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioFrameCallbackFormat;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioParallelParams;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioRecordingParams;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioVolumeEvaluateParams;
import com.tencent.trtc.TRTCCloudDef$TRTCLocalRecordingParams;
import com.tencent.trtc.TRTCCloudDef$TRTCNetworkQosParam;
import com.tencent.trtc.TRTCCloudDef$TRTCParams;
import com.tencent.trtc.TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishCDNParam;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishTarget;
import com.tencent.trtc.TRTCCloudDef$TRTCRenderParams;
import com.tencent.trtc.TRTCCloudDef$TRTCScreenShareParams;
import com.tencent.trtc.TRTCCloudDef$TRTCSpeedTestParams;
import com.tencent.trtc.TRTCCloudDef$TRTCStreamEncoderParam;
import com.tencent.trtc.TRTCCloudDef$TRTCStreamMixingConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCSwitchRoomConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCVideoEncParam;
import com.tencent.trtc.TRTCCloudDef$TRTCVideoFrame;
import com.tencent.trtc.TRTCCloudListener;
import com.tencent.trtc.TRTCCloudListener$TRTCAudioFrameListener;
import com.tencent.trtc.TRTCCloudListener$TRTCSnapshotListener;
import com.tencent.trtc.TRTCCloudListener$TRTCVideoFrameListener;
import com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudImpl extends TRTCCloud implements TXAudioEffectManager$TXMusicPlayObserver {
    private static boolean a = false;
    private static TRTCCloudImpl b;
    private Context c;
    private TRTCCloudListener d;
    private TrtcCloudJni e;
    private TRTCCloud$BGMNotify f;
    private TXAudioEffectManagerImpl g;
    private TXDeviceManagerImpl h;
    private TXBeautyManagerImpl i;
    private AITranscriberManagerImpl j;
    private int k;
    private ArrayList<TRTCCloudImpl> l = new ArrayList<>();

    private TRTCCloudImpl(Context context, boolean z) {
        b(context);
        this.c = context;
        a(context, 0L, z);
    }

    private void a(Context context, long j, boolean z) {
        TrtcCloudJni trtcCloudJni;
        this.c = context.getApplicationContext();
        if (j == 0) {
            trtcCloudJni = new TrtcCloudJni(z);
            this.e = trtcCloudJni;
        } else {
            trtcCloudJni = new TrtcCloudJni(j, z);
            this.e = trtcCloudJni;
        }
        this.h = new TXDeviceManagerImpl(trtcCloudJni.createDeviceManager());
        this.g = new TXAudioEffectManagerImpl(this.e.createAudioEffectManager());
        this.i = new TXBeautyManagerImpl(this.e.createBeautyManager());
        this.j = new AITranscriberManagerImpl(this.e.createAITranscriberManager());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #8 {Exception -> 0x0052, blocks: (B:13:0x003f, B:15:0x004e, B:21:0x0061, B:24:0x006c, B:26:0x00a7, B:28:0x00ad, B:30:0x00b8, B:33:0x00c0, B:38:0x00d3, B:57:0x00fe, B:40:0x00d7, B:59:0x0102, B:61:0x0107, B:62:0x010d, B:55:0x00f9, B:25:0x008d, B:18:0x0055, B:20:0x005b, B:12:0x0028, B:9:0x0018), top: B:69:0x0018, inners: #3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    private String b(String str) throws Throwable {
        long length;
        ?? assets;
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e;
        if (TextUtils.isEmpty(str) || !str.startsWith("/assets/")) {
            return str;
        }
        ?? Substring = str.substring(8);
        try {
            try {
                length = this.c.getAssets().openFd(Substring).getLength();
            } catch (Exception e2) {
                LiteavLog.e("TRTCCloudImpl", "playAudioEffect openFd error " + e2.toString());
                length = 0;
            }
            String strC = c();
            File file = new File(strC);
            if (!file.exists()) {
                file.mkdirs();
            } else if (file.isFile()) {
                file.delete();
                file.mkdirs();
            }
            int iLastIndexOf = Substring.lastIndexOf(File.separatorChar);
            if (iLastIndexOf != -1) {
                str = strC + File.separator + length + BundleUtil.UNDERLINE_TAG + Substring.substring(iLastIndexOf + 1);
            } else {
                str = strC + File.separator + length + BundleUtil.UNDERLINE_TAG + Substring;
            }
            if (TextUtils.isEmpty(str)) {
                assets = this.c.getAssets();
                assets = assets.open(Substring);
                fileOutputStream = new FileOutputStream(str);
                e.a((InputStream) assets, fileOutputStream);
                e.a(assets);
                Substring = fileOutputStream;
                assets = assets;
                Substring.flush();
                Substring.close();
            } else {
                File file2 = new File(str);
                if (!file2.exists() || !file2.isFile()) {
                    assets = this.c.getAssets();
                    try {
                        try {
                            assets = assets.open(Substring);
                            try {
                                fileOutputStream = new FileOutputStream(str);
                                try {
                                    e.a((InputStream) assets, fileOutputStream);
                                    e.a(assets);
                                    Substring = fileOutputStream;
                                    assets = assets;
                                } catch (IOException e3) {
                                    e = e3;
                                    LiteavLog.e("FileUtil", "copy asset file failed.", e);
                                    e.a(assets);
                                    Substring = fileOutputStream;
                                    assets = assets;
                                    if (fileOutputStream != null) {
                                    }
                                    return str;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                fileOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                Substring = 0;
                                e.a(assets);
                                if (Substring != 0) {
                                    try {
                                        Substring.flush();
                                        Substring.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (IOException e5) {
                        fileOutputStream = null;
                        e = e5;
                        assets = 0;
                    } catch (Throwable th4) {
                        Substring = 0;
                        th = th4;
                        assets = 0;
                    }
                    try {
                        Substring.flush();
                        Substring.close();
                    } catch (IOException unused2) {
                    }
                }
            }
        } catch (Exception e6) {
            LiteavLog.e("TRTCCloudImpl", "playAudioEffect error " + e6.toString());
        }
        return str;
    }

    private String c() {
        return this.c.getCacheDir() + File.separator + "liteav_effect";
    }

    public static TRTCCloud createInstance(Context context) {
        return new TRTCCloudImpl(context, false);
    }

    public static void destroyInstance(TRTCCloud tRTCCloud) {
        if (tRTCCloud instanceof TRTCCloudImpl) {
            ((TRTCCloudImpl) tRTCCloud).b();
        } else {
            LiteavLog.w("TRTCCloudImpl", "destroyInstance trtcCloud=".concat(String.valueOf(tRTCCloud)));
        }
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void ConnectOtherRoom(String str) {
        this.e.connectOtherRoom(str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void DisconnectOtherRoom() {
        this.e.disconnectOtherRoom();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void addListener(TRTCCloudListener tRTCCloudListener) {
        this.e.addListener(tRTCCloudListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public String callExperimentalAPI(String str) {
        return this.e.callExperimentalAPI(str);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public int checkAudioCapabilitySupport(int i) {
        return (i == 2 && this.h.isLowLatencyEarMonitorSupported()) ? 1 : 0;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public TRTCCloud createSubCloud() {
        TRTCCloudImpl tRTCCloudImpl;
        synchronized (TRTCCloudImpl.class) {
            tRTCCloudImpl = new TRTCCloudImpl(ContextUtils.getApplicationContext(), this.e.getTrtcCloudJni());
            this.l.add(tRTCCloudImpl);
        }
        return tRTCCloudImpl;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void destroySubCloud(TRTCCloud tRTCCloud) {
        synchronized (TRTCCloudImpl.class) {
            try {
                if (tRTCCloud instanceof TRTCCloudImpl) {
                    LiteavLog.i("TRTCCloudImpl", "destructor destroySubCloud");
                    ((TRTCCloudImpl) tRTCCloud).b();
                    this.l.remove(tRTCCloud);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enable3DSpatialAudioEffect(boolean z) {
        this.e.enable3DSpatialAudioEffect(z);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void enableAudioEarMonitoring(boolean z) {
        this.g.enableVoiceEarMonitor(z);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void enableAudioVolumeEvaluation(int i, boolean z) {
        TRTCCloudDef$TRTCAudioVolumeEvaluateParams tRTCCloudDef$TRTCAudioVolumeEvaluateParams = new TRTCCloudDef$TRTCAudioVolumeEvaluateParams();
        tRTCCloudDef$TRTCAudioVolumeEvaluateParams.interval = i;
        tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enableVadDetection = z;
        tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enablePitchCalculation = false;
        tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enableSpectrumCalculation = false;
        enableAudioVolumeEvaluation(true, tRTCCloudDef$TRTCAudioVolumeEvaluateParams);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enableCustomAudioCapture(boolean z) {
        this.e.enableCustomAudioCapture(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enableCustomAudioRendering(boolean z) {
        this.e.enableCustomAudioRendering(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enableCustomVideoCapture(int i, boolean z) {
        this.e.enableCustomVideoCapture(i, z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int enableEncSmallVideoStream(boolean z, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        return this.e.enableEncSmallVideoStream(z, tRTCCloudDef$TRTCVideoEncParam);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enableMixExternalAudioFrame(boolean z, boolean z2) {
        this.e.enableMixExternalAudioFrame(z, z2);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int enablePayloadPrivateEncryption(boolean z, TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig) {
        return this.e.enablePayloadPrivateEncryption(z, tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean enableTorch(boolean z) {
        return this.h.enableCameraTorch(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enterRoom(TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams, int i) {
        this.e.enterRoom(tRTCCloudDef$TRTCParams, i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void exitRoom() {
        this.e.exitRoom();
        try {
            File file = new File(c());
            if (file.exists() && file.isDirectory() && e.a(file, 5) > 52428800) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (Exception e) {
            LiteavLog.w("TRTCCloudImpl", "clearCache error " + e.toString());
        }
    }

    @Override // com.tencent.trtc.TRTCCloud
    public AITranscriberManager getAITranscriberManager() {
        return this.j;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int getAudioCaptureVolume() {
        return this.e.getAudioCaptureVolume();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public TXAudioEffectManager getAudioEffectManager() {
        return this.g;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int getAudioPlayoutVolume() {
        return this.e.getAudioPlayoutVolume();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public int getBGMDuration(String str) {
        return (int) this.g.getMusicDurationInMS(str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public TXBeautyManager getBeautyManager() {
        return this.i;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void getCustomAudioRenderingFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        if (tRTCCloudDef$TRTCAudioFrame == null) {
            return;
        }
        this.e.getCustomAudioRenderingFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public TXDeviceManager getDeviceManager() {
        return this.h;
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean isCameraAutoFocusFaceModeSupported() {
        return this.h.isCameraAutoFocusFaceModeSupported();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean isCameraFocusPositionInPreviewSupported() {
        return this.h.isCameraFocusPositionInPreviewSupported();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean isCameraTorchSupported() {
        return this.h.isCameraTorchSupported();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean isCameraZoomSupported() {
        return this.h.isCameraZoomSupported();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int mixExternalAudioFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        if (tRTCCloudDef$TRTCAudioFrame == null) {
            return -1;
        }
        return this.e.mixExternalAudioFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteAllRemoteAudio(boolean z) {
        this.e.muteAllRemoteAudio(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteAllRemoteVideoStreams(boolean z) {
        this.e.muteAllRemoteVideoStreams(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteLocalAudio(boolean z) {
        this.e.muteLocalAudio(z);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void muteLocalVideo(boolean z) {
        this.e.muteLocalVideo(0, z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteRemoteAudio(String str, boolean z) {
        this.e.muteRemoteAudio(str, z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteRemoteVideoStream(String str, int i, boolean z) {
        this.e.muteRemoteVideoStream(str, i, z);
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public void onComplete(int i, int i2) {
        TRTCCloud$BGMNotify tRTCCloud$BGMNotify = this.f;
        if (tRTCCloud$BGMNotify != null) {
            tRTCCloud$BGMNotify.onBGMComplete(i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public void onPlayProgress(int i, long j, long j2) {
        TRTCCloud$BGMNotify tRTCCloud$BGMNotify = this.f;
        if (tRTCCloud$BGMNotify != null) {
            tRTCCloud$BGMNotify.onBGMProgress(j, j2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public void onStart(int i, int i2) {
        TRTCCloud$BGMNotify tRTCCloud$BGMNotify = this.f;
        if (tRTCCloud$BGMNotify != null) {
            tRTCCloud$BGMNotify.onBGMStart(i2);
        }
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void pauseAudioEffect(int i) {
        this.g.pauseAudioEffect(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void pauseBGM() {
        this.g.pausePlayMusic(Integer.MAX_VALUE);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void pauseScreenCapture() {
        this.e.pauseScreenCapture(this.k);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void playAudioEffect(TRTCCloudDef$TRTCAudioEffectParam tRTCCloudDef$TRTCAudioEffectParam) {
        if (tRTCCloudDef$TRTCAudioEffectParam == null) {
            return;
        }
        int i = tRTCCloudDef$TRTCAudioEffectParam.effectId;
        TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam = new TXAudioEffectManager$AudioMusicParam(i, b(tRTCCloudDef$TRTCAudioEffectParam.path));
        tXAudioEffectManager$AudioMusicParam.publish = tRTCCloudDef$TRTCAudioEffectParam.publish;
        tXAudioEffectManager$AudioMusicParam.loopCount = tRTCCloudDef$TRTCAudioEffectParam.loopCount;
        tXAudioEffectManager$AudioMusicParam.isShortFile = true;
        this.g.playAudioEffect(tXAudioEffectManager$AudioMusicParam);
        this.g.setEffectObserver(i, new TRTCCloudImpl$1(this, i));
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void playBGM(String str, TRTCCloud$BGMNotify tRTCCloud$BGMNotify) {
        this.f = tRTCCloud$BGMNotify;
        TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam = new TXAudioEffectManager$AudioMusicParam(Integer.MAX_VALUE, str);
        tXAudioEffectManager$AudioMusicParam.publish = true;
        tXAudioEffectManager$AudioMusicParam.loopCount = 0;
        this.g.setMusicObserver(Integer.MAX_VALUE, this);
        this.g.startPlayMusic(tXAudioEffectManager$AudioMusicParam);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void removeListener(TRTCCloudListener tRTCCloudListener) {
        this.e.removeListener(tRTCCloudListener);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void resumeAudioEffect(int i) {
        this.g.resumeAudioEffect(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void resumeBGM() {
        this.g.resumePlayMusic(Integer.MAX_VALUE);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void resumeScreenCapture() {
        this.e.resumeScreenCapture(this.k);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void selectMotionTmpl(String str) {
        this.i.setMotionTmpl(str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void sendCustomAudioData(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        if (tRTCCloudDef$TRTCAudioFrame == null) {
            return;
        }
        this.e.sendCustomAudioData(tRTCCloudDef$TRTCAudioFrame);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public boolean sendCustomCmdMsg(int i, byte[] bArr, boolean z, boolean z2) {
        if (bArr != null) {
            return this.e.sendCustomCmdMsg(i, bArr, z, z2);
        }
        LiteavLog.w("TRTCCloudImpl", "custom msg data is null.");
        return false;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void sendCustomVideoData(int i, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        if (tRTCCloudDef$TRTCVideoFrame == null) {
            LiteavLog.w("TRTCCloudImpl", "sendCustomVideoData frame is null");
            return;
        }
        if (tRTCCloudDef$TRTCVideoFrame.bufferType == 3) {
            GLES20.glFinish();
        }
        this.e.sendCustomVideoData(i, tRTCCloudDef$TRTCVideoFrame);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public boolean sendSEIMsg(byte[] bArr, int i) {
        if (bArr != null && i != 0) {
            return this.e.sendSEIMsg(bArr, i);
        }
        LiteavLog.w("TRTCCloudImpl", "sei msg data is null or repeatCount is zero.");
        return false;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void set3DSpatialReceivingRange(String str, int i) {
        this.e.set3DSpatialReceivingRange(str, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setAllAudioEffectsVolume(int i) {
        this.g.setAllAudioEffectsVolume(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setAudioCaptureVolume(int i) {
        this.e.setAudioCaptureVolume(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setAudioEffectVolume(int i, int i2) {
        this.g.setAudioEffectVolume(i, i2);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setAudioFrameListener(TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener) {
        this.e.setAudioFrameListener(tRTCCloudListener$TRTCAudioFrameListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setAudioPlayoutVolume(int i) {
        this.e.setAudioPlayoutVolume(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setAudioQuality(int i) {
        this.e.setAudioQuality(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setAudioRoute(int i) {
        this.h.setAudioRoute(TXDeviceManagerImpl.audioRouteFromInt(i));
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setBGMPlayoutVolume(int i) {
        this.g.setMusicPlayoutVolume(Integer.MAX_VALUE, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public int setBGMPosition(int i) {
        this.g.seekMusicToPosInMS(Integer.MAX_VALUE, i);
        return 0;
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setBGMPublishVolume(int i) {
        this.g.setMusicPublishVolume(Integer.MAX_VALUE, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setBGMVolume(int i) {
        this.g.setMusicPlayoutVolume(Integer.MAX_VALUE, i);
        this.g.setMusicPublishVolume(Integer.MAX_VALUE, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setBeautyStyle(int i, int i2, int i3, int i4) {
        this.i.setBeautyStyle(i);
        this.i.setBeautyLevel(i2);
        this.i.setWhitenessLevel(i3);
        this.i.setRuddyLevel(i4);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setCapturedAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat) {
        if (tRTCCloudDef$TRTCAudioFrameCallbackFormat == null) {
            return -1;
        }
        return this.e.setCapturedAudioFrameCallbackFormat(tRTCCloudDef$TRTCAudioFrameCallbackFormat.sampleRate, tRTCCloudDef$TRTCAudioFrameCallbackFormat.channel, tRTCCloudDef$TRTCAudioFrameCallbackFormat.samplesPerCall, tRTCCloudDef$TRTCAudioFrameCallbackFormat.mode);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setChinLevel(int i) {
        this.i.setChinLevel(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setDefaultStreamRecvMode(boolean z, boolean z2) {
        this.e.setDefaultStreamRecvMode(z, z2);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setEyeScaleLevel(int i) {
        this.i.setEyeScaleLevel(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFaceShortLevel(int i) {
        this.i.setFaceShortLevel(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFaceSlimLevel(int i) {
        this.i.setFaceSlimLevel(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFaceVLevel(int i) {
        this.i.setFaceVLevel(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFilter(Bitmap bitmap) {
        this.i.setFilter(bitmap);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFilterConcentration(float f) {
        this.i.setFilterStrength(f);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setFocusPosition(int i, int i2) {
        this.h.setCameraFocusPosition(i, i2);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setGSensorMode(int i) {
        this.e.setGSensorMode(0, i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setGravitySensorAdaptiveMode(int i) {
        this.e.setGravitySensorAdaptiveMode(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean setGreenScreenFile(String str) {
        return false;
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setListener(TRTCCloudListener tRTCCloudListener) {
        Log.d("TRTCCloudImpl", "setListener ".concat(String.valueOf(tRTCCloudListener)), new Object[0]);
        this.d = tRTCCloudListener;
        this.e.setListener(tRTCCloudListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setListenerHandler(Handler handler) {
        this.e.setListenerHandler(handler);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setLocalProcessedAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat) {
        if (tRTCCloudDef$TRTCAudioFrameCallbackFormat == null) {
            return -1;
        }
        return this.e.setLocalProcessedAudioFrameCallbackFormat(tRTCCloudDef$TRTCAudioFrameCallbackFormat.sampleRate, tRTCCloudDef$TRTCAudioFrameCallbackFormat.channel, tRTCCloudDef$TRTCAudioFrameCallbackFormat.samplesPerCall, tRTCCloudDef$TRTCAudioFrameCallbackFormat.mode);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setLocalRenderParams(TRTCCloudDef$TRTCRenderParams tRTCCloudDef$TRTCRenderParams) {
        if (tRTCCloudDef$TRTCRenderParams == null) {
            return;
        }
        setLocalViewFillMode(tRTCCloudDef$TRTCRenderParams.fillMode);
        setLocalViewRotation(tRTCCloudDef$TRTCRenderParams.rotation);
        setLocalViewMirror(tRTCCloudDef$TRTCRenderParams.mirrorType);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setLocalVideoProcessListener(int i, int i2, TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener) {
        return this.e.setLocalVideoProcessListener(i, i2, tRTCCloudListener$TRTCVideoFrameListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setLocalVideoRenderListener(int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener) {
        return this.e.setLocalVideoRenderListener(i, i2, tRTCCloudListener$TRTCVideoRenderListener);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setLocalViewFillMode(int i) {
        this.e.setLocalViewFillMode(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setLocalViewMirror(int i) {
        this.e.setLocalViewMirror(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setLocalViewRotation(int i) {
        this.e.setLocalViewRotation(b(i));
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setMicVolumeOnMixing(int i) {
        this.g.setVoiceCaptureVolume(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setMixExternalAudioVolume(int i, int i2) {
        this.e.setMixExternalAudioVolume(i, i2);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setMixTranscodingConfig(TRTCCloudDef$TRTCTranscodingConfig tRTCCloudDef$TRTCTranscodingConfig) {
        this.e.setMixTranscodingConfig(tRTCCloudDef$TRTCTranscodingConfig);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setMixedPlayAudioFrameCallbackFormat(TRTCCloudDef$TRTCAudioFrameCallbackFormat tRTCCloudDef$TRTCAudioFrameCallbackFormat) {
        if (tRTCCloudDef$TRTCAudioFrameCallbackFormat == null) {
            return -1;
        }
        return this.e.setMixedPlayAudioFrameCallbackFormat(tRTCCloudDef$TRTCAudioFrameCallbackFormat.sampleRate, tRTCCloudDef$TRTCAudioFrameCallbackFormat.channel, tRTCCloudDef$TRTCAudioFrameCallbackFormat.samplesPerCall, tRTCCloudDef$TRTCAudioFrameCallbackFormat.mode);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setMotionMute(boolean z) {
        this.i.setMotionMute(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setNetworkQosParam(TRTCCloudDef$TRTCNetworkQosParam tRTCCloudDef$TRTCNetworkQosParam) {
        this.e.setNetworkQosParam(tRTCCloudDef$TRTCNetworkQosParam);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setNoseSlimLevel(int i) {
        this.i.setNoseSlimLevel(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setPerspectiveCorrectionPoints(String str, PointF[] pointFArr, PointF[] pointFArr2) {
        this.e.setPerspectiveCorrectionPoints(str, pointFArr, pointFArr2);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public int setPriorRemoteVideoStreamType(int i) {
        return this.e.setPriorRemoteVideoStreamType(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setRemoteAudioParallelParams(TRTCCloudDef$TRTCAudioParallelParams tRTCCloudDef$TRTCAudioParallelParams) {
        this.e.setRemoteAudioParallelParams(tRTCCloudDef$TRTCAudioParallelParams);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setRemoteAudioVolume(String str, int i) {
        this.e.setRemoteAudioVolume(str, i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setRemoteRenderParams(String str, int i, TRTCCloudDef$TRTCRenderParams tRTCCloudDef$TRTCRenderParams) {
        if (tRTCCloudDef$TRTCRenderParams == null) {
            return;
        }
        this.e.setRemoteViewFillMode(str, i, tRTCCloudDef$TRTCRenderParams.fillMode);
        this.e.setRemoteViewRotation(str, i, b(tRTCCloudDef$TRTCRenderParams.rotation));
        this.e.setRemoteViewMirror(str, i, tRTCCloudDef$TRTCRenderParams.mirrorType);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setRemoteSubStreamViewFillMode(String str, int i) {
        this.e.setRemoteViewFillMode(str, 2, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setRemoteSubStreamViewRotation(String str, int i) {
        this.e.setRemoteViewRotation(str, 2, b(i));
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setRemoteVideoRenderListener(String str, int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener) {
        return this.e.setRemoteVideoRenderListener(str, i, i2, tRTCCloudListener$TRTCVideoRenderListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int setRemoteVideoStreamType(String str, int i) {
        return this.e.setRemoteVideoStreamType(str, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setRemoteViewFillMode(String str, int i) {
        this.e.setRemoteViewFillMode(str, 0, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setRemoteViewRotation(String str, int i) {
        this.e.setRemoteViewRotation(str, 0, b(i));
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setReverbType(int i) {
        this.g.setVoiceReverbType(TXAudioEffectManagerImpl.voiceReverbTypeFromInt(i));
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setSubStreamEncoderParam(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        this.e.setVideoEncoderParams(2, tRTCCloudDef$TRTCVideoEncParam);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setSystemAudioLoopbackVolume(int i) {
        this.e.setSystemAudioLoopbackVolume(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setSystemVolumeType(int i) {
        this.h.setSystemVolumeType(TXDeviceManagerImpl.systemVolumeTypefromInt(i));
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setVideoEncoderMirror(boolean z) {
        this.e.setVideoEncoderMirror(z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setVideoEncoderParam(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        if (tRTCCloudDef$TRTCVideoEncParam == null) {
            return;
        }
        this.e.setVideoEncoderParams(0, tRTCCloudDef$TRTCVideoEncParam);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setVideoEncoderRotation(int i) {
        this.e.setVideoEncoderRotation(b(i));
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setVideoMuteImage(Bitmap bitmap, int i) {
        this.e.setVideoMuteImage(bitmap, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public boolean setVoiceChangerType(int i) {
        this.g.setVoiceChangerType(TXAudioEffectManagerImpl.voiceChangerTypeFromInt(i));
        return true;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setWatermark(Bitmap bitmap, int i, float f, float f2, float f3) {
        this.e.setWatermark(bitmap, i, f, f2, f3);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void setZoom(int i) {
        this.h.setCameraZoomRatio(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void showDebugView(int i) {
        this.e.showDashboardManager(i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void snapshotVideo(String str, int i, TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener) {
        this.e.snapshotVideo(str, i, 1, tRTCCloudListener$TRTCSnapshotListener);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int startAudioRecording(TRTCCloudDef$TRTCAudioRecordingParams tRTCCloudDef$TRTCAudioRecordingParams) {
        return this.e.startAudioRecording(tRTCCloudDef$TRTCAudioRecordingParams);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startLocalAudio(int i) {
        this.e.startLocalAudio(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startLocalPreview(boolean z, TXCloudVideoView tXCloudVideoView) {
        this.e.startLocalPreview(z, tXCloudVideoView);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startLocalRecording(TRTCCloudDef$TRTCLocalRecordingParams tRTCCloudDef$TRTCLocalRecordingParams) {
        this.e.startLocalRecording(tRTCCloudDef$TRTCLocalRecordingParams);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startPublishCDNStream(TRTCCloudDef$TRTCPublishCDNParam tRTCCloudDef$TRTCPublishCDNParam) {
        this.e.startPublishCDNStream(tRTCCloudDef$TRTCPublishCDNParam);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startPublishMediaStream(TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig) {
        this.e.startPublishMediaStream(tRTCCloudDef$TRTCPublishTarget, tRTCCloudDef$TRTCStreamEncoderParam, tRTCCloudDef$TRTCStreamMixingConfig);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startPublishing(String str, int i) {
        this.e.startPublishing(str, i);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startRemoteSubStreamView(String str, TXCloudVideoView tXCloudVideoView) {
        startRemoteView(str, 2, tXCloudVideoView);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.e.startRemoteView(str, i, tXCloudVideoView);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startScreenCapture(int i, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        this.k = i;
        this.e.startScreenCapture(i, tRTCCloudDef$TRTCVideoEncParam, tRTCCloudDef$TRTCScreenShareParams);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public int startSpeedTest(TRTCCloudDef$TRTCSpeedTestParams tRTCCloudDef$TRTCSpeedTestParams) {
        this.e.startSpeedTest(tRTCCloudDef$TRTCSpeedTestParams);
        return 0;
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void startSystemAudioLoopback() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 29) {
            LiteavLog.e("TRTCCloudImpl", "current system don't support system audio loopback");
        } else {
            this.e.startSystemAudioLoopback();
        }
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopAllAudioEffects() {
        this.g.stopAllAudioEffects();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopAllRemoteView() {
        this.e.stopAllRemoteView();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopAudioEffect(int i) {
        this.g.stopAudioEffect(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopAudioRecording() {
        this.e.stopAudioRecording();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopBGM() {
        this.g.stopPlayMusic(Integer.MAX_VALUE);
        this.g.setMusicObserver(Integer.MAX_VALUE, null);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopLocalAudio() {
        this.e.stopLocalAudio();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopLocalPreview() {
        this.e.stopLocalPreview();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopLocalRecording() {
        this.e.stopLocalRecording();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopPublishCDNStream() {
        this.e.stopPublishCDNStream();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopPublishMediaStream(String str) {
        this.e.stopPublishMediaStream(str);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopPublishing() {
        this.e.stopPublishing();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopRemoteSubStreamView(String str) {
        stopRemoteView(str, 2);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopRemoteView(String str, int i) {
        this.e.stopRemoteView(str, i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopScreenCapture() {
        this.e.stopScreenCapture(this.k);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopSpeedTest() {
        this.e.stopSpeedTest();
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void stopSystemAudioLoopback() {
        this.e.stopSystemAudioLoopback();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void switchCamera() {
        this.h.switchCamera(!this.h.isFrontCamera());
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void switchRole(int i) {
        this.e.switchRole(i);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void switchRoom(TRTCCloudDef$TRTCSwitchRoomConfig tRTCCloudDef$TRTCSwitchRoomConfig) {
        this.e.switchRoom(tRTCCloudDef$TRTCSwitchRoomConfig);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updateLocalView(TXCloudVideoView tXCloudVideoView) {
        this.e.updateLocalView(tXCloudVideoView);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updateOtherRoomForwardMode(String str) {
        this.e.updateOtherRoomForwardMode(str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updatePublishMediaStream(String str, TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig) {
        this.e.updatePublishMediaStream(str, tRTCCloudDef$TRTCPublishTarget, tRTCCloudDef$TRTCStreamEncoderParam, tRTCCloudDef$TRTCStreamMixingConfig);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updateRemote3DSpatialPosition(String str, int[] iArr) {
        this.e.updateRemote3DSpatialPosition(str, iArr);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updateRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.e.updateRemoteView(str, i, tXCloudVideoView);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void updateSelf3DSpatialPosition(int[] iArr, float[] fArr, float[] fArr2, float[] fArr3) {
        this.e.updateSelf3DSpatialPosition(iArr, fArr, fArr2, fArr3);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void enableCustomVideoCapture(boolean z) {
        enableCustomVideoCapture(0, z);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void muteRemoteVideoStream(String str, boolean z) {
        muteRemoteVideoStream(str, 0, z);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startLocalAudio() {
        this.e.startLocalAudio();
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startRemoteView(String str, TXCloudVideoView tXCloudVideoView) {
        this.e.startRemoteView(str, tXCloudVideoView);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void stopRemoteView(String str) {
        this.e.stopRemoteView(str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void switchRole(int i, String str) {
        this.e.switchRole(i, str);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void muteLocalVideo(int i, boolean z) {
        this.e.muteLocalVideo(i, z);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void snapshotVideo(String str, int i, int i2, TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener) {
        this.e.snapshotVideo(str, i, i2, tRTCCloudListener$TRTCSnapshotListener);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startSpeedTest(int i, String str, String str2) {
        this.e.startSpeedTest(i, str, str2);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void startScreenCapture(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        this.k = 0;
        startScreenCapture(0, tRTCCloudDef$TRTCVideoEncParam, tRTCCloudDef$TRTCScreenShareParams);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void enableAudioVolumeEvaluation(boolean z, TRTCCloudDef$TRTCAudioVolumeEvaluateParams tRTCCloudDef$TRTCAudioVolumeEvaluateParams) {
        this.e.enableAudioVolumeEvaluation(z, tRTCCloudDef$TRTCAudioVolumeEvaluateParams);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void enableAudioVolumeEvaluation(int i) {
        enableAudioVolumeEvaluation(i, false);
    }

    private TRTCCloudImpl(Context context, long j) {
        b(context);
        this.c = context;
        a(context, j, false);
    }

    @Override // com.tencent.trtc.DeprecatedTRTCCloud
    public void sendCustomVideoData(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        sendCustomVideoData(0, tRTCCloudDef$TRTCVideoFrame);
    }

    @Override // com.tencent.trtc.TRTCCloud
    public void setDebugViewMargin(String str, TRTCCloud$TRTCViewMargin tRTCCloud$TRTCViewMargin) {
    }

    public static TRTCCloud a(Context context) {
        TRTCCloudImpl tRTCCloudImpl;
        synchronized (TRTCCloudImpl.class) {
            try {
                tRTCCloudImpl = b;
                if (tRTCCloudImpl == null) {
                    tRTCCloudImpl = new TRTCCloudImpl(context, true);
                    b = tRTCCloudImpl;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tRTCCloudImpl;
    }

    public static void a() {
        synchronized (TRTCCloudImpl.class) {
            try {
                if (b != null) {
                    LiteavLog.i("TRTCCloudImpl", "destructor destroySharedInstance");
                    ArrayList<TRTCCloudImpl> arrayList = b.l;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        TRTCCloudImpl tRTCCloudImpl = arrayList.get(i);
                        i++;
                        tRTCCloudImpl.b();
                    }
                    b.b();
                    b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ TRTCCloudListener a(TRTCCloudImpl tRTCCloudImpl) {
        return tRTCCloudImpl.d;
    }

    public static void a(int i) {
        TrtcCloudJni.setLogLevel(i);
    }

    public static void a(boolean z) {
        TrtcCloudJni.setConsoleEnabled(z);
    }

    public static void a(String str) {
        TrtcCloudJni.setLogDirPath(str);
    }

    private void b() {
        TXBeautyManagerImpl tXBeautyManagerImpl = this.i;
        if (tXBeautyManagerImpl != null) {
            tXBeautyManagerImpl.clear();
        }
        this.e.destroy();
    }

    public static void b(boolean z) {
        TrtcCloudJni.setLogCompressEnabled(z);
    }

    private static void b(Context context) {
        synchronized (TRTCCloudImpl.class) {
            try {
                if (!a) {
                    ContextUtils.initApplicationContext(context.getApplicationContext());
                    ContextUtils.setDataDirectorySuffix("liteav");
                    TrtcCloudJni.init(0);
                    a = true;
                }
                if (context instanceof Activity) {
                    i.a().a((Activity) context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int b(int i) {
        if (i < 0) {
            return 0;
        }
        return i > 3 ? (i / 90) % 4 : i;
    }
}
