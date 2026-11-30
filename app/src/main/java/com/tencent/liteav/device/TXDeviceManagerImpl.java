package com.tencent.liteav.device;

import com.tencent.liteav.base.annotations.JNINamespace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::manager")
public class TXDeviceManagerImpl implements TXDeviceManager {
    private long mNativeDeviceMgr;

    public TXDeviceManagerImpl(long j) {
        this.mNativeDeviceMgr = j;
    }

    public static int audioRouteAsInt(TXDeviceManager$TXAudioRoute tXDeviceManager$TXAudioRoute) {
        return (tXDeviceManager$TXAudioRoute != TXDeviceManager$TXAudioRoute.TXAudioRouteSpeakerphone && tXDeviceManager$TXAudioRoute == TXDeviceManager$TXAudioRoute.TXAudioRouteEarpiece) ? 1 : 0;
    }

    public static TXDeviceManager$TXAudioRoute audioRouteFromInt(int i) {
        if (i == 0) {
            return TXDeviceManager$TXAudioRoute.TXAudioRouteSpeakerphone;
        }
        return i == 1 ? TXDeviceManager$TXAudioRoute.TXAudioRouteEarpiece : TXDeviceManager$TXAudioRoute.TXAudioRouteSpeakerphone;
    }

    public static int cameraCaptureModeAsInt(TXDeviceManager$TXCameraCaptureMode tXDeviceManager$TXCameraCaptureMode) {
        if (tXDeviceManager$TXCameraCaptureMode == TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyAuto) {
            return 0;
        }
        if (tXDeviceManager$TXCameraCaptureMode == TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyPerformance) {
            return 1;
        }
        if (tXDeviceManager$TXCameraCaptureMode == TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyHighQuality) {
            return 2;
        }
        return tXDeviceManager$TXCameraCaptureMode == TXDeviceManager$TXCameraCaptureMode.TXCameraCaptureManual ? 3 : 0;
    }

    public static TXDeviceManager$TXCameraCaptureMode cameraCaptureModeFromInt(int i) {
        if (i == 0) {
            return TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyAuto;
        }
        if (i == 1) {
            return TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyPerformance;
        }
        if (i == 2) {
            return TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyHighQuality;
        }
        return i == 3 ? TXDeviceManager$TXCameraCaptureMode.TXCameraCaptureManual : TXDeviceManager$TXCameraCaptureMode.TXCameraResolutionStrategyAuto;
    }

    private static native void nativeDestroy(long j);

    private static native int nativeEnableCameraAutoFocus(long j, boolean z);

    private static native boolean nativeEnableCameraTorch(long j, boolean z);

    private static native float nativeGetCameraZoomMaxRatio(long j);

    private static native boolean nativeIsAutoFocusEnabled(long j);

    private static native boolean nativeIsCameraAutoFocusFaceModeSupported(long j);

    private static native boolean nativeIsCameraFocusPositionInPreviewSupported(long j);

    private static native boolean nativeIsCameraTorchSupported(long j);

    private static native boolean nativeIsCameraZoomSupported(long j);

    private static native boolean nativeIsFrontCamera(long j);

    private static native boolean nativeIsLowLatencyEarMonitorSupported(long j);

    private static native int nativeSetAudioRoute(long j, int i);

    private static native void nativeSetCameraCapturerParam(long j, TXDeviceManagerImpl$CameraCaptureParam tXDeviceManagerImpl$CameraCaptureParam);

    private static native int nativeSetCameraFocusPosition(long j, int i, int i2);

    private static native int nativeSetCameraZoomRatio(long j, float f);

    private static native int nativeSetExposureCompensation(long j, float f);

    private static native int nativeSetSystemVolumeType(long j, int i);

    private static native int nativeSwitchCamera(long j, boolean z);

    public static int systemVolumeTypeAsInt(TXDeviceManager$TXSystemVolumeType tXDeviceManager$TXSystemVolumeType) {
        if (tXDeviceManager$TXSystemVolumeType == TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeAuto) {
            return 0;
        }
        if (tXDeviceManager$TXSystemVolumeType == TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeMedia) {
            return 1;
        }
        return tXDeviceManager$TXSystemVolumeType == TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeVOIP ? 2 : 0;
    }

    public static TXDeviceManager$TXSystemVolumeType systemVolumeTypefromInt(int i) {
        if (i == 0) {
            return TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeAuto;
        }
        if (i == 1) {
            return TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeMedia;
        }
        return i == 2 ? TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeVOIP : TXDeviceManager$TXSystemVolumeType.TXSystemVolumeTypeAuto;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int enableCameraAutoFocus(boolean z) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeEnableCameraAutoFocus(j, z);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean enableCameraTorch(boolean z) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeEnableCameraTorch(j, z);
        }
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            nativeDestroy(j);
            this.mNativeDeviceMgr = 0L;
        }
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public float getCameraZoomMaxRatio() {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeGetCameraZoomMaxRatio(j);
        }
        return 0.0f;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean isAutoFocusEnabled() {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeIsAutoFocusEnabled(j);
        }
        return false;
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        long j = this.mNativeDeviceMgr;
        if (j == 0) {
            return false;
        }
        return nativeIsCameraAutoFocusFaceModeSupported(j);
    }

    public boolean isCameraFocusPositionInPreviewSupported() {
        long j = this.mNativeDeviceMgr;
        if (j == 0) {
            return false;
        }
        return nativeIsCameraFocusPositionInPreviewSupported(j);
    }

    public boolean isCameraTorchSupported() {
        long j = this.mNativeDeviceMgr;
        if (j == 0) {
            return false;
        }
        return nativeIsCameraTorchSupported(j);
    }

    public boolean isCameraZoomSupported() {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeIsCameraZoomSupported(j);
        }
        return false;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public boolean isFrontCamera() {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeIsFrontCamera(j);
        }
        return false;
    }

    public boolean isLowLatencyEarMonitorSupported() {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeIsLowLatencyEarMonitorSupported(j);
        }
        return false;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setAudioRoute(TXDeviceManager$TXAudioRoute tXDeviceManager$TXAudioRoute) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSetAudioRoute(j, audioRouteAsInt(tXDeviceManager$TXAudioRoute));
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public void setCameraCapturerParam(TXDeviceManager$TXCameraCaptureParam tXDeviceManager$TXCameraCaptureParam) {
        long j = this.mNativeDeviceMgr;
        if (j == 0 || tXDeviceManager$TXCameraCaptureParam == null) {
            return;
        }
        nativeSetCameraCapturerParam(j, new TXDeviceManagerImpl$CameraCaptureParam(tXDeviceManager$TXCameraCaptureParam));
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setCameraFocusPosition(int i, int i2) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSetCameraFocusPosition(j, i, i2);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setCameraZoomRatio(float f) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSetCameraZoomRatio(j, f);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setExposureCompensation(float f) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSetExposureCompensation(j, f);
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int setSystemVolumeType(TXDeviceManager$TXSystemVolumeType tXDeviceManager$TXSystemVolumeType) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSetSystemVolumeType(j, systemVolumeTypeAsInt(tXDeviceManager$TXSystemVolumeType));
        }
        return 0;
    }

    @Override // com.tencent.liteav.device.TXDeviceManager
    public int switchCamera(boolean z) {
        long j = this.mNativeDeviceMgr;
        if (j != 0) {
            return nativeSwitchCamera(j, z);
        }
        return 0;
    }
}
