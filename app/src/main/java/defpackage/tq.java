package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tq implements i74 {
    public final Bitmap$CompressFormat a;
    public final int b;

    public tq() {
        this(Bitmap$CompressFormat.JPEG, 100);
    }

    @Override // defpackage.i74
    public u64 a(u64 u64Var, jn3 jn3Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) u64Var.get()).compress(this.a, this.b, byteArrayOutputStream);
        u64Var.n();
        return new dv(byteArrayOutputStream.toByteArray());
    }

    public tq(Bitmap$CompressFormat bitmap$CompressFormat, int i) {
        this.a = bitmap$CompressFormat;
        this.b = i;
    }
}
