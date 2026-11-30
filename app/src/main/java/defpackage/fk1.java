package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk1 extends ri1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public fk1(String str, int i, Float f, eg2 eg2Var, Method method, x53 x53Var) {
        Class cls = Float.TYPE;
        super(str, cls, cls, i, 0L, null, null, f, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        float fW = c55.W(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(fW);
        }
        throw null;
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Float.valueOf(xf2Var.O1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        float fO1 = xf2Var.O1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(fO1);
        }
        throw null;
    }
}
