package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ho3 extends go3 {
    public ho3(Object obj) {
        super(obj);
    }

    @Override // defpackage.fo3$a
    public void b(Surface surface) {
        ((OutputConfiguration) g()).addSurface(surface);
    }

    @Override // defpackage.fo3$a
    public void e() {
        ((OutputConfiguration) g()).enableSurfaceSharing();
    }

    @Override // defpackage.go3, defpackage.fo3$a
    public abstract Object g();
}
