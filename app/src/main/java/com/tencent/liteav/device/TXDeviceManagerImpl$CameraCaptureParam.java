package com.tencent.liteav.device;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXDeviceManagerImpl$CameraCaptureParam {
    private TXDeviceManager$TXCameraCaptureParam mParams;

    public TXDeviceManagerImpl$CameraCaptureParam(TXDeviceManager$TXCameraCaptureParam tXDeviceManager$TXCameraCaptureParam) {
        this.mParams = tXDeviceManager$TXCameraCaptureParam;
    }

    public int getHeight() {
        return this.mParams.height;
    }

    public int getMode() {
        return TXDeviceManagerImpl.cameraCaptureModeAsInt(this.mParams.mode);
    }

    public int getWidth() {
        return this.mParams.width;
    }
}
