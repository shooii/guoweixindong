package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pc3 extends zn0 implements w63 {
    public static final pc3 p = new pc3(null, null);

    public pc3(String str, Locale locale) {
        super(str, locale);
    }

    public static pc3 c(String str, Locale locale) {
        return str == null ? p : new pc3(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return OffsetDateTime.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            Instant instantOfEpochMilli = Instant.ofEpochMilli(jV1);
            ZoneId zoneIdQ = xf2_cB0.q();
            return OffsetDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli, zoneIdQ), zoneIdQ.getRules().getOffset(instantOfEpochMilli));
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (this.b == null || this.j || this.e) {
            return xf2Var.B2();
        }
        String strE2 = xf2Var.E2();
        ZoneId zoneIdQ2 = xf2_cB0.q();
        if (this.d || this.c) {
            long j2 = Long.parseLong(strE2);
            if (this.c) {
                j2 *= 1000;
            }
            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(j2);
            return OffsetDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli2, zoneIdQ2), zoneIdQ2.getRules().getOffset(instantOfEpochMilli2));
        }
        DateTimeFormatter dateTimeFormatterB = b(xf2Var.g0());
        if (!this.g) {
            LocalDateTime localDateTimeOf = LocalDateTime.of(LocalDate.parse(strE2, dateTimeFormatterB), LocalTime.MIN);
            return OffsetDateTime.of(localDateTimeOf, zoneIdQ2.getRules().getOffset(localDateTimeOf));
        }
        if (!this.f) {
            return ZonedDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strE2, dateTimeFormatterB), zoneIdQ2);
        }
        LocalDateTime localDateTime = LocalDateTime.parse(strE2, dateTimeFormatterB);
        return OffsetDateTime.of(localDateTime, zoneIdQ2.getRules().getOffset(localDateTime));
    }
}
