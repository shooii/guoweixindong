package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d82 extends zw0 {
    public final Surface o;

    public d82(Surface surface, Size size, int i) {
        super(size, i);
        this.o = surface;
    }

    @Override // defpackage.zw0
    public yl2 o() {
        return vw1.p(this.o);
    }

    public d82(Surface surface) {
        this.o = surface;
    }
}
