package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bo4 implements h03 {
    public final h03 a;

    public bo4(h03 h03Var) {
        this.a = h03Var;
    }

    public static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    public static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((String) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((String) obj, i, i2, jn3Var);
    }

    public h03$a c(String str, int i, int i2, jn3 jn3Var) {
        Uri uriE = e(str);
        if (uriE == null || !this.a.a(uriE)) {
            return null;
        }
        return this.a.b(uriE, i, i2, jn3Var);
    }

    public boolean d(String str) {
        return true;
    }
}
