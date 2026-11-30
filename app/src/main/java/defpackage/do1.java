package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class do1 extends gm1 {
    public do1(String str, int i, long j, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, cls, cls, field, method);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Byte b = (Byte) a(obj);
            if (b != null) {
                y(ig2Var, b.byteValue());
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
        Byte b = (Byte) a(obj);
        if (b == null) {
            ig2Var.H1();
        } else {
            ig2Var.m1(b.byteValue());
        }
    }

    public final void y(ig2 ig2Var, byte b) {
        if ((ig2Var.T() & ig2$b.WriteNonStringValueAsString.mask) != 0) {
            u(ig2Var);
            ig2Var.S1(Byte.toString(b));
        } else {
            u(ig2Var);
            ig2Var.t1(b);
        }
    }
}
