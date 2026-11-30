package defpackage;

import android.view.PixelCopy$OnPixelCopyFinishedListener;
import androidx.camera.view.d;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class du4 implements PixelCopy$OnPixelCopyFinishedListener {
    public final /* synthetic */ Semaphore a;

    public /* synthetic */ du4(Semaphore semaphore) {
        this.a = semaphore;
    }

    @Override // android.view.PixelCopy$OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        d.k(this.a, i);
    }
}
