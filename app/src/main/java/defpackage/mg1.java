package defpackage;

import com.bluetrum.devicemanager.cmd.Request;
import net.bitdynamic.bitdynamicapp.view.FaceToFaceActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mg1 implements Runnable {
    public final /* synthetic */ Request a;

    public /* synthetic */ mg1(Request request) {
        this.a = request;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceToFaceActivity.n1(this.a);
    }
}
