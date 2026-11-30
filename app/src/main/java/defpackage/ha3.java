package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ha3 extends zn0 implements w63 {
    public static final ha3 p = new ha3(null, null);

    public ha3(String str, Locale locale) {
        super(str, locale);
    }

    public static ha3 c(String str, Locale locale) {
        return str == null ? p : new ha3(str, locale);
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        Number number = (Number) map.get("nano");
        Number number2 = (Number) map.get("epochSecond");
        if (number != null && number2 != null) {
            return Instant.ofEpochSecond(number2.longValue(), number.longValue());
        }
        if (number2 != null) {
            return Instant.ofEpochSecond(number2.longValue());
        }
        Number number3 = (Number) map.get("epochMilli");
        if (number3 != null) {
            return Instant.ofEpochMilli(number3.longValue());
        }
        he2.a("can not create instant.");
        return null;
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return Instant.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.R1();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.z0() && xf2_cB0.e() == null) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            return Instant.ofEpochMilli(jV1);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (this.b == null || this.j || this.e || xf2Var.D0()) {
            return xf2Var.R1();
        }
        String strE2 = xf2Var.E2();
        if (strE2.isEmpty()) {
            return null;
        }
        if (this.d || this.c) {
            long j2 = Long.parseLong(strE2);
            if (this.c) {
                j2 *= 1000;
            }
            return Instant.ofEpochMilli(j2);
        }
        DateTimeFormatter dateTimeFormatterB = b(xf2Var.g0());
        if (this.g) {
            return !this.f ? ZonedDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strE2, dateTimeFormatterB), xf2_cB0.q()).toInstant() : ZonedDateTime.of(LocalDateTime.parse(strE2, dateTimeFormatterB), xf2_cB0.q()).toInstant();
        }
        return ZonedDateTime.of(LocalDate.parse(strE2, dateTimeFormatterB), LocalTime.MIN, xf2_cB0.q()).toInstant();
    }
}
