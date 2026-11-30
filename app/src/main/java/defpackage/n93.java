package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n93 extends zn0 implements w63 {
    public static final n93 p = new n93(null, null);

    public n93(String str, Locale locale) {
        super(str, locale);
    }

    public static n93 c(String str, Locale locale) {
        return str == null ? p : new n93(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return Calendar.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jV1);
            return calendar;
        }
        if (xf2Var.Q1()) {
            return null;
        }
        long jT2 = xf2Var.t2();
        if (this.c) {
            jT2 *= 1000;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(jT2);
        return calendar2;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        DateTimeFormatter dateTimeFormatterA;
        if (!xf2Var.F0()) {
            if (xf2Var.Q1()) {
                return null;
            }
            long jV1 = xf2Var.V1();
            if (this.c || xf2Var.b0().s()) {
                jV1 *= 1000;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jV1);
            return calendar;
        }
        if (this.b != null && (dateTimeFormatterA = a()) != null) {
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            long epochMilli = ZonedDateTime.of(LocalDateTime.parse(strE2, dateTimeFormatterA), xf2Var.b0().q()).toInstant().toEpochMilli();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(epochMilli);
            return calendar2;
        }
        long jT2 = xf2Var.t2();
        if (jT2 == 0 && xf2Var.wasNull()) {
            return null;
        }
        if (this.c) {
            jT2 *= 1000;
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(jT2);
        return calendar3;
    }
}
