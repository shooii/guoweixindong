package com.tencent.liteav.videoproducer.capture.camerax;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraCharacteristics$Key;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.util.Rational;
import android.view.Surface;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.base.util.r;
import com.tencent.liteav.videoproducer.capture.CameraCaptureParams;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface$b;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface$c;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;
import com.tencent.liteav.videoproducer.capture.FaceRect;
import com.tencent.liteav.videoproducer.producer.a$a;
import defpackage.fd1;
import defpackage.r20;
import defpackage.yl2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CameraXController extends CameraControllerInterface implements ww3$c {
    private volatile Rect H;
    private final Handler b;
    private final Executor c;
    private final r d;
    private CountDownLatch e;
    private ux3 g;
    private CameraXController$SimpleLifecycleOwner h;
    private volatile r20 i;
    private volatile CameraEventCallback k;
    private volatile SurfaceTexture m;
    private volatile Size r;
    private volatile List<Size> s;
    private final com.tencent.liteav.base.b.b a = new com.tencent.liteav.base.b.b();
    private final AtomicBoolean f = new AtomicBoolean(false);
    private CameraControllerInterface$c j = CameraControllerInterface$c.IDLE;
    private volatile boolean l = true;
    private volatile l n = l.NORMAL;
    private volatile l o = null;
    private volatile int p = 1;
    private volatile boolean q = false;
    private float t = 0.0f;
    private float u = 0.0f;
    private float v = 1.0f;
    private float w = 1.0f;
    private boolean x = false;
    private boolean y = true;
    private boolean z = false;
    private final AtomicBoolean A = new AtomicBoolean(false);
    private a$a B = a$a.OFF;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private volatile boolean F = false;
    private volatile boolean G = false;
    private final com.tencent.liteav.videoproducer.capture.c I = new com.tencent.liteav.videoproducer.capture.c();
    private volatile int J = 0;
    private volatile int K = 0;
    private final CameraCaptureSession$CaptureCallback L = new CameraXController$1(this);

    public CameraXController(r rVar) {
        this.d = rVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = handler;
        this.c = a.a(handler);
    }

    public static /* synthetic */ void a(CameraXController cameraXController, yl2 yl2Var, CameraCaptureParams cameraCaptureParams) {
        boolean zA;
        try {
            cameraXController.g = (ux3) yl2Var.get(5000L, TimeUnit.MILLISECONDS);
            CameraXController$SimpleLifecycleOwner cameraXController$SimpleLifecycleOwner = new CameraXController$SimpleLifecycleOwner();
            cameraXController.h = cameraXController$SimpleLifecycleOwner;
            ux3 ux3Var = cameraXController.g;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                LiteavLog.e("CameraXController", "bindPreview must be called on UI thread");
                cameraXController.a(false);
                return;
            }
            ux3Var.g();
            boolean z = cameraXController.l;
            b60 b60Var = z ? b60.c : b60.d;
            v40 v40VarA = a(ux3Var, b60Var);
            l lVarC = c(v40VarA);
            l lVar = cameraXController.o;
            if (lVar == null) {
                lVar = lVarC;
            }
            List<Size> listB = b(v40VarA);
            Size sizeA = com.tencent.liteav.videoproducer.capture.d.a(listB, lVar, cameraCaptureParams.c, cameraCaptureParams.d, cameraXController.p);
            android.util.Size size = (lVar == l.ROTATION_90 || lVar == l.ROTATION_270) ? new android.util.Size(sizeA.height, sizeA.width) : new android.util.Size(sizeA.width, sizeA.height);
            int i = cameraCaptureParams.b;
            ww3$a ww3_aN = new ww3$a().o(0).n(size);
            l20 l20Var = new l20(ww3_aN);
            l20Var.b(cameraXController.L);
            com.tencent.liteav.videoproducer.a.a aVarA = com.tencent.liteav.videoproducer.capture.d.a(a((Range<Integer>[]) a(v40VarA, CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)), i, cameraXController.q);
            if (aVarA != null) {
                l20Var.a(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(aVarA.a), Integer.valueOf(aVarA.b)));
            }
            boolean z2 = cameraXController.F && a(v40VarA);
            int i2 = cameraXController.J;
            if (i2 == 0 || ((i2 == 2 && !cameraXController.l) || (i2 == 3 && cameraXController.l))) {
                zA = false;
            } else {
                zA = a((int[]) a(v40VarA, CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES));
                if (!zA) {
                    LiteavLog.w("CameraXController", "enable face ae, but device not support.");
                }
            }
            if (z2) {
                l20Var.a(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                cameraXController.G = true;
            }
            if (zA) {
                l20Var.a(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                l20Var.a(CaptureRequest.CONTROL_MODE, 2);
                l20Var.a(CaptureRequest.CONTROL_SCENE_MODE, 1);
            }
            LiteavLog.i("CameraXController", "createPreview, targetResolution:" + size + ", aeFpsRange:" + aVarA + ", faceDetection:" + z2 + ", faceAE:" + zA);
            c75 c75VarC = ww3_aN.c();
            c75VarC.m0(cameraXController);
            cameraXController.i = ux3Var.c(cameraXController$SimpleLifecycleOwner, b60Var, new c75[]{c75VarC});
            cameraXController.i.b().c().h(cameraXController$SimpleLifecycleOwner, new CameraXController$CameraStateObserver(cameraXController, null));
            cameraXController$SimpleLifecycleOwner.start();
            com.tencent.liteav.videoproducer.capture.c cVar = cameraXController.I;
            cVar.a = lVarC.mValue;
            cVar.b = z;
            cameraXController.n = lVarC;
            cameraXController.s = listB;
            cameraXController.H = (Rect) a(v40VarA, CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            LiteavLog.i("CameraXController", "bindPreview success, front:" + z + ", sensorRotation:" + lVarC + ", cameraRotation:" + lVar + ", expectSize:" + sizeA + ", targetResolution:" + size);
        } catch (Exception e) {
            LiteavLog.e("CameraXController", "bindPreview failed.", e);
            cameraXController.a(false);
        }
    }

    private void b() {
        r20 r20Var = this.i;
        if (r20Var == null) {
            return;
        }
        fd1 fd1VarS = r20Var.b().s();
        if (!fd1VarS.b()) {
            LiteavLog.i("CameraXController", "camera doesn't support exposure compensation");
            return;
        }
        Range rangeC = fd1VarS.c();
        int iA = com.tencent.liteav.videoproducer.capture.d.a(this.u, ((Integer) rangeC.getLower()).intValue(), ((Integer) rangeC.getUpper()).intValue());
        a(r20Var.a().n(iA), "setExposureCompensation", "exposure: ".concat(String.valueOf(iA)));
    }

    private void c() {
        r20 r20Var = this.i;
        if (r20Var == null) {
            LiteavLog.e("CameraXController", "updateTorch fail, mCameraStatus:" + this.j);
        } else if (!r20Var.b().m()) {
            LiteavLog.w("CameraXController", "updateTorch fail, current camera no support flash unit.");
        } else {
            boolean z = this.x;
            a(r20Var.a().j(z), "updateTorch", "enabled: ".concat(String.valueOf(z)));
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void enableCameraDynamicFps(boolean z) {
        this.q = z;
        LiteavLog.i("CameraXController", "enableCameraDynamicFps:".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void enableFaceDetection(boolean z) {
        this.F = z;
        LiteavLog.i("CameraXController", "enable face detection is: ".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void enableTapToFocus(boolean z) {
        if (this.y == z) {
            return;
        }
        LiteavLog.i("CameraXController", "enableTapToFocus:".concat(String.valueOf(z)));
        this.y = z;
        r20 r20Var = this.i;
        if (this.y || r20Var == null) {
            return;
        }
        a(r20Var.a().f(), "cancelFocusAndMetering", (String) null);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public FaceRect getCameraFaceRect() {
        return this.I.a();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public l getCameraSystemRotation() {
        return this.n;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public int getCameraSystemRotationValue() {
        return this.n.mValue;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public int getCurrentCameraISO() {
        return this.K;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public float getExposureCompensationStep() {
        r20 r20Var = this.i;
        if (r20Var == null) {
            LiteavLog.e("CameraXController", "getExposureCompensationStep fail, mCameraStatus:" + this.j);
            return 0.0f;
        }
        Rational rationalA = r20Var.b().s().a();
        if (!rationalA.isNaN()) {
            return rationalA.floatValue();
        }
        LiteavLog.e("CameraXController", "getExposureCompensationStep fail, step is NaN");
        return 0.0f;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public int getMaxZoom() {
        return Math.round(this.w);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public Size getPreviewSize() {
        return this.r;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean isCameraAutoFocusFaceModeSupported() {
        r20 r20Var = this.i;
        return r20Var != null && a(r20Var.b());
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean isCameraFocusPositionInPreviewSupported() {
        return this.z;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean isCurrentPreviewSizeAspectRatioMatch(int i, int i2, boolean z) {
        Size size = this.r;
        List<Size> list = this.s;
        if (size == null || list == null) {
            LiteavLog.w("CameraXController", "isCurrentPreviewSizeAspectRatioMatch fail, status:" + this.j);
            return false;
        }
        l lVar = this.o;
        if (lVar == null) {
            lVar = this.n;
        }
        return com.tencent.liteav.videoproducer.capture.d.a(size, com.tencent.liteav.videoproducer.capture.d.a(list, lVar, i, i2, this.p), z);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean isTorchSupported() {
        r20 r20Var = this.i;
        if (r20Var == null) {
            return false;
        }
        return r20Var.b().m();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean isZoomSupported() {
        return this.w > 1.0f;
    }

    public void onSurfaceRequested(wt4 wt4Var) {
        SurfaceTexture surfaceTexture = this.m;
        if (surfaceTexture == null) {
            wt4Var.w();
            a(false);
            return;
        }
        android.util.Size sizeP = wt4Var.p();
        this.r = new Size(sizeP.getWidth(), sizeP.getHeight());
        this.I.a(sizeP.getWidth(), sizeP.getHeight());
        LiteavLog.i("CameraXController", "request surface, size:" + sizeP.getWidth() + "x" + sizeP.getHeight());
        surfaceTexture.setDefaultBufferSize(sizeP.getWidth(), sizeP.getHeight());
        Surface surface = new Surface(surfaceTexture);
        wt4Var.t(surface, this.c, new CameraXController$SurfaceReleaseListener(this, surface));
        a(true);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setCameraRotationCorrectionValue(int i) {
        this.o = l.b(i) ? l.a(i) : null;
        LiteavLog.i("CameraXController", "camera rotation correction is " + this.o);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setCameraStabilizationMode(int i) {
        CameraControllerInterface$b cameraControllerInterface$b;
        a$a a_aA = a$a.a(i);
        r20 r20Var = this.i;
        if (a_aA == this.B || r20Var == null) {
            return;
        }
        LiteavLog.i("CameraXController", "setCameraStabilizationMode:".concat(String.valueOf(a_aA)));
        if (!this.C) {
            this.C = true;
            r20 r20Var2 = this.i;
            if (r20Var2 == null) {
                LiteavLog.w("CameraXController", "checkCameraStabilizationAbility failed, status: " + this.j);
                this.D = false;
                this.E = false;
            } else {
                v40 v40VarB = r20Var2.b();
                this.D = a((int[]) a(v40VarB, CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION));
                this.E = a((int[]) a(v40VarB, CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES));
                LiteavLog.i("CameraXController", "Front camera:" + this.l + ",check camera stabilization ability, OIS supported: " + this.D + ", EIS supported: " + this.E);
            }
        }
        this.B = a_aA;
        r20 r20Var3 = this.i;
        if (r20Var3 == null) {
            LiteavLog.i("CameraXController", "applyStabilizationConfig skipped, camera is not ready");
            return;
        }
        try {
            int i2 = CameraXController$2.a[this.B.ordinal()];
            if (i2 == 1 || i2 == 2) {
                cameraControllerInterface$b = new CameraControllerInterface$b(this.D, this.E);
            } else if (i2 != 3) {
                cameraControllerInterface$b = i2 != 4 ? new CameraControllerInterface$b(false, false) : new CameraControllerInterface$b(false, this.E);
            } else {
                cameraControllerInterface$b = this.D ? new CameraControllerInterface$b(true, false) : new CameraControllerInterface$b(false, this.E);
            }
            a(vy.n(r20Var3.a()).g(new g80$a().f(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf(cameraControllerInterface$b.a ? 1 : 0)).f(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(cameraControllerInterface$b.b ? 1 : 0)).d()), "applyStabilizationConfig", "OIS:" + cameraControllerInterface$b.a + ", EIS:" + cameraControllerInterface$b.b);
        } catch (Throwable th) {
            LiteavLog.e("CameraXController", "applyStabilizationConfig failed", th);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setExposureCompensation(int i) {
        r20 r20Var = this.i;
        if (r20Var == null) {
            LiteavLog.e("CameraXController", "setExposureCompensation fail, mCameraStatus:" + this.j);
            return;
        }
        fd1 fd1VarS = r20Var.b().s();
        if (!fd1VarS.b()) {
            LiteavLog.i("CameraXController", "camera doesn't support exposure compensation");
            return;
        }
        Range rangeC = fd1VarS.c();
        int iA = com.tencent.liteav.base.util.g.a(i, ((Integer) rangeC.getLower()).intValue(), ((Integer) rangeC.getUpper()).intValue());
        a(r20Var.a().n(iA), "setExposureCompensation", "exposure: ".concat(String.valueOf(iA)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setExposureCompensationNormalization(float f) {
        this.u = f;
        b();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setFaceAEStrategy(int i) {
        this.J = i;
        LiteavLog.i("CameraXController", "set enable camera face ae value is: " + this.J);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setResolutionStrategy(int i) {
        this.p = i;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void setZoom(float f) {
        float fA = com.tencent.liteav.base.util.g.a(f, 0.0f, 1.0f);
        if (this.t == fA) {
            return;
        }
        this.t = fA;
        a();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void startAutoFocusAtPosition(int i, int i2) {
        int i3;
        int i4;
        if (!this.y || !this.z) {
            LiteavLog.i("CameraXController", "startAutoFocusAtPosition ignored, tap to focus is disabled or camera does not support auto focus");
            return;
        }
        r20 r20Var = this.i;
        if (r20Var == null) {
            LiteavLog.e("CameraXController", "startAutoFocusAtPosition fail, mCameraStatus:" + this.j);
            return;
        }
        Size size = this.r;
        if (size == null || (i3 = size.width) <= 0 || (i4 = size.height) <= 0) {
            LiteavLog.e("CameraXController", "startAutoFocusAtPosition fail, preview size is null");
            return;
        }
        if (i < 0 || i >= i3 || i2 < 0 || i2 >= i4) {
            LiteavLog.w("CameraXController", "startAutoFocusAtPosition invalid point (" + i + ", " + i2 + ")");
            return;
        }
        if (!this.A.compareAndSet(false, true)) {
            LiteavLog.i("CameraXController", "startAutoFocusAtPosition ignored, is auto focusing");
            return;
        }
        try {
            yl2 yl2VarM = r20Var.a().m(new xq1$a(new bt4(size.width, size.height).b(i, i2), 3).b());
            yl2VarM.a(d.a(this, yl2VarM, i, i2), this.c);
        } catch (Exception e) {
            LiteavLog.e("CameraXController", "startAutoFocusAtPosition failed, point:(" + i + ", " + i2 + ")", e);
            this.A.set(false);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public boolean startCapture(CameraCaptureParams cameraCaptureParams, SurfaceTexture surfaceTexture, CameraEventCallback cameraEventCallback) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            LiteavLog.e("CameraXController", "startCapture must not be called on the UI thread");
            return false;
        }
        if (cameraCaptureParams == null || surfaceTexture == null) {
            LiteavLog.e("CameraXController", "captureParams or surfaceTexture is null");
            return false;
        }
        if (this.j != CameraControllerInterface$c.IDLE) {
            LiteavLog.e("CameraXController", "it's capturing, you should Stop first.");
            return false;
        }
        this.k = cameraEventCallback;
        if (a(cameraCaptureParams, surfaceTexture)) {
            this.j = CameraControllerInterface$c.PREVIEWING;
            return true;
        }
        stopCapture();
        return false;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void stopCapture() {
        CountDownLatch countDownLatch = this.e;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        this.e = null;
        if (this.G) {
            this.G = false;
            r20 r20Var = this.i;
            if (r20Var != null) {
                try {
                    a(vy.n(r20Var.a()).g(new g80$a().f(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0).d()), "stopFaceDetection", (String) null);
                } catch (Throwable th) {
                    LiteavLog.w("CameraXController", "stopFaceDetection failed", th);
                }
            }
        }
        this.f.set(false);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        this.b.post(c.a(this, countDownLatch2));
        try {
            countDownLatch2.await();
        } catch (InterruptedException e) {
            LiteavLog.e("CameraXController", "stopCapture interrupted while waiting unbind preview", e);
        }
        this.m = null;
        this.r = null;
        this.s = null;
        this.n = l.NORMAL;
        this.x = false;
        this.v = 1.0f;
        this.w = 1.0f;
        this.z = false;
        this.A.set(false);
        this.C = false;
        this.D = false;
        this.E = false;
        this.B = a$a.OFF;
        this.H = null;
        this.K = 0;
        this.I.b();
        this.j = CameraControllerInterface$c.IDLE;
        LiteavLog.i("CameraXController", "stopCapture success");
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public void turnOnTorch(boolean z) {
        if (this.x == z) {
            return;
        }
        LiteavLog.i("CameraXController", "turnOnTorch:".concat(String.valueOf(z)));
        this.x = z;
        c();
    }

    public static /* synthetic */ CameraEventCallback c(CameraXController cameraXController) {
        return cameraXController.k;
    }

    private static l c(v40 v40Var) {
        if (v40Var == null) {
            LiteavLog.w("CameraXController", "getSensorRotation fail, cameraInfo is null");
            return l.NORMAL;
        }
        try {
            return l.a(v40Var.f());
        } catch (Exception e) {
            LiteavLog.e("CameraXController", "getSensorRotation failed", e);
            return l.NORMAL;
        }
    }

    public static /* synthetic */ CameraControllerInterface$c b(CameraXController cameraXController) {
        return cameraXController.j;
    }

    private static List<Size> b(v40 v40Var) {
        if (v40Var == null) {
            LiteavLog.e("CameraXController", "getSupportedPreviewSizes fail, cameraInfo is null");
            return null;
        }
        try {
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(v40Var, CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap == null) {
                LiteavLog.e("CameraXController", "getSupportedPreviewSizes fail, StreamConfigurationMap is null");
                return null;
            }
            android.util.Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            if (outputSizes == null) {
                LiteavLog.e("CameraXController", "getSupportedPreviewSizes fail, output sizes is null");
                return null;
            }
            ArrayList arrayList = new ArrayList(outputSizes.length);
            for (android.util.Size size : outputSizes) {
                arrayList.add(new Size(size.getWidth(), size.getHeight()));
            }
            return arrayList;
        } catch (Exception e) {
            LiteavLog.e("CameraXController", "getSupportedPreviewSizes failed", e);
            return null;
        }
    }

    public static /* synthetic */ r a(CameraXController cameraXController) {
        return cameraXController.d;
    }

    private boolean a(CameraCaptureParams cameraCaptureParams, SurfaceTexture surfaceTexture) {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            LiteavLog.e("CameraXController", "startCaptureInternal failed, application context is null");
            return false;
        }
        this.m = surfaceTexture;
        Boolean bool = cameraCaptureParams.a;
        this.l = bool == null || bool.booleanValue();
        this.C = false;
        try {
            this.f.set(false);
            this.e = new CountDownLatch(1);
            yl2 yl2VarE = ux3.e(applicationContext);
            yl2VarE.a(b.a(this, yl2VarE, cameraCaptureParams), this.c);
            this.e.await();
            if (!this.f.get()) {
                return false;
            }
            r20 r20Var = this.i;
            if (r20Var != null) {
                oi5 oi5Var = (oi5) r20Var.b().v().e();
                if (oi5Var == null) {
                    LiteavLog.w("CameraXController", "updateZoomLevelRange fail, zoom state is null");
                } else {
                    this.v = oi5Var.c();
                    this.w = oi5Var.a();
                    LiteavLog.i("CameraXController", "updateZoomLevelRange, minZoomLevel:" + this.v + ", maxZoomLevel:" + this.w);
                }
            }
            a();
            b();
            c();
            r20 r20Var2 = this.i;
            if (r20Var2 == null) {
                LiteavLog.w("CameraXController", "checkFocusMeteringAbility failed, status: " + this.j);
                this.z = false;
            } else {
                boolean zW = r20Var2.b().w(new xq1$a(new bt4(1.0f, 1.0f).b(0.5f, 0.5f), 1).b());
                this.z = zW;
                if (!zW) {
                    StringBuilder sb = new StringBuilder("Current ");
                    sb.append(this.l ? "front camera" : "back camera");
                    sb.append(" is not support focus position in preview.");
                    LiteavLog.w("CameraXController", sb.toString());
                }
            }
            LiteavLog.i("CameraXController", "startCaptureInternal success, zoomRange: (" + this.v + "," + this.w + "), supportFocusMetering: " + this.z);
            return true;
        } catch (InterruptedException e) {
            LiteavLog.e("CameraXController", "startCapture interrupted while waiting bind preview", e);
            a(false);
            return false;
        }
    }

    private static com.tencent.liteav.videoproducer.a.a[] a(Range<Integer>[] rangeArr) {
        if (rangeArr != null && rangeArr.length != 0) {
            ArrayList arrayList = new ArrayList(rangeArr.length);
            for (Range<Integer> range : rangeArr) {
                if (range != null && range.getLower() != null && range.getUpper() != null && ((Integer) range.getLower()).intValue() <= ((Integer) range.getUpper()).intValue()) {
                    arrayList.add(new com.tencent.liteav.videoproducer.a.a(((Integer) range.getLower()).intValue(), ((Integer) range.getUpper()).intValue()));
                }
            }
            return (com.tencent.liteav.videoproducer.a.a[]) arrayList.toArray(new com.tencent.liteav.videoproducer.a.a[0]);
        }
        return new com.tencent.liteav.videoproducer.a.a[0];
    }

    private void a(boolean z) {
        CountDownLatch countDownLatch = this.e;
        this.f.set(z);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public static /* synthetic */ void a(CameraXController cameraXController, CountDownLatch countDownLatch) {
        try {
            try {
                ux3 ux3Var = cameraXController.g;
                if (ux3Var != null) {
                    ux3Var.g();
                }
            } catch (Exception e) {
                LiteavLog.w("CameraXController", "unbindAll failed", e);
            }
            cameraXController.g = null;
            try {
                try {
                    CameraXController$SimpleLifecycleOwner cameraXController$SimpleLifecycleOwner = cameraXController.h;
                    if (cameraXController$SimpleLifecycleOwner != null) {
                        cameraXController$SimpleLifecycleOwner.destroy();
                    }
                } catch (Exception e2) {
                    LiteavLog.w("CameraXController", "destroy lifecycleOwner failed", e2);
                }
                cameraXController.h = null;
                cameraXController.i = null;
                countDownLatch.countDown();
            } catch (Throwable th) {
                cameraXController.h = null;
                throw th;
            }
        } catch (Throwable th2) {
            cameraXController.g = null;
            throw th2;
        }
    }

    public static /* synthetic */ void a(CameraXController cameraXController, yl2 yl2Var, int i, int i2) {
        try {
            try {
                LiteavLog.i("CameraXController", "startAutoFocusAtPosition result:" + ((or1) yl2Var.get()).c() + ", point:(" + i + ", " + i2 + ")");
            } catch (Exception e) {
                LiteavLog.e("CameraXController", "startAutoFocusAtPosition failed, point:(" + i + ", " + i2 + ")", e);
            }
        } finally {
            cameraXController.A.set(false);
        }
    }

    private void a() {
        r20 r20Var = this.i;
        if (r20Var == null) {
            return;
        }
        float f = this.v;
        float f2 = this.t;
        float f3 = this.w;
        float fA = com.tencent.liteav.base.util.g.a((f2 * (f3 - f)) + f, f, f3);
        a(r20Var.a().g(fA), "setZoom", "zoomRatio: ".concat(String.valueOf(fA)));
    }

    private static boolean a(v40 v40Var) {
        Integer num = (Integer) a(v40Var, CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
        return num != null && num.intValue() > 0;
    }

    private static v40 a(ux3 ux3Var, b60 b60Var) {
        try {
            List listB = b60Var.b(ux3Var.d());
            if (!listB.isEmpty()) {
                return (v40) listB.get(0);
            }
        } catch (Exception e) {
            LiteavLog.e("CameraXController", "selectCameraInfo failed", e);
        }
        LiteavLog.w("CameraXController", "selectCameraInfo fail, no camera matches the selector");
        return null;
    }

    private static <T> T a(v40 v40Var, CameraCharacteristics$Key<T> cameraCharacteristics$Key) {
        if (v40Var == null) {
            LiteavLog.w("CameraXController", "getCameraCharacteristic fail, cameraInfo is null, key:".concat(String.valueOf(cameraCharacteristics$Key)));
            return null;
        }
        try {
            return (T) q00.a(v40Var).b(cameraCharacteristics$Key);
        } catch (Throwable th) {
            LiteavLog.e("CameraXController", "getCameraCharacteristic failed, key:".concat(String.valueOf(cameraCharacteristics$Key)), th);
            return null;
        }
    }

    private static boolean a(int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i : iArr) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    private void a(yl2 yl2Var, String str, String str2) {
        yl2Var.a(e.a(this, str2, yl2Var, str), this.c);
    }

    public static /* synthetic */ void a(CameraXController cameraXController, String str, yl2 yl2Var, String str2) {
        if (str == null) {
            str = "";
        }
        try {
            yl2Var.get();
        } catch (CancellationException unused) {
            LiteavLog.i("CameraXController", str2 + " cancelled, " + str);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof z30$a) {
                LiteavLog.i(cameraXController.a.a(str2), "CameraXController", "%s cancelled by a newer request, %s", str2, str);
                return;
            }
            LiteavLog.e("CameraXController", str2 + " failed, " + str, e);
        } catch (Exception e2) {
            LiteavLog.e("CameraXController", str2 + " failed, " + str, e2);
        }
    }

    public static /* synthetic */ int a(int i) {
        switch (i) {
            case 1:
            case 2:
                return 1;
            case 3:
            case 6:
                return 4;
            case 4:
            default:
                return 0;
            case 5:
            case 7:
                return 2;
            case 8:
                return 5;
        }
    }

    public static /* synthetic */ void a(CameraXController cameraXController, CaptureResult captureResult) {
        Rect rect;
        Face[] faceArr;
        Integer num = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        cameraXController.K = num != null ? num.intValue() : 0;
        if (!cameraXController.F || !cameraXController.G || (rect = cameraXController.H) == null || (faceArr = (Face[]) captureResult.get(CaptureResult.STATISTICS_FACES)) == null || faceArr.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(faceArr.length);
        for (Face face : faceArr) {
            arrayList.add(face.getBounds());
        }
        Rect rect2 = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
        com.tencent.liteav.videoproducer.capture.c cVar = cameraXController.I;
        if (rect2 == null) {
            rect2 = rect;
        }
        cVar.a(arrayList, rect, rect2);
    }
}
