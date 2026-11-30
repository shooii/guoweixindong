package defpackage;

import android.graphics.Bitmap;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wm4$a implements l31$b {
    public final d44 a;
    public final ca1 b;

    public wm4$a(d44 d44Var, ca1 ca1Var) {
        this.a = d44Var;
        this.b = ca1Var;
    }

    @Override // defpackage.l31$b
    public void a() {
        this.a.b();
    }

    @Override // defpackage.l31$b
    public void b(dr drVar, Bitmap bitmap) throws IOException {
        IOException iOExceptionA = this.b.a();
        if (iOExceptionA != null) {
            if (bitmap == null) {
                throw iOExceptionA;
            }
            drVar.c(bitmap);
            throw iOExceptionA;
        }
    }
}
