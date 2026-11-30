package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pj1 extends ri1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public pj1(String str, int i, String str2, Character ch, eg2 eg2Var, Method method, w53 w53Var) {
        Class cls = Character.TYPE;
        super(str, cls, cls, i, 0L, str2, null, ch, eg2Var, method, null);
    }

    public void C(Object obj, char c) {
        throw null;
    }

    public String D(xf2 xf2Var) {
        return xf2Var.E2();
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        char cCharValue;
        if (obj2 instanceof String) {
            cCharValue = ((String) obj2).charAt(0);
        } else {
            if (!(obj2 instanceof Character)) {
                he2.a("cast to char error");
                return;
            }
            cCharValue = ((Character) obj2).charValue();
        }
        C(obj, cCharValue);
    }

    @Override // defpackage.ri1
    public /* bridge */ /* synthetic */ Object y(xf2 xf2Var) {
        return D(xf2Var);
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (xf2Var.G1() != 0 || !xf2Var.wasNull()) {
            throw null;
        }
    }
}
