package com.tencent.liteav.trtc;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.liteav.base.ThreadUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.SoLoader;
import com.tencent.liteav.base.util.f;
import com.tencent.liteav.base.util.l;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioParallelParams;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioRecordingParams;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioVolumeEvaluateParams;
import com.tencent.trtc.TRTCCloudDef$TRTCLocalRecordingParams;
import com.tencent.trtc.TRTCCloudDef$TRTCNetworkQosParam;
import com.tencent.trtc.TRTCCloudDef$TRTCParams;
import com.tencent.trtc.TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishCDNParam;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishTarget;
import com.tencent.trtc.TRTCCloudDef$TRTCQuality;
import com.tencent.trtc.TRTCCloudDef$TRTCScreenShareParams;
import com.tencent.trtc.TRTCCloudDef$TRTCSpeedTestParams;
import com.tencent.trtc.TRTCCloudDef$TRTCStreamEncoderParam;
import com.tencent.trtc.TRTCCloudDef$TRTCStreamMixingConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCSwitchRoomConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCTexture;
import com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCVideoEncParam;
import com.tencent.trtc.TRTCCloudDef$TRTCVideoFrame;
import com.tencent.trtc.TRTCCloudDef$TRTCVolumeInfo;
import com.tencent.trtc.TRTCCloudListener;
import com.tencent.trtc.TRTCCloudListener$TRTCAudioFrameListener;
import com.tencent.trtc.TRTCCloudListener$TRTCSnapshotListener;
import com.tencent.trtc.TRTCCloudListener$TRTCVideoFrameListener;
import com.tencent.trtc.TRTCCloudListener$TRTCVideoRenderListener;
import defpackage.xm5;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::trtc")
public class TrtcCloudJni {
    private static final Object INIT_LOCK = new Object();
    private static final String TAG = "TrtcCloudJni";
    private static boolean mHasInited = false;
    private TRTCCloudListener$TRTCAudioFrameListener mAudioFrameListener;
    private TRTCCloudListener$TRTCVideoFrameListener mCalledGLCreatedFrameListener;
    private final HashSet<View> mFloatingWindowSet;
    private final ReentrantReadWriteLock$ReadLock mJniReadLock;
    private final ReentrantReadWriteLock$WriteLock mJniWriteLock;
    private TRTCCloudListener mListener;
    private Handler mListenerHandler;
    private List<TRTCCloudListener> mListenerList;
    private String mLocalUserId;
    private final TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> mLocalVideoRenderListenerWrapper;
    private long mNativeTrtcCloudJni;
    private final ReentrantReadWriteLock mReadWriteLock;
    private final Map<String, TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener>> mRemoteVideoRenderListenerMap;
    private final TrtcCloudJni$a<TRTCCloudListener$TRTCVideoFrameListener> mVideoFrameListenerWrapper;

    static {
        SoLoader.loadAllLibraries();
    }

    public TrtcCloudJni(long j, boolean z) {
        this.mNativeTrtcCloudJni = 0L;
        this.mLocalUserId = "";
        this.mListenerList = new CopyOnWriteArrayList();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadWriteLock = reentrantReadWriteLock;
        this.mJniReadLock = reentrantReadWriteLock.readLock();
        this.mJniWriteLock = reentrantReadWriteLock.writeLock();
        this.mFloatingWindowSet = new HashSet<>();
        if (j == 0) {
            this.mNativeTrtcCloudJni = nativeCreatePipeline(this, z);
        } else {
            this.mNativeTrtcCloudJni = nativeCreateSubCloud(this, j);
        }
        this.mVideoFrameListenerWrapper = new TrtcCloudJni$a<>((byte) 0);
        this.mLocalVideoRenderListenerWrapper = new TrtcCloudJni$a<>((byte) 0);
        this.mRemoteVideoRenderListenerMap = new HashMap();
        this.mListenerHandler = new Handler(Looper.getMainLooper());
    }

    private List<TRTCCloudListener> CopyOnReadListeners() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.mListenerList);
        TRTCCloudListener tRTCCloudListener = this.mListener;
        if (tRTCCloudListener != null && !copyOnWriteArrayList.contains(tRTCCloudListener)) {
            copyOnWriteArrayList.add(tRTCCloudListener);
        }
        return copyOnWriteArrayList;
    }

    public static /* synthetic */ void access$lambda$0(TrtcCloudJni trtcCloudJni) {
        trtcCloudJni.hideFloatingWindow();
    }

    private static int convertPixelFrameRotationToTRTCVideoRotation(l lVar) {
        int i = TrtcCloudJni$1.a[lVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    return 0;
                }
            }
        }
        return i2;
    }

    private static l covertTRTCVideoRotationToPixelFrameRotation(int i) {
        if (i == 1) {
            return l.ROTATION_90;
        }
        if (i != 2) {
            return i != 3 ? l.NORMAL : l.ROTATION_270;
        }
        return l.ROTATION_180;
    }

    public static Bundle createExtraInfoBundle(String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        return bundle;
    }

    private Bundle extraToBundle(String str) {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    String[] strArr = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr[i] = jSONArray.getString(i);
                    }
                    bundle.putStringArray(next, strArr);
                } else if (obj instanceof Integer) {
                    bundle.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof String) {
                    bundle.putString(next, (String) obj);
                }
            }
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            return bundle;
        }
    }

    public static long getGLContextNativeHandle(Object obj) {
        return TRTCDefConverter.getGLContextNativeHandle(obj);
    }

    private void hideFloatingWindow() {
        WindowManager windowManager;
        if (this.mFloatingWindowSet.isEmpty()) {
            return;
        }
        for (View view : this.mFloatingWindowSet) {
            if (view != null && (windowManager = (WindowManager) view.getContext().getSystemService("window")) != null) {
                windowManager.removeViewImmediate(view);
            }
        }
        this.mFloatingWindowSet.clear();
    }

    public static void init(int i) {
        synchronized (INIT_LOCK) {
            try {
                if (!mHasInited) {
                    mHasInited = true;
                    nativeGlobalInit(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean isCustomPreprocessSupportedBufferType(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    private static boolean isCustomPreprocessSupportedFormatType(int i) {
        return i == 1 || i == 4 || i == 5 || i == 2;
    }

    private static boolean isCustomRenderSupportedBufferType(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    private static boolean isCustomRenderSupportedFormatType(int i) {
        return i == 1 || i == 4 || i == 5 || i == 2;
    }

    public static boolean isInUIThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static /* synthetic */ void lambda$enterRoom$0(TrtcCloudJni trtcCloudJni) {
        trtcCloudJni.onEnterRoom(-3316);
        trtcCloudJni.onError(-3316, "enter room param null");
    }

    public static /* synthetic */ void lambda$onSnapshotComplete$2(TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener, Bitmap bitmap) {
        if (tRTCCloudListener$TRTCSnapshotListener != null) {
            tRTCCloudListener$TRTCSnapshotListener.onSnapshotComplete(bitmap);
        }
    }

    public static /* synthetic */ void lambda$startScreenCapture$1(TrtcCloudJni trtcCloudJni, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        trtcCloudJni.showFloatingWindow(tRTCCloudDef$TRTCScreenShareParams.floatingView);
    }

    private static native String nativeCallExperimentalAPI(long j, String str);

    private static native void nativeConnectOtherRoom(long j, String str);

    private static native long nativeCreateAITranscriberManager(long j);

    private static native long nativeCreateAudioEffectManager(long j);

    private static native long nativeCreateBeautyManager(long j);

    private static native long nativeCreateDeviceManager(long j);

    private static native long nativeCreatePipeline(TrtcCloudJni trtcCloudJni, boolean z);

    private static native long nativeCreateSubCloud(TrtcCloudJni trtcCloudJni, long j);

    private static native void nativeDestroyPipeline(long j);

    private static native void nativeDisconnectOtherRoom(long j);

    private static native void nativeEnable3DSpatialAudioEffect(long j, boolean z);

    private static native void nativeEnableAudioFrameNotification(long j, boolean z);

    private static native void nativeEnableAudioVolumeEvaluation(long j, boolean z, int i, boolean z2, boolean z3, boolean z4);

    private static native void nativeEnableCustomAudioCapture(long j, boolean z);

    private static native void nativeEnableCustomAudioRendering(long j, boolean z);

    private static native void nativeEnableCustomVideoCapture(long j, int i, boolean z);

    private static native void nativeEnableEncSmallVideoStream(long j, boolean z, TrtcCloudJni$VideoEncParams trtcCloudJni$VideoEncParams);

    private static native void nativeEnableMixExternalAudioFrame(long j, boolean z, boolean z2);

    private static native int nativeEnablePayloadPrivateEncryption(long j, boolean z, TrtcCloudJni$PayloadPrivateEncryptionConfig trtcCloudJni$PayloadPrivateEncryptionConfig);

    private static native void nativeEnableVideoCustomPreprocess(long j, boolean z, int i, int i2);

    private static native void nativeEnableVideoCustomRender(long j, boolean z, String str, int i, int i2, int i3);

    private static native void nativeEnterRoom(long j, TrtcCloudJni$EnterRoomParams trtcCloudJni$EnterRoomParams, int i);

    private static native void nativeExitRoom(long j);

    private static native int nativeGetAudioCaptureVolume(long j);

    private static native int nativeGetAudioPlayoutVolume(long j);

    private static native void nativeGetCustomAudioRenderingFrame(long j, byte[] bArr, int i, int i2);

    private static native void nativeGlobalInit(int i);

    private static native void nativeGlobalUninit();

    private static native int nativeMixExternalAudioFrame(long j, TrtcCloudJni$AudioFrame trtcCloudJni$AudioFrame);

    private static native void nativeMuteAllRemoteAudio(long j, boolean z);

    private static native void nativeMuteAllRemoteVideoStreams(long j, boolean z);

    private static native void nativeMuteLocalAudio(long j, boolean z);

    private static native void nativeMuteLocalVideo(long j, int i, boolean z);

    private static native void nativeMuteRemoteAudio(long j, String str, boolean z);

    private static native void nativeMuteRemoteVideoStream(long j, String str, int i, boolean z);

    private static native void nativePauseScreenCapture(long j, int i);

    private static native void nativeResumeScreenCapture(long j, int i);

    private static native void nativeSendCustomAudioData(long j, TrtcCloudJni$AudioFrame trtcCloudJni$AudioFrame);

    private static native boolean nativeSendCustomCmdMsg(long j, int i, byte[] bArr, boolean z, boolean z2);

    private static native void nativeSendCustomVideoData(long j, int i, int i2, int i3, Object obj, int i4, int i5, int i6, int i7, long j2, byte[] bArr, ByteBuffer byteBuffer);

    private static native boolean nativeSendSEIMsg(long j, byte[] bArr, int i);

    private static native void nativeSet3DSpatialReceivingRange(long j, String str, int i);

    private static native void nativeSetAudioCaptureVolume(long j, int i);

    private static native void nativeSetAudioPlayoutVolume(long j, int i);

    private static native void nativeSetAudioQuality(long j, int i);

    private static native int nativeSetCapturedAudioFrameCallbackFormat(long j, int i, int i2, int i3, int i4);

    private static native void nativeSetConsoleEnabled(boolean z);

    private static native void nativeSetDefaultStreamRecvMode(long j, boolean z, boolean z2);

    private static native void nativeSetGSensorMode(long j, int i, int i2);

    private static native void nativeSetGravitySensorAdaptiveMode(long j, int i);

    private static native void nativeSetListenerHandler(long j, Handler handler);

    private static native int nativeSetLocalProcessedAudioFrameCallbackFormat(long j, int i, int i2, int i3, int i4);

    private static native void nativeSetLocalViewFillMode(long j, int i);

    private static native void nativeSetLocalViewMirror(long j, int i);

    private static native void nativeSetLocalViewRotation(long j, int i);

    private static native void nativeSetLogCompressEnabled(boolean z);

    private static native void nativeSetLogLevel(int i);

    private static native void nativeSetLogPath(String str);

    private static native void nativeSetMixExternalAudioVolume(long j, int i, int i2);

    private static native void nativeSetMixTranscodingConfig(long j, TrtcCloudJni$TranscodingConfig trtcCloudJni$TranscodingConfig);

    private static native int nativeSetMixedPlayAudioFrameCallbackFormat(long j, int i, int i2, int i3, int i4);

    private static native void nativeSetNetworkQosParam(long j, int i, int i2);

    private static native void nativeSetPerspectiveCorrectionPoints(long j, String str, float[] fArr, float[] fArr2);

    private static native void nativeSetPriorRemoteVideoStreamType(long j, int i);

    private static native void nativeSetRemoteAudioParallelParams(long j, TrtcCloudJni$AudioParallelParams trtcCloudJni$AudioParallelParams);

    private static native void nativeSetRemoteAudioVolume(long j, String str, int i);

    private static native void nativeSetRemoteVideoStreamType(long j, String str, int i);

    private static native void nativeSetRemoteViewFillMode(long j, String str, int i, int i2);

    private static native void nativeSetRemoteViewMirror(long j, String str, int i, int i2);

    private static native void nativeSetRemoteViewRotation(long j, String str, int i, int i2);

    private static native void nativeSetSystemAudioLoopbackVolume(long j, int i);

    private static native void nativeSetVideoEncoderMirror(long j, boolean z);

    private static native void nativeSetVideoEncoderParams(long j, int i, TrtcCloudJni$VideoEncParams trtcCloudJni$VideoEncParams);

    private static native void nativeSetVideoEncoderRotation(long j, int i);

    private static native void nativeSetVideoMuteImage(long j, Bitmap bitmap, int i);

    private static native void nativeSetWatermark(long j, Bitmap bitmap, int i, float f, float f2, float f3);

    private static native void nativeShowDashboardManager(long j, int i);

    private static native void nativeSnapshotVideo(long j, String str, int i, int i2, TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener);

    private static native int nativeStartAudioRecording(long j, TrtcCloudJni$AudioRecordingParams trtcCloudJni$AudioRecordingParams);

    private static native void nativeStartLocalAudio(long j);

    private static native void nativeStartLocalAudioWithQuality(long j, int i);

    private static native void nativeStartLocalPreview(long j, boolean z, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartLocalRecording(long j, TrtcCloudJni$LocalRecordingParams trtcCloudJni$LocalRecordingParams);

    private static native void nativeStartPublishCDNStream(long j, TrtcCloudJni$PublishCDNParams trtcCloudJni$PublishCDNParams);

    private static native void nativeStartPublishMediaStream(long j, TrtcCloudJni$PublishTarget trtcCloudJni$PublishTarget, TrtcCloudJni$StreamEncoderParam trtcCloudJni$StreamEncoderParam, TrtcCloudJni$StreamMixingConfig trtcCloudJni$StreamMixingConfig);

    private static native void nativeStartPublishing(long j, String str, int i);

    private static native void nativeStartRemoteView(long j, String str, int i, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartRemoteViewWithoutStreamType(long j, String str, TXCloudVideoView tXCloudVideoView);

    private static native void nativeStartScreenCapture(long j, int i, TrtcCloudJni$VideoEncParams trtcCloudJni$VideoEncParams, TrtcCloudJni$ScreenShareParams trtcCloudJni$ScreenShareParams);

    private static native void nativeStartSpeedTest(long j, TrtcCloudJni$SpeedTestParams trtcCloudJni$SpeedTestParams);

    private static native void nativeStartSystemAudioLoopback(long j);

    private static native void nativeStopAllRemoteView(long j);

    private static native void nativeStopAudioRecording(long j);

    private static native void nativeStopLocalAudio(long j);

    private static native void nativeStopLocalPreview(long j);

    private static native void nativeStopLocalRecording(long j);

    private static native void nativeStopPublishCDNStream(long j);

    private static native void nativeStopPublishMediaStream(long j, String str);

    private static native void nativeStopPublishing(long j);

    private static native void nativeStopRemoteView(long j, String str, int i);

    private static native void nativeStopRemoteViewWithoutStreamType(long j, String str);

    private static native void nativeStopScreenCapture(long j, int i);

    private static native void nativeStopSpeedTest(long j);

    private static native void nativeStopSystemAudioLoopback(long j);

    private static native void nativeSwitchRole(long j, int i);

    private static native void nativeSwitchRoleWithPrivateMapKey(long j, int i, String str);

    private static native void nativeSwitchRoom(long j, TrtcCloudJni$SwitchRoomConfig trtcCloudJni$SwitchRoomConfig);

    private static native void nativeUpdateLocalView(long j, TXCloudVideoView tXCloudVideoView);

    private static native void nativeUpdateOtherRoomForwardMode(long j, String str);

    private static native void nativeUpdatePublishMediaStream(long j, String str, TrtcCloudJni$PublishTarget trtcCloudJni$PublishTarget, TrtcCloudJni$StreamEncoderParam trtcCloudJni$StreamEncoderParam, TrtcCloudJni$StreamMixingConfig trtcCloudJni$StreamMixingConfig);

    private static native void nativeUpdateRemote3DSpatialPosition(long j, String str, int[] iArr);

    private static native void nativeUpdateRemoteView(long j, String str, int i, TXCloudVideoView tXCloudVideoView);

    private static native void nativeUpdateSelf3DSpatialPosition(long j, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3);

    private void runOnListenerThread(Runnable runnable) {
        Handler handler = this.mListenerHandler;
        if (Looper.myLooper() != handler.getLooper()) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public static void setConsoleEnabled(boolean z) {
        nativeSetConsoleEnabled(z);
    }

    public static void setLogCompressEnabled(boolean z) {
        nativeSetLogCompressEnabled(z);
    }

    public static void setLogDirPath(String str) {
        nativeSetLogPath(str);
    }

    public static void setLogLevel(int i) {
        nativeSetLogLevel(i);
    }

    private void showFloatingWindow(View view) {
        int i;
        if (view == null) {
            return;
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 23 && !Settings.canDrawOverlays(view.getContext())) {
            LiteavLog.e(TAG, "can't show floating window for no drawing overlay permission");
            return;
        }
        if (this.mFloatingWindowSet.contains(view)) {
            LiteavLog.i(TAG, "the window has been added");
            return;
        }
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        if (windowManager == null) {
            LiteavLog.e(TAG, "get windowManager error");
            return;
        }
        this.mFloatingWindowSet.add(view);
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 26) {
            i = 2038;
        } else {
            i = LiteavSystemInfo.getSystemOSVersionInt() > 24 ? 2002 : TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
        }
        WindowManager$LayoutParams windowManager$LayoutParams = new WindowManager$LayoutParams(i);
        windowManager$LayoutParams.flags = 8 | 262144;
        windowManager$LayoutParams.width = -2;
        windowManager$LayoutParams.height = -2;
        windowManager$LayoutParams.format = -3;
        windowManager.addView(view, windowManager$LayoutParams);
    }

    public static void uninit() {
        synchronized (INIT_LOCK) {
            try {
                if (mHasInited) {
                    mHasInited = false;
                    nativeGlobalUninit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addListener(TRTCCloudListener tRTCCloudListener) {
        if (tRTCCloudListener == null || this.mListenerList.contains(tRTCCloudListener)) {
            return;
        }
        this.mListenerList.add(tRTCCloudListener);
    }

    public String callExperimentalAPI(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                return nativeCallExperimentalAPI(j, str);
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void connectOtherRoom(String str) {
        long j = this.mNativeTrtcCloudJni;
        if (j != 0) {
            nativeConnectOtherRoom(j, str);
        }
    }

    public long createAITranscriberManager() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeCreateAITranscriberManager(j) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public long createAudioEffectManager() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeCreateAudioEffectManager(j) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public long createBeautyManager() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeCreateBeautyManager(j) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public ByteBuffer createByteBuffer(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    public long createDeviceManager() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeCreateDeviceManager(j) : 0L;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public TRTCCloudDef$TRTCVideoFrame createTRTCVideoFrame(int i, int i2, Object obj, int i3, int i4, int i5, int i6, long j, byte[] bArr, ByteBuffer byteBuffer) {
        TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame = new TRTCCloudDef$TRTCVideoFrame();
        tRTCCloudDef$TRTCVideoFrame.pixelFormat = i;
        tRTCCloudDef$TRTCVideoFrame.bufferType = i2;
        TRTCCloudDef$TRTCTexture tRTCCloudDef$TRTCTexture = new TRTCCloudDef$TRTCTexture();
        tRTCCloudDef$TRTCVideoFrame.texture = tRTCCloudDef$TRTCTexture;
        tRTCCloudDef$TRTCTexture.textureId = i3;
        if (obj instanceof EGLContext) {
            tRTCCloudDef$TRTCTexture.eglContext10 = (EGLContext) obj;
        } else if (LiteavSystemInfo.getSystemOSVersionInt() >= 17 && (obj instanceof android.opengl.EGLContext)) {
            tRTCCloudDef$TRTCVideoFrame.texture.eglContext14 = (android.opengl.EGLContext) obj;
        }
        tRTCCloudDef$TRTCVideoFrame.data = bArr;
        tRTCCloudDef$TRTCVideoFrame.buffer = byteBuffer;
        tRTCCloudDef$TRTCVideoFrame.width = i4;
        tRTCCloudDef$TRTCVideoFrame.height = i5;
        tRTCCloudDef$TRTCVideoFrame.timestamp = j;
        tRTCCloudDef$TRTCVideoFrame.rotation = convertPixelFrameRotationToTRTCVideoRotation(l.a(i6));
        return tRTCCloudDef$TRTCVideoFrame;
    }

    public void destroy() {
        this.mJniWriteLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeDestroyPipeline(j);
                this.mNativeTrtcCloudJni = 0L;
            }
            this.mListenerList.clear();
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    public void disconnectOtherRoom() {
        long j = this.mNativeTrtcCloudJni;
        if (j != 0) {
            nativeDisconnectOtherRoom(j);
        }
    }

    public void enable3DSpatialAudioEffect(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnable3DSpatialAudioEffect(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableAudioVolumeEvaluation(boolean z, TRTCCloudDef$TRTCAudioVolumeEvaluateParams tRTCCloudDef$TRTCAudioVolumeEvaluateParams) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCAudioVolumeEvaluateParams != null) {
                nativeEnableAudioVolumeEvaluation(j, z, tRTCCloudDef$TRTCAudioVolumeEvaluateParams.interval, tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enableVadDetection, tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enablePitchCalculation, tRTCCloudDef$TRTCAudioVolumeEvaluateParams.enableSpectrumCalculation);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomAudioCapture(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnableCustomAudioCapture(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomAudioRendering(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnableCustomAudioRendering(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableCustomVideoCapture(int i, boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnableCustomVideoCapture(j, i, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int enableEncSmallVideoStream(boolean z, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnableEncSmallVideoStream(j, z, tRTCCloudDef$TRTCVideoEncParam == null ? null : new TrtcCloudJni$VideoEncParams(tRTCCloudDef$TRTCVideoEncParam));
            }
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enableMixExternalAudioFrame(boolean z, boolean z2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnableMixExternalAudioFrame(j, z, z2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int enablePayloadPrivateEncryption(boolean z, TRTCCloudDef$TRTCPayloadPrivateEncryptionConfig tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig) {
        int iNativeEnablePayloadPrivateEncryption;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                iNativeEnablePayloadPrivateEncryption = nativeEnablePayloadPrivateEncryption(j, z, tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig == null ? null : new TrtcCloudJni$PayloadPrivateEncryptionConfig(tRTCCloudDef$TRTCPayloadPrivateEncryptionConfig));
            } else {
                iNativeEnablePayloadPrivateEncryption = -1;
            }
            return iNativeEnablePayloadPrivateEncryption;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void enterRoom(TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams, int i) {
        if (tRTCCloudDef$TRTCParams == null) {
            LiteavLog.e(TAG, "enterRoom param is null");
            runOnListenerThread(a.a(this));
            return;
        }
        this.mJniReadLock.lock();
        try {
            this.mLocalUserId = tRTCCloudDef$TRTCParams.userId;
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeEnterRoom(j, new TrtcCloudJni$EnterRoomParams(tRTCCloudDef$TRTCParams), i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void exitRoom() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeExitRoom(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getAudioCaptureVolume() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeGetAudioCaptureVolume(j) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getAudioPlayoutVolume() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeGetAudioPlayoutVolume(j) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void getCustomAudioRenderingFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeGetCustomAudioRenderingFrame(j, tRTCCloudDef$TRTCAudioFrame.data, tRTCCloudDef$TRTCAudioFrame.sampleRate, tRTCCloudDef$TRTCAudioFrame.channel);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int getFrameBufferType(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.bufferType;
    }

    public byte[] getFrameByteArray(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.data;
    }

    public ByteBuffer getFrameByteBuffer(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.buffer;
    }

    public Object getFrameEglContext(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return LiteavSystemInfo.getSystemOSVersionInt() >= 17 ? tRTCCloudDef$TRTCVideoFrame.texture.eglContext14 : tRTCCloudDef$TRTCVideoFrame.texture.eglContext10;
    }

    public int getFrameHeight(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.height;
    }

    public int getFramePixelFormat(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.pixelFormat;
    }

    public long getFramePts(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.timestamp;
    }

    public int getFrameRotation(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return covertTRTCVideoRotationToPixelFrameRotation(tRTCCloudDef$TRTCVideoFrame.rotation).mValue;
    }

    public int getFrameTextureId(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.texture.textureId;
    }

    public int getFrameWidth(TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        return tRTCCloudDef$TRTCVideoFrame.width;
    }

    public long getTrtcCloudJni() {
        this.mJniReadLock.lock();
        try {
            return this.mNativeTrtcCloudJni;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int mixExternalAudioFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                return nativeMixExternalAudioFrame(j, new TrtcCloudJni$AudioFrame(tRTCCloudDef$TRTCAudioFrame));
            }
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteAllRemoteAudio(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteAllRemoteAudio(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteAllRemoteVideoStreams(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteAllRemoteVideoStreams(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteLocalAudio(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteLocalAudio(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteLocalVideo(int i, boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteLocalVideo(j, i, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteRemoteAudio(String str, boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteRemoteAudio(j, str, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void muteRemoteVideoStream(String str, int i, boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeMuteRemoteVideoStream(j, str, i, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void onAudioCaptureProcessedData(byte[] bArr, long j, int i, int i2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = j;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudListener$TRTCAudioFrameListener.onCapturedAudioFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    public void onAudioMixedAllData(byte[] bArr, int i, int i2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = 0L;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudListener$TRTCAudioFrameListener.onMixedAllAudioFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    public void onAudioPlayoutData(byte[] bArr, long j, int i, int i2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = j;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudListener$TRTCAudioFrameListener.onMixedPlayAudioFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    public void onAudioRemoteStreamData(String str, byte[] bArr, long j, int i, int i2, byte[] bArr2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = j;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudDef$TRTCAudioFrame.extraData = bArr2;
        tRTCCloudListener$TRTCAudioFrameListener.onRemoteUserAudioFrame(tRTCCloudDef$TRTCAudioFrame, str);
    }

    public void onAudioRouteChanged(int i, int i2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onAudioRouteChanged(i, i2);
        }
    }

    public void onCameraDidReady() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onCameraDidReady();
        }
    }

    public void onCdnStreamStateChanged(String str, int i, int i2, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onCdnStreamStateChanged(str, i, i2, str2, null);
        }
    }

    public void onConnectOtherRoom(String str, int i, String str2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectOtherRoom(str, i, str2);
        }
    }

    public void onConnectionLost() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectionLost();
        }
    }

    public void onConnectionRecovery() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onConnectionRecovery();
        }
    }

    public void onDisConnectOtherRoom(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onDisConnectOtherRoom(i, str);
        }
    }

    public void onEarMonitoringData(byte[] bArr, int i, int i2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = 0L;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudListener$TRTCAudioFrameListener.onVoiceEarMonitorAudioFrame(tRTCCloudDef$TRTCAudioFrame);
    }

    public void onEnterRoom(int i) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onEnterRoom(i);
        }
    }

    public void onError(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onError(i, str, null);
        }
    }

    public void onExitRoom(int i) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onExitRoom(i);
        }
        synchronized (this.mLocalVideoRenderListenerWrapper) {
            this.mLocalVideoRenderListenerWrapper.d = null;
        }
        synchronized (this.mRemoteVideoRenderListenerMap) {
            this.mRemoteVideoRenderListenerMap.clear();
        }
    }

    public void onExperimentalEvent(String str, String str2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onExperimentalEvent(str, str2);
        }
    }

    public void onFirstAudioFrame(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onFirstAudioFrame(str);
        }
    }

    public void onFirstVideoFrame(String str, int i, int i2, int i3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onFirstVideoFrame(str, i, i2, i3);
        }
    }

    public void onGLContextCreated() {
        synchronized (this.mVideoFrameListenerWrapper) {
            this.mCalledGLCreatedFrameListener = this.mVideoFrameListenerWrapper.d;
        }
        LiteavLog.i(TAG, "onGLContextCreated " + this.mCalledGLCreatedFrameListener);
        TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCCloudListener$TRTCVideoFrameListener != null) {
            tRTCCloudListener$TRTCVideoFrameListener.onGLContextCreated();
        }
    }

    public void onGLContextDestroy() {
        LiteavLog.i(TAG, "onGLContextDestroy " + this.mCalledGLCreatedFrameListener);
        TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCCloudListener$TRTCVideoFrameListener != null) {
            tRTCCloudListener$TRTCVideoFrameListener.onGLContextDestory();
            this.mCalledGLCreatedFrameListener = null;
        }
    }

    public byte[] onLocalAudioStreamData(byte[] bArr, long j, int i, int i2) {
        TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener = this.mAudioFrameListener;
        if (tRTCCloudListener$TRTCAudioFrameListener == null) {
            return null;
        }
        TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame = new TRTCCloudDef$TRTCAudioFrame();
        tRTCCloudDef$TRTCAudioFrame.data = bArr;
        tRTCCloudDef$TRTCAudioFrame.timestamp = j;
        tRTCCloudDef$TRTCAudioFrame.sampleRate = i;
        tRTCCloudDef$TRTCAudioFrame.channel = i2;
        tRTCCloudListener$TRTCAudioFrameListener.onLocalProcessedAudioFrame(tRTCCloudDef$TRTCAudioFrame);
        byte[] bArr2 = tRTCCloudDef$TRTCAudioFrame.extraData;
        if (bArr2 == null) {
            return null;
        }
        if (bArr2.length <= 100) {
            return bArr2;
        }
        LiteavLog.w(TAG, "Audioframe.extraData length need to be under 100!");
        return null;
    }

    public void onLocalRecordBegin(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordBegin(i, str);
        }
    }

    public void onLocalRecordComplete(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordComplete(i, str);
        }
    }

    public void onLocalRecordFragment(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecordFragment(str);
        }
    }

    public void onLocalRecording(long j, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onLocalRecording(j, str);
        }
    }

    public void onMicDidReady() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onMicDidReady();
        }
    }

    public void onMissCustomCmdMsg(String str, int i, int i2, int i3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onMissCustomCmdMsg(str, i, i2, i3);
        }
    }

    public void onNetworkQuality(int i, String[] strArr, int[] iArr) {
        if (CopyOnReadListeners().size() == 0) {
            return;
        }
        TRTCCloudDef$TRTCQuality tRTCCloudDef$TRTCQuality = new TRTCCloudDef$TRTCQuality();
        tRTCCloudDef$TRTCQuality.userId = "";
        tRTCCloudDef$TRTCQuality.quality = i;
        ArrayList<TRTCCloudDef$TRTCQuality> arrayList = new ArrayList<>();
        if (strArr != null && strArr.length != 0 && iArr != null && iArr.length != 0 && iArr.length == strArr.length) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                TRTCCloudDef$TRTCQuality tRTCCloudDef$TRTCQuality2 = new TRTCCloudDef$TRTCQuality();
                tRTCCloudDef$TRTCQuality2.userId = strArr[i2];
                tRTCCloudDef$TRTCQuality2.quality = iArr[i2];
                arrayList.add(tRTCCloudDef$TRTCQuality2);
            }
        }
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onNetworkQuality(tRTCCloudDef$TRTCQuality, arrayList);
        }
    }

    public void onPreprocessVideoFrame(int i, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame2) {
        TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener = this.mCalledGLCreatedFrameListener;
        if (tRTCCloudListener$TRTCVideoFrameListener == null || tRTCCloudListener$TRTCVideoFrameListener == null) {
            return;
        }
        tRTCCloudListener$TRTCVideoFrameListener.onProcessVideoFrame(tRTCCloudDef$TRTCVideoFrame, tRTCCloudDef$TRTCVideoFrame2);
    }

    public void onRecvCustomCmdMsg(String str, int i, int i2, byte[] bArr) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRecvCustomCmdMsg(str, i, i2, bArr);
        }
    }

    public void onRemoteAudioStatusUpdated(String str, int i, int i2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteAudioStatusUpdated(str, i, i2, null);
        }
    }

    public void onRemoteVideoStatusUpdated(String str, int i, int i2, int i3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteVideoStatusUpdated(str, i, i2, i3, null);
        }
    }

    public void onRenderVideoFrame(String str, int i, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener;
        if (TextUtils.isEmpty(str)) {
            str = this.mLocalUserId;
            tRTCCloudListener$TRTCVideoRenderListener = this.mLocalVideoRenderListenerWrapper.d;
        } else {
            TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a = this.mRemoteVideoRenderListenerMap.get(str);
            tRTCCloudListener$TRTCVideoRenderListener = trtcCloudJni$a == null ? null : trtcCloudJni$a.d;
        }
        if (tRTCCloudListener$TRTCVideoRenderListener != null) {
            tRTCCloudListener$TRTCVideoRenderListener.onRenderVideoFrame(str, i, tRTCCloudDef$TRTCVideoFrame);
        }
    }

    public void onSEIMessageReceived(byte[] bArr, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRecvSEIMsg(str, bArr);
        }
    }

    public void onScreenCapturePaused() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCapturePaused();
        }
    }

    public void onScreenCaptureResumed() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureResumed();
        }
    }

    public void onScreenCaptureStarted() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureStarted();
        }
    }

    public void onScreenCaptureStopped(int i) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onScreenCaptureStopped(i);
        }
    }

    public void onSendFirstLocalAudioFrame() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSendFirstLocalAudioFrame();
        }
    }

    public void onSendFirstLocalVideoFrame(int i) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSendFirstLocalVideoFrame(i);
        }
    }

    public void onSetMixTranscodingConfig(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSetMixTranscodingConfig(i, str);
        }
    }

    public void onSnapshotComplete(TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener, Bitmap bitmap) {
        runOnListenerThread(d.a(tRTCCloudListener$TRTCSnapshotListener, bitmap));
    }

    public void onSpeedTest(TrtcCloudJni$SpeedTestResult trtcCloudJni$SpeedTestResult, int i, int i2) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSpeedTest(TrtcCloudJni$SpeedTestResult.a(trtcCloudJni$SpeedTestResult), i, i2);
        }
    }

    public void onSpeedTestResult(TrtcCloudJni$SpeedTestResult trtcCloudJni$SpeedTestResult) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSpeedTestResult(TrtcCloudJni$SpeedTestResult.a(trtcCloudJni$SpeedTestResult));
        }
    }

    public void onStartPublishCDNStream(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishCDNStream(i, str);
        }
    }

    public void onStartPublishMediaStream(String str, int i, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishMediaStream(str, i, str2, extraToBundle(str3));
        }
    }

    public void onStartPublishing(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStartPublishing(i, str);
        }
    }

    public void onStatistics(TrtcCloudJni$Statistics trtcCloudJni$Statistics) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStatistics(TrtcCloudJni$Statistics.a(trtcCloudJni$Statistics));
        }
    }

    public void onStopPublishCDNStream(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishCDNStream(i, str);
        }
    }

    public void onStopPublishMediaStream(String str, int i, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishMediaStream(str, i, str2, extraToBundle(str3));
        }
    }

    public void onStopPublishing(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onStopPublishing(i, str);
        }
    }

    public void onSwitchRole(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSwitchRole(i, str);
        }
    }

    public void onSwitchRoom(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onSwitchRoom(i, str);
        }
    }

    public void onTryToReconnect() {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onTryToReconnect();
        }
    }

    public void onUpdateOtherRoomForwardMode(int i, String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUpdateOtherRoomForwardMode(i, str);
        }
    }

    public void onUpdatePublishMediaStream(String str, int i, String str2, String str3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUpdatePublishMediaStream(str, i, str2, extraToBundle(str3));
        }
    }

    public void onUserAudioAvailable(String str, boolean z) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserAudioAvailable(str, z);
        }
    }

    public void onUserEnter(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserEnter(str);
        }
    }

    public void onUserExit(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserExit(str, 0);
        }
    }

    public void onUserOffline(String str, int i) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteUserLeaveRoom(str, i);
        }
    }

    public void onUserOnline(String str) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onRemoteUserEnterRoom(str);
        }
    }

    public void onUserSubStreamAvailable(String str, boolean z) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserSubStreamAvailable(str, z);
        }
    }

    public void onUserVideoAvailable(String str, boolean z) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVideoAvailable(str, z);
        }
    }

    public void onUserVideoSizeChanged(String str, int i, int i2, int i3) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVideoSizeChanged(str, i, i2, i3);
        }
    }

    public void onUserVoiceVolume(String[] strArr, int[] iArr, int[] iArr2, float[] fArr, float[][] fArr2, int i) {
        String str;
        if (strArr == null || iArr == null) {
            return;
        }
        if (strArr.length != iArr.length) {
            xm5.a("Invalid parameter, userIds and volumes do not match.");
            return;
        }
        ArrayList<TRTCCloudDef$TRTCVolumeInfo> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            TRTCCloudDef$TRTCVolumeInfo tRTCCloudDef$TRTCVolumeInfo = new TRTCCloudDef$TRTCVolumeInfo();
            if (!strArr[i2].isEmpty() || (str = this.mLocalUserId) == null || str.isEmpty()) {
                tRTCCloudDef$TRTCVolumeInfo.userId = strArr[i2];
            } else {
                tRTCCloudDef$TRTCVolumeInfo.userId = this.mLocalUserId;
            }
            tRTCCloudDef$TRTCVolumeInfo.volume = iArr[i2];
            tRTCCloudDef$TRTCVolumeInfo.vad = iArr2[i2];
            tRTCCloudDef$TRTCVolumeInfo.pitch = fArr[i2];
            tRTCCloudDef$TRTCVolumeInfo.spectrumData = fArr2[i2];
            arrayList.add(tRTCCloudDef$TRTCVolumeInfo);
        }
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onUserVoiceVolume(arrayList, i);
        }
    }

    public void onWarning(int i, String str, Bundle bundle) {
        Iterator<TRTCCloudListener> it = CopyOnReadListeners().iterator();
        while (it.hasNext()) {
            it.next().onWarning(i, str, bundle);
        }
    }

    public void pauseScreenCapture(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativePauseScreenCapture(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void removeListener(TRTCCloudListener tRTCCloudListener) {
        if (tRTCCloudListener == null || !this.mListenerList.contains(tRTCCloudListener)) {
            return;
        }
        this.mListenerList.remove(tRTCCloudListener);
    }

    public void resumeScreenCapture(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeResumeScreenCapture(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void sendCustomAudioData(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSendCustomAudioData(j, new TrtcCloudJni$AudioFrame(tRTCCloudDef$TRTCAudioFrame));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public boolean sendCustomCmdMsg(int i, byte[] bArr, boolean z, boolean z2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                return nativeSendCustomCmdMsg(j, i, bArr, z, z2);
            }
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void sendCustomVideoData(int i, TRTCCloudDef$TRTCVideoFrame tRTCCloudDef$TRTCVideoFrame) {
        int i2;
        Object obj;
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                TRTCCloudDef$TRTCTexture tRTCCloudDef$TRTCTexture = tRTCCloudDef$TRTCVideoFrame.texture;
                if (tRTCCloudDef$TRTCTexture != null) {
                    i2 = tRTCCloudDef$TRTCTexture.textureId;
                    obj = tRTCCloudDef$TRTCTexture.eglContext10;
                    if (obj == null) {
                        obj = tRTCCloudDef$TRTCTexture.eglContext14;
                    }
                } else {
                    i2 = -1;
                    obj = null;
                }
                nativeSendCustomVideoData(j, i, tRTCCloudDef$TRTCVideoFrame.pixelFormat, tRTCCloudDef$TRTCVideoFrame.bufferType, obj, i2, tRTCCloudDef$TRTCVideoFrame.width, tRTCCloudDef$TRTCVideoFrame.height, covertTRTCVideoRotationToPixelFrameRotation(tRTCCloudDef$TRTCVideoFrame.rotation).mValue, tRTCCloudDef$TRTCVideoFrame.timestamp, tRTCCloudDef$TRTCVideoFrame.data, tRTCCloudDef$TRTCVideoFrame.buffer);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public boolean sendSEIMsg(byte[] bArr, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                return nativeSendSEIMsg(j, bArr, i);
            }
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void set3DSpatialReceivingRange(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSet3DSpatialReceivingRange(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioCaptureVolume(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetAudioCaptureVolume(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioFrameListener(TRTCCloudListener$TRTCAudioFrameListener tRTCCloudListener$TRTCAudioFrameListener) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                this.mAudioFrameListener = tRTCCloudListener$TRTCAudioFrameListener;
                nativeEnableAudioFrameNotification(j, tRTCCloudListener$TRTCAudioFrameListener != null);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioPlayoutVolume(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetAudioPlayoutVolume(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setAudioQuality(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetAudioQuality(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setCapturedAudioFrameCallbackFormat(int i, int i2, int i3, int i4) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeSetCapturedAudioFrameCallbackFormat(j, i, i2, i3, i4) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setDefaultStreamRecvMode(boolean z, boolean z2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetDefaultStreamRecvMode(j, z, z2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setGSensorMode(int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetGSensorMode(j, i, i2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setGravitySensorAdaptiveMode(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetGravitySensorAdaptiveMode(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setListener(TRTCCloudListener tRTCCloudListener) {
        this.mListener = tRTCCloudListener;
    }

    public void setListenerHandler(Handler handler) {
        this.mJniReadLock.lock();
        if (handler == null) {
            this.mListenerHandler = new Handler(Looper.getMainLooper());
        } else {
            this.mListenerHandler = handler;
        }
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetListenerHandler(j, handler);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setLocalProcessedAudioFrameCallbackFormat(int i, int i2, int i3, int i4) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeSetLocalProcessedAudioFrameCallbackFormat(j, i, i2, i3, i4) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setLocalVideoProcessListener(int i, int i2, TRTCCloudListener$TRTCVideoFrameListener tRTCCloudListener$TRTCVideoFrameListener) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                if (!isCustomPreprocessSupportedFormatType(i)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_PIXEL_FORMAT_UNSUPPORTED;
                }
                if (!isCustomPreprocessSupportedBufferType(i2)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_BUFFER_TYPE_UNSUPPORTED;
                }
                synchronized (this.mVideoFrameListenerWrapper) {
                    try {
                        TrtcCloudJni$a<TRTCCloudListener$TRTCVideoFrameListener> trtcCloudJni$a = this.mVideoFrameListenerWrapper;
                        if (trtcCloudJni$a.d != null) {
                            nativeEnableVideoCustomPreprocess(this.mNativeTrtcCloudJni, false, trtcCloudJni$a.b, trtcCloudJni$a.c);
                        }
                        TrtcCloudJni$a<TRTCCloudListener$TRTCVideoFrameListener> trtcCloudJni$a2 = this.mVideoFrameListenerWrapper;
                        trtcCloudJni$a2.d = tRTCCloudListener$TRTCVideoFrameListener;
                        trtcCloudJni$a2.a = 0;
                        trtcCloudJni$a2.b = i;
                        trtcCloudJni$a2.c = i2;
                        if (tRTCCloudListener$TRTCVideoFrameListener != 0) {
                            nativeEnableVideoCustomPreprocess(this.mNativeTrtcCloudJni, true, i, i2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th2) {
            this.mJniReadLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:18:0x003b, B:20:0x0041, B:22:0x0045, B:27:0x004d, B:28:0x004f, B:32:0x0053, B:33:0x0079, B:35:0x0083, B:36:0x009f), top: B:43:0x003b, outer: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public int setLocalVideoRenderListener(int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                if (!isCustomRenderSupportedFormatType(i)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_PIXEL_FORMAT_UNSUPPORTED;
                }
                if (!isCustomRenderSupportedBufferType(i2)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_BUFFER_TYPE_UNSUPPORTED;
                }
                synchronized (this.mLocalVideoRenderListenerWrapper) {
                    try {
                        TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a = this.mLocalVideoRenderListenerWrapper;
                        if (trtcCloudJni$a.d == null) {
                            TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a2 = this.mLocalVideoRenderListenerWrapper;
                            trtcCloudJni$a2.d = tRTCCloudListener$TRTCVideoRenderListener;
                            trtcCloudJni$a2.b = i;
                            trtcCloudJni$a2.c = i2;
                            if (tRTCCloudListener$TRTCVideoRenderListener != 0) {
                                nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, "", 0, i, i2);
                                long j = this.mNativeTrtcCloudJni;
                                TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a3 = this.mLocalVideoRenderListenerWrapper;
                                nativeEnableVideoCustomRender(j, true, "", 2, trtcCloudJni$a3.b, trtcCloudJni$a3.c);
                            }
                        } else {
                            int i3 = trtcCloudJni$a.b;
                            if (i3 == i && trtcCloudJni$a.c == i2 && tRTCCloudListener$TRTCVideoRenderListener != 0) {
                                trtcCloudJni$a.d = tRTCCloudListener$TRTCVideoRenderListener;
                            } else {
                                nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, false, "", 0, i3, trtcCloudJni$a.c);
                                long j2 = this.mNativeTrtcCloudJni;
                                TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a4 = this.mLocalVideoRenderListenerWrapper;
                                nativeEnableVideoCustomRender(j2, false, "", 2, trtcCloudJni$a4.b, trtcCloudJni$a4.c);
                                TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a5 = this.mLocalVideoRenderListenerWrapper;
                                trtcCloudJni$a5.d = tRTCCloudListener$TRTCVideoRenderListener;
                                trtcCloudJni$a5.b = i;
                                trtcCloudJni$a5.c = i2;
                                if (tRTCCloudListener$TRTCVideoRenderListener != 0) {
                                    nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, "", 0, i, i2);
                                    long j3 = this.mNativeTrtcCloudJni;
                                    TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a6 = this.mLocalVideoRenderListenerWrapper;
                                    nativeEnableVideoCustomRender(j3, true, "", 2, trtcCloudJni$a6.b, trtcCloudJni$a6.c);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th2) {
            this.mJniReadLock.unlock();
            throw th2;
        }
    }

    public void setLocalViewFillMode(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetLocalViewFillMode(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setLocalViewMirror(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetLocalViewMirror(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setLocalViewRotation(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetLocalViewRotation(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setMixExternalAudioVolume(int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetMixExternalAudioVolume(j, i, i2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setMixTranscodingConfig(TRTCCloudDef$TRTCTranscodingConfig tRTCCloudDef$TRTCTranscodingConfig) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetMixTranscodingConfig(j, tRTCCloudDef$TRTCTranscodingConfig == null ? null : new TrtcCloudJni$TranscodingConfig(tRTCCloudDef$TRTCTranscodingConfig));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setMixedPlayAudioFrameCallbackFormat(int i, int i2, int i3, int i4) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            return j != 0 ? nativeSetMixedPlayAudioFrameCallbackFormat(j, i, i2, i3, i4) : 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setNetworkQosParam(TRTCCloudDef$TRTCNetworkQosParam tRTCCloudDef$TRTCNetworkQosParam) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCNetworkQosParam != null) {
                nativeSetNetworkQosParam(j, tRTCCloudDef$TRTCNetworkQosParam.preference, tRTCCloudDef$TRTCNetworkQosParam.controlMode);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setPerspectiveCorrectionPoints(String str, PointF[] pointFArr, PointF[] pointFArr2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                List listAsList = null;
                float[] fArrA = f.a(pointFArr == null ? null : Arrays.asList(pointFArr));
                if (pointFArr2 != null) {
                    listAsList = Arrays.asList(pointFArr2);
                }
                nativeSetPerspectiveCorrectionPoints(j, str, fArrA, f.a(listAsList));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int setPriorRemoteVideoStreamType(int i) {
        long j = this.mNativeTrtcCloudJni;
        if (j == 0) {
            return 0;
        }
        nativeSetPriorRemoteVideoStreamType(j, i);
        return 0;
    }

    public void setRemoteAudioParallelParams(TRTCCloudDef$TRTCAudioParallelParams tRTCCloudDef$TRTCAudioParallelParams) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCAudioParallelParams != null) {
                nativeSetRemoteAudioParallelParams(j, new TrtcCloudJni$AudioParallelParams(tRTCCloudDef$TRTCAudioParallelParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteAudioVolume(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetRemoteAudioVolume(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setRemoteVideoRenderListener(String str, int i, int i2, TRTCCloudListener$TRTCVideoRenderListener tRTCCloudListener$TRTCVideoRenderListener) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                if (TextUtils.isEmpty(str)) {
                    this.mJniReadLock.unlock();
                    return -3319;
                }
                if (!isCustomRenderSupportedFormatType(i)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_PIXEL_FORMAT_UNSUPPORTED;
                }
                if (!isCustomRenderSupportedBufferType(i2)) {
                    this.mJniReadLock.unlock();
                    return TXLiteAVCode.ERR_BUFFER_TYPE_UNSUPPORTED;
                }
                synchronized (this.mRemoteVideoRenderListenerMap) {
                    try {
                        TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a = this.mRemoteVideoRenderListenerMap.get(str);
                        if (trtcCloudJni$a != null) {
                            int i3 = trtcCloudJni$a.b;
                            if (i3 == i && trtcCloudJni$a.c == i2 && tRTCCloudListener$TRTCVideoRenderListener != 0) {
                                trtcCloudJni$a.d = tRTCCloudListener$TRTCVideoRenderListener;
                                this.mRemoteVideoRenderListenerMap.put(str, trtcCloudJni$a);
                            } else {
                                nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, false, str, 0, i3, trtcCloudJni$a.c);
                                nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, false, str, 2, trtcCloudJni$a.b, trtcCloudJni$a.c);
                            }
                        }
                        if (tRTCCloudListener$TRTCVideoRenderListener != 0) {
                            TrtcCloudJni$a<TRTCCloudListener$TRTCVideoRenderListener> trtcCloudJni$a2 = new TrtcCloudJni$a<>((byte) 0);
                            trtcCloudJni$a2.d = tRTCCloudListener$TRTCVideoRenderListener;
                            trtcCloudJni$a2.b = i;
                            trtcCloudJni$a2.c = i2;
                            nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, str, 0, i, i2);
                            nativeEnableVideoCustomRender(this.mNativeTrtcCloudJni, true, str, 2, trtcCloudJni$a2.b, trtcCloudJni$a2.c);
                            this.mRemoteVideoRenderListenerMap.put(str, trtcCloudJni$a2);
                        } else {
                            this.mRemoteVideoRenderListenerMap.remove(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.mJniReadLock.unlock();
            return 0;
        } catch (Throwable th2) {
            this.mJniReadLock.unlock();
            throw th2;
        }
    }

    public int setRemoteVideoStreamType(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetRemoteVideoStreamType(j, str, i);
            }
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteViewFillMode(String str, int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetRemoteViewFillMode(j, str, i, i2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteViewMirror(String str, int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetRemoteViewMirror(j, str, i, i2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setRemoteViewRotation(String str, int i, int i2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetRemoteViewRotation(j, str, i, i2);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setSystemAudioLoopbackVolume(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetSystemAudioLoopbackVolume(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderMirror(boolean z) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetVideoEncoderMirror(j, z);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderParams(int i, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCVideoEncParam != null) {
                nativeSetVideoEncoderParams(j, i, new TrtcCloudJni$VideoEncParams(tRTCCloudDef$TRTCVideoEncParam));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoEncoderRotation(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetVideoEncoderRotation(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setVideoMuteImage(Bitmap bitmap, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetVideoMuteImage(j, bitmap, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void setWatermark(Bitmap bitmap, int i, float f, float f2, float f3) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSetWatermark(j, bitmap, i, f, f2, f3);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void showDashboardManager(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeShowDashboardManager(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void snapshotVideo(String str, int i, int i2, TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSnapshotVideo(j, str, i, i2, tRTCCloudListener$TRTCSnapshotListener);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public int startAudioRecording(TRTCCloudDef$TRTCAudioRecordingParams tRTCCloudDef$TRTCAudioRecordingParams) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCAudioRecordingParams != null) {
                return nativeStartAudioRecording(j, new TrtcCloudJni$AudioRecordingParams(tRTCCloudDef$TRTCAudioRecordingParams));
            }
            return 0;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalAudio(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartLocalAudioWithQuality(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalPreview(boolean z, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartLocalPreview(j, z, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalRecording(TRTCCloudDef$TRTCLocalRecordingParams tRTCCloudDef$TRTCLocalRecordingParams) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCLocalRecordingParams != null) {
                nativeStartLocalRecording(j, new TrtcCloudJni$LocalRecordingParams(tRTCCloudDef$TRTCLocalRecordingParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishCDNStream(TRTCCloudDef$TRTCPublishCDNParam tRTCCloudDef$TRTCPublishCDNParam) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCPublishCDNParam != null) {
                nativeStartPublishCDNStream(j, new TrtcCloudJni$PublishCDNParams(tRTCCloudDef$TRTCPublishCDNParam));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishMediaStream(TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                TrtcCloudJni$StreamMixingConfig trtcCloudJni$StreamMixingConfig = null;
                TrtcCloudJni$PublishTarget trtcCloudJni$PublishTarget = tRTCCloudDef$TRTCPublishTarget == null ? null : new TrtcCloudJni$PublishTarget(tRTCCloudDef$TRTCPublishTarget);
                TrtcCloudJni$StreamEncoderParam trtcCloudJni$StreamEncoderParam = tRTCCloudDef$TRTCStreamEncoderParam == null ? null : new TrtcCloudJni$StreamEncoderParam(tRTCCloudDef$TRTCStreamEncoderParam);
                if (tRTCCloudDef$TRTCStreamMixingConfig != null) {
                    trtcCloudJni$StreamMixingConfig = new TrtcCloudJni$StreamMixingConfig(tRTCCloudDef$TRTCStreamMixingConfig);
                }
                nativeStartPublishMediaStream(j, trtcCloudJni$PublishTarget, trtcCloudJni$StreamEncoderParam, trtcCloudJni$StreamMixingConfig);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startPublishing(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartPublishing(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartRemoteView(j, str, i, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startScreenCapture(int i, TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        this.mJniReadLock.lock();
        try {
            if (this.mNativeTrtcCloudJni != 0) {
                TrtcCloudJni$ScreenShareParams trtcCloudJni$ScreenShareParams = tRTCCloudDef$TRTCScreenShareParams != null ? new TrtcCloudJni$ScreenShareParams(tRTCCloudDef$TRTCScreenShareParams) : null;
                long j = this.mNativeTrtcCloudJni;
                if (tRTCCloudDef$TRTCVideoEncParam == null) {
                    nativeStartScreenCapture(j, i, null, trtcCloudJni$ScreenShareParams);
                    LiteavLog.w(TAG, "startScreenCapture encParams is null");
                } else {
                    nativeStartScreenCapture(j, i, new TrtcCloudJni$VideoEncParams(tRTCCloudDef$TRTCVideoEncParam), trtcCloudJni$ScreenShareParams);
                }
            }
            this.mJniReadLock.unlock();
            if (tRTCCloudDef$TRTCScreenShareParams != null) {
                ThreadUtils.runOnUiThread(b.a(this, tRTCCloudDef$TRTCScreenShareParams));
            }
        } catch (Throwable th) {
            this.mJniReadLock.unlock();
            throw th;
        }
    }

    public void startSpeedTest(TRTCCloudDef$TRTCSpeedTestParams tRTCCloudDef$TRTCSpeedTestParams) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCSpeedTestParams != null) {
                nativeStartSpeedTest(j, new TrtcCloudJni$SpeedTestParams(tRTCCloudDef$TRTCSpeedTestParams));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startSystemAudioLoopback() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartSystemAudioLoopback(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopAllRemoteView() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopAllRemoteView(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopAudioRecording() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopAudioRecording(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalAudio() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopLocalAudio(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalPreview() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopLocalPreview(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopLocalRecording() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopLocalRecording(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishCDNStream() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopPublishCDNStream(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishMediaStream(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopPublishMediaStream(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopPublishing() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopPublishing(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopRemoteView(String str, int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopRemoteView(j, str, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopScreenCapture(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopScreenCapture(j, i);
            }
            this.mJniReadLock.unlock();
            ThreadUtils.runOnUiThread(c.a(this));
        } catch (Throwable th) {
            this.mJniReadLock.unlock();
            throw th;
        }
    }

    public void stopSpeedTest() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopSpeedTest(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopSystemAudioLoopback() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopSystemAudioLoopback(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRole(int i) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSwitchRole(j, i);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRoom(TRTCCloudDef$TRTCSwitchRoomConfig tRTCCloudDef$TRTCSwitchRoomConfig) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && tRTCCloudDef$TRTCSwitchRoomConfig != null) {
                nativeSwitchRoom(j, new TrtcCloudJni$SwitchRoomConfig(tRTCCloudDef$TRTCSwitchRoomConfig));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateLocalView(TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeUpdateLocalView(j, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateOtherRoomForwardMode(String str) {
        long j = this.mNativeTrtcCloudJni;
        if (j != 0) {
            nativeUpdateOtherRoomForwardMode(j, str);
        }
    }

    public void updatePublishMediaStream(String str, TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget, TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam, TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeUpdatePublishMediaStream(j, str, tRTCCloudDef$TRTCPublishTarget == null ? null : new TrtcCloudJni$PublishTarget(tRTCCloudDef$TRTCPublishTarget), tRTCCloudDef$TRTCStreamEncoderParam == null ? null : new TrtcCloudJni$StreamEncoderParam(tRTCCloudDef$TRTCStreamEncoderParam), tRTCCloudDef$TRTCStreamMixingConfig != null ? new TrtcCloudJni$StreamMixingConfig(tRTCCloudDef$TRTCStreamMixingConfig) : null);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateRemote3DSpatialPosition(String str, int[] iArr) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && iArr != null) {
                nativeUpdateRemote3DSpatialPosition(j, str, iArr);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateRemoteView(String str, int i, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeUpdateRemoteView(j, str, i, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void updateSelf3DSpatialPosition(int[] iArr, float[] fArr, float[] fArr2, float[] fArr3) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0 && iArr != null && fArr != null && fArr2 != null && fArr3 != null) {
                nativeUpdateSelf3DSpatialPosition(j, iArr, fArr, fArr2, fArr3);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startLocalAudio() {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartLocalAudio(j);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startRemoteView(String str, TXCloudVideoView tXCloudVideoView) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartRemoteViewWithoutStreamType(j, str, tXCloudVideoView);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void stopRemoteView(String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStopRemoteViewWithoutStreamType(j, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void switchRole(int i, String str) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeSwitchRoleWithPrivateMapKey(j, i, str);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void startSpeedTest(int i, String str, String str2) {
        this.mJniReadLock.lock();
        try {
            long j = this.mNativeTrtcCloudJni;
            if (j != 0) {
                nativeStartSpeedTest(j, new TrtcCloudJni$SpeedTestParams(i, str, str2));
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public TrtcCloudJni(boolean z) {
        this(0L, z);
    }
}
