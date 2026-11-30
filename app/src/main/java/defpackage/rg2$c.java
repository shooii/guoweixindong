package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.LongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$c extends s93 {
    public final LongFunction q;
    public final Function r;

    public rg2$c(Class cls, String str, Locale locale) {
        super(str, locale);
        try {
            this.q = ri2.e(cls.getConstructor(Long.TYPE));
            this.r = ri2.d(cls.getMethod("valueOf", String.class));
        } catch (NoSuchMethodException e) {
            wk0.a("illegal state", e);
            throw null;
        }
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeJ2;
        LocalDateTime localDateTimeOf;
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            return this.q.apply(jV1);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (this.e || this.d) {
            return this.q.apply(xf2Var.t2());
        }
        if (this.c) {
            return this.q.apply(xf2Var.U1().longValue() * 1000);
        }
        if (this.b == null) {
            String strE2 = xf2Var.E2();
            if ("0000-00-00".equals(strE2) || "0000-00-00 00:00:00".equals(strE2)) {
                return this.q.apply(0L);
            }
            if (strE2.isEmpty() || "null".equals(strE2)) {
                return null;
            }
            return this.r.apply(strE2);
        }
        DateTimeFormatter dateTimeFormatterB = b(xf2Var.g0());
        if (dateTimeFormatterB != null) {
            String strE3 = xf2Var.E2();
            if (strE3.isEmpty()) {
                return null;
            }
            if (this.g) {
                localDateTimeOf = !this.f ? LocalDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strE3, dateTimeFormatterB)) : LocalDateTime.parse(strE3, dateTimeFormatterB);
            } else {
                localDateTimeOf = LocalDateTime.of(LocalDate.parse(strE3, dateTimeFormatterB), LocalTime.MIN);
            }
            chronoZonedDateTimeJ2 = localDateTimeOf.atZone(xf2Var.b0().q());
        } else {
            chronoZonedDateTimeJ2 = xf2Var.J2();
        }
        return this.q.apply(chronoZonedDateTimeJ2.toInstant().toEpochMilli());
    }
}
