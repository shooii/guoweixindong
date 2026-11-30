package defpackage;

import android.media.Image;
import android.media.ImageWriter;
import android.media.ImageWriter$OnImageReleasedListener;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class y72 {
    public static ImageWriter a(Surface surface, int i) {
        return b82.c(surface, i);
    }

    public static void b(ImageWriter imageWriter, Image image) {
        b82.d(imageWriter, image);
    }

    public static void c(ImageWriter imageWriter, ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener, Executor executor) {
        b82.e(imageWriter, imageWriter$OnImageReleasedListener, executor);
    }
}
