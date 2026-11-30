package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class tn1 extends gm1 {
    public final boolean y;

    public tn1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.y = (ig2$b.WriteNonStringValueAsString.mask & j) != 0 || "string".equals(str2);
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        return cls == this.c ? qg3.b : ig2Var.V(cls);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Integer num = (Integer) a(obj);
            if (num != null) {
                y(ig2Var, num.intValue());
                return true;
            }
            if (((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask)) == 0) {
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
        Integer num = (Integer) a(obj);
        if (num == null) {
            ig2Var.H1();
        } else {
            ig2Var.o1(num);
        }
    }

    public final void y(ig2 ig2Var, int i) {
        if (this.y) {
            u(ig2Var);
            ig2Var.S1(Integer.toString(i));
            return;
        }
        u(ig2Var);
        String str = this.f;
        if (str != null) {
            ig2Var.n1(i, str);
        } else {
            ig2Var.m1(i);
        }
    }
}
