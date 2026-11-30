package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class if3 {
    public static final if3 c = new if3();
    public static final Map d;
    public final AtomicInteger a = new AtomicInteger();
    public volatile Throwable b;

    static {
        HashMap map = new HashMap();
        d = map;
        Class cls = Boolean.TYPE;
        map.put(cls, new if3$a(cls, Predicate.class, "test"));
        Class cls2 = Character.TYPE;
        map.put(cls2, new if3$a(cls2, f05.class, "applyAsChar"));
        Class cls3 = Byte.TYPE;
        map.put(cls3, new if3$a(cls3, e05.class, "applyAsByte"));
        Class cls4 = Short.TYPE;
        map.put(cls4, new if3$a(cls4, p05.class, "applyAsShort"));
        Class cls5 = Integer.TYPE;
        map.put(cls5, new if3$a(cls5, ToIntFunction.class, "applyAsInt"));
        Class cls6 = Long.TYPE;
        map.put(cls6, new if3$a(cls6, ToLongFunction.class, "applyAsLong"));
        Class cls7 = Float.TYPE;
        map.put(cls7, new if3$a(cls7, i05.class, "applyAsFloat"));
        Class cls8 = Double.TYPE;
        map.put(cls8, new if3$a(cls8, ToDoubleFunction.class, "applyAsDouble"));
    }

    public static /* synthetic */ void a(if3 if3Var, pi1 pi1Var, Class cls, long j, yh3 yh3Var, ip ipVar, Map map, Field field) {
        if3Var.getClass();
        pi1Var.b();
        gm1 gm1VarQ = if3Var.q(cls, j, yh3Var, ipVar, pi1Var, field);
        if (gm1VarQ != null) {
            map.put(gm1VarQ.a, gm1VarQ);
        }
    }

    public static /* synthetic */ void b(if3 if3Var, pi1 pi1Var, long j, ip ipVar, yh3 yh3Var, Class cls, boolean z, Map map, Method method) {
        be3 be3Var;
        String[] strArr;
        if3Var.getClass();
        pi1Var.b();
        pi1Var.e = j;
        pi1Var.b = ipVar.z;
        yh3Var.f(ipVar, pi1Var, cls, method);
        if (pi1Var.f) {
            return;
        }
        String strR = r(cls, yh3Var, ipVar, z, pi1Var, method);
        String[] strArr2 = ipVar.s;
        int i = 0;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str : strArr2) {
                if (!str.equals(strR)) {
                }
            }
            return;
        }
        if ((ipVar.n & ig2$b.WriteClassName.mask) == 0 || !strR.equals(ipVar.a)) {
            if (ipVar.r != null) {
                boolean z2 = false;
                while (true) {
                    strArr = ipVar.r;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (strR.equals(strArr[i])) {
                        pi1Var.d = i;
                        z2 = true;
                    }
                    i++;
                }
                if (!z2 && pi1Var.d == 0) {
                    pi1Var.d = strArr.length;
                }
            }
            if (c55.q(method.getReturnType())) {
                return;
            }
            Class cls2 = pi1Var.h;
            gm1 gm1VarL = null;
            if (cls2 != null) {
                try {
                    Constructor declaredConstructor = cls2.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    be3Var = (be3) declaredConstructor.newInstance(null);
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    od2.a("create writeUsing Writer error", e);
                    return;
                }
            } else {
                be3Var = null;
            }
            if (be3Var == null && pi1Var.l) {
                be3Var = te3$a.b;
            }
            be3 be3Var2 = be3Var;
            if ((ipVar.m & 18014398509481984L) != 0) {
                try {
                    gm1VarL = if3Var.l(yh3Var, cls, strR, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.c, method, be3Var2);
                } catch (Throwable th) {
                    if3Var.a.incrementAndGet();
                    if3Var.b = th;
                }
            }
            if (gm1VarL == null) {
                gm1VarL = if3Var.f(yh3Var, cls, strR, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.c, method, be3Var2);
            }
            gm1 gm1Var = (gm1) map.putIfAbsent(gm1VarL.a, gm1VarL);
            if (gm1Var == null || gm1Var.compareTo(gm1VarL) <= 0) {
                return;
            }
            map.put(strR, gm1VarL);
        }
    }

    public static /* synthetic */ void d(if3 if3Var, pi1 pi1Var, Class cls, long j, yh3 yh3Var, ip ipVar, Map map, Field field) {
        gm1 gm1Var;
        if3Var.getClass();
        pi1Var.b();
        pi1Var.f = (field.getModifiers() & 1) == 0;
        gm1 gm1VarQ = if3Var.q(cls, j, yh3Var, ipVar, pi1Var, field);
        if (gm1VarQ == null || (gm1Var = (gm1) map.putIfAbsent(gm1VarQ.a, gm1VarQ)) == null || gm1Var.compareTo(gm1VarQ) <= 0) {
            return;
        }
        map.put(gm1VarQ.a, gm1VarQ);
    }

    public static void e(ip ipVar, ce3 ce3Var) {
        for (Class cls : ipVar.x) {
            if (op1.class.isAssignableFrom(cls)) {
                try {
                    ce3Var.setFilter((op1) cls.newInstance());
                } catch (IllegalAccessException | InstantiationException unused) {
                }
            }
        }
    }

    public static String r(Class cls, yh3 yh3Var, ip ipVar, boolean z, pi1 pi1Var, Method method) {
        char cCharAt;
        Field fieldN;
        String str = pi1Var.a;
        if (str != null && !str.isEmpty()) {
            return pi1Var.a;
        }
        if (z) {
            return method.getName();
        }
        String strZ = xp.Z(method, ipVar.p);
        if ((yh3Var.g & 64) != 0 && (fieldN = xp.N(cls, method)) != null) {
            return fieldN.getName();
        }
        int length = strZ.length();
        char cCharAt2 = length > 0 ? strZ.charAt(0) : (char) 0;
        if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = strZ.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
            char[] charArray = strZ.toCharArray();
            if (cCharAt2 >= 'a') {
                charArray[0] = (char) (charArray[0] - ' ');
            } else {
                charArray[0] = (char) (charArray[0] + ' ');
            }
            Field fieldJ = xp.J(cls, new String(charArray));
            if (fieldJ != null && (length == 1 || Modifier.isPublic(fieldJ.getModifiers()))) {
                return fieldJ.getName();
            }
        }
        return strZ;
    }

    public gm1 f(yh3 yh3Var, Class cls, String str, int i, long j, String str2, String str3, Method method, be3 be3Var) {
        String str4;
        method.setAccessible(true);
        Class<?> returnType = method.getReturnType();
        Type genericReturnType = method.getGenericReturnType();
        be3 be3VarS = (be3Var != null || yh3Var == null) ? be3Var : s(yh3Var, returnType);
        if (be3VarS != null) {
            xo1 xo1Var = new xo1(str, i, j, str2, str3, genericReturnType, returnType, method);
            xo1Var.y = returnType;
            if (be3VarS != te3$a.b) {
                xo1Var.w = be3VarS;
            }
            return xo1Var;
        }
        if (str == null) {
            str = xp.Z(method, null);
        }
        String str5 = str;
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            return new nm1(str5, i, j, str2, str3, method, returnType);
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            return new vn1(str5, i, j, str2, str3, method, returnType);
        }
        if (returnType == Float.TYPE || returnType == Float.class) {
            return new ln1(str5, i, j, str2, str3, returnType, returnType, method);
        }
        if (returnType == Double.TYPE || returnType == Double.class) {
            return new dn1(str5, i, j, str2, str3, returnType, returnType, method);
        }
        if (returnType == Long.TYPE || returnType == Long.class) {
            return (str2 == null || str2.isEmpty() || "string".equals(str2)) ? new ao1(str5, i, j, str2, str3, method, returnType) : new qo1(str5, i, j, str2, str3, returnType, method);
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            return new qn1(str5, i, j, str2, str3, method, returnType);
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            return new fo1(str5, i, j, str2, str3, method, returnType);
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            return new um1(str5, i, j, str2, str3, method, returnType);
        }
        if (returnType == BigDecimal.class) {
            return new km1(str5, i, j, str2, str3, method);
        }
        if (returnType.isEnum() && xp.M(returnType, yh3Var) == null && !xp.j0(returnType) && xp.L(returnType) == null) {
            return new in1(str5, i, j, str2, str3, returnType, method);
        }
        if (returnType == Date.class) {
            if (str2 != null) {
                String strTrim = str2.trim();
                str4 = strTrim.isEmpty() ? null : strTrim;
            } else {
                str4 = str2;
            }
            return new an1(str5, i, j, str4, str3, returnType, method);
        }
        if (returnType == String.class) {
            return new bp1(str5, i, str2, str3, j, method);
        }
        if (returnType == List.class || returnType == Iterable.class) {
            return new lo1(str5, genericReturnType instanceof ParameterizedType ? ((ParameterizedType) genericReturnType).getActualTypeArguments()[0] : Object.class, i, j, str2, str3, method, genericReturnType, returnType);
        }
        if (returnType == Float[].class) {
            return new to1(str5, Float.class, i, j, str2, str3, genericReturnType, returnType, method);
        }
        if (returnType == Double[].class) {
            return new to1(str5, Double.class, i, j, str2, str3, genericReturnType, returnType, method);
        }
        return returnType == BigDecimal[].class ? new to1(str5, BigDecimal.class, i, j, str2, str3, genericReturnType, returnType, method) : new xo1(str5, i, j, str2, str3, genericReturnType, returnType, method);
    }

    public gm1 g(yh3 yh3Var, Class cls, String str, int i, long j, String str2, String str3, Type type, Class cls2, Method method, Function function) {
        be3 be3Var;
        if (cls2 == Byte.class) {
            return new eo1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Short.class) {
            return new pn1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Integer.class) {
            return new un1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Long.class) {
            return new zn1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == BigInteger.class) {
            return new mm1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == BigDecimal.class) {
            return new jm1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == String.class) {
            return new ap1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Date.class) {
            return new zm1(str, i, j, str2, str3, method, function);
        }
        if (cls2 == LocalDate.class) {
            return new no1(str, i, j, str2, str3, type, cls2, method, function);
        }
        if (cls2 == OffsetDateTime.class) {
            return new yo1(str, i, j, str2, str3, type, cls2, method, function);
        }
        if (cls2 == UUID.class) {
            return new cp1(str, i, j, str2, str3, type, cls2, method, function);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return new tm1(str, i, j, str2, str3, method, function);
        }
        if (cls2.isEnum()) {
            ip ipVar = new ip();
            if (yh3Var == null) {
                yh3Var = ce2.j();
            }
            yh3Var.c(ipVar, cls2);
            boolean z = ipVar.o;
            if (!z && (be3Var = (be3) yh3Var.a.get(cls2)) != null && !(be3Var instanceof kg3)) {
                z = true;
            }
            if (!z && xp.M(cls2, yh3Var) == null && xp.L(cls2) == null) {
                return new hn1(str, i, j, str2, str3, type, cls2, method, function);
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if ((rawType == List.class || rawType == ArrayList.class) && actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                return type2 == String.class ? new mo1(str, i, j, str2, str3, method, function, type, cls2) : new ko1(str, i, j, str2, str3, type2, method, function, type, cls2);
            }
        }
        return Modifier.isFinal(cls2.getModifiers()) ? new wo1(str, i, j, str2, str3, type, cls2, method, function) : new vo1(str, i, j, str2, str3, type, cls2, method, function);
    }

    public gm1 h(yh3 yh3Var, String str, int i, long j, String str2, String str3, Field field, be3 be3Var) {
        be3 be3Var2;
        Method methodS = (field.getDeclaringClass() == Throwable.class && field.getName().equals("stackTrace")) ? xp.S(Throwable.class, "getStackTrace") : null;
        if (methodS != null) {
            return f(yh3Var, Throwable.class, str, i, j, str2, str3, methodS, be3Var);
        }
        Class<?> type = field.getType();
        Type genericType = field.getGenericType();
        if (be3Var != null) {
            ro1 ro1Var = new ro1(str, i, j, str2, str3, genericType, type, field, null);
            ro1Var.y = type;
            if (be3Var != te3$a.b) {
                ro1Var.w = be3Var;
            }
            return ro1Var;
        }
        if (type == Boolean.TYPE) {
            return new pm1(str, i, j, str2, str3, field, type);
        }
        if (type == Byte.TYPE) {
            return new go1(str, i, j, str2, str3, field);
        }
        if (type == Short.TYPE) {
            return new rn1(str, i, j, str2, str3, field);
        }
        if (type == Integer.TYPE) {
            return new wn1(str, i, j, str2, str3, field);
        }
        if (type == Long.TYPE) {
            return (str2 == null || str2.isEmpty() || "string".equals(str2)) ? new bo1(str, i, j, str2, str3, field) : new oo1(str, i, j, str2, str3, field);
        }
        if (type == Float.TYPE) {
            return new mn1(str, i, j, str2, str3, field);
        }
        if (type == Float.class) {
            return new jn1(str, i, j, str2, str3, field);
        }
        if (type == Double.TYPE) {
            return new en1(str, i, str2, str3, field);
        }
        if (type == Double.class) {
            return new bn1(str, i, j, str2, str3, field);
        }
        if (type == Character.TYPE) {
            return new vm1(str, i, j, str2, str3, field);
        }
        if (type == BigInteger.class) {
            return new lm1(str, i, j, str2, str3, field);
        }
        if (type == BigDecimal.class) {
            return new im1(str, i, j, str2, str3, field);
        }
        if (type == Date.class) {
            return new ym1(str, i, j, str2, str3, field);
        }
        if (type == String.class) {
            return new zo1(str, i, j, str2, str3, field);
        }
        if (type.isEnum()) {
            ip ipVar = new ip();
            yh3Var.c(ipVar, type);
            boolean z = ipVar.o;
            if (!z && (be3Var2 = (be3) yh3Var.a.get(type)) != null && !(be3Var2 instanceof kg3)) {
                z = true;
            }
            if (xp.M(type, yh3Var) == null && !z && xp.L(type) == null) {
                return new gn1(str, i, j, str2, str3, genericType, type, field, null);
            }
        }
        if (type == List.class || type == ArrayList.class) {
            return new jo1(str, genericType instanceof ParameterizedType ? ((ParameterizedType) genericType).getActualTypeArguments()[0] : null, i, j, str2, str3, genericType, type, field);
        }
        if (!type.isArray() || type.getComponentType().isPrimitive()) {
            return new ro1(str, i, j, str2, str3, field.getGenericType(), type, field, null);
        }
        Class<?> componentType = type.getComponentType();
        return new so1(str, componentType, i, j, str2, str3, componentType, type, field);
    }

    public gm1 i(String str, Class cls, Function function) {
        return g(null, null, str, 0, 0L, null, null, cls, cls, null, function);
    }

    public gm1 j(String str, Type type, Class cls, Function function) {
        return g(null, null, str, 0, 0L, null, null, type, cls, null, function);
    }

    public gm1 k(String str, ToIntFunction toIntFunction) {
        return new xn1(str, 0, 0L, null, null, null, toIntFunction);
    }

    public gm1 l(yh3 yh3Var, Class cls, String str, int i, long j, String str2, String str3, Method method, be3 be3Var) {
        Class<?> returnType = method.getReturnType();
        Type genericReturnType = method.getGenericReturnType();
        if (((be3Var != null || yh3Var == null) ? be3Var : s(yh3Var, returnType)) != null) {
            return null;
        }
        String name = cls.getName();
        if (name.indexOf(36) != -1 && name.contains("$$")) {
            return null;
        }
        Object objU = u(cls, returnType, method);
        if (returnType == Integer.TYPE) {
            return new xn1(str, i, j, str2, str3, method, (ToIntFunction) objU);
        }
        if (returnType == Long.TYPE) {
            return (str2 == null || str2.isEmpty() || "string".equals(str2)) ? new co1(str, i, j, str2, str3, method, (ToLongFunction) objU) : new po1(str, i, j, str2, str3, method, (ToLongFunction) objU);
        }
        if (returnType == Boolean.TYPE) {
            return new qm1(str, i, j, str2, str3, method, (Predicate) objU);
        }
        if (returnType == Boolean.class) {
            return new sm1(str, i, j, str2, str3, method, (Function) objU);
        }
        if (returnType == Short.TYPE) {
            ch5.a(objU);
            return new sn1(str, i, j, str2, str3, method, null);
        }
        if (returnType == Byte.TYPE) {
            ch5.a(objU);
            return new ho1(str, i, j, str2, str3, method, null);
        }
        if (returnType == Float.TYPE) {
            ch5.a(objU);
            return new nn1(str, i, j, str2, str3, method, null);
        }
        if (returnType == Float.class) {
            return new kn1(str, i, j, str2, str3, method, (Function) objU);
        }
        if (returnType == Double.TYPE) {
            return new fn1(str, i, j, str2, str3, method, (ToDoubleFunction) objU);
        }
        if (returnType == Double.class) {
            return new cn1(str, i, j, str2, str3, method, (Function) objU);
        }
        if (returnType != Character.TYPE) {
            return g(yh3Var, cls, str, i, j, str2, str3, genericReturnType, returnType, method, (Function) objU);
        }
        ch5.a(objU);
        return new wm1(str, i, j, str2, str3, method, null);
    }

    public be3 m(Class cls) {
        return n(cls, 0L, ce2.j());
    }

    public be3 n(Class cls, long j, yh3 yh3Var) {
        Class cls2;
        if3 if3Var;
        ArrayList arrayList;
        Class cls3;
        ce3 sd3Var;
        ip ipVar = new ip();
        ipVar.m |= 18014398509481984L;
        yh3Var.c(ipVar, cls);
        Class cls4 = ipVar.v;
        ce3 ce3Var = null;
        if (cls4 != null && be3.class.isAssignableFrom(cls4)) {
            try {
                return (be3) ipVar.v.newInstance();
            } catch (IllegalAccessException | InstantiationException e) {
                od2.a("create serializer error", e);
                return null;
            }
        }
        boolean zI0 = xp.i0(cls);
        long j2 = ipVar.n;
        if (ipVar.f != null) {
            j2 &= ~ig2$b.WriteClassName.mask;
        }
        long j3 = j | j2;
        boolean z = (ig2$b.FieldBased.mask & j3) != 0;
        boolean z2 = (z && (zI0 || cls.isInterface())) ? false : z;
        pi1 pi1Var = new pi1();
        if (!z2) {
            cls2 = cls;
            if3Var = this;
            arrayList = new ArrayList();
            Iterator it = yh3Var.e.iterator();
            do {
                if (!it.hasNext()) {
                    TreeMap treeMap = new TreeMap();
                    if (zI0) {
                        cls3 = cls2;
                    } else {
                        ff3 ff3Var = new ff3(if3Var, pi1Var, cls2, j3, yh3Var, ipVar, treeMap);
                        cls3 = cls2;
                        xp.w(cls3, ff3Var);
                    }
                    Class clsA = yh3Var.a(cls3);
                    Class cls5 = cls3;
                    if3Var = this;
                    gf3 gf3Var = new gf3(if3Var, pi1Var, j3, ipVar, yh3Var, cls5, zI0, treeMap);
                    cls2 = cls5;
                    ipVar = ipVar;
                    xp.a0(cls2, clsA, gf3Var);
                    arrayList = new ArrayList(treeMap.values());
                    break;
                }
            } while (!((wh3) it.next()).createFieldWriters(if3Var, cls2, arrayList));
        } else {
            TreeMap treeMap2 = new TreeMap();
            cls2 = cls;
            if3Var = this;
            xp.w(cls2, new ef3(if3Var, pi1Var, cls2, j3, yh3Var, ipVar, treeMap2));
            arrayList = new ArrayList(treeMap2.values());
        }
        ArrayList arrayList2 = arrayList;
        long j4 = j | ipVar.n;
        if (!z2 && Throwable.class.isAssignableFrom(cls2)) {
            return new of3(cls2, j4, arrayList2);
        }
        if3Var.t(ipVar, arrayList2);
        if (ipVar.B) {
            Collections.sort(arrayList2);
        }
        if (xp.f0(cls2)) {
            arrayList2.add(ai3.c("$super$", cls2.getGenericSuperclass(), cls2.getSuperclass(), new hf3()));
        }
        String name = cls2.getName();
        if (!"com.google.common.collect.b$h".equals(name) && !"com.google.common.collect.b$n".equals(name)) {
            switch (arrayList2.size()) {
                case 1:
                    if ((((gm1) arrayList2.get(0)).d & 281474976710656L) == 0) {
                        sd3Var = new sd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                        ce3Var = sd3Var;
                    }
                    break;
                case 2:
                    sd3Var = new td3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 3:
                    sd3Var = new ud3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 4:
                    sd3Var = new vd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 5:
                    sd3Var = new wd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 6:
                    sd3Var = new xd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 7:
                    sd3Var = new yd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 8:
                    sd3Var = new zd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 9:
                    sd3Var = new ae3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 10:
                    sd3Var = new pd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 11:
                    sd3Var = new qd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
                case 12:
                    sd3Var = new rd3(cls, ipVar.a, ipVar.b, j4, arrayList2);
                    ce3Var = sd3Var;
                    break;
            }
        }
        if (ce3Var == null) {
            ce3Var = new ce3(cls, ipVar.a, ipVar.b, j4, arrayList2);
        }
        if (ipVar.x != null) {
            e(ipVar, ce3Var);
        }
        return ce3Var;
    }

    public be3 o(Class cls, long j, gm1... gm1VarArr) {
        if (gm1VarArr.length == 0) {
            return n(cls, j, ce2.j());
        }
        if (cls != null) {
            String name = cls.getName();
            if ("com.google.common.collect.b$h".equals(name) || "com.google.common.collect.b$n".equals(name)) {
                return new ce3(cls, null, null, j, Arrays.asList(gm1VarArr));
            }
        }
        switch (gm1VarArr.length) {
            case 1:
                return (gm1VarArr[0].d & 281474976710656L) == 0 ? new sd3(cls, null, null, j, Arrays.asList(gm1VarArr)) : new ce3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 2:
                return new td3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 3:
                return new ud3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 4:
                return new vd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 5:
                return new wd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 6:
                return new xd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 7:
                return new yd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 8:
                return new zd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 9:
                return new ae3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 10:
                return new pd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 11:
                return new qd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            case 12:
                return new rd3(cls, null, null, j, Arrays.asList(gm1VarArr));
            default:
                return new ce3(cls, null, null, j, Arrays.asList(gm1VarArr));
        }
    }

    public be3 p(Class cls, gm1... gm1VarArr) {
        return o(cls, 0L, gm1VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [if3] */
    /* JADX WARN: Type inference failed for: r13v12, types: [hh3] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [te3$a] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [be3] */
    public gm1 q(Class cls, long j, yh3 yh3Var, ip ipVar, pi1 pi1Var, Field field) {
        String name;
        ?? C;
        String str;
        Class cls2;
        be3 be3Var;
        String[] strArr;
        pi1Var.e = j;
        yh3Var.e(ipVar, pi1Var, cls, field);
        be3 be3Var2 = null;
        if (pi1Var.f || c55.q(field.getType())) {
            return null;
        }
        String str2 = pi1Var.a;
        if (str2 == null || str2.isEmpty()) {
            name = field.getName();
            String str3 = ipVar.p;
            if (str3 != null) {
                name = xp.B(name, str3);
            }
        } else {
            name = pi1Var.a;
        }
        if (ipVar.r != null) {
            int i = 0;
            boolean z = false;
            while (true) {
                strArr = ipVar.r;
                if (i >= strArr.length) {
                    break;
                }
                if (name.equals(strArr[i])) {
                    pi1Var.d = i;
                    z = true;
                }
                i++;
            }
            if (!z && pi1Var.d == 0) {
                pi1Var.d = strArr.length;
            }
        }
        String[] strArr2 = ipVar.s;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str4 : strArr2) {
                if (!str4.equals(name)) {
                }
            }
            return null;
        }
        Class cls3 = pi1Var.h;
        if (cls3 != null) {
            try {
                Constructor declaredConstructor = cls3.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                C = (be3) declaredConstructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                od2.a("create writeUsing Writer error", e);
                return null;
            }
        } else {
            C = 0;
        }
        try {
            field.setAccessible(true);
        } catch (Throwable unused) {
        }
        if (C == 0 && pi1Var.l) {
            C = te3$a.b;
        }
        if (C == 0) {
            Class<?> type = field.getType();
            if (type == Date.class) {
                be3 be3Var3 = (be3) yh3Var.a.get(type);
                if (be3Var3 != hg3.p) {
                    C = be3Var3;
                }
            } else if (Map.class.isAssignableFrom(type) && ((cls2 = pi1Var.i) != null || pi1Var.j != null)) {
                if (cls2 != null) {
                    try {
                        Constructor declaredConstructor2 = cls2.getDeclaredConstructor(null);
                        declaredConstructor2.setAccessible(true);
                        be3Var = (be3) declaredConstructor2.newInstance(null);
                    } catch (Exception unused2) {
                        be3Var = null;
                    }
                } else {
                    be3Var = null;
                }
                Class cls4 = pi1Var.j;
                if (cls4 != null) {
                    try {
                        Constructor declaredConstructor3 = cls4.getDeclaredConstructor(null);
                        declaredConstructor3.setAccessible(true);
                        be3Var2 = (be3) declaredConstructor3.newInstance(null);
                    } catch (Exception unused3) {
                    }
                }
                if (be3Var != null || be3Var2 != null) {
                    C = hh3.c(field.getType(), type);
                    C.g = be3Var;
                    C.h = be3Var2;
                }
            }
        }
        ?? r9 = C;
        String str5 = pi1Var.b;
        return h(yh3Var, name, pi1Var.d, pi1Var.e, (str5 != null || (str = ipVar.z) == null) ? str5 : str, pi1Var.c, field, r9);
    }

    public be3 s(yh3 yh3Var, Class cls) {
        be3 be3Var;
        be3 be3Var2;
        be3 be3Var3;
        if (cls == Date.class) {
            if ((yh3Var.g & 16) == 0 || (be3Var3 = (be3) yh3Var.a.get(cls)) == hg3.p) {
                return null;
            }
            return be3Var3;
        }
        if (cls == Long.TYPE || cls == Long.class) {
            if ((yh3Var.g & 4) == 0 || (be3Var = (be3) yh3Var.a.get(Long.class)) == tg3.c) {
                return null;
            }
            return be3Var;
        }
        if (cls == BigDecimal.class) {
            if ((yh3Var.g & 8) == 0 || (be3Var2 = (be3) yh3Var.a.get(cls)) == wf3.d) {
                return null;
            }
            return be3Var2;
        }
        if (!Enum.class.isAssignableFrom(cls)) {
            return null;
        }
        be3 be3Var4 = (be3) yh3Var.a.get(cls);
        if (be3Var4 instanceof kg3) {
            return null;
        }
        return be3Var4;
    }

    public void t(ip ipVar, List list) {
        String[] strArr = ipVar.q;
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            gm1 gm1Var = (gm1) list.get(size);
            for (String str : ipVar.q) {
                if (str.equals(gm1Var.a)) {
                    list.remove(size);
                    break;
                }
            }
        }
    }

    public Object u(Class cls, Class cls2, Method method) {
        MethodType methodType;
        MethodType methodType2;
        MethodType methodType3;
        String str;
        MethodHandles$Lookup methodHandles$LookupE = md2.e(cls);
        if3$a if3_a = (if3$a) d.get(cls2);
        if (if3_a != null) {
            methodType = if3_a.d;
            methodType2 = if3_a.e;
            str = if3_a.c;
            methodType3 = if3_a.f;
        } else {
            methodType = MethodType.methodType(cls2);
            methodType2 = c55.m;
            methodType3 = c55.w;
            str = "apply";
        }
        String str2 = str;
        MethodType methodType4 = methodType2;
        MethodType methodType5 = methodType3;
        try {
            MethodHandle methodHandleFindVirtual = methodHandles$LookupE.findVirtual(cls, method.getName(), methodType);
            return (Object) LambdaMetafactory.metafactory(methodHandles$LookupE, str2, methodType4, methodType5, methodHandleFindVirtual, methodHandleFindVirtual.type()).getTarget().invoke();
        } catch (Throwable th) {
            b55.a("create fieldLambdaGetter error, method : ", method, th);
            return null;
        }
    }

    public static /* synthetic */ Object c(Object obj) {
        return obj;
    }
}
