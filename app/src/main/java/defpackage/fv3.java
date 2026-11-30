package defpackage;

import android.graphics.Bitmap;
import androidx.media3.ui.PlayerView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class fv3 implements Runnable {
    public final /* synthetic */ PlayerView a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ fv3(PlayerView playerView, Bitmap bitmap) {
        this.a = playerView;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView.a(this.a, this.b);
    }
}
