package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m31 implements i74 {
    public final dr a;
    public final i74 b;
    public final i74 c;

    public m31(dr drVar, i74 i74Var, i74 i74Var2) {
        this.a = drVar;
        this.b = i74Var;
        this.c = i74Var2;
    }

    @Override // defpackage.i74
    public u64 a(u64 u64Var, jn3 jn3Var) {
        Drawable drawable = (Drawable) u64Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(fr.c(((BitmapDrawable) drawable).getBitmap(), this.a), jn3Var);
        }
        if (drawable instanceof lx1) {
            return this.c.a(b(u64Var), jn3Var);
        }
        return null;
    }

    public static u64 b(u64 u64Var) {
        return u64Var;
    }
}
