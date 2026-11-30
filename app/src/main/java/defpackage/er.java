package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class er implements dr {
    @Override // defpackage.dr
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.dr
    public Bitmap d(int i, int i2, Bitmap$Config bitmap$Config) {
        return Bitmap.createBitmap(i, i2, bitmap$Config);
    }

    @Override // defpackage.dr
    public Bitmap e(int i, int i2, Bitmap$Config bitmap$Config) {
        return d(i, i2, bitmap$Config);
    }

    @Override // defpackage.dr
    public void b() {
    }

    @Override // defpackage.dr
    public void a(int i) {
    }
}
