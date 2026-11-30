package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bg3 extends zn0 implements be3 {
    public static final bg3 p = new bg3(null, null);

    public bg3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        long timeInMillis = ((Calendar) obj).getTimeInMillis();
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.q1(timeInMillis / 1000);
            return;
        }
        if (this.b == null && ig2_a.u()) {
            ig2Var.q1(timeInMillis);
            return;
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(timeInMillis), ig2_a.q());
        int totalSeconds = zonedDateTimeOfInstant.getOffset().getTotalSeconds();
        int year = zonedDateTimeOfInstant.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.b == null && ig2_a.t()) {
                ig2Var.W0(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, totalSeconds, true);
                return;
            }
            String strG = this.b;
            if (strG == null) {
                strG = ig2_a.g();
            }
            if (strG == null) {
                int monthValue = zonedDateTimeOfInstant.getMonthValue();
                int dayOfMonth = zonedDateTimeOfInstant.getDayOfMonth();
                int hour = zonedDateTimeOfInstant.getHour();
                int minute = zonedDateTimeOfInstant.getMinute();
                int second = zonedDateTimeOfInstant.getSecond();
                int nano = zonedDateTimeOfInstant.getNano();
                if (nano == 0) {
                    ig2Var.V0(year, monthValue, dayOfMonth, hour, minute, second);
                    return;
                } else {
                    ig2Var.W0(year, monthValue, dayOfMonth, hour, minute, second, nano / wt3.CUSTOM_ERROR_CODE_BASE, totalSeconds, false);
                    return;
                }
            }
        }
        DateTimeFormatter dateTimeFormatterA = this.b != null ? a() : ig2_a.h();
        if (dateTimeFormatterA == null) {
            ig2Var.d2(zonedDateTimeOfInstant);
        } else {
            ig2Var.S1(dateTimeFormatterA.format(zonedDateTimeOfInstant));
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
        } else {
            ig2Var.y1(((Calendar) obj).getTimeInMillis());
        }
    }
}
