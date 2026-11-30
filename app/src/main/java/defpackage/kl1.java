package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kl1 extends ri1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public kl1(String str, int i, eg2 eg2Var, Method method, v53 v53Var) {
        Class cls = Byte.TYPE;
        super(str, cls, cls, i, 0L, null, null, null, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        byte bR = c55.R(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(bR);
        }
        throw null;
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Byte.valueOf((byte) xf2Var.T1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        byte bT1 = (byte) xf2Var.T1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(bT1);
        }
        throw null;
    }
}
