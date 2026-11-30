package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c55$b {
    public static final Function a;

    static {
        Function functionInvokeExact;
        if (md2.c > 9) {
            try {
                Class<?> cls = Class.forName("java.lang.StringLatin1");
                MethodHandles$Lookup methodHandles$LookupE = md2.e(cls);
                functionInvokeExact = (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", MethodType.methodType(Function.class), MethodType.methodType((Class<?>) Object.class, (Class<?>) Object.class), methodHandles$LookupE.findStatic(cls, "toChars", MethodType.methodType((Class<?>) char[].class, (Class<?>) byte[].class)), MethodType.methodType((Class<?>) char[].class, (Class<?>) byte[].class)).getTarget().invokeExact();
            } catch (Throwable unused) {
                functionInvokeExact = null;
            }
        } else {
            functionInvokeExact = null;
        }
        if (functionInvokeExact == null) {
            functionInvokeExact = new d55();
        }
        a = functionInvokeExact;
    }
}
