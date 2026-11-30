package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eh3 extends zn0 implements be3 {
    public static final eh3 p = new eh3(null, null);

    public eh3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        LocalDateTime localDateTime = (LocalDateTime) obj;
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.q1(localDateTime.atZone(ig2_a.q()).toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.d || (this.b == null && ig2_a.u())) {
            ig2Var.q1(localDateTime.atZone(ig2_a.q()).toInstant().toEpochMilli());
            return;
        }
        int year = localDateTime.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.e || (this.b == null && ig2_a.t())) {
                ig2Var.W0(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond(), localDateTime.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, ig2_a.q().getRules().getOffset(localDateTime).getTotalSeconds(), true);
                return;
            }
            if (this.j) {
                ig2Var.V0(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond());
                return;
            }
            if (this.l) {
                ig2Var.U0(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond());
                return;
            } else if (this.n) {
                ig2Var.Y0(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
                return;
            } else if (this.m) {
                ig2Var.X0(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.v1(localDateTime);
        } else {
            ig2Var.S1(dateTimeFormatterA.format(localDateTime));
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.v1((LocalDateTime) obj);
    }
}
