package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xb3 extends zn0 implements w63 {
    public static final xb3 p = new xb3(null, null);

    public xb3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return LocalTime.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.l2();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.Q1()) {
            return null;
        }
        if (xf2Var.z0()) {
            long jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(jV1), xf2_cB0.q()).toLocalTime();
        }
        if (this.b == null || xf2Var.C0()) {
            return xf2Var.l2();
        }
        if (this.j || this.e) {
            return xf2Var.c2().toLocalTime();
        }
        String strE2 = xf2Var.E2();
        if (strE2.isEmpty()) {
            return null;
        }
        if (!this.d && !this.c) {
            DateTimeFormatter dateTimeFormatterB = b(xf2_cB0.i());
            return this.f ? LocalDateTime.parse(strE2, dateTimeFormatterB).toLocalTime() : LocalTime.parse(strE2, dateTimeFormatterB);
        }
        long j2 = Long.parseLong(strE2);
        if (this.c) {
            j2 *= 1000;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), xf2_cB0.q()).toLocalTime();
    }
}
