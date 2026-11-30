package defpackage;

import android.graphics.Bitmap;
import net.bitdynamic.bitdynamicapp.view.PhotoTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ws3 implements Runnable {
    public final /* synthetic */ PhotoTranslationActivity a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ ws3(PhotoTranslationActivity photoTranslationActivity, Bitmap bitmap) {
        this.a = photoTranslationActivity;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoTranslationActivity.J0(this.a, this.b);
    }
}
