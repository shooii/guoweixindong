package com.tencent.liteav.videoproducer.capture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum CameraControllerInterface$a {
    MOCK(0),
    CAMERA_1(1),
    CAMERA_2(2),
    CAMERA_X(3);

    private final int mValue;

    CameraControllerInterface$a(int i) {
        this.mValue = i;
    }

    public static CameraControllerInterface$a a(int i) {
        for (CameraControllerInterface$a cameraControllerInterface$a : values()) {
            if (cameraControllerInterface$a.mValue == i) {
                return cameraControllerInterface$a;
            }
        }
        return CAMERA_1;
    }
}
