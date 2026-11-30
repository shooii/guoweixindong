package defpackage;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g94 extends gr {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(fi2.a);
    public final int b;

    public g94(int i) {
        cw3.a(i > 0, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.gr
    public Bitmap c(dr drVar, Bitmap bitmap, int i, int i2) {
        return v25.o(drVar, bitmap, this.b);
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        return (obj instanceof g94) && this.b == ((g94) obj).b;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return b85.n(-569625254, b85.m(this.b));
    }
}
