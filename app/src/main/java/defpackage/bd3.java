package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bd3 extends zn0 implements w63 {
    public static final bd3 q = new bd3(null, null);
    public Function p;

    public bd3(Function function) {
        super(null, null);
        this.p = function;
    }

    public static bd3 c(String str, Locale locale) {
        return str == null ? q : new bd3(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return ZonedDateTime.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.J2();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        ZonedDateTime zonedDateTimeJ2;
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            zonedDateTimeJ2 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(jV1), xf2_cB0.q());
        } else if (xf2Var.Q1()) {
            zonedDateTimeJ2 = null;
        } else if (this.b == null || this.j || this.e) {
            zonedDateTimeJ2 = xf2Var.J2();
        } else {
            String strE2 = xf2Var.E2();
            if (this.d || this.c) {
                long j2 = Long.parseLong(strE2);
                if (this.c) {
                    j2 *= 1000;
                }
                zonedDateTimeJ2 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j2), xf2_cB0.q());
            } else {
                DateTimeFormatter dateTimeFormatterB = b(xf2Var.g0());
                if (this.g) {
                    zonedDateTimeJ2 = !this.f ? ZonedDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strE2, dateTimeFormatterB), xf2_cB0.q()) : ZonedDateTime.of(LocalDateTime.parse(strE2, dateTimeFormatterB), xf2_cB0.q());
                } else {
                    zonedDateTimeJ2 = ZonedDateTime.of(LocalDate.parse(strE2, dateTimeFormatterB), LocalTime.MIN, xf2_cB0.q());
                }
            }
        }
        Function function = this.p;
        return (function == null || zonedDateTimeJ2 == null) ? zonedDateTimeJ2 : function.apply(zonedDateTimeJ2);
    }

    public bd3(String str, Locale locale) {
        super(str, locale);
    }
}
