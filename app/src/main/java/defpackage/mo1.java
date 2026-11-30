package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mo1 extends gm1 {
    public final Function y;

    public mo1(String str, int i, long j, String str2, String str3, Method method, Function function, Type type, Class cls) {
        super(str, i, j, str2, str3, type, cls, null, method);
        this.y = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        int i = 0;
        try {
            List list = (List) this.y.apply(obj);
            long jT = this.d | ig2Var.T();
            if (list == null) {
                if ((jT & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                u(ig2Var);
                ig2Var.K0();
                return true;
            }
            if ((jT & ig2$b.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            u(ig2Var);
            if (ig2Var.d) {
                int size = list.size();
                ig2Var.D0(size);
                while (i < size) {
                    String str = (String) list.get(i);
                    if (str == null) {
                        ig2Var.G1();
                    } else {
                        ig2Var.S1(str);
                    }
                    i++;
                }
                return true;
            }
            ig2Var.C0();
            while (i < list.size()) {
                if (i != 0) {
                    ig2Var.T0();
                }
                String str2 = (String) list.get(i);
                if (str2 == null) {
                    ig2Var.G1();
                } else {
                    ig2Var.S1(str2);
                }
                i++;
            }
            ig2Var.e();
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
        List list = (List) this.y.apply(obj);
        if (list == null) {
            ig2Var.G1();
            return;
        }
        int i = 0;
        if (ig2Var.d) {
            int size = list.size();
            ig2Var.D0(size);
            while (i < size) {
                String str = (String) list.get(i);
                if (str == null) {
                    ig2Var.G1();
                } else {
                    ig2Var.S1(str);
                }
                i++;
            }
            return;
        }
        ig2Var.C0();
        while (i < list.size()) {
            if (i != 0) {
                ig2Var.T0();
            }
            String str2 = (String) list.get(i);
            if (str2 == null) {
                ig2Var.G1();
            } else {
                ig2Var.S1(str2);
            }
            i++;
        }
        ig2Var.e();
    }
}
