package com.tencent.liteav.videoproducer.capture;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class CameraAbilityProvider {
    private static final String TAG = "CameraAbilityProvider";
    private static volatile Boolean sIsCameraXAvailable;

    public static int getCamera2SupportLevel() {
        CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList.length > 0) {
                return getSystemHardwareLevel(cameraManager, cameraIdList);
            }
            return -1;
        } catch (Throwable th) {
            LiteavLog.e(TAG, "getCamera2SupportLevel exception:".concat(String.valueOf(th)));
            return -1;
        }
    }

    private static int getSystemHardwareLevel(CameraManager cameraManager, String[] strArr) throws Throwable {
        int iIntValue = -1;
        for (String str : strArr) {
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() == 0 || num.intValue() == 1) {
                Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                if (num2 == null) {
                    return -1;
                }
                iIntValue = num2.intValue();
            }
        }
        return iIntValue;
    }

    public static boolean isCameraXAvailable() {
        Boolean bool = sIsCameraXAvailable;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (CameraAbilityProvider.class) {
            try {
                if (sIsCameraXAvailable != null) {
                    return sIsCameraXAvailable.booleanValue();
                }
                String[] strArr = {"androidx.camera.core.CameraState", "androidx.camera.core.Preview", "androidx.camera.lifecycle.ProcessCameraProvider", "androidx.camera.camera2.interop.Camera2CameraInfo", "androidx.camera.camera2.interop.Camera2Interop", "androidx.lifecycle.LifecycleRegistry"};
                boolean z = false;
                for (int i = 0; i < 6; i++) {
                    String str = strArr[i];
                    try {
                        Class.forName(str, false, CameraAbilityProvider.class.getClassLoader());
                    } catch (Throwable unused) {
                        LiteavLog.w(TAG, "CameraX is unavailable, class not found: ".concat(String.valueOf(str)));
                    }
                }
                z = true;
                sIsCameraXAvailable = Boolean.valueOf(z);
                LiteavLog.i(TAG, "check CameraX ability: ".concat(String.valueOf(z)));
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
