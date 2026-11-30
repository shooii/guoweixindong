package defpackage;

import android.media.metrics.TrackChangeEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ru2 implements Runnable {
    public final /* synthetic */ uu2 a;
    public final /* synthetic */ TrackChangeEvent b;

    public /* synthetic */ ru2(uu2 uu2Var, TrackChangeEvent trackChangeEvent) {
        this.a = uu2Var;
        this.b = trackChangeEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uu2.B0(this.a, this.b);
    }
}
