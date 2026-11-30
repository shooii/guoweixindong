package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q93 extends gd3 {
    public static final q93 c = new q93();
    public static final long d = wq1.a("java.lang.Class");

    public q93() {
        super(Class.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.S0((byte) -110) || xf2Var.G2() == d) {
            return readObject(xf2Var, type, obj, j);
        }
        he2.a(xf2Var.s0("not support autoType : " + xf2Var.m0()));
        return null;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        long j2;
        long jI2 = xf2Var.I2();
        xf2$c xf2_cB0 = xf2Var.b0();
        xf2$a xf2_aD = xf2_cB0.d();
        if (xf2_aD != null) {
            j2 = j;
            Class clsApply = xf2_aD.apply(jI2, Class.class, j2);
            if (clsApply == null) {
                clsApply = xf2_aD.apply(xf2Var.m0(), Class.class, j2);
            }
            if (clsApply != null) {
                return clsApply;
            }
        } else {
            j2 = j;
        }
        String strM0 = xf2Var.m0();
        if (((xf2_cB0.h() | j2) & xf2$d.SupportClassForName.mask) == 0) {
            he2.a(xf2Var.s0("not support ClassForName : " + strM0 + ", you can config 'JSONReader.Feature.SupportClassForName'"));
            return null;
        }
        Class clsM = c55.m(strM0);
        if (clsM != null) {
            return clsM;
        }
        Class clsE = xf2_cB0.o().e(strM0, null, xf2$d.SupportAutoType.mask);
        if (clsE != null) {
            return clsE;
        }
        he2.a(xf2Var.s0("class not found " + strM0));
        return null;
    }
}
