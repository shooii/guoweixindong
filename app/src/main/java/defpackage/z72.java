package defpackage;

import android.media.ImageWriter;
import android.media.ImageWriter$OnImageReleasedListener;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class z72 implements ImageWriter$OnImageReleasedListener {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ ImageWriter$OnImageReleasedListener b;

    public /* synthetic */ z72(Executor executor, ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener) {
        this.a = executor;
        this.b = imageWriter$OnImageReleasedListener;
    }

    @Override // android.media.ImageWriter$OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        b82.b(this.a, this.b, imageWriter);
    }
}
