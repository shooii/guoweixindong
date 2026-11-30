package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$f extends zn0 implements be3 {
    public final ToIntFunction p;
    public final Function q;

    public rg2$f(Class cls, String str) {
        super(str);
        try {
            this.p = ri2.h(cls.getMethod("getNanos", null));
            this.q = ri2.d(cls.getMethod("toLocalDateTime", null));
        } catch (NoSuchMethodException e) {
            od2.a("illegal state", e);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.time.LocalDateTime] */
    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        Date date = (Date) obj;
        if (this.c || ig2_a.v()) {
            ig2Var.q1(date.getTime() / 1000);
            return;
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(date.toInstant(), ig2_a.q());
        int totalSeconds = zonedDateTimeOfInstant.getOffset().getTotalSeconds();
        if ((this.e || ig2_a.t()) && zonedDateTimeOfInstant.getNano() % wt3.CUSTOM_ERROR_CODE_BASE == 0) {
            ig2Var.W0(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, totalSeconds, true);
            return;
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA != null) {
            ig2Var.S1(dateTimeFormatterA.format(zonedDateTimeOfInstant));
            return;
        }
        if (this.d || ig2_a.u()) {
            ig2Var.q1(date.getTime());
            return;
        }
        int iApplyAsInt = this.p.applyAsInt(date);
        if (iApplyAsInt == 0) {
            ig2Var.q1(date.getTime());
            return;
        }
        int year = zonedDateTimeOfInstant.getYear();
        int monthValue = zonedDateTimeOfInstant.getMonthValue();
        int dayOfMonth = zonedDateTimeOfInstant.getDayOfMonth();
        int hour = zonedDateTimeOfInstant.getHour();
        int minute = zonedDateTimeOfInstant.getMinute();
        int second = zonedDateTimeOfInstant.getSecond();
        if (iApplyAsInt % wt3.CUSTOM_ERROR_CODE_BASE == 0) {
            ig2Var.W0(year, monthValue, dayOfMonth, hour, minute, second, iApplyAsInt / wt3.CUSTOM_ERROR_CODE_BASE, totalSeconds, false);
        } else {
            ig2Var.v1(zonedDateTimeOfInstant.toLocalDateTime());
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Date date = (Date) obj;
        if (this.p.applyAsInt(obj) == 0) {
            ig2Var.y1(date.getTime());
        } else {
            ig2Var.v1((LocalDateTime) this.q.apply(obj));
        }
    }
}
