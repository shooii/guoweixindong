package defpackage;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2 {
    public static final eu2 i = new eu2$c().a();
    public static final String j = f85.A0(0);
    public static final String k = f85.A0(1);
    public static final String l = f85.A0(2);
    public static final String m = f85.A0(3);
    public static final String n = f85.A0(4);
    public static final String o = f85.A0(5);
    public final String a;
    public final eu2$h b;
    public final eu2$h c;
    public final eu2$g d;
    public final hu2 e;
    public final eu2$d f;
    public final eu2$e g;
    public final eu2$i h;

    public eu2(String str, eu2$e eu2_e, eu2$h eu2_h, eu2$g eu2_g, hu2 hu2Var, eu2$i eu2_i) {
        this.a = str;
        this.b = eu2_h;
        this.c = eu2_h;
        this.d = eu2_g;
        this.e = hu2Var;
        this.f = eu2_e;
        this.g = eu2_e;
        this.h = eu2_i;
    }

    public static eu2 a(Uri uri) {
        return new eu2$c().c(uri).a();
    }

    public static eu2 b(String str) {
        return new eu2$c().d(str).a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2)) {
            return false;
        }
        eu2 eu2Var = (eu2) obj;
        return Objects.equals(this.a, eu2Var.a) && this.f.equals(eu2Var.f) && Objects.equals(this.b, eu2Var.b) && Objects.equals(this.d, eu2Var.d) && Objects.equals(this.e, eu2Var.e) && Objects.equals(this.h, eu2Var.h);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        eu2$h eu2_h = this.b;
        return ((((((((iHashCode + (eu2_h != null ? eu2_h.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31) + this.e.hashCode()) * 31) + this.h.hashCode();
    }

    public /* synthetic */ eu2(String str, eu2$e eu2_e, eu2$h eu2_h, eu2$g eu2_g, hu2 hu2Var, eu2$i eu2_i, eu2$a eu2_a) {
        this(str, eu2_e, eu2_h, eu2_g, hu2Var, eu2_i);
    }
}
