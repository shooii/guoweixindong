package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x72 {
    public ec5 a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new br(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new p31(imageView);
        }
        tk5.a("Unhandled class: ", cls, ", try .as*(Class).transcode(ResourceTranscoder)");
        return null;
    }
}
