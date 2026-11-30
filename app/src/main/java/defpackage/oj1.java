package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class oj1 extends ul1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public oj1(String str, int i, long j, String str2, Character ch, eg2 eg2Var, Field field) {
        Class cls = Character.TYPE;
        super(str, cls, cls, i, j, str2, ch, eg2Var, field);
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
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
        D(obj, cCharValue);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        String strE2 = xf2Var.E2();
        char cCharAt = 0;
        if (strE2 != null && !strE2.isEmpty()) {
            cCharAt = strE2.charAt(0);
        }
        return Character.valueOf(cCharAt);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        char cG1 = xf2Var.G1();
        if (cG1 == 0 && xf2Var.wasNull()) {
            return;
        }
        D(obj, cG1);
    }
}
