package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p31 extends w72 {
    public p31(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.w72
    public /* bridge */ /* synthetic */ void n(Object obj) {
        p((Drawable) obj);
    }

    public void p(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
