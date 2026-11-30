package defpackage;

import androidx.media3.ui.PlayerView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gv3 implements Runnable {
    public final /* synthetic */ PlayerView a;

    public /* synthetic */ gv3(PlayerView playerView) {
        this.a = playerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invalidate();
    }
}
