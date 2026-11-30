package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v64 implements a74 {
    public final c74 a;
    public final dr b;

    public v64(c74 c74Var, dr drVar) {
        this.a = c74Var;
        this.b = drVar;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((Uri) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Uri) obj, i, i2, jn3Var);
    }

    public u64 c(Uri uri, int i, int i2, jn3 jn3Var) {
        u64 u64VarC = this.a.c(uri, i, i2, jn3Var);
        if (u64VarC == null) {
            return null;
        }
        return r31.a(this.b, (Drawable) u64VarC.get(), i, i2);
    }

    public boolean d(Uri uri, jn3 jn3Var) {
        return "android.resource".equals(uri.getScheme());
    }
}
