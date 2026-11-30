package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class a00 implements Runnable {
    public final /* synthetic */ Surface a;
    public final /* synthetic */ SurfaceTexture b;

    public /* synthetic */ a00(Surface surface, SurfaceTexture surfaceTexture) {
        this.a = surface;
        this.b = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l00.w(this.a, this.b);
    }
}
