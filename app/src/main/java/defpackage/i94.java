package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i94 implements zi2 {
    public static final String c = f85.A0(0);
    public static final String d = f85.A0(1);
    public final String a;
    public final int b;

    public i94(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static i94 a(Bundle bundle) {
        return new i94((String) fw3.n(bundle.getString(c)), bundle.getInt(d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(c, this.a);
        bundle.putInt(d, this.b);
        return bundle;
    }
}
