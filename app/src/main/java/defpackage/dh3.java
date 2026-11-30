package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dh3 extends zn0 implements be3 {
    public static final dh3 p = new dh3(null, null);

    public dh3(String str, Locale locale) {
        super(str, locale);
    }

    public static dh3 c(String str, Locale locale) {
        return str == null ? p : new dh3(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        LocalDate localDate = (LocalDate) obj;
        if (this.c || (this.b == null && ig2_a.v())) {
            ig2Var.q1(LocalDateTime.of(localDate, LocalTime.MIN).atZone(ig2_a.q()).toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.d || (this.b == null && ig2_a.u())) {
            ig2Var.q1(LocalDateTime.of(localDate, LocalTime.MIN).atZone(ig2_a.q()).toInstant().toEpochMilli());
            return;
        }
        if (this.n) {
            ig2Var.Y0(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
            return;
        }
        if (this.m) {
            ig2Var.X0(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
            return;
        }
        if (this.j) {
            ig2Var.V0(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), 0, 0, 0);
            return;
        }
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.X0(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        } else {
            ig2Var.S1((this.g || ig2_a.s()) ? dateTimeFormatterA.format(LocalDateTime.of(localDate, LocalTime.MIN)) : dateTimeFormatterA.format(localDate));
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.u1((LocalDate) obj);
    }
}
