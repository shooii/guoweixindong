package defpackage;

import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jh3 extends zn0 implements be3 {
    public static final jh3 p = new jh3(null, null);

    public jh3(String str, Locale locale) {
        super(str, locale);
    }

    public static jh3 c(String str, Locale locale) {
        return str == null ? p : new jh3(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.q1(offsetDateTime.toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.d || (this.b == null && ig2_a.u())) {
            ig2Var.q1(offsetDateTime.toInstant().toEpochMilli());
            return;
        }
        int year = offsetDateTime.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.e || ig2_a.t()) {
                ig2Var.W0(year, offsetDateTime.getMonthValue(), offsetDateTime.getDayOfMonth(), offsetDateTime.getHour(), offsetDateTime.getMinute(), offsetDateTime.getSecond(), offsetDateTime.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, offsetDateTime.getOffset().getTotalSeconds(), true);
                return;
            } else if (this.j) {
                ig2Var.V0(year, offsetDateTime.getMonthValue(), offsetDateTime.getDayOfMonth(), offsetDateTime.getHour(), offsetDateTime.getMinute(), offsetDateTime.getSecond());
                return;
            } else if (this.l) {
                ig2Var.U0(year, offsetDateTime.getMonthValue(), offsetDateTime.getDayOfMonth(), offsetDateTime.getHour(), offsetDateTime.getMinute(), offsetDateTime.getSecond());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.I1(offsetDateTime);
        } else {
            ig2Var.S1(dateTimeFormatterA.format(offsetDateTime));
        }
    }
}
