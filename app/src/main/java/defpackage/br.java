package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class br extends w72 {
    public br(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.w72
    public /* bridge */ /* synthetic */ void n(Object obj) {
        p((Bitmap) obj);
    }

    public void p(Bitmap bitmap) {
        ((ImageView) this.a).setImageBitmap(bitmap);
    }
}
