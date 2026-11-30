package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fh3 extends zn0 implements be3 {
    public static final fh3 p = new fh3(null, null);

    public fh3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        LocalTime localTime = (LocalTime) obj;
        if (this.d || (this.b == null && ig2_a.u())) {
            ig2Var.q1(LocalDateTime.of(LocalDate.of(1970, 1, 1), localTime).atZone(ig2_a.q()).toInstant().toEpochMilli());
            return;
        }
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.m1((int) (LocalDateTime.of(LocalDate.of(1970, 1, 1), localTime).atZone(ig2_a.q()).toInstant().toEpochMilli() / 1000));
            return;
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA != null) {
            ig2Var.S1((this.f || ig2_a.r()) ? dateTimeFormatterA.format(LocalDateTime.of(LocalDate.of(1970, 1, 1), localTime)) : dateTimeFormatterA.format(localTime));
            return;
        }
        int hour = localTime.getHour();
        int minute = localTime.getMinute();
        int second = localTime.getSecond();
        if (localTime.getNano() == 0) {
            ig2Var.Z1(hour, minute, second);
        } else {
            ig2Var.x1(localTime);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.x1((LocalTime) obj);
    }
}
