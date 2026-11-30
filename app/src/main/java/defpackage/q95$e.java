package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$FrameData;
import android.view.Choreographer$FrameTimeline;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q95$e extends q95$c implements Choreographer$VsyncCallback {
    public final Handler e;

    public q95$e(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager, null);
        this.e = f85.z();
    }

    public static /* synthetic */ void e(q95$e q95_e) {
        q95_e.a.postVsyncCallback(q95_e);
    }

    @Override // defpackage.q95$c
    public void c() {
        super.c();
        this.a.postVsyncCallback(this);
    }

    @Override // defpackage.q95$c
    public void d() {
        super.d();
        this.e.removeCallbacksAndMessages(null);
        this.a.removeVsyncCallback(this);
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayChanged(int i) {
        if (i == 0) {
            this.a.postVsyncCallback(this);
        }
    }

    public void onVsync(Choreographer$FrameData choreographer$FrameData) {
        this.c = choreographer$FrameData.getFrameTimeNanos();
        Choreographer$FrameTimeline[] frameTimelines = choreographer$FrameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.d = -9223372036854775807L;
        }
        this.e.postDelayed(new r95(this), 500L);
    }

    public /* synthetic */ q95$e(Choreographer choreographer, DisplayManager displayManager, q95$a q95_a) {
        this(choreographer, displayManager);
    }
}
