package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qy2$a implements kw1 {
    public final /* synthetic */ Surface a;
    public final /* synthetic */ SurfaceTexture b;
    public final /* synthetic */ qy2 c;

    public qy2$a(qy2 qy2Var, Surface surface, SurfaceTexture surfaceTexture) {
        this.c = qy2Var;
        this.a = surface;
        this.b = surfaceTexture;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
    }

    public void b(Void r1) {
        this.a.release();
        this.b.release();
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
