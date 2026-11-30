package com.tencent.liteav.device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXDeviceManager {
    int enableCameraAutoFocus(boolean z);

    boolean enableCameraTorch(boolean z);

    float getCameraZoomMaxRatio();

    boolean isAutoFocusEnabled();

    boolean isFrontCamera();

    int setAudioRoute(TXDeviceManager$TXAudioRoute tXDeviceManager$TXAudioRoute);

    void setCameraCapturerParam(TXDeviceManager$TXCameraCaptureParam tXDeviceManager$TXCameraCaptureParam);

    int setCameraFocusPosition(int i, int i2);

    int setCameraZoomRatio(float f);

    int setExposureCompensation(float f);

    int setSystemVolumeType(TXDeviceManager$TXSystemVolumeType tXDeviceManager$TXSystemVolumeType);

    int switchCamera(boolean z);
}
