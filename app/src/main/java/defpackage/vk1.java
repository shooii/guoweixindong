package defpackage;

import java.lang.reflect.Method;
import java.util.function.ObjIntConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vk1 extends ri1 {
    public final ObjIntConsumer w;

    /* JADX WARN: Illegal instructions before constructor call */
    public vk1(String str, int i, Integer num, eg2 eg2Var, Method method, ObjIntConsumer objIntConsumer) {
        Class cls = Integer.TYPE;
        super(str, cls, cls, i, 0L, null, null, num, eg2Var, method, null);
        this.w = objIntConsumer;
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
        this.w.accept(obj, (int) j);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        int iY = c55.Y(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(iY);
        }
        this.w.accept(obj, iY);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Integer.valueOf(xf2Var.T1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        int iT1 = xf2Var.T1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(iT1);
        }
        this.w.accept(obj, iT1);
    }
}
