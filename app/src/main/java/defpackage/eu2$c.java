package defpackage;

import android.net.Uri;
import com.google.common.collect.p;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2$c {
    public String a;
    public Uri b;
    public String c;
    public String g;
    public Object i;
    public hu2 k;
    public eu2$d$a d = new eu2$d$a();
    public eu2$f$a e = new eu2$f$a(null);
    public List f = Collections.EMPTY_LIST;
    public p h = p.of();
    public eu2$g$a l = new eu2$g$a();
    public eu2$i m = eu2$i.d;
    public long j = -9223372036854775807L;

    public eu2 a() {
        eu2$h eu2_h;
        fw3.s(eu2$f$a.e(this.e) == null || eu2$f$a.f(this.e) != null);
        Uri uri = this.b;
        if (uri != null) {
            eu2_h = new eu2$h(uri, this.c, eu2$f$a.f(this.e) != null ? this.e.i() : null, null, this.f, this.g, this.h, this.i, this.j, null);
        } else {
            eu2_h = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        eu2$e eu2_eH = this.d.h();
        eu2$g eu2_gF = this.l.f();
        hu2 hu2Var = this.k;
        if (hu2Var == null) {
            hu2Var = hu2.J;
        }
        return new eu2(str2, eu2_eH, eu2_h, eu2_gF, hu2Var, this.m, null);
    }

    public eu2$c b(String str) {
        this.a = (String) fw3.n(str);
        return this;
    }

    public eu2$c c(Uri uri) {
        this.b = uri;
        return this;
    }

    public eu2$c d(String str) {
        return c(str == null ? null : Uri.parse(str));
    }
}
