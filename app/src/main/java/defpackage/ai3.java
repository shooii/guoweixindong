package defpackage;

import java.lang.reflect.Type;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ai3 {
    public static final if3 a = if3.c;

    public static /* synthetic */ int a(ToLongFunction toLongFunction, Object obj) {
        return (int) toLongFunction.applyAsLong(obj);
    }

    public static gm1 b(String str, Class cls, Function function) {
        return a.i(str, cls, function);
    }

    public static gm1 c(String str, Type type, Class cls, Function function) {
        return a.j(str, type, cls, function);
    }

    public static gm1 d(String str, Function function) {
        return a.i(str, String.class, function);
    }

    public static gm1 e(String str, ToIntFunction toIntFunction) {
        return a.k(str, toIntFunction);
    }

    public static be3 f(Class cls, gm1... gm1VarArr) {
        return a.p(cls, gm1VarArr);
    }

    public static be3 g(Function function) {
        return new wf3(null, function);
    }

    public static be3 h(ToLongFunction toLongFunction, BiFunction biFunction) {
        return new zf3(new zh3(toLongFunction), biFunction);
    }

    public static be3 i(Function function) {
        return new yg3(function);
    }

    public static be3 j(Function function) {
        return new cg3(function);
    }

    public static be3 k(Function function) {
        return new jg3(function, null);
    }

    public static be3 l(Function function) {
        return new mg3(function, null);
    }

    public static be3 m(Function function) {
        return new sg3(function);
    }

    public static be3 n(Function function) {
        return new vg3(function);
    }

    public static be3 o(Function function) {
        return new pg3(function);
    }
}
