package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gv0 implements yj0 {
    public final /* synthetic */ uv0 a;
    public final /* synthetic */ wt4 b;
    public final /* synthetic */ SurfaceTexture c;
    public final /* synthetic */ Surface d;

    public /* synthetic */ gv0(uv0 uv0Var, wt4 wt4Var, SurfaceTexture surfaceTexture, Surface surface) {
        this.a = uv0Var;
        this.b = wt4Var;
        this.c = surfaceTexture;
        this.d = surface;
    }

    @Override // defpackage.yj0
    public final void accept(Object obj) {
        uv0.e(this.a, this.b, this.c, this.d, (wt4$g) obj);
    }
}
