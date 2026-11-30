package defpackage;

import android.content.res.AssetManager;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oe implements h03 {
    public static final int c = 22;
    public final AssetManager a;
    public final oe$a b;

    public oe(AssetManager assetManager, oe$a oe_a) {
        this.a = assetManager;
        this.b = oe_a;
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
        return new h03$a(new j63(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    public boolean d(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
