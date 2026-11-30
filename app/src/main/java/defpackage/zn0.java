package defpackage;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zn0 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Locale i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public DateTimeFormatter o;

    public zn0(String str, Locale locale) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        str = str != null ? str.replaceAll("aa", "a") : str;
        this.b = str;
        this.i = locale;
        this.l = "yyyyMMddHHmmss".equals(str);
        this.j = "yyyy-MM-dd HH:mm:ss".equals(str);
        this.k = "yyyy-MM-dd HH:mm".equals(str);
        this.m = "yyyy-MM-dd".equals(str);
        this.n = "yyyyMMdd".equals(str);
        boolean z5 = false;
        if (str != null) {
            z2 = true;
            switch (str) {
                case "millis":
                    z = false;
                    z3 = false;
                    break;
                case "unixtime":
                    z = false;
                    z3 = false;
                    z4 = false;
                    z5 = true;
                    z2 = z4;
                    break;
                case "iso8601":
                    z3 = false;
                    z4 = false;
                    z = true;
                    z2 = z4;
                    break;
                default:
                    boolean z6 = str.indexOf(100) != -1;
                    if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                        z2 = false;
                    }
                    z3 = z6;
                    z4 = z2;
                    z = false;
                    z2 = false;
                    break;
            }
            this.c = z5;
            this.d = z2;
            this.e = z;
            this.f = z3;
            this.g = z4;
            this.h = "yyyyMMddHHmmssSSSZ".equals(str);
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = z3;
        this.c = z5;
        this.d = z2;
        this.e = z;
        this.f = z3;
        this.g = z4;
        this.h = "yyyyMMddHHmmssSSSZ".equals(str);
    }

    public DateTimeFormatter a() {
        String str;
        DateTimeFormatter dateTimeFormatter = this.o;
        if (dateTimeFormatter != null || (str = this.b) == null || this.d || this.e || this.c) {
            return dateTimeFormatter;
        }
        Locale locale = this.i;
        if (locale == null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str);
            this.o = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(str, locale);
        this.o = dateTimeFormatterOfPattern2;
        return dateTimeFormatterOfPattern2;
    }

    public DateTimeFormatter b(Locale locale) {
        Locale locale2;
        if (this.b == null || this.d || this.e || this.c) {
            return null;
        }
        if (this.o != null && ((this.i == null && (locale == null || locale == Locale.getDefault())) || ((locale2 = this.i) != null && locale2.equals(locale)))) {
            return this.o;
        }
        if (locale != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(this.b, locale);
            this.o = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        Locale locale3 = this.i;
        String str = this.b;
        if (locale3 == null) {
            DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(str);
            this.o = dateTimeFormatterOfPattern2;
            return dateTimeFormatterOfPattern2;
        }
        DateTimeFormatter dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(str, locale3);
        this.o = dateTimeFormatterOfPattern3;
        return dateTimeFormatterOfPattern3;
    }

    public zn0(String str) {
        this(str, null);
    }
}
