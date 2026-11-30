package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$e implements be3 {
    public final Class b;
    public final Function c;
    public final Function d;

    public yg2$e(Class cls) {
        this.b = cls;
        try {
            Method method = cls.getMethod("getZone", null);
            this.c = ri2.d(method);
            this.d = ri2.d(method.getReturnType().getMethod("getID", null));
        } catch (NoSuchMethodException e) {
            od2.a("getMethod error", e);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String str = (String) this.d.apply(this.c.apply(obj));
        ig2Var.E0();
        ig2Var.B1("zoneId");
        ig2Var.S1(str);
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String str = (String) this.d.apply(this.c.apply(obj));
        ig2Var.E0();
        ig2Var.B1("zoneId");
        ig2Var.S1(str);
        ig2Var.i();
    }
}
