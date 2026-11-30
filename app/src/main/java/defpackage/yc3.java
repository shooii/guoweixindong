package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yc3 implements w63 {
    public final Type b;
    public final Class c;
    public final long d;
    public final Constructor e;
    public final Method f;
    public final Function g;
    public final eg2 h;
    public final Object i;
    public w63 j;

    public yc3(Class cls, Type type, Class cls2, long j, String str, Object obj, eg2 eg2Var, Constructor constructor, Method method, Function function) {
        this.b = type;
        this.c = cls2;
        this.d = j;
        this.h = eg2Var;
        this.e = constructor;
        this.f = method;
        this.g = function;
        if (method == null || method.getParameterCount() != 2) {
            this.i = null;
        } else {
            this.i = Array.newInstance(method.getParameterTypes()[1].getComponentType(), 0);
        }
    }

    public static yc3 a(Class cls, Class cls2, Method method) {
        return new yc3(cls, cls2, cls2, 0L, null, null, null, null, method, null);
    }

    public static yc3 b(Class cls, Class cls2, Function function) {
        return new yc3(cls, cls2, cls2, 0L, null, null, null, null, null, function);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63VarJ0 = this.j;
        if (w63VarJ0 == null) {
            w63VarJ0 = xf2Var.j0(this.b);
            this.j = w63VarJ0;
        }
        Object object = w63VarJ0.readObject(xf2Var, type, obj, j | this.d);
        if (object == null) {
            return null;
        }
        eg2 eg2Var = this.h;
        if (eg2Var != null) {
            eg2Var.z(object);
        }
        Function function = this.g;
        if (function != null) {
            try {
                return function.apply(object);
            } catch (Exception e) {
                od2.a(xf2Var.s0("create object error"), e);
                return null;
            }
        }
        Constructor constructor = this.e;
        if (constructor != null) {
            try {
                return constructor.newInstance(object);
            } catch (Exception e2) {
                od2.a(xf2Var.s0("create object error"), e2);
                return null;
            }
        }
        Method method = this.f;
        if (method == null) {
            he2.a(xf2Var.s0("create object error"));
            return null;
        }
        try {
            Object obj2 = this.i;
            return obj2 != null ? method.invoke(null, object, obj2) : method.invoke(null, object);
        } catch (Exception e3) {
            od2.a(xf2Var.s0("create object error"), e3);
            return null;
        }
    }
}
