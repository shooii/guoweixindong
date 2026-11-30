package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class p60 implements yj0 {
    public final /* synthetic */ Surface a;
    public final /* synthetic */ SurfaceTexture b;

    public /* synthetic */ p60(Surface surface, SurfaceTexture surfaceTexture) {
        this.a = surface;
        this.b = surfaceTexture;
    }

    @Override // defpackage.yj0
    public final void accept(Object obj) {
        q60.f(this.a, this.b, (wt4$g) obj);
    }
}
