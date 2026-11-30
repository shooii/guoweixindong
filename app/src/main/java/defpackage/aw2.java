package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class aw2 implements h03 {
    public final Context a;

    public aw2(Context context) {
        this.a = context.getApplicationContext();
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
        if (zv2.d(i, i2) && e(jn3Var)) {
            return new h03$a(new j63(uri), xy4.g(this.a, uri));
        }
        return null;
    }

    public boolean d(Uri uri) {
        return zv2.c(uri);
    }

    public final boolean e(jn3 jn3Var) {
        Long l = (Long) jn3Var.c(h95.d);
        return l != null && l.longValue() == -1;
    }
}
