package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class uu4 implements se {
    public final /* synthetic */ vu4 a;
    public final /* synthetic */ CameraDevice b;
    public final /* synthetic */ nf4 c;
    public final /* synthetic */ List d;

    public /* synthetic */ uu4(vu4 vu4Var, CameraDevice cameraDevice, nf4 nf4Var, List list) {
        this.a = vu4Var;
        this.b = cameraDevice;
        this.c = nf4Var;
        this.d = list;
    }

    @Override // defpackage.se
    public final yl2 apply(Object obj) {
        return vu4.I(this.a, this.b, this.c, this.d, (List) obj);
    }
}
