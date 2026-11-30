package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sa3 implements w63 {
    public final Class b;

    public sa3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        ke2 ke2Var;
        String strM1 = xf2Var.M1();
        if (xf2Var.T0('.')) {
            strM1 = strM1 + '.' + xf2Var.M1();
        }
        char cU = xf2Var.U();
        if (cU == '/' && xf2Var.V0('/', '*', '*', '/')) {
            cU = xf2Var.U();
        }
        if (cU != '(') {
            he2.a(xf2Var.s0("illegal jsonp input"));
            return null;
        }
        xf2Var.N0();
        Class cls = this.b;
        if (cls == ie2.class) {
            ke2Var = new ke2(strM1);
        } else {
            try {
                ke2Var = (ke2) cls.newInstance();
                ke2Var.setFunction(strM1);
            } catch (IllegalAccessException | InstantiationException e) {
                od2.a("create jsonp instance error", e);
                return null;
            }
        }
        while (!xf2Var.w0()) {
            if (xf2Var.T0(')')) {
                xf2Var.T0(';');
                xf2Var.V0('/', '*', '*', '/');
                return ke2Var;
            }
            ke2Var.addParameter(xf2Var.w1());
        }
        he2.a(xf2Var.s0("illegal jsonp input"));
        return null;
    }
}
