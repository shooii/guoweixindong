package defpackage;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vq implements d74 {
    public final dr a;
    public final d74 b;

    public vq(dr drVar, d74 d74Var) {
        this.a = drVar;
        this.b = d74Var;
    }

    @Override // defpackage.e81
    public /* bridge */ /* synthetic */ boolean a(Object obj, File file, jn3 jn3Var) {
        return c((u64) obj, file, jn3Var);
    }

    @Override // defpackage.d74
    public a81 b(jn3 jn3Var) {
        return this.b.b(jn3Var);
    }

    public boolean c(u64 u64Var, File file, jn3 jn3Var) {
        return this.b.a(new fr(((BitmapDrawable) u64Var.get()).getBitmap(), this.a), file, jn3Var);
    }
}
