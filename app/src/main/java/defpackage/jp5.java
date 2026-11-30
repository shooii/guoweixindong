package defpackage;

import android.net.wifi.WifiInfo;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jp5 {
    public WifiInfo a;
    public String b;
    public String c;
    public int d = -1;

    public jp5(WifiInfo wifiInfo) {
        this.a = wifiInfo;
    }

    public final String a() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String strA = gp5.a(this.a);
        this.c = strA;
        return strA;
    }

    public final String b() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        String strB = gp5.b(this.a);
        this.b = strB;
        return strB;
    }

    public final int c() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iC = gp5.c(this.a);
        this.d = iC;
        return iC;
    }

    public final boolean d() {
        return (this.a == null || TextUtils.isEmpty(b()) || !gq5.s(a())) ? false : true;
    }
}
