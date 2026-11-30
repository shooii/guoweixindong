package com.tencent.liteav.live;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.TXLivePlayer$ITXAudioRawDataListener;
import com.tencent.rtmp.TXLivePlayer$ITXAudioVolumeEvaluationListener;
import com.tencent.rtmp.TXLivePlayer$ITXLivePlayVideoRenderListener;
import com.tencent.rtmp.TXLivePlayer$ITXSnapshotListener;
import com.tencent.rtmp.TXLivePlayer$ITXVideoRawDataListener;
import com.tencent.rtmp.TXLivePlayer$TXLiteAVTexture;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.rtmp.ui.TXCloudVideoView$b;
import com.tencent.ugc.TXRecordCommon$ITXVideoRecordListener;
import com.tencent.ugc.TXRecordCommon$TXRecordResult;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class TXLivePlayerJni implements com.tencent.rtmp.a, TXCloudVideoView$b {
    private static final String TAG = "TXLivePlayerJni";
    private TXLivePlayer$ITXAudioRawDataListener mAudioRawDataListener;
    private TXLivePlayer$ITXAudioVolumeEvaluationListener mAudioVolumeEvaluationListener;
    private Object mGLContext = null;
    private ITXLivePlayListener mListener;
    protected long mNativeTXLivePlayerJni;
    private TXLivePlayer$ITXSnapshotListener mSnapshotListener;
    private TXLivePlayer$ITXVideoRawDataListener mVideoRawDataListener;
    private TXRecordCommon$ITXVideoRecordListener mVideoRecordListener;
    private TXLivePlayer$ITXLivePlayVideoRenderListener mVideoRenderListener;

    public TXLivePlayerJni(Context context) {
        this.mNativeTXLivePlayerJni = 0L;
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        this.mNativeTXLivePlayerJni = nativeCreate(new WeakReference(this));
    }

    private static String genFilePath(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(Long.valueOf(strValueOf + "000").longValue()));
            String diskFileDir = getDiskFileDir(context);
            if (TextUtils.isEmpty(diskFileDir)) {
                return null;
            }
            return new File(diskFileDir, String.format("TXUGC_%s".concat(String.valueOf(str)), str2)).getAbsolutePath();
        } catch (Exception e) {
            LiteavLog.e(TAG, "create file path failed.", e);
            return null;
        }
    }

    private static String getDiskFileDir(Context context) {
        if (context == null) {
            return null;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
            return context.getFilesDir().getPath();
        }
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (externalFilesDir != null) {
            return externalFilesDir.getPath();
        }
        return null;
    }

    public static String[] getMapKeys(Map<String, String> map) {
        String[] strArr = new String[map.size()];
        Iterator<String> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        return strArr;
    }

    public static String[] getMapValues(Map<String, String> map, String[] strArr) {
        String[] strArr2 = new String[map.size()];
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            strArr2[i2] = map.get(strArr[i]);
            i++;
            i2++;
        }
        return strArr2;
    }

    private static native void nativeCallExperimentalAPI(long j, String str);

    private static native long nativeCreate(WeakReference<TXLivePlayerJni> weakReference);

    private static native long nativeCreateByIdentifier(WeakReference<TXLivePlayerJni> weakReference, String str);

    private static native void nativeDestroy(long j);

    private static native void nativeEnableAudioVolumeEvaluation(long j, int i);

    private static native void nativeEnableCustomAudioProcess(long j, boolean z);

    private static native void nativeEnableCustomRenderI420(long j, boolean z);

    private static native void nativeEnableCustomRenderTexture(long j, boolean z, Object obj);

    private static native void nativeEnableHardwareDecode(long j, boolean z);

    private static native long nativeGetCurrentRenderPts(long j);

    private static native boolean nativeIsPlaying(long j);

    private static native void nativePause(long j);

    private static native void nativeResume(long j);

    private static native void nativeSetAudioRoute(long j, int i);

    private static native void nativeSetConfig(long j, float f, float f2, float f3, int i, int i2, int i3, boolean z, boolean z2, boolean z3, String str, Map map);

    private static native void nativeSetMute(long j, boolean z);

    private static native void nativeSetPlayerView(long j, DisplayTarget displayTarget);

    private static native void nativeSetRenderMode(long j, int i);

    private static native void nativeSetRenderRotation(long j, int i);

    private static native void nativeSetVolume(long j, int i);

    private static native void nativeShowDebugView(long j, boolean z);

    private static native void nativeSnapshot(long j);

    private static native int nativeStartPlay(long j, String str, int i);

    private static native void nativeStartRecord(long j, int i, String str);

    private static native void nativeStopPlay(long j, boolean z);

    private static native void nativeStopRecord(long j);

    private static native int nativeSwitchStream(long j, String str);

    public static TXLivePlayerJni weakToStrongReference(WeakReference<TXLivePlayerJni> weakReference) {
        return weakReference.get();
    }

    public boolean addVideoRawData(byte[] bArr) {
        return false;
    }

    @Override // com.tencent.rtmp.a
    public void callExperimentalAPI(String str) {
        nativeCallExperimentalAPI(this.mNativeTXLivePlayerJni, str);
    }

    @Override // com.tencent.rtmp.a
    public void enableAudioVolumeEvaluation(int i) {
        nativeEnableAudioVolumeEvaluation(this.mNativeTXLivePlayerJni, i);
    }

    @Override // com.tencent.rtmp.a
    public boolean enableHardwareDecode(boolean z) {
        nativeEnableHardwareDecode(this.mNativeTXLivePlayerJni, z);
        return true;
    }

    public void finalize() {
        nativeDestroy(this.mNativeTXLivePlayerJni);
    }

    @Override // com.tencent.rtmp.a
    public long getCurrentRenderPts() {
        return nativeGetCurrentRenderPts(this.mNativeTXLivePlayerJni);
    }

    @Override // com.tencent.rtmp.a
    public boolean isPlaying() {
        return nativeIsPlaying(this.mNativeTXLivePlayerJni);
    }

    public void onAudioInfoChanged(int i, int i2, int i3) {
        TXLivePlayer$ITXAudioRawDataListener tXLivePlayer$ITXAudioRawDataListener = this.mAudioRawDataListener;
        if (tXLivePlayer$ITXAudioRawDataListener != null) {
            tXLivePlayer$ITXAudioRawDataListener.onAudioInfoChanged(i, i2, i3);
        }
    }

    public void onAudioVolumeEvaluationNotify(int i) {
        TXLivePlayer$ITXAudioVolumeEvaluationListener tXLivePlayer$ITXAudioVolumeEvaluationListener = this.mAudioVolumeEvaluationListener;
        if (tXLivePlayer$ITXAudioVolumeEvaluationListener != null) {
            tXLivePlayer$ITXAudioVolumeEvaluationListener.onAudioVolumeEvaluationNotify(i);
        }
    }

    public void onNetStatus(Bundle bundle) {
        ITXLivePlayListener iTXLivePlayListener = this.mListener;
        if (iTXLivePlayListener != null) {
            iTXLivePlayListener.onNetStatus(bundle);
        }
    }

    public void onPcmDataAvailable(byte[] bArr, long j) {
        TXLivePlayer$ITXAudioRawDataListener tXLivePlayer$ITXAudioRawDataListener = this.mAudioRawDataListener;
        if (tXLivePlayer$ITXAudioRawDataListener != null) {
            tXLivePlayer$ITXAudioRawDataListener.onPcmDataAvailable(bArr, j);
        }
    }

    public void onPlayEvent(int i, Bundle bundle) {
        ITXLivePlayListener iTXLivePlayListener = this.mListener;
        if (iTXLivePlayListener != null) {
            iTXLivePlayListener.onPlayEvent(i, bundle);
        }
    }

    public void onRecordComplete(int i, String str, String str2, String str3) {
        TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener = this.mVideoRecordListener;
        if (tXRecordCommon$ITXVideoRecordListener != null) {
            TXRecordCommon$TXRecordResult tXRecordCommon$TXRecordResult = new TXRecordCommon$TXRecordResult();
            if (i == 0) {
                tXRecordCommon$TXRecordResult.retCode = 0;
            } else {
                tXRecordCommon$TXRecordResult.retCode = -1;
            }
            tXRecordCommon$TXRecordResult.descMsg = str;
            tXRecordCommon$TXRecordResult.videoPath = str2;
            tXRecordCommon$TXRecordResult.coverPath = str3;
            tXRecordCommon$ITXVideoRecordListener.onRecordComplete(tXRecordCommon$TXRecordResult);
        }
    }

    public void onRecordEvent(int i, Bundle bundle) {
        TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener = this.mVideoRecordListener;
        if (tXRecordCommon$ITXVideoRecordListener != null) {
            tXRecordCommon$ITXVideoRecordListener.onRecordEvent(i, bundle);
        }
    }

    public void onRecordProgress(long j) {
        TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener = this.mVideoRecordListener;
        if (tXRecordCommon$ITXVideoRecordListener != null) {
            tXRecordCommon$ITXVideoRecordListener.onRecordProgress(j);
        }
    }

    public void onRenderVideoFrame(int i, int i2, Object obj, int i3, int i4, int i5, int i6, long j, byte[] bArr, ByteBuffer byteBuffer) {
        TXLivePlayer$ITXLivePlayVideoRenderListener tXLivePlayer$ITXLivePlayVideoRenderListener = this.mVideoRenderListener;
        if (tXLivePlayer$ITXLivePlayVideoRenderListener != null) {
            TXLivePlayer$TXLiteAVTexture tXLivePlayer$TXLiteAVTexture = new TXLivePlayer$TXLiteAVTexture();
            tXLivePlayer$TXLiteAVTexture.textureId = i3;
            tXLivePlayer$TXLiteAVTexture.width = i4;
            tXLivePlayer$TXLiteAVTexture.height = i5;
            tXLivePlayer$TXLiteAVTexture.eglContext = obj;
            tXLivePlayer$ITXLivePlayVideoRenderListener.onRenderVideoFrame(tXLivePlayer$TXLiteAVTexture);
        }
        TXLivePlayer$ITXVideoRawDataListener tXLivePlayer$ITXVideoRawDataListener = this.mVideoRawDataListener;
        if (tXLivePlayer$ITXVideoRawDataListener != null) {
            tXLivePlayer$ITXVideoRawDataListener.onVideoRawDataAvailable(bArr, i4, i5, j);
        }
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView$b
    public void onShowLog(boolean z) {
        showDebugView(z);
    }

    public void onSnapshot(Bitmap bitmap) {
        TXLivePlayer$ITXSnapshotListener tXLivePlayer$ITXSnapshotListener = this.mSnapshotListener;
        if (tXLivePlayer$ITXSnapshotListener != null) {
            tXLivePlayer$ITXSnapshotListener.onSnapshot(bitmap);
        }
    }

    @Override // com.tencent.rtmp.a
    public void pause() {
        nativePause(this.mNativeTXLivePlayerJni);
    }

    @Override // com.tencent.rtmp.a
    public void resume() {
        nativeResume(this.mNativeTXLivePlayerJni);
    }

    @Override // com.tencent.rtmp.a
    public void setAudioRawDataListener(TXLivePlayer$ITXAudioRawDataListener tXLivePlayer$ITXAudioRawDataListener) {
        this.mAudioRawDataListener = tXLivePlayer$ITXAudioRawDataListener;
        nativeEnableCustomAudioProcess(this.mNativeTXLivePlayerJni, tXLivePlayer$ITXAudioRawDataListener != null);
    }

    @Override // com.tencent.rtmp.a
    public void setAudioRoute(int i) {
        nativeSetAudioRoute(this.mNativeTXLivePlayerJni, i);
    }

    @Override // com.tencent.rtmp.a
    public void setAudioVolumeEvaluationListener(TXLivePlayer$ITXAudioVolumeEvaluationListener tXLivePlayer$ITXAudioVolumeEvaluationListener) {
        this.mAudioVolumeEvaluationListener = tXLivePlayer$ITXAudioVolumeEvaluationListener;
    }

    @Override // com.tencent.rtmp.a
    public void setConfig(TXLivePlayConfig tXLivePlayConfig) {
        if (tXLivePlayConfig == null) {
            return;
        }
        nativeSetConfig(this.mNativeTXLivePlayerJni, tXLivePlayConfig.getCacheTime(), tXLivePlayConfig.getMaxAutoAdjustCacheTime(), tXLivePlayConfig.getMinAutoAdjustCacheTime(), tXLivePlayConfig.getVideoBlockThreshold(), tXLivePlayConfig.getConnectRetryCount(), tXLivePlayConfig.getConnectRetryInterval(), tXLivePlayConfig.isAutoAdjustCacheTime(), tXLivePlayConfig.isEnableMessage(), tXLivePlayConfig.isEnableMetaData(), tXLivePlayConfig.getFlvSessionKey(), tXLivePlayConfig.getHeaders());
    }

    @Override // com.tencent.rtmp.a
    public void setMute(boolean z) {
        nativeSetMute(this.mNativeTXLivePlayerJni, z);
    }

    @Override // com.tencent.rtmp.a
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.mListener = iTXLivePlayListener;
    }

    @Override // com.tencent.rtmp.a
    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView != null) {
            a.a(tXCloudVideoView, new WeakReference(this));
            showDebugView(a.a(tXCloudVideoView));
        }
        nativeSetPlayerView(this.mNativeTXLivePlayerJni, tXCloudVideoView != null ? new DisplayTarget(tXCloudVideoView) : null);
    }

    @Override // com.tencent.rtmp.a
    public void setRenderMode(int i) {
        nativeSetRenderMode(this.mNativeTXLivePlayerJni, i);
    }

    @Override // com.tencent.rtmp.a
    public void setRenderRotation(int i) {
        nativeSetRenderRotation(this.mNativeTXLivePlayerJni, i);
    }

    @Override // com.tencent.rtmp.a
    public void setSurface(Surface surface) {
        nativeSetPlayerView(this.mNativeTXLivePlayerJni, surface != null ? new DisplayTarget(surface) : null);
    }

    @Override // com.tencent.rtmp.a
    public void setVideoRawDataListener(TXLivePlayer$ITXVideoRawDataListener tXLivePlayer$ITXVideoRawDataListener) {
        synchronized (this) {
            try {
                if (this.mVideoRenderListener != null) {
                    this.mVideoRenderListener = null;
                    this.mGLContext = null;
                    nativeEnableCustomRenderTexture(this.mNativeTXLivePlayerJni, false, null);
                }
                this.mVideoRawDataListener = tXLivePlayer$ITXVideoRawDataListener;
                nativeEnableCustomRenderI420(this.mNativeTXLivePlayerJni, tXLivePlayer$ITXVideoRawDataListener != null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.rtmp.a
    public void setVideoRecordListener(TXRecordCommon$ITXVideoRecordListener tXRecordCommon$ITXVideoRecordListener) {
        this.mVideoRecordListener = tXRecordCommon$ITXVideoRecordListener;
    }

    @Override // com.tencent.rtmp.a
    public int setVideoRenderListener(TXLivePlayer$ITXLivePlayVideoRenderListener tXLivePlayer$ITXLivePlayVideoRenderListener, Object obj) {
        synchronized (this) {
            try {
                if (this.mVideoRawDataListener != null) {
                    this.mVideoRawDataListener = null;
                    nativeEnableCustomRenderI420(this.mNativeTXLivePlayerJni, false);
                }
                this.mVideoRenderListener = tXLivePlayer$ITXLivePlayVideoRenderListener;
                if (tXLivePlayer$ITXLivePlayVideoRenderListener == null) {
                    obj = null;
                }
                this.mGLContext = obj;
                nativeEnableCustomRenderTexture(this.mNativeTXLivePlayerJni, tXLivePlayer$ITXLivePlayVideoRenderListener != null, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    @Override // com.tencent.rtmp.a
    public void setVolume(int i) {
        nativeSetVolume(this.mNativeTXLivePlayerJni, i);
    }

    @Override // com.tencent.rtmp.a
    public void showDebugView(boolean z) {
        nativeShowDebugView(this.mNativeTXLivePlayerJni, z);
    }

    @Override // com.tencent.rtmp.a
    public void snapshot(TXLivePlayer$ITXSnapshotListener tXLivePlayer$ITXSnapshotListener) {
        this.mSnapshotListener = tXLivePlayer$ITXSnapshotListener;
        nativeSnapshot(this.mNativeTXLivePlayerJni);
    }

    @Override // com.tencent.rtmp.a
    public int startLivePlay(String str, int i) {
        return nativeStartPlay(this.mNativeTXLivePlayerJni, str, i);
    }

    @Override // com.tencent.rtmp.a
    public int startRecord(int i) {
        String strGenFilePath = genFilePath(ContextUtils.getApplicationContext(), ".mp4");
        if (TextUtils.isEmpty(strGenFilePath)) {
            return -1;
        }
        nativeStartRecord(this.mNativeTXLivePlayerJni, i, strGenFilePath);
        return 0;
    }

    @Override // com.tencent.rtmp.a
    public int stopPlay(boolean z) {
        nativeStopPlay(this.mNativeTXLivePlayerJni, z);
        return 0;
    }

    @Override // com.tencent.rtmp.a
    public int stopRecord() {
        nativeStopRecord(this.mNativeTXLivePlayerJni);
        return 0;
    }

    @Override // com.tencent.rtmp.a
    public int switchStream(String str) {
        if (!TextUtils.isEmpty(str)) {
            return nativeSwitchStream(this.mNativeTXLivePlayerJni, str);
        }
        LiteavLog.e(TAG, "Invalid params.");
        return -1;
    }

    public TXLivePlayerJni(Context context, String str) {
        this.mNativeTXLivePlayerJni = 0L;
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        this.mNativeTXLivePlayerJni = nativeCreateByIdentifier(new WeakReference(this), str);
    }

    @Override // com.tencent.rtmp.a
    public void setSurfaceSize(int i, int i2) {
    }
}
