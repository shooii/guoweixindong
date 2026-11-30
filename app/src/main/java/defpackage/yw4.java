package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yw4 implements pa$d {
    public static final yw4 c = a().a();
    public final String b;

    public /* synthetic */ yw4(String str, qr5 qr5Var) {
        this.b = str;
    }

    public static yw4$a a() {
        return new yw4$a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yw4) {
            return bi3.a(this.b, ((yw4) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return bi3.b(this.b);
    }
}
