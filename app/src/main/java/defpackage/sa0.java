package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sa0 extends gr {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(fi2.a);

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.gr
    public Bitmap c(dr drVar, Bitmap bitmap, int i, int i2) {
        return v25.d(drVar, bitmap, i, i2);
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        return obj instanceof sa0;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return 1101716364;
    }
}
