package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k74$d {
    public final Resources a;
    public final Resources$Theme b;

    public k74$d(Resources resources, Resources$Theme resources$Theme) {
        this.a = resources;
        this.b = resources$Theme;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k74$d.class == obj.getClass()) {
            k74$d k74_d = (k74$d) obj;
            if (this.a.equals(k74_d.a) && di3.a(this.b, k74_d.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return di3.b(this.a, this.b);
    }
}
