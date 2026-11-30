package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x83 {
    public static final boolean c;
    public static final x83 d;
    public static final Map e;
    public final AtomicInteger a = new AtomicInteger();
    public volatile Throwable b;

    static {
        c = (md2.p || md2.q) ? false : true;
        d = new x83();
        HashMap map = new HashMap();
        e = map;
        Class cls = Boolean.TYPE;
        map.put(cls, new x83$a(cls, u53.class));
        Class cls2 = Byte.TYPE;
        map.put(cls2, new x83$a(cls2, v53.class));
        Class cls3 = Short.TYPE;
        map.put(cls3, new x83$a(cls3, y53.class));
        Class cls4 = Integer.TYPE;
        map.put(cls4, new x83$a(cls4, ObjIntConsumer.class));
        Class cls5 = Long.TYPE;
        map.put(cls5, new x83$a(cls5, ObjLongConsumer.class));
        Class cls6 = Character.TYPE;
        map.put(cls6, new x83$a(cls6, w53.class));
        Class cls7 = Float.TYPE;
        map.put(cls7, new x83$a(cls7, x53.class));
        Class cls8 = Double.TYPE;
        map.put(cls8, new x83$a(cls8, ObjDoubleConsumer.class));
    }

    public static w63 S(hd3 hd3Var, Type type, Class cls, pi1 pi1Var) {
        w63 w63VarP;
        Class cls2;
        w63 w63Var;
        w63 w63VarA = pi1Var.a();
        if (w63VarA == null && Map.class.isAssignableFrom(cls) && ((cls2 = pi1Var.i) != null || pi1Var.j != null)) {
            w63 w63Var2 = null;
            if (cls2 != null) {
                try {
                    Constructor declaredConstructor = cls2.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    w63Var = (w63) declaredConstructor.newInstance(null);
                } catch (Exception unused) {
                    w63Var = null;
                }
            } else {
                w63Var = null;
            }
            Class cls3 = pi1Var.j;
            if (cls3 != null) {
                try {
                    Constructor declaredConstructor2 = cls3.getDeclaredConstructor(null);
                    declaredConstructor2.setAccessible(true);
                    w63Var2 = (w63) declaredConstructor2.newInstance(null);
                } catch (Exception unused2) {
                }
            }
            if (w63Var != null || w63Var2 != null) {
                w63 w63VarD = hc3.d(type, cls, pi1Var.e);
                if (w63VarD instanceof kc3) {
                    kc3 kc3Var = (kc3) w63VarD;
                    if (w63Var != null) {
                        kc3Var.k = w63Var;
                    }
                    if (w63Var2 != null) {
                        kc3Var.j = w63Var2;
                    }
                    return kc3Var;
                }
            }
        }
        if (w63VarA != null) {
            return w63VarA;
        }
        if (cls == Long.TYPE || cls == Long.class) {
            w63VarP = hd3Var.p(Long.class);
            if (w63VarP == ma3.c) {
                return w63VarA;
            }
        } else if (cls == BigDecimal.class) {
            w63VarP = hd3Var.p(BigDecimal.class);
            if (w63VarP == h93.e) {
                return w63VarA;
            }
        } else if (cls == BigInteger.class) {
            w63VarP = hd3Var.p(BigInteger.class);
            if (w63VarP == i93.c) {
                return w63VarA;
            }
        } else if (cls != Date.class || (w63VarP = hd3Var.p(Date.class)) == s93.p) {
            return w63VarA;
        }
        return w63VarP;
    }

    public static /* synthetic */ void a(x83 x83Var, pi1 pi1Var, hd3 hd3Var, Class cls, String str, Class cls2, ip ipVar, int i, Map map, Type type, Method method) {
        x83Var.getClass();
        pi1Var.b();
        hd3Var.l(pi1Var, cls, method);
        if (pi1Var.f) {
            return;
        }
        String name = method.getName();
        String str2 = pi1Var.a;
        if (str2 != null && !str2.isEmpty()) {
            name = pi1Var.a;
        } else if (name.length() > str.length() && name.startsWith(str)) {
            name = xp.y0(name, i);
        } else {
            if (method.getDeclaringClass() == Object.class || method.getReturnType() != cls2) {
                return;
            }
            if (method.getAnnotation(de2.class) == null && (ipVar.m & xf2$d.SupportSmartMatch.mask) == 0) {
                return;
            }
        }
        String str3 = name;
        if (method.getParameterCount() == 0) {
            ri1 ri1VarT = x83Var.t(cls2, cls2, str3, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, method.getGenericReturnType(), method.getReturnType(), method, null);
            ri1 ri1Var = (ri1) map.putIfAbsent(str3, ri1VarT);
            if (ri1Var == null || ri1Var.i(ri1VarT) <= 0) {
                return;
            }
            map.put(str3, ri1VarT);
            return;
        }
        Type type2 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        method.setAccessible(true);
        ri1 ri1VarT2 = x83Var.t(cls2, type, str3, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, type2, cls3, method, null);
        String str4 = str3;
        ri1 ri1Var2 = (ri1) map.putIfAbsent(str4, ri1VarT2);
        if (ri1Var2 != null && ri1Var2.i(ri1VarT2) > 0) {
            map.put(str4, ri1VarT2);
        }
        String[] strArr = pi1Var.g;
        if (strArr != null) {
            int i2 = 0;
            for (int length = strArr.length; i2 < length; length = length) {
                int i3 = i2;
                String str5 = strArr[i3];
                if (!str4.equals(str5)) {
                    map.putIfAbsent(str5, x83Var.t(cls2, type, str5, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, type2, cls3, method, null));
                }
                i2 = i3 + 1;
                str4 = str4;
                strArr = strArr;
            }
        }
    }

    public static /* synthetic */ void b(Object obj, Object obj2) {
        Map map = (Map) obj;
        for (Map$Entry map$Entry : ((Map) obj2).entrySet()) {
            map.put(map$Entry.getKey(), map$Entry.getValue());
        }
    }

    public static /* synthetic */ void c(x83 x83Var, pi1 pi1Var, long j, String str, Class cls, Type type, String str2, Map map, hd3 hd3Var, Field field) {
        x83Var.getClass();
        pi1Var.b();
        pi1Var.e = j | pi1Var.e | xf2$d.FieldBased.mask;
        pi1Var.b = str;
        x83Var.q(cls, type, str2, pi1Var, field, map, hd3Var);
    }

    public static /* synthetic */ void d(x83 x83Var, pi1 pi1Var, long j, String str, Class cls, Type type, String str2, Map map, hd3 hd3Var, ip ipVar, Field field) {
        x83Var.getClass();
        pi1Var.b();
        pi1Var.f = (field.getModifiers() & 1) == 0;
        pi1Var.e = j | pi1Var.e;
        pi1Var.b = str;
        x83Var.q(cls, type, str2, pi1Var, field, map, hd3Var);
        if (pi1Var.q) {
            String name = pi1Var.a;
            if (name == null || name.isEmpty()) {
                name = field.getName();
            }
            ipVar.a(name);
        }
    }

    public static /* synthetic */ void e(Class cls, hd3 hd3Var, Class cls2, String str, pi1 pi1Var, Method method) {
        if (method.getReturnType() != cls) {
            return;
        }
        pi1 pi1Var2 = new pi1();
        hd3Var.l(pi1Var2, cls2, method);
        String strZ = pi1Var2.a;
        if (strZ == null) {
            strZ = xp.Z(method, dz3.CamelCase.name());
        }
        if (pi1Var2.k == null || !str.equals(strZ)) {
            return;
        }
        pi1Var.k = pi1Var2.k;
    }

    public static /* synthetic */ Object f(Method method, Object obj) {
        try {
            return method.invoke(obj, null);
        } catch (Throwable th) {
            od2.a("create instance error", th);
            return null;
        }
    }

    public static /* synthetic */ void g(x83 x83Var, pi1 pi1Var, long j, String str, Class cls, Type type, String str2, String[] strArr, ip ipVar, Map map, hd3 hd3Var, Method method) {
        x83Var.getClass();
        pi1Var.b();
        pi1Var.e = j | pi1Var.e;
        pi1Var.b = str;
        x83Var.r(cls, type, str2, strArr, ipVar, pi1Var, method, map, hd3Var);
    }

    public static /* synthetic */ void h(x83 x83Var, pi1 pi1Var, long j, Class cls, Type type, String str, String[] strArr, ip ipVar, Map map, hd3 hd3Var, Method method) {
        x83Var.getClass();
        pi1Var.b();
        pi1Var.e = j | pi1Var.e;
        x83Var.r(cls, type, str, strArr, ipVar, pi1Var, method, map, hd3Var);
    }

    public Function A(Constructor constructor, String... strArr) {
        constructor.setAccessible(true);
        return new uj0(null, constructor, null, null, null, strArr);
    }

    public IntFunction B(Constructor constructor) {
        Class<?> declaringClass = constructor.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            return (IntFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.q, c55.G, methodHandles$LookupE.findConstructor(declaringClass, c55.E), MethodType.methodType(declaringClass, (Class<?>) Integer.TYPE)).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    public IntFunction C(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            MethodType methodType = MethodType.methodType(method.getReturnType(), (Class<?>) Integer.TYPE);
            return (IntFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.q, c55.G, methodHandles$LookupE.findStatic(declaringClass, method.getName(), methodType), methodType).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    public w63 D(Class cls) {
        return G(cls, cls, false, ce2.i());
    }

    public w63 E(Class cls, long j, Supplier supplier, Function function, ri1... ri1VarArr) {
        return F(cls, null, j, null, supplier, function, ri1VarArr);
    }

    public w63 F(Class cls, String str, long j, eg2 eg2Var, Supplier supplier, Function function, ri1... ri1VarArr) {
        if (cls != null) {
            int modifiers = cls.getModifiers();
            if (Modifier.isAbstract(modifiers) || Modifier.isInterface(modifiers)) {
                return new x63(cls, str, null, j, eg2Var, supplier, function, ri1VarArr);
            }
        }
        switch (ri1VarArr.length) {
            case 1:
                return new n63(cls, j, eg2Var, supplier, function, ri1VarArr[0]);
            case 2:
                return new o63(cls, j, eg2Var, supplier, function, ri1VarArr[0], ri1VarArr[1]);
            case 3:
                return new p63(cls, supplier, j, eg2Var, function, ri1VarArr[0], ri1VarArr[1], ri1VarArr[2]);
            case 4:
                return new q63(cls, j, eg2Var, supplier, function, ri1VarArr[0], ri1VarArr[1], ri1VarArr[2], ri1VarArr[3]);
            case 5:
                return new r63(cls, supplier, j, eg2Var, function, ri1VarArr[0], ri1VarArr[1], ri1VarArr[2], ri1VarArr[3], ri1VarArr[4]);
            case 6:
                return new s63(cls, supplier, j, eg2Var, function, ri1VarArr[0], ri1VarArr[1], ri1VarArr[2], ri1VarArr[3], ri1VarArr[4], ri1VarArr[5]);
            default:
                return new x63(cls, str, null, j, eg2Var, supplier, function, ri1VarArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0227  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:208:0x035e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [m83] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Constructor] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Class[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.function.BiFunction] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [eg2] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [xf2$a] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public w63 G(Class cls, Type type, boolean z, hd3 hd3Var) {
        boolean z2;
        boolean z3;
        w63 w63Var;
        Constructor constructor;
        ?? r2;
        ?? r9;
        String[] strArrB;
        ArrayList arrayList;
        int i;
        ?? A;
        ?? C;
        ?? O;
        Method method;
        Class cls2 = cls;
        ip ipVar = new ip();
        if (z) {
            ipVar.m |= xf2$d.FieldBased.mask;
        }
        Iterator it = hd3Var.i.iterator();
        while (it.hasNext()) {
            y63 annotationProcessor = ((ed3) it.next()).getAnnotationProcessor();
            if (annotationProcessor != null) {
                annotationProcessor.getBeanInfo(ipVar, cls2);
            }
        }
        Class cls3 = ipVar.w;
        w63 w63Var2 = null;
        int i2 = 1;
        if (cls3 != null && w63.class.isAssignableFrom(cls3)) {
            try {
                Constructor declaredConstructor = ipVar.w.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return (w63) declaredConstructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                od2.a("create deserializer error", e2);
                return null;
            }
        }
        if (z) {
            ipVar.m |= xf2$d.FieldBased.mask;
        }
        if (Enum.class.isAssignableFrom(cls2) && ((method = ipVar.k) == null || method.getParameterCount() == 1)) {
            return k(cls2, ipVar.k, hd3Var);
        }
        if (Throwable.class.isAssignableFrom(cls2)) {
            ipVar.m |= xf2$d.IgnoreSetNullValue.mask;
            z2 = false;
        } else {
            z2 = z;
        }
        boolean z4 = (z2 && cls2.isInterface()) ? false : z2;
        ri1[] ri1VarArrY = y(cls2, type, ipVar, z4, hd3Var);
        boolean z5 = z4;
        hd3 hd3Var2 = hd3Var;
        int i3 = 0;
        while (true) {
            if (i3 >= ri1VarArrY.length) {
                z3 = true;
                break;
            }
            if (!ri1VarArrY[i3].v()) {
                z3 = false;
                break;
            }
            i3++;
        }
        if (ipVar.i != null || ipVar.k != null) {
            return L(cls2, type, hd3Var2, ipVar);
        }
        if (ipVar.c != null) {
            return K(cls2, type, hd3Var2, ipVar);
        }
        ArrayList arrayList2 = new ArrayList();
        xp.u(cls2, new t83(arrayList2));
        if (Throwable.class.isAssignableFrom(cls2)) {
            return new f93(cls2, arrayList2, ri1VarArrY);
        }
        Class<?> declaringClass = cls2.getDeclaringClass();
        int i4 = -1;
        Constructor constructor2 = null;
        Constructor constructor3 = null;
        int i5 = 0;
        while (true) {
            if (i5 >= arrayList2.size()) {
                w63Var = w63Var2;
                constructor = constructor2;
                i5 = i4;
                break;
            }
            Constructor constructor4 = (Constructor) arrayList2.get(i5);
            if (constructor4.getParameterCount() == 0) {
                constructor3 = constructor4;
            }
            w63Var = w63Var2;
            if (declaringClass != null && constructor4.getParameterCount() == i2 && declaringClass.equals(constructor4.getParameterTypes()[0])) {
                constructor = constructor4;
                break;
            }
            if (constructor2 == null || constructor4.getParameterCount() == 0 || constructor2.getParameterCount() < constructor4.getParameterCount()) {
                i4 = i5;
                constructor2 = constructor4;
            }
            i5++;
            w63Var2 = w63Var;
            i2 = 1;
        }
        if (i5 != -1) {
            arrayList2.remove(i5);
        }
        if (constructor != null && constructor.getParameterCount() != 0 && ipVar.f == null) {
            boolean zI0 = xp.i0(cls2);
            constructor.setAccessible(true);
            String[] strArrX = ipVar.l;
            if (zI0 && strArrX == null) {
                strArrX = xp.X(cls2);
            }
            if (strArrX == null || strArrX.length == 0) {
                strArrB = b0.b(constructor);
                Parameter[] parameters = constructor.getParameters();
                pi1 pi1Var = new pi1();
                int i6 = 0;
                while (i6 < parameters.length && i6 < strArrB.length) {
                    pi1Var.b();
                    ArrayList arrayList3 = arrayList2;
                    hd3Var2.j(pi1Var, cls, constructor, i6, parameters[i6]);
                    pi1 pi1Var2 = pi1Var;
                    String str = pi1Var2.a;
                    if (str != null) {
                        strArrB[i6] = str;
                    }
                    i6++;
                    pi1Var = pi1Var2;
                    arrayList2 = arrayList3;
                    hd3Var2 = hd3Var;
                }
                cls2 = cls;
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                strArrB = strArrX;
            }
            if (constructor3 != null) {
                i = 0;
                for (String str2 : strArrB) {
                    if (str2 != null) {
                        for (ri1 ri1Var : ri1VarArrY) {
                            if (ri1Var != null && str2.equals(ri1Var.b)) {
                                i++;
                                break;
                            }
                        }
                    }
                }
            } else {
                i = 0;
            }
            if (!z5 && !Throwable.class.isAssignableFrom(cls2) && constructor3 == null && i != strArrB.length) {
                if (constructor.getParameterCount() == 1) {
                    pi1 pi1Var3 = new pi1();
                    hd3Var.j(pi1Var3, cls, constructor, 0, constructor.getParameters()[0]);
                    if ((pi1Var3.e & 281474976710656L) != 0) {
                        Type type2 = constructor.getGenericParameterTypes()[0];
                        Class<?> cls4 = constructor.getParameterTypes()[0];
                        String str3 = pi1Var3.p;
                        if (str3 == null || str3.isEmpty()) {
                            O = w63Var;
                        } else {
                            ie2 ie2VarN = td2.n(pi1Var3.p);
                            if (ie2VarN.isEmpty()) {
                                O = w63Var;
                            } else {
                                O = eg2.o(ie2VarN, cls4);
                            }
                        }
                        Object objApply = pi1Var3.n;
                        if (objApply != null && objApply.getClass() != cls4) {
                            Function functionT = ce2.i().t(objApply.getClass(), type2);
                            if (functionT == null) {
                                StringBuilder sb = new StringBuilder("illegal defaultValue : ");
                                sb.append(objApply);
                                mf2.a(sb, ", class ", cls4.getName());
                                return w63Var;
                            }
                            objApply = functionT.apply(objApply);
                        }
                        return new yc3(cls, type2, cls4, pi1Var3.e, pi1Var3.b, objApply, O, constructor, null, null);
                    }
                }
                if (z3 && ri1VarArrY.length != 0 && arrayList.isEmpty()) {
                    for (int i7 = 0; i7 < strArrB.length; i7++) {
                        String str4 = strArrB[i7];
                        for (ri1 ri1Var2 : ri1VarArrY) {
                            Field field = ri1Var2.h;
                            if (field != null && field.getName().equals(str4) && !ri1Var2.b.equals(str4)) {
                                strArrB[i7] = ri1Var2.b;
                                break;
                            }
                        }
                    }
                }
                if (!c) {
                    w63 w63Var3 = w63Var;
                    A = w63Var3;
                    C = w63Var3;
                } else if (constructor.getParameterCount() == 1) {
                    C = ri2.c(constructor);
                    A = w63Var;
                } else if (constructor.getParameterCount() == 2) {
                    A = ri2.a(constructor);
                    C = w63Var;
                } else {
                    w63 w63Var4 = w63Var;
                    A = w63Var4;
                    C = w63Var4;
                }
                ArrayList arrayList4 = arrayList;
                String[] strArr = strArrB;
                return new fd3(cls, ipVar.a, ipVar.b, ipVar.m, new uj0(arrayList4, constructor, C, A, null, strArrB), arrayList4, strArr, w(hd3Var, cls, type, constructor, constructor.getParameters(), strArr), ri1VarArrY, null, null);
            }
        }
        Class[] clsArr = ipVar.f;
        if (clsArr != null && clsArr.length != 0) {
            return J(cls, ipVar.a, clsArr, ipVar.g, ipVar.h, ri1VarArrY);
        }
        if (cls.isInterface()) {
            return new cd3(cls, null, null, 0L, null, null, ri1VarArrY);
        }
        w63 w63VarF = F(cls, ipVar.a, ipVar.m, eg2.o(td2.n(ipVar.y), cls), O(cls), null, ri1VarArrY);
        if (w63VarF instanceof m83) {
            ?? r1 = ipVar.C;
            if (r1 != 0) {
                r2 = w63Var;
                try {
                    ?? declaredConstructor2 = r1.getDeclaredConstructor(r2);
                    declaredConstructor2.setAccessible(true);
                    r9 = (xf2$a) declaredConstructor2.newInstance(r2);
                } catch (Exception unused) {
                    r9 = r2;
                }
                if (r9 != 0) {
                    ((m83) w63VarF).f(r9);
                }
            } else {
                r2 = w63Var;
            }
            r9 = r2;
            if (r9 != 0) {
                ((m83) w63VarF).f(r9);
            }
        }
        return w63VarF;
    }

    public w63 H(Class cls, Function function, ri1... ri1VarArr) {
        return new fd3(cls, null, null, 0L, function, null, null, ri1VarArr, null, null, null);
    }

    public w63 I(Constructor constructor, String... strArr) {
        Function functionA = A(constructor, strArr);
        Class declaringClass = constructor.getDeclaringClass();
        return H(declaringClass, functionA, w(ce2.i(), declaringClass, declaringClass, constructor, constructor.getParameters(), strArr));
    }

    public w63 J(Class cls, String str, Class[] clsArr, String[] strArr, Class cls2, ri1... ri1VarArr) {
        return new id3(cls, O(cls), str, clsArr, strArr, cls2, ri1VarArr);
    }

    public w63 K(Class cls, Type type, hd3 hd3Var, ip ipVar) {
        Method method = ipVar.d;
        Function functionI = method != null ? i(method) : null;
        Class cls2 = ipVar.c;
        String str = ipVar.e;
        if (str == null || str.isEmpty()) {
            str = "with";
        }
        String str2 = str;
        int length = str2.length();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xp.B0(cls2, false, new u83(this, new pi1(), hd3Var, cls, str2, cls2, ipVar, length, linkedHashMap, type));
        ri1[] ri1VarArr = new ri1[linkedHashMap.size()];
        linkedHashMap.values().toArray(ri1VarArr);
        Arrays.sort(ri1VarArr);
        return E(cls2, 0L, O(cls2), functionI, ri1VarArr);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    public w63 L(Class cls, Type type, hd3 hd3Var, ip ipVar) {
        Parameter[] parameters;
        Class declaringClass;
        String[] strArrB;
        long j;
        String[] strArr;
        Function functionL;
        ri1[] ri1VarArr;
        eg2 eg2VarO;
        IntFunction intFunctionC;
        ip ipVar2 = ipVar;
        pi1 pi1Var = new pi1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Constructor constructor = ipVar2.i;
        if (constructor != null) {
            parameters = constructor.getParameters();
            declaringClass = ipVar2.i.getDeclaringClass();
            strArrB = b0.b(ipVar2.i);
        } else {
            parameters = ipVar2.k.getParameters();
            declaringClass = ipVar2.k.getDeclaringClass();
            strArrB = b0.b(ipVar2.k);
        }
        Parameter[] parameterArr = parameters;
        Class cls2 = declaringClass;
        String[] strArr2 = strArrB;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= parameterArr.length) {
                j = 0;
                break;
            }
            pi1Var.b();
            Parameter parameter = parameterArr[i2];
            Constructor constructor2 = ipVar2.i;
            if (constructor2 != null) {
                hd3Var.j(pi1Var, cls, constructor2, i2, parameter);
            } else {
                hd3Var.m(pi1Var, cls, ipVar2.k, i2, parameter);
            }
            int i3 = i2;
            j = 0;
            if (parameterArr.length == 1 && (pi1Var.e & 281474976710656L) != 0) {
                break;
            }
            String name = pi1Var.a;
            if (name == null || name.isEmpty()) {
                String[] strArr3 = ipVar2.l;
                if (strArr3 != null && i3 < strArr3.length) {
                    name = strArr3[i3];
                }
                if (name == null || name.isEmpty()) {
                    name = parameter.getName();
                }
            }
            if (name == null || name.isEmpty()) {
                name = strArr2[i3];
            } else if (!name.startsWith("arg")) {
                strArr2[i3] = name;
            } else if (strArr2 != null && strArr2.length > i3) {
                name = strArr2[i3];
            }
            pi1 pi1Var2 = pi1Var;
            String str = name;
            Class type2 = parameter.getType();
            xp.b0(cls, new s83(type2, hd3Var, cls, str, pi1Var2));
            if (str == null || str.isEmpty()) {
                str = "arg" + i3;
            }
            String str2 = str;
            String[] strArr4 = strArr2;
            Type parameterizedType = parameter.getParameterizedType();
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            Parameter[] parameterArr2 = parameterArr;
            linkedHashMap2.put(str2, v(cls, type, str2, i3, pi1Var2.e, pi1Var2.b, parameterizedType, type2, str2, cls2, parameter, null, S(hd3Var, parameterizedType, type2, pi1Var2)));
            String[] strArr5 = pi1Var2.g;
            if (strArr5 != null) {
                int i4 = 0;
                for (int length = strArr5.length; i4 < length; length = length) {
                    String str3 = strArr5[i4];
                    if (!str2.equals(str3)) {
                        String str4 = str2;
                        str2 = str4;
                        linkedHashMap2.putIfAbsent(str3, u(cls, type, str3, i3, pi1Var2.e, pi1Var2.b, parameterizedType, type2, str4, cls2, parameter, null));
                    }
                    i4++;
                    strArr5 = strArr5;
                }
            }
            i2 = i3 + 1;
            pi1Var = pi1Var2;
            linkedHashMap = linkedHashMap2;
            parameterArr = parameterArr2;
            strArr2 = strArr4;
            ipVar2 = ipVar;
        }
        boolean[] zArr = null;
        functionR = null;
        functionR = null;
        functionR = null;
        functionR = null;
        Function functionR = null;
        if (parameterArr.length != 1 || (pi1Var.e & 281474976710656L) == j) {
            Constructor constructor3 = ipVar.i;
            if (constructor3 != null) {
                strArr = strArr2;
                functionL = z(constructor3, ipVar.j, strArr);
            } else {
                strArr = strArr2;
                functionL = l(ipVar.k, strArr);
            }
            ri1[] ri1VarArr2 = new ri1[linkedHashMap.size()];
            linkedHashMap.values().toArray(ri1VarArr2);
            Arrays.sort(ri1VarArr2);
            ri1[] ri1VarArrX = x(cls, type);
            Arrays.sort(ri1VarArrX);
            int i5 = 0;
            for (int i6 = 0; i6 < ri1VarArrX.length; i6++) {
                if (linkedHashMap.containsKey(ri1VarArrX[i6].b)) {
                    if (zArr == null) {
                        zArr = new boolean[ri1VarArrX.length];
                    }
                    zArr[i6] = true;
                    i5++;
                }
            }
            if (i5 > 0) {
                ri1[] ri1VarArr3 = new ri1[ri1VarArrX.length - i5];
                for (int i7 = 0; i7 < ri1VarArrX.length; i7++) {
                    if (!zArr[i7]) {
                        ri1VarArr3[i] = ri1VarArrX[i7];
                        i++;
                    }
                }
                ri1VarArr = ri1VarArr3;
            } else {
                ri1VarArr = ri1VarArrX;
            }
            return new fd3(cls, ipVar.a, ipVar.b, ipVar.m, functionL, null, strArr, ri1VarArr2, ri1VarArr, ipVar.f, ipVar.g);
        }
        Constructor constructor4 = ipVar.i;
        Type type3 = constructor4 == null ? ipVar.k.getGenericParameterTypes()[0] : constructor4.getGenericParameterTypes()[0];
        Constructor constructor5 = ipVar.i;
        Class<?> cls3 = constructor5 == null ? ipVar.k.getParameterTypes()[0] : constructor5.getParameterTypes()[0];
        String str5 = pi1Var.p;
        if (str5 == null || str5.isEmpty()) {
            eg2VarO = null;
        } else {
            ie2 ie2VarN = td2.n(pi1Var.p);
            if (ie2VarN.isEmpty()) {
                eg2VarO = null;
            } else {
                eg2VarO = eg2.o(ie2VarN, cls3);
            }
        }
        Object objApply = pi1Var.n;
        if (objApply != null && objApply.getClass() != cls3) {
            Function functionT = ce2.i().t(objApply.getClass(), type3);
            if (functionT == null) {
                StringBuilder sb = new StringBuilder("illegal defaultValue : ");
                sb.append(objApply);
                mf2.a(sb, ", class ", cls3.getName());
                return null;
            }
            objApply = functionT.apply(objApply);
        }
        i = (!c && (pi1Var.e & 18014398509481984L) == j && (ipVar.m & 18014398509481984L) == j) ? 0 : 1;
        if (objApply == null && i != 0) {
            if (cls3 == Integer.TYPE) {
                Constructor constructor6 = ipVar.i;
                if (constructor6 != null) {
                    intFunctionC = B(constructor6);
                } else {
                    Method method = ipVar.k;
                    intFunctionC = method != null ? C(method) : null;
                }
                if (intFunctionC != null) {
                    return zc3.a(cls, pi1Var.e, eg2VarO, intFunctionC);
                }
            } else if (cls3 == String.class) {
                Constructor constructor7 = ipVar.i;
                if (constructor7 != null) {
                    functionR = M(constructor7);
                } else {
                    Method method2 = ipVar.k;
                    if (method2 != null) {
                        functionR = N(method2);
                    }
                }
                if (functionR != null) {
                    return ad3.a(cls, pi1Var.e, eg2VarO, functionR);
                }
            }
        }
        if (i != 0 && !cls3.isPrimitive()) {
            Constructor constructor8 = ipVar.i;
            if (constructor8 != null) {
                functionR = Q(constructor8, cls3);
            } else {
                Method method3 = ipVar.k;
                if (method3 != null) {
                    functionR = R(method3, cls3);
                }
            }
        }
        return new yc3(cls, type3, cls3, pi1Var.e, pi1Var.b, objApply, eg2VarO, ipVar.i, ipVar.k, functionR);
    }

    public Function M(Constructor constructor) {
        Class<?> declaringClass = constructor.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, methodHandles$LookupE.findConstructor(declaringClass, c55.F), MethodType.methodType(declaringClass, (Class<?>) String.class)).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    public Function N(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            MethodType methodType = MethodType.methodType(method.getReturnType(), (Class<?>) String.class);
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, methodHandles$LookupE.findStatic(declaringClass, method.getName(), methodType), methodType).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    public Supplier O(Class cls) {
        if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return P(declaredConstructor, true);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Throwable th) {
            od2.a("get constructor error, class ".concat(cls.getName()), th);
            return null;
        }
    }

    public Supplier P(Constructor constructor, boolean z) {
        if (z & c) {
            Class<?> declaringClass = constructor.getDeclaringClass();
            MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
            try {
                if (constructor.getParameterCount() == 0) {
                    MethodHandle methodHandleFindConstructor = methodHandles$LookupE.findConstructor(declaringClass, c55.D);
                    MethodType methodType = c55.l;
                    MethodType methodType2 = c55.v;
                    return (Supplier) LambdaMetafactory.metafactory(methodHandles$LookupE, "get", methodType, methodType2, methodHandleFindConstructor, methodType2).getTarget().invokeExact();
                }
            } catch (Throwable th) {
                this.a.incrementAndGet();
                this.b = th;
            }
        }
        return new vj0(constructor);
    }

    public Function Q(Constructor constructor, Class cls) {
        Class<?> declaringClass = constructor.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, methodHandles$LookupE.findConstructor(declaringClass, MethodType.methodType((Class<?>) Void.TYPE, (Class<?>) cls)), MethodType.methodType(declaringClass, (Class<?>) cls)).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    public Function R(Method method, Class cls) {
        Class<?> declaringClass = method.getDeclaringClass();
        MethodHandles$Lookup methodHandles$LookupE = md2.e(declaringClass);
        try {
            MethodType methodType = MethodType.methodType(method.getReturnType(), (Class<?>) cls);
            return (Function) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, c55.w, methodHandles$LookupE.findStatic(declaringClass, method.getName(), methodType), methodType).getTarget().invokeExact();
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public Object T(Class cls, Class cls2, Method method) {
        MethodType methodType;
        MethodType methodType2;
        MethodType methodType3;
        MethodHandles$Lookup methodHandles$LookupE = md2.e(cls);
        Class<?> returnType = method.getReturnType();
        x83$a x83_a = (x83$a) e.get(cls2);
        Class<?> cls3 = Void.TYPE;
        try {
            if (x83_a != null) {
                methodType = x83_a.b;
                methodType2 = x83_a.d;
                if (returnType == cls3) {
                    methodType3 = x83_a.c;
                }
                if (methodType3 == null) {
                    methodType3 = MethodType.methodType(returnType, (Class<?>) cls2);
                }
                return (Object) LambdaMetafactory.metafactory(methodHandles$LookupE, "accept", methodType2, methodType, methodHandles$LookupE.findVirtual(cls, method.getName(), methodType3), MethodType.methodType(cls3, cls, cls2)).getTarget().invoke();
            }
            methodType = c55.u;
            methodType2 = c55.t;
            return (Object) LambdaMetafactory.metafactory(methodHandles$LookupE, "accept", methodType2, methodType, methodHandles$LookupE.findVirtual(cls, method.getName(), methodType3), MethodType.methodType(cls3, cls, cls2)).getTarget().invoke();
        } catch (Throwable th) {
            od2.a("create fieldReader error", th);
            return null;
        }
        methodType3 = null;
        if (methodType3 == null) {
            methodType3 = MethodType.methodType(returnType, (Class<?>) cls2);
        }
    }

    public Function i(Method method) {
        try {
            return j(method);
        } catch (Throwable th) {
            this.a.incrementAndGet();
            this.b = th;
            method.setAccessible(true);
            return new v83(method);
        }
    }

    public Function j(Method method) {
        MethodHandles$Lookup methodHandles$LookupE = md2.e(method.getDeclaringClass());
        try {
            MethodHandle methodHandleFindVirtual = methodHandles$LookupE.findVirtual(method.getDeclaringClass(), method.getName(), MethodType.methodType(method.getReturnType()));
            MethodType methodTypeType = methodHandleFindVirtual.type();
            return (Function) (Object) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", c55.m, methodTypeType.erase(), methodHandleFindVirtual, methodTypeType).getTarget().invoke();
        } catch (Throwable th) {
            od2.a("create fieldReader error", th);
            return null;
        }
    }

    public w63 k(Class cls, Method method, hd3 hd3Var) throws NoSuchMethodException {
        Class clsA;
        pi1 pi1Var = new pi1();
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; enumArr != null && i < enumArr.length; i++) {
            Enum r3 = enumArr[i];
            String strName = r3.name();
            linkedHashMap.put(Long.valueOf(wq1.a(strName)), r3);
            try {
                pi1Var.b();
                hd3Var.k(pi1Var, cls, cls.getField(strName));
                String str = pi1Var.a;
                if (str != null && !str.isEmpty() && !str.equals(strName)) {
                    linkedHashMap.putIfAbsent(Long.valueOf(wq1.a(str)), r3);
                }
                String[] strArr = pi1Var.g;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (str2 != null && !str2.isEmpty()) {
                            linkedHashMap.putIfAbsent(Long.valueOf(wq1.a(str2)), r3);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        for (int i2 = 0; enumArr != null && i2 < enumArr.length; i2++) {
            Enum r2 = enumArr[i2];
            linkedHashMap.putIfAbsent(Long.valueOf(wq1.b(r2.name())), r2);
        }
        int size = linkedHashMap.size();
        long[] jArr = new long[size];
        Iterator it = linkedHashMap.keySet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        Arrays.sort(jArr);
        Member memberM = xp.M(cls, hd3Var);
        if (memberM == null && hd3Var.i.size() > 0 && (clsA = hd3Var.a(cls)) != null) {
            Member memberM2 = xp.M(clsA, hd3Var);
            if (memberM2 instanceof Field) {
                try {
                    memberM = cls.getField(memberM2.getName());
                } catch (NoSuchFieldException | NoSuchMethodException unused2) {
                }
            } else if (memberM2 instanceof Method) {
                memberM = cls.getMethod(memberM2.getName(), null);
            }
        }
        Member member = memberM;
        Enum[] enumArr2 = new Enum[size];
        for (int i4 = 0; i4 < size; i4++) {
            enumArr2[i4] = (Enum) linkedHashMap.get(Long.valueOf(jArr[i4]));
        }
        if (method == null && member == null && enumArr != null && enumArr.length == 2) {
            Enum r13 = enumArr[0];
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                if (enumArr2[i6] == r13) {
                    i5++;
                }
            }
            if (i5 == 2) {
                return new w93(cls, enumArr2, enumArr, jArr);
            }
        }
        return new x93(cls, method, member, enumArr2, enumArr, jArr);
    }

    public Function l(Method method, String... strArr) {
        method.setAccessible(true);
        return new gh1(method, strArr);
    }

    public ri1 m(Class cls, String str, Type type, Class cls2, Method method) {
        return t(cls, cls, str, 0, 0L, null, null, null, null, type, cls2, method, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    public ri1 n(Class cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Field field, w63 w63Var) {
        eg2 eg2VarO;
        Type typeO;
        Class clsN;
        Object objApply = obj;
        Type type3 = null;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionT = ce2.i().t(objApply.getClass(), type2);
            if (functionT == null) {
                StringBuilder sb = new StringBuilder("illegal defaultValue : ");
                sb.append(objApply);
                mf2.a(sb, ", class ", cls2.getName());
                return null;
            }
            objApply = functionT.apply(objApply);
        }
        Object obj2 = objApply;
        if (str3 == null || str3.isEmpty()) {
            eg2VarO = null;
        } else {
            ie2 ie2VarN = td2.n(str3);
            if (ie2VarN.isEmpty()) {
                eg2VarO = null;
            } else {
                eg2VarO = eg2.o(ie2VarN, cls2);
            }
        }
        if (field != null) {
            String name = cls.getName();
            if (!name.startsWith("java.lang") && !name.startsWith("java.time")) {
                field.setAccessible(true);
            }
        }
        if (w63Var != null) {
            ul1 ul1Var = new ul1(str, type2, cls2, i, j | 2251799813685248L, str2, obj2, eg2VarO, field);
            ul1Var.w = w63Var;
            return ul1Var;
        }
        eg2 eg2Var = eg2VarO;
        if (cls2 == Integer.TYPE) {
            return new uk1(str, cls2, i, str2, (Integer) obj2, eg2Var, field);
        }
        if (cls2 == Integer.class) {
            return new pk1(str, cls2, i, j, str2, (Integer) obj2, eg2Var, field);
        }
        if (cls2 == Long.TYPE) {
            return new cl1(str, cls2, i, j, str2, (Long) obj2, eg2Var, field);
        }
        if (cls2 == Long.class) {
            return new xk1(str, cls2, i, j, str2, (Long) obj2, eg2Var, field);
        }
        if (cls2 == Short.TYPE) {
            return new mk1(str, cls2, i, j, str2, (Short) obj2, eg2Var, field);
        }
        if (cls2 == Short.class) {
            return new ik1(str, cls2, i, j, str2, (Short) obj2, eg2Var, field);
        }
        if (cls2 == Boolean.TYPE) {
            return new mj1(str, i, j, str2, (Boolean) obj2, eg2Var, field);
        }
        if (cls2 == Boolean.class) {
            return new ij1(str, cls2, i, j, str2, (Boolean) obj2, eg2Var, field);
        }
        if (cls2 == Byte.TYPE) {
            return new jl1(str, cls2, i, j, str2, (Byte) obj2, eg2Var, field);
        }
        if (cls2 == Byte.class) {
            return new fl1(str, cls2, i, j, str2, (Byte) obj2, eg2Var, field);
        }
        if (cls2 == Float.TYPE) {
            return new ek1(str, cls2, i, j, str2, (Float) obj2, eg2Var, field);
        }
        if (cls2 == Float.class) {
            return new bk1(str, cls2, i, j, str2, (Float) obj2, eg2Var, field);
        }
        if (cls2 == Double.TYPE) {
            return new yj1(str, cls2, i, j, str2, (Double) obj2, eg2Var, field);
        }
        if (cls2 == Double.class) {
            return new vj1(str, cls2, i, j, str2, (Double) obj2, eg2Var, field);
        }
        if (cls2 == Character.TYPE) {
            return new oj1(str, i, j, str2, (Character) obj2, eg2Var, field);
        }
        if (cls2 == BigDecimal.class) {
            return new cj1(str, cls2, i, j, str2, (BigDecimal) obj2, eg2Var, field);
        }
        if (cls2 == BigInteger.class) {
            return new fj1(str, cls2, i, j, str2, (BigInteger) obj2, eg2Var, field);
        }
        if (cls2 == String.class) {
            return new am1(str, cls2, i, j, str2, (String) obj2, eg2Var, field);
        }
        if (cls2 == Date.class) {
            return new tj1(str, type2, cls2, i, j, str2, locale, obj2, eg2Var, field, null, null);
        }
        if (cls2 == AtomicBoolean.class) {
            return new ti1(str, cls2, i, str2, (AtomicBoolean) obj2, eg2Var, field);
        }
        if (cls2 == AtomicReference.class) {
            return new aj1(str, type2, cls2, i, str2, eg2Var, field);
        }
        if (type2 instanceof Class) {
            typeO = null;
            clsN = null;
        } else {
            typeO = xp.O(z45.b(type), cls, field, type2);
            clsN = c55.n(typeO);
        }
        boolean zIsFinal = Modifier.isFinal(field.getModifiers());
        if (Collection.class.isAssignableFrom(cls2)) {
            if (typeO instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) typeO).getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type4 = actualTypeArguments[0];
                    Type type5 = typeO;
                    Class clsN2 = c55.n(type4);
                    if (clsN2 != String.class) {
                        return new nl1(str, type5, clsN, type4, clsN2, i, j, str2, locale, (Collection) obj2, eg2Var, field);
                    }
                    if (zIsFinal) {
                        return (j & xf2$d.FieldBased.mask) != 0 ? new nl1(str, type5, clsN, String.class, String.class, i, j, str2, locale, null, eg2Var, field) : new qj1(str, type5, clsN, i, j, str2, eg2Var, field);
                    }
                    return new nl1(str, type5, clsN, String.class, String.class, i, j, str2, locale, null, eg2Var, field);
                }
            }
            if (type2 instanceof ParameterizedType) {
                Type[] actualTypeArguments2 = ((ParameterizedType) type2).getActualTypeArguments();
                if (actualTypeArguments2.length > 0) {
                    type3 = actualTypeArguments2[0];
                }
            }
            if (type3 == null) {
                type3 = Object.class;
            }
            Type type6 = type3;
            return new nl1(str, type2, cls2, type6, c55.j(type6), i, j, str2, locale, (Collection) obj2, eg2Var, field);
        }
        Type type7 = typeO;
        Class cls3 = clsN;
        if (Map.class.isAssignableFrom(cls2) && (type7 instanceof ParameterizedType) && ((ParameterizedType) type7).getActualTypeArguments().length == 2 && zIsFinal && (j & xf2$d.FieldBased.mask) == 0) {
            return new ql1(str, type7, cls3, i, j, str2, eg2Var, field);
        }
        if (zIsFinal) {
            if (cls2 == int[].class) {
                return new tk1(str, cls2, i, j, str2, (int[]) obj2, eg2Var, field);
            }
            if (cls2 == long[].class) {
                return new bl1(str, cls2, i, j, str2, (long[]) obj2, eg2Var, field);
            }
        }
        if (cls3 != null) {
            return ((j & 562949953421312L) == 0 || !Map.class.isAssignableFrom(cls3)) ? new ul1(str, type7, cls2, i, j, str2, obj2, eg2Var, field) : new ql1(str, type7, cls2, i, j, str2, eg2Var, field);
        }
        if (cls2 == LocalDateTime.class) {
            return new pl1(str, type2, cls2, i, j, str2, locale, obj2, eg2Var, field, null, null);
        }
        if (cls2 == ZonedDateTime.class) {
            return new em1(str, type2, cls2, i, j, str2, locale, obj2, eg2Var, field, null, null);
        }
        return cls2 == Instant.class ? new hk1(str, type2, cls2, i, j, str2, locale, obj2, eg2Var, field, null, null) : new ul1(str, type2, cls2, i, j, str2, obj2, eg2Var, field);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0217  */
    /* JADX WARN: Multi-variable type inference failed */
    public ri1 o(Class cls, Type type, String str, Type type2, Class cls2, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, BiConsumer biConsumer, w63 w63Var) {
        Method method2;
        Class clsN;
        Type type3;
        Class cls3;
        if (w63Var != null) {
            tl1 tl1Var = new tl1(str, type2, cls2, i, j | 2251799813685248L, str2, locale, obj, eg2Var, method, null, biConsumer);
            tl1Var.w = w63Var;
            return tl1Var;
        }
        if (cls2 == Integer.class) {
            return new qk1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Long.class) {
            return new yk1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == String.class) {
            return new bm1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Boolean.class) {
            return new jj1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Short.class) {
            return new jk1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Byte.class) {
            return new gl1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == BigDecimal.class) {
            return new dj1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == BigInteger.class) {
            return new gj1(str, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Float.class) {
            return new ck1(str, cls2, i, j, str2, locale, (Float) obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Double.class) {
            return new wj1(str, cls2, i, j, str2, locale, (Double) obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Number.class) {
            return new sl1(str, cls2, i, j, str2, locale, (Number) obj, eg2Var, method, biConsumer);
        }
        if (cls2 == Date.class) {
            return new tj1(str, type2, cls2, i, j, str2, locale, obj, eg2Var, null, method, biConsumer);
        }
        Type typeO = null;
        if (type2 instanceof Class) {
            method2 = method;
            clsN = null;
        } else {
            method2 = method;
            typeO = xp.O(type != null ? z45.b(type) : null, cls, method2, type2);
            clsN = c55.n(typeO);
        }
        if (cls2 != List.class && cls2 != ArrayList.class) {
            return typeO != null ? new vl1(str, typeO, cls2, i, j, str2, locale, obj, eg2Var, method2, biConsumer, null) : new vl1(str, type2, cls2, i, j, str2, locale, obj, eg2Var, method, biConsumer, null);
        }
        Type type4 = typeO;
        if (type4 instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type4).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type5 = actualTypeArguments[0];
                Class clsN2 = c55.n(type5);
                if (clsN2 == String.class) {
                    return new ml1(str, type4, clsN, String.class, String.class, i, j, str2, locale, obj, eg2Var, method, null, biConsumer);
                }
                type3 = type5;
                cls3 = clsN2;
            } else {
                type3 = Object.class;
                cls3 = type3;
            }
        } else {
            type3 = Object.class;
            cls3 = type3;
        }
        return new ml1(str, type4, clsN, type3, cls3, i, j, str2, locale, obj, eg2Var, method, null, biConsumer);
    }

    public ri1 p(String str, Type type, Class cls, Method method, BiConsumer biConsumer) {
        return o(null, null, str, type, cls, 0, 0L, null, null, null, null, method, biConsumer, null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1 A[ORIG_RETURN, RETURN] */
    public void q(Class cls, Type type, String str, pi1 pi1Var, Field field, Map map, hd3 hd3Var) {
        String name;
        String strB;
        Type genericType;
        Class<?> type2;
        String str2;
        String str3;
        ri1 ri1VarN;
        String str4;
        ri1 ri1Var;
        String[] strArr;
        int length;
        int i;
        String str5;
        hd3Var.k(pi1Var, cls, field);
        if (!pi1Var.f || ((pi1Var.e & 562949953421312L) != 0 && Map.class.isAssignableFrom(field.getType()))) {
            String str6 = pi1Var.a;
            if (str6 == null || str6.isEmpty()) {
                name = field.getName();
                if (str != null) {
                    strB = xp.B(name, str);
                }
                genericType = field.getGenericType();
                type2 = field.getType();
                w63 w63VarS = S(hd3Var, genericType, type2, pi1Var);
                str2 = pi1Var.p;
                if (pi1Var.q && str2 == null) {
                    str2 = "{\"required\":true}";
                }
                str3 = str2;
                ri1VarN = n(cls, type, name, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, str3, genericType, type2, field, w63VarS);
                str4 = name;
                ri1Var = (ri1) map.putIfAbsent(str4, ri1VarN);
                if (ri1Var != null && ri1VarN.i(ri1Var) > 0) {
                    map.put(str4, ri1VarN);
                }
                strArr = pi1Var.g;
                if (strArr != null) {
                    i = 0;
                    for (length = strArr.length; i < length; length = length) {
                        str5 = strArr[i];
                        if (str4.equals(str5)) {
                            map.putIfAbsent(str5, n(cls, type, str5, pi1Var.d, pi1Var.e, null, pi1Var.o, pi1Var.n, str3, genericType, type2, field, null));
                        }
                        i++;
                        str4 = str4;
                    }
                }
            }
            strB = pi1Var.a;
            name = strB;
            genericType = field.getGenericType();
            type2 = field.getType();
            w63 w63VarS2 = S(hd3Var, genericType, type2, pi1Var);
            str2 = pi1Var.p;
            if (pi1Var.q) {
                str2 = "{\"required\":true}";
            }
            str3 = str2;
            ri1VarN = n(cls, type, name, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, str3, genericType, type2, field, w63VarS2);
            str4 = name;
            ri1Var = (ri1) map.putIfAbsent(str4, ri1VarN);
            if (ri1Var != null) {
                map.put(str4, ri1VarN);
            }
            strArr = pi1Var.g;
            if (strArr != null) {
                i = 0;
                while (i < length) {
                    str5 = strArr[i];
                    if (str4.equals(str5)) {
                        map.putIfAbsent(str5, n(cls, type, str5, pi1Var.d, pi1Var.e, null, pi1Var.o, pi1Var.n, str3, genericType, type2, field, null));
                    }
                    i++;
                    str4 = str4;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b0  */
    public void r(Class cls, Type type, String str, String[] strArr, ip ipVar, pi1 pi1Var, Method method, Map map, hd3 hd3Var) {
        String strZ0;
        char cCharAt;
        x83 x83Var;
        int i;
        ri1 ri1VarS;
        String str2;
        Map map2;
        ri1 ri1Var;
        pi1 pi1Var2;
        String[] strArr2;
        int length;
        int i2;
        int i3;
        String str3;
        int i4;
        int i5;
        Map map3;
        hd3Var.l(pi1Var, cls, method);
        if (pi1Var.f) {
            return;
        }
        String str4 = pi1Var.a;
        if (str4 == null || str4.isEmpty()) {
            String name = method.getName();
            strZ0 = name.startsWith("set") ? xp.z0(name, str) : xp.Z(method, str);
            int length2 = strZ0.length();
            char cCharAt2 = length2 > 0 ? strZ0.charAt(0) : (char) 0;
            if ((length2 == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length2 > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strZ0.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = strZ0.toCharArray();
                if (length2 == 1) {
                    charArray[0] = (char) (charArray[0] - ' ');
                } else {
                    charArray[0] = (char) (charArray[0] + ' ');
                }
                Field fieldJ = xp.J(cls, new String(charArray));
                if (fieldJ != null) {
                    if (Modifier.isPublic(fieldJ.getModifiers())) {
                        strZ0 = fieldJ.getName();
                    } else if (length2 == 1) {
                        pi1Var.g = new String[]{strZ0};
                        strZ0 = fieldJ.getName();
                    }
                }
            }
        } else {
            strZ0 = pi1Var.a;
        }
        String str5 = strZ0;
        if (strArr != null && strArr.length > 0) {
            int i6 = 0;
            while (true) {
                if (i6 >= strArr.length) {
                    if (pi1Var.d != 0) {
                        break;
                    }
                    pi1Var.d = strArr.length;
                    break;
                } else {
                    if (str5.equals(strArr[i6])) {
                        pi1Var.d = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        int parameterCount = method.getParameterCount();
        if (parameterCount == 0) {
            ri1 ri1VarT = t(cls, type, str5, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, method.getGenericReturnType(), method.getReturnType(), method, pi1Var.a());
            ri1 ri1Var2 = (ri1) map.putIfAbsent(str5, ri1VarT);
            if (ri1Var2 == null || ri1Var2.i(ri1VarT) <= 0) {
                return;
            }
            map.put(str5, ri1VarT);
            return;
        }
        if (parameterCount == 2) {
            Class<?> cls2 = method.getParameterTypes()[1];
            Type type2 = method.getGenericParameterTypes()[1];
            method.setAccessible(true);
            si1 si1Var = new si1(type2, cls2, pi1Var.d, pi1Var.e, pi1Var.b, null, method);
            map.put(si1Var.b, si1Var);
            return;
        }
        Type type3 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        if (c55.q(cls3)) {
            return;
        }
        w63 w63VarS = S(hd3Var, type3, cls3, pi1Var);
        long j = pi1Var.e;
        if ((18014398509481984L & j) != 0) {
            try {
                try {
                    i = 0;
                    x83Var = this;
                    try {
                        ri1VarS = x83Var.s(cls, type, str5, pi1Var.d, j, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, type3, cls3, method, w63VarS);
                    } catch (Throwable th) {
                        th = th;
                        x83Var.a.incrementAndGet();
                        x83Var.b = th;
                        ri1VarS = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = 0;
                    x83Var = this;
                }
            } catch (Throwable th3) {
                th = th3;
                x83Var = this;
                i = 0;
            }
            if (ri1VarS == null) {
                ri1VarS = x83Var.t(cls, type, str5, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, type3, cls3, method, w63VarS);
            }
            str2 = str5;
            map2 = map;
            ri1Var = (ri1) map2.putIfAbsent(str2, ri1VarS);
            if (ri1Var != null && ri1Var.i(ri1VarS) > 0) {
                map2.put(str2, ri1VarS);
            }
            pi1Var2 = pi1Var;
            strArr2 = pi1Var2.g;
            if (strArr2 != null) {
                length = strArr2.length;
                i2 = i;
                while (i2 < length) {
                    i3 = length;
                    str3 = strArr2[i2];
                    if (str2.equals(str3)) {
                        map3 = map2;
                        i5 = i2;
                        i4 = i3;
                    } else {
                        i4 = i3;
                        i5 = i2;
                        map3 = map;
                        map3.putIfAbsent(str3, t(cls, type, str3, pi1Var2.d, pi1Var2.e, pi1Var2.b, pi1Var2.o, pi1Var2.n, pi1Var2.p, type3, cls3, method, w63VarS));
                    }
                    i2 = i5 + 1;
                    pi1Var2 = pi1Var;
                    map2 = map3;
                    str2 = str2;
                    length = i4;
                }
            }
        }
        x83Var = this;
        i = 0;
        ri1VarS = null;
        if (ri1VarS == null) {
            ri1VarS = x83Var.t(cls, type, str5, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.o, pi1Var.n, pi1Var.p, type3, cls3, method, w63VarS);
        }
        str2 = str5;
        map2 = map;
        ri1Var = (ri1) map2.putIfAbsent(str2, ri1VarS);
        if (ri1Var != null) {
            map2.put(str2, ri1VarS);
        }
        pi1Var2 = pi1Var;
        strArr2 = pi1Var2.g;
        if (strArr2 != null) {
            length = strArr2.length;
            i2 = i;
            while (i2 < length) {
                i3 = length;
                str3 = strArr2[i2];
                if (str2.equals(str3)) {
                    map3 = map2;
                    i5 = i2;
                    i4 = i3;
                } else {
                    i4 = i3;
                    i5 = i2;
                    map3 = map;
                    map3.putIfAbsent(str3, t(cls, type, str3, pi1Var2.d, pi1Var2.e, pi1Var2.b, pi1Var2.o, pi1Var2.n, pi1Var2.p, type3, cls3, method, w63VarS));
                }
                i2 = i5 + 1;
                pi1Var2 = pi1Var;
                map2 = map3;
                str2 = str2;
                length = i4;
            }
        }
    }

    public ri1 s(Class cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Method method, w63 w63Var) {
        Object objApply = obj;
        eg2 eg2VarO = null;
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionT = ce2.i().t(objApply.getClass(), type2);
            if (functionT == null) {
                StringBuilder sb = new StringBuilder("illegal defaultValue : ");
                sb.append(objApply);
                mf2.a(sb, ", class ", cls2.getName());
                return null;
            }
            objApply = functionT.apply(objApply);
        }
        Object obj2 = objApply;
        if (str3 != null && !str3.isEmpty()) {
            ie2 ie2VarN = td2.n(str3);
            if (!ie2VarN.isEmpty()) {
                eg2VarO = eg2.o(ie2VarN, cls2);
            }
        }
        eg2 eg2Var = eg2VarO;
        if (w63Var != null) {
            return o(cls, type, str, type2, cls2, i, j, str2, locale, obj2, eg2Var, method, (BiConsumer) T(cls, cls2, method), w63Var);
        }
        if (type2 == Boolean.TYPE) {
            ch5.a(T(cls, cls2, method));
            return new lj1(str, i, eg2Var, method, null);
        }
        if (type2 == Byte.TYPE) {
            ch5.a(T(cls, cls2, method));
            return new kl1(str, i, eg2Var, method, null);
        }
        if (type2 == Short.TYPE) {
            ch5.a(T(cls, cls2, method));
            return new nk1(str, i, j, str2, locale, (Short) obj2, eg2Var, method, null);
        }
        if (type2 == Integer.TYPE) {
            return new vk1(str, i, (Integer) obj2, eg2Var, method, (ObjIntConsumer) T(cls, cls2, method));
        }
        if (type2 == Long.TYPE) {
            return new dl1(str, i, (Long) obj2, eg2Var, method, (ObjLongConsumer) T(cls, cls2, method));
        }
        if (type2 == Character.TYPE) {
            ch5.a(T(cls, cls2, method));
            return new pj1(str, i, str2, (Character) obj2, eg2Var, method, null);
        }
        if (type2 == Float.TYPE) {
            ch5.a(T(cls, cls2, method));
            return new fk1(str, i, (Float) obj2, eg2Var, method, null);
        }
        if (type2 != Double.TYPE) {
            return o(cls, type, str, type2, cls2, i, j, str2, locale, obj2, eg2Var, method, (BiConsumer) T(cls, cls2, method), null);
        }
        return new zj1(str, i, (Double) obj2, eg2Var, method, (ObjDoubleConsumer) T(cls, cls2, method));
    }

    /* JADX WARN: Code duplicated, block: B:187:0x0433  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    public ri1 t(Class cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Method method, w63 w63Var) {
        eg2 eg2VarO;
        Type typeO;
        Class clsN;
        Field field;
        Field fieldJ;
        Field fieldJ2;
        Object objApply = obj;
        if (method != null) {
            method.setAccessible(true);
        }
        if (objApply != null && objApply.getClass() != cls2) {
            Function functionT = ce2.i().t(objApply.getClass(), type2);
            if (functionT == null) {
                StringBuilder sb = new StringBuilder("illegal defaultValue : ");
                sb.append(objApply);
                mf2.a(sb, ", class ", cls2.getName());
                return null;
            }
            objApply = functionT.apply(objApply);
        }
        Object obj2 = objApply;
        if (str3 == null || str3.isEmpty()) {
            eg2VarO = null;
        } else {
            ie2 ie2VarN = td2.n(str3);
            if (ie2VarN.isEmpty()) {
                eg2VarO = null;
            } else {
                eg2VarO = eg2.o(ie2VarN, cls2);
            }
        }
        if (w63Var != null) {
            tl1 tl1Var = new tl1(str, type2, cls2, i, j | 2251799813685248L, str2, locale, obj2, eg2VarO, method, null, null);
            tl1Var.w = w63Var;
            return tl1Var;
        }
        if (type2 == Boolean.TYPE) {
            return new nj1(str, i, j, str2, (Boolean) obj2, eg2VarO, method);
        }
        if (type2 == Boolean.class) {
            return new kj1(str, type2, cls2, i, j, str2, locale, (Boolean) obj2, eg2VarO, method);
        }
        if (type2 == Byte.TYPE) {
            return new ll1(str, type2, cls2, i, j, str2, locale, (Byte) obj2, eg2VarO, method);
        }
        if (type2 == Short.TYPE) {
            return new ok1(str, type2, cls2, i, j, str2, locale, (Short) obj2, eg2VarO, method);
        }
        if (type2 == Integer.TYPE) {
            return new wk1(str, type2, cls2, i, j, str2, (Integer) obj2, eg2VarO, method);
        }
        if (type2 == Long.TYPE) {
            return new el1(str, type2, cls2, i, j, str2, locale, (Long) obj2, eg2VarO, method);
        }
        if (type2 == Float.TYPE) {
            return new gk1(str, type2, cls2, i, j, str2, locale, (Float) obj2, eg2VarO, method);
        }
        if (type2 == Double.TYPE) {
            return new ak1(str, type2, cls2, i, j, str2, locale, (Double) obj2, eg2VarO, method);
        }
        if (type2 == Byte.class) {
            return new hl1(str, type2, cls2, i, j, str2, locale, (Byte) obj2, eg2VarO, method);
        }
        if (type2 == Short.class) {
            return new kk1(str, type2, cls2, i, j, str2, locale, (Short) obj2, eg2VarO, method);
        }
        if (type2 == Integer.class) {
            return new rk1(str, i, j, str2, locale, (Integer) obj2, eg2VarO, method);
        }
        if (type2 == Long.class) {
            return new zk1(str, i, j, str2, locale, (Long) obj2, eg2VarO, method);
        }
        if (type2 == Float.class) {
            return new dk1(str, i, j, str2, locale, (Float) obj2, eg2VarO, method);
        }
        if (type2 == Double.class) {
            return new xj1(str, i, j, str2, (Double) obj2, eg2VarO, method);
        }
        if (cls2 == BigDecimal.class) {
            return new ej1(str, type2, cls2, i, j, str2, locale, (BigDecimal) obj2, eg2VarO, method);
        }
        if (cls2 == BigInteger.class) {
            return new hj1(str, type2, cls2, i, j, str2, locale, (BigInteger) obj2, eg2VarO, method);
        }
        if (type2 == String.class) {
            return new cm1(str, type2, cls2, i, j, str2, locale, (String) obj2, eg2VarO, method);
        }
        if (type2 == LocalDate.class) {
            return new ol1(str, type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, null, null);
        }
        if (type2 == OffsetDateTime.class) {
            return new xl1(str, type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, null, null);
        }
        if (type2 == UUID.class) {
            return new dm1(str, type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, null, null);
        }
        if (type2 == String[].class) {
            return new zl1(str, type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, null, null);
        }
        if (method.getParameterCount() == 0) {
            if (cls2 == AtomicInteger.class) {
                return new wi1(str, cls2, i, eg2VarO, method);
            }
            if (cls2 == AtomicLong.class) {
                return new yi1(str, cls2, i, eg2VarO, method);
            }
            if (cls2 == AtomicIntegerArray.class) {
                return new vi1(str, cls2, i, eg2VarO, method);
            }
            if (cls2 == AtomicLongArray.class) {
                return new xi1(str, cls2, i, eg2VarO, method);
            }
            if (cls2 == AtomicBoolean.class) {
                return new ui1(str, cls2, i, eg2VarO, method);
            }
            if (cls2 == AtomicReference.class) {
                return new bj1(str, type2, cls2, i, eg2VarO, method);
            }
            if (Collection.class.isAssignableFrom(cls2)) {
                String name = method.getName();
                if (name.startsWith("get")) {
                    fieldJ2 = xp.J(method.getDeclaringClass(), xp.Y(name, dz3.CamelCase.name()));
                } else {
                    fieldJ2 = null;
                }
                return new rj1(str, type2, cls2, i, j, str2, eg2VarO, method, fieldJ2);
            }
            if (Map.class.isAssignableFrom(cls2)) {
                String name2 = method.getName();
                if (name2.startsWith("get")) {
                    fieldJ = xp.J(method.getDeclaringClass(), xp.Y(name2, dz3.CamelCase.name()));
                } else {
                    fieldJ = null;
                }
                return new rl1(str, type2, cls2, i, j, str2, eg2VarO, method, fieldJ);
            }
            if (!cls.isInterface()) {
                return null;
            }
        }
        if (type2 instanceof Class) {
            typeO = null;
            clsN = null;
        } else {
            typeO = xp.O(z45.b(type), cls, method, type2);
            clsN = c55.n(typeO);
        }
        if (cls2 == List.class || cls2 == ArrayList.class || cls2 == LinkedList.class) {
            if (typeO instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) typeO).getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type3 = actualTypeArguments[0];
                    Type type4 = typeO;
                    Class clsN2 = c55.n(type3);
                    return clsN2 == String.class ? new ml1(str, type4, cls2, String.class, String.class, i, j, str2, locale, null, eg2VarO, method, null, null) : new ml1(str, type4, clsN, type3, clsN2, i, j, str2, locale, null, eg2VarO, method, null, null);
                }
            }
            return new ml1(str, type2, cls2, Object.class, Object.class, i, j, str2, locale, null, eg2VarO, method, null, null);
        }
        if (cls2 == Date.class) {
            return new tj1(str, type2, cls2, i, j, str2, locale, obj2, eg2VarO, null, method, null);
        }
        if (cls2 == StackTraceElement[].class && method.getDeclaringClass() == Throwable.class) {
            return new yl1(str, typeO != null ? typeO : type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, null, new w83());
        }
        if ((j & 562949953421312L) != 0) {
            String name3 = method.getName();
            if (name3.startsWith("set")) {
                Field fieldJ3 = xp.J(method.getDeclaringClass(), xp.z0(name3, dz3.CamelCase.name()));
                try {
                    fieldJ3.setAccessible(true);
                } catch (Throwable unused) {
                }
                field = fieldJ3;
            } else {
                field = null;
            }
        } else {
            field = null;
        }
        return new tl1(str, typeO != null ? typeO : type2, cls2, i, j, str2, locale, obj2, eg2VarO, method, field, null);
    }

    public ri1 u(Class cls, Type type, String str, int i, long j, String str2, Type type2, Class cls2, String str3, Class cls3, Parameter parameter, eg2 eg2Var) {
        return v(cls, type, str, i, j, str2, type2, cls2, str3, cls3, parameter, eg2Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ri1 v(Class cls, Type type, String str, int i, long j, String str2, Type type2, Class cls2, String str3, Class cls3, Parameter parameter, eg2 eg2Var, w63 w63Var) {
        Parameter parameter2;
        Type typeN;
        if (w63Var != null) {
            wl1 wl1Var = new wl1(str, type2, cls2, str3, parameter, i, j, str2, eg2Var);
            wl1Var.w = w63Var;
            return wl1Var;
        }
        if (type2 == Byte.TYPE || type2 == Byte.class) {
            return new il1(str, cls2, str3, parameter, i, j, str2, eg2Var);
        }
        if (type2 == Short.TYPE || type2 == Short.class) {
            return new lk1(str, cls2, str3, parameter, i, j, str2, eg2Var);
        }
        if (type2 == Integer.TYPE || type2 == Integer.class) {
            return new sk1(str, cls2, str3, parameter, i, j, str2, eg2Var);
        }
        if (type2 == Long.TYPE || type2 == Long.class) {
            return new al1(str, cls2, str3, parameter, i, j, str2, eg2Var);
        }
        Type type3 = null;
        if ((type2 instanceof Class) || type == null) {
            parameter2 = parameter;
            typeN = null;
        } else {
            parameter2 = parameter;
            Type typeV = xp.V(z45.b(type), cls, cls3, parameter2, type2);
            type3 = typeV;
            typeN = typeV != null ? c55.n(typeV) : null;
        }
        return new wl1(str, type3 == null ? type2 : type3, typeN == null ? cls2 : typeN, str3, parameter2, i, j, str2, eg2Var);
    }

    public ri1[] w(hd3 hd3Var, Class cls, Type type, Executable executable, Parameter[] parameterArr, String... strArr) {
        hd3 hd3Var2;
        Field fieldJ;
        Class<?> declaringClass = executable != null ? executable.getDeclaringClass() : null;
        ri1[] ri1VarArr = new ri1[parameterArr.length];
        int i = 0;
        while (i < parameterArr.length) {
            pi1 pi1Var = new pi1();
            Parameter parameter = parameterArr[i];
            String name = i < strArr.length ? strArr[i] : parameter.getName();
            boolean z = executable instanceof Constructor;
            if (z) {
                hd3Var2 = hd3Var;
                hd3Var2.j(pi1Var, declaringClass, (Constructor) executable, i, parameter);
            } else {
                hd3Var2 = hd3Var;
            }
            if (z && (fieldJ = xp.J(declaringClass, name)) != null) {
                hd3Var2.k(pi1Var, declaringClass, fieldJ);
            }
            String str = pi1Var.a;
            String str2 = (str == null || str.isEmpty()) ? name : pi1Var.a;
            if (str2 == null) {
                str2 = "arg" + i;
            }
            String str3 = str2;
            if (name == null) {
                name = "arg" + i;
            }
            w63 w63VarS = S(hd3Var2, parameter.getParameterizedType(), parameter.getType(), pi1Var);
            Class<?> cls2 = declaringClass;
            ri1[] ri1VarArr2 = ri1VarArr;
            ri1VarArr2[i] = v(null, null, str3, i, pi1Var.e, pi1Var.b, parameter.getParameterizedType(), parameter.getType(), name, cls2, parameter, null, w63VarS);
            i++;
            ri1VarArr = ri1VarArr2;
            declaringClass = cls2;
        }
        return ri1VarArr;
    }

    public ri1[] x(Class cls, Type type) {
        return y(cls, type, null, false, ce2.i());
    }

    public ri1[] y(Class cls, Type type, ip ipVar, boolean z, hd3 hd3Var) {
        ip ipVar2;
        hd3 hd3Var2;
        if (ipVar == null) {
            ip ipVar3 = new ip();
            Iterator it = hd3Var.i.iterator();
            while (it.hasNext()) {
                y63 annotationProcessor = ((ed3) it.next()).getAnnotationProcessor();
                if (annotationProcessor != null) {
                    annotationProcessor.getBeanInfo(ipVar3, cls);
                }
            }
            ipVar2 = ipVar3;
        } else {
            ipVar2 = ipVar;
        }
        boolean zI0 = xp.i0(cls);
        String str = ipVar2.p;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = ipVar2.m;
        String str2 = ipVar2.z;
        pi1 pi1Var = new pi1();
        String[] strArr = ipVar2.r;
        if (z) {
            xp.w(cls, new n83(this, pi1Var, j, str2, cls, type, str, linkedHashMap, hd3Var));
        } else {
            if (zI0) {
                hd3Var2 = hd3Var;
            } else {
                hd3Var2 = hd3Var;
                xp.w(cls, new o83(this, pi1Var, j, str2, cls, type, str, linkedHashMap, hd3Var2, ipVar2));
            }
            Class clsA = hd3Var2.a(cls);
            ip ipVar4 = ipVar2;
            p83 p83Var = new p83(this, pi1Var, j, str2, cls, type, str, strArr, ipVar4, linkedHashMap, hd3Var2);
            linkedHashMap = linkedHashMap;
            xp.A0(cls, clsA, p83Var);
            if (cls.isInterface()) {
                q83 q83Var = new q83(this, pi1Var, j, cls, type, str, strArr, ipVar4, linkedHashMap, hd3Var);
                linkedHashMap = linkedHashMap;
                xp.b0(cls, q83Var);
            }
        }
        Class superclass = cls.getSuperclass();
        if (xp.f0(cls)) {
            linkedHashMap.put("$super$", jd3.c("$super$", cls.getGenericSuperclass(), superclass, new r83()));
        }
        ri1[] ri1VarArr = new ri1[linkedHashMap.size()];
        linkedHashMap.values().toArray(ri1VarArr);
        Arrays.sort(ri1VarArr);
        return ri1VarArr;
    }

    public Function z(Constructor constructor, Constructor constructor2, String... strArr) {
        if (constructor2 == null) {
            constructor.setAccessible(true);
        } else {
            constructor2.setAccessible(true);
        }
        return new uj0(null, constructor, null, null, constructor2, strArr);
    }
}
