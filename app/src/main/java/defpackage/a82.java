package defpackage;

import android.media.ImageWriter;
import android.media.ImageWriter$OnImageReleasedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class a82 implements Runnable {
    public final /* synthetic */ ImageWriter$OnImageReleasedListener a;
    public final /* synthetic */ ImageWriter b;

    public /* synthetic */ a82(ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener, ImageWriter imageWriter) {
        this.a = imageWriter$OnImageReleasedListener;
        this.b = imageWriter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b82.a(this.a, this.b);
    }
}
