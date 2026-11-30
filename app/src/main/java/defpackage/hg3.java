package defpackage;

import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hg3 extends zn0 implements be3 {
    public static final hg3 p = new hg3(null, null);
    public static final char[] q = {'n', 'e', 'w', ' ', 'D', 'a', 't', 'e', '('};
    public static final byte[] r;
    public static final char[] s;
    public static final byte[] t;

    static {
        Charset charset = StandardCharsets.UTF_8;
        r = "new Date(".getBytes(charset);
        s = new char[]{'{', '\"', '@', 't', 'y', 'p', 'e', '\"', ':', '\"', 'j', 'a', 'v', 'a', '.', 's', 'q', 'l', '.', 'D', 'a', 't', 'e', '\"', ',', '\"', 'v', 'a', 'l', '\"', ':'};
        t = "{\"@type\":\"java.sql.Date\",\"val\":".getBytes(charset);
    }

    public hg3(String str, Locale locale) {
        super(str, locale);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        int iJ;
        String strG;
        ig2$a ig2_a;
        long j2;
        long j3;
        byte[] bArr;
        char[] cArr;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        ig2$a ig2_a2 = ig2Var.a;
        Date date = (Date) obj;
        long time = date.getTime();
        if (ig2Var.m0(obj, type)) {
            char c = '}';
            if (ig2Var.c) {
                if ("java.sql.Date".equals(date.getClass().getName())) {
                    cArr = s;
                } else {
                    cArr = q;
                    c = ')';
                }
                ig2Var.O1(cArr, 0, cArr.length);
            } else {
                if ("java.sql.Date".equals(date.getClass().getName())) {
                    bArr = t;
                } else {
                    bArr = r;
                    c = ')';
                }
                ig2Var.M1(bArr);
            }
            ig2Var.q1(time);
            ig2Var.K1(c);
            return;
        }
        if (this.d || (this.b == null && ig2_a2.u())) {
            ig2Var.q1(time);
            return;
        }
        if (this.c || (this.b == null && ig2_a2.v())) {
            ig2Var.q1(time / 1000);
            return;
        }
        ZoneId zoneIdQ = ig2_a2.q();
        ZoneId zoneId = bo0.b;
        if (zoneIdQ == zoneId || zoneIdQ.getRules() == bo0.c) {
            iJ = bo0.j(Math.floorDiv(time, 1000L));
        } else {
            iJ = (zoneIdQ == ZoneOffset.UTC || "UTC".equals(zoneIdQ.getId())) ? 0 : ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdQ).getOffset().getTotalSeconds();
        }
        boolean z = this.e || ig2_a2.t();
        if (z) {
            strG = null;
        } else {
            strG = this.b;
            if (strG == null) {
                strG = ig2_a2.g();
            }
        }
        if (strG == null) {
            long jFloorDiv = Math.floorDiv(time, 1000L);
            long j4 = jFloorDiv + ((long) ((zoneIdQ == zoneId || zoneIdQ.getRules() == bo0.c) ? bo0.j(jFloorDiv) : zoneIdQ.getRules().getOffset(Instant.ofEpochMilli(time)).getTotalSeconds()));
            long jFloorDiv2 = Math.floorDiv(j4, 86400L);
            int iFloorMod = (int) Math.floorMod(j4, 86400L);
            long j5 = 719468 + jFloorDiv2;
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
            ig2_a = ig2_a2;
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
            int i6 = iJ;
            int i7 = (int) (j11 / 3600);
            long j12 = j11 - ((long) (i7 * 3600));
            int i8 = (int) (j12 / 60);
            int i9 = (int) (j12 - ((long) (i8 * 60)));
            if (i5 >= 0 && i5 <= 9999) {
                int iFloorMod2 = (int) Math.floorMod(time, 1000L);
                if (iFloorMod2 != 0 || z) {
                    ig2Var.W0(i5, i3, i4, i7, i8, i9, iFloorMod2, i6, z);
                    return;
                }
                if (i7 == 0 && i8 == 0 && i9 == 0 && "java.sql.Date".equals(date.getClass().getName())) {
                    ig2Var.X0(i5, i3, i4);
                    return;
                } else {
                    ig2Var.V0(i5, i3, i4, i7, i8, i9);
                    return;
                }
            }
        } else {
            ig2_a = ig2_a2;
        }
        ig2Var.S1((this.b != null ? a() : ig2_a.h()).format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdQ)));
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
        } else {
            ig2Var.y1(((Date) obj).getTime());
        }
    }
}
