package defpackage;

import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mn4 {
    public final ImageCaptureFailedForSpecificCombinationQuirk a = (ImageCaptureFailedForSpecificCombinationQuirk) a11.b(ImageCaptureFailedForSpecificCombinationQuirk.class);
    public final PreviewGreenTintQuirk b = (PreviewGreenTintQuirk) a11.b(PreviewGreenTintQuirk.class);

    public boolean a(String str, Collection collection) {
        ImageCaptureFailedForSpecificCombinationQuirk imageCaptureFailedForSpecificCombinationQuirk = this.a;
        if (imageCaptureFailedForSpecificCombinationQuirk != null) {
            return imageCaptureFailedForSpecificCombinationQuirk.h(str, collection);
        }
        if (this.b != null) {
            return PreviewGreenTintQuirk.f(str, collection);
        }
        return false;
    }
}
