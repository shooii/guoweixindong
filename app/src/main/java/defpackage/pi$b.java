package defpackage;

import android.hardware.Camera;
import android.hardware.Camera$AutoFocusCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pi$b implements Camera$AutoFocusCallback {
    public final /* synthetic */ pi a;

    public pi$b(pi piVar) {
        this.a = piVar;
    }

    public static /* synthetic */ void a(pi$b pi_b) {
        pi.d(pi_b.a, false);
        pi.e(pi_b.a);
    }

    @Override // android.hardware.Camera$AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        pi.c(this.a).post(new qi(this));
    }
}
