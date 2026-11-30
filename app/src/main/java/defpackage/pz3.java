package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pz3 implements h03 {
    public final Context a;
    public final h03 b;
    public final h03 c;
    public final Class d;

    public pz3(Context context, h03 h03Var, h03 h03Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = h03Var;
        this.c = h03Var2;
        this.d = cls;
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((Uri) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Uri) obj, i, i2, jn3Var);
    }

    public h03$a c(Uri uri, int i, int i2, jn3 jn3Var) {
        return new h03$a(new j63(uri), new pz3$d(this.a, this.b, this.c, uri, i, i2, jn3Var, this.d));
    }

    public boolean d(Uri uri) {
        return zv2.b(uri);
    }
}
