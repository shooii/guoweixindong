package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$d extends zn0 implements be3 {
    public static final rg2$d p = new rg2$d(null);

    public rg2$d(String str) {
        super(str);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String strG;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        if (this.c || ig2_a.v()) {
            ig2Var.q1(((Date) obj).getTime() / 1000);
            return;
        }
        if (this.d || ig2_a.u()) {
            ig2Var.q1(((Date) obj).getTime());
            return;
        }
        if (this.e || ig2_a.t()) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), ig2_a.q());
            ig2Var.W0(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), 0, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
            return;
        }
        String str = this.b;
        DateTimeFormatter dateTimeFormatterA = (str == null || str.contains("dd")) ? null : a();
        if (dateTimeFormatterA == null && (strG = ig2_a.g()) != null && !strG.contains("dd")) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.S1(obj.toString());
        } else {
            ig2Var.S1(dateTimeFormatterA.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), ig2_a.q())));
        }
    }
}
