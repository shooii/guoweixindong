package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh1 implements Function {
    public final Method a;
    public final Function b;
    public final BiFunction c;
    public final String[] d;
    public final long[] e;

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public gh1(Method method, String... strArr) {
        BiFunction biFunctionB;
        this.a = method;
        Parameter[] parameters = method.getParameters();
        this.d = new String[parameters.length];
        this.e = new long[parameters.length];
        int i = 0;
        while (i < parameters.length) {
            String name = i < strArr.length ? strArr[i] : parameters[i].getName();
            strArr[i] = name;
            this.e[i] = wq1.a(name);
            i++;
        }
        Function functionD = null;
        if (x83.c) {
            int parameterCount = method.getParameterCount();
            if (parameterCount == 1) {
                functionD = ri2.d(method);
                biFunctionB = null;
            } else if (parameterCount == 2) {
                biFunctionB = ri2.b(method);
            } else {
                biFunctionB = null;
            }
        } else {
            biFunctionB = null;
        }
        this.b = functionD;
        this.c = biFunctionB;
    }

    public Object a(Map map) {
        if (this.b != null) {
            return this.b.apply(map.get(Long.valueOf(this.e[0])));
        }
        BiFunction biFunction = this.c;
        long[] jArr = this.e;
        if (biFunction != null) {
            return this.c.apply(map.get(Long.valueOf(jArr[0])), map.get(Long.valueOf(this.e[1])));
        }
        int length = jArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = map.get(Long.valueOf(this.e[i]));
        }
        try {
            return this.a.invoke(null, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            od2.a("invoke factoryMethod error", e);
            return null;
        }
    }

    @Override // java.util.function.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((Map) obj);
    }
}
