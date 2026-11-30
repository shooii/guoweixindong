package defpackage;

import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xc4 implements SurfaceTexture$OnFrameAvailableListener {
    public final /* synthetic */ yc4 a;

    public /* synthetic */ xc4(yc4 yc4Var) {
        this.a = yc4Var;
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        yc4.c(this.a, surfaceTexture);
    }
}
