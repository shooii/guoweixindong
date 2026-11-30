package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a75 implements h03 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final h03 a;

    public a75(h03 h03Var) {
        this.a = h03Var;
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
        return this.a.b(new dy1(uri.toString()), i, i2, jn3Var);
    }

    public boolean d(Uri uri) {
        return b.contains(uri.getScheme());
    }
}
