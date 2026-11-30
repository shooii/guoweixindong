package defpackage;

import android.media.Image;
import android.media.ImageWriter;
import android.media.ImageWriter$OnImageReleasedListener;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b82 {
    public static /* synthetic */ void a(ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener, ImageWriter imageWriter) {
        imageWriter$OnImageReleasedListener.onImageReleased(imageWriter);
    }

    public static /* synthetic */ void b(Executor executor, ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener, ImageWriter imageWriter) {
        executor.execute(new a82(imageWriter$OnImageReleasedListener, imageWriter));
    }

    public static ImageWriter c(Surface surface, int i) {
        return ImageWriter.newInstance(surface, i);
    }

    public static void d(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }

    public static void e(ImageWriter imageWriter, ImageWriter$OnImageReleasedListener imageWriter$OnImageReleasedListener, Executor executor) {
        imageWriter.setOnImageReleasedListener(new z72(executor, imageWriter$OnImageReleasedListener), uq2.a());
    }
}
