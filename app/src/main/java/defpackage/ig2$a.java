package defpackage;

import java.lang.reflect.Type;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ig2$a {
    public static final ZoneId w = ZoneId.systemDefault();
    public final yh3 a;
    public DateTimeFormatter b;
    public String c;
    public Locale d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public ZoneId l;
    public int m = 2048;
    public boolean n;
    public ez3 o;
    public cz3 p;
    public s33 q;
    public m85 r;
    public bq s;
    public y3 t;
    public oi2 u;
    public qk0 v;

    public ig2$a(yh3 yh3Var, ig2$b... ig2_bArr) {
        if (yh3Var == null) {
            xm5.a("objectWriterProvider must not null");
            throw null;
        }
        this.k = ce2.g;
        this.a = yh3Var;
        this.l = ce2.i;
        for (ig2$b ig2_b : ig2_bArr) {
            this.k |= ig2_b.mask;
        }
        String str = ce2.h;
        if (str != null) {
            C(str);
        }
    }

    public void A(bq bqVar) {
        this.s = bqVar;
        if (bqVar != null) {
            this.n = true;
        }
    }

    public void B(qk0 qk0Var) {
        this.v = qk0Var;
        if (qk0Var != null) {
            this.n = true;
        }
    }

    public void C(String str) {
        boolean z;
        boolean z2;
        boolean zContains;
        boolean z3;
        if (str == null || !str.equals(this.c)) {
            this.b = null;
        }
        if (str != null && !str.isEmpty()) {
            boolean z4 = true;
            boolean z5 = false;
            switch (str) {
                case "millis":
                    z = false;
                    z2 = false;
                    zContains = z2;
                    z3 = zContains;
                    break;
                case "unixtime":
                    z = true;
                    z4 = false;
                    z2 = false;
                    zContains = z2;
                    z3 = zContains;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    z2 = true;
                    zContains = true;
                    z3 = true;
                    z = false;
                    z4 = false;
                    break;
                case "yyyy-MM-ddTHH:mm:ss":
                    str = "yyyy-MM-dd'T'HH:mm:ss";
                    z2 = true;
                    zContains = true;
                    z = false;
                    z4 = false;
                    z3 = false;
                    break;
                case "iso8601":
                    z = false;
                    z2 = false;
                    zContains = false;
                    z3 = false;
                    z5 = true;
                    z4 = false;
                    break;
                default:
                    boolean zContains2 = str.contains("d");
                    zContains = str.contains("H");
                    z2 = zContains2;
                    z = false;
                    z4 = false;
                    z3 = false;
                    break;
            }
            this.e = z4;
            this.f = z5;
            this.g = z;
            this.i = z2;
            this.j = zContains;
            this.h = z3;
        }
        this.c = str;
    }

    public void D(oi2 oi2Var) {
        this.u = oi2Var;
        if (oi2Var != null) {
            this.n = true;
        }
    }

    public void E(s33 s33Var) {
        this.q = s33Var;
        if (s33Var != null) {
            this.n = true;
        }
    }

    public void F(cz3 cz3Var) {
        this.p = cz3Var;
        if (cz3Var != null) {
            this.n = true;
        }
    }

    public void G(ez3 ez3Var) {
        this.o = ez3Var;
        if (ez3Var != null) {
            this.n = true;
        }
    }

    public void H(m85 m85Var) {
        this.r = m85Var;
        if (m85Var != null) {
            this.n = true;
        }
    }

    public void I(ZoneId zoneId) {
        this.l = zoneId;
    }

    public void a(ig2$b ig2_b, boolean z) {
        long j = this.k;
        if (z) {
            this.k = ig2_b.mask | j;
        } else {
            this.k = (~ig2_b.mask) & j;
        }
    }

    public void b(ig2$b... ig2_bArr) {
        for (ig2$b ig2_b : ig2_bArr) {
            this.k |= ig2_b.mask;
        }
    }

    public y3 c() {
        return this.t;
    }

    public bq d() {
        return this.s;
    }

    public nk0 e() {
        return null;
    }

    public qk0 f() {
        return this.v;
    }

    public String g() {
        return this.c;
    }

    public DateTimeFormatter h() {
        String str;
        DateTimeFormatter dateTimeFormatterOfPattern = this.b;
        if (dateTimeFormatterOfPattern == null && (str = this.c) != null && !this.e && !this.f && !this.g) {
            Locale locale = this.d;
            dateTimeFormatterOfPattern = locale == null ? DateTimeFormatter.ofPattern(str) : DateTimeFormatter.ofPattern(str, locale);
            this.b = dateTimeFormatterOfPattern;
        }
        return dateTimeFormatterOfPattern;
    }

    public long i() {
        return this.k;
    }

    public oi2 j() {
        return this.u;
    }

    public s33 k() {
        return this.q;
    }

    public be3 l(Class cls) {
        return this.a.j(cls, cls, (this.k & ig2$b.FieldBased.mask) != 0);
    }

    public be3 m(Type type, Class cls) {
        return this.a.j(type, cls, (this.k & ig2$b.FieldBased.mask) != 0);
    }

    public cz3 n() {
        return this.p;
    }

    public ez3 o() {
        return this.o;
    }

    public m85 p() {
        return this.r;
    }

    public ZoneId q() {
        ZoneId zoneId = this.l;
        if (zoneId != null) {
            return zoneId;
        }
        ZoneId zoneId2 = w;
        this.l = zoneId2;
        return zoneId2;
    }

    public boolean r() {
        return this.i;
    }

    public boolean s() {
        return this.j;
    }

    public boolean t() {
        return this.f;
    }

    public boolean u() {
        return this.e;
    }

    public boolean v() {
        return this.g;
    }

    public boolean w(long j) {
        return (this.k & j) != 0;
    }

    public boolean x(ig2$b ig2_b) {
        return (ig2_b.mask & this.k) != 0;
    }

    public boolean y() {
        return this.h;
    }

    public void z(y3 y3Var) {
        this.t = y3Var;
        if (y3Var != null) {
            this.n = true;
        }
    }

    public ig2$a(yh3 yh3Var) {
        if (yh3Var != null) {
            this.k = ce2.g;
            this.a = yh3Var;
            this.l = ce2.i;
            String str = ce2.h;
            if (str != null) {
                C(str);
                return;
            }
            return;
        }
        xm5.a("objectWriterProvider must not null");
        throw null;
    }
}
