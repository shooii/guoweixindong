package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xm1 extends gm1 {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public be3 F;
    public DateTimeFormatter y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    public xm1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        super(str, i, j, str2, str3, type, cls, field, method);
        boolean z6 = false;
        if (str2 != null) {
            z2 = true;
            switch (str2) {
                case "millis":
                    z = false;
                    z3 = false;
                    z5 = false;
                    z4 = false;
                    z6 = true;
                    z2 = z4;
                    break;
                case "unixtime":
                    z3 = false;
                    z5 = false;
                    z4 = false;
                    z = true;
                    z2 = z4;
                    break;
                case "yyyyMMdd":
                    z = false;
                    z5 = false;
                    z4 = false;
                    z3 = true;
                    z2 = z4;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    z = false;
                    z3 = false;
                    z5 = false;
                    z4 = true;
                    z2 = false;
                    break;
                case "yyyyMMddHHmmss":
                    z = false;
                    z3 = false;
                    z4 = false;
                    z5 = true;
                    z2 = z4;
                    break;
                case "iso8601":
                    z = false;
                    z3 = false;
                    z5 = z3;
                    z4 = z5;
                    break;
                default:
                    z = false;
                    z2 = false;
                    z3 = false;
                    z5 = z3;
                    z4 = z5;
                    break;
            }
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z5 = z3;
            z4 = z5;
        }
        this.z = z6;
        this.A = z2;
        this.E = z;
        this.B = z3;
        this.C = z5;
        this.D = z4;
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        if (cls != this.c) {
            return ig2Var.V(cls);
        }
        yh3 yh3Var = ig2Var.a.a;
        be3 be3Var = this.F;
        if (be3Var != null) {
            return be3Var;
        }
        if ((yh3Var.g & 16) != 0) {
            be3 be3VarJ = yh3Var.j(cls, cls, false);
            this.F = be3VarJ;
            return be3VarJ;
        }
        if (this.f == null) {
            hg3 hg3Var = hg3.p;
            this.F = hg3Var;
            return hg3Var;
        }
        hg3 hg3Var2 = new hg3(this.f, null);
        this.F = hg3Var2;
        return hg3Var2;
    }

    @Override // defpackage.gm1
    public boolean h() {
        return this.A;
    }

    @Override // defpackage.gm1
    public boolean i() {
        return this.z;
    }

    public DateTimeFormatter y() {
        String str;
        DateTimeFormatter dateTimeFormatter = this.y;
        if (dateTimeFormatter != null || (str = this.f) == null || this.z || this.A || this.E) {
            return dateTimeFormatter;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str);
        this.y = dateTimeFormatterOfPattern;
        return dateTimeFormatterOfPattern;
    }

    public void z(ig2 ig2Var, long j) {
        long j2;
        long j3;
        int year;
        int year2;
        if (ig2Var.d) {
            u(ig2Var);
            ig2Var.y1(j);
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        if (this.E || (this.f == null && ig2_a.v())) {
            u(ig2Var);
            ig2Var.q1(j / 1000);
            return;
        }
        if (this.z || (this.f == null && ig2_a.u())) {
            u(ig2Var);
            ig2Var.q1(j);
            return;
        }
        ZoneId zoneIdQ = ig2_a.q();
        String strG = this.f;
        if (strG == null) {
            strG = ig2_a.g();
        }
        boolean z = this.D || (ig2_a.y() && this.f == null);
        if (strG == null || this.C || z) {
            long jFloorDiv = Math.floorDiv(j, 1000L);
            long j4 = jFloorDiv + ((long) ((zoneIdQ == bo0.b || zoneIdQ.getRules() == bo0.c) ? bo0.j(jFloorDiv) : zoneIdQ.getRules().getOffset(Instant.ofEpochMilli(j)).getTotalSeconds()));
            long jFloorDiv2 = Math.floorDiv(j4, 86400L);
            int iFloorMod = (int) Math.floorMod(j4, 86400L);
            long j5 = jFloorDiv2 + 719468;
            if (j5 < 0) {
                j2 = 0;
                long j6 = ((jFloorDiv2 + 719469) / 146097) - 1;
                j3 = j6 * 400;
                j5 += (-j6) * 146097;
            } else {
                j2 = 0;
                j3 = 0;
            }
            long j7 = ((j5 * 400) + 591) / 146097;
            long j8 = j5 - ((((j7 * 365) + (j7 / 4)) - (j7 / 100)) + (j7 / 400));
            if (j8 < j2) {
                j7--;
                j8 = j5 - ((((365 * j7) + (j7 / 4)) - (j7 / 100)) + (j7 / 400));
            }
            long j9 = j7 + j3;
            int i = (int) j8;
            int i2 = ((i * 5) + 2) / 153;
            int i3 = ((i2 + 2) % 12) + 1;
            int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
            long j10 = j9 + ((long) (i2 / 10));
            if (j10 < -999999999 || j10 > 999999999) {
                ao0.a("Invalid year ", j10);
                return;
            }
            int i5 = (int) j10;
            long j11 = iFloorMod;
            if (j11 < j2 || j11 > 86399) {
                ao0.a("Invalid secondOfDay ", j11);
                return;
            }
            int i6 = (int) (j11 / 3600);
            long j12 = j11 - ((long) (i6 * 3600));
            int i7 = (int) (j12 / 60);
            int i8 = (int) (j12 - ((long) (i7 * 60)));
            if (i5 >= 0 && i5 <= 9999) {
                if (this.C) {
                    u(ig2Var);
                    ig2Var.U0(i5, i3, i4, i6, i7, i8);
                    return;
                }
                if (z) {
                    u(ig2Var);
                    ig2Var.V0(i5, i3, i4, i6, i7, i8);
                    return;
                }
                int iFloorMod2 = (int) Math.floorMod(j, 1000L);
                if (iFloorMod2 == 0) {
                    u(ig2Var);
                    ig2Var.V0(i5, i3, i4, i6, i7, i8);
                    return;
                } else {
                    int totalSeconds = ig2_a.q().getRules().getOffset(Instant.ofEpochMilli(j)).getTotalSeconds();
                    u(ig2Var);
                    ig2Var.W0(i5, i3, i4, i6, i7, i8, iFloorMod2, totalSeconds, false);
                    return;
                }
            }
        }
        u(ig2Var);
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdQ);
        if ((this.A || (ig2_a.t() && this.f == null)) && (year = zonedDateTimeOfInstant.getYear()) >= 0 && year <= 9999) {
            ig2Var.W0(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
            return;
        }
        ZonedDateTime zonedDateTime = zonedDateTimeOfInstant;
        if (this.B && (year2 = zonedDateTime.getYear()) >= 0 && year2 <= 9999) {
            ig2Var.Y0(year2, zonedDateTime.getMonthValue(), zonedDateTime.getDayOfMonth());
            return;
        }
        DateTimeFormatter dateTimeFormatterY = y();
        if (dateTimeFormatterY == null) {
            dateTimeFormatterY = ig2_a.h();
        }
        ig2Var.S1(dateTimeFormatterY.format(zonedDateTime));
    }
}
