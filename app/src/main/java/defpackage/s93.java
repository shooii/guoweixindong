package defpackage;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s93 extends zn0 implements w63 {
    public static final s93 p = new s93(null, null);

    public s93(String str, Locale locale) {
        super(str, locale);
    }

    public static s93 c(String str, Locale locale) {
        return str == null ? p : new s93(str, locale);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019a  */
    /* JADX WARN: Code duplicated, block: B:101:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(xf2 xf2Var) {
        long jV1;
        xf2 xf2Var2;
        long jT2;
        LocalDateTime localDateTimeH;
        ZonedDateTime zonedDateTimeJ2;
        long j;
        int i;
        if (this.h) {
            String strE2 = xf2Var.E2();
            try {
                return new SimpleDateFormat(this.b).parse(strE2);
            } catch (ParseException e) {
                od2.a(xf2Var.s0("parse error : " + strE2), e);
                return null;
            }
        }
        if (xf2Var.a1()) {
            return null;
        }
        if ((this.c || this.d) && xf2Var.F0()) {
            jV1 = xf2Var.V1();
            if (this.c) {
                jV1 *= 1000;
            }
        } else if (this.b != null) {
            if (this.j) {
                long jT3 = xf2Var.J0() ? xf2Var.t2() : xf2Var.s2();
                if (jT3 != 0 || !xf2Var.wasNull()) {
                    return new Date(jT3);
                }
                zonedDateTimeJ2 = xf2Var.J2();
            } else {
                DateTimeFormatter dateTimeFormatterB = b(xf2Var.g0());
                if (dateTimeFormatterB != null) {
                    String strE3 = xf2Var.E2();
                    if (strE3.isEmpty() || "null".equals(strE3)) {
                        return null;
                    }
                    if (this.g) {
                        if (strE3.length() == 19 && (this.k || xf2Var.v0(xf2$d.SupportSmartMatch))) {
                            localDateTimeH = bo0.H(strE3, 0, this.k ? 16 : 19);
                        } else {
                            localDateTimeH = LocalDateTime.parse(strE3, dateTimeFormatterB);
                        }
                    } else if (!this.f) {
                        TemporalAccessor temporalAccessor = dateTimeFormatterB.parse(strE3);
                        localDateTimeH = LocalDateTime.of(LocalDate.of(temporalAccessor.get(ChronoField.YEAR), temporalAccessor.get(ChronoField.MONTH_OF_YEAR), 1), LocalTime.MIN);
                    } else if (strE3.length() == 19 && xf2Var.v0(xf2$d.SupportSmartMatch)) {
                        localDateTimeH = bo0.H(strE3, 0, strE3.length());
                    } else {
                        if (this.b.indexOf(45) != -1 && strE3.indexOf(45) == -1 && c55.t(strE3)) {
                            return new Date(Long.parseLong(strE3));
                        }
                        localDateTimeH = LocalDateTime.of(LocalDate.parse(strE3, dateTimeFormatterB), LocalTime.MIN);
                    }
                    zonedDateTimeJ2 = localDateTimeH.atZone(xf2Var.b0().q());
                } else {
                    zonedDateTimeJ2 = xf2Var.J2();
                }
            }
            if (zonedDateTimeJ2 == 0) {
                return null;
            }
            long epochSecond = zonedDateTimeJ2.toEpochSecond();
            int nano = zonedDateTimeJ2.toLocalTime().getNano();
            if (epochSecond >= 0 || nano <= 0) {
                j = epochSecond * 1000;
                i = nano / wt3.CUSTOM_ERROR_CODE_BASE;
            } else {
                j = (epochSecond + 1) * 1000;
                i = (nano / wt3.CUSTOM_ERROR_CODE_BASE) - 1000;
            }
            jV1 = j + ((long) i);
        } else {
            if (xf2Var.L0()) {
                xf2Var2 = xf2Var;
                if (xf2Var2.W0('\"', 'v', 'a', 'l', '\"')) {
                    xf2Var2.T0(':');
                    jT2 = xf2Var2.V1();
                    xf2Var2.b1();
                    xf2Var2.M2(false);
                }
                if (jT2 != 0 && xf2Var2.wasNull()) {
                    return null;
                }
                if (this.c) {
                    jV1 = jT2 * 1000;
                } else {
                    jV1 = jT2;
                }
            } else {
                xf2Var2 = xf2Var;
            }
            jT2 = xf2Var2.t2();
            if (jT2 != 0) {
            }
            if (this.c) {
                jV1 = jT2 * 1000;
            } else {
                jV1 = jT2;
            }
        }
        return new Date(jV1);
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return Date.class;
    }

    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.z0()) {
            if (xf2Var.Q1()) {
                return null;
            }
            return d(xf2Var);
        }
        long jV1 = xf2Var.V1();
        if (this.c) {
            jV1 *= 1000;
        }
        return new Date(jV1);
    }

    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.z0()) {
            if (xf2Var.Q1()) {
                return null;
            }
            return d(xf2Var);
        }
        long jV1 = xf2Var.V1();
        if (this.c) {
            jV1 *= 1000;
        }
        return new Date(jV1);
    }
}
