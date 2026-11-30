package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$h implements w63 {
    public final Class b;
    public final Constructor c;
    public final Constructor d;
    public final Class e;
    public final Class f;
    public final Object g;

    public yg2$h(Class cls) {
        this.b = cls;
        try {
            ClassLoader classLoader = cls.getClassLoader();
            Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.Chronology");
            this.f = clsLoadClass;
            Class cls2 = Integer.TYPE;
            this.c = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2);
            this.d = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2, clsLoadClass);
            Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
            this.e = clsLoadClass2;
            this.g = clsLoadClass2.getMethod("getInstance", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            od2.a("create LocalDateWriter error", e);
            throw null;
        }
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        byte bO0 = xf2Var.o0();
        if (bO0 == -87) {
            LocalDate localDateX1 = xf2Var.X1();
            try {
                return this.c.newInstance(Integer.valueOf(localDateX1.getYear()), Integer.valueOf(localDateX1.getMonthValue()), Integer.valueOf(localDateX1.getDayOfMonth()), 0, 0, 0, 0);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                od2.a(xf2Var.s0("read org.joda.time.LocalDate error"), e);
                return null;
            }
        }
        if (bO0 == -88) {
            LocalDateTime localDateTimeC2 = xf2Var.c2();
            try {
                return this.c.newInstance(Integer.valueOf(localDateTimeC2.getYear()), Integer.valueOf(localDateTimeC2.getMonthValue()), Integer.valueOf(localDateTimeC2.getDayOfMonth()), Integer.valueOf(localDateTimeC2.getHour()), Integer.valueOf(localDateTimeC2.getMinute()), Integer.valueOf(localDateTimeC2.getSecond()), Integer.valueOf(localDateTimeC2.getNano() / wt3.CUSTOM_ERROR_CODE_BASE));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
                od2.a(xf2Var.s0("read org.joda.time.LocalDate error"), e2);
                return null;
            }
        }
        if (!xf2Var.D0()) {
            he2.a(xf2Var.s0("not support " + wd2.a(bO0)));
            return null;
        }
        xf2Var.c1();
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        Integer numValueOf3 = null;
        Integer numValueOf4 = null;
        Integer numValueOf5 = null;
        Integer numValueOf6 = null;
        Integer numValueOf7 = null;
        Object objQ1 = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == yg2.a) {
                numValueOf = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.b) {
                numValueOf2 = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.c) {
                numValueOf3 = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.d) {
                numValueOf4 = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.e) {
                numValueOf5 = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.f) {
                numValueOf6 = Integer.valueOf(xf2Var.T1());
            } else if (jK1 == yg2.g) {
                numValueOf7 = Integer.valueOf(xf2Var.T1());
            } else {
                if (jK1 != yg2.h) {
                    he2.a(xf2Var.s0("not support fieldName " + xf2Var.c0()));
                    return null;
                }
                objQ1 = xf2Var.q1(this.f);
            }
        }
        try {
            return this.d.newInstance(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, objQ1);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            od2.a(xf2Var.s0("read org.joda.time.LocalDate error"), e3);
            return null;
        }
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.F0() && !xf2Var.z0()) {
            he2.a(xf2Var.s0("not support"));
            return null;
        }
        LocalDateTime localDateTimeC2 = xf2Var.c2();
        if (localDateTimeC2 == null) {
            return null;
        }
        try {
            return this.c.newInstance(Integer.valueOf(localDateTimeC2.getYear()), Integer.valueOf(localDateTimeC2.getMonthValue()), Integer.valueOf(localDateTimeC2.getDayOfMonth()), Integer.valueOf(localDateTimeC2.getHour()), Integer.valueOf(localDateTimeC2.getMinute()), Integer.valueOf(localDateTimeC2.getSecond()), Integer.valueOf(localDateTimeC2.getNano() / wt3.CUSTOM_ERROR_CODE_BASE));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            od2.a(xf2Var.s0("read org.joda.time.LocalDate error"), e);
            return null;
        }
    }
}
