package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$i extends zn0 implements be3 {
    public final Class p;
    public final Method q;
    public final Method r;
    public final Method s;
    public final ToIntFunction t;
    public final ToIntFunction u;
    public final ToIntFunction v;
    public final ToIntFunction w;
    public final Function x;
    public final Class y;
    public final Object z;

    public yg2$i(Class cls, String str) {
        super(str);
        this.p = cls;
        try {
            Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
            this.y = clsLoadClass;
            this.z = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
            this.q = cls.getMethod("getYear", null);
            this.r = cls.getMethod("getMonthOfYear", null);
            this.s = cls.getMethod("getDayOfMonth", null);
            this.t = ri2.h(cls.getMethod("getHourOfDay", null));
            this.u = ri2.h(cls.getMethod("getMinuteOfHour", null));
            this.v = ri2.h(cls.getMethod("getSecondOfMinute", null));
            this.w = ri2.h(cls.getMethod("getMillisOfSecond", null));
            this.x = ri2.d(cls.getMethod("getChronology", null));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            od2.a("create LocalDateWriter error", e);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        try {
            int iIntValue = ((Integer) this.q.invoke(obj, null)).intValue();
            int iIntValue2 = ((Integer) this.r.invoke(obj, null)).intValue();
            int iIntValue3 = ((Integer) this.s.invoke(obj, null)).intValue();
            int iApplyAsInt = this.t.applyAsInt(obj);
            int iApplyAsInt2 = this.u.applyAsInt(obj);
            int iApplyAsInt3 = this.v.applyAsInt(obj);
            int iApplyAsInt4 = this.w.applyAsInt(obj);
            Object objApply = this.x.apply(obj);
            if (ig2Var.n0(obj, type, j)) {
                ig2Var.a2(c55.o(obj.getClass()));
            }
            if (objApply != this.z && objApply != null) {
                ig2Var.E0();
                ig2Var.B1("year");
                ig2Var.m1(iIntValue);
                ig2Var.B1("month");
                ig2Var.m1(iIntValue2);
                ig2Var.B1("day");
                ig2Var.m1(iIntValue3);
                ig2Var.B1("hour");
                ig2Var.m1(iApplyAsInt);
                ig2Var.B1("minute");
                ig2Var.m1(iApplyAsInt2);
                ig2Var.B1("second");
                ig2Var.m1(iApplyAsInt3);
                ig2Var.B1("millis");
                ig2Var.m1(iApplyAsInt4);
                ig2Var.B1("chronology");
                ig2Var.J0(objApply);
                ig2Var.i();
                return;
            }
            LocalDateTime localDateTimeOf = LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iApplyAsInt, iApplyAsInt2, iApplyAsInt3, iApplyAsInt4 * wt3.CUSTOM_ERROR_CODE_BASE);
            DateTimeFormatter dateTimeFormatterA = a();
            if (dateTimeFormatterA == null) {
                dateTimeFormatterA = ig2Var.a.h();
            }
            if (dateTimeFormatterA == null) {
                ig2Var.v1(localDateTimeOf);
            } else {
                ig2Var.S1(dateTimeFormatterA.format(localDateTimeOf));
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            od2.a("write LocalDateWriter error", e);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        try {
            int iIntValue = ((Integer) this.q.invoke(obj, null)).intValue();
            int iIntValue2 = ((Integer) this.r.invoke(obj, null)).intValue();
            int iIntValue3 = ((Integer) this.s.invoke(obj, null)).intValue();
            int iApplyAsInt = this.t.applyAsInt(obj);
            int iApplyAsInt2 = this.u.applyAsInt(obj);
            int iApplyAsInt3 = this.v.applyAsInt(obj);
            int iApplyAsInt4 = this.w.applyAsInt(obj);
            Object objApply = this.x.apply(obj);
            if (ig2Var.n0(obj, type, j)) {
                ig2Var.a2(c55.o(obj.getClass()));
            }
            if (objApply != this.z && objApply != null) {
                ig2Var.E0();
                ig2Var.B1("year");
                ig2Var.m1(iIntValue);
                ig2Var.B1("month");
                ig2Var.m1(iIntValue2);
                ig2Var.B1("day");
                ig2Var.m1(iIntValue3);
                ig2Var.B1("hour");
                ig2Var.m1(iApplyAsInt);
                ig2Var.B1("minute");
                ig2Var.m1(iApplyAsInt2);
                ig2Var.B1("second");
                ig2Var.m1(iApplyAsInt3);
                ig2Var.B1("millis");
                ig2Var.m1(iApplyAsInt4);
                ig2Var.B1("chronology");
                ig2Var.J0(objApply);
                ig2Var.i();
                return;
            }
            ig2Var.v1(LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iApplyAsInt, iApplyAsInt2, iApplyAsInt3, iApplyAsInt4 * wt3.CUSTOM_ERROR_CODE_BASE));
        } catch (IllegalAccessException | InvocationTargetException e) {
            od2.a("write LocalDateWriter error", e);
        }
    }
}
