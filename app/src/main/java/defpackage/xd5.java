package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xd5 {
    public static final String b = f85.A0(0);
    public final String a;

    public xd5(String str) {
        this.a = str;
    }

    public static xd5 a(Bundle bundle) {
        return new xd5((String) fw3.n(bundle.getString(b)));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(b, this.a);
        return bundle;
    }
}
