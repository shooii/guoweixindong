package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import defpackage.v62;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface c extends AutoCloseable {
    c$a[] C();

    v62 L();

    @Override // java.lang.AutoCloseable
    void close();

    void g(Rect rect);

    int getFormat();

    int getHeight();

    Image getImage();

    int getWidth();
}
