package androidx.media3.ui;

import android.os.Handler;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl$Transaction;
import android.view.SurfaceView;
import android.window.SurfaceSyncGroup;
import defpackage.hv3;
import defpackage.iv3;
import defpackage.jv3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PlayerView$f {
    public SurfaceSyncGroup a;

    public PlayerView$f() {
    }

    public static /* synthetic */ void a(PlayerView$f playerView$f, SurfaceView surfaceView, Runnable runnable) {
        playerView$f.getClass();
        AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
        if (rootSurfaceControl == null) {
            return;
        }
        SurfaceSyncGroup surfaceSyncGroupA = hv3.a("exo-sync-b-334901521");
        playerView$f.a = surfaceSyncGroupA;
        fw3.s(surfaceSyncGroupA.add(rootSurfaceControl, new jv3()));
        runnable.run();
        rootSurfaceControl.applyTransactionOnDraw(new SurfaceControl$Transaction());
    }

    public void c() {
        SurfaceSyncGroup surfaceSyncGroup = this.a;
        if (surfaceSyncGroup != null) {
            surfaceSyncGroup.markSyncReady();
            this.a = null;
        }
    }

    public void d(Handler handler, SurfaceView surfaceView, Runnable runnable) {
        handler.post(new iv3(this, surfaceView, runnable));
    }

    public /* synthetic */ PlayerView$f(PlayerView$a playerView$a) {
        this();
    }

    public static /* synthetic */ void b() {
    }
}
