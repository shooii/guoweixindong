package defpackage;

import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class x03 {
    public static Class a;
    public static Class b;
    public static Class c;
    public static Class d;
    public static Class e;
    public static Class f;
    public static Function g;
    public static Supplier h;
    public static BiFunction i;
    public static BiFunction j;
    public static Function k;
    public static Function l;
    public static Method m;

    public static /* synthetic */ Object a(BiFunction biFunction, String str) {
        return biFunction.apply(str, new String[0]);
    }

    public static /* synthetic */ BigDecimal b(BiFunction biFunction, Object obj) {
        return (BigDecimal) biFunction.apply(obj, BigDecimal.class);
    }

    public static w63 c() {
        if (a == null) {
            a = c55.y("javax.money.Monetary");
        }
        if (f == null) {
            f = c55.y("javax.money.CurrencyUnit");
        }
        Function function = k;
        if (function == null) {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(a);
            try {
                w03 w03Var = new w03((BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.s, c55.C, methodHandles$LookupE.findStatic(a, "getCurrency", MethodType.methodType(f, String.class, String[].class)), MethodType.methodType(f, String.class, String[].class)).getTarget().invokeExact());
                k = w03Var;
                function = w03Var;
            } catch (Throwable th) {
                od2.a("method not found : javax.money.Monetary.getCurrency", th);
                return null;
            }
        }
        return yc3.b(f, String.class, function);
    }

    public static Object d(Object obj, Object obj2) {
        if (e == null) {
            e = c55.y("javax.money.NumberValue");
        }
        if (f == null) {
            f = c55.y("javax.money.CurrencyUnit");
        }
        if (a == null) {
            a = c55.y("javax.money.Monetary");
        }
        if (b == null) {
            b = c55.y("javax.money.MonetaryAmount");
        }
        if (c == null) {
            c = c55.y("javax.money.MonetaryAmountFactory");
        }
        if (h == null) {
            MethodHandles$Lookup methodHandles$LookupE = md2.e(a);
            try {
                h = (Supplier) LambdaMetafactory.metafactory(methodHandles$LookupE, "get", c55.l, c55.v, methodHandles$LookupE.findStatic(a, "getDefaultAmountFactory", MethodType.methodType(c)), MethodType.methodType(c)).getTarget().invokeExact();
            } catch (Throwable th) {
                od2.a("method not found : javax.money.Monetary.getDefaultAmountFactory", th);
                return null;
            }
        }
        if (i == null) {
            MethodHandles$Lookup methodHandles$LookupE2 = md2.e(c);
            try {
                Class<?> cls = c;
                MethodHandle methodHandleFindVirtual = methodHandles$LookupE2.findVirtual(cls, "setCurrency", MethodType.methodType(cls, (Class<?>) f));
                MethodType methodType = c55.s;
                MethodType methodType2 = c55.C;
                Class cls2 = c;
                i = (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE2, "apply", methodType, methodType2, methodHandleFindVirtual, MethodType.methodType(cls2, cls2, f)).getTarget().invokeExact();
            } catch (Throwable th2) {
                od2.a("method not found : javax.money.NumberValue.numberValue", th2);
                return null;
            }
        }
        if (j == null) {
            MethodHandles$Lookup methodHandles$LookupE3 = md2.e(c);
            try {
                Class<?> cls3 = c;
                MethodHandle methodHandleFindVirtual2 = methodHandles$LookupE3.findVirtual(cls3, "setNumber", MethodType.methodType(cls3, (Class<?>) Number.class));
                MethodType methodType3 = c55.s;
                MethodType methodType4 = c55.C;
                Class cls4 = c;
                j = (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE3, "apply", methodType3, methodType4, methodHandleFindVirtual2, MethodType.methodType(cls4, cls4, Number.class)).getTarget().invokeExact();
            } catch (Throwable th3) {
                od2.a("method not found : javax.money.NumberValue.numberValue", th3);
                return null;
            }
        }
        if (g == null) {
            MethodHandles$Lookup methodHandles$LookupE4 = md2.e(c);
            try {
                g = (Function) LambdaMetafactory.metafactory(methodHandles$LookupE4, "apply", c55.m, c55.w, methodHandles$LookupE4.findVirtual(c, "create", MethodType.methodType(b)), MethodType.methodType((Class<?>) b, (Class<?>) c)).getTarget().invokeExact();
            } catch (Throwable th4) {
                od2.a("method not found : javax.money.NumberValue.numberValue", th4);
                return null;
            }
        }
        Object obj3 = h.get();
        if (obj != null) {
            i.apply(obj3, obj);
        }
        if (obj2 != null) {
            j.apply(obj3, obj2);
        }
        return g.apply(obj3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static w63 e() {
        if (e == null) {
            e = c55.y("javax.money.NumberValue");
        }
        if (f == null) {
            f = c55.y("javax.money.CurrencyUnit");
        }
        try {
            Method method = x03.class.getMethod("d", Object.class, Object.class);
            String[] strArr = {DeepLinkPresetEvent.UMEventParamCurrency, "number"};
            x83 x83Var = x83.d;
            Function functionL = x83Var.l(method, strArr);
            Class cls = f;
            ri1 ri1VarU = x83Var.u(x03.class, x03.class, DeepLinkPresetEvent.UMEventParamCurrency, 0, 0L, null, cls, cls, DeepLinkPresetEvent.UMEventParamCurrency, null, null, null);
            Class cls2 = d;
            return new fd3(null, null, null, 0L, functionL, null, strArr, new ri1[]{ri1VarU, x83Var.u(x03.class, x03.class, "number", 0, 0L, null, cls2, cls2, "number", null, null, null)}, null, null, null);
        } catch (NoSuchMethodException e2) {
            od2.a("createMonetaryAmountReader error", e2);
            return null;
        }
    }

    public static be3 f() {
        if (a == null) {
            a = c55.y("javax.money.Monetary");
        }
        if (b == null) {
            b = c55.y("javax.money.MonetaryAmount");
        }
        if (e == null) {
            e = c55.y("javax.money.NumberValue");
        }
        if (f == null) {
            f = c55.y("javax.money.CurrencyUnit");
        }
        try {
            Function functionD = ri2.d(b.getMethod("getCurrency", null));
            try {
                Function functionD2 = ri2.d(b.getMethod("getNumber", null));
                if3 if3Var = if3.c;
                Class cls = f;
                gm1 gm1VarJ = if3Var.j(DeepLinkPresetEvent.UMEventParamCurrency, cls, cls, functionD);
                Class cls2 = e;
                return new ce3(b, null, null, 0L, Arrays.asList(gm1VarJ, if3Var.j("number", cls2, cls2, functionD2)));
            } catch (Throwable th) {
                od2.a("method not found : javax.money.Monetary.getNumber", th);
                return null;
            }
        } catch (Throwable th2) {
            od2.a("method not found : javax.money.Monetary.getCurrency", th2);
            return null;
        }
    }

    public static w63 g() {
        Class clsY = d;
        if (clsY == null) {
            clsY = c55.y("org.javamoney.moneta.spi.DefaultNumberValue");
            d = clsY;
        }
        if (m == null) {
            try {
                m = clsY.getMethod("of", Number.class);
            } catch (NoSuchMethodException e2) {
                od2.a("method not found : org.javamoney.moneta.spi.DefaultNumberValue.of", e2);
                return null;
            }
        }
        Class clsY2 = e;
        if (clsY2 == null) {
            clsY2 = c55.y("javax.money.NumberValue");
            e = clsY2;
        }
        return yc3.a(clsY2, BigDecimal.class, m);
    }

    public static be3 h() {
        Class clsY = e;
        if (clsY == null) {
            clsY = c55.y("javax.money.NumberValue");
            e = clsY;
        }
        Function v03Var = l;
        if (v03Var == null) {
            try {
                v03Var = new v03(ri2.b(clsY.getMethod("numberValue", Class.class)));
                l = v03Var;
            } catch (Throwable th) {
                od2.a("method not found : javax.money.NumberValue.numberValue", th);
                return null;
            }
        }
        return ai3.g(v03Var);
    }
}
