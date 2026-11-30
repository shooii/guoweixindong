package com.tencent.liteav.live;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.huawei.hms.push.constant.RemoteMessageConst$Notification;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.live2.V2TXLiveDef$V2TXLiveAudioFrame;
import com.tencent.live2.V2TXLiveDef$V2TXLiveBufferType;
import com.tencent.live2.V2TXLiveDef$V2TXLiveFillMode;
import com.tencent.live2.V2TXLiveDef$V2TXLiveLocalRecordingParams;
import com.tencent.live2.V2TXLiveDef$V2TXLivePixelFormat;
import com.tencent.live2.V2TXLiveDef$V2TXLivePlayerStatistics;
import com.tencent.live2.V2TXLiveDef$V2TXLiveRotation;
import com.tencent.live2.V2TXLiveDef$V2TXLiveStreamInfo;
import com.tencent.live2.V2TXLiveDef$V2TXLiveTexture;
import com.tencent.live2.V2TXLiveDef$V2TXLiveVideoFrame;
import com.tencent.live2.V2TXLivePlayer;
import com.tencent.live2.V2TXLivePlayerObserver;
import com.tencent.live2.impl.V2TXLiveDefInner$TXLivePropertyKey;
import com.tencent.live2.impl.V2TXLivePlayerImpl;
import com.tencent.live2.impl.V2TXLiveProperty;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav")
public class V2TXLivePlayerJni extends V2TXLivePlayer {
    private static final String TAG = "V2TXLivePlayerJni";
    private boolean mClearLastImage = true;
    protected long mNativeV2TXLivePlayerJni;
    private V2TXLivePlayerObserver mObserver;
    private V2TXLivePlayerImpl mProxy;

    public V2TXLivePlayerJni(Context context, V2TXLivePlayerImpl v2TXLivePlayerImpl) {
        this.mNativeV2TXLivePlayerJni = 0L;
        this.mProxy = v2TXLivePlayerImpl;
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        this.mNativeV2TXLivePlayerJni = nativeCreate(new WeakReference(this));
    }

    private void enableExtensionCallback(boolean z) {
        synchronized (this) {
            nativeEnableExtensionCallback(this.mNativeV2TXLivePlayerJni, z);
        }
    }

    public static V2TXLiveDef$V2TXLivePlayerStatistics getJavaV2TXLivePlayerStatistics(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        V2TXLiveDef$V2TXLivePlayerStatistics v2TXLiveDef$V2TXLivePlayerStatistics = new V2TXLiveDef$V2TXLivePlayerStatistics();
        v2TXLiveDef$V2TXLivePlayerStatistics.appCpu = i;
        v2TXLiveDef$V2TXLivePlayerStatistics.systemCpu = i2;
        v2TXLiveDef$V2TXLivePlayerStatistics.rtt = i3;
        v2TXLiveDef$V2TXLivePlayerStatistics.width = i4;
        v2TXLiveDef$V2TXLivePlayerStatistics.height = i5;
        v2TXLiveDef$V2TXLivePlayerStatistics.fps = i6;
        v2TXLiveDef$V2TXLivePlayerStatistics.videoBitrate = i7;
        v2TXLiveDef$V2TXLivePlayerStatistics.audioBitrate = i8;
        v2TXLiveDef$V2TXLivePlayerStatistics.audioPacketLoss = i9;
        v2TXLiveDef$V2TXLivePlayerStatistics.videoPacketLoss = i10;
        v2TXLiveDef$V2TXLivePlayerStatistics.jitterBufferDelay = i11;
        v2TXLiveDef$V2TXLivePlayerStatistics.audioTotalBlockTime = i12;
        v2TXLiveDef$V2TXLivePlayerStatistics.audioBlockRate = i13;
        v2TXLiveDef$V2TXLivePlayerStatistics.videoTotalBlockTime = i14;
        v2TXLiveDef$V2TXLivePlayerStatistics.videoBlockRate = i15;
        v2TXLiveDef$V2TXLivePlayerStatistics.netSpeed = i16;
        return v2TXLiveDef$V2TXLivePlayerStatistics;
    }

    private static ArrayList<V2TXLiveDef$V2TXLiveStreamInfo> getStreamListFormJsonString(String str) {
        ArrayList<V2TXLiveDef$V2TXLiveStreamInfo> arrayList = new ArrayList<>();
        if (str != null && !str.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new V2TXLiveDef$V2TXLiveStreamInfo(jSONObject.getInt("width"), jSONObject.getInt("height"), jSONObject.getInt("bitrate"), (float) jSONObject.getDouble("framerate"), jSONObject.getString(RemoteMessageConst$Notification.URL)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    private static native long nativeCreate(WeakReference<V2TXLivePlayerJni> weakReference);

    private static native void nativeDestroy(long j);

    private static native int nativeEnableCustomRendering(long j, boolean z, int i, int i2);

    private static native void nativeEnableExtensionCallback(long j, boolean z);

    private static native int nativeEnableObserveAudioFrame(long j, boolean z);

    private static native int nativeEnableReceiveSeiMessage(long j, boolean z, int i);

    private static native int nativeEnableVolumeEvaluation(long j, int i);

    private static native String nativeGetStreamList(long j);

    private static native int nativeIsPlaying(long j);

    private static native int nativePauseAudio(long j);

    private static native int nativePauseVideo(long j);

    private static native int nativeResumeAudio(long j);

    private static native int nativeResumeVideo(long j);

    private static native int nativeSetCacheParams(long j, float f, float f2);

    private static native int nativeSetPlayoutVolume(long j, int i);

    private static native int nativeSetProperty(long j, String str, Object obj);

    private static native int nativeSetRenderFillMode(long j, int i);

    private static native int nativeSetRenderMirrorMode(long j, boolean z);

    private static native int nativeSetRenderRotation(long j, int i);

    private static native int nativeSetRenderView(long j, DisplayTarget displayTarget);

    private static native void nativeSetSharedEGLContext(long j, Object obj);

    private static native void nativeShowDebugView(long j, boolean z);

    private static native int nativeSnapshot(long j);

    private static native int nativeStartPlay(long j, String str);

    private static native int nativeStartRecord(long j, String str, int i, int i2);

    private static native int nativeStopPlay(long j, boolean z);

    private static native void nativeStopRecord(long j);

    private static native int nativeSwitchStream(long j, String str);

    public static V2TXLivePlayerJni weakToStrongReference(WeakReference<V2TXLivePlayerJni> weakReference) {
        return weakReference.get();
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int enableObserveAudioFrame(boolean z) {
        return nativeEnableObserveAudioFrame(this.mNativeV2TXLivePlayerJni, z);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int enableObserveVideoFrame(boolean z, V2TXLiveDef$V2TXLivePixelFormat v2TXLiveDef$V2TXLivePixelFormat, V2TXLiveDef$V2TXLiveBufferType v2TXLiveDef$V2TXLiveBufferType) {
        GLConstants$PixelFormatType gLConstants$PixelFormatType;
        GLConstants$a gLConstants$a;
        V2TXLiveDef$V2TXLivePixelFormat v2TXLiveDef$V2TXLivePixelFormat2 = V2TXLiveDef$V2TXLivePixelFormat.V2TXLivePixelFormatI420;
        if (v2TXLiveDef$V2TXLivePixelFormat == v2TXLiveDef$V2TXLivePixelFormat2 && v2TXLiveDef$V2TXLiveBufferType == V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeByteArray) {
            gLConstants$PixelFormatType = GLConstants$PixelFormatType.I420;
            gLConstants$a = GLConstants$a.BYTE_ARRAY;
        } else if (v2TXLiveDef$V2TXLivePixelFormat == V2TXLiveDef$V2TXLivePixelFormat.V2TXLivePixelFormatTexture2D && v2TXLiveDef$V2TXLiveBufferType == V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeTexture) {
            gLConstants$PixelFormatType = GLConstants$PixelFormatType.RGBA;
            gLConstants$a = GLConstants$a.TEXTURE_2D;
        } else {
            if (v2TXLiveDef$V2TXLivePixelFormat != v2TXLiveDef$V2TXLivePixelFormat2 || v2TXLiveDef$V2TXLiveBufferType != V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeByteBuffer) {
                LiteavLog.e(TAG, "Enable custom render failed, invalid params. format:" + v2TXLiveDef$V2TXLivePixelFormat + " type:" + v2TXLiveDef$V2TXLiveBufferType);
                return -4;
            }
            gLConstants$PixelFormatType = GLConstants$PixelFormatType.I420;
            gLConstants$a = GLConstants$a.BYTE_BUFFER;
        }
        return nativeEnableCustomRendering(this.mNativeV2TXLivePlayerJni, z, gLConstants$PixelFormatType.getValue(), gLConstants$a.ordinal());
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int enableReceiveSeiMessage(boolean z, int i) {
        return nativeEnableReceiveSeiMessage(this.mNativeV2TXLivePlayerJni, z, i);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int enableVolumeEvaluation(int i) {
        return nativeEnableVolumeEvaluation(this.mNativeV2TXLivePlayerJni, i);
    }

    public void finalize() {
        nativeDestroy(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public ArrayList<V2TXLiveDef$V2TXLiveStreamInfo> getStreamList() {
        return getStreamListFormJsonString(nativeGetStreamList(this.mNativeV2TXLivePlayerJni));
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int isPlaying() {
        return nativeIsPlaying(this.mNativeV2TXLivePlayerJni);
    }

    public void onAudioLoading(Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onAudioLoading(this.mProxy, bundle);
        }
    }

    public void onAudioPlaying(boolean z, Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onAudioPlaying(this.mProxy, z, bundle);
        }
    }

    public void onConnected(Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onConnected(this.mProxy, bundle);
        }
    }

    public void onError(int i, String str, Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onError(this.mProxy, i, str, bundle);
        }
    }

    public void onPlayoutAudioFrame(byte[] bArr, long j, int i, int i2) {
        V2TXLiveDef$V2TXLiveAudioFrame v2TXLiveDef$V2TXLiveAudioFrame = new V2TXLiveDef$V2TXLiveAudioFrame();
        v2TXLiveDef$V2TXLiveAudioFrame.data = bArr;
        v2TXLiveDef$V2TXLiveAudioFrame.timestamp = j;
        v2TXLiveDef$V2TXLiveAudioFrame.sampleRate = i;
        v2TXLiveDef$V2TXLiveAudioFrame.channel = i2;
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onPlayoutAudioFrame(this.mProxy, v2TXLiveDef$V2TXLiveAudioFrame);
        }
    }

    public void onPlayoutVolumeUpdate(int i) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onPlayoutVolumeUpdate(this.mProxy, i);
        }
    }

    public void onReceiveSeiMessage(int i, byte[] bArr) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onReceiveSeiMessage(this.mProxy, i, bArr);
        }
    }

    public void onRecordBegin(int i, String str) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onLocalRecordBegin(this.mProxy, i, str);
        }
    }

    public void onRecordComplete(int i, String str) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onLocalRecordComplete(this.mProxy, i, str);
        }
    }

    public void onRecordProgress(long j, String str) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onLocalRecording(this.mProxy, j, str);
        }
    }

    public void onRenderVideoFrame(int i, int i2, Object obj, int i3, int i4, int i5, int i6, long j, byte[] bArr, ByteBuffer byteBuffer) {
        V2TXLiveDef$V2TXLiveVideoFrame v2TXLiveDef$V2TXLiveVideoFrame = new V2TXLiveDef$V2TXLiveVideoFrame();
        GLConstants$PixelFormatType gLConstants$PixelFormatTypeA = GLConstants$PixelFormatType.a(i);
        int i7 = V2TXLivePlayerJni$1.c[gLConstants$PixelFormatTypeA.ordinal()];
        if (i7 == 1) {
            v2TXLiveDef$V2TXLiveVideoFrame.pixelFormat = V2TXLiveDef$V2TXLivePixelFormat.V2TXLivePixelFormatI420;
        } else if (i7 != 2) {
            LiteavLog.e(TAG, "Invalid pixelFormat. pixelFormat:" + gLConstants$PixelFormatTypeA + ".");
        } else {
            v2TXLiveDef$V2TXLiveVideoFrame.pixelFormat = V2TXLiveDef$V2TXLivePixelFormat.V2TXLivePixelFormatTexture2D;
        }
        GLConstants$a gLConstants$aA = GLConstants$a.a(i2);
        int i8 = V2TXLivePlayerJni$1.d[gLConstants$aA.ordinal()];
        if (i8 == 1) {
            v2TXLiveDef$V2TXLiveVideoFrame.bufferType = V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeByteBuffer;
        } else if (i8 == 2) {
            v2TXLiveDef$V2TXLiveVideoFrame.bufferType = V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeByteArray;
        } else if (i8 != 3) {
            LiteavLog.e(TAG, "Invalid bufferType. bufferType:" + gLConstants$aA + ".");
        } else {
            v2TXLiveDef$V2TXLiveVideoFrame.bufferType = V2TXLiveDef$V2TXLiveBufferType.V2TXLiveBufferTypeTexture;
        }
        V2TXLiveDef$V2TXLiveTexture v2TXLiveDef$V2TXLiveTexture = new V2TXLiveDef$V2TXLiveTexture();
        v2TXLiveDef$V2TXLiveTexture.textureId = i3;
        if (obj instanceof EGLContext) {
            v2TXLiveDef$V2TXLiveTexture.eglContext10 = (EGLContext) obj;
        } else if (obj instanceof android.opengl.EGLContext) {
            v2TXLiveDef$V2TXLiveTexture.eglContext14 = (android.opengl.EGLContext) obj;
        }
        v2TXLiveDef$V2TXLiveVideoFrame.texture = v2TXLiveDef$V2TXLiveTexture;
        v2TXLiveDef$V2TXLiveVideoFrame.data = bArr;
        v2TXLiveDef$V2TXLiveVideoFrame.buffer = byteBuffer;
        v2TXLiveDef$V2TXLiveVideoFrame.width = i4;
        v2TXLiveDef$V2TXLiveVideoFrame.height = i5;
        int i9 = V2TXLivePlayerJni$1.e[l.a(i6).ordinal()];
        if (i9 == 1) {
            v2TXLiveDef$V2TXLiveVideoFrame.rotation = 0;
        } else if (i9 == 2) {
            v2TXLiveDef$V2TXLiveVideoFrame.rotation = 90;
        } else if (i9 == 3) {
            v2TXLiveDef$V2TXLiveVideoFrame.rotation = TXLiveConstants.RENDER_ROTATION_180;
        } else if (i9 != 4) {
            v2TXLiveDef$V2TXLiveVideoFrame.rotation = 0;
        } else {
            v2TXLiveDef$V2TXLiveVideoFrame.rotation = 270;
        }
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onRenderVideoFrame(this.mProxy, v2TXLiveDef$V2TXLiveVideoFrame);
        }
    }

    public void onSnapshotComplete(Bitmap bitmap) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onSnapshotComplete(this.mProxy, bitmap);
        }
    }

    public void onStatisticsUpdate(V2TXLiveDef$V2TXLivePlayerStatistics v2TXLiveDef$V2TXLivePlayerStatistics) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onStatisticsUpdate(this.mProxy, v2TXLiveDef$V2TXLivePlayerStatistics);
        }
    }

    public void onStreamSwitched(int i, String str) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onStreamSwitched(this.mProxy, str, i);
        }
    }

    public void onVideoLoading(Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onVideoLoading(this.mProxy, bundle);
        }
    }

    public void onVideoPlaying(boolean z, Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onVideoPlaying(this.mProxy, z, bundle);
        }
    }

    public void onVideoResolutionChanged(int i, int i2) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onVideoResolutionChanged(this.mProxy, i, i2);
        }
    }

    public void onWarning(int i, String str, Bundle bundle) {
        V2TXLivePlayerObserver v2TXLivePlayerObserver = this.mObserver;
        if (v2TXLivePlayerObserver != null) {
            v2TXLivePlayerObserver.onWarning(this.mProxy, i, str, bundle);
        }
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int pauseAudio() {
        return nativePauseAudio(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int pauseVideo() {
        return nativePauseVideo(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int resumeAudio() {
        return nativeResumeAudio(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int resumeVideo() {
        return nativeResumeVideo(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setCacheParams(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return -2;
        }
        return nativeSetCacheParams(this.mNativeV2TXLivePlayerJni, f, f2);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public void setObserver(V2TXLivePlayerObserver v2TXLivePlayerObserver) {
        this.mObserver = v2TXLivePlayerObserver;
        if (v2TXLivePlayerObserver == null || !(v2TXLivePlayerObserver instanceof com.tencent.live2.impl.a.a)) {
            return;
        }
        enableExtensionCallback(true);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setPlayoutVolume(int i) {
        return nativeSetPlayoutVolume(this.mNativeV2TXLivePlayerJni, i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.live2.V2TXLivePlayer
    public int setProperty(String str, Object obj) {
        synchronized (this) {
            try {
                switch (str.hashCode()) {
                    case 480042124:
                        if (str.equals(V2TXLiveDefInner$TXLivePropertyKey.kV2SetSurfaceSize)) {
                            LiteavLog.i(TAG, "set surface size is unnecessary");
                            return 0;
                        }
                        return nativeSetProperty(this.mNativeV2TXLivePlayerJni, str, obj);
                    case 582452376:
                        if (str.equals(V2TXLiveProperty.kV2ClearLastImage)) {
                            if (obj instanceof Boolean) {
                                this.mClearLastImage = ((Boolean) obj).booleanValue();
                                return 0;
                            }
                            LiteavLog.e(TAG, "setProperty error, key:" + str + ", value:" + obj);
                            return -2;
                        }
                        return nativeSetProperty(this.mNativeV2TXLivePlayerJni, str, obj);
                    case 1120433643:
                        if (str.equals(V2TXLiveDefInner$TXLivePropertyKey.kV2SetSurface)) {
                            if (obj == null) {
                                return nativeSetRenderView(this.mNativeV2TXLivePlayerJni, null);
                            }
                            if (obj instanceof Surface) {
                                return nativeSetRenderView(this.mNativeV2TXLivePlayerJni, new DisplayTarget((Surface) obj));
                            }
                            LiteavLog.e(TAG, "setProperty error, key:" + str + ", value:" + obj);
                            return -2;
                        }
                        return nativeSetProperty(this.mNativeV2TXLivePlayerJni, str, obj);
                    case 1615550654:
                        if (str.equals(V2TXLiveDefInner$TXLivePropertyKey.kV2SetOpenGLContext)) {
                            if ((obj instanceof EGLContext) || (obj instanceof android.opengl.EGLContext)) {
                                nativeSetSharedEGLContext(this.mNativeV2TXLivePlayerJni, obj);
                                return 0;
                            }
                            LiteavLog.e(TAG, "setProperty error, key:" + str + ", value:" + obj);
                            return -2;
                        }
                        return nativeSetProperty(this.mNativeV2TXLivePlayerJni, str, obj);
                    default:
                        return nativeSetProperty(this.mNativeV2TXLivePlayerJni, str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderFillMode(V2TXLiveDef$V2TXLiveFillMode v2TXLiveDef$V2TXLiveFillMode) {
        GLConstants$GLScaleType gLConstants$GLScaleType;
        int i = V2TXLivePlayerJni$1.b[v2TXLiveDef$V2TXLiveFillMode.ordinal()];
        if (i != 1) {
            gLConstants$GLScaleType = i != 2 ? GLConstants$GLScaleType.FIT_CENTER : GLConstants$GLScaleType.FILL;
        } else {
            gLConstants$GLScaleType = GLConstants$GLScaleType.CENTER_CROP;
        }
        return nativeSetRenderFillMode(this.mNativeV2TXLivePlayerJni, gLConstants$GLScaleType.mValue);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderMirrorMode(boolean z) {
        return nativeSetRenderMirrorMode(this.mNativeV2TXLivePlayerJni, z);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderRotation(V2TXLiveDef$V2TXLiveRotation v2TXLiveDef$V2TXLiveRotation) {
        l lVar;
        int i = V2TXLivePlayerJni$1.a[v2TXLiveDef$V2TXLiveRotation.ordinal()];
        if (i == 1) {
            lVar = l.ROTATION_90;
        } else if (i != 2) {
            lVar = i != 3 ? l.NORMAL : l.ROTATION_270;
        } else {
            lVar = l.ROTATION_180;
        }
        return nativeSetRenderRotation(this.mNativeV2TXLivePlayerJni, lVar.mValue);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderView(TXCloudVideoView tXCloudVideoView) {
        return nativeSetRenderView(this.mNativeV2TXLivePlayerJni, tXCloudVideoView != null ? new DisplayTarget(tXCloudVideoView) : null);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public void showDebugView(boolean z) {
        nativeShowDebugView(this.mNativeV2TXLivePlayerJni, z);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int snapshot() {
        return nativeSnapshot(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int startLivePlay(String str) {
        return nativeStartPlay(this.mNativeV2TXLivePlayerJni, str);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int startLocalRecording(V2TXLiveDef$V2TXLiveLocalRecordingParams v2TXLiveDef$V2TXLiveLocalRecordingParams) {
        if (v2TXLiveDef$V2TXLiveLocalRecordingParams == null || TextUtils.isEmpty(v2TXLiveDef$V2TXLiveLocalRecordingParams.filePath)) {
            return -2;
        }
        return nativeStartRecord(this.mNativeV2TXLivePlayerJni, v2TXLiveDef$V2TXLiveLocalRecordingParams.filePath, v2TXLiveDef$V2TXLiveLocalRecordingParams.recordMode.ordinal(), v2TXLiveDef$V2TXLiveLocalRecordingParams.interval);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public void stopLocalRecording() {
        nativeStopRecord(this.mNativeV2TXLivePlayerJni);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int stopPlay() {
        return nativeStopPlay(this.mNativeV2TXLivePlayerJni, this.mClearLastImage);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int switchStream(String str) {
        if (!TextUtils.isEmpty(str)) {
            return nativeSwitchStream(this.mNativeV2TXLivePlayerJni, str);
        }
        LiteavLog.e(TAG, "Invalid params.");
        return -2;
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderView(TextureView textureView) {
        return nativeSetRenderView(this.mNativeV2TXLivePlayerJni, textureView != null ? new DisplayTarget(textureView) : null);
    }

    @Override // com.tencent.live2.V2TXLivePlayer
    public int setRenderView(SurfaceView surfaceView) {
        return nativeSetRenderView(this.mNativeV2TXLivePlayerJni, surfaceView != null ? new DisplayTarget(surfaceView) : null);
    }

    public void onNetworkQuality(int i) {
    }

    public void onPlayNetStatus(Bundle bundle) {
    }

    public void onPlayEvent(int i, Bundle bundle) {
    }
}
