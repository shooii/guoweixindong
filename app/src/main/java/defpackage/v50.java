package defpackage;

import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v50 {
    public static xz3 a(String str, r30 r30Var) {
        uz3 uz3VarA = vz3.b().a();
        ArrayList arrayList = new ArrayList();
        if (uz3VarA.a(AeFpsRangeLegacyQuirk.class, AeFpsRangeLegacyQuirk.e(r30Var))) {
            arrayList.add(new AeFpsRangeLegacyQuirk(r30Var));
        }
        if (uz3VarA.a(AspectRatioLegacyApi21Quirk.class, AspectRatioLegacyApi21Quirk.e(r30Var))) {
            arrayList.add(new AspectRatioLegacyApi21Quirk());
        }
        if (uz3VarA.a(JpegHalCorruptImageQuirk.class, JpegHalCorruptImageQuirk.d(r30Var))) {
            arrayList.add(new JpegHalCorruptImageQuirk());
        }
        if (uz3VarA.a(JpegCaptureDownsizingQuirk.class, JpegCaptureDownsizingQuirk.d(r30Var))) {
            arrayList.add(new JpegCaptureDownsizingQuirk());
        }
        if (uz3VarA.a(CamcorderProfileResolutionQuirk.class, CamcorderProfileResolutionQuirk.d(r30Var))) {
            arrayList.add(new CamcorderProfileResolutionQuirk(r30Var));
        }
        if (uz3VarA.a(CaptureNoResponseQuirk.class, CaptureNoResponseQuirk.d(r30Var))) {
            arrayList.add(new CaptureNoResponseQuirk());
        }
        if (uz3VarA.a(LegacyCameraOutputConfigNullPointerQuirk.class, LegacyCameraOutputConfigNullPointerQuirk.d(r30Var))) {
            arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
        }
        if (uz3VarA.a(LegacyCameraSurfaceCleanupQuirk.class, LegacyCameraSurfaceCleanupQuirk.d(r30Var))) {
            arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
        }
        if (uz3VarA.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.d(r30Var))) {
            arrayList.add(new ImageCaptureWashedOutImageQuirk());
        }
        if (uz3VarA.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.d(r30Var))) {
            arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
        }
        if (uz3VarA.a(YuvImageOnePixelShiftQuirk.class, YuvImageOnePixelShiftQuirk.j(r30Var))) {
            arrayList.add(new YuvImageOnePixelShiftQuirk());
        }
        if (uz3VarA.a(FlashTooSlowQuirk.class, FlashTooSlowQuirk.e(r30Var))) {
            arrayList.add(new FlashTooSlowQuirk());
        }
        if (uz3VarA.a(AfRegionFlipHorizontallyQuirk.class, AfRegionFlipHorizontallyQuirk.d(r30Var))) {
            arrayList.add(new AfRegionFlipHorizontallyQuirk());
        }
        if (uz3VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, ConfigureSurfaceToSecondarySessionFailQuirk.d(r30Var))) {
            arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
        }
        if (uz3VarA.a(PreviewOrientationIncorrectQuirk.class, PreviewOrientationIncorrectQuirk.d(r30Var))) {
            arrayList.add(new PreviewOrientationIncorrectQuirk());
        }
        if (uz3VarA.a(CaptureSessionStuckQuirk.class, CaptureSessionStuckQuirk.d(r30Var))) {
            arrayList.add(new CaptureSessionStuckQuirk());
        }
        if (uz3VarA.a(ImageCaptureFlashNotFireQuirk.class, ImageCaptureFlashNotFireQuirk.d(r30Var))) {
            arrayList.add(new ImageCaptureFlashNotFireQuirk());
        }
        if (uz3VarA.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.d(r30Var))) {
            arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
        }
        if (uz3VarA.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.d(r30Var))) {
            arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
        }
        if (uz3VarA.a(IncorrectCaptureStateQuirk.class, IncorrectCaptureStateQuirk.d(r30Var))) {
            arrayList.add(new IncorrectCaptureStateQuirk());
        }
        if (uz3VarA.a(TorchFlashRequiredFor3aUpdateQuirk.class, TorchFlashRequiredFor3aUpdateQuirk.i(r30Var))) {
            arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(r30Var));
        }
        if (uz3VarA.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, PreviewStretchWhenVideoCaptureIsBoundQuirk.j())) {
            arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
        }
        if (uz3VarA.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, PreviewDelayWhenVideoCaptureIsBoundQuirk.d())) {
            arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
        }
        if (uz3VarA.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.k())) {
            arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
        }
        if (uz3VarA.a(TemporalNoiseQuirk.class, TemporalNoiseQuirk.e(r30Var))) {
            arrayList.add(new TemporalNoiseQuirk());
        }
        if (uz3VarA.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.f())) {
            arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
        }
        if (uz3VarA.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class, CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.d(r30Var))) {
            arrayList.add(new CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk());
        }
        if (uz3VarA.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.e())) {
            arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
        }
        xz3 xz3Var = new xz3(arrayList);
        wn2.a("CameraQuirks", "camera2 CameraQuirks = " + xz3.d(xz3Var));
        return xz3Var;
    }
}
