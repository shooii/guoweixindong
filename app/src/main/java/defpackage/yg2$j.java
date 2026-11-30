package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$j extends zn0 implements be3 {
    public final Class p;
    public final ToIntFunction q;
    public final ToIntFunction r;
    public final ToIntFunction s;
    public final Function t;
    public final Class u;
    public final Object v;

    public yg2$j(Class cls, String str) {
        super(str);
        this.p = cls;
        try {
            Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
            this.u = clsLoadClass;
            this.v = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
            this.q = ri2.h(cls.getMethod("getYear", null));
            this.r = ri2.h(cls.getMethod("getMonthOfYear", null));
            this.s = ri2.h(cls.getMethod("getDayOfMonth", null));
            this.t = ri2.d(cls.getMethod("getChronology", null));
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
            od2.a("create LocalDateWriter error", e);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        int iApplyAsInt = this.q.applyAsInt(obj);
        int iApplyAsInt2 = this.r.applyAsInt(obj);
        int iApplyAsInt3 = this.s.applyAsInt(obj);
        Object objApply = this.t.apply(obj);
        if (objApply == this.v || objApply == null) {
            LocalDate localDateOf = LocalDate.of(iApplyAsInt, iApplyAsInt2, iApplyAsInt3);
            DateTimeFormatter dateTimeFormatterA = a();
            if (dateTimeFormatterA == null) {
                dateTimeFormatterA = ig2Var.a.h();
            }
            if (dateTimeFormatterA == null) {
                ig2Var.u1(localDateOf);
                return;
            } else {
                ig2Var.S1(dateTimeFormatterA.format(localDateOf));
                return;
            }
        }
        ig2Var.E0();
        ig2Var.B1("year");
        ig2Var.m1(iApplyAsInt);
        ig2Var.B1("month");
        ig2Var.m1(iApplyAsInt2);
        ig2Var.B1("day");
        ig2Var.m1(iApplyAsInt3);
        ig2Var.B1("chronology");
        ig2Var.J0(objApply);
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        int iApplyAsInt = this.q.applyAsInt(obj);
        int iApplyAsInt2 = this.r.applyAsInt(obj);
        int iApplyAsInt3 = this.s.applyAsInt(obj);
        Object objApply = this.t.apply(obj);
        if (ig2Var.n0(obj, type, j)) {
            ig2Var.a2(c55.o(obj.getClass()));
        }
        if (objApply == this.v || objApply == null) {
            ig2Var.u1(LocalDate.of(iApplyAsInt, iApplyAsInt2, iApplyAsInt3));
            return;
        }
        ig2Var.E0();
        ig2Var.B1("year");
        ig2Var.m1(iApplyAsInt);
        ig2Var.B1("month");
        ig2Var.m1(iApplyAsInt2);
        ig2Var.B1("day");
        ig2Var.m1(iApplyAsInt3);
        ig2Var.B1("chronology");
        ig2Var.J0(objApply);
        ig2Var.i();
    }
}
