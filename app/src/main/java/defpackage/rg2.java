package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.sql.Clob;
import java.util.Locale;
import java.util.function.LongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class rg2 {
    public static Class a;
    public static volatile boolean b;
    public static volatile LongFunction c;
    public static volatile boolean d;
    public static volatile LongFunction e;
    public static volatile boolean f;
    public static volatile LongFunction g;
    public static volatile boolean h;

    public static be3 a(Class cls) {
        return new rg2$a(cls);
    }

    public static Object b(long j) {
        if (e == null && !f) {
            try {
                e = d("java.sql.Date");
            } catch (Throwable unused) {
                f = true;
            }
        }
        if (e != null) {
            return e.apply(j);
        }
        he2.a("create java.sql.Date error");
        return null;
    }

    public static w63 c(Class cls, String str, Locale locale) {
        return new rg2$b(cls, str, locale);
    }

    public static LongFunction d(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Class<?> cls = Class.forName(str);
        MethodHandles$Lookup methodHandles$LookupE = md2.e(cls);
        Class cls2 = Void.TYPE;
        Class cls3 = Long.TYPE;
        return (LongFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", MethodType.methodType(LongFunction.class), MethodType.methodType((Class<?>) Object.class, (Class<?>) cls3), methodHandles$LookupE.findConstructor(cls, MethodType.methodType((Class<?>) cls2, (Class<?>) cls3)), MethodType.methodType((Class<?>) Object.class, (Class<?>) cls3)).getTarget().invokeExact();
    }

    public static Object e(long j) {
        if (g == null && !h) {
            try {
                g = d("java.sql.Time");
            } catch (Throwable unused) {
                h = true;
            }
        }
        if (g != null) {
            return g.apply(j);
        }
        he2.a("create java.sql.Timestamp error");
        return null;
    }

    public static w63 f(Class cls, String str, Locale locale) {
        return new rg2$c(cls, str, locale);
    }

    public static be3 g(String str) {
        return str == null ? rg2$d.p : new rg2$d(str);
    }

    public static Object h(long j) {
        if (c == null && !d) {
            try {
                c = d("java.sql.Timestamp");
            } catch (Throwable unused) {
                d = true;
            }
        }
        if (c != null) {
            return c.apply(j);
        }
        he2.a("create java.sql.Timestamp error");
        return null;
    }

    public static w63 i(Class cls, String str, Locale locale) {
        return new rg2$e(cls, str, locale);
    }

    public static be3 j(Class cls, String str) {
        return new rg2$f(cls, str);
    }

    public static boolean k(Class cls) {
        if (a == null && !b) {
            try {
                a = Clob.class;
            } catch (Throwable unused) {
                b = true;
            }
        }
        Class cls2 = a;
        return cls2 != null && cls2.isAssignableFrom(cls);
    }
}
