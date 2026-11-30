package defpackage;

import android.media.Image;
import android.media.ImageWriter;
import androidx.camera.core.c;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi5$b {
    public ImageWriter a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final Executor c;

    public vi5$b(Executor executor) {
        this.c = executor;
    }

    public static /* synthetic */ void a(c cVar, ImageWriter imageWriter) {
        cVar.close();
    }

    public void b() {
        this.b.set(false);
    }

    public boolean c(c cVar) {
        ImageWriter imageWriter;
        Image image = cVar.getImage();
        if (this.b.get() && (imageWriter = this.a) != null && image != null) {
            try {
                y72.b(imageWriter, image);
                y72.c(this.a, new wi5(cVar), this.c);
                return true;
            } catch (IllegalStateException e) {
                wn2.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e.getMessage());
            }
        }
        return false;
    }

    public void d(ImageWriter imageWriter) {
        if (this.b.get()) {
            if (this.a != null) {
                wn2.l("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                this.a.close();
            }
            this.a = imageWriter;
        }
    }

    public void e() {
        b();
        ImageWriter imageWriter = this.a;
        if (imageWriter != null) {
            imageWriter.close();
        }
    }
}
