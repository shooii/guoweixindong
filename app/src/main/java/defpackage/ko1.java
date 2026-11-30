package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ko1 extends io1 {
    public final Function D;

    public ko1(String str, int i, long j, String str2, String str3, Type type, Method method, Function function, Type type2, Class cls) {
        super(str, type, i, j, str2, str3, type2, cls, null, method);
        this.D = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.D.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            List list = (List) this.D.apply(obj);
            long j = this.d;
            if (list == null) {
                if (((j | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                u(ig2Var);
                ig2Var.K0();
                return true;
            }
            if ((j & ig2$b.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            String strZ0 = ig2Var.z0(this, list);
            if (strZ0 != null) {
                u(ig2Var);
                ig2Var.P1(strZ0);
                ig2Var.w0(list);
                return true;
            }
            if (this.y == String.class) {
                B(ig2Var, true, list);
            } else {
                z(ig2Var, list);
            }
            ig2Var.w0(list);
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
        List list = (List) this.D.apply(obj);
        if (list == null) {
            ig2Var.G1();
            return;
        }
        int i = 0;
        Class<?> cls = null;
        if (ig2Var.d) {
            int size = list.size();
            ig2Var.D0(size);
            be3 be3VarY = null;
            while (i < size) {
                Object obj2 = list.get(i);
                if (obj2 == null) {
                    ig2Var.G1();
                } else {
                    Class<?> cls2 = obj2.getClass();
                    if (cls2 != cls) {
                        be3VarY = y(ig2Var, cls2);
                        cls = cls2;
                    }
                    be3VarY.write(ig2Var, obj2);
                }
                i++;
            }
            return;
        }
        ig2Var.C0();
        be3 be3VarY2 = null;
        while (i < list.size()) {
            if (i != 0) {
                ig2Var.T0();
            }
            Object obj3 = list.get(i);
            if (obj3 == null) {
                ig2Var.G1();
            } else {
                Class<?> cls3 = obj3.getClass();
                if (cls3 != cls) {
                    be3VarY2 = y(ig2Var, cls3);
                    cls = cls3;
                }
                be3VarY2.write(ig2Var, obj3);
            }
            i++;
        }
        ig2Var.e();
    }
}
