package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class mp5$a {
    public yo5 a = null;
    public String b = null;

    public final yo5 a() {
        return this.a;
    }

    public final void b(yo5 yo5Var) {
        this.a = yo5Var;
    }

    public final void c(String str) {
        this.b = TextUtils.isEmpty(str) ? null : str.replace("##", "#");
    }

    public final String d() {
        return this.b;
    }
}
