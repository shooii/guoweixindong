package defpackage;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.LongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$b extends s93 {
    public final LongFunction q;
    public final Function r;

    public rg2$b(Class cls, String str, Locale locale) {
        super(str, locale);
        try {
            this.q = ri2.e(cls.getConstructor(Long.TYPE));
            try {
                this.r = ri2.d(cls.getMethod("valueOf", LocalDate.class));
            } catch (NoSuchMethodException | SecurityException e) {
                wk0.a("illegal state", e);
                throw null;
            }
        } catch (Throwable th) {
            wk0.a("illegal state", th);
            throw null;
        }
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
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
        if (this.c && xf2Var.F0()) {
            return this.q.apply(Long.parseLong(xf2Var.E2()) * 1000);
        }
        if (this.b != null && !this.e && !this.d) {
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            DateTimeFormatter dateTimeFormatterA = a();
            return this.q.apply((!this.g ? LocalDateTime.of(LocalDate.parse(strE2, dateTimeFormatterA), LocalTime.MIN).atZone(xf2Var.b0().q()).toInstant() : LocalDateTime.parse(strE2, dateTimeFormatterA).atZone(xf2Var.b0().q()).toInstant()).toEpochMilli());
        }
        LocalDateTime localDateTimeC2 = xf2Var.c2();
        if (localDateTimeC2 != null) {
            return this.r.apply(localDateTimeC2.toLocalDate());
        }
        if (xf2Var.wasNull()) {
            return null;
        }
        long jT2 = xf2Var.t2();
        if (jT2 == 0 && xf2Var.wasNull()) {
            return null;
        }
        return this.q.apply(jT2);
    }
}
