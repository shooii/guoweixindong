package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vb3 extends zn0 implements w63 {
    public static final vb3 p = new vb3(null, null);

    public vb3(String str, Locale locale) {
        super(str, locale);
    }

    public static vb3 c(String str, Locale locale) {
        return str == null ? p : new vb3(str, locale);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return LocalDate.class;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.X1();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2$c xf2_cB0 = xf2Var.b0();
        if (xf2Var.Q1()) {
            return null;
        }
        if (this.b == null || this.j || this.e || xf2Var.C0()) {
            return xf2Var.X1();
        }
        String strE2 = xf2Var.E2();
        if (strE2.isEmpty() || "null".equals(strE2)) {
            return null;
        }
        if (this.d || this.c) {
            long j2 = Long.parseLong(strE2);
            if (this.c) {
                j2 *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), xf2_cB0.q()).toLocalDate();
        }
        DateTimeFormatter dateTimeFormatterB = b(xf2_cB0.i());
        if (this.g) {
            return !this.f ? LocalDate.of(1970, 1, 1) : LocalDateTime.parse(strE2, dateTimeFormatterB).toLocalDate();
        }
        return LocalDate.parse(strE2, dateTimeFormatterB);
    }
}
