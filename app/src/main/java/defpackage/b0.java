package defpackage;

import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b0 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final Map U;
    public static final Map V;
    public static final Map W;
    public static final AtomicReference X;
    public static final String a = md2.class.getName().replace('.', '/');
    public static final String b = ce3.class.getName().replace('.', '/');
    public static final String c = sd3.class.getName().replace('.', '/');
    public static final String d = td3.class.getName().replace('.', '/');
    public static final String e = ud3.class.getName().replace('.', '/');
    public static final String f = vd3.class.getName().replace('.', '/');
    public static final String g = wd3.class.getName().replace('.', '/');
    public static final String h = xd3.class.getName().replace('.', '/');
    public static final String i = yd3.class.getName().replace('.', '/');
    public static final String j = zd3.class.getName().replace('.', '/');
    public static final String k = ae3.class.getName().replace('.', '/');
    public static final String l = pd3.class.getName().replace('.', '/');
    public static final String m = qd3.class.getName().replace('.', '/');
    public static final String n = rd3.class.getName().replace('.', '/');
    public static final String o = ri1.class.getName().replace('.', '/');
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;

    static {
        String strReplace = xf2.class.getName().replace('.', '/');
        p = strReplace;
        String strReplace2 = w63.class.getName().replace('.', '/');
        q = strReplace2;
        r = x63.class.getName().replace('.', '/');
        s = n63.class.getName().replace('.', '/');
        t = o63.class.getName().replace('.', '/');
        u = p63.class.getName().replace('.', '/');
        v = q63.class.getName().replace('.', '/');
        w = r63.class.getName().replace('.', '/');
        x = s63.class.getName().replace('.', '/');
        y = t63.class.getName().replace('.', '/');
        z = u63.class.getName().replace('.', '/');
        A = v63.class.getName().replace('.', '/');
        B = k63.class.getName().replace('.', '/');
        C = l63.class.getName().replace('.', '/');
        D = m63.class.getName().replace('.', '/');
        E = ou.class.getName().replace('.', '/');
        F = t90.class.getName().replace('.', '/');
        G = c55.class.getName().replace('.', '/');
        H = bo0.class.getName().replace('.', '/');
        String strReplace3 = be3.class.getName().replace('.', '/');
        I = strReplace3;
        String strReplace4 = ig2.class.getName().replace('.', '/');
        J = strReplace4;
        K = gm1.class.getName().replace('.', '/');
        String str = "L" + gm1.class.getName().replace('.', '/') + ';';
        L = str;
        M = "[" + str;
        String str2 = "L" + ri1.class.getName().replace('.', '/') + ';';
        N = str2;
        O = "[" + str2;
        P = "L" + strReplace + ';';
        Q = "L" + strReplace4 + ';';
        R = "L" + strReplace2 + ';';
        S = "L" + strReplace3 + ';';
        T = "L" + eg2.class.getName().replace('.', '/') + ';';
        HashMap map = new HashMap();
        U = map;
        HashMap map2 = new HashMap();
        V = map2;
        HashMap map3 = new HashMap();
        W = map3;
        map.put(new b0$a("com.alibaba.fastjson2.util.ParameterizedTypeImpl", "<init>", new String[]{"[Ljava.lang.reflect.Type;", "java.lang.reflect.Type", "java.lang.reflect.Type"}), new String[]{"actualTypeArguments", "ownerType", "rawType"});
        map.put(new b0$a("org.apache.commons.lang3.tuple.Triple", "of", new String[]{"java.lang.Object", "java.lang.Object", "java.lang.Object"}), new String[]{"left", "middle", "right"});
        map.put(new b0$a("org.apache.commons.lang3.tuple.MutableTriple", "<init>", new String[]{"java.lang.Object", "java.lang.Object", "java.lang.Object"}), new String[]{"left", "middle", "right"});
        map.put(new b0$a("org.javamoney.moneta.Money", "<init>", new String[]{"java.math.BigDecimal", "javax.money.CurrencyUnit", "javax.money.MonetaryContext"}), new String[]{"number", DeepLinkPresetEvent.UMEventParamCurrency, "monetaryContext"});
        map.put(new b0$a("org.javamoney.moneta.Money", "<init>", new String[]{"java.math.BigDecimal", "javax.money.CurrencyUnit"}), new String[]{"number", DeepLinkPresetEvent.UMEventParamCurrency});
        Class cls = Integer.TYPE;
        map2.put(cls, "I");
        Class cls2 = Void.TYPE;
        map2.put(cls2, "V");
        Class cls3 = Boolean.TYPE;
        map2.put(cls3, "Z");
        Class cls4 = Character.TYPE;
        map2.put(cls4, "C");
        Class cls5 = Byte.TYPE;
        map2.put(cls5, "B");
        Class cls6 = Short.TYPE;
        map2.put(cls6, "S");
        Class cls7 = Float.TYPE;
        map2.put(cls7, "F");
        Class cls8 = Long.TYPE;
        map2.put(cls8, "J");
        Class cls9 = Double.TYPE;
        map2.put(cls9, "D");
        map3.put(cls, "I");
        map3.put(cls2, "V");
        map3.put(cls3, "Z");
        map3.put(cls4, "C");
        map3.put(cls5, "B");
        map3.put(cls6, "S");
        map3.put(cls7, "F");
        map3.put(cls8, "J");
        map3.put(cls9, "D");
        Class[] clsArr = {String.class, List.class, Collection.class, w63.class, n63.class, o63.class, p63.class, q63.class, r63.class, s63.class, t63.class, u63.class, v63.class, k63.class, l63.class, m63.class, x63.class, ri1.class, xf2.class, u53.class, w53.class, v53.class, y53.class, ObjIntConsumer.class, ObjLongConsumer.class, x53.class, ObjDoubleConsumer.class, BiConsumer.class, md2.class, ce3.class, sd3.class, td3.class, ud3.class, vd3.class, wd3.class, xd3.class, yd3.class, zd3.class, ae3.class, pd3.class, qd3.class, rd3.class, gm1.class, pe2$a.class, ig2$a.class, wd2.class, eg2.class, gg2.class, Date.class, Supplier.class};
        for (int i2 = 0; i2 < 50; i2++) {
            Class cls10 = clsArr[i2];
            String strReplace5 = cls10.getName().replace('.', '/');
            W.put(cls10, strReplace5);
            V.put(cls10, "L" + strReplace5 + ';');
        }
        Map map4 = W;
        map4.put(ig2.class, J);
        Map map5 = V;
        map5.put(ig2.class, Q);
        map4.put(be3.class, I);
        map5.put(be3.class, S);
        map5.put(gm1[].class, M);
        map5.put(ri1[].class, O);
        X = new AtomicReference();
    }

    public static String a(Class cls) {
        String str = (String) V.get(cls);
        if (str != null) {
            return str;
        }
        if (cls.isArray()) {
            return "[" + a(cls.getComponentType());
        }
        String name = cls.getName();
        char[] cArr = (char[]) X.getAndSet(null);
        if (cArr == null) {
            cArr = new char[512];
        }
        cArr[0] = 'L';
        name.getChars(0, name.length(), cArr, 1);
        for (int i2 = 1; i2 < cArr.length; i2++) {
            if (cArr[i2] == '.') {
                cArr[i2] = '/';
            }
        }
        cArr[name.length() + 1] = ';';
        String str2 = new String(cArr, 0, name.length() + 2);
        gx3.a(X, (Object) null, cArr);
        return str2;
    }

    public static String[] b(AccessibleObject accessibleObject) {
        Class<?>[] parameterTypes;
        Class<?> declaringClass;
        int parameterCount;
        String name;
        Class<?> declaringClass2;
        int i2 = 1;
        if (accessibleObject instanceof Constructor) {
            Constructor constructor = (Constructor) accessibleObject;
            Class<?>[] parameterTypes2 = constructor.getParameterTypes();
            Class declaringClass3 = constructor.getDeclaringClass();
            if (declaringClass3 == DateTimeParseException.class) {
                int length = parameterTypes2.length;
                Class<?> cls = Integer.TYPE;
                if (length == 3) {
                    if (parameterTypes2[0] == String.class && parameterTypes2[1] == CharSequence.class && parameterTypes2[2] == cls) {
                        return new String[]{"message", "parsedString", "errorIndex"};
                    }
                } else if (parameterTypes2.length == 4 && parameterTypes2[0] == String.class && parameterTypes2[1] == CharSequence.class && parameterTypes2[2] == cls && parameterTypes2[3] == Throwable.class) {
                    return new String[]{"message", "parsedString", "errorIndex", "cause"};
                }
            }
            if (Throwable.class.isAssignableFrom(declaringClass3)) {
                int length2 = parameterTypes2.length;
                if (length2 == 1) {
                    Class<?> cls2 = parameterTypes2[0];
                    if (cls2 == String.class) {
                        return new String[]{"message"};
                    }
                    if (Throwable.class.isAssignableFrom(cls2)) {
                        return new String[]{"cause"};
                    }
                } else if (length2 == 2 && parameterTypes2[0] == String.class && Throwable.class.isAssignableFrom(parameterTypes2[1])) {
                    return new String[]{"message", "cause"};
                }
            }
        }
        if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            parameterTypes = method.getParameterTypes();
            name = method.getName();
            declaringClass = method.getDeclaringClass();
            parameterCount = method.getParameterCount();
        } else {
            Constructor constructor2 = (Constructor) accessibleObject;
            parameterTypes = constructor2.getParameterTypes();
            declaringClass = constructor2.getDeclaringClass();
            parameterCount = constructor2.getParameterCount();
            name = "<init>";
        }
        if (parameterTypes.length == 0) {
            return new String[parameterCount];
        }
        String[] strArr = (String[]) U.get(new b0$a(declaringClass.getName(), name, parameterTypes));
        if (strArr != null) {
            return strArr;
        }
        ClassLoader classLoader = declaringClass.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(declaringClass.getName().replace('.', '/') + ".class");
        if (resourceAsStream != null) {
            try {
                va0 va0Var = new va0(resourceAsStream);
                x45 x45Var = new x45(name, parameterTypes);
                va0Var.a(x45Var);
                String[] strArrB = x45Var.b();
                if (strArrB != null && strArrB.length == parameterCount - 1 && (declaringClass2 = declaringClass.getDeclaringClass()) != null && declaringClass2.equals(parameterTypes[0])) {
                    String[] strArr2 = new String[parameterCount];
                    strArr2[0] = "this$0";
                    System.arraycopy(strArrB, 0, strArr2, 1, strArrB.length);
                    strArrB = strArr2;
                }
                h52.a(resourceAsStream);
                return strArrB;
            } catch (IOException unused) {
                h52.a(resourceAsStream);
            } catch (Throwable th) {
                h52.a(resourceAsStream);
                throw th;
            }
        }
        String[] strArr3 = new String[parameterCount];
        if (parameterTypes[0] != declaringClass.getDeclaringClass() || Modifier.isStatic(declaringClass.getModifiers())) {
            i2 = 0;
        } else {
            strArr3[0] = "this.$0";
        }
        while (i2 < parameterCount) {
            strArr3[i2] = "arg" + i2;
            i2++;
        }
        return strArr3;
    }

    public static String c(Class cls) {
        String str = (String) W.get(cls);
        if (str != null) {
            return str;
        }
        if (!cls.isArray()) {
            return cls.getName().replace('.', '/');
        }
        return "[" + a(cls.getComponentType());
    }
}
