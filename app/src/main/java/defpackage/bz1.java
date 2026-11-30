package defpackage;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bz1 {
    public static Class a;
    public static Class b;
    public static Class c;
    public static Supplier d;
    public static BiFunction e;
    public static Function f;
    public static Supplier g;
    public static Function h;
    public static Function i;
    public static Supplier j;
    public static Function k;
    public static Function l;
    public static BiFunction m;

    public static be3 a(Class cls) {
        return new bz1$a(cls);
    }

    public static Function b(Class cls) {
        cls.getName();
        throw new ae2("create map error : " + cls);
    }

    public static Function c() {
        return new bz1$b();
    }

    public static Function d() {
        return new bz1$d();
    }

    public static Function e() {
        return new bz1$c();
    }

    public static Function f() {
        return new bz1$e();
    }
}
