package defpackage;

import java.lang.reflect.Type;
import java.time.OffsetTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kh3 extends zn0 implements be3 {
    public static final kh3 p = new kh3(null, null);

    public kh3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        OffsetTime offsetTime = (OffsetTime) obj;
        DateTimeFormatter dateTimeFormatterA = a();
        if (dateTimeFormatterA == null) {
            dateTimeFormatterA = ig2_a.h();
        }
        if (dateTimeFormatterA == null) {
            ig2Var.Z1(offsetTime.get(ChronoField.HOUR_OF_DAY), offsetTime.get(ChronoField.MINUTE_OF_HOUR), offsetTime.get(ChronoField.SECOND_OF_MINUTE));
        } else {
            ig2Var.S1(dateTimeFormatterA.format(offsetTime));
        }
    }
}
