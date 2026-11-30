package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d93 extends x83 {
    public static final d93 g = new d93(k51.b());
    public static final AtomicLong h = new AtomicLong();
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final Map v;
    public static final String[] w;
    public final k51 f;

    static {
        StringBuilder sb = new StringBuilder("(");
        String str = b0.P;
        sb.append(str);
        sb.append(")");
        String str2 = b0.R;
        sb.append(str2);
        i = sb.toString();
        j = "(" + str + ")" + str2;
        StringBuilder sb2 = new StringBuilder("(Ljava/lang/Class;Ljava/util/function/Supplier;");
        String str3 = b0.O;
        sb2.append(str3);
        sb2.append(")V");
        k = sb2.toString();
        l = "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;J" + b0.T + "Ljava/util/function/Supplier;Ljava/util/function/Function;" + str3 + ")V";
        StringBuilder sb3 = new StringBuilder("(");
        sb3.append(str);
        sb3.append("Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;");
        m = sb3.toString();
        n = "(J)" + b0.N;
        o = "(" + str + "Ljava/lang/Object;)V";
        p = "(" + str + "Ljava/lang/Object;Ljava/lang/String;)V";
        q = "(" + str + "Ljava/util/List;ILjava/lang/String;)V";
        r = "(" + str + ")" + str2;
        StringBuilder sb4 = new StringBuilder("(");
        sb4.append(str);
        sb4.append("Ljava/lang/Object;)V");
        s = sb4.toString();
        t = "(" + str + "Ljava/lang/Class;J)" + str2;
        HashMap map = new HashMap();
        v = map;
        Package r1 = d93.class.getPackage();
        u = r1 != null ? r1.getName() : "";
        map.put(Boolean.TYPE, new d93$a(b0.c(u53.class), "(Ljava/lang/Object;Z)V", "(Z)V", 21, "readFieldBoolValue", "()Z", 54));
        map.put(Character.TYPE, new d93$a(b0.c(w53.class), "(Ljava/lang/Object;C)V", "(C)V", 21, "readInt32Value", "()C", 54));
        map.put(Byte.TYPE, new d93$a(b0.c(v53.class), "(Ljava/lang/Object;B)V", "(B)V", 21, "readInt32Value", "()B", 54));
        map.put(Short.TYPE, new d93$a(b0.c(y53.class), "(Ljava/lang/Object;S)V", "(S)V", 21, "readInt32Value", "()S", 54));
        map.put(Integer.TYPE, new d93$a(b0.c(ObjIntConsumer.class), "(Ljava/lang/Object;I)V", "(I)V", 21, "readInt32Value", "()I", 54));
        map.put(Long.TYPE, new d93$a(b0.c(ObjLongConsumer.class), "(Ljava/lang/Object;J)V", "(J)V", 22, "readInt64Value", "()V", 55));
        map.put(Float.TYPE, new d93$a(b0.c(x53.class), "(Ljava/lang/Object;F)V", "(F)V", 23, "readFieldFloatValue", "()F", 56));
        map.put(Double.TYPE, new d93$a(b0.c(ObjDoubleConsumer.class), "(Ljava/lang/Object;D)V", "(D)V", 24, "readFloatDoubleValue", "()D", 57));
        map.put(String.class, new d93$a(b0.c(BiConsumer.class), "(Ljava/lang/Object;Ljava/lang/Object;)V", "(Ljava/lang/String;)V", 25, "readString", "()Ljava/lang/String;", 58));
        map.put(Integer.class, new d93$a(b0.c(BiConsumer.class), "(Ljava/lang/Object;Ljava/lang/Integer;)V", "(Ljava/lang/Integer;)V", 25, "readInt32", "()Ljava/lang/Integer;", 58));
        w = new String[DataUtil.SIZE_1K];
    }

    public d93(ClassLoader classLoader) {
        this.f = classLoader instanceof k51 ? (k51) classLoader : new k51(classLoader);
    }

    public static /* synthetic */ List U(Integer num) {
        return new ArrayList();
    }

    public static /* synthetic */ List V(Integer num) {
        return new ArrayList();
    }

    public static /* synthetic */ List W(Integer num) {
        return new ArrayList();
    }

    public static /* synthetic */ Class X(Class cls, String str) {
        if (cls.getName().equals(str)) {
            return cls;
        }
        return null;
    }

    public static /* synthetic */ List Y(Integer num) {
        return new ArrayList();
    }

    public static String Z(int i2) {
        String[] strArr = w;
        String str = strArr[i2];
        if (str != null) {
            return str;
        }
        int iL = h52.l(i2) + 10;
        char[] cArr = new char[iL];
        "itemReader".getChars(0, 10, cArr, 0);
        h52.g(i2, iL, cArr);
        String str2 = new String(cArr);
        strArr[i2] = str2;
        return str2;
    }

    public static String a0(int i2) {
        switch (i2) {
            case 0:
                return "objectReader0";
            case 1:
                return "objectReader1";
            case 2:
                return "objectReader2";
            case 3:
                return "objectReader3";
            case 4:
                return "objectReader4";
            case 5:
                return "objectReader5";
            case 6:
                return "objectReader6";
            case 7:
                return "objectReader7";
            case 8:
                return "objectReader8";
            case 9:
                return "objectReader9";
            case 10:
                return "objectReader10";
            case 11:
                return "objectReader11";
            case 12:
                return "objectReader12";
            case 13:
                return "objectReader13";
            case 14:
                return "objectReader14";
            case 15:
                return "objectReader15";
            default:
                int iL = h52.l(i2) + 12;
                char[] cArr = new char[iL];
                "objectReader".getChars(0, 12, cArr, 0);
                h52.g(i2, iL, cArr);
                return new String(cArr);
        }
    }

    public static void n0(uy2 uy2Var, String str, Constructor constructor) {
        uy2Var.x(187, str);
        uy2Var.l(89);
        if (constructor.getParameterCount() == 0) {
            uy2Var.v(183, str, "<init>", "()V", false);
            return;
        }
        Class<?> cls = constructor.getParameterTypes()[0];
        uy2Var.l(1);
        uy2Var.v(183, str, "<init>", "(" + b0.a(cls) + ")V", false);
    }

    public static void o0(uy2 uy2Var, int i2, int i3, int i4, int i5, mi2 mi2Var) {
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        uy2Var.p(i3);
        uy2Var.y(54, i5);
        uy2Var.o(mi2Var2);
        uy2Var.y(21, i5);
        uy2Var.y(21, i4);
        uy2Var.n(162, mi2Var);
        uy2Var.y(25, i2);
        uy2Var.v(182, b0.p, "skipValue", "()V", false);
        uy2Var.o(mi2Var3);
        uy2Var.k(i5, 1);
        uy2Var.n(167, mi2Var2);
    }

    @Override // defpackage.x83
    public w63 G(Class cls, Type type, boolean z, hd3 hd3Var) {
        boolean z2;
        Constructor constructorK;
        String str;
        Method method;
        boolean zD = this.f.d(cls);
        int modifiers = cls.getModifiers();
        if (Modifier.isAbstract(modifiers) || Modifier.isInterface(modifiers)) {
            return super.G(cls, type, z, hd3Var);
        }
        ip ipVar = new ip();
        hd3Var.h(ipVar, cls);
        if (zD || !Modifier.isPublic(modifiers)) {
            ipVar.m |= 18014398509481984L;
        }
        Class cls2 = ipVar.w;
        if (cls2 != null && w63.class.isAssignableFrom(cls2)) {
            try {
                Constructor declaredConstructor = ipVar.w.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return (w63) declaredConstructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                od2.a("create deserializer error", e);
                return null;
            }
        }
        boolean z3 = (z && cls.isInterface()) ? false : z;
        if (Enum.class.isAssignableFrom(cls) && ((method = ipVar.k) == null || method.getParameterCount() == 1)) {
            return k(cls, ipVar.k, hd3Var);
        }
        if (ipVar.i != null || ipVar.k != null) {
            return L(cls, type, hd3Var, ipVar);
        }
        if (ipVar.c != null) {
            return K(cls, type, hd3Var, ipVar);
        }
        if (Throwable.class.isAssignableFrom(cls) || xp.f0(cls)) {
            return super.G(cls, type, z3, hd3Var);
        }
        ri1[] ri1VarArrY = y(cls, type, ipVar, z3, hd3Var);
        if (z3) {
            z2 = true;
        } else {
            if (md2.c >= 9 && cls == StackTraceElement.class) {
                try {
                    return I(StackTraceElement.class.getConstructor(String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE), "", "classLoaderName", "moduleName", "moduleVersion", "declaringClass", "methodName", "fileName", "lineNumber");
                } catch (NoSuchMethodException | SecurityException unused) {
                }
            }
            int length = ri1VarArrY.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ri1 ri1Var = ri1VarArrY[i2];
                    Method method2 = ri1Var.g;
                    if (ri1Var.v() || ri1Var.w() || (ri1Var.e & 2251799813685248L) != 0) {
                        z2 = false;
                    } else {
                        i2++;
                    }
                } else {
                    z2 = true;
                }
            }
        }
        if (ipVar.C != null) {
            z2 = false;
        }
        if (z2) {
            for (ri1 ri1Var2 : ri1VarArrY) {
                if (ri1Var2.j != null || ri1Var2.l != null || !Modifier.isPublic(ri1Var2.c.getModifiers())) {
                    z2 = false;
                    break;
                }
            }
        }
        if (z2 && (str = ipVar.y) != null && !str.isEmpty()) {
            z2 = false;
        }
        if (!z2) {
            return super.G(cls, type, z3, hd3Var);
        }
        if (Modifier.isInterface(modifiers) || Modifier.isAbstract(modifiers) || (constructorK = xp.K(cls, true)) == null) {
            constructorK = null;
        } else {
            try {
                constructorK.setAccessible(true);
            } catch (SecurityException unused2) {
            }
        }
        Class[] clsArr = ipVar.f;
        if (clsArr == null || clsArr.length == 0) {
            return (z3 || constructorK != null) ? m0(cls, type, z3, zD, modifiers, ipVar, ri1VarArrY, constructorK) : super.G(cls, type, false, hd3Var);
        }
        return J(cls, ipVar.a, clsArr, ipVar.g, ipVar.h, ri1VarArrY);
    }

    public final void b0(String str, uy2 uy2Var, int i2, int i3, int i4, int i5, int i6) {
        mi2 mi2Var = new mi2();
        uy2Var.y(25, 0);
        uy2Var.y(25, i2);
        uy2Var.y(25, 0);
        uy2Var.h(180, str, "objectClass", "Ljava/lang/Class;");
        uy2Var.y(22, i5);
        uy2Var.v(182, str, "checkAutoType", t, false);
        uy2Var.l(89);
        uy2Var.y(58, i6);
        uy2Var.n(198, mi2Var);
        uy2Var.y(25, i6);
        String str2 = b0.q;
        uy2Var.v(185, str2, "getObjectClass", "()Ljava/lang/Class;", true);
        uy2Var.y(25, 0);
        uy2Var.h(180, str, "objectClass", "Ljava/lang/Class;");
        uy2Var.n(165, mi2Var);
        uy2Var.y(25, i6);
        uy2Var.y(25, i2);
        uy2Var.y(25, i3);
        uy2Var.y(25, i4);
        uy2Var.y(22, i5);
        uy2Var.v(185, str2, "readJSONBObject", m, true);
        uy2Var.l(176);
        uy2Var.o(mi2Var);
    }

    public final void c0(uy2 uy2Var, d93$b d93_b, String str, String str2, int i2, boolean z, Constructor constructor, Supplier supplier) {
        Class cls = d93_b.a;
        boolean z2 = Modifier.isPublic(cls.getModifiers()) && !this.f.d(cls);
        if (constructor != null && z2 && Modifier.isPublic(constructor.getModifiers())) {
            n0(uy2Var, str2, constructor);
        } else {
            if (supplier != null) {
                uy2Var.y(25, 0);
                uy2Var.h(180, str, "creator", "Ljava/util/function/Supplier;");
                uy2Var.v(185, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
            } else {
                uy2Var.y(25, 0);
                uy2Var.y(25, 1);
                uy2Var.y(22, i2);
                uy2Var.v(182, b0.p, "features", "(J)J", false);
                uy2Var.v(182, str, "createInstance", "(J)Ljava/lang/Object;", false);
            }
            if (z2) {
                uy2Var.x(192, str2);
            }
        }
        if (d93_b.f) {
            mi2 mi2Var = new mi2();
            new mi2();
            uy2Var.y(25, 1);
            uy2Var.v(182, b0.p, "isInitStringFieldAsEmpty", "()Z", false);
            uy2Var.n(153, mi2Var);
            uy2Var.l(89);
            uy2Var.y(25, 0);
            uy2Var.l(95);
            uy2Var.v(182, str, "initStringFieldAsEmpty", "(Ljava/lang/Object;)V", false);
            uy2Var.o(mi2Var);
        }
    }

    public final void d0(ri1[] ri1VarArr, ya0 ya0Var, String str) {
        if (str == b0.r) {
            for (int i2 = 0; i2 < ri1VarArr.length; i2++) {
                ya0Var.e(1, wc0.a(i2), b0.N);
            }
            for (int i3 = 0; i3 < ri1VarArr.length; i3++) {
                ya0Var.e(1, a0(i3), b0.R);
            }
        }
        for (int i4 = 0; i4 < ri1VarArr.length; i4++) {
            if (List.class.isAssignableFrom(ri1VarArr[i4].c)) {
                ya0Var.e(1, Z(i4), b0.R);
            }
        }
    }

    public final void e0(ri1[] ri1VarArr, String str, boolean z, int i2, int i3, uy2 uy2Var, String str2) {
        if (str2 == b0.r && z) {
            for (int i4 = 0; i4 < ri1VarArr.length; i4++) {
                uy2Var.y(25, i2);
                uy2Var.y(25, i3);
                if (i4 == 0) {
                    uy2Var.l(3);
                } else if (i4 == 1) {
                    uy2Var.l(4);
                } else if (i4 == 2) {
                    uy2Var.l(5);
                } else if (i4 == 3) {
                    uy2Var.l(6);
                } else if (i4 == 4) {
                    uy2Var.l(7);
                } else if (i4 == 5) {
                    uy2Var.l(8);
                } else if (i4 >= 128) {
                    uy2Var.m(17, i4);
                } else {
                    uy2Var.m(16, i4);
                }
                uy2Var.l(50);
                uy2Var.h(181, str, wc0.a(i4), b0.N);
            }
        }
    }

    public final void f0(ri1[] ri1VarArr, ya0 ya0Var, String str, x63 x63Var) {
        uy2 uy2VarF = ya0Var.f(1, "getFieldReader", "(J)" + b0.N, 512);
        mi2 mi2Var = new mi2();
        if (ri1VarArr.length > 6) {
            TreeMap treeMap = new TreeMap();
            int i2 = 0;
            while (true) {
                long[] jArr = x63Var.p;
                if (i2 >= jArr.length) {
                    break;
                }
                long j2 = jArr[i2];
                ((List) treeMap.computeIfAbsent(Integer.valueOf((int) (j2 ^ (j2 >>> 32))), new a93())).add(Long.valueOf(j2));
                i2++;
            }
            int size = treeMap.size();
            int[] iArr = new int[size];
            Iterator it = treeMap.keySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = ((Integer) it.next()).intValue();
                i3++;
            }
            Arrays.sort(iArr);
            uy2VarF.y(22, 1);
            uy2VarF.y(22, 1);
            uy2VarF.y(16, 32);
            uy2VarF.l(125);
            uy2VarF.l(131);
            uy2VarF.l(136);
            uy2VarF.y(54, 3);
            mi2 mi2Var2 = new mi2();
            mi2[] mi2VarArr = new mi2[size];
            for (int i4 = 0; i4 < size; i4++) {
                mi2VarArr[i4] = new mi2();
            }
            uy2VarF.y(21, 3);
            uy2VarF.t(mi2Var2, iArr, mi2VarArr);
            for (int i5 = 0; i5 < size; i5++) {
                uy2VarF.o(mi2VarArr[i5]);
                Iterator it2 = ((List) treeMap.get(Integer.valueOf(iArr[i5]))).iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Long) it2.next()).longValue();
                    uy2VarF.y(22, 1);
                    uy2VarF.q(jLongValue);
                    uy2VarF.l(148);
                    uy2VarF.n(154, mi2Var2);
                    short s2 = x63Var.q[Arrays.binarySearch(x63Var.p, jLongValue)];
                    uy2VarF.y(25, 0);
                    uy2VarF.h(180, str, wc0.a(s2), b0.N);
                    uy2VarF.n(167, mi2Var);
                    mi2VarArr = mi2VarArr;
                }
                uy2VarF.n(167, mi2Var2);
            }
            uy2VarF.o(mi2Var2);
        } else {
            for (int i6 = 0; i6 < ri1VarArr.length; i6++) {
                mi2 mi2Var3 = new mi2();
                mi2 mi2Var4 = new mi2();
                ri1 ri1Var = ri1VarArr[i6];
                String str2 = ri1Var.b;
                long j3 = ri1Var.n;
                uy2VarF.y(22, 1);
                uy2VarF.q(j3);
                uy2VarF.l(148);
                uy2VarF.n(154, mi2Var3);
                uy2VarF.o(mi2Var4);
                uy2VarF.y(25, 0);
                uy2VarF.h(180, str, wc0.a(i6), b0.N);
                uy2VarF.n(167, mi2Var);
                uy2VarF.o(mi2Var3);
            }
        }
        uy2VarF.l(1);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var);
        uy2VarF.l(176);
        uy2VarF.u(5, 5);
    }

    public final void g0(ri1[] ri1VarArr, ya0 ya0Var, String str, x63 x63Var) {
        uy2 uy2VarF = ya0Var.f(1, "getFieldReaderLCase", "(J)" + b0.N, 512);
        mi2 mi2Var = new mi2();
        if (ri1VarArr.length > 6) {
            TreeMap treeMap = new TreeMap();
            int i2 = 0;
            while (true) {
                long[] jArr = x63Var.r;
                if (i2 >= jArr.length) {
                    break;
                }
                long j2 = jArr[i2];
                ((List) treeMap.computeIfAbsent(Integer.valueOf((int) (j2 ^ (j2 >>> 32))), new b93())).add(Long.valueOf(j2));
                i2++;
            }
            int size = treeMap.size();
            int[] iArr = new int[size];
            Iterator it = treeMap.keySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = ((Integer) it.next()).intValue();
                i3++;
            }
            Arrays.sort(iArr);
            uy2VarF.y(22, 1);
            uy2VarF.y(22, 1);
            uy2VarF.y(16, 32);
            uy2VarF.l(125);
            uy2VarF.l(131);
            uy2VarF.l(136);
            uy2VarF.y(54, 3);
            mi2 mi2Var2 = new mi2();
            mi2[] mi2VarArr = new mi2[size];
            for (int i4 = 0; i4 < size; i4++) {
                mi2VarArr[i4] = new mi2();
            }
            uy2VarF.y(21, 3);
            uy2VarF.t(mi2Var2, iArr, mi2VarArr);
            for (int i5 = 0; i5 < size; i5++) {
                uy2VarF.o(mi2VarArr[i5]);
                Iterator it2 = ((List) treeMap.get(Integer.valueOf(iArr[i5]))).iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Long) it2.next()).longValue();
                    uy2VarF.y(22, 1);
                    uy2VarF.q(jLongValue);
                    uy2VarF.l(148);
                    uy2VarF.n(154, mi2Var2);
                    short s2 = x63Var.s[Arrays.binarySearch(x63Var.r, jLongValue)];
                    uy2VarF.y(25, 0);
                    uy2VarF.h(180, str, wc0.a(s2), b0.N);
                    uy2VarF.n(167, mi2Var);
                    mi2VarArr = mi2VarArr;
                }
                uy2VarF.n(167, mi2Var2);
            }
            uy2VarF.o(mi2Var2);
        } else {
            for (int i6 = 0; i6 < ri1VarArr.length; i6++) {
                mi2 mi2Var3 = new mi2();
                mi2 mi2Var4 = new mi2();
                ri1 ri1Var = ri1VarArr[i6];
                String str2 = ri1Var.b;
                long j3 = ri1Var.o;
                uy2VarF.y(22, 1);
                uy2VarF.q(j3);
                uy2VarF.l(148);
                uy2VarF.n(154, mi2Var3);
                uy2VarF.o(mi2Var4);
                uy2VarF.y(25, 0);
                uy2VarF.h(180, str, wc0.a(i6), b0.N);
                uy2VarF.n(167, mi2Var);
                uy2VarF.o(mi2Var3);
            }
        }
        uy2VarF.l(1);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var);
        uy2VarF.l(176);
        uy2VarF.u(5, 5);
    }

    public final void h0(d93$b d93_b, Constructor constructor, long j2, String str, ri1[] ri1VarArr, ya0 ya0Var, String str2, x63 x63Var) {
        mi2 mi2Var;
        mi2 mi2Var2;
        mi2 mi2Var3;
        int i2;
        int i3;
        int i4;
        int i5;
        uy2 uy2Var;
        int i6;
        int i7;
        uy2 uy2Var2;
        int i8;
        int i9;
        ri1[] ri1VarArr2 = ri1VarArr;
        Class cls = d93_b.a;
        boolean z = (j2 & xf2$d.FieldBased.mask) != 0;
        uy2 uy2VarF = ya0Var.f(1, "readJSONBObject", m, 2048);
        b0(str2, uy2VarF, 1, 2, 3, 4, 15);
        HashMap map = new HashMap();
        mi2 mi2Var4 = new mi2();
        uy2VarF.y(25, 1);
        String str3 = b0.p;
        uy2VarF.v(182, str3, "nextIfNull", "()Z", false);
        uy2VarF.n(153, mi2Var4);
        uy2VarF.l(1);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var4);
        if (!Serializable.class.isAssignableFrom(cls)) {
            uy2VarF.y(25, 1);
            uy2VarF.y(25, 0);
            uy2VarF.h(180, str2, "objectClass", "Ljava/lang/Class;");
            uy2VarF.v(182, str3, "errorOnNoneSerializable", "(Ljava/lang/Class;)V", false);
        }
        mi2 mi2Var5 = new mi2();
        mi2 mi2Var6 = new mi2();
        mi2 mi2Var7 = new mi2();
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str3, "isArray", "()Z", false);
        uy2VarF.n(153, mi2Var5);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str3, "isSupportBeanArray", "()Z", false);
        uy2VarF.n(153, mi2Var7);
        uy2VarF.o(mi2Var6);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str3, "startArray", "()I", false);
        int i10 = 7;
        uy2VarF.y(54, 7);
        boolean z2 = z;
        mi2 mi2Var8 = mi2Var5;
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var.c);
        uy2VarF.y(58, 6);
        mi2 mi2Var9 = new mi2();
        char c = 180;
        boolean z3 = false;
        int iK0 = 16;
        int i11 = 0;
        while (i11 < ri1VarArr2.length) {
            uy2VarF.y(21, i10);
            int i12 = i11 + 1;
            uy2VarF.p(i12);
            uy2VarF.n(161, mi2Var9);
            iK0 = k0(d93_b, ri1VarArr2[i11], z2, str2, uy2VarF, 0, 1, 6, 4, iK0, map, 12, 13, i11, true, str);
            i11 = i12;
            mi2Var9 = mi2Var9;
            i10 = i10;
            mi2Var8 = mi2Var8;
            c = 180;
            z3 = false;
        }
        mi2 mi2Var10 = mi2Var9;
        o0(uy2VarF, 1, ri1VarArr2.length, 7, 13, mi2Var10);
        uy2VarF.o(mi2Var10);
        uy2VarF.y(25, 6);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var7);
        uy2VarF.o(mi2Var8);
        x63 x63Var2 = x63Var;
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var.c);
        uy2VarF.y(58, 6);
        uy2VarF.y(25, 1);
        String str4 = b0.p;
        uy2VarF.v(182, str4, "nextIfObjectStart", "()Z", false);
        uy2VarF.l(87);
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var2.c);
        boolean z4 = z2;
        uy2VarF.y(58, 6);
        mi2 mi2Var11 = new mi2();
        mi2 mi2Var12 = new mi2();
        mi2 mi2Var13 = new mi2();
        uy2VarF.l(3);
        uy2VarF.y(54, 8);
        uy2VarF.o(mi2Var11);
        uy2VarF.y(25, 1);
        mi2 mi2Var14 = mi2Var13;
        uy2VarF.v(182, str4, "nextIfObjectEnd", "()Z", false);
        uy2VarF.n(154, mi2Var12);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str4, "readFieldNameHashCode", "()J", false);
        uy2VarF.l(92);
        int i13 = 9;
        uy2VarF.y(55, 9);
        uy2VarF.l(9);
        uy2VarF.l(148);
        uy2VarF.n(153, mi2Var14);
        mi2 mi2Var15 = new mi2();
        int i14 = 22;
        uy2VarF.y(22, 9);
        uy2VarF.y(25, 0);
        uy2VarF.h(180, str2, "typeKeyHashCode", "J");
        uy2VarF.l(148);
        uy2VarF.n(154, mi2Var15);
        uy2VarF.y(22, 9);
        uy2VarF.l(9);
        uy2VarF.l(148);
        uy2VarF.n(153, mi2Var15);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        mi2 mi2Var16 = mi2Var11;
        mi2 mi2Var17 = mi2Var12;
        uy2VarF.v(182, str2, "autoType", "(" + b0.P + ")Ljava/lang/Object;", false);
        uy2 uy2Var3 = uy2VarF;
        uy2Var3.y(58, 6);
        uy2Var3.n(167, mi2Var17);
        uy2Var3.o(mi2Var15);
        if (ri1VarArr2.length > 6) {
            TreeMap treeMap = new TreeMap();
            int i15 = 0;
            while (true) {
                long[] jArr = x63Var2.p;
                if (i15 >= jArr.length) {
                    break;
                }
                long j3 = jArr[i15];
                ((List) treeMap.computeIfAbsent(Integer.valueOf((int) (j3 ^ (j3 >>> 32))), new c93())).add(Long.valueOf(j3));
                i15++;
            }
            int size = treeMap.size();
            int[] iArr = new int[size];
            Iterator it = treeMap.keySet().iterator();
            int i16 = 0;
            while (it.hasNext()) {
                iArr[i16] = ((Integer) it.next()).intValue();
                i16++;
            }
            Arrays.sort(iArr);
            uy2Var3.y(22, 9);
            uy2Var3.y(22, 9);
            uy2Var3.y(16, 32);
            uy2Var3.l(125);
            uy2Var3.l(131);
            uy2Var3.l(136);
            uy2Var3.y(54, 11);
            mi2 mi2Var18 = new mi2();
            mi2[] mi2VarArr = new mi2[size];
            for (int i17 = 0; i17 < size; i17++) {
                mi2VarArr[i17] = new mi2();
            }
            uy2Var3.y(21, 11);
            uy2Var3.t(mi2Var18, iArr, mi2VarArr);
            int i18 = 0;
            while (i18 < size) {
                uy2Var3.o(mi2VarArr[i18]);
                Iterator it2 = ((List) treeMap.get(Integer.valueOf(iArr[i18]))).iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Long) it2.next()).longValue();
                    uy2Var3.y(i14, i13);
                    uy2Var3.q(jLongValue);
                    uy2Var3.l(148);
                    uy2Var3.n(154, mi2Var18);
                    short s2 = x63Var2.q[Arrays.binarySearch(x63Var2.p, jLongValue)];
                    int i19 = i18;
                    ri1 ri1Var = ri1VarArr2[s2];
                    mi2 mi2Var19 = mi2Var14;
                    uy2 uy2Var4 = uy2Var3;
                    boolean z5 = z4;
                    iK0 = k0(d93_b, ri1Var, z5, str2, uy2Var4, 0, 1, 6, 4, iK0, map, 12, 13, s2, true, str);
                    uy2Var4.n(167, mi2Var19);
                    treeMap = treeMap;
                    size = size;
                    iArr = iArr;
                    i18 = i19;
                    mi2VarArr = mi2VarArr;
                    mi2Var16 = mi2Var16;
                    mi2Var17 = mi2Var17;
                    mi2Var18 = mi2Var18;
                    i14 = 22;
                    i13 = 9;
                    x63Var2 = x63Var;
                    mi2Var14 = mi2Var19;
                    z4 = z5;
                    uy2Var3 = uy2Var4;
                    ri1VarArr2 = ri1VarArr;
                }
                uy2 uy2Var5 = uy2Var3;
                mi2 mi2Var20 = mi2Var14;
                uy2Var5.n(167, mi2Var20);
                i18++;
                size = size;
                i14 = 22;
                i13 = 9;
                x63Var2 = x63Var;
                mi2Var14 = mi2Var20;
                z4 = z4;
                uy2Var3 = uy2Var5;
                ri1VarArr2 = ri1VarArr;
            }
            uy2 uy2Var6 = uy2Var3;
            mi2Var = mi2Var17;
            mi2Var2 = mi2Var16;
            mi2Var3 = mi2Var14;
            i2 = 167;
            uy2Var6.o(mi2Var18);
            mi2 mi2Var21 = new mi2();
            if ((j2 & xf2$d.SupportSmartMatch.mask) == 0) {
                i8 = 25;
                i9 = 1;
                uy2Var6.y(25, 1);
                uy2Var6.y(22, 4);
                uy2Var6.v(182, b0.p, "isSupportSmartMatch", "(J)Z", false);
                uy2Var2 = uy2Var6;
                uy2Var2.n(153, mi2Var21);
            } else {
                uy2Var2 = uy2Var6;
                i8 = 25;
                i9 = 1;
            }
            uy2Var2.y(i8, 0);
            uy2Var2.y(i8, i9);
            uy2 uy2Var7 = uy2Var2;
            uy2Var7.v(182, b0.p, "getNameHashCodeLCase", "()J", false);
            uy2Var7.v(185, b0.q, "getFieldReaderLCase", n, true);
            uy2Var2.l(89);
            uy2Var2.y(58, 14);
            uy2Var2.n(198, mi2Var21);
            uy2Var2.y(i8, 14);
            uy2Var2.y(i8, i9);
            uy2Var2.y(i8, 6);
            uy2Var7.v(182, b0.o, "readFieldValueJSONB", o, false);
            uy2Var7.n(167, mi2Var3);
            uy2Var7.o(mi2Var21);
            i7 = i8;
            i6 = 0;
            uy2Var = uy2Var7;
        } else {
            HashMap map2 = map;
            uy2 uy2Var8 = uy2Var3;
            int i20 = 22;
            mi2Var = mi2Var17;
            mi2Var2 = mi2Var16;
            boolean z6 = z4;
            mi2Var3 = mi2Var14;
            boolean z7 = false;
            char c2 = 6;
            i2 = 167;
            char c3 = 25;
            int i21 = 0;
            char c4 = 4;
            while (i21 < ri1VarArr.length) {
                mi2 mi2Var22 = new mi2();
                ri1 ri1Var2 = ri1VarArr[i21];
                long jA = wq1.a(ri1Var2.b);
                uy2Var8.y(i20, 9);
                uy2Var8.q(jA);
                uy2Var8.l(148);
                uy2Var8.n(154, mi2Var22);
                uy2 uy2Var9 = uy2Var8;
                iK0 = k0(d93_b, ri1Var2, z6, str2, uy2Var9, 0, 1, 6, 4, iK0, map2, 12, 13, i21, true, str);
                i2 = 167;
                uy2Var9.n(167, mi2Var3);
                uy2Var9.o(mi2Var22);
                i21++;
                uy2Var8 = uy2Var9;
                z6 = z6;
                c3 = 25;
                i20 = 22;
                z7 = false;
                map2 = map2;
                c2 = 6;
                c4 = 4;
            }
            HashMap map3 = map2;
            boolean z8 = z6;
            uy2 uy2Var10 = uy2Var8;
            mi2 mi2Var23 = new mi2();
            if ((j2 & xf2$d.SupportSmartMatch.mask) == 0) {
                i3 = 25;
                i4 = 1;
                uy2Var10.y(25, 1);
                i5 = 22;
                uy2Var10.y(22, 4);
                uy2Var10.v(182, b0.p, "isSupportSmartMatch", "(J)Z", false);
                uy2Var10.n(153, mi2Var23);
            } else {
                i3 = 25;
                i4 = 1;
                i5 = 22;
            }
            uy2Var10.y(i3, i4);
            uy2Var10.v(182, b0.p, "getNameHashCodeLCase", "()J", false);
            int i22 = 9;
            uy2Var10.y(55, 9);
            int i23 = 0;
            while (i23 < ri1VarArr.length) {
                mi2 mi2Var24 = new mi2();
                ri1 ri1Var3 = ri1VarArr[i23];
                long jA2 = wq1.a(ri1Var3.b);
                uy2Var10.y(i5, i22);
                uy2Var10.q(jA2);
                uy2Var10.l(148);
                uy2Var10.n(154, mi2Var24);
                boolean z9 = z8;
                HashMap map4 = map3;
                int i24 = i22;
                uy2 uy2Var11 = uy2Var10;
                iK0 = k0(d93_b, ri1Var3, z9, str2, uy2Var11, 0, 1, 6, 4, iK0, map4, 12, 13, i23, false, str);
                i2 = 167;
                uy2Var11.n(167, mi2Var3);
                uy2Var11.o(mi2Var24);
                i23++;
                map3 = map4;
                i5 = i5;
                mi2Var23 = mi2Var23;
                i3 = 25;
                i4 = 1;
                z8 = z9;
                uy2Var10 = uy2Var11;
                i22 = i24;
            }
            uy2Var = uy2Var10;
            uy2Var.o(mi2Var23);
            i6 = 0;
            i7 = 25;
        }
        uy2Var.y(i7, i6);
        uy2Var.y(i7, 1);
        uy2Var.y(i7, 6);
        uy2 uy2Var12 = uy2Var;
        uy2Var12.v(182, b0.r, "processExtra", s, false);
        uy2Var12.n(i2, mi2Var3);
        uy2Var12.o(mi2Var3);
        uy2Var12.k(8, 1);
        uy2Var12.n(i2, mi2Var2);
        uy2Var12.o(mi2Var);
        uy2Var12.y(i7, 6);
        uy2Var12.l(176);
        uy2Var12.u(5, 10);
    }

    public final void i0(d93$b d93_b, Constructor constructor, long j2, String str, ri1[] ri1VarArr, ya0 ya0Var, String str2, x63 x63Var) {
        int i2 = 0;
        boolean z = (j2 & xf2$d.FieldBased.mask) != 0;
        uy2 uy2VarF = ya0Var.f(1, "readArrayMappingJSONBObject", m, 512);
        b0(str2, uy2VarF, 1, 2, 3, 4, 10);
        HashMap map = new HashMap();
        mi2 mi2Var = new mi2();
        int i3 = 25;
        uy2VarF.y(25, 1);
        String str3 = b0.p;
        uy2VarF.v(182, str3, "nextIfNull", "()Z", false);
        uy2VarF.n(153, mi2Var);
        uy2VarF.l(1);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str3, "startArray", "()I", false);
        int i4 = 7;
        uy2VarF.y(54, 7);
        boolean z2 = z;
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var.c);
        uy2 uy2Var = uy2VarF;
        int i5 = 6;
        uy2Var.y(58, 6);
        mi2 mi2Var2 = new mi2();
        int iK0 = 11;
        while (i2 < ri1VarArr.length) {
            uy2Var.y(21, i4);
            int i6 = i2 + 1;
            uy2Var.p(i6);
            uy2Var.n(161, mi2Var2);
            int i7 = i3;
            uy2 uy2Var2 = uy2Var;
            iK0 = k0(d93_b, ri1VarArr[i2], z2, str2, uy2Var2, 0, 1, 6, 4, iK0, map, 8, 9, i2, true, str);
            i3 = i7;
            mi2Var2 = mi2Var2;
            i5 = i5;
            uy2Var = uy2Var2;
            i2 = i6;
            i4 = 7;
        }
        mi2 mi2Var3 = mi2Var2;
        o0(uy2Var, 1, ri1VarArr.length, 7, 9, mi2Var3);
        uy2Var.o(mi2Var3);
        uy2Var.y(i3, i5);
        uy2Var.l(176);
        uy2Var.u(5, 10);
    }

    public final void j0(d93$b d93_b, Constructor constructor, long j2, String str, ri1[] ri1VarArr, ya0 ya0Var, String str2, x63 x63Var) {
        mi2 mi2Var;
        mi2 mi2Var2;
        int i2;
        int i3;
        mi2 mi2Var3;
        char c;
        int i4;
        int i5;
        x63 x63Var2 = x63Var;
        boolean z = (j2 & xf2$d.FieldBased.mask) != 0;
        String str3 = m;
        uy2 uy2VarF = ya0Var.f(1, "readObject", str3, 2048);
        HashMap map = new HashMap();
        mi2 mi2Var4 = new mi2();
        uy2VarF.y(25, 1);
        String str4 = b0.p;
        uy2VarF.v(182, str4, "isJSONB", "()Z", false);
        uy2VarF.n(153, mi2Var4);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(22, 4);
        uy2VarF.v(182, str2, "readJSONBObject", str3, false);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var4);
        mi2 mi2Var5 = new mi2();
        mi2 mi2Var6 = new mi2();
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str4, "isArray", "()Z", false);
        uy2VarF.n(153, mi2Var5);
        if ((j2 & xf2$d.SupportArrayToBean.mask) == 0) {
            uy2VarF.y(25, 1);
            uy2VarF.y(22, 4);
            uy2VarF.v(182, str4, "isSupportBeanArray", "(J)Z", false);
            uy2VarF.n(153, mi2Var6);
        }
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str4, "nextIfArrayStart", "()Z", false);
        boolean z2 = z;
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var2.c);
        int i6 = 6;
        uy2VarF.y(58, 6);
        int iK0 = 14;
        int i7 = 0;
        while (i7 < ri1VarArr.length) {
            int i8 = i7;
            HashMap map2 = map;
            iK0 = k0(d93_b, ri1VarArr[i8], z2, str2, uy2VarF, 0, 1, 6, 4, iK0, map2, 11, 12, i8, false, str);
            i7 = i8 + 1;
            i6 = i6;
            map = map2;
        }
        HashMap map3 = map;
        int i9 = i6;
        int i10 = iK0;
        uy2VarF.y(25, 1);
        String str5 = b0.p;
        uy2VarF.v(182, str5, "nextIfArrayEnd", "()Z", false);
        uy2VarF.l(87);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str5, "nextIfComma", "()Z", false);
        uy2VarF.l(87);
        uy2VarF.y(25, i9);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var6);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(22, 4);
        uy2VarF.v(182, str2, "processObjectInputSingleItemArray", m, false);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var5);
        mi2 mi2Var7 = new mi2();
        mi2 mi2Var8 = new mi2();
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str5, "nextIfObjectStart", "()Z", false);
        uy2VarF.n(154, mi2Var7);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str5, "nextIfNullOrEmptyString", "()Z", false);
        uy2VarF.n(153, mi2Var7);
        uy2VarF.l(1);
        uy2VarF.y(58, i9);
        uy2VarF.n(167, mi2Var8);
        uy2VarF.o(mi2Var7);
        c0(uy2VarF, d93_b, str2, str, 4, z2, constructor, x63Var2.c);
        uy2VarF.y(58, i9);
        mi2 mi2Var9 = new mi2();
        mi2 mi2Var10 = new mi2();
        mi2 mi2Var11 = new mi2();
        uy2VarF.l(3);
        uy2VarF.y(54, 7);
        uy2VarF.o(mi2Var9);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str5, "nextIfObjectEnd", "()Z", false);
        uy2VarF.n(154, mi2Var10);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str5, "readFieldNameHashCode", "()J", false);
        uy2VarF.l(92);
        uy2VarF.y(55, 8);
        uy2VarF.q(-1L);
        uy2VarF.l(148);
        uy2VarF.n(153, mi2Var10);
        mi2 mi2Var12 = new mi2();
        uy2VarF.y(21, 7);
        uy2VarF.n(154, mi2Var12);
        uy2VarF.y(22, 8);
        uy2VarF.q(w63.a);
        uy2VarF.l(148);
        uy2VarF.n(154, mi2Var12);
        if ((j2 & xf2$d.SupportAutoType.mask) == 0) {
            uy2VarF.y(25, 1);
            uy2VarF.y(22, 4);
            uy2VarF.v(182, str5, "isSupportAutoTypeOrHandler", "(J)Z", false);
            uy2VarF.n(153, mi2Var12);
        }
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 0);
        uy2VarF.h(180, str2, "objectClass", "Ljava/lang/Class;");
        uy2VarF.y(22, 4);
        uy2VarF.v(182, b0.r, "auoType", "(" + b0.a(xf2.class) + "Ljava/lang/Class;J)Ljava/lang/Object;", false);
        uy2VarF.l(176);
        uy2VarF.o(mi2Var12);
        if (ri1VarArr.length > i9) {
            TreeMap treeMap = new TreeMap();
            int i11 = 0;
            while (true) {
                long[] jArr = x63Var2.p;
                if (i11 >= jArr.length) {
                    break;
                }
                long j3 = jArr[i11];
                ((List) treeMap.computeIfAbsent(Integer.valueOf((int) ((j3 >>> 32) ^ j3)), new z83())).add(Long.valueOf(j3));
                i11++;
            }
            int size = treeMap.size();
            int[] iArr = new int[size];
            Iterator it = treeMap.keySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                iArr[i12] = ((Integer) it.next()).intValue();
                i12++;
            }
            Arrays.sort(iArr);
            uy2VarF.y(22, 8);
            uy2VarF.y(22, 8);
            uy2VarF.y(16, 32);
            uy2VarF.l(125);
            uy2VarF.l(131);
            uy2VarF.l(136);
            uy2VarF.y(54, 10);
            mi2 mi2Var13 = new mi2();
            mi2[] mi2VarArr = new mi2[size];
            for (int i13 = 0; i13 < size; i13++) {
                mi2VarArr[i13] = new mi2();
            }
            uy2VarF.y(21, 10);
            uy2VarF.t(mi2Var13, iArr, mi2VarArr);
            int iK1 = i10;
            int i14 = 0;
            while (i14 < size) {
                uy2VarF.o(mi2VarArr[i14]);
                Iterator it2 = ((List) treeMap.get(Integer.valueOf(iArr[i14]))).iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Long) it2.next()).longValue();
                    uy2VarF.y(22, 8);
                    uy2VarF.q(jLongValue);
                    uy2VarF.l(148);
                    uy2VarF.n(154, mi2Var13);
                    short s2 = x63Var2.q[Arrays.binarySearch(x63Var2.p, jLongValue)];
                    HashMap map4 = map3;
                    mi2 mi2Var14 = mi2Var11;
                    iK1 = k0(d93_b, ri1VarArr[s2], z2, str2, uy2VarF, 0, 1, 6, 4, iK1, map4, 11, 12, s2, false, str);
                    uy2VarF.n(167, mi2Var14);
                    x63Var2 = x63Var;
                    mi2Var10 = mi2Var10;
                    mi2Var11 = mi2Var14;
                    map3 = map4;
                    treeMap = treeMap;
                    iArr = iArr;
                    i14 = i14;
                }
                uy2VarF.n(167, mi2Var11);
                i14++;
                x63Var2 = x63Var;
                mi2Var10 = mi2Var10;
            }
            mi2Var = mi2Var10;
            mi2Var2 = mi2Var11;
            uy2VarF.o(mi2Var13);
            mi2 mi2Var15 = new mi2();
            if ((j2 & xf2$d.SupportSmartMatch.mask) == 0) {
                i5 = 25;
                uy2VarF.y(25, 1);
                uy2VarF.y(22, 4);
                uy2VarF.v(182, b0.p, "isSupportSmartMatch", "(J)Z", false);
                uy2VarF.n(153, mi2Var15);
            } else {
                i5 = 25;
            }
            uy2VarF.y(i5, 0);
            uy2VarF.y(i5, 1);
            uy2VarF.v(182, b0.p, "getNameHashCodeLCase", "()J", false);
            uy2VarF.v(185, b0.q, "getFieldReaderLCase", n, true);
            uy2VarF.l(89);
            uy2VarF.y(58, 13);
            uy2VarF.n(198, mi2Var15);
            uy2VarF.y(25, 13);
            uy2VarF.y(25, 1);
            uy2VarF.y(25, 6);
            uy2VarF.v(182, b0.o, "readFieldValue", o, false);
            uy2VarF.n(167, mi2Var2);
            uy2VarF.o(mi2Var15);
        } else {
            mi2Var = mi2Var10;
            mi2Var2 = mi2Var11;
            int i15 = 167;
            int iK2 = i10;
            int i16 = 0;
            while (i16 < ri1VarArr.length) {
                mi2 mi2Var16 = new mi2();
                mi2 mi2Var17 = new mi2();
                ri1 ri1Var = ri1VarArr[i16];
                String str6 = ri1Var.b;
                long j4 = ri1Var.n;
                uy2VarF.y(22, 8);
                uy2VarF.q(j4);
                uy2VarF.l(148);
                uy2VarF.n(154, mi2Var16);
                uy2VarF.o(mi2Var17);
                int i17 = i16;
                int i18 = i15;
                iK2 = k0(d93_b, ri1Var, z2, str2, uy2VarF, 0, 1, 6, 4, iK2, map3, 11, 12, i17, false, str);
                uy2VarF.n(i18, mi2Var2);
                uy2VarF.o(mi2Var16);
                i16 = i17 + 1;
                i15 = i18;
            }
            int i19 = iK2;
            HashMap map5 = map3;
            mi2 mi2Var18 = new mi2();
            if ((j2 & xf2$d.SupportSmartMatch.mask) == 0) {
                i2 = 1;
                i3 = 25;
                uy2VarF.y(25, 1);
                uy2VarF.y(22, 4);
                uy2VarF.v(182, b0.p, "isSupportSmartMatch", "(J)Z", false);
                uy2VarF.n(153, mi2Var18);
            } else {
                i2 = 1;
                i3 = 25;
            }
            uy2VarF.y(i3, i2);
            uy2VarF.v(182, b0.p, "getNameHashCodeLCase", "()J", false);
            uy2VarF.y(55, 8);
            int iK3 = i19;
            int i20 = 0;
            while (i20 < ri1VarArr.length) {
                mi2 mi2Var19 = new mi2();
                mi2 mi2Var20 = new mi2();
                ri1 ri1Var2 = ri1VarArr[i20];
                String str7 = ri1Var2.b;
                long j5 = ri1Var2.n;
                long j6 = ri1Var2.o;
                uy2VarF.y(22, 8);
                uy2VarF.q(j5);
                uy2VarF.l(148);
                uy2VarF.n(153, mi2Var20);
                if (j6 != j5) {
                    uy2VarF.y(22, 8);
                    uy2VarF.q(j6);
                    uy2VarF.l(148);
                    mi2Var3 = mi2Var19;
                    c = 154;
                    uy2VarF.n(154, mi2Var3);
                    i4 = 167;
                } else {
                    mi2Var3 = mi2Var19;
                    c = 154;
                    i4 = 167;
                    uy2VarF.n(167, mi2Var3);
                }
                uy2VarF.o(mi2Var20);
                HashMap map6 = map5;
                int i21 = i20;
                iK3 = k0(d93_b, ri1Var2, z2, str2, uy2VarF, 0, 1, 6, 4, iK3, map6, 11, 12, i21, false, str);
                uy2VarF.n(i4, mi2Var2);
                uy2VarF.o(mi2Var3);
                i20 = i21 + 1;
                map5 = map6;
            }
            uy2VarF.o(mi2Var18);
        }
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 6);
        uy2VarF.v(182, b0.r, "processExtra", s, false);
        uy2VarF.n(167, mi2Var2);
        uy2VarF.o(mi2Var2);
        uy2VarF.k(7, 1);
        uy2VarF.n(167, mi2Var9);
        uy2VarF.o(mi2Var);
        uy2VarF.o(mi2Var8);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, b0.p, "nextIfComma", "()Z", false);
        uy2VarF.l(87);
        uy2VarF.y(25, 6);
        uy2VarF.l(176);
        uy2VarF.u(5, 10);
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0997  */
    /* JADX WARN: Code duplicated, block: B:184:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:210:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:211:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0c66  */
    /* JADX WARN: Code duplicated, block: B:274:0x0e9e  */
    /* JADX WARN: Code duplicated, block: B:335:0x0f4c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0fa0  */
    /* JADX WARN: Code duplicated, block: B:349:0x0faf  */
    /* JADX WARN: Code duplicated, block: B:351:0x0fb3  */
    /* JADX WARN: Code duplicated, block: B:354:0x0fc4  */
    /* JADX WARN: Code duplicated, block: B:356:0x0fc8  */
    /* JADX WARN: Code duplicated, block: B:357:0x0fd2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:358:0x0fd4  */
    /* JADX WARN: Code duplicated, block: B:359:0x0fde A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:360:0x0fe0  */
    /* JADX WARN: Code duplicated, block: B:361:0x0fea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:362:0x0fec  */
    /* JADX WARN: Code duplicated, block: B:363:0x0ffa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x0ffc  */
    /* JADX WARN: Code duplicated, block: B:365:0x1006 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:366:0x1008  */
    /* JADX WARN: Code duplicated, block: B:367:0x1016 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:368:0x1018  */
    /* JADX WARN: Code duplicated, block: B:369:0x1026  */
    /* JADX WARN: Code duplicated, block: B:372:0x1066  */
    /* JADX WARN: Code duplicated, block: B:374:0x1082  */
    /* JADX WARN: Code duplicated, block: B:391:0x10c8  */
    /* JADX WARN: Code duplicated, block: B:394:0x10d2  */
    /* JADX WARN: Code duplicated, block: B:396:0x10df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:399:0x10e5  */
    /* JADX WARN: Code duplicated, block: B:400:0x10e8  */
    /* JADX WARN: Code duplicated, block: B:402:0x10ee  */
    /* JADX WARN: Code duplicated, block: B:404:0x10ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:405:0x1101  */
    /* JADX WARN: Code duplicated, block: B:406:0x1112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x1114  */
    /* JADX WARN: Code duplicated, block: B:408:0x1124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:409:0x1126  */
    /* JADX WARN: Code duplicated, block: B:410:0x1136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x1138  */
    /* JADX WARN: Code duplicated, block: B:412:0x1146  */
    /* JADX WARN: Code duplicated, block: B:414:0x114a  */
    /* JADX WARN: Code duplicated, block: B:415:0x1156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:416:0x1158  */
    /* JADX WARN: Code duplicated, block: B:417:0x1164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:418:0x1166  */
    /* JADX WARN: Code duplicated, block: B:419:0x1172  */
    /* JADX WARN: Code duplicated, block: B:423:0x11bb  */
    public final int k0(d93$b d93_b, ri1 ri1Var, boolean z, String str, uy2 uy2Var, int i2, int i3, int i4, int i5, int i6, Map map, int i7, int i8, int i9, boolean z2, String str2) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        Class<?> cls5;
        Class<?> cls6;
        Class<?> cls7;
        String str3;
        Class<?> cls8;
        Integer num;
        int i10;
        int i11;
        long j2;
        String str4;
        mi2 mi2Var;
        int i12;
        mi2 mi2Var2;
        Class<?> cls9;
        Class<?> cls10;
        Class<?> cls11;
        Class<?> cls12;
        Class<?> cls13;
        uy2 uy2Var2;
        mi2 mi2Var3;
        mi2 mi2Var4;
        d93 d93Var;
        Class<?> cls14;
        int i13;
        mi2 mi2Var5;
        Type type;
        mi2 mi2Var6;
        String str5;
        Type type2;
        mi2 mi2Var7;
        String str6;
        String str7;
        mi2 mi2Var8;
        String str8;
        String str9;
        uy2 uy2Var3;
        String str10;
        uy2 uy2Var4;
        int i14;
        String str11;
        Class clsN;
        uy2 uy2Var5;
        uy2 uy2Var6;
        uy2 uy2Var7;
        uy2 uy2Var8;
        Class<?> cls15;
        Class<?> cls16;
        Class<?> cls17;
        Class<?> cls18;
        Class<?> cls19;
        Class<?> cls20;
        Class<?> cls21;
        Field field;
        Class<?> cls22;
        Field field2;
        Integer numValueOf;
        Class<?> cls23;
        Class<?> cls24;
        String str12;
        String str13;
        int i15;
        Integer numValueOf2;
        String str14;
        int i16;
        String str15;
        Class<?> cls25 = d93_b.a;
        Class<?> cls26 = ri1Var.c;
        Type type3 = ri1Var.d;
        long j3 = ri1Var.e;
        String str16 = ri1Var.f;
        Type type4 = ri1Var.t;
        Field field3 = ri1Var.h;
        Method method = ri1Var.g;
        mi2 mi2Var9 = new mi2();
        Type type5 = type4;
        String strC = b0.c(cls26);
        mi2 mi2Var10 = mi2Var9;
        String strA = b0.a(cls26);
        uy2Var.y(25, i4);
        int modifiers = ((z || method == null) && field3 != null) ? field3.getModifiers() : 0;
        if (z && Modifier.isPublic(cls25.getModifiers()) && Modifier.isPublic(modifiers) && !Modifier.isFinal(modifiers) && !this.f.d(cls25)) {
            uy2Var.x(192, str2);
        }
        Class<?> cls27 = UUID.class;
        Class<?> cls28 = BigDecimal.class;
        Class<?> cls29 = Double.class;
        Class<?> cls30 = Float.class;
        Class<?> cls31 = Long.class;
        Class<?> cls32 = Integer.class;
        Class<?> cls33 = Character.TYPE;
        Class<?> cls34 = Float.TYPE;
        Class<?> cls35 = Integer.TYPE;
        Class<?> cls36 = Short.TYPE;
        Class<?> cls37 = Byte.TYPE;
        Class<?> cls38 = Boolean.TYPE;
        Class<?> cls39 = Double.TYPE;
        Class<?> cls40 = Long.TYPE;
        if (cls26 == cls38) {
            uy2Var.y(25, i3);
            uy2Var.v(182, b0.p, "readBoolValue", "()Z", false);
            uy2Var6 = uy2Var;
            str3 = "UNSAFE";
            cls = cls38;
            field3 = field3;
            mi2Var10 = mi2Var10;
            strA = strA;
            cls2 = List.class;
            cls8 = String.class;
            cls7 = cls33;
            cls6 = cls34;
            cls5 = cls35;
            cls4 = cls36;
            cls3 = cls37;
        } else {
            cls = cls38;
            cls2 = List.class;
            if (cls26 == cls37) {
                uy2Var.y(25, i3);
                uy2Var.v(182, b0.p, "readInt32Value", "()I", false);
                uy2Var6 = uy2Var;
                str3 = "UNSAFE";
                field3 = field3;
                mi2Var10 = mi2Var10;
                strA = strA;
                cls3 = cls37;
                cls27 = cls27;
                cls28 = cls28;
                cls29 = cls29;
                cls30 = cls30;
                cls31 = cls31;
                cls32 = cls32;
                cls8 = String.class;
                cls7 = cls33;
                cls6 = cls34;
                cls5 = cls35;
                cls4 = cls36;
            } else {
                cls3 = cls37;
                if (cls26 == cls36) {
                    uy2Var.y(25, i3);
                    uy2Var.v(182, b0.p, "readInt32Value", "()I", false);
                    uy2Var6 = uy2Var;
                    str3 = "UNSAFE";
                    field3 = field3;
                    mi2Var10 = mi2Var10;
                    strA = strA;
                    cls4 = cls36;
                    cls27 = cls27;
                    cls28 = cls28;
                    cls29 = cls29;
                    cls30 = cls30;
                    cls31 = cls31;
                    cls32 = cls32;
                    cls8 = String.class;
                    cls7 = cls33;
                    cls6 = cls34;
                    cls5 = cls35;
                } else {
                    cls4 = cls36;
                    if (cls26 != cls35) {
                        cls5 = cls35;
                        if (cls26 == cls40) {
                            uy2Var.y(25, i3);
                            uy2Var.v(182, b0.p, "readInt64Value", "()J", false);
                            uy2Var6 = uy2Var;
                            str3 = "UNSAFE";
                        } else {
                            if (cls26 == cls34) {
                                uy2Var.y(25, i3);
                                uy2Var.v(182, b0.p, "readFloatValue", "()F", false);
                                uy2Var6 = uy2Var;
                                str3 = "UNSAFE";
                                cls6 = cls34;
                            } else {
                                cls6 = cls34;
                                if (cls26 == cls39) {
                                    uy2Var.y(25, i3);
                                    uy2Var.v(182, b0.p, "readDoubleValue", "()D", false);
                                    uy2Var6 = uy2Var;
                                    str3 = "UNSAFE";
                                } else if (cls26 == cls33) {
                                    uy2Var.y(25, i3);
                                    uy2Var.v(182, b0.p, "readCharValue", "()C", false);
                                    uy2Var6 = uy2Var;
                                    str3 = "UNSAFE";
                                    field3 = field3;
                                    mi2Var10 = mi2Var10;
                                    strA = strA;
                                    cls7 = cls33;
                                    cls27 = cls27;
                                    cls28 = cls28;
                                    cls29 = cls29;
                                    cls30 = cls30;
                                    cls31 = cls31;
                                    cls32 = cls32;
                                    cls8 = String.class;
                                } else {
                                    cls7 = cls33;
                                    if (cls26 == String.class) {
                                        uy2Var.y(25, i3);
                                        mi2 mi2Var11 = new mi2();
                                        str3 = "UNSAFE";
                                        field3 = field3;
                                        mi2Var10 = mi2Var10;
                                        strA = strA;
                                        cls8 = String.class;
                                        uy2Var.v(182, b0.p, "readString", "()Ljava/lang/String;", false);
                                        uy2Var.l(89);
                                        uy2Var.n(198, mi2Var11);
                                        if ("trim".equals(str16)) {
                                            uy2Var.v(182, "java/lang/String", "trim", "()Ljava/lang/String;", false);
                                        }
                                        uy2Var6 = uy2Var;
                                        uy2Var6.o(mi2Var11);
                                    } else {
                                        str3 = "UNSAFE";
                                        cls8 = String.class;
                                        field3 = field3;
                                        mi2Var10 = mi2Var10;
                                        strA = strA;
                                        if (cls26 == Byte.class) {
                                            uy2Var.y(25, i3);
                                            uy2Var8 = uy2Var;
                                            uy2Var8.v(182, b0.p, "readInt8", "()Ljava/lang/Byte;", false);
                                        } else if (cls26 == Short.class) {
                                            uy2Var.y(25, i3);
                                            uy2Var8 = uy2Var;
                                            uy2Var8.v(182, b0.p, "readInt16", "()Ljava/lang/Short;", false);
                                        } else if (cls26 == cls32) {
                                            uy2Var.y(25, i3);
                                            cls32 = cls32;
                                            uy2Var.v(182, b0.p, "readInt32", "()Ljava/lang/Integer;", false);
                                            uy2Var6 = uy2Var;
                                            cls27 = cls27;
                                            cls28 = cls28;
                                            cls29 = cls29;
                                            cls30 = cls30;
                                            cls31 = cls31;
                                        } else {
                                            cls32 = cls32;
                                            if (cls26 == cls31) {
                                                uy2Var.y(25, i3);
                                                cls31 = cls31;
                                                uy2Var.v(182, b0.p, "readInt64", "()Ljava/lang/Long;", false);
                                                uy2Var6 = uy2Var;
                                                cls27 = cls27;
                                                cls28 = cls28;
                                                cls29 = cls29;
                                                cls30 = cls30;
                                            } else {
                                                cls31 = cls31;
                                                if (cls26 == cls30) {
                                                    uy2Var.y(25, i3);
                                                    cls30 = cls30;
                                                    uy2Var.v(182, b0.p, "readFloat", "()Ljava/lang/Float;", false);
                                                    uy2Var6 = uy2Var;
                                                    cls27 = cls27;
                                                    cls28 = cls28;
                                                    cls29 = cls29;
                                                } else {
                                                    cls30 = cls30;
                                                    if (cls26 == cls29) {
                                                        uy2Var.y(25, i3);
                                                        cls29 = cls29;
                                                        uy2Var.v(182, b0.p, "readDouble", "()Ljava/lang/Double;", false);
                                                        uy2Var6 = uy2Var;
                                                        cls27 = cls27;
                                                        cls28 = cls28;
                                                    } else {
                                                        cls29 = cls29;
                                                        if (cls26 == cls28) {
                                                            uy2Var.y(25, i3);
                                                            cls28 = cls28;
                                                            uy2Var7 = uy2Var;
                                                            uy2Var7.v(182, b0.p, "readBigDecimal", "()Ljava/math/BigDecimal;", false);
                                                        } else {
                                                            cls28 = cls28;
                                                            if (cls26 == BigInteger.class) {
                                                                uy2Var.y(25, i3);
                                                                uy2Var7 = uy2Var;
                                                                uy2Var7.v(182, b0.p, "readBigInteger", "()Ljava/math/BigInteger;", false);
                                                            } else if (cls26 == Number.class) {
                                                                uy2Var.y(25, i3);
                                                                uy2Var7 = uy2Var;
                                                                uy2Var7.v(182, b0.p, "readNumber", "()Ljava/lang/Number;", false);
                                                            } else {
                                                                if (cls26 == cls27) {
                                                                    uy2Var.y(25, i3);
                                                                    cls27 = cls27;
                                                                    uy2Var5 = uy2Var;
                                                                    uy2Var5.v(182, b0.p, "readUUID", "()Ljava/util/UUID;", false);
                                                                } else {
                                                                    cls27 = cls27;
                                                                    if (cls26 == LocalDate.class && ri1Var.f == null) {
                                                                        uy2Var.y(25, i3);
                                                                        uy2Var5 = uy2Var;
                                                                        uy2Var5.v(182, b0.p, "readLocalDate", "()Ljava/time/LocalDate;", false);
                                                                    } else if (cls26 == OffsetDateTime.class && ri1Var.f == null) {
                                                                        uy2Var.y(25, i3);
                                                                        uy2Var5 = uy2Var;
                                                                        uy2Var5.v(182, b0.p, "readOffsetDateTime", "()Ljava/time/OffsetDateTime;", false);
                                                                    } else if (cls26 == Date.class && ri1Var.f == null) {
                                                                        uy2Var.y(25, i3);
                                                                        uy2Var5 = uy2Var;
                                                                        uy2Var5.v(182, b0.p, "readDate", "()Ljava/util/Date;", false);
                                                                    } else if (cls26 == Calendar.class && ri1Var.f == null) {
                                                                        uy2Var.y(25, i3);
                                                                        uy2Var5 = uy2Var;
                                                                        uy2Var5.v(182, b0.p, "readCalendar", "()Ljava/util/Calendar;", false);
                                                                    } else {
                                                                        mi2 mi2Var12 = new mi2();
                                                                        Integer num2 = (Integer) map.get("REFERENCE");
                                                                        if (num2 == null) {
                                                                            Integer numValueOf3 = Integer.valueOf(i6);
                                                                            map.put("REFERENCE", numValueOf3);
                                                                            num = numValueOf3;
                                                                            i10 = i6 + 1;
                                                                        } else {
                                                                            num = num2;
                                                                            i10 = i6;
                                                                        }
                                                                        if (yh3.o(cls26)) {
                                                                            i11 = i2;
                                                                            j2 = j3;
                                                                            str4 = "..";
                                                                            mi2Var = mi2Var10;
                                                                            i12 = 153;
                                                                            mi2Var2 = mi2Var12;
                                                                            cls9 = cls26;
                                                                        } else {
                                                                            mi2 mi2Var13 = new mi2();
                                                                            mi2 mi2Var14 = new mi2();
                                                                            uy2Var.y(25, i3);
                                                                            String str17 = b0.p;
                                                                            j2 = j3;
                                                                            str4 = "..";
                                                                            i12 = 153;
                                                                            mi2Var2 = mi2Var12;
                                                                            cls9 = cls26;
                                                                            uy2Var.v(182, str17, "isReference", "()Z", false);
                                                                            uy2Var.n(153, mi2Var13);
                                                                            uy2Var.y(25, i3);
                                                                            uy2Var.v(182, str17, "readReference", "()Ljava/lang/String;", false);
                                                                            uy2Var.l(89);
                                                                            uy2Var.y(58, num.intValue());
                                                                            uy2Var.s(str4);
                                                                            uy2Var.v(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                                                                            uy2Var.n(153, mi2Var14);
                                                                            if (cls9.isAssignableFrom(cls25)) {
                                                                                uy2Var.y(25, i4);
                                                                                uy2Var.n(167, mi2Var2);
                                                                            }
                                                                            uy2Var.o(mi2Var14);
                                                                            i11 = i2;
                                                                            uy2Var.y(25, i11);
                                                                            uy2Var.h(180, str, wc0.a(i9), b0.N);
                                                                            uy2Var.y(25, i3);
                                                                            uy2Var.y(25, i4);
                                                                            uy2Var.y(25, num.intValue());
                                                                            uy2Var.v(182, b0.o, "addResolveTask", p, false);
                                                                            uy2Var.l(87);
                                                                            mi2Var = mi2Var10;
                                                                            uy2Var.n(167, mi2Var);
                                                                            uy2Var.o(mi2Var13);
                                                                        }
                                                                        if (ri1Var.m) {
                                                                            mi2Var10 = mi2Var;
                                                                        } else {
                                                                            mi2 mi2Var15 = new mi2();
                                                                            uy2Var.y(25, i3);
                                                                            String str18 = b0.p;
                                                                            mi2Var10 = mi2Var;
                                                                            uy2Var.v(182, str18, "isIgnoreNoneSerializable", "()Z", false);
                                                                            uy2Var.n(i12, mi2Var15);
                                                                            uy2Var.y(25, i3);
                                                                            uy2Var.v(182, str18, "skipValue", "()V", false);
                                                                            uy2Var.l(87);
                                                                            uy2Var.n(167, mi2Var10);
                                                                            uy2Var.o(mi2Var15);
                                                                        }
                                                                        cls10 = cls2;
                                                                        boolean z3 = cls10.isAssignableFrom(cls9) && !cls9.getName().startsWith("com.google.common.collect.Immutable");
                                                                        if (z3 && (clsN = c55.n(type5)) != null && Collection.class.isAssignableFrom(clsN)) {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            if (type5 == null) {
                                                                                type5 = Object.class;
                                                                            }
                                                                            Class<?> clsN2 = c55.n(type5);
                                                                            String strZ = Z(i9);
                                                                            Integer num3 = (Integer) map.get(cls9);
                                                                            if (num3 == null) {
                                                                                Integer numValueOf4 = Integer.valueOf(i10);
                                                                                map.put(cls9, numValueOf4);
                                                                                i10++;
                                                                                num3 = numValueOf4;
                                                                            }
                                                                            Integer numValueOf5 = (Integer) map.get(w63.class);
                                                                            if (numValueOf5 == null) {
                                                                                numValueOf5 = Integer.valueOf(i10);
                                                                                map.put(cls9, numValueOf5);
                                                                                i10++;
                                                                            }
                                                                            String str19 = cls9.isInterface() ? "java/util/ArrayList" : strC;
                                                                            mi2 mi2Var16 = new mi2();
                                                                            mi2 mi2Var17 = new mi2();
                                                                            boolean z4 = md2.c == 8 && "java/util/ArrayList".equals(str19);
                                                                            if (z2) {
                                                                                mi2 mi2Var18 = new mi2();
                                                                                uy2Var.y(25, i11);
                                                                                String str20 = str19;
                                                                                uy2Var.h(180, str, wc0.a(i9), b0.N);
                                                                                uy2Var.y(25, i3);
                                                                                uy2Var.v(182, b0.o, "checkObjectAutoType", r, false);
                                                                                uy2Var.l(89);
                                                                                uy2Var.y(58, numValueOf5.intValue());
                                                                                uy2Var.n(198, mi2Var18);
                                                                                uy2Var.y(25, numValueOf5.intValue());
                                                                                uy2Var.y(25, i3);
                                                                                mi2Var6 = mi2Var16;
                                                                                l0(str, uy2Var, i11, i9, type3);
                                                                                type = type3;
                                                                                uy2Var.s(ri1Var.b);
                                                                                uy2Var.q(j2);
                                                                                uy2Var.v(185, b0.q, "readJSONBObject", m, true);
                                                                                uy2Var.x(192, strC);
                                                                                uy2Var.y(58, num3.intValue());
                                                                                uy2Var.n(167, mi2Var6);
                                                                                uy2Var.o(mi2Var18);
                                                                                uy2Var.y(25, i3);
                                                                                String str21 = b0.p;
                                                                                uy2Var.v(182, str21, "startArray", "()I", false);
                                                                                str9 = str21;
                                                                                uy2Var.l(89);
                                                                                uy2Var.y(54, i7);
                                                                                uy2Var.p(-1);
                                                                                uy2Var.n(160, mi2Var17);
                                                                                uy2Var.l(1);
                                                                                uy2Var.y(58, num3.intValue());
                                                                                uy2Var.n(167, mi2Var6);
                                                                                uy2Var.o(mi2Var17);
                                                                                uy2Var.x(187, str20);
                                                                                uy2Var.l(89);
                                                                                if (z4) {
                                                                                    uy2Var.y(21, i7);
                                                                                    uy2Var.v(183, str20, "<init>", "(I)V", false);
                                                                                    uy2Var3 = uy2Var;
                                                                                } else {
                                                                                    uy2Var3 = uy2Var;
                                                                                    uy2Var3.v(183, str20, "<init>", "()V", false);
                                                                                }
                                                                                uy2Var3.y(58, num3.intValue());
                                                                                str5 = strZ;
                                                                                type2 = type5;
                                                                                cls11 = cls8;
                                                                            } else {
                                                                                uy2 uy2Var9 = uy2Var;
                                                                                String str22 = str19;
                                                                                type = type3;
                                                                                mi2Var6 = mi2Var16;
                                                                                mi2 mi2Var19 = new mi2();
                                                                                mi2 mi2Var20 = new mi2();
                                                                                mi2 mi2Var21 = new mi2();
                                                                                uy2Var9.y(25, i3);
                                                                                String str23 = b0.p;
                                                                                str5 = strZ;
                                                                                type2 = type5;
                                                                                uy2Var9.v(182, str23, "nextIfNull", "()Z", false);
                                                                                uy2Var9.n(154, mi2Var21);
                                                                                uy2Var9.y(25, i3);
                                                                                uy2Var9.v(182, str23, "nextIfArrayStart", "()Z", false);
                                                                                uy2Var9.n(154, mi2Var19);
                                                                                if (clsN2 == cls8) {
                                                                                    uy2Var9.y(25, i3);
                                                                                    mi2Var7 = mi2Var19;
                                                                                    uy2Var9.v(182, str23, "isString", "()Z", false);
                                                                                    uy2Var9.n(153, mi2Var20);
                                                                                    uy2Var9.x(187, str22);
                                                                                    uy2Var9.l(89);
                                                                                    if (z4) {
                                                                                        uy2Var9.p(10);
                                                                                        str10 = str22;
                                                                                        mi2Var8 = mi2Var20;
                                                                                        uy2Var9.v(183, str10, "<init>", "(I)V", false);
                                                                                        uy2Var4 = uy2Var;
                                                                                    } else {
                                                                                        str10 = str22;
                                                                                        mi2Var8 = mi2Var20;
                                                                                        uy2Var4 = uy2Var;
                                                                                        uy2Var4.v(183, str10, "<init>", "()V", false);
                                                                                    }
                                                                                    uy2Var4.y(58, num3.intValue());
                                                                                    uy2Var4.y(25, i3);
                                                                                    str7 = str10;
                                                                                    uy2Var4.v(182, str23, "nextIfNullOrEmptyString", "()Z", false);
                                                                                    uy2Var4.n(154, mi2Var6);
                                                                                    uy2Var4.y(25, num3.intValue());
                                                                                    uy2Var4.y(25, i3);
                                                                                    cls11 = cls8;
                                                                                    if (clsN2 == cls11) {
                                                                                        uy2Var4.v(182, str23, "readString", "()Ljava/lang/String;", false);
                                                                                    }
                                                                                    str6 = str23;
                                                                                    uy2Var9 = uy2Var;
                                                                                    uy2Var9.v(185, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
                                                                                    uy2Var9.l(87);
                                                                                    uy2Var9.n(167, mi2Var6);
                                                                                } else {
                                                                                    mi2Var7 = mi2Var19;
                                                                                    str6 = str23;
                                                                                    cls11 = cls8;
                                                                                    str7 = str22;
                                                                                    mi2Var8 = mi2Var20;
                                                                                    if (type2 instanceof Class) {
                                                                                        uy2Var9.y(25, i3);
                                                                                        uy2Var9.v(182, str6, "nextIfNullOrEmptyString", "()Z", false);
                                                                                        uy2Var9.n(154, mi2Var21);
                                                                                        uy2Var9.x(187, str7);
                                                                                        uy2Var9.l(89);
                                                                                        if (z4) {
                                                                                            uy2Var9.p(10);
                                                                                            uy2Var9.v(183, str7, "<init>", "(I)V", false);
                                                                                            uy2Var9 = uy2Var;
                                                                                        } else {
                                                                                            uy2Var9 = uy2Var;
                                                                                            uy2Var9.v(183, str7, "<init>", "()V", false);
                                                                                        }
                                                                                        uy2Var9.y(58, num3.intValue());
                                                                                        uy2Var9.y(25, i3);
                                                                                        uy2Var9.y(25, num3.intValue());
                                                                                        uy2Var9.r((Class) type2);
                                                                                        str8 = str6;
                                                                                        uy2Var9.v(182, str8, "readArray", "(Ljava/util/List;Ljava/lang/reflect/Type;)V", false);
                                                                                        uy2Var9.n(167, mi2Var6);
                                                                                    }
                                                                                    uy2Var9.o(mi2Var8);
                                                                                    uy2Var9.y(25, i3);
                                                                                    uy2Var9.v(182, str8, "skipValue", "()V", false);
                                                                                    str9 = str8;
                                                                                    uy2Var9.o(mi2Var21);
                                                                                    uy2Var9.l(1);
                                                                                    uy2Var9.y(58, num3.intValue());
                                                                                    uy2Var9.n(167, mi2Var6);
                                                                                    uy2Var9.o(mi2Var7);
                                                                                    uy2Var9.x(187, str7);
                                                                                    uy2Var9.l(89);
                                                                                    if (z4) {
                                                                                        uy2Var9.p(10);
                                                                                        uy2Var9.v(183, str7, "<init>", "(I)V", false);
                                                                                        uy2Var3 = uy2Var;
                                                                                    } else {
                                                                                        uy2Var3 = uy2Var;
                                                                                        uy2Var3.v(183, str7, "<init>", "()V", false);
                                                                                    }
                                                                                    uy2Var3.y(58, num3.intValue());
                                                                                }
                                                                                str8 = str6;
                                                                                uy2Var9.o(mi2Var8);
                                                                                uy2Var9.y(25, i3);
                                                                                uy2Var9.v(182, str8, "skipValue", "()V", false);
                                                                                str9 = str8;
                                                                                uy2Var9.o(mi2Var21);
                                                                                uy2Var9.l(1);
                                                                                uy2Var9.y(58, num3.intValue());
                                                                                uy2Var9.n(167, mi2Var6);
                                                                                uy2Var9.o(mi2Var7);
                                                                                uy2Var9.x(187, str7);
                                                                                uy2Var9.l(89);
                                                                                if (z4) {
                                                                                    uy2Var9.p(10);
                                                                                    uy2Var9.v(183, str7, "<init>", "(I)V", false);
                                                                                    uy2Var3 = uy2Var;
                                                                                } else {
                                                                                    uy2Var3 = uy2Var;
                                                                                    uy2Var3.v(183, str7, "<init>", "()V", false);
                                                                                }
                                                                                uy2Var3.y(58, num3.intValue());
                                                                            }
                                                                            String str24 = str9;
                                                                            mi2 mi2Var22 = new mi2();
                                                                            mi2 mi2Var23 = new mi2();
                                                                            mi2 mi2Var24 = new mi2();
                                                                            uy2Var3.l(3);
                                                                            uy2Var3.y(54, i8);
                                                                            uy2Var3.o(mi2Var22);
                                                                            if (z2) {
                                                                                uy2Var3.y(21, i8);
                                                                                uy2Var3.y(21, i7);
                                                                                uy2Var3.n(162, mi2Var23);
                                                                                i14 = 25;
                                                                            } else {
                                                                                i14 = 25;
                                                                                uy2Var3.y(25, i3);
                                                                                uy2Var3.v(182, str24, "nextIfArrayEnd", "()Z", false);
                                                                                uy2Var3.n(154, mi2Var23);
                                                                            }
                                                                            if (type2 == cls11) {
                                                                                uy2Var3.y(i14, num3.intValue());
                                                                                uy2Var3.y(i14, i3);
                                                                                uy2Var3.v(182, str24, "readString", "()Ljava/lang/String;", false);
                                                                                cls31 = cls31;
                                                                                cls12 = cls32;
                                                                            } else if (type2 == cls32) {
                                                                                uy2Var3.y(i14, num3.intValue());
                                                                                uy2Var3.y(i14, i3);
                                                                                uy2Var3.v(182, str24, "readInt32", "()Ljava/lang/Integer;", false);
                                                                                cls12 = cls32;
                                                                                cls31 = cls31;
                                                                            } else {
                                                                                if (type2 == cls31) {
                                                                                    uy2Var3.y(i14, num3.intValue());
                                                                                    uy2Var3.y(i14, i3);
                                                                                    cls31 = cls31;
                                                                                    cls12 = cls32;
                                                                                    uy2Var3.v(182, str24, "readInt64", "()Ljava/lang/Long;", false);
                                                                                } else {
                                                                                    cls12 = cls32;
                                                                                    mi2 mi2Var25 = new mi2();
                                                                                    uy2Var3.y(i14, i2);
                                                                                    String str25 = b0.R;
                                                                                    uy2Var3.h(180, str, str5, str25);
                                                                                    uy2Var3.n(199, mi2Var25);
                                                                                    uy2Var3.y(i14, i2);
                                                                                    uy2Var3.y(i14, i2);
                                                                                    String strA2 = wc0.a(i9);
                                                                                    String str26 = b0.N;
                                                                                    uy2Var3.h(180, str, strA2, str26);
                                                                                    uy2Var3.y(i14, i3);
                                                                                    String str27 = b0.o;
                                                                                    cls11 = cls11;
                                                                                    mi2Var6 = mi2Var6;
                                                                                    cls31 = cls31;
                                                                                    String str28 = str5;
                                                                                    mi2Var23 = mi2Var23;
                                                                                    str = str;
                                                                                    i2 = i2;
                                                                                    uy2Var3.v(182, str27, "getItemObjectReader", i, false);
                                                                                    uy2Var3.h(181, str, str28, str25);
                                                                                    uy2Var3.o(mi2Var25);
                                                                                    mi2 mi2Var26 = new mi2();
                                                                                    mi2 mi2Var27 = new mi2();
                                                                                    uy2Var3.y(25, i3);
                                                                                    mi2Var22 = mi2Var22;
                                                                                    uy2Var3.v(182, str24, "isReference", "()Z", false);
                                                                                    uy2Var3.n(153, mi2Var26);
                                                                                    uy2Var3.y(25, i3);
                                                                                    uy2Var3.v(182, str24, "readReference", "()Ljava/lang/String;", false);
                                                                                    str24 = str24;
                                                                                    uy2Var3.l(89);
                                                                                    uy2Var3.y(58, num.intValue());
                                                                                    uy2Var3.s(str4);
                                                                                    uy2Var3.v(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
                                                                                    uy2Var3.n(153, mi2Var27);
                                                                                    cls25 = cls25;
                                                                                    Class<?> cls41 = cls9;
                                                                                    if (cls41.isAssignableFrom(cls25)) {
                                                                                        uy2Var3.y(25, num3.intValue());
                                                                                        uy2Var3.y(25, i4);
                                                                                        cls9 = cls41;
                                                                                        uy2Var3.v(185, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
                                                                                        uy2Var3.l(87);
                                                                                        uy2Var3.n(167, mi2Var24);
                                                                                    } else {
                                                                                        cls9 = cls41;
                                                                                    }
                                                                                    uy2Var3.o(mi2Var27);
                                                                                    uy2Var3.y(25, num3.intValue());
                                                                                    uy2Var3.l(1);
                                                                                    uy2Var3.v(185, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
                                                                                    uy2Var3.l(87);
                                                                                    uy2Var3.y(25, i2);
                                                                                    uy2Var3.h(180, str, wc0.a(i9), str26);
                                                                                    uy2Var3.y(25, i3);
                                                                                    uy2Var3.y(25, num3.intValue());
                                                                                    uy2Var3.y(21, i8);
                                                                                    uy2Var3.y(25, num.intValue());
                                                                                    uy2Var3.v(182, str27, "addResolveTask", q, false);
                                                                                    uy2Var3.n(167, mi2Var24);
                                                                                    uy2Var3.o(mi2Var26);
                                                                                    uy2Var3.y(25, num3.intValue());
                                                                                    uy2Var3.y(25, i2);
                                                                                    uy2Var3.h(180, str, str28, str25);
                                                                                    uy2Var3.y(25, i3);
                                                                                    uy2 uy2Var10 = uy2Var3;
                                                                                    l0(str, uy2Var10, i2, i9, type);
                                                                                    uy2Var10.s(ri1Var.b);
                                                                                    uy2Var10.y(22, i5);
                                                                                    uy2Var10.v(185, b0.q, z2 ? "readJSONBObject" : "readObject", m, true);
                                                                                }
                                                                                uy2Var2 = uy2Var;
                                                                                uy2Var2.v(185, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
                                                                                uy2Var2.l(87);
                                                                                if (z2) {
                                                                                    str11 = str24;
                                                                                } else {
                                                                                    uy2Var2.y(25, i3);
                                                                                    str11 = str24;
                                                                                    uy2Var2.v(182, str11, "nextIfComma", "()Z", false);
                                                                                    uy2Var2.l(87);
                                                                                }
                                                                                uy2Var2.o(mi2Var24);
                                                                                uy2Var2.k(i8, 1);
                                                                                uy2Var2.n(167, mi2Var22);
                                                                                uy2Var2.o(mi2Var23);
                                                                                if (!z2) {
                                                                                    uy2Var2.y(25, i3);
                                                                                    uy2Var2.v(182, str11, "nextIfComma", "()Z", false);
                                                                                    uy2Var2.l(87);
                                                                                }
                                                                                uy2Var2.o(mi2Var6);
                                                                                uy2Var2.y(25, num3.intValue());
                                                                                cls13 = cls25;
                                                                                str3 = str3;
                                                                                mi2Var5 = mi2Var2;
                                                                                cls14 = cls9;
                                                                                i13 = 95;
                                                                                d93Var = this;
                                                                            }
                                                                            uy2Var2 = uy2Var;
                                                                            uy2Var2.v(185, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
                                                                            uy2Var2.l(87);
                                                                            if (z2) {
                                                                                uy2Var2.y(25, i3);
                                                                                str11 = str24;
                                                                                uy2Var2.v(182, str11, "nextIfComma", "()Z", false);
                                                                                uy2Var2.l(87);
                                                                            } else {
                                                                                str11 = str24;
                                                                            }
                                                                            uy2Var2.o(mi2Var24);
                                                                            uy2Var2.k(i8, 1);
                                                                            uy2Var2.n(167, mi2Var22);
                                                                            uy2Var2.o(mi2Var23);
                                                                            if (!z2) {
                                                                                uy2Var2.y(25, i3);
                                                                                uy2Var2.v(182, str11, "nextIfComma", "()Z", false);
                                                                                uy2Var2.l(87);
                                                                            }
                                                                            uy2Var2.o(mi2Var6);
                                                                            uy2Var2.y(25, num3.intValue());
                                                                            cls13 = cls25;
                                                                            str3 = str3;
                                                                            mi2Var5 = mi2Var2;
                                                                            cls14 = cls9;
                                                                            i13 = 95;
                                                                            d93Var = this;
                                                                        } else {
                                                                            int i17 = i12;
                                                                            str = str;
                                                                            i2 = i11;
                                                                            Class<?> cls42 = cls9;
                                                                            mi2Var10 = mi2Var10;
                                                                            cls40 = cls40;
                                                                            mi2 mi2Var28 = mi2Var2;
                                                                            cls11 = cls8;
                                                                            long j4 = j2;
                                                                            cls31 = cls31;
                                                                            cls12 = cls32;
                                                                            cls13 = cls25;
                                                                            String strA0 = a0(i9);
                                                                            mi2 mi2Var29 = new mi2();
                                                                            uy2Var.y(25, i3);
                                                                            String str29 = b0.p;
                                                                            uy2Var.v(182, str29, "nextIfNull", "()Z", false);
                                                                            uy2Var.n(i17, mi2Var29);
                                                                            if (cls42 == Optional.class) {
                                                                                uy2Var.v(184, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
                                                                                uy2Var2 = uy2Var;
                                                                            } else if (cls42 == OptionalInt.class) {
                                                                                uy2Var2 = uy2Var;
                                                                                uy2Var2.v(184, "java/util/OptionalInt", "empty", "()Ljava/util/OptionalInt;", false);
                                                                            } else if (cls42 == OptionalLong.class) {
                                                                                uy2Var2 = uy2Var;
                                                                                uy2Var2.v(184, "java/util/OptionalLong", "empty", "()Ljava/util/OptionalLong;", false);
                                                                            } else if (cls42 == OptionalDouble.class) {
                                                                                uy2Var2 = uy2Var;
                                                                                uy2Var2.v(184, "java/util/OptionalDouble", "empty", "()Ljava/util/OptionalDouble;", false);
                                                                            } else {
                                                                                uy2Var2 = uy2Var;
                                                                                uy2Var2.l(1);
                                                                            }
                                                                            uy2Var2.n(167, mi2Var28);
                                                                            uy2Var2.o(mi2Var29);
                                                                            if (cls42 == String[].class) {
                                                                                uy2Var2.y(25, i3);
                                                                                mi2Var3 = mi2Var28;
                                                                                uy2Var2.v(182, str29, "readStringArray", "()[Ljava/lang/String;", false);
                                                                            } else {
                                                                                mi2Var3 = mi2Var28;
                                                                                if (cls42 == int[].class) {
                                                                                    uy2Var2.y(25, i3);
                                                                                    uy2Var2.v(182, str29, "readInt32ValueArray", "()[I", false);
                                                                                } else {
                                                                                    if (cls42 == long[].class) {
                                                                                        uy2Var2.y(25, i3);
                                                                                        uy2Var2.v(182, str29, "readInt64ValueArray", "()[J", false);
                                                                                    } else {
                                                                                        mi2 mi2Var30 = new mi2();
                                                                                        uy2Var2.y(25, i2);
                                                                                        String str30 = b0.R;
                                                                                        uy2Var2.h(180, str, strA0, str30);
                                                                                        uy2Var2.n(199, mi2Var30);
                                                                                        uy2Var2.y(25, i2);
                                                                                        uy2Var2.y(25, i2);
                                                                                        uy2Var2.h(180, str, wc0.a(i9), b0.N);
                                                                                        uy2Var2.y(25, i3);
                                                                                        mi2Var4 = mi2Var3;
                                                                                        uy2Var2.v(182, b0.o, "getObjectReader", j, false);
                                                                                        uy2Var2.h(181, str, strA0, str30);
                                                                                        uy2Var2.o(mi2Var30);
                                                                                        uy2Var2.y(25, i2);
                                                                                        uy2Var2.h(180, str, strA0, str30);
                                                                                        uy2Var2.y(25, i3);
                                                                                        uy2 uy2Var11 = uy2Var2;
                                                                                        l0(str, uy2Var11, i2, i9, type3);
                                                                                        d93Var = this;
                                                                                        uy2Var2 = uy2Var11;
                                                                                        uy2Var2.s(ri1Var.b);
                                                                                        uy2Var2.q(j4);
                                                                                        uy2Var2.v(185, b0.q, z2 ? "readJSONBObject" : "readObject", m, true);
                                                                                        if (method != null || (Modifier.isPublic(cls13.getModifiers()) && Modifier.isPublic(modifiers) && !Modifier.isFinal(modifiers) && !d93Var.f.d(cls13))) {
                                                                                            uy2Var2.x(192, strC);
                                                                                        }
                                                                                        if (ri1Var.r) {
                                                                                            cls14 = cls42;
                                                                                            try {
                                                                                                long jObjectFieldOffset = md2.a.objectFieldOffset(cls14.getDeclaredField("this$0"));
                                                                                                uy2Var2.l(89);
                                                                                                str3 = str3;
                                                                                                try {
                                                                                                    uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                                                                                                    i13 = 95;
                                                                                                    try {
                                                                                                        uy2Var2.l(95);
                                                                                                        uy2Var2.q(jObjectFieldOffset);
                                                                                                        uy2Var2.y(25, i4);
                                                                                                        uy2Var2.v(182, "sun/misc/Unsafe", "putObject", "(Ljava/lang/Object;JLjava/lang/Object;)V", false);
                                                                                                    } catch (NoSuchFieldException unused) {
                                                                                                    }
                                                                                                } catch (NoSuchFieldException unused2) {
                                                                                                    i13 = 95;
                                                                                                }
                                                                                            } catch (NoSuchFieldException unused3) {
                                                                                            }
                                                                                        } else {
                                                                                            cls14 = cls42;
                                                                                        }
                                                                                        i13 = 95;
                                                                                    }
                                                                                    mi2Var5 = mi2Var4;
                                                                                }
                                                                            }
                                                                            cls14 = cls42;
                                                                            mi2Var4 = mi2Var3;
                                                                            str3 = str3;
                                                                            i13 = 95;
                                                                            d93Var = this;
                                                                            mi2Var5 = mi2Var4;
                                                                        }
                                                                        uy2Var2.o(mi2Var5);
                                                                        if (!z2) {
                                                                            uy2Var2.y(25, i3);
                                                                            uy2Var2.v(182, b0.p, "nextIfComma", "()Z", false);
                                                                            uy2Var2.l(87);
                                                                        }
                                                                    }
                                                                }
                                                                uy2Var6 = uy2Var5;
                                                            }
                                                        }
                                                        uy2Var6 = uy2Var7;
                                                        cls27 = cls27;
                                                    }
                                                }
                                            }
                                        }
                                        uy2Var6 = uy2Var8;
                                    }
                                    cls27 = cls27;
                                    cls28 = cls28;
                                    cls29 = cls29;
                                    cls30 = cls30;
                                    cls31 = cls31;
                                    cls32 = cls32;
                                }
                            }
                            cls27 = cls27;
                            cls28 = cls28;
                            cls29 = cls29;
                            cls30 = cls30;
                            cls31 = cls31;
                            cls32 = cls32;
                            cls8 = String.class;
                            cls7 = cls33;
                        }
                        if (method == null) {
                            cls15 = cls39;
                            cls16 = cls;
                            cls17 = cls3;
                            cls18 = cls4;
                            cls19 = cls5;
                            cls20 = cls6;
                            cls21 = cls7;
                            field = field3;
                            String str31 = strA;
                            cls22 = cls40;
                            if (field != null) {
                                he2.a("TODO");
                                return 0;
                            }
                            String name = cls14.getName();
                            if ((cls13.getModifiers() & 1) == 0 && (modifiers & 1) != 0 && (modifiers & 16) == 0) {
                                field2 = field;
                                if ((yh3.o(cls14) || name.startsWith("java.") || cls14.getClassLoader() == hd3.n) && !d93Var.f.d(cls13) && field2.getDeclaringClass() == cls13) {
                                    uy2Var2.h(181, str2, field2.getName(), str31);
                                }
                            } else {
                                field2 = field;
                            }
                            numValueOf = (Integer) map.get(cls14);
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(i10);
                                map.put(cls14, numValueOf);
                                cls24 = cls22;
                                cls23 = cls15;
                                if (cls14 != cls24 || cls14 == cls23) {
                                    i10 += 2;
                                } else {
                                    i10++;
                                }
                            } else {
                                cls23 = cls15;
                                cls24 = cls22;
                            }
                            if (cls14 == cls19) {
                                uy2Var2.y(54, numValueOf.intValue());
                                str12 = "putInt";
                                str13 = "(Ljava/lang/Object;JI)V";
                            } else {
                                if (cls14 == cls24) {
                                    uy2Var2.y(55, numValueOf.intValue());
                                    str12 = "putLong";
                                    str13 = "(Ljava/lang/Object;JJ)V";
                                    i15 = 22;
                                } else if (cls14 == cls20) {
                                    uy2Var2.y(56, numValueOf.intValue());
                                    str12 = "putFloat";
                                    str13 = "(Ljava/lang/Object;JF)V";
                                    i15 = 23;
                                } else if (cls14 == cls23) {
                                    uy2Var2.y(57, numValueOf.intValue());
                                    str12 = "putDouble";
                                    str13 = "(Ljava/lang/Object;JD)V";
                                    i15 = 24;
                                } else if (cls14 == cls21) {
                                    uy2Var2.y(54, numValueOf.intValue());
                                    str12 = "putChar";
                                    str13 = "(Ljava/lang/Object;JC)V";
                                } else if (cls14 == cls17) {
                                    uy2Var2.y(54, numValueOf.intValue());
                                    str12 = "putByte";
                                    str13 = "(Ljava/lang/Object;JB)V";
                                } else if (cls14 == cls18) {
                                    uy2Var2.y(54, numValueOf.intValue());
                                    str12 = "putShort";
                                    str13 = "(Ljava/lang/Object;JS)V";
                                } else if (cls14 == cls16) {
                                    uy2Var2.y(54, numValueOf.intValue());
                                    str12 = "putBoolean";
                                    str13 = "(Ljava/lang/Object;JZ)V";
                                } else {
                                    uy2Var2.y(58, numValueOf.intValue());
                                    str12 = "putObject";
                                    str13 = "(Ljava/lang/Object;JLjava/lang/Object;)V";
                                    i15 = 25;
                                }
                                uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                                uy2Var2.l(95);
                                uy2Var2.q(md2.a.objectFieldOffset(field2));
                                uy2Var2.y(i15, numValueOf.intValue());
                                uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
                            }
                            i15 = 21;
                            uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                            uy2Var2.l(95);
                            uy2Var2.q(md2.a.objectFieldOffset(field2));
                            uy2Var2.y(i15, numValueOf.intValue());
                            uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
                        } else if (d93_b.c || d93_b.d) {
                            numValueOf2 = (Integer) map.get(cls14);
                            if (numValueOf2 == null) {
                                numValueOf2 = Integer.valueOf(i10);
                                map.put(cls14, numValueOf2);
                                if (cls14 != cls40 || cls14 == cls39) {
                                    i10 += 2;
                                } else {
                                    i10++;
                                }
                            }
                            if (cls14 == cls) {
                                uy2Var2.y(54, numValueOf2.intValue());
                                str14 = "(Ljava/lang/Object;Z)V";
                            } else if (cls14 == cls3) {
                                uy2Var2.y(54, numValueOf2.intValue());
                                str14 = "(Ljava/lang/Object;B)V";
                            } else if (cls14 == cls4) {
                                uy2Var2.y(54, numValueOf2.intValue());
                                str14 = "(Ljava/lang/Object;S)V";
                            } else if (cls14 == cls5) {
                                uy2Var2.y(54, numValueOf2.intValue());
                                str14 = "(Ljava/lang/Object;I)V";
                            } else {
                                if (cls14 == cls40) {
                                    uy2Var2.y(55, numValueOf2.intValue());
                                    str14 = "(Ljava/lang/Object;J)V";
                                    i16 = 22;
                                } else if (cls14 == cls7) {
                                    uy2Var2.y(54, numValueOf2.intValue());
                                    str14 = "(Ljava/lang/Object;C)V";
                                } else if (cls14 == cls6) {
                                    uy2Var2.y(56, numValueOf2.intValue());
                                    str14 = "(Ljava/lang/Object;F)V";
                                    i16 = 23;
                                } else if (cls14 == cls39) {
                                    uy2Var2.y(57, numValueOf2.intValue());
                                    str14 = "(Ljava/lang/Object;D)V";
                                    i16 = 24;
                                } else {
                                    uy2Var2.y(58, numValueOf2.intValue());
                                    str14 = "(Ljava/lang/Object;Ljava/lang/Object;)V";
                                    i16 = 25;
                                }
                                uy2Var2.y(25, i2);
                                uy2Var2.h(180, str, wc0.a(i9), b0.N);
                                uy2Var2.l(i13);
                                uy2Var2.y(i16, numValueOf2.intValue());
                                uy2Var2.v(182, b0.o, "accept", str14, false);
                            }
                            i16 = 21;
                            uy2Var2.y(25, i2);
                            uy2Var2.h(180, str, wc0.a(i9), b0.N);
                            uy2Var2.l(i13);
                            uy2Var2.y(i16, numValueOf2.intValue());
                            uy2Var2.v(182, b0.o, "accept", str14, false);
                        } else {
                            Class<?> returnType = method.getReturnType();
                            String name2 = method.getName();
                            Class<?> cls43 = Void.TYPE;
                            if (returnType != cls43) {
                                str15 = null;
                            } else if (cls14 == cls) {
                                str15 = "(Z)V";
                            } else if (cls14 == cls3) {
                                str15 = "(B)V";
                            } else if (cls14 == cls4) {
                                str15 = "(S)V";
                            } else if (cls14 == cls5) {
                                str15 = "(I)V";
                            } else if (cls14 == cls40) {
                                str15 = "(J)V";
                            } else if (cls14 == cls7) {
                                str15 = "(C)V";
                            } else if (cls14 == cls6) {
                                str15 = "(F)V";
                            } else if (cls14 == cls39) {
                                str15 = "(D)V";
                            } else if (cls14 == Boolean.class) {
                                str15 = "(Ljava/lang/Boolean;)V";
                            } else if (cls14 == cls12) {
                                str15 = "(Ljava/lang/Integer;)V";
                            } else if (cls14 == cls31) {
                                str15 = "(Ljava/lang/Long;)V";
                            } else if (cls14 == cls30) {
                                str15 = "(Ljava/lang/Float;)V";
                            } else if (cls14 == cls29) {
                                str15 = "(Ljava/lang/Double;)V";
                            } else if (cls14 == cls28) {
                                str15 = "(Ljava/math/BigDecimal;)V";
                            } else if (cls14 == cls11) {
                                str15 = "(Ljava/lang/String;)V";
                            } else if (cls14 == cls27) {
                                str15 = "(Ljava/util/UUID;)V";
                            } else if (cls14 == cls10) {
                                str15 = "(Ljava/util/List;)V";
                            } else if (cls14 == Map.class) {
                                str15 = "(Ljava/util/Map;)V";
                            } else {
                                str15 = null;
                            }
                            if (str15 == null) {
                                str15 = "(" + strA + ")" + b0.a(returnType);
                            }
                            uy2Var2.v(182, str2, name2, str15, false);
                            if (returnType != cls43) {
                                uy2Var2.l(87);
                            }
                        }
                        uy2Var2.o(mi2Var10);
                        return i10;
                    }
                    uy2Var.y(25, i3);
                    uy2Var.v(182, b0.p, "readInt32Value", "()I", false);
                    uy2Var6 = uy2Var;
                    str3 = "UNSAFE";
                    cls5 = cls35;
                    cls27 = cls27;
                    cls28 = cls28;
                    cls29 = cls29;
                    cls30 = cls30;
                    cls31 = cls31;
                    cls32 = cls32;
                    cls8 = String.class;
                    cls7 = cls33;
                    cls6 = cls34;
                }
            }
        }
        d93Var = this;
        str = str;
        i2 = i2;
        i10 = i6;
        cls40 = cls40;
        cls39 = cls39;
        uy2Var2 = uy2Var6;
        cls14 = cls26;
        cls27 = cls27;
        cls28 = cls28;
        cls29 = cls29;
        cls30 = cls30;
        cls12 = cls32;
        cls10 = cls2;
        str3 = str3;
        cls11 = cls8;
        i13 = 95;
        cls13 = cls25;
        if (method == null) {
            if (d93_b.c) {
            }
            numValueOf2 = (Integer) map.get(cls14);
            if (numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(i10);
                map.put(cls14, numValueOf2);
                if (cls14 != cls40) {
                    i10 += 2;
                } else {
                    i10 += 2;
                }
            }
            if (cls14 == cls) {
                uy2Var2.y(54, numValueOf2.intValue());
                str14 = "(Ljava/lang/Object;Z)V";
            } else if (cls14 == cls3) {
                uy2Var2.y(54, numValueOf2.intValue());
                str14 = "(Ljava/lang/Object;B)V";
            } else if (cls14 == cls4) {
                uy2Var2.y(54, numValueOf2.intValue());
                str14 = "(Ljava/lang/Object;S)V";
            } else if (cls14 == cls5) {
                uy2Var2.y(54, numValueOf2.intValue());
                str14 = "(Ljava/lang/Object;I)V";
            } else {
                if (cls14 == cls40) {
                    uy2Var2.y(55, numValueOf2.intValue());
                    str14 = "(Ljava/lang/Object;J)V";
                    i16 = 22;
                } else if (cls14 == cls7) {
                    uy2Var2.y(54, numValueOf2.intValue());
                    str14 = "(Ljava/lang/Object;C)V";
                } else if (cls14 == cls6) {
                    uy2Var2.y(56, numValueOf2.intValue());
                    str14 = "(Ljava/lang/Object;F)V";
                    i16 = 23;
                } else if (cls14 == cls39) {
                    uy2Var2.y(57, numValueOf2.intValue());
                    str14 = "(Ljava/lang/Object;D)V";
                    i16 = 24;
                } else {
                    uy2Var2.y(58, numValueOf2.intValue());
                    str14 = "(Ljava/lang/Object;Ljava/lang/Object;)V";
                    i16 = 25;
                }
                uy2Var2.y(25, i2);
                uy2Var2.h(180, str, wc0.a(i9), b0.N);
                uy2Var2.l(i13);
                uy2Var2.y(i16, numValueOf2.intValue());
                uy2Var2.v(182, b0.o, "accept", str14, false);
            }
            i16 = 21;
            uy2Var2.y(25, i2);
            uy2Var2.h(180, str, wc0.a(i9), b0.N);
            uy2Var2.l(i13);
            uy2Var2.y(i16, numValueOf2.intValue());
            uy2Var2.v(182, b0.o, "accept", str14, false);
        } else {
            cls15 = cls39;
            cls16 = cls;
            cls17 = cls3;
            cls18 = cls4;
            cls19 = cls5;
            cls20 = cls6;
            cls21 = cls7;
            field = field3;
            String str32 = strA;
            cls22 = cls40;
            if (field != null) {
                he2.a("TODO");
                return 0;
            }
            String name3 = cls14.getName();
            if ((cls13.getModifiers() & 1) == 0) {
                field2 = field;
                numValueOf = (Integer) map.get(cls14);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i10);
                    map.put(cls14, numValueOf);
                    cls24 = cls22;
                    cls23 = cls15;
                    if (cls14 != cls24) {
                        i10 += 2;
                    } else {
                        i10 += 2;
                    }
                } else {
                    cls23 = cls15;
                    cls24 = cls22;
                }
                if (cls14 == cls19) {
                    uy2Var2.y(54, numValueOf.intValue());
                    str12 = "putInt";
                    str13 = "(Ljava/lang/Object;JI)V";
                } else {
                    if (cls14 == cls24) {
                        uy2Var2.y(55, numValueOf.intValue());
                        str12 = "putLong";
                        str13 = "(Ljava/lang/Object;JJ)V";
                        i15 = 22;
                    } else if (cls14 == cls20) {
                        uy2Var2.y(56, numValueOf.intValue());
                        str12 = "putFloat";
                        str13 = "(Ljava/lang/Object;JF)V";
                        i15 = 23;
                    } else if (cls14 == cls23) {
                        uy2Var2.y(57, numValueOf.intValue());
                        str12 = "putDouble";
                        str13 = "(Ljava/lang/Object;JD)V";
                        i15 = 24;
                    } else if (cls14 == cls21) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putChar";
                        str13 = "(Ljava/lang/Object;JC)V";
                    } else if (cls14 == cls17) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putByte";
                        str13 = "(Ljava/lang/Object;JB)V";
                    } else if (cls14 == cls18) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putShort";
                        str13 = "(Ljava/lang/Object;JS)V";
                    } else if (cls14 == cls16) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putBoolean";
                        str13 = "(Ljava/lang/Object;JZ)V";
                    } else {
                        uy2Var2.y(58, numValueOf.intValue());
                        str12 = "putObject";
                        str13 = "(Ljava/lang/Object;JLjava/lang/Object;)V";
                        i15 = 25;
                    }
                    uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                    uy2Var2.l(95);
                    uy2Var2.q(md2.a.objectFieldOffset(field2));
                    uy2Var2.y(i15, numValueOf.intValue());
                    uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
                }
                i15 = 21;
                uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                uy2Var2.l(95);
                uy2Var2.q(md2.a.objectFieldOffset(field2));
                uy2Var2.y(i15, numValueOf.intValue());
                uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
            } else {
                field2 = field;
                numValueOf = (Integer) map.get(cls14);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i10);
                    map.put(cls14, numValueOf);
                    cls24 = cls22;
                    cls23 = cls15;
                    if (cls14 != cls24) {
                        i10 += 2;
                    } else {
                        i10 += 2;
                    }
                } else {
                    cls23 = cls15;
                    cls24 = cls22;
                }
                if (cls14 == cls19) {
                    uy2Var2.y(54, numValueOf.intValue());
                    str12 = "putInt";
                    str13 = "(Ljava/lang/Object;JI)V";
                } else {
                    if (cls14 == cls24) {
                        uy2Var2.y(55, numValueOf.intValue());
                        str12 = "putLong";
                        str13 = "(Ljava/lang/Object;JJ)V";
                        i15 = 22;
                    } else if (cls14 == cls20) {
                        uy2Var2.y(56, numValueOf.intValue());
                        str12 = "putFloat";
                        str13 = "(Ljava/lang/Object;JF)V";
                        i15 = 23;
                    } else if (cls14 == cls23) {
                        uy2Var2.y(57, numValueOf.intValue());
                        str12 = "putDouble";
                        str13 = "(Ljava/lang/Object;JD)V";
                        i15 = 24;
                    } else if (cls14 == cls21) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putChar";
                        str13 = "(Ljava/lang/Object;JC)V";
                    } else if (cls14 == cls17) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putByte";
                        str13 = "(Ljava/lang/Object;JB)V";
                    } else if (cls14 == cls18) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putShort";
                        str13 = "(Ljava/lang/Object;JS)V";
                    } else if (cls14 == cls16) {
                        uy2Var2.y(54, numValueOf.intValue());
                        str12 = "putBoolean";
                        str13 = "(Ljava/lang/Object;JZ)V";
                    } else {
                        uy2Var2.y(58, numValueOf.intValue());
                        str12 = "putObject";
                        str13 = "(Ljava/lang/Object;JLjava/lang/Object;)V";
                        i15 = 25;
                    }
                    uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                    uy2Var2.l(95);
                    uy2Var2.q(md2.a.objectFieldOffset(field2));
                    uy2Var2.y(i15, numValueOf.intValue());
                    uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
                }
                i15 = 21;
                uy2Var2.h(178, b0.a, str3, "Lsun/misc/Unsafe;");
                uy2Var2.l(95);
                uy2Var2.q(md2.a.objectFieldOffset(field2));
                uy2Var2.y(i15, numValueOf.intValue());
                uy2Var2.v(182, "sun/misc/Unsafe", str12, str13, false);
            }
        }
        uy2Var2.o(mi2Var10);
        return i10;
    }

    public final void l0(String str, uy2 uy2Var, int i2, int i3, Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            String name = cls.getName();
            boolean zIsPublic = Modifier.isPublic(cls.getModifiers());
            boolean z = name.startsWith("java.") || cls == vd2.class || cls == ie2.class;
            if (zIsPublic && z) {
                uy2Var.r(cls);
                return;
            }
        }
        uy2Var.y(25, i2);
        uy2Var.h(180, str, wc0.a(i3), b0.N);
        uy2Var.h(180, b0.o, "fieldType", "Ljava/lang/reflect/Type;");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0254  */
    /* JADX WARN: Code duplicated, block: B:106:0x025b  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ec  */
    public final m83 m0(Class cls, Type type, boolean z, boolean z2, int i2, ip ipVar, ri1[] ri1VarArr, Constructor constructor) {
        String str;
        String str2;
        boolean z3;
        Supplier supplierP;
        ri1[] ri1VarArr2;
        Class cls2;
        ya0 ya0Var;
        Supplier supplier;
        long j2;
        x63 x63Var;
        boolean z4;
        d93 d93Var = this;
        ya0 ya0Var2 = new ya0(new y83(cls));
        d93$b d93_b = new d93$b(cls, ya0Var2, z2, ri1VarArr);
        String str3 = "ORG_" + h.incrementAndGet() + "_" + ri1VarArr.length + "_" + cls.getSimpleName();
        Package r3 = d93.class.getPackage();
        if (r3 != null) {
            String name = r3.getName();
            int length = name.length();
            int i3 = length + 1;
            char[] cArr = new char[str3.length() + i3];
            name.getChars(0, name.length(), cArr, 0);
            cArr[length] = '.';
            str3.getChars(0, str3.length(), cArr, i3);
            str3 = new String(cArr);
            cArr[length] = '/';
            for (int i4 = 0; i4 < length; i4++) {
                if (cArr[i4] == '.') {
                    cArr[i4] = '/';
                }
            }
            str = new String(cArr);
        } else {
            str = str3;
        }
        boolean z5 = ri1VarArr.length < 128;
        switch (ri1VarArr.length) {
            case 1:
                str2 = b0.s;
                break;
            case 2:
                str2 = b0.t;
                break;
            case 3:
                str2 = b0.u;
                break;
            case 4:
                str2 = b0.v;
                break;
            case 5:
                str2 = b0.w;
                break;
            case 6:
                str2 = b0.x;
                break;
            case 7:
                str2 = b0.y;
                break;
            case 8:
                str2 = b0.z;
                break;
            case 9:
                str2 = b0.A;
                break;
            case 10:
                str2 = b0.B;
                break;
            case 11:
                str2 = b0.C;
                break;
            case 12:
                str2 = b0.D;
                break;
            default:
                str2 = b0.r;
                break;
        }
        String str4 = str2;
        if (z5) {
            d93Var.d0(ri1VarArr, ya0Var2, str4);
        }
        ya0Var2.d(52, 49, str, str4, new String[0]);
        uy2 uy2VarF = ya0Var2.f(1, "<init>", k, ri1VarArr.length <= 12 ? 32 : 128);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        String str5 = ipVar.a;
        if (str5 != null) {
            uy2VarF.s(str5);
        } else {
            uy2VarF.l(1);
        }
        uy2VarF.l(1);
        String str6 = str;
        uy2VarF.q(ipVar.m);
        uy2VarF.l(1);
        uy2VarF.y(25, 2);
        uy2VarF.l(1);
        uy2VarF.y(25, 3);
        uy2VarF.v(183, str4, "<init>", l, false);
        String str7 = str3;
        d93Var.e0(ri1VarArr, str6, z5, 0, 3, uy2VarF, str4);
        uy2VarF.l(177);
        uy2VarF.u(3, 3);
        String strC = b0.c(cls);
        String str8 = (z && constructor == null) ? "createInstance0" : "createInstance";
        try {
            if (!z || (constructor != null && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(cls.getModifiers()))) {
                if (constructor != null && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(cls.getModifiers())) {
                    z3 = true;
                    uy2 uy2VarF2 = ya0Var2.f(1, str8, "(J)Ljava/lang/Object;", 32);
                    n0(uy2VarF2, strC, constructor);
                    uy2VarF2.l(176);
                    uy2VarF2.u(3, 3);
                }
                if (constructor != null) {
                    if (Modifier.isPublic(i2) || d93Var.f.d(cls) || !Modifier.isPublic(constructor.getModifiers())) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    supplierP = d93Var.P(constructor, z4);
                } else {
                    supplierP = null;
                }
                if (z5) {
                    j2 = ipVar.m;
                    if (z) {
                        j2 |= xf2$d.FieldBased.mask;
                    }
                    Supplier supplier2 = supplierP;
                    long j3 = j2;
                    x63Var = new x63(cls, ipVar.a, ipVar.b, j3, null, supplier2, null, ri1VarArr);
                    supplier = supplier2;
                    ya0Var = ya0Var2;
                    ri1VarArr2 = ri1VarArr;
                    cls2 = cls;
                    d93Var = this;
                    d93Var.h0(d93_b, constructor, j3, strC, ri1VarArr2, ya0Var, str6, x63Var);
                    d93Var.i0(d93_b, constructor, j3, strC, ri1VarArr2, ya0Var, str6, x63Var);
                    d93Var.j0(d93_b, constructor, j3, strC, ri1VarArr2, ya0Var, str6, x63Var);
                    if (str4 != b0.r || str4 == b0.s || str4 == b0.t || str4 == b0.u || str4 == b0.v || str4 == b0.w || str4 == b0.x || str4 == b0.y || str4 == b0.z || str4 == b0.A || str4 == b0.B || str4 == b0.C || str4 == b0.D) {
                        d93Var.f0(ri1VarArr2, ya0Var, str6, x63Var);
                        d93Var.g0(ri1VarArr2, ya0Var, str6, x63Var);
                    }
                } else {
                    ri1VarArr2 = ri1VarArr;
                    cls2 = cls;
                    ya0Var = ya0Var2;
                    supplier = supplierP;
                }
                byte[] bArrC = ya0Var.c();
                return (m83) d93Var.f.a(str7, bArrC, 0, bArrC.length).getConstructors()[0].newInstance(cls2, supplier, ri1VarArr2);
            }
            uy2 uy2VarF3 = ya0Var2.f(1, str8, "(J)Ljava/lang/Object;", 32);
            uy2VarF3.h(178, b0.a, "UNSAFE", "Lsun/misc/Unsafe;");
            uy2VarF3.y(25, 0);
            uy2VarF3.h(180, b0.r, "objectClass", "Ljava/lang/Class;");
            uy2VarF3.v(182, "sun/misc/Unsafe", "allocateInstance", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
            uy2VarF3.l(176);
            uy2VarF3.u(3, 3);
            return (m83) d93Var.f.a(str7, bArrC, 0, bArrC.length).getConstructors()[0].newInstance(cls2, supplier, ri1VarArr2);
        } catch (Throwable th) {
            fm1.a("create objectReader error, objectType ", type.getTypeName(), th);
            return null;
        }
        z3 = true;
        if (constructor != null) {
            if (Modifier.isPublic(i2)) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            supplierP = d93Var.P(constructor, z4);
        } else {
            supplierP = null;
        }
        if (z5) {
            j2 = ipVar.m;
            if (z) {
                j2 |= xf2$d.FieldBased.mask;
            }
            Supplier supplier3 = supplierP;
            long j4 = j2;
            x63Var = new x63(cls, ipVar.a, ipVar.b, j4, null, supplier3, null, ri1VarArr);
            supplier = supplier3;
            ya0Var = ya0Var2;
            ri1VarArr2 = ri1VarArr;
            cls2 = cls;
            d93Var = this;
            d93Var.h0(d93_b, constructor, j4, strC, ri1VarArr2, ya0Var, str6, x63Var);
            d93Var.i0(d93_b, constructor, j4, strC, ri1VarArr2, ya0Var, str6, x63Var);
            d93Var.j0(d93_b, constructor, j4, strC, ri1VarArr2, ya0Var, str6, x63Var);
            if (str4 != b0.r) {
                d93Var.f0(ri1VarArr2, ya0Var, str6, x63Var);
                d93Var.g0(ri1VarArr2, ya0Var, str6, x63Var);
            } else {
                d93Var.f0(ri1VarArr2, ya0Var, str6, x63Var);
                d93Var.g0(ri1VarArr2, ya0Var, str6, x63Var);
            }
        } else {
            ri1VarArr2 = ri1VarArr;
            cls2 = cls;
            ya0Var = ya0Var2;
            supplier = supplierP;
        }
        byte[] bArrC2 = ya0Var.c();
    }

    @Override // defpackage.x83
    public ri1 n(Class cls, Type type, String str, int i2, long j2, String str2, Locale locale, Object obj, String str3, Type type2, Class cls2, Field field, w63 w63Var) {
        return super.n(cls, type, str, i2, j2, str2, locale, obj, str3, type2, cls2, field, w63Var);
    }
}
