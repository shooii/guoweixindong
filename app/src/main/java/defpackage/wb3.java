package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wb3 extends zn0 implements w63 {
    public static final wb3 p = new wb3(null, null);

    public wb3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return LocalDateTime.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.c2();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.z0()) {
            DateTimeFormatter dateTimeFormatterA = a();
            if (dateTimeFormatterA != null) {
                return LocalDateTime.parse(xf2Var.E2(), dateTimeFormatterA);
            }
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(jV1), xf2_cB0.q());
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (this.b == null || this.j || this.e) {
            return xf2Var.c2();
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
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), xf2_cB0.q());
        }
        DateTimeFormatter dateTimeFormatterB = b(xf2_cB0.i());
        if (this.g) {
            return !this.f ? LocalDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strE2, dateTimeFormatterB)) : LocalDateTime.parse(strE2, dateTimeFormatterB);
        }
        return LocalDateTime.of(LocalDate.parse(strE2, dateTimeFormatterB), LocalTime.MIN);
    }
}
