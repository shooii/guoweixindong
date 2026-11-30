package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class on1 extends gm1 {
    public on1(String str, int i, long j, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, cls, cls, field, method);
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        return og3.b;
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Short sh = (Short) a(obj);
            if (sh != null) {
                y(ig2Var, sh.shortValue());
                return true;
            }
            if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.H1();
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Short sh = (Short) a(obj);
        if (sh == null) {
            ig2Var.H1();
        } else {
            ig2Var.m1(sh.shortValue());
        }
    }

    public final void y(ig2 ig2Var, short s) {
        if ((ig2Var.T() & ig2$b.WriteNonStringValueAsString.mask) != 0) {
            u(ig2Var);
            ig2Var.S1(Short.toString(s));
        } else {
            u(ig2Var);
            ig2Var.l1(s);
        }
    }
}
