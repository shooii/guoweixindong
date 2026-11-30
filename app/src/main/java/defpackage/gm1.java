package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoField;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class gm1 implements Comparable {
    public static final AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(gm1.class, be3.class, "w");
    public final String a;
    public final Type b;
    public final Class c;
    public final long d;
    public final int e;
    public final String f;
    public final DecimalFormat g;
    public final String h;
    public final Field i;
    public final Method j;
    public final long k;
    public final boolean l;
    public final long m;
    public final byte[] n;
    public final char[] o;
    public final byte[] p;
    public final boolean q;
    public final ig2$c r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public transient ig2$c v;
    public volatile be3 w;

    public gm1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        if ("string".equals(str2) && cls != String.class) {
            j |= ig2$b.WriteNonStringValueAsString.mask;
        }
        this.a = str;
        this.e = i;
        this.f = str2;
        this.h = str3;
        this.m = wq1.a(str);
        this.d = j;
        this.b = c55.p(type);
        this.c = cls;
        this.q = cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isFinal(cls.getModifiers()));
        this.i = field;
        this.j = method;
        this.l = cls.isPrimitive();
        this.p = wd2.b(str);
        this.g = (str2 == null || !(cls == Float.TYPE || cls == float[].class || cls == Float.class || cls == Float[].class || cls == Double.TYPE || cls == double[].class || cls == Double.class || cls == Double[].class || cls == BigDecimal.class || cls == BigDecimal[].class)) ? null : new DecimalFormat(str2);
        this.k = field != null ? md2.a.objectFieldOffset(field) : -1L;
        this.s = "symbol".equals(str2);
        this.t = "trim".equals(str2);
        this.u = (j & 1125899906842624L) != 0;
        this.r = new ig2$c(ig2$c.g, str);
        int length = str.length();
        int i2 = length + 3;
        int i3 = i2;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                i3 = cCharAt > 2047 ? i3 + 2 : i3 + 1;
            }
        }
        byte[] bArr = new byte[i3];
        bArr[0] = 34;
        int i5 = 1;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                bArr[i5] = (byte) cCharAt2;
                i5++;
            } else if (cCharAt2 > 2047) {
                bArr[i5] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                int i7 = i5 + 2;
                bArr[i5 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                i5 += 3;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                int i8 = i5 + 1;
                bArr[i5] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                i5 += 2;
                bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
            }
        }
        bArr[i5] = 34;
        bArr[i5 + 1] = 58;
        this.n = bArr;
        char[] cArr = new char[i2];
        cArr[0] = '\"';
        str.getChars(0, str.length(), cArr, 1);
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        this.o = cArr;
    }

    public static be3 e(Type type, Class cls, String str, Locale locale, Class cls2) {
        if (Map.class.isAssignableFrom(cls2)) {
            return cls.isAssignableFrom(cls2) ? hh3.c(type, cls2) : hh3.b(cls2);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? bg3.p : new bg3(str, locale);
        }
        if (ZonedDateTime.class.isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? uh3.q : new uh3(str, locale);
        }
        if (LocalDateTime.class.isAssignableFrom(cls2)) {
            be3 be3VarH = ce2.j().h(LocalDateTime.class);
            if (be3VarH == null || be3VarH == eh3.p) {
                return (str == null || str.isEmpty()) ? eh3.p : new eh3(str, locale);
            }
            return be3VarH;
        }
        if (LocalDate.class.isAssignableFrom(cls2)) {
            be3 be3VarH2 = ce2.j().h(LocalDate.class);
            return (be3VarH2 == null || be3VarH2 == dh3.p) ? dh3.c(str, locale) : be3VarH2;
        }
        if (LocalTime.class.isAssignableFrom(cls2)) {
            be3 be3VarH3 = ce2.j().h(LocalTime.class);
            if (be3VarH3 == null || be3VarH3 == fh3.p) {
                return (str == null || str.isEmpty()) ? fh3.p : new fh3(str, locale);
            }
            return be3VarH3;
        }
        if (Instant.class == cls2) {
            return (str == null || str.isEmpty()) ? ng3.p : new ng3(str, locale);
        }
        if (BigDecimal.class == cls2) {
            return (str == null || str.isEmpty()) ? wf3.d : new wf3(new DecimalFormat(str), null);
        }
        if (BigDecimal[].class == cls2) {
            return (str == null || str.isEmpty()) ? new fe3(BigDecimal.class, null) : new fe3(BigDecimal.class, new DecimalFormat(str));
        }
        if (Optional.class == cls2) {
            return lh3.b(str, locale);
        }
        String name = cls2.getName();
        if (name.equals("org.joda.time.LocalDate")) {
            return yg2.h(cls2, str);
        }
        if (name.equals("java.sql.Date")) {
            return new hg3(str, locale);
        }
        if (name.equals("java.sql.Time")) {
            return rg2.g(str);
        }
        if (name.equals("java.sql.Timestamp")) {
            return rg2.j(cls2, str);
        }
        if (name.equals("org.joda.time.LocalDateTime")) {
            return yg2.g(cls2, str);
        }
        return null;
    }

    public Object a(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return null;
        }
        Field field = this.i;
        if (field == null) {
            p71.a();
            return null;
        }
        try {
            long j = this.k;
            return (j == -1 || this.l) ? field.get(obj) : md2.a.getObject(obj, j);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return null;
        }
    }

    public be3 b() {
        return null;
    }

    public Class c() {
        return null;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        gm1 gm1Var = (gm1) obj;
        int i = this.e;
        int i2 = gm1Var.e;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int iCompareTo = this.a.compareTo(gm1Var.a);
        if (iCompareTo == 0) {
            Member member = this.i;
            if (member == null) {
                member = this.j;
            }
            Member member2 = gm1Var.i;
            if (member2 == null) {
                member2 = gm1Var.j;
            }
            if (member != null && member2 != null && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass())) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    return 1;
                }
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    return -1;
                }
            }
            if ((member instanceof Field) && (member2 instanceof Method)) {
                return -1;
            }
            boolean z = member instanceof Method;
            if (z && (member2 instanceof Field)) {
                return 1;
            }
            Class cls = gm1Var.c;
            Class<?> cls2 = this.c;
            if (cls2 != cls && cls2 != null && cls != null) {
                if (cls2.isAssignableFrom(cls)) {
                    return 1;
                }
                if (cls.isAssignableFrom(cls2)) {
                    return -1;
                }
            }
            Class cls3 = Boolean.TYPE;
            if (cls2 == cls3 && cls != cls3) {
                return 1;
            }
            if (cls2 == Boolean.class && cls == Boolean.class && z && (member2 instanceof Method)) {
                String name = member.getName();
                String name2 = member2.getName();
                if (name.startsWith("is") && name2.startsWith("get")) {
                    return 1;
                }
                if (name.startsWith("get") && name2.startsWith("is")) {
                    return -1;
                }
            }
            if (z && (member2 instanceof Method)) {
                String name3 = member.getName();
                String name4 = member2.getName();
                if (!name3.equals(name4)) {
                    String strY = xp.Y(name3, null);
                    String strY2 = xp.Y(name4, null);
                    if (this.a.equals(strY) && !gm1Var.a.equals(strY2)) {
                        return 1;
                    }
                    if (this.a.equals(strY2) && !gm1Var.a.equals(strY)) {
                        return -1;
                    }
                }
            }
        }
        return iCompareTo;
    }

    public be3 d(ig2 ig2Var, Class cls) {
        if (cls == Float[].class) {
            return this.g != null ? new fe3(Float.class, this.g) : fe3.h;
        }
        if (cls == Double[].class) {
            return this.g != null ? new fe3(Double.class, this.g) : fe3.i;
        }
        if (cls == BigDecimal[].class) {
            return this.g != null ? new fe3(BigDecimal.class, this.g) : fe3.j;
        }
        return ig2Var.V(cls);
    }

    public final ig2$c f(ig2$c ig2_c) {
        ig2$c ig2_c2 = this.v;
        if (ig2_c2 != null) {
            return ig2_c2.a == ig2_c ? ig2_c2 : new ig2$c(ig2_c, this.a);
        }
        ig2$c ig2_c3 = new ig2$c(ig2_c, this.a);
        this.v = ig2_c3;
        return ig2_c3;
    }

    public final ig2$c g() {
        return this.r;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return this.q;
    }

    public boolean k() {
        return false;
    }

    public abstract boolean l(ig2 ig2Var, Object obj);

    public void m(ig2 ig2Var, byte[] bArr) {
        if (bArr == null) {
            if (ig2Var.h0()) {
                u(ig2Var);
                ig2Var.K0();
                return;
            }
            return;
        }
        u(ig2Var);
        if ("base64".equals(this.f) || (this.f == null && (ig2Var.U(this.d) & ig2$b.WriteByteArrayAsBase64.mask) != 0)) {
            ig2Var.L0(bArr);
            return;
        }
        if ("hex".equals(this.f)) {
            ig2Var.j1(bArr);
            return;
        }
        if (!"gzip,base64".equals(this.f) && !"gzip".equals(this.f)) {
            ig2Var.N0(bArr);
            return;
        }
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                gZIPOutputStream = bArr.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, bArr.length) : new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                h52.a(gZIPOutputStream);
                ig2Var.L0(byteArray);
            } catch (IOException e) {
                throw new ae2("write gzipBytes error", e);
            }
        } catch (Throwable th) {
            h52.a(gZIPOutputStream);
            throw th;
        }
    }

    public void n(ig2 ig2Var, boolean z, long j) {
        long j2;
        if (ig2Var.d) {
            ig2Var.y1(j);
            return;
        }
        ig2$a ig2_a = ig2Var.a;
        if (i() || ig2_a.u()) {
            if (z) {
                u(ig2Var);
            }
            ig2Var.q1(j);
            return;
        }
        ZoneId zoneIdQ = ig2_a.q();
        if (ig2_a.g() != null) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdQ);
            if (h() || ig2_a.t()) {
                ig2Var.W0(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / wt3.CUSTOM_ERROR_CODE_BASE, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            String str = ig2_a.h().format(zonedDateTimeOfInstant);
            if (z) {
                u(ig2Var);
            }
            ig2Var.S1(str);
            return;
        }
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        long epochSecond = instantOfEpochMilli.getEpochSecond() + ((long) zoneIdQ.getRules().getOffset(instantOfEpochMilli).getTotalSeconds());
        long jFloorDiv = Math.floorDiv(epochSecond, 86400L);
        int iFloorMod = (int) Math.floorMod(epochSecond, 86400L);
        long j3 = 719468 + jFloorDiv;
        if (j3 < 0) {
            long j4 = ((jFloorDiv + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((((j5 * 365) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((((365 * j5) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        int iCheckValidIntValue = ChronoField.YEAR.checkValidIntValue(j5 + j2 + ((long) (i2 / 10)));
        long j7 = iFloorMod;
        ChronoField.SECOND_OF_DAY.checkValidValue(j7);
        int i5 = (int) (j7 / 3600);
        long j8 = j7 - ((long) (i5 * 3600));
        int i6 = (int) (j8 / 60);
        int i7 = (int) (j8 - ((long) (i6 * 60)));
        if (z) {
            u(ig2Var);
        }
        ig2Var.V0(iCheckValidIntValue, i3, i4, i5, i6, i7);
    }

    public void t(ig2 ig2Var, double d) {
        u(ig2Var);
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.b1(d, decimalFormat);
        } else {
            ig2Var.a1(d);
        }
    }

    public String toString() {
        return this.a;
    }

    public final void u(ig2 ig2Var) {
        if (ig2Var.d) {
            ig2Var.E1(this.p, this.m);
            return;
        }
        if (!ig2Var.e && (ig2Var.a.i() & ig2$b.UnquoteFieldName.mask) == 0) {
            if (ig2Var.b) {
                ig2Var.D1(this.n);
                return;
            } else if (ig2Var.c) {
                ig2Var.F1(this.o);
                return;
            }
        }
        ig2Var.B1(this.a);
        ig2Var.S0();
    }

    public void v(ig2 ig2Var, float f) {
        u(ig2Var);
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.g1(f, decimalFormat);
        } else {
            ig2Var.f1(f);
        }
    }

    public void w(ig2 ig2Var, String str) {
        u(ig2Var);
        if (str == null && (this.d & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) != 0) {
            ig2Var.S1("");
            return;
        }
        if (this.t && str != null) {
            str = str.trim();
        }
        if (this.s && ig2Var.d) {
            ig2Var.Y1(str);
        } else if (this.u) {
            ig2Var.L1(str);
        } else {
            ig2Var.S1(str);
        }
    }

    public abstract void x(ig2 ig2Var, Object obj);
}
