package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class uo1 extends ro1 {
    public final Type D;
    public final Class E;
    public volatile be3 F;
    public final boolean G;

    public uo1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.D = type;
        this.E = cls;
        this.G = !yh3.n(cls);
    }

    @Override // defpackage.ro1, defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        if (this.E != cls) {
            return super.d(ig2Var, cls);
        }
        if (this.F != null) {
            return this.F;
        }
        be3 be3VarD = super.d(ig2Var, cls);
        this.F = be3VarD;
        return be3VarD;
    }

    @Override // defpackage.ro1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Object objA = a(obj);
            if (objA != null) {
                be3 be3VarD = d(ig2Var, this.E);
                u(ig2Var);
                boolean z = ig2Var.d;
                String str = this.a;
                if (z) {
                    be3VarD.writeJSONB(ig2Var, objA, str, this.D, this.d);
                } else {
                    be3VarD.write(ig2Var, objA, str, this.D, this.d);
                }
                return true;
            }
            if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
                return false;
            }
            u(ig2Var);
            if (this.E.isArray()) {
                ig2Var.K0();
            } else {
                Class cls = this.E;
                if (cls == StringBuffer.class || cls == StringBuilder.class) {
                    ig2Var.X1();
                } else {
                    ig2Var.G1();
                }
            }
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.ro1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2 ig2Var2;
        Object objA = a(obj);
        if (objA == null) {
            ig2Var.G1();
            return;
        }
        boolean z = this.G && ig2Var.d0();
        if (z) {
            if (objA == obj) {
                ig2Var.P1("..");
                return;
            }
            String strA0 = ig2Var.A0(this.a, objA);
            if (strA0 != null) {
                ig2Var.P1(strA0);
                ig2Var.w0(objA);
                return;
            }
        }
        be3 be3VarD = d(ig2Var, this.E);
        boolean z2 = (ig2Var.U(this.d) & ig2$b.BeanToArray.mask) != 0;
        if (ig2Var.d) {
            String str = this.a;
            if (z2) {
                ig2Var2 = ig2Var;
                be3VarD.writeArrayMappingJSONB(ig2Var2, objA, str, this.D, this.d);
            } else {
                ig2Var2 = ig2Var;
                be3VarD.writeJSONB(ig2Var2, objA, str, this.D, this.d);
            }
        } else {
            String str2 = this.a;
            if (z2) {
                ig2Var2 = ig2Var;
                be3VarD.writeArrayMapping(ig2Var2, objA, str2, this.D, this.d);
            } else {
                ig2Var2 = ig2Var;
                be3VarD.write(ig2Var2, objA, str2, this.D, this.d);
            }
        }
        if (z) {
            ig2Var2.w0(objA);
        }
    }
}
