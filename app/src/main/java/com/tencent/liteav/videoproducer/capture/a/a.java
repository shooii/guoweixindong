package com.tencent.liteav.videoproducer.capture.a;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.Camera$Area;
import android.hardware.Camera$AutoFocusCallback;
import android.hardware.Camera$CameraInfo;
import android.hardware.Camera$ErrorCallback;
import android.hardware.Camera$Face;
import android.hardware.Camera$FaceDetectionListener;
import android.hardware.Camera$Parameters;
import android.hardware.Camera$Size;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.g;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videoproducer.capture.CameraCaptureParams;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;
import com.tencent.liteav.videoproducer.capture.FaceRect;
import com.tencent.liteav.videoproducer.capture.c;
import com.tencent.liteav.videoproducer.capture.d;
import com.tencent.liteav.videoproducer.producer.a$a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a extends CameraControllerInterface implements Camera$ErrorCallback, Camera$FaceDetectionListener {
    private Camera b;
    private SurfaceTexture f;
    private Size g;
    private boolean h;
    private boolean i;
    private CameraEventCallback l;
    private float n;
    private boolean a = true;
    private l c = l.NORMAL;
    private l d = null;
    private boolean e = false;
    private boolean j = true;
    private int k = 0;
    private boolean m = false;
    private boolean o = false;
    private float p = 0.0f;
    private boolean q = false;
    private boolean r = false;
    private c s = new c();
    private float t = 1.0f;
    private int u = 1;
    private a$a v = a$a.OFF;
    private boolean w = false;
    private final Camera$AutoFocusCallback x = b.a();

    private int a(int i) {
        Camera$Parameters camera$ParametersA = a();
        if (camera$ParametersA == null) {
            return 1;
        }
        List<Integer> supportedPreviewFrameRates = camera$ParametersA.getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates == null || supportedPreviewFrameRates.isEmpty()) {
            LiteavLog.e("CameraController", "supported preview frame rates is empty");
            return 1;
        }
        int iIntValue = supportedPreviewFrameRates.get(0).intValue();
        Iterator<Integer> it = supportedPreviewFrameRates.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (Math.abs(i - iIntValue2) < Math.abs(i - iIntValue)) {
                iIntValue = iIntValue2;
            }
        }
        LiteavLog.i("CameraController", "best matched frame rate: %d", Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableCameraDynamicFps(boolean z) {
        this.e = z;
        LiteavLog.i("CameraController", "set enable camera dynamic fps value is:".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableFaceDetection(boolean z) {
        this.q = z;
        LiteavLog.i("CameraController", "set enable face detection value is:".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableTapToFocus(boolean z) {
        Camera$Parameters camera$ParametersA;
        this.j = z;
        if (this.b == null || (camera$ParametersA = a()) == null) {
            return;
        }
        try {
            a(camera$ParametersA, z);
            this.b.setParameters(camera$ParametersA);
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "enableTapToFocus failed.", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final FaceRect getCameraFaceRect() {
        return this.s.a();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final l getCameraSystemRotation() {
        return this.c;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getCameraSystemRotationValue() {
        return this.c.mValue;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getCurrentCameraISO() {
        return 0;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final float getExposureCompensationStep() {
        if (a() == null) {
            return 0.0f;
        }
        return a().getExposureCompensationStep();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getMaxZoom() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        if (this.b != null) {
            Camera$Parameters camera$ParametersA = a();
            if (camera$ParametersA == null) {
                return this.k;
            }
            if (camera$ParametersA.getMaxZoom() > 0 && camera$ParametersA.isZoomSupported()) {
                this.k = camera$ParametersA.getMaxZoom();
            }
        }
        return this.k;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final Size getPreviewSize() {
        return this.g;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraAutoFocusFaceModeSupported() {
        Camera$Parameters camera$ParametersA;
        return (this.b == null || (camera$ParametersA = a()) == null || camera$ParametersA.getMaxNumDetectedFaces() <= 0) ? false : true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraFocusPositionInPreviewSupported() {
        return this.h;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCurrentPreviewSizeAspectRatioMatch(int i, int i2, boolean z) {
        boolean z2 = true;
        if (this.b != null) {
            Camera$Parameters camera$ParametersA = a();
            if (camera$ParametersA == null) {
                return true;
            }
            l lVar = this.d;
            if (lVar == null) {
                lVar = this.c;
            }
            Size sizeA = a(camera$ParametersA, lVar, i, i2);
            if (sizeA != null) {
                int i3 = sizeA.width;
                Size size = this.g;
                z2 = i3 <= size.width && sizeA.height <= size.height;
                if (a(sizeA) != a(this.g)) {
                    z2 = false;
                }
                if (z && Math.abs(sizeA.aspectRatio() - this.g.aspectRatio()) > 0.001d) {
                    z2 = false;
                }
            }
        }
        LiteavLog.i("CameraController", "isCurrentPreviewSizeAspectRatioMatch : ".concat(String.valueOf(z2)));
        return z2;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isTorchSupported() {
        Camera$Parameters camera$ParametersA;
        List<String> supportedFlashModes;
        return (this.b == null || (camera$ParametersA = a()) == null || (supportedFlashModes = camera$ParametersA.getSupportedFlashModes()) == null || !supportedFlashModes.contains("torch")) ? false : true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isZoomSupported() {
        Camera$Parameters camera$ParametersA;
        return this.b != null && (camera$ParametersA = a()) != null && camera$ParametersA.getMaxZoom() > 0 && camera$ParametersA.isZoomSupported();
    }

    @Override // android.hardware.Camera$ErrorCallback
    public final void onError(int i, Camera camera) {
        LiteavLog.e("CameraController", "onError, error:".concat(String.valueOf(i)));
        int i2 = 1;
        if (i == 1 || i == 2 || i == 100) {
            if (i != 2) {
                i2 = i == 100 ? 3 : 0;
            }
            CameraEventCallback cameraEventCallback = this.l;
            if (cameraEventCallback != null) {
                cameraEventCallback.onCameraError(this, i2);
            }
        }
    }

    @Override // android.hardware.Camera$FaceDetectionListener
    public final void onFaceDetection(Camera$Face[] camera$FaceArr, Camera camera) {
        if (this.q && camera$FaceArr != null && camera$FaceArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (Camera$Face camera$Face : camera$FaceArr) {
                arrayList.add(camera$Face.rect);
            }
            this.s.a(arrayList, this.t);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setCameraRotationCorrectionValue(int i) {
        this.d = l.b(i) ? l.a(i) : null;
        LiteavLog.i("CameraController", "camera rotation correction is " + this.d);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setCameraStabilizationMode(int i) {
        a$a a_aA = a$a.a(i);
        if (this.b == null || this.v == a_aA) {
            return;
        }
        this.v = a_aA;
        try {
            boolean z = a_aA != a$a.OFF;
            Camera$Parameters camera$ParametersA = a();
            if (camera$ParametersA != null && camera$ParametersA.isVideoStabilizationSupported()) {
                camera$ParametersA.setVideoStabilization(z);
                this.b.setParameters(camera$ParametersA);
                LiteavLog.i("CameraController", "front camera:" + this.a + ", setCameraStabilizationMode: requested=" + a_aA + ", enabled=" + z);
            }
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "Failed to set camera stabilization mode", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setExposureCompensation(int i) {
        Camera$Parameters camera$ParametersA;
        if (this.b == null || (camera$ParametersA = a()) == null) {
            return;
        }
        if (camera$ParametersA.getMaxExposureCompensation() <= 0) {
            LiteavLog.i("CameraController", "camera doesn't support exposure compensation");
            return;
        }
        camera$ParametersA.setExposureCompensation(i);
        try {
            this.b.setParameters(camera$ParametersA);
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "set exposure compensation failed.", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setExposureCompensationNormalization(float f) {
        this.n = f;
        this.m = true;
        if (this.b == null) {
            return;
        }
        this.m = false;
        Camera$Parameters camera$ParametersA = a();
        if (camera$ParametersA == null) {
            return;
        }
        camera$ParametersA.setExposureCompensation(a(camera$ParametersA, f));
        try {
            this.b.setParameters(camera$ParametersA);
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "set exposure compensation failed.", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setResolutionStrategy(int i) {
        this.u = i;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setZoom(float f) {
        this.p = f;
        this.o = true;
        if (this.b == null) {
            return;
        }
        this.o = false;
        Camera$Parameters camera$ParametersA = a();
        if (camera$ParametersA == null) {
            return;
        }
        if (camera$ParametersA.getMaxZoom() <= 0 || !camera$ParametersA.isZoomSupported()) {
            LiteavLog.i("CameraController", "camera doesn't support zoom!");
            return;
        }
        int maxZoom = camera$ParametersA.getMaxZoom();
        int iA = g.a(Math.round(f * maxZoom), 0, maxZoom);
        try {
            camera$ParametersA.setZoom(iA);
            this.t = camera$ParametersA.getZoomRatios().get(iA).intValue() / 100.0f;
            this.b.setParameters(camera$ParametersA);
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "set zoom failed.", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void startAutoFocusAtPosition(int i, int i2) {
        if (!this.j || this.b == null) {
            return;
        }
        if (i >= 0) {
            Size size = this.g;
            if (i < size.width && i2 >= 0 && i2 < size.height) {
                LiteavLog.i("CameraController", "Start auto focus at (%d, %d)", Integer.valueOf(i), Integer.valueOf(i2));
                try {
                    this.b.cancelAutoFocus();
                    Camera$Parameters camera$ParametersA = a();
                    if (camera$ParametersA == null) {
                        return;
                    }
                    if (this.h) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new Camera$Area(a(i, i2, 2.0f), 1000));
                        camera$ParametersA.setFocusAreas(arrayList);
                    }
                    if (this.i) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new Camera$Area(a(i, i2, 3.0f), 1000));
                        camera$ParametersA.setMeteringAreas(arrayList2);
                    }
                    try {
                        this.b.setParameters(camera$ParametersA);
                        this.b.autoFocus(this.x);
                        return;
                    } catch (Throwable th) {
                        LiteavLog.e("CameraController", "auto focus failed.", th);
                        return;
                    }
                } catch (Throwable th2) {
                    LiteavLog.e("CameraController", "cancel auto focus failed.", th2);
                    return;
                }
            }
        }
        LiteavLog.w("CameraController", "Start auto focus at (%d, %d) invalid ", Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012e A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:5:0x000b, B:7:0x000f, B:10:0x0019, B:13:0x0045, B:17:0x006a, B:21:0x0075, B:23:0x0080, B:25:0x008a, B:27:0x0090, B:28:0x00a3, B:30:0x00a7, B:31:0x00b2, B:33:0x00cf, B:39:0x0117, B:40:0x0120, B:42:0x012e, B:43:0x0132, B:45:0x0168, B:48:0x016d, B:50:0x0171, B:52:0x0177, B:54:0x017d, B:59:0x0196, B:61:0x019f, B:34:0x00df, B:36:0x0100, B:38:0x010f, B:63:0x01ac, B:64:0x01b3, B:56:0x0183), top: B:69:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x017d A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #1 {all -> 0x0016, blocks: (B:5:0x000b, B:7:0x000f, B:10:0x0019, B:13:0x0045, B:17:0x006a, B:21:0x0075, B:23:0x0080, B:25:0x008a, B:27:0x0090, B:28:0x00a3, B:30:0x00a7, B:31:0x00b2, B:33:0x00cf, B:39:0x0117, B:40:0x0120, B:42:0x012e, B:43:0x0132, B:45:0x0168, B:48:0x016d, B:50:0x0171, B:52:0x0177, B:54:0x017d, B:59:0x0196, B:61:0x019f, B:34:0x00df, B:36:0x0100, B:38:0x010f, B:63:0x01ac, B:64:0x01b3, B:56:0x0183), top: B:69:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean startCapture(CameraCaptureParams cameraCaptureParams, SurfaceTexture surfaceTexture, CameraEventCallback cameraEventCallback) {
        int i;
        this.l = cameraEventCallback;
        try {
            if (cameraCaptureParams == null || surfaceTexture == null) {
                throw new IOException("captureParams or surfaceTexture is null");
            }
            if (this.b != null) {
                LiteavLog.e("CameraController", "it's capturing, you should Stop first.");
                return false;
            }
            this.f = surfaceTexture;
            Camera$CameraInfo camera$CameraInfo = new Camera$CameraInfo();
            int iA = a(cameraCaptureParams.a.booleanValue(), camera$CameraInfo);
            this.a = cameraCaptureParams.a.booleanValue();
            this.b = Camera.open(iA);
            l lVarA = l.a(camera$CameraInfo.orientation);
            this.c = lVarA;
            l lVar = this.d;
            if (lVar != null) {
                lVarA = lVar;
            }
            LiteavLog.i("CameraController", "open camera id: %d, isFrontCamera: %b, camera rotation: %s, camera info orientation: %d", Integer.valueOf(iA), cameraCaptureParams.a, lVarA, Integer.valueOf(camera$CameraInfo.orientation));
            Camera$Parameters parameters = this.b.getParameters();
            this.h = parameters.getMaxNumFocusAreas() > 0;
            this.i = parameters.getMaxNumMeteringAreas() > 0;
            a(parameters, this.j);
            if (this.o) {
                this.o = false;
                int maxZoom = parameters.getMaxZoom();
                this.k = maxZoom;
                if (maxZoom > 0 && parameters.isZoomSupported()) {
                    parameters.setZoom(g.a(Math.round(this.p * this.k), 0, this.k));
                }
            }
            if (this.m) {
                this.m = false;
                parameters.setExposureCompensation(a(parameters, this.n));
            }
            Size sizeA = a(parameters, lVarA, cameraCaptureParams.c, cameraCaptureParams.d);
            this.g = sizeA;
            parameters.setPreviewSize(sizeA.width, sizeA.height);
            if (!LiteavSystemInfo.getModel().equalsIgnoreCase("aiv8167sm3_bsp")) {
                int i2 = cameraCaptureParams.b * 1000;
                LiteavLog.i("CameraController", "preferred fps: ".concat(String.valueOf(i2)));
                com.tencent.liteav.videoproducer.a.a aVarA = d.a(a(parameters.getSupportedPreviewFpsRange()), i2, this.e);
                if (aVarA != null) {
                    LiteavLog.i("CameraController", "choosed fps range: ".concat(String.valueOf(aVarA)));
                }
                if (aVarA != null) {
                    parameters.setPreviewFpsRange(aVarA.a, aVarA.b);
                }
                parameters.setWhiteBalance("auto");
                parameters.setSceneMode("auto");
                i = this.c.mValue;
                if (camera$CameraInfo.facing == 1) {
                    i = (360 - i) % 360;
                }
                this.b.setDisplayOrientation(i);
                c cVar = this.s;
                Size size = this.g;
                cVar.a(size.width, size.height);
                c cVar2 = this.s;
                cVar2.a = this.c.mValue;
                cVar2.b = this.a;
                this.b.setParameters(parameters);
                this.b.setErrorCallback(this);
                this.b.setPreviewTexture(this.f);
                this.b.startPreview();
                if (this.q && !this.r && this.b != null && a() != null) {
                    if (isCameraAutoFocusFaceModeSupported()) {
                        try {
                            this.b.setFaceDetectionListener(this);
                            this.b.startFaceDetection();
                            this.r = true;
                            LiteavLog.i("CameraController", "start face detection success.");
                        } catch (Throwable th) {
                            LiteavLog.e("CameraController", "start face detection failed.", th);
                            Camera camera = this.b;
                            if (camera != null) {
                                camera.stopFaceDetection();
                                this.b.setFaceDetectionListener(null);
                                this.q = false;
                            }
                        }
                    } else {
                        LiteavLog.i("CameraController", "camera doesn't support face detection");
                    }
                }
                return true;
            }
            LiteavLog.i("CameraController", "Model equals dingdang, setPreviewFrameRate: %d", Integer.valueOf(cameraCaptureParams.b));
            parameters.setPreviewFrameRate(a(cameraCaptureParams.b));
            parameters.setWhiteBalance("auto");
            parameters.setSceneMode("auto");
            i = this.c.mValue;
            if (camera$CameraInfo.facing == 1) {
                i = (360 - i) % 360;
            }
            this.b.setDisplayOrientation(i);
            c cVar3 = this.s;
            Size size2 = this.g;
            cVar3.a(size2.width, size2.height);
            c cVar4 = this.s;
            cVar4.a = this.c.mValue;
            cVar4.b = this.a;
            this.b.setParameters(parameters);
            this.b.setErrorCallback(this);
            this.b.setPreviewTexture(this.f);
            this.b.startPreview();
            if (this.q) {
                if (isCameraAutoFocusFaceModeSupported()) {
                    LiteavLog.i("CameraController", "camera doesn't support face detection");
                } else {
                    this.b.setFaceDetectionListener(this);
                    this.b.startFaceDetection();
                    this.r = true;
                    LiteavLog.i("CameraController", "start face detection success.");
                }
            }
            return true;
        } catch (Throwable th2) {
            LiteavLog.e("CameraController", "open camera1 fail, Exception:".concat(String.valueOf(th2)));
            return false;
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void stopCapture() {
        LiteavLog.i("CameraController", "stopCapture");
        this.s.b();
        try {
            Camera camera = this.b;
            if (camera != null) {
                if (this.r) {
                    try {
                        camera.stopFaceDetection();
                        this.b.setFaceDetectionListener(null);
                        this.r = false;
                    } catch (Throwable th) {
                        LiteavLog.e("CameraController", "stop face detection failed.", th);
                        this.r = false;
                    }
                }
                this.b.setErrorCallback(null);
                this.b.stopPreview();
                this.b.release();
                this.b = null;
            }
        } catch (Throwable th2) {
            LiteavLog.e("CameraController", "closeCamera fail, Exception:".concat(String.valueOf(th2)));
        }
        this.f = null;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void turnOnTorch(boolean z) {
        List<String> supportedFlashModes;
        if (this.b == null) {
            return;
        }
        String str = z ? "torch" : "off";
        Camera$Parameters camera$ParametersA = a();
        if (camera$ParametersA == null || (supportedFlashModes = camera$ParametersA.getSupportedFlashModes()) == null || !supportedFlashModes.contains(str)) {
            return;
        }
        try {
            camera$ParametersA.setFlashMode(str);
            this.b.setParameters(camera$ParametersA);
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "enable torch failed.", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setFaceAEStrategy(int i) {
    }

    private static int a(Size size) {
        int i = size.width;
        int i2 = size.height;
        if (i == i2) {
            return 0;
        }
        return i > i2 ? 1 : 2;
    }

    private Rect a(float f, float f2, float f3) {
        int i = (int) (f3 * 200.0f);
        Size size = this.g;
        int i2 = (int) (((f / size.width) * 2000.0f) - 1000.0f);
        int i3 = (int) (((f2 / size.height) * 2000.0f) - 1000.0f);
        int i4 = i / 2;
        int iA = g.a(i2 - i4, -1000, 1000);
        int iA2 = g.a(iA + i, -1000, 1000);
        int iA3 = g.a(i3 - i4, -1000, 1000);
        return new Rect(iA, iA3, iA2, g.a(i + iA3, -1000, 1000));
    }

    private static int a(Camera$Parameters camera$Parameters, float f) {
        int minExposureCompensation = camera$Parameters.getMinExposureCompensation();
        int maxExposureCompensation = camera$Parameters.getMaxExposureCompensation();
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            LiteavLog.i("CameraController", "camera doesn't support exposure compensation");
            return minExposureCompensation;
        }
        com.tencent.liteav.base.a.a.a();
        return g.a((int) (g.a(f, -1.0f, 1.0f) * maxExposureCompensation), minExposureCompensation, maxExposureCompensation);
    }

    private static int a(boolean z, Camera$CameraInfo camera$CameraInfo) {
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < Camera.getNumberOfCameras(); i3++) {
            Camera.getCameraInfo(i3, camera$CameraInfo);
            LiteavLog.i("CameraController", "get camera info, index: " + i3 + ", facing: " + camera$CameraInfo.facing);
            if (i == -1 && camera$CameraInfo.facing == 1) {
                i = i3;
            } else if (i2 == -1 && camera$CameraInfo.facing == 0) {
                i2 = i3;
            }
        }
        if (!z ? i2 != -1 : i == -1) {
            i = i2;
        }
        Camera.getCameraInfo(i, camera$CameraInfo);
        return i;
    }

    private Size a(Camera$Parameters camera$Parameters, l lVar, int i, int i2) {
        List<Camera$Size> supportedPreviewSizes = camera$Parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes != null) {
            for (Camera$Size camera$Size : supportedPreviewSizes) {
                arrayList.add(new Size(camera$Size.width, camera$Size.height));
            }
        }
        return d.a(arrayList, lVar, i, i2, this.u);
    }

    private static void a(Camera$Parameters camera$Parameters, boolean z) {
        List<String> supportedFocusModes = camera$Parameters.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            return;
        }
        if (z && supportedFocusModes.contains("auto")) {
            camera$Parameters.setFocusMode("auto");
            LiteavLog.i("CameraController", "set focus mode to auto");
        } else if (supportedFocusModes.contains("continuous-video")) {
            camera$Parameters.setFocusMode("continuous-video");
            LiteavLog.i("CameraController", "set focus mode to continuous-video");
        }
    }

    public static /* synthetic */ void a(boolean z) {
        LiteavLog.d("CameraController", "onAutoFocus success: %b", Boolean.valueOf(z));
    }

    private Camera$Parameters a() {
        try {
            Camera camera = this.b;
            if (camera != null) {
                return camera.getParameters();
            }
            return null;
        } catch (Throwable th) {
            LiteavLog.e("CameraController", "getCameraParameters failed.", th);
            return null;
        }
    }

    private static com.tencent.liteav.videoproducer.a.a[] a(List<int[]> list) {
        if (list != null && list.size() > 0) {
            com.tencent.liteav.videoproducer.a.a[] aVarArr = new com.tencent.liteav.videoproducer.a.a[list.size()];
            for (int i = 0; i < list.size(); i++) {
                int[] iArr = list.get(i);
                if (iArr != null && iArr.length >= 2) {
                    aVarArr[i] = new com.tencent.liteav.videoproducer.a.a(iArr[0], iArr[1]);
                }
            }
            return aVarArr;
        }
        return new com.tencent.liteav.videoproducer.a.a[0];
    }
}
