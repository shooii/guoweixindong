package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zi1 extends ri1 {
    public final Type w;

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public zi1(String str, Type type, Class cls, int i, long j, String str2, eg2 eg2Var, Method method, Field field) {
        Type type2;
        super(str, type, cls, i, j, str2, null, null, eg2Var, method, field);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type2 = actualTypeArguments[0];
            } else {
                type2 = null;
            }
        } else {
            type2 = null;
        }
        this.w = type2;
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.r1(this.w);
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (xf2Var.Z0()) {
            return;
        }
        c(obj, xf2Var.r1(this.w));
    }
}
