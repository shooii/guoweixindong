package defpackage;

import java.lang.reflect.Type;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xf2$c {
    public String a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public DateTimeFormatter n;
    public Locale q;
    public TimeZone r;
    public xf2$a u;
    public ld1 v;
    public final hd3 w;
    public int l = 2048;
    public int m = 524288;
    public long p = ce2.d;
    public Supplier s = ce2.j;
    public Supplier t = ce2.k;
    public ZoneId o = ce2.f;

    public xf2$c(hd3 hd3Var) {
        this.w = hd3Var;
        String str = ce2.e;
        if (str != null) {
            u(str);
        }
    }

    public void a(op1 op1Var) {
        if (op1Var instanceof xf2$a) {
            this.u = (xf2$a) op1Var;
        }
        if (op1Var instanceof ld1) {
            this.v = (ld1) op1Var;
        }
    }

    public void b(xf2$d xf2_d, boolean z) {
        long j = this.p;
        if (z) {
            this.p = xf2_d.mask | j;
        } else {
            this.p = (~xf2_d.mask) & j;
        }
    }

    public void c(xf2$d... xf2_dArr) {
        for (xf2$d xf2_d : xf2_dArr) {
            this.p |= xf2_d.mask;
        }
    }

    public xf2$a d() {
        return this.u;
    }

    public String e() {
        return this.a;
    }

    public DateTimeFormatter f() {
        String str;
        DateTimeFormatter dateTimeFormatterOfPattern = this.n;
        if (dateTimeFormatterOfPattern == null && (str = this.a) != null && !this.f && !this.h && !this.g) {
            Locale locale = this.q;
            dateTimeFormatterOfPattern = locale == null ? DateTimeFormatter.ofPattern(str) : DateTimeFormatter.ofPattern(str, locale);
            this.n = dateTimeFormatterOfPattern;
        }
        return dateTimeFormatterOfPattern;
    }

    public ld1 g() {
        return this.v;
    }

    public long h() {
        return this.p;
    }

    public Locale i() {
        return this.q;
    }

    public w63 j(Type type) {
        return this.w.q(type, (this.p & xf2$d.FieldBased.mask) != 0);
    }

    public w63 k(long j) {
        return this.w.n(j);
    }

    public w63 l(String str, Class cls) {
        Class clsApply;
        xf2$a xf2_a = this.u;
        if (xf2_a == null || (clsApply = xf2_a.apply(str, cls, this.p)) == null) {
            return this.w.o(str, cls, this.p);
        }
        return this.w.q(clsApply, (this.p & xf2$d.FieldBased.mask) != 0);
    }

    public w63 m(String str, Class cls, long j) {
        Class clsApply;
        xf2$a xf2_a = this.u;
        if (xf2_a == null || (clsApply = xf2_a.apply(str, cls, j)) == null) {
            return this.w.o(str, cls, j | this.p);
        }
        return this.w.q(clsApply, (xf2$d.FieldBased.mask & j) != 0);
    }

    public Supplier n() {
        return this.s;
    }

    public hd3 o() {
        return this.w;
    }

    public TimeZone p() {
        return this.r;
    }

    public ZoneId q() {
        ZoneId zoneId = this.o;
        if (zoneId != null) {
            return zoneId;
        }
        ZoneId zoneId2 = bo0.a;
        this.o = zoneId2;
        return zoneId2;
    }

    public boolean r(xf2$d xf2_d) {
        return (xf2_d.mask & this.p) != 0;
    }

    public boolean s() {
        return this.g;
    }

    public void t(Supplier supplier) {
        this.t = supplier;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x007d. Please report as an issue. */
    public void u(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (str != null && str.isEmpty()) {
            str = null;
        }
        boolean z7 = false;
        if (str != null) {
            z3 = true;
            switch (str) {
                case "yyyy-MM-dd HH:mm":
                    this.d = true;
                    z = false;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    z5 = z4;
                    break;
                case "millis":
                    z2 = false;
                    z4 = false;
                    z5 = false;
                    z = true;
                    z3 = z5;
                    break;
                case "yyyyMMddHHmmssSSSZ":
                    z6 = true;
                    this.b = true;
                    z5 = z6;
                    z2 = true;
                    z4 = true;
                    z = false;
                    z3 = z;
                    break;
                case "unixtime":
                    z = false;
                    z2 = false;
                    z4 = false;
                    z5 = false;
                    z7 = true;
                    z3 = z5;
                    break;
                case "yyyy-MM-dd":
                    this.e = true;
                    z = false;
                    z4 = false;
                    z5 = false;
                    z2 = true;
                    z3 = z5;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                case "yyyy-MM-ddTHH:mm:ss":
                    z6 = false;
                    this.b = true;
                    z5 = z6;
                    z2 = true;
                    z4 = true;
                    z = false;
                    z3 = z;
                    break;
                case "yyyy-MM-dd'T'HH:mm:ss":
                    this.c = true;
                    z = false;
                    z5 = false;
                    z2 = true;
                    z4 = true;
                    z3 = z5;
                    break;
                case "iso8601":
                    z = false;
                    z2 = false;
                    z4 = false;
                    z5 = z4;
                    break;
                default:
                    boolean z8 = str.indexOf(100) != -1;
                    if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                        z3 = false;
                    }
                    z5 = false;
                    z2 = z8;
                    z4 = z3;
                    z = false;
                    z3 = z;
                    break;
            }
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = z4;
        }
        if (!Objects.equals(this.a, str)) {
            this.n = null;
        }
        this.a = str;
        this.g = z7;
        this.f = z;
        this.h = z3;
        this.i = z2;
        this.j = z4;
        this.k = z5;
    }

    public void v(Locale locale) {
        this.q = locale;
    }

    public void w(Supplier supplier) {
        this.s = supplier;
    }

    public void x(TimeZone timeZone) {
        this.r = timeZone;
    }
}
