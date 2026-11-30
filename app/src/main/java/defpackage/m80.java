package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class m80 implements se {
    public final /* synthetic */ p80 a;
    public final /* synthetic */ mf4 b;
    public final /* synthetic */ CameraDevice c;

    public /* synthetic */ m80(p80 p80Var, mf4 mf4Var, CameraDevice cameraDevice) {
        this.a = p80Var;
        this.b = mf4Var;
        this.c = cameraDevice;
    }

    @Override // defpackage.se
    public final yl2 apply(Object obj) {
        return p80.l(this.a, this.b, this.c, (List) obj);
    }
}
