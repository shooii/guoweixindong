package defpackage;

import java.lang.reflect.Type;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class jd3 {
    public static ri1 a(String str, Class cls) {
        return x83.d.m(null, str, cls, cls, null);
    }

    public static ri1 b(String str, Class cls, BiConsumer biConsumer) {
        return x83.d.p(str, cls, cls, null, biConsumer);
    }

    public static ri1 c(String str, Type type, Class cls, BiConsumer biConsumer) {
        return x83.d.p(str, type, cls, null, biConsumer);
    }

    public static w63 d(Function function) {
        return new h93(function);
    }

    public static w63 e(Function function) {
        return new qa3(function, "base64");
    }

    public static w63 f(Function function) {
        return new o93(function);
    }

    public static w63 g(Function function) {
        return new v93(function);
    }

    public static w63 h(Function function) {
        return new ba3(function);
    }

    public static w63 i(Function function) {
        return new la3(null, function);
    }

    public static w63 j(Function function) {
        return new oa3(null, function);
    }

    public static w63 k(Function function) {
        return new ja3(function);
    }

    public static w63 l(Function function, ri1... ri1VarArr) {
        return x83.d.H(null, function, ri1VarArr);
    }

    public static w63 m(Class cls) {
        return x83.d.D(cls);
    }
}
