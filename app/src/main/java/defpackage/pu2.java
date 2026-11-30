package defpackage;

import android.media.metrics.PlaybackMetrics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class pu2 implements Runnable {
    public final /* synthetic */ uu2 a;
    public final /* synthetic */ PlaybackMetrics b;

    public /* synthetic */ pu2(uu2 uu2Var, PlaybackMetrics playbackMetrics) {
        this.a = uu2Var;
        this.b = playbackMetrics;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uu2.z0(this.a, this.b);
    }
}
