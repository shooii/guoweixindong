package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class so1 extends gm1 {
    public be3 A;
    public final Type y;
    public final Class z;

    public so1(String str, Type type, int i, long j, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, i, j, str2, str3, type2, cls, field, null);
        this.y = type;
        if (type instanceof Class) {
            this.z = (Class) type;
        } else {
            this.z = c55.n(type);
        }
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        if (cls == String[].class) {
            return qh3.d;
        }
        if (cls == Float[].class) {
            return this.g != null ? new fe3(Float.class, this.g) : fe3.h;
        }
        if (cls == Double[].class) {
            return this.g != null ? new fe3(Double.class, this.g) : fe3.i;
        }
        if (cls == BigDecimal[].class) {
            return this.g != null ? new fe3(BigDecimal.class, this.g) : fe3.j;
        }
        return ig2Var.V(cls);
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
            return ig2Var.W(type, c55.j(type));
        }
        be3 be3Var = this.A;
        if (be3Var != null) {
            return be3Var;
        }
        if (type == Double.class) {
            ig3 ig3Var = new ig3(new DecimalFormat(this.f));
            this.A = ig3Var;
            return ig3Var;
        }
        if (type == Float.class) {
            lg3 lg3Var = new lg3(new DecimalFormat(this.f));
            this.A = lg3Var;
            return lg3Var;
        }
        if (type != BigDecimal.class || this.g == null) {
            be3 be3VarW = ig2Var.W(this.y, this.z);
            this.A = be3VarW;
            return be3VarW;
        }
        wf3 wf3Var = new wf3(this.g, null);
        this.A = wf3Var;
        return wf3Var;
    }

    public void z(ig2 ig2Var, boolean z, Object[] objArr) {
        Class<?> cls;
        String strY0;
        String strA0;
        long jT = ig2Var.T();
        boolean z2 = (ig2$b.ReferenceDetection.mask & jT) != 0;
        if (z) {
            if (objArr.length == 0 && (jT & ig2$b.NotWriteEmptyArray.mask) != 0) {
                return;
            } else {
                u(ig2Var);
            }
        }
        if (z2 && (strA0 = ig2Var.A0(this.a, objArr)) != null) {
            ig2Var.P1(strA0);
            return;
        }
        Class<?> cls2 = null;
        if (!ig2Var.d) {
            ig2Var.C0();
            be3 be3VarY = null;
            for (int i = 0; i < objArr.length; i++) {
                if (i != 0) {
                    ig2Var.T0();
                }
                Object obj = objArr[i];
                if (obj == null) {
                    ig2Var.G1();
                } else {
                    Class<?> cls3 = obj.getClass();
                    if (cls3 != cls2) {
                        be3VarY = y(ig2Var, cls3);
                        cls2 = cls3;
                    }
                    be3VarY.write(ig2Var, obj);
                }
            }
            ig2Var.e();
            return;
        }
        Class<?> cls4 = objArr.getClass();
        if (cls4 != this.c) {
            ig2Var.a2(c55.o(cls4));
        }
        int length = objArr.length;
        ig2Var.D0(length);
        be3 be3Var = null;
        boolean z3 = z2;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                ig2Var.G1();
            } else {
                Class<?> cls5 = obj2.getClass();
                if (cls5 != cls2) {
                    boolean zD0 = ig2Var.d0();
                    be3 be3VarY2 = y(ig2Var, cls5);
                    if (zD0) {
                        zD0 = !yh3.n(cls5);
                    }
                    z3 = zD0;
                    be3Var = be3VarY2;
                    cls = cls5;
                } else {
                    cls = cls2;
                }
                boolean z4 = z3;
                if (!z4 || (strY0 = ig2Var.y0(i2, obj2)) == null) {
                    be3Var.writeJSONB(ig2Var, obj2, Integer.valueOf(i2), this.y, this.d);
                    if (z4) {
                        ig2Var.w0(obj2);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj2);
                }
                cls2 = cls;
                z3 = z4;
            }
        }
        if (z2) {
            ig2Var.w0(objArr);
        }
    }
}
