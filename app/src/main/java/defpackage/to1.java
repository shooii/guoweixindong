package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class to1 extends gm1 {
    public be3 A;
    public final Type y;
    public final Class z;

    public to1(String str, Type type, int i, long j, String str2, String str3, Type type2, Class cls, Method method) {
        super(str, i, j, str2, str3, type2, cls, null, method);
        this.y = type;
        if (type instanceof Class) {
            this.z = (Class) type;
        } else {
            this.z = c55.n(type);
        }
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        try {
            return this.j.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            fm1.a("field.get error, ", this.a, e);
            return null;
        }
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Object[] objArr = (Object[]) a(obj);
        if (objArr != null) {
            z(ig2Var, true, objArr);
            return true;
        }
        if (((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) == 0) {
            return false;
        }
        u(ig2Var);
        ig2Var.K0();
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Object[] objArr = (Object[]) a(obj);
        if (objArr == null) {
            ig2Var.G1();
        } else {
            z(ig2Var, false, objArr);
        }
    }

    public be3 y(ig2 ig2Var, Type type) {
        if (type != null && type != this.y) {
            return ig2Var.W(type, null);
        }
        be3 be3Var = this.A;
        if (be3Var != null) {
            return be3Var;
        }
        if (type == Float[].class) {
            return this.g != null ? new fe3(Float.class, this.g) : fe3.h;
        }
        if (type == Double[].class) {
            return this.g != null ? new fe3(Double.class, this.g) : fe3.i;
        }
        if (type == BigDecimal[].class) {
            return this.g != null ? new fe3(BigDecimal.class, this.g) : fe3.j;
        }
        if (type == Float.class) {
            return this.g != null ? new lg3(this.g) : lg3.c;
        }
        if (type == Double.class) {
            return this.g != null ? new ig3(this.g) : ig3.c;
        }
        if (type == BigDecimal.class) {
            return this.g != null ? new wf3(this.g, null) : wf3.d;
        }
        be3 be3VarW = ig2Var.W(this.y, this.z);
        this.A = be3VarW;
        return be3VarW;
    }

    public void z(ig2 ig2Var, boolean z, Object[] objArr) {
        ig2 ig2Var2;
        String strY0;
        String strA0;
        if (z) {
            u(ig2Var);
        }
        boolean zD0 = ig2Var.d0();
        if (zD0 && (strA0 = ig2Var.A0(this.a, objArr)) != null) {
            ig2Var.P1(strA0);
            return;
        }
        int i = 0;
        Class<?> cls = null;
        if (!ig2Var.d) {
            ig2Var.C0();
            be3 be3VarY = null;
            while (i < objArr.length) {
                if (i != 0) {
                    ig2Var.T0();
                }
                Object obj = objArr[i];
                if (obj == null) {
                    ig2Var.G1();
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (cls2 != cls) {
                        be3VarY = y(ig2Var, cls2);
                        cls = cls2;
                    }
                    be3VarY.write(ig2Var, obj);
                }
                i++;
            }
            ig2Var.e();
            return;
        }
        Class<?> cls3 = objArr.getClass();
        if (cls3 != this.c) {
            ig2Var.a2(c55.o(cls3));
        }
        int length = objArr.length;
        ig2Var.D0(length);
        boolean z2 = zD0;
        be3 be3VarY2 = null;
        while (i < length) {
            Object obj2 = objArr[i];
            if (obj2 == null) {
                ig2Var.G1();
                ig2Var2 = ig2Var;
            } else {
                Class<?> cls4 = obj2.getClass();
                if (cls4 != cls) {
                    boolean zD1 = ig2Var.d0();
                    be3VarY2 = y(ig2Var, cls4);
                    if (zD1) {
                        zD1 = !yh3.n(cls4);
                    }
                    z2 = zD1;
                    cls = cls4;
                }
                be3 be3Var = be3VarY2;
                if (!z2 || (strY0 = ig2Var.y0(i, obj2)) == null) {
                    ig2Var2 = ig2Var;
                    be3Var.writeJSONB(ig2Var2, obj2, Integer.valueOf(i), this.y, this.d);
                    if (z2) {
                        ig2Var2.w0(obj2);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj2);
                    ig2Var2 = ig2Var;
                }
                be3VarY2 = be3Var;
            }
            i++;
            ig2Var = ig2Var2;
        }
        ig2 ig2Var3 = ig2Var;
        if (zD0) {
            ig2Var3.w0(objArr);
        }
    }
}
