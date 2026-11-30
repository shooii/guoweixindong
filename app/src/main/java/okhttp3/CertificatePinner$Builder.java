package okhttp3;

import defpackage.pf0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CertificatePinner$Builder {
    private final List<CertificatePinner$Pin> pins = new ArrayList();

    public final CertificatePinner$Builder add(String str, String... strArr) {
        str.getClass();
        strArr.getClass();
        for (String str2 : strArr) {
            this.pins.add(new CertificatePinner$Pin(str, str2));
        }
        return this;
    }

    public final CertificatePinner build() {
        return new CertificatePinner(pf0.n0(this.pins), null, 2, null);
    }

    public final List<CertificatePinner$Pin> getPins() {
        return this.pins;
    }
}
