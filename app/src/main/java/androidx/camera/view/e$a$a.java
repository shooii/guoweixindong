package androidx.camera.view;

import android.graphics.SurfaceTexture;
import defpackage.hw3;
import defpackage.kw1;
import defpackage.wn2;
import defpackage.wt4$g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a$a implements kw1 {
    public final /* synthetic */ SurfaceTexture a;
    public final /* synthetic */ e$a b;

    public e$a$a(e$a e_a, SurfaceTexture surfaceTexture) {
        this.b = e_a;
        this.a = surfaceTexture;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
    }

    public void b(wt4$g wt4_g) {
        hw3.j(wt4_g.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
        wn2.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
        this.a.release();
        e eVar = this.b.a;
        if (eVar.j != null) {
            eVar.j = null;
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((wt4$g) obj);
    }
}
