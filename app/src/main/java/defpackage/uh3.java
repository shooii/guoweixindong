package defpackage;

import java.lang.reflect.Type;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uh3 extends zn0 implements be3 {
    public static final uh3 q = new uh3(null, null);
    public final Function p;

    public uh3(String str, Locale locale, Function function) {
        super(str, locale);
        this.p = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Function function = this.p;
        ZonedDateTime zonedDateTime = function != null ? (ZonedDateTime) function.apply(obj) : (ZonedDateTime) obj;
        ig2$a ig2_a = ig2Var.a;
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.q1(zonedDateTime.toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.d || (this.b == null && ig2_a.u())) {
            ig2Var.q1(zonedDateTime.toInstant().toEpochMilli());
            return;
        }
        int year = zonedDateTime.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.e || ig2_a.t()) {
                ig2Var.W0(year, zonedDateTime.getMonthValue(), zonedDateTime.getDayOfMonth(), zonedDateTime.getHour(), zonedDateTime.getMinute(), zonedDateTime.getSecond(), zonedDateTime.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, zonedDateTime.getOffset().getTotalSeconds(), true);
                return;
            } else if (this.j) {
                ig2Var.V0(year, zonedDateTime.getMonthValue(), zonedDateTime.getDayOfMonth(), zonedDateTime.getHour(), zonedDateTime.getMinute(), zonedDateTime.getSecond());
                return;
            } else if (this.l) {
                ig2Var.U0(year, zonedDateTime.getMonthValue(), zonedDateTime.getDayOfMonth(), zonedDateTime.getHour(), zonedDateTime.getMinute(), zonedDateTime.getSecond());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.d2(zonedDateTime);
        } else {
            ig2Var.S1(dateTimeFormatterA.format(zonedDateTime));
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.d2((ZonedDateTime) obj);
    }

    public uh3(String str, Locale locale) {
        this(str, locale, null);
    }
}
