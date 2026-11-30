package defpackage;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ng3 extends zn0 implements be3 {
    public static final ng3 p = new ng3(null, null);

    public ng3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        long j2;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        String strG = this.b;
        if (strG == null) {
            strG = ig2_a.g();
        }
        Instant instant = (Instant) obj;
        if (strG == null) {
            ig2Var.k1(instant);
            return;
        }
        boolean z = this.j || (ig2_a.y() && this.b == null);
        if (!this.l && !z && !this.n && !this.m) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(instant, ig2_a.q());
            if (this.c || (this.b == null && ig2_a.v())) {
                ig2Var.q1(zonedDateTimeOfInstant.toInstant().toEpochMilli() / 1000);
                return;
            }
            if (this.d || (this.b == null && ig2_a.u())) {
                ig2Var.q1(zonedDateTimeOfInstant.toInstant().toEpochMilli());
                return;
            }
            int year = zonedDateTimeOfInstant.getYear();
            if (year >= 0 && year <= 9999 && (this.e || (this.b == null && ig2_a.t()))) {
                ig2Var.W0(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            DateTimeFormatter dateTimeFormatterA = a();
            if (dateTimeFormatterA == null) {
                dateTimeFormatterA = ig2_a.h();
            }
            if (dateTimeFormatterA == null) {
                ig2Var.d2(zonedDateTimeOfInstant);
                return;
            } else {
                ig2Var.S1(dateTimeFormatterA.format(zonedDateTimeOfInstant));
                return;
            }
        }
        ZoneId zoneIdQ = ig2_a.q();
        long epochSecond = instant.getEpochSecond();
        long j3 = epochSecond + ((long) ((zoneIdQ == bo0.b || zoneIdQ.getRules() == bo0.c) ? bo0.j(epochSecond) : zoneIdQ.getRules().getOffset(instant).getTotalSeconds()));
        long jFloorDiv = Math.floorDiv(j3, 86400L);
        int iFloorMod = (int) Math.floorMod(j3, 86400L);
        long j4 = 719468 + jFloorDiv;
        if (j4 < 0) {
            long j5 = ((jFloorDiv + 719469) / 146097) - 1;
            j2 = j5 * 400;
            j4 += (-j5) * 146097;
        } else {
            j2 = 0;
        }
        long j6 = ((j4 * 400) + 591) / 146097;
        long j7 = j4 - ((((j6 * 365) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
        if (j7 < 0) {
            j6--;
            j7 = j4 - ((((365 * j6) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
        }
        int i = (int) j7;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j8 = j6 + j2 + ((long) (i2 / 10));
        if (j8 < -999999999 || j8 > 999999999) {
            ao0.a("Invalid year ", j8);
            return;
        }
        int i5 = (int) j8;
        long j9 = iFloorMod;
        if (j9 < 0 || j9 > 86399) {
            ao0.a("Invalid secondOfDay ", j9);
            return;
        }
        int i6 = (int) (j9 / 3600);
        long j10 = j9 - ((long) (i6 * 3600));
        int i7 = (int) (j10 / 60);
        int i8 = (int) (j10 - ((long) (i7 * 60)));
        if (z) {
            ig2Var.V0(i5, i3, i4, i6, i7, i8);
            return;
        }
        if (this.l) {
            ig2Var.U0(i5, i3, i4, i6, i7, i8);
        } else if (this.m) {
            ig2Var.X0(i5, i3, i4);
        } else {
            ig2Var.Y0(i5, i3, i4);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.k1((Instant) obj);
    }
}
