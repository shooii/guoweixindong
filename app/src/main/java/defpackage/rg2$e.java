package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.ObjIntConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$e extends s93 {
    public final LongFunction q;
    public final ObjIntConsumer r;
    public final Function s;

    public rg2$e(Class cls, String str, Locale locale) {
        super(str, locale);
        Function functionD = null;
        try {
            this.q = ri2.e(cls.getConstructor(Long.TYPE));
            try {
                this.r = ri2.f(cls.getMethod("setNanos", Integer.TYPE));
                try {
                    functionD = ri2.d(cls.getMethod("valueOf", LocalDateTime.class));
                } catch (Throwable unused) {
                }
                this.s = functionD;
            } catch (NoSuchMethodException e) {
                wk0.a("illegal state", e);
                throw null;
            }
        } catch (Throwable th) {
            wk0.a("illegal state", th);
            throw null;
        }
    }

    public Object e(long j, int i) {
        Object objApply = this.q.apply(j);
        if (i != 0) {
            this.r.accept(objApply, i);
        }
        return objApply;
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.z0()) {
            if (xf2Var.Q1()) {
                return null;
            }
            return readObject(xf2Var, type, obj, j);
        }
        long jV1 = xf2Var.V1();
        if (this.c) {
            jV1 *= 1000;
        }
        return e(jV1, 0);
    }

    @Override // defpackage.s93, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            return e(jV1, 0);
        }
        if (xf2Var.a1()) {
            return null;
        }
        if (this.b != null && !this.e && !this.d) {
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            DateTimeFormatter dateTimeFormatterA = a();
            Instant instant = !this.g ? LocalDateTime.of(LocalDate.parse(strE2, dateTimeFormatterA), LocalTime.MIN).atZone(xf2Var.b0().q()).toInstant() : LocalDateTime.parse(strE2, dateTimeFormatterA).atZone(xf2Var.b0().q()).toInstant();
            return e(instant.toEpochMilli(), instant.getNano());
        }
        if (this.s != null) {
            LocalDateTime localDateTimeC2 = xf2Var.c2();
            if (localDateTimeC2 != null) {
                return this.s.apply(localDateTimeC2);
            }
            if (xf2Var.wasNull()) {
                return null;
            }
        }
        long jT2 = xf2Var.t2();
        if (jT2 == 0 && xf2Var.wasNull()) {
            return null;
        }
        return this.q.apply(jT2);
    }
}
