package com.tencent.liteav.videoproducer.capture.b;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraManager$AvailabilityCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Builder;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.view.Surface;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.g;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.base.util.r;
import com.tencent.liteav.videoproducer.capture.CameraCaptureParams;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface$b;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface$c;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;
import com.tencent.liteav.videoproducer.capture.FaceRect;
import com.tencent.liteav.videoproducer.producer.a$a;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a extends CameraControllerInterface {
    private static boolean c;
    private CountDownLatch A;
    private CameraEventCallback B;
    private Rect H;
    private final r g;
    private CaptureRequest l;
    private CaptureRequest$Builder m;
    private Size n;
    private SurfaceTexture s;
    private CountDownLatch z;
    private static final HashMap<String, CameraCharacteristics> b = new HashMap<>();
    private static String d = "";
    private static String e = "";
    private final Handler f = new Handler(Looper.getMainLooper());
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicReference<CameraDevice> i = new AtomicReference<>();
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final AtomicReference<CameraCaptureSession> k = new AtomicReference<>();
    private l o = l.NORMAL;
    private l p = null;
    private boolean q = false;
    private int r = 0;
    private boolean t = true;
    private boolean u = true;
    private boolean v = true;
    private int w = -1;
    private CameraControllerInterface$c x = CameraControllerInterface$c.IDLE;
    private boolean y = false;
    public boolean a = false;
    private float C = 0.0f;
    private float D = 0.0f;
    private float E = 1.0f;
    private boolean F = false;
    private boolean G = false;
    private com.tencent.liteav.videoproducer.capture.c I = new com.tencent.liteav.videoproducer.capture.c();
    private int J = 0;
    private int K = 1;
    private a$a L = a$a.OFF;
    private boolean M = false;
    private boolean N = false;
    private boolean O = false;
    private final CameraDevice$StateCallback P = new a$1(this);
    private final CameraCaptureSession$StateCallback Q = new a$2(this);
    private final CameraManager$AvailabilityCallback R = new a$3(this);
    private final CameraCaptureSession$CaptureCallback S = new a$4(this);

    public a(r rVar) {
        this.g = rVar;
    }

    private boolean a(int i, int i2) {
        String strB = b(this.t);
        if (a() == null) {
            LiteavLog.e("Camera2Controller", "openCamera fail getCameraCharacteristics null");
            return false;
        }
        l lVarA = l.a(((Integer) a().get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue());
        this.o = lVarA;
        l lVar = this.p;
        if (lVar != null) {
            lVarA = lVar;
        }
        this.n = com.tencent.liteav.videoproducer.capture.d.a(f(), lVarA, i, i2, this.K);
        StringBuilder sb = new StringBuilder("openCamera ,id:");
        sb.append(strB);
        sb.append(",");
        sb.append(this.t ? "front camera" : "back camera");
        sb.append(" mPreviewSize ");
        sb.append(this.n);
        sb.append(" cameraRotation ");
        sb.append(lVarA);
        sb.append(" mIsCameraSupportAutoFocus ");
        sb.append(this.v);
        LiteavLog.i("Camera2Controller", sb.toString());
        try {
            this.z = new CountDownLatch(1);
            ((CameraManager) ContextUtils.getApplicationContext().getSystemService("camera")).openCamera(strB, this.P, this.f);
            this.z.await();
        } catch (Throwable th) {
            LiteavLog.e("Camera2Controller", "openCamera exception:".concat(String.valueOf(th)));
            a(false, (CameraDevice) null);
        }
        return this.h.get();
    }

    private void b(float f) {
        if (this.m == null || a() == null) {
            LiteavLog.e("Camera2Controller", "setExposureCompensation fail, value:" + f + " mCameraStatus:" + this.x);
            return;
        }
        Range range = (Range) a().get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        int iIntValue = ((Integer) range.getLower()).intValue();
        int iIntValue2 = ((Integer) range.getUpper()).intValue();
        if (iIntValue == 0 && iIntValue2 == 0) {
            LiteavLog.i("Camera2Controller", "camera doesn't support exposure compensation");
        } else {
            this.m.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(com.tencent.liteav.videoproducer.capture.d.a(f, iIntValue, iIntValue2)));
        }
    }

    private Rect c(float f) {
        Rect rect = (Rect) a().get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null || rect.height() <= 0 || rect.width() <= 0) {
            return null;
        }
        float fA = (g.a(f, 0.0f, 1.0f) * (this.E - 1.0f)) + 1.0f;
        int iWidth = (int) (rect.width() / this.E);
        int iHeight = (int) (rect.height() / this.E);
        int iWidth2 = rect.width() - iWidth;
        int iHeight2 = rect.height() - iHeight;
        float f2 = fA - 1.0f;
        float f3 = this.E;
        int i = (int) (((iWidth2 * f2) / (f3 - 1.0f)) / 2.0f);
        int i2 = (int) (((iHeight2 * f2) / (f3 - 1.0f)) / 2.0f);
        return new Rect(i, i2, rect.width() - i, rect.height() - i2);
    }

    private void d() {
        CaptureRequest$Builder captureRequest$Builder;
        CameraCaptureSession cameraCaptureSession = this.k.get();
        if (cameraCaptureSession == null || (captureRequest$Builder = this.m) == null) {
            return;
        }
        try {
            cameraCaptureSession.setRepeatingRequest(captureRequest$Builder.build(), this.S, null);
        } catch (Throwable th) {
            LiteavLog.e("Camera2Controller", "updatePreview exception:".concat(String.valueOf(th)));
        }
    }

    private void e() {
        CameraCharacteristics cameraCharacteristicsA;
        int i = this.r;
        if (i != 0) {
            if (i != 2 || this.t) {
                if ((i == 3 && this.t) || this.m == null || (cameraCharacteristicsA = a()) == null) {
                    return;
                }
                for (int i2 : (int[]) cameraCharacteristicsA.get(CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES)) {
                    if (i2 == 1) {
                        this.m.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                        this.m.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
                        LiteavLog.i("Camera2Controller", "set control scene mode to 1");
                        return;
                    }
                }
                LiteavLog.e("Camera2Controller", "enable face ae, but device not support.");
            }
        }
    }

    private List<Size> f() {
        if (a() == null) {
            LiteavLog.e("Camera2Controller", "getPreviewSizes error, Characteristics is null");
            return null;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a().get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            LiteavLog.e("Camera2Controller", "getPreviewSizes map null");
            return null;
        }
        android.util.Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        if (outputSizes == null) {
            LiteavLog.e("Camera2Controller", "getPreviewSizes choices is null");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (android.util.Size size : outputSizes) {
            arrayList.add(new Size(size.getWidth(), size.getHeight()));
        }
        return arrayList;
    }

    private boolean g() {
        return a() == null || this.m == null || this.x != CameraControllerInterface$c.PREVIEWING;
    }

    public static /* synthetic */ float h(a aVar) {
        return aVar.D;
    }

    public static /* synthetic */ com.tencent.liteav.videoproducer.capture.c i(a aVar) {
        return aVar.I;
    }

    public static /* synthetic */ boolean j(a aVar) {
        aVar.y = false;
        return false;
    }

    public static /* synthetic */ CaptureRequest$Builder k(a aVar) {
        return aVar.m;
    }

    public static /* synthetic */ void l(a aVar) {
        aVar.d();
    }

    public static /* synthetic */ r m(a aVar) {
        return aVar.g;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableCameraDynamicFps(boolean z) {
        this.q = z;
        LiteavLog.i("Camera2Controller", "set enable camera dynamic fps value is:".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableFaceDetection(boolean z) {
        this.F = z;
        LiteavLog.i("Camera2Controller", "enable face detection is: ".concat(String.valueOf(z)));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void enableTapToFocus(boolean z) {
        this.u = z;
        if (this.y) {
            return;
        }
        c(z);
        d();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final FaceRect getCameraFaceRect() {
        return this.I.a();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final l getCameraSystemRotation() {
        return this.o;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getCameraSystemRotationValue() {
        return this.o.mValue;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getCurrentCameraISO() {
        return this.J;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final float getExposureCompensationStep() {
        if (a() == null) {
            LiteavLog.e("Camera2Controller", "getExposureCompensationStep fail, mCameraStatus:" + this.x);
            return 0.0f;
        }
        Rational rational = (Rational) a().get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
        if (rational != null) {
            return rational.floatValue();
        }
        LiteavLog.e("Camera2Controller", "getExposureCompensationStep fail, rational is null");
        return 0.0f;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final int getMaxZoom() {
        return Math.round(this.E);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final Size getPreviewSize() {
        return this.n;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraAutoFocusFaceModeSupported() {
        return a() != null && ((Integer) a().get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCameraFocusPositionInPreviewSupported() {
        return a() != null && ((Integer) a().get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() > 0;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isCurrentPreviewSizeAspectRatioMatch(int i, int i2, boolean z) {
        l lVar = this.p;
        if (lVar == null) {
            lVar = this.o;
        }
        return com.tencent.liteav.videoproducer.capture.d.a(this.n, com.tencent.liteav.videoproducer.capture.d.a(f(), lVar, i, i2, this.K), z);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isTorchSupported() {
        return a() != null && ((Boolean) a().get(CameraCharacteristics.FLASH_INFO_AVAILABLE)).booleanValue();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean isZoomSupported() {
        return a() != null && this.E > 0.0f;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setCameraRotationCorrectionValue(int i) {
        this.p = l.b(i) ? l.a(i) : null;
        LiteavLog.i("Camera2Controller", "camera rotation correction is " + this.p);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setCameraStabilizationMode(int i) {
        CameraControllerInterface$b cameraControllerInterface$b;
        a$a a_aA = a$a.a(i);
        if (this.m == null || this.k.get() == null || a_aA == this.L) {
            return;
        }
        if (!this.M) {
            this.M = true;
            this.N = false;
            int[] iArr = (int[]) a().get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr != null && iArr.length > 0) {
                for (int i2 : iArr) {
                    if (i2 == 1) {
                        this.N = true;
                        break;
                    }
                }
            }
            this.O = false;
            int[] iArr2 = (int[]) a().get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            if (iArr2 != null && iArr2.length > 0) {
                for (int i3 : iArr2) {
                    if (i3 == 1) {
                        this.O = true;
                        break;
                    }
                }
            }
            LiteavLog.i("Camera2Controller", "Front camera:" + this.t + ",check camera stabilization ability, OIS supported: " + this.N + ", EIS supported: " + this.O);
        }
        this.L = a_aA;
        try {
            int i4 = a$5.a[a_aA.ordinal()];
            if (i4 == 1 || i4 == 2) {
                cameraControllerInterface$b = new CameraControllerInterface$b(this.N, this.O);
            } else if (i4 != 3) {
                cameraControllerInterface$b = i4 != 4 ? new CameraControllerInterface$b(false, false) : new CameraControllerInterface$b(false, this.O);
            } else {
                boolean z = this.N;
                cameraControllerInterface$b = z ? new CameraControllerInterface$b(z, false) : new CameraControllerInterface$b(false, this.O);
            }
            this.m.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf(cameraControllerInterface$b.a ? 1 : 0));
            this.m.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(cameraControllerInterface$b.b ? 1 : 0));
            this.l = this.m.build();
            this.k.get().setRepeatingRequest(this.l, null, null);
            LiteavLog.i("Camera2Controller", "front camera:" + this.t + ", setCameraStabilizationMode: requested=" + a_aA + ", OIS=" + cameraControllerInterface$b.a + ", EIS=" + cameraControllerInterface$b.b);
        } catch (Throwable th) {
            LiteavLog.e("Camera2Controller", "Failed to set camera stabilization mode: " + th.getMessage());
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setExposureCompensation(int i) {
        if (this.m == null || a() == null) {
            LiteavLog.e("Camera2Controller", "setExposureCompensation fail, value:" + i + " mCameraStatus:" + this.x);
            return;
        }
        if (((Integer) ((Range) a().get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE)).getUpper()).intValue() <= 0) {
            LiteavLog.i("Camera2Controller", "camera doesn't support exposure compensation");
        } else {
            this.m.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
            d();
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setExposureCompensationNormalization(float f) {
        this.C = f;
        b(f);
        d();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setFaceAEStrategy(int i) {
        this.r = i;
        LiteavLog.i("Camera2Controller", "set enable camera face ae value is: " + this.r);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setResolutionStrategy(int i) {
        this.K = i;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void setZoom(float f) {
        this.D = f;
        a(f);
        d();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[PHI: r9
  0x0084: PHI (r9v3 android.graphics.Rect) = (r9v2 android.graphics.Rect), (r9v7 android.graphics.Rect) binds: [B:24:0x0060, B:30:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void startAutoFocusAtPosition(int i, int i2) {
        int iWidth;
        int iHeight;
        int i3;
        int i4;
        int i5;
        double d2;
        double d3;
        double d4;
        Rect rect;
        if (this.u && this.v) {
            if (g() || this.y) {
                LiteavLog.e("Camera2Controller", "autoFocus not preview, mCameraStatus:" + this.x + " mIsAutoFocusing:" + this.y);
                return;
            }
            CameraCaptureSession cameraCaptureSession = this.k.get();
            if (cameraCaptureSession == null) {
                LiteavLog.e("Camera2Controller", "CameraCaptureSession get fail");
                return;
            }
            if (i >= 0) {
                Size size = this.n;
                if (i < size.width && i2 >= 0 && i2 < size.height) {
                    LiteavLog.i("Camera2Controller", "Start auto focus at (%d, %d)", Integer.valueOf(i), Integer.valueOf(i2));
                    double d5 = i;
                    double d6 = i2;
                    Rect rect2 = (Rect) this.l.get(CaptureRequest.SCALER_CROP_REGION);
                    if (rect2 == null) {
                        LiteavLog.e("Camera2Controller", "getMeteringRect can't get crop region");
                        rect2 = (Rect) a().get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                        if (rect2 == null || rect2.height() <= 0 || rect2.width() <= 0) {
                            rect = null;
                        } else {
                            iWidth = rect2.width();
                            iHeight = rect2.height();
                            Size size2 = this.n;
                            i3 = size2.height;
                            i4 = i3 * iWidth;
                            i5 = size2.width;
                            d2 = 0.0d;
                            if (i4 > i5 * iHeight) {
                                d3 = (((double) iHeight) * 1.0d) / ((double) i3);
                                d4 = 0.0d;
                                d2 = (((double) iWidth) - (((double) i5) * d3)) / 2.0d;
                            } else {
                                d3 = (((double) iWidth) * 1.0d) / ((double) i5);
                                d4 = (((double) iHeight) - (((double) i3) * d3)) / 2.0d;
                            }
                            double d7 = (d5 * d3) + d2 + ((double) rect2.left);
                            double d8 = (d3 * d6) + d4 + ((double) rect2.top);
                            rect = new Rect();
                            rect.left = g.a((int) (d7 - (((double) rect2.width()) * 0.05d)), 0, rect2.width());
                            rect.right = g.a((int) (d7 + (((double) rect2.width()) * 0.05d)), 0, rect2.width());
                            rect.top = g.a((int) (d8 - (((double) rect2.height()) * 0.05d)), 0, rect2.height());
                            rect.bottom = g.a((int) (d8 + (((double) rect2.height()) * 0.05d)), 0, rect2.height());
                        }
                    } else {
                        iWidth = rect2.width();
                        iHeight = rect2.height();
                        Size size3 = this.n;
                        i3 = size3.height;
                        i4 = i3 * iWidth;
                        i5 = size3.width;
                        d2 = 0.0d;
                        if (i4 > i5 * iHeight) {
                            d3 = (((double) iHeight) * 1.0d) / ((double) i3);
                            d4 = 0.0d;
                            d2 = (((double) iWidth) - (((double) i5) * d3)) / 2.0d;
                        } else {
                            d3 = (((double) iWidth) * 1.0d) / ((double) i5);
                            d4 = (((double) iHeight) - (((double) i3) * d3)) / 2.0d;
                        }
                        double d9 = (d5 * d3) + d2 + ((double) rect2.left);
                        double d10 = (d3 * d6) + d4 + ((double) rect2.top);
                        rect = new Rect();
                        rect.left = g.a((int) (d9 - (((double) rect2.width()) * 0.05d)), 0, rect2.width());
                        rect.right = g.a((int) (d9 + (((double) rect2.width()) * 0.05d)), 0, rect2.width());
                        rect.top = g.a((int) (d10 - (((double) rect2.height()) * 0.05d)), 0, rect2.height());
                        rect.bottom = g.a((int) (d10 + (((double) rect2.height()) * 0.05d)), 0, rect2.height());
                    }
                    if (rect == null) {
                        LiteavLog.e("Camera2Controller", "Illegal meterRect:null");
                        return;
                    }
                    try {
                        this.m.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 1000)});
                        this.m.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 1000)});
                        this.m.set(CaptureRequest.CONTROL_AF_MODE, 1);
                        this.m.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
                        this.m.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
                        this.y = true;
                        this.a = false;
                        this.m.setTag(this);
                        cameraCaptureSession.setRepeatingRequest(this.m.build(), this.S, this.f);
                        return;
                    } catch (Throwable th) {
                        LiteavLog.e("Camera2Controller", "startAutoFocusAtPosition exception:".concat(String.valueOf(th)));
                        return;
                    }
                }
            }
            LiteavLog.w("Camera2Controller", "Start auto focus at (%d, %d) invalid ", Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final boolean startCapture(CameraCaptureParams cameraCaptureParams, SurfaceTexture surfaceTexture, CameraEventCallback cameraEventCallback) {
        boolean z;
        this.B = cameraEventCallback;
        if (!c) {
            try {
                CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
                for (String str : cameraManager.getCameraIdList()) {
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    if (num != null && num.intValue() == 0 && SdkVersion.MINI_VERSION.equals(str)) {
                        b.put(str, cameraCharacteristics);
                        e = str;
                    } else if (num != null && num.intValue() == 1 && "0".equals(str)) {
                        b.put(str, cameraCharacteristics);
                        d = str;
                    }
                }
                LiteavLog.i("Camera2Controller", "initCamera2Ability front:" + e + ", back:" + d);
            } catch (Throwable th) {
                e = SdkVersion.MINI_VERSION;
                LiteavLog.e("Camera2Controller", "initCamera2Ability exception!".concat(String.valueOf(th)));
            }
            c = true;
        }
        if (cameraCaptureParams == null || surfaceTexture == null) {
            LiteavLog.e("Camera2Controller", "captureParams or surfaceTexture is null");
            return false;
        }
        CameraControllerInterface$c cameraControllerInterface$c = this.x;
        CameraControllerInterface$c cameraControllerInterface$c2 = CameraControllerInterface$c.IDLE;
        if (cameraControllerInterface$c != cameraControllerInterface$c2) {
            LiteavLog.e("Camera2Controller", "it's capturing, you should Stop first.");
            return false;
        }
        this.s = surfaceTexture;
        Boolean bool = cameraCaptureParams.a;
        this.t = bool == null || bool.booleanValue();
        if (a() == null) {
            z = false;
        } else {
            int[] iArr = (int[]) a().get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            if (iArr.length == 0 || (iArr.length == 1 && iArr[0] == 0)) {
                StringBuilder sb = new StringBuilder("Current ");
                sb.append(this.t ? "front camera " : "back camera ");
                sb.append(" is not support auto focus.");
                LiteavLog.w("Camera2Controller", sb.toString());
                z = false;
            } else {
                z = true;
            }
        }
        this.v = z;
        this.M = false;
        ((CameraManager) ContextUtils.getApplicationContext().getSystemService("camera")).registerAvailabilityCallback(this.R, this.f);
        if (!a(cameraCaptureParams.c, cameraCaptureParams.d)) {
            LiteavLog.e("Camera2Controller", "openCamera failed.");
            c();
            this.x = cameraControllerInterface$c2;
            return false;
        }
        if (!a(surfaceTexture)) {
            LiteavLog.e("Camera2Controller", "startPreview failed.");
            b();
            this.x = cameraControllerInterface$c2;
            return false;
        }
        com.tencent.liteav.videoproducer.capture.c cVar = this.I;
        cVar.a = this.o.mValue;
        Size size = this.n;
        cVar.a(size.width, size.height);
        this.I.b = this.t;
        this.m.set(CaptureRequest.CONTROL_AE_MODE, 1);
        int i = cameraCaptureParams.b;
        LiteavLog.i("Camera2Controller", "preferred fps: ".concat(String.valueOf(i)));
        Range range = new Range(Integer.valueOf(i), Integer.valueOf(i));
        CameraCharacteristics cameraCharacteristicsA = a();
        if (cameraCharacteristicsA == null) {
            LiteavLog.e("Camera2Controller", "camera characteristics is null");
        } else {
            com.tencent.liteav.videoproducer.a.a aVarA = com.tencent.liteav.videoproducer.capture.d.a(a((Range<Integer>[]) cameraCharacteristicsA.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)), i, this.q);
            if (aVarA != null) {
                range = new Range(Integer.valueOf(aVarA.a), Integer.valueOf(aVarA.b));
            }
        }
        LiteavLog.i("Camera2Controller", "get best matched fps range result is ".concat(String.valueOf(range)));
        this.m.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        c(this.u);
        a(this.D);
        b(this.C);
        e();
        if (this.F) {
            if (isCameraAutoFocusFaceModeSupported()) {
                try {
                    this.m.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                    this.G = true;
                } catch (Throwable th2) {
                    LiteavLog.e("Camera2Controller", "startFaceDetection exception:".concat(String.valueOf(th2)));
                }
            } else {
                LiteavLog.e("Camera2Controller", "Camera not support auto focus face mode");
            }
        }
        this.l = this.m.build();
        d();
        this.x = CameraControllerInterface$c.PREVIEWING;
        this.E = ((Float) a().get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        this.H = (Rect) a().get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        LiteavLog.i("Camera2Controller", "startCaptureInternal ok, mMaxZoomLevel:" + this.E);
        return true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void stopCapture() {
        CountDownLatch countDownLatch = this.z;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        this.z = null;
        CountDownLatch countDownLatch2 = this.A;
        if (countDownLatch2 != null) {
            countDownLatch2.countDown();
        }
        this.A = null;
        if (this.G) {
            try {
                this.m.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                this.G = false;
            } catch (Throwable th) {
                LiteavLog.e("Camera2Controller", "stopFaceDetection exception:".concat(String.valueOf(th)));
            }
        }
        b();
        c();
        this.l = null;
        this.a = false;
        this.h.set(false);
        this.s = null;
        this.w = -1;
        this.x = CameraControllerInterface$c.IDLE;
        this.I.b();
        LiteavLog.i("Camera2Controller", "stopCapture success");
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraControllerInterface
    public final void turnOnTorch(boolean z) {
        if (g()) {
            LiteavLog.e("Camera2Controller", "turnOnTorch error mCameraStatus:" + this.x);
            return;
        }
        boolean z2 = true;
        if (z && this.w != 2) {
            this.w = 2;
        } else if (z) {
            z2 = false;
        } else {
            this.w = 0;
        }
        LiteavLog.i("Camera2Controller", "turnOnTorch:" + z + ", mode:" + this.w + ", updateView:" + z2);
        if (z2) {
            this.m.set(CaptureRequest.FLASH_MODE, Integer.valueOf(this.w));
            d();
        }
    }

    public static /* synthetic */ Rect g(a aVar) {
        return aVar.H;
    }

    public static /* synthetic */ AtomicReference d(a aVar) {
        return aVar.i;
    }

    public static /* synthetic */ boolean f(a aVar) {
        return aVar.G;
    }

    public static /* synthetic */ boolean e(a aVar) {
        return aVar.F;
    }

    public static /* synthetic */ boolean b(a aVar) {
        return aVar.g();
    }

    private static String b(boolean z) {
        if (z) {
            return !TextUtils.isEmpty(e) ? e : d;
        }
        return !TextUtils.isEmpty(d) ? d : e;
    }

    private void b() {
        CameraCaptureSession andSet = this.k.getAndSet(null);
        if (andSet != null) {
            try {
                andSet.close();
            } catch (Throwable th) {
                LiteavLog.e("Camera2Controller", "closePreviewSession fail, Exception:".concat(String.valueOf(th)));
            }
        }
    }

    public static /* synthetic */ boolean c(a aVar) {
        return aVar.t;
    }

    private void c() {
        CameraDevice andSet = this.i.getAndSet(null);
        if (andSet != null) {
            try {
                andSet.close();
            } catch (Throwable th) {
                LiteavLog.e("Camera2Controller", "closeCamera fail, Exception:".concat(String.valueOf(th)));
            }
        }
        ((CameraManager) ContextUtils.getApplicationContext().getSystemService("camera")).unregisterAvailabilityCallback(this.R);
    }

    public static /* synthetic */ void b(a aVar, int i) {
        aVar.g.a(b.a(aVar, i));
    }

    private void c(boolean z) {
        CaptureRequest$Builder captureRequest$Builder = this.m;
        if (captureRequest$Builder == null) {
            return;
        }
        int i = z ? 1 : 3;
        captureRequest$Builder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(i));
        LiteavLog.i("Camera2Controller", "setFocusModeWithoutUpdatePreview to ".concat(String.valueOf(i)));
    }

    public static /* synthetic */ int c(a aVar, int i) {
        aVar.J = i;
        return i;
    }

    public static /* synthetic */ String a(boolean z) {
        return b(z);
    }

    public static /* synthetic */ AtomicBoolean a(a aVar) {
        return aVar.h;
    }

    public static /* synthetic */ void a(a aVar, boolean z, CameraCaptureSession cameraCaptureSession) {
        aVar.a(z, cameraCaptureSession);
    }

    public static /* synthetic */ void a(a aVar, boolean z, CameraDevice cameraDevice) {
        aVar.a(z, cameraDevice);
    }

    private void a(float f) {
        if (this.m != null && a() != null) {
            Rect rectC = c(f);
            if (rectC == null) {
                LiteavLog.e("Camera2Controller", "Illegal zoomRect:".concat(String.valueOf(rectC)));
                return;
            } else {
                this.m.set(CaptureRequest.SCALER_CROP_REGION, rectC);
                return;
            }
        }
        LiteavLog.e("Camera2Controller", "setZoom fail, scale:" + f + " mPreviewBuilder is null.");
    }

    public static /* synthetic */ void a(a aVar, int i) {
        if (aVar.g()) {
            LiteavLog.e("Camera2Controller", "onCameraError, but camera is invalid, do not send camera error.");
            return;
        }
        CameraEventCallback cameraEventCallback = aVar.B;
        if (cameraEventCallback != null) {
            cameraEventCallback.onCameraError(aVar, i);
        }
    }

    private void a(boolean z, CameraDevice cameraDevice) {
        CountDownLatch countDownLatch = this.z;
        this.h.set(z);
        this.i.set(cameraDevice);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    private void a(boolean z, CameraCaptureSession cameraCaptureSession) {
        CountDownLatch countDownLatch = this.A;
        this.j.set(z);
        this.k.set(cameraCaptureSession);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    private CameraCharacteristics a() {
        String strB = b(this.t);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return b.get(strB);
    }

    public static /* synthetic */ Rect a(a aVar, float f) {
        return aVar.c(f);
    }

    private boolean a(SurfaceTexture surfaceTexture) {
        try {
            CameraDevice cameraDevice = this.i.get();
            if (cameraDevice != null && surfaceTexture != null) {
                b();
                SurfaceTexture surfaceTexture2 = this.s;
                Size size = this.n;
                surfaceTexture2.setDefaultBufferSize(size.width, size.height);
                Surface surface = new Surface(this.s);
                CaptureRequest$Builder captureRequest$BuilderCreateCaptureRequest = cameraDevice.createCaptureRequest(3);
                this.m = captureRequest$BuilderCreateCaptureRequest;
                captureRequest$BuilderCreateCaptureRequest.addTarget(surface);
                List<Surface> listSingletonList = Collections.singletonList(surface);
                this.A = new CountDownLatch(1);
                cameraDevice.createCaptureSession(listSingletonList, this.Q, this.f);
                this.A.await();
                return this.j.get();
            }
            throw new IOException("startPreview cameraDevice null!");
        } catch (Throwable th) {
            LiteavLog.e("Camera2Controller", "startPreview exception", th);
            a(false, (CameraCaptureSession) null);
        }
    }

    private static com.tencent.liteav.videoproducer.a.a[] a(Range<Integer>[] rangeArr) {
        if (rangeArr != null && rangeArr.length > 0) {
            com.tencent.liteav.videoproducer.a.a[] aVarArr = new com.tencent.liteav.videoproducer.a.a[rangeArr.length];
            for (int i = 0; i < rangeArr.length; i++) {
                aVarArr[i] = new com.tencent.liteav.videoproducer.a.a(((Integer) rangeArr[i].getLower()).intValue(), ((Integer) rangeArr[i].getUpper()).intValue());
            }
            return aVarArr;
        }
        return new com.tencent.liteav.videoproducer.a.a[0];
    }

    public static /* synthetic */ void a(a aVar, boolean z) {
        LiteavLog.i("Camera2Controller", "onFocusCallback success:".concat(String.valueOf(z)));
        aVar.a = true;
        boolean z2 = aVar.u;
        if (z2) {
            return;
        }
        aVar.c(z2);
        aVar.d();
    }
}
