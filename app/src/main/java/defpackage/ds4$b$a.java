package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ds4$b$a {
    public Context a;
    public String b;
    public ds4$a c;
    public boolean d;

    public ds4$b$a(Context context) {
        this.a = context;
    }

    public ds4$b a() {
        if (this.c == null) {
            xm5.a("Must set a callback to create the configuration.");
            return null;
        }
        if (this.a == null) {
            xm5.a("Must set a non-null context to create the configuration.");
            return null;
        }
        if (!this.d || !TextUtils.isEmpty(this.b)) {
            return new ds4$b(this.a, this.b, this.c, this.d);
        }
        xm5.a("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    public ds4$b$a b(ds4$a ds4_a) {
        this.c = ds4_a;
        return this;
    }

    public ds4$b$a c(String str) {
        this.b = str;
        return this;
    }
}
