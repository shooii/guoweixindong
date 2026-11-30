package defpackage;

import androidx.camera.core.c;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ta1 {
    public boolean a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) a11.b(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.h(o70.i);
    }

    public boolean b(c cVar) {
        return a() && t72.i(cVar.getFormat());
    }
}
