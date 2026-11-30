package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import android.view.Choreographer$FrameCallback;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q95$d extends q95$c implements Choreographer$FrameCallback {
    public q95$d(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager, null);
    }

    public static long e(DisplayManager displayManager) {
        Display display = displayManager.getDisplay(0);
        if (display != null) {
            return (long) (1.0E9d / ((double) display.getRefreshRate()));
        }
        nn2.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        return -9223372036854775807L;
    }

    @Override // defpackage.q95$c
    public void c() {
        super.c();
        this.a.postFrameCallback(this);
        this.d = e(this.b);
    }

    @Override // defpackage.q95$c
    public void d() {
        super.d();
        this.a.removeFrameCallback(this);
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer$FrameCallback
    public void doFrame(long j) {
        this.c = j;
        this.a.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayChanged(int i) {
        if (i == 0) {
            this.a.postFrameCallback(this);
            this.d = e(this.b);
        }
    }

    public /* synthetic */ q95$d(Choreographer choreographer, DisplayManager displayManager, q95$a q95_a) {
        this(choreographer, displayManager);
    }
}
