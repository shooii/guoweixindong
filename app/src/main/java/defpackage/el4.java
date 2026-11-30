package defpackage;

import android.graphics.SurfaceTexture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class el4 implements Runnable {
    public final /* synthetic */ fl4 a;
    public final /* synthetic */ SurfaceTexture b;

    public /* synthetic */ el4(fl4 fl4Var, SurfaceTexture surfaceTexture) {
        this.a = fl4Var;
        this.b = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fl4.b(this.a, this.b);
    }
}
