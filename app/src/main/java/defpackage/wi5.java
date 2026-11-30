package defpackage;

import android.media.ImageWriter;
import android.media.ImageWriter$OnImageReleasedListener;
import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class wi5 implements ImageWriter$OnImageReleasedListener {
    public final /* synthetic */ c a;

    public /* synthetic */ wi5(c cVar) {
        this.a = cVar;
    }

    @Override // android.media.ImageWriter$OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        vi5$b.a(this.a, imageWriter);
    }
}
