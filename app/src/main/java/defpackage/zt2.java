package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zt2 extends mt2 {
    public final boolean isSurfaceValid;
    public final int surfaceIdentityHashCode;

    public zt2(Throwable th, nt2 nt2Var, Surface surface) {
        super(th, nt2Var);
        this.surfaceIdentityHashCode = System.identityHashCode(surface);
        this.isSurfaceValid = surface == null || surface.isValid();
    }
}
