package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$d implements be3 {
    public final Class b;
    public final ToIntFunction c;
    public final Function d;
    public final Function e;

    public yg2$d(Class cls) {
        this.b = cls;
        try {
            this.c = ri2.h(cls.getMethod("getMinimumDaysInFirstWeek", null));
            Method method = cls.getMethod("getZone", null);
            this.d = ri2.d(method);
            this.e = ri2.d(method.getReturnType().getMethod("getID", null));
        } catch (NoSuchMethodException e) {
            od2.a("getMethod error", e);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String str = (String) this.e.apply(this.d.apply(obj));
        int iApplyAsInt = this.c.applyAsInt(obj);
        ig2Var.E0();
        ig2Var.B1("minimumDaysInFirstWeek");
        ig2Var.m1(iApplyAsInt);
        ig2Var.B1("zoneId");
        ig2Var.S1(str);
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String str = (String) this.e.apply(this.d.apply(obj));
        int iApplyAsInt = this.c.applyAsInt(obj);
        ig2Var.E0();
        if (iApplyAsInt != 4) {
            ig2Var.B1("minimumDaysInFirstWeek");
            ig2Var.m1(iApplyAsInt);
        }
        ig2Var.B1("zoneId");
        ig2Var.S1(str);
        ig2Var.i();
    }
}
