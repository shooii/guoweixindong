package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface lu4$a {
    nf4 b(int i, List list, lu4$c lu4_c);

    yl2 h(List list, long j);

    Executor l();

    yl2 m(CameraDevice cameraDevice, nf4 nf4Var, List list);

    boolean stop();
}
