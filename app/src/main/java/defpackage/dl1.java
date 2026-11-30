package defpackage;

import java.lang.reflect.Method;
import java.util.function.ObjLongConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dl1 extends ri1 {
    public final ObjLongConsumer w;

    /* JADX WARN: Illegal instructions before constructor call */
    public dl1(String str, int i, Long l, eg2 eg2Var, Method method, ObjLongConsumer objLongConsumer) {
        Class cls = Long.TYPE;
        super(str, cls, cls, i, 0L, null, null, l, eg2Var, method, null);
        this.w = objLongConsumer;
    }

    @Override // defpackage.ri1
    public void a(Object obj, int i) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(i);
        }
        this.w.accept(obj, i);
    }

    @Override // defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        this.w.accept(obj, j);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        long jB0 = c55.b0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(jB0);
        }
        this.w.accept(obj, jB0);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Long.valueOf(xf2Var.V1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        long jV1 = xf2Var.V1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(jV1);
        }
        this.w.accept(obj, jV1);
    }
}
