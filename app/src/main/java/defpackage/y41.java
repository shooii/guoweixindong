package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class y41 implements yj0 {
    public final /* synthetic */ a51 a;
    public final /* synthetic */ SurfaceTexture b;
    public final /* synthetic */ Surface c;

    public /* synthetic */ y41(a51 a51Var, SurfaceTexture surfaceTexture, Surface surface) {
        this.a = a51Var;
        this.b = surfaceTexture;
        this.c = surface;
    }

    @Override // defpackage.yj0
    public final void accept(Object obj) {
        a51.f(this.a, this.b, this.c, (wt4$g) obj);
    }
}
