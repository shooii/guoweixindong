package defpackage;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt2 {
    public final ExtraCroppingQuirk a;

    public dt2() {
        this((ExtraCroppingQuirk) c11.b(ExtraCroppingQuirk.class));
    }

    public Size a(Size size) {
        Size sizeD;
        ExtraCroppingQuirk extraCroppingQuirk = this.a;
        return (extraCroppingQuirk == null || (sizeD = extraCroppingQuirk.d(ps4$d.PRIV)) == null || sizeD.getWidth() * sizeD.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeD;
    }

    public dt2(ExtraCroppingQuirk extraCroppingQuirk) {
        this.a = extraCroppingQuirk;
    }
}
