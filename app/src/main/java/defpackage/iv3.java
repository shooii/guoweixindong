package defpackage;

import android.view.SurfaceView;
import androidx.media3.ui.PlayerView$f;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class iv3 implements Runnable {
    public final /* synthetic */ PlayerView$f a;
    public final /* synthetic */ SurfaceView b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ iv3(PlayerView$f playerView$f, SurfaceView surfaceView, Runnable runnable) {
        this.a = playerView$f;
        this.b = surfaceView;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView$f.a(this.a, this.b, this.c);
    }
}
