package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mf3 extends if3 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final boolean f;
    public static final mf3 g = new mf3(k51.b());
    public static final AtomicLong h;
    public static final String[] i;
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
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final k51 e;

    static {
        String strK;
        String property = System.getProperty("fastjson2.disableStringUnsafeGet");
        if ((property == null || property.isEmpty()) && (strK = ce2.k("fastjson2.disableStringUnsafeGet")) != null && !property.isEmpty()) {
            property = strK;
        }
        if (!md2.p) {
            boolean z2 = md2.q;
        }
        if (!"".equals(property) && !"true".equals(property)) {
            "false".equals(property);
        }
        f = false;
        h = new AtomicLong();
        i = new String[]{b0.I};
        StringBuilder sb = new StringBuilder("(");
        String str = b0.Q;
        sb.append(str);
        sb.append("Ljava/lang/Object;)V");
        j = sb.toString();
        k = "(" + str + "Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V";
        l = "(" + str + ")V";
        m = "(" + str + "Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V";
        n = "(" + str + "J)V";
        o = "(" + str + "D)V";
        p = "(" + str + "F)V";
        q = "(" + str + "ZLjava/util/Date;)V";
        r = "(" + str + "Z)V";
        s = "(" + str + "[Z)V";
        t = "(" + str + "[F)V";
        u = "(" + str + "[D)V";
        v = "(" + str + "I)V";
        w = "(" + str + "[S)V";
        x = "(" + str + "[B)V";
        y = "(" + str + "[C)V";
        z = "(" + str + "Ljava/lang/Enum;)V";
        A = "(" + str + "Ljava/util/List;)V";
        B = "(" + str + "Ljava/lang/Object;)Z";
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(str);
        sb2.append("Ljava/lang/Class;)");
        String str2 = b0.S;
        sb2.append(str2);
        C = sb2.toString();
        D = "(" + str + "Ljava/lang/reflect/Type;)" + str2;
        StringBuilder sb3 = new StringBuilder("(");
        sb3.append(str);
        sb3.append(")Z");
        E = sb3.toString();
        F = "(" + str + ")Z";
        G = "(" + b0.L + "Ljava/lang/Object;)Ljava/lang/String;";
        H = "(" + str + ")V";
    }

    public mf3(ClassLoader classLoader) {
        this.e = classLoader instanceof k51 ? (k51) classLoader : new k51(classLoader);
    }

    public static void d0(mf3$a mf3_a, int i2, uy2 uy2Var, Class cls, Class cls2, int i3) {
        uy2 uy2Var2;
        if (mf3_a.g) {
            uy2Var.y(25, 1);
            uy2Var.y(25, i3);
            mf3$a.b(mf3_a, i2, cls);
            uy2Var.v(182, b0.J, "checkAndWriteTypeName", "(Ljava/lang/Object;Ljava/lang/Class;)V", false);
            uy2Var2 = uy2Var;
        } else {
            uy2Var2 = uy2Var;
        }
        if (cls2 == Integer.class) {
            uy2Var2.y(25, 1);
            uy2Var2.y(25, i3);
            uy2Var2.v(182, b0.J, "writeListInt32", "(Ljava/util/List;)V", false);
        } else if (cls2 == Long.class) {
            uy2Var2.y(25, 1);
            uy2Var2.y(25, i3);
            uy2Var2.v(182, b0.J, "writeListInt64", "(Ljava/util/List;)V", false);
        } else {
            if (cls2 != String.class) {
                he2.a("TOOD ".concat(cls2.getName()));
                return;
            }
            uy2Var2.y(25, 1);
            uy2Var2.y(25, i3);
            uy2Var2.v(182, b0.J, "writeString", "(Ljava/util/List;)V", false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x010d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0117  */
    /* JADX WARN: Code duplicated, block: B:30:0x011b  */
    public static void h0(mf3$a mf3_a, boolean z2, boolean z3, int i2) {
        String str;
        uy2 uy2Var = mf3_a.e;
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        if (z3) {
            uy2Var.y(25, i2);
            uy2Var.n(199, mi2Var);
            uy2Var.y(25, 1);
            uy2Var.v(182, b0.J, "writeStringNull", "()V", false);
            uy2Var.n(167, mi2Var2);
            uy2Var.o(mi2Var);
        }
        boolean z4 = f;
        if (!z4 && md2.c == 8 && !md2.r && !md2.h && !z2) {
            uy2Var.y(25, 1);
            uy2Var.h(178, nf3.a, "UNSAFE", "Lsun/misc/Unsafe;");
            uy2Var.y(25, i2);
            uy2Var.q(md2.g);
            uy2Var.v(182, "sun/misc/Unsafe", "getObject", "(Ljava/lang/Object;J)Ljava/lang/Object;", false);
            uy2Var.x(192, "[C");
            uy2Var.v(182, b0.J, "writeString", "([C)V", false);
        } else if (z4 || md2.c <= 8 || md2.r) {
            uy2Var.y(25, 1);
            uy2Var.y(25, i2);
            String str2 = b0.J;
            if (z2) {
                str = "writeSymbol";
            } else {
                str = "writeString";
            }
            uy2Var.v(182, str2, str, "(Ljava/lang/String;)V", false);
        } else {
            long j2 = md2.k;
            if (j2 != -1) {
                long j3 = md2.g;
                if (j3 == -1 || z2) {
                    uy2Var.y(25, 1);
                    uy2Var.y(25, i2);
                    String str3 = b0.J;
                    if (z2) {
                        str = "writeSymbol";
                    } else {
                        str = "writeString";
                    }
                    uy2Var.v(182, str3, str, "(Ljava/lang/String;)V", false);
                } else {
                    mi2 mi2Var3 = new mi2();
                    mi2 mi2Var4 = new mi2();
                    uy2Var.y(25, 1);
                    String str4 = nf3.a;
                    uy2Var.h(178, str4, "UNSAFE", "Lsun/misc/Unsafe;");
                    uy2Var.y(25, i2);
                    uy2Var.q(j3);
                    uy2Var.v(182, "sun/misc/Unsafe", "getObject", "(Ljava/lang/Object;J)Ljava/lang/Object;", false);
                    uy2Var.x(192, "[B");
                    uy2Var.h(178, str4, "UNSAFE", "Lsun/misc/Unsafe;");
                    uy2Var.y(25, i2);
                    uy2Var.q(j2);
                    uy2Var = uy2Var;
                    uy2Var.v(182, "sun/misc/Unsafe", "getByte", "(Ljava/lang/Object;J)B", false);
                    uy2Var.n(154, mi2Var3);
                    String str5 = b0.J;
                    uy2Var.v(182, str5, "writeStringLatin1", "([B)V", false);
                    uy2Var.n(167, mi2Var4);
                    uy2Var.o(mi2Var3);
                    uy2Var.v(182, str5, "writeStringUTF16", "([B)V", false);
                    uy2Var.o(mi2Var4);
                }
            } else {
                uy2Var.y(25, 1);
                uy2Var.y(25, i2);
                String str6 = b0.J;
                if (z2) {
                    str = "writeSymbol";
                } else {
                    str = "writeString";
                }
                uy2Var.v(182, str6, str, "(Ljava/lang/String;)V", false);
            }
        }
        if (z3) {
            uy2Var.o(mi2Var2);
        }
    }

    public static void k0(long j2, uy2 uy2Var, int i2, int i3, mi2 mi2Var) {
        if ((ig2$b.WriteClassName.mask & j2) == 0) {
            uy2Var.y(25, i2);
            uy2Var.n(198, mi2Var);
            uy2Var.y(25, i2);
            uy2Var.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
            uy2Var.y(25, i3);
            uy2Var.n(165, mi2Var);
            uy2Var.y(25, 1);
            uy2Var.y(25, i2);
            uy2Var.y(25, i3);
            uy2Var.v(182, b0.J, "isWriteTypeInfo", "(Ljava/lang/Object;Ljava/lang/reflect/Type;)Z", false);
            uy2Var.n(153, mi2Var);
        }
    }

    public static /* synthetic */ void v(mf3 mf3Var, pi1 pi1Var, Class cls, long j2, yh3 yh3Var, ip ipVar, Map map, Field field) {
        mf3Var.getClass();
        pi1Var.b();
        gm1 gm1VarQ = mf3Var.q(cls, j2, yh3Var, ipVar, pi1Var, field);
        if (gm1VarQ != null) {
            map.put(gm1VarQ.a, gm1VarQ);
        }
    }

    public static /* synthetic */ void w(mf3 mf3Var, pi1 pi1Var, Class cls, long j2, yh3 yh3Var, ip ipVar, Map map, Field field) {
        gm1 gm1Var;
        mf3Var.getClass();
        pi1Var.b();
        boolean z2 = true;
        if ((field.getModifiers() & 1) != 0 && (field.getModifiers() & 128) == 0) {
            z2 = false;
        }
        pi1Var.f = z2;
        gm1 gm1VarQ = mf3Var.q(cls, j2, yh3Var, ipVar, pi1Var, field);
        if (gm1VarQ == null || (gm1Var = (gm1) map.putIfAbsent(gm1VarQ.a, gm1VarQ)) == null || gm1Var.compareTo(gm1VarQ) <= 0) {
            return;
        }
        map.put(gm1VarQ.a, gm1VarQ);
    }

    public static /* synthetic */ void x(mf3 mf3Var, pi1 pi1Var, long j2, ip ipVar, yh3 yh3Var, Class cls, boolean z2, Map map, Method method) {
        be3 be3Var;
        String[] strArr;
        mf3Var.getClass();
        pi1Var.b();
        pi1Var.e |= j2;
        pi1Var.b = ipVar.z;
        yh3Var.f(ipVar, pi1Var, cls, method);
        if (pi1Var.f) {
            return;
        }
        String strR = if3.r(cls, yh3Var, ipVar, z2, pi1Var, method);
        if (ipVar.r != null) {
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                strArr = ipVar.r;
                if (i2 >= strArr.length) {
                    break;
                }
                if (strR.equals(strArr[i2])) {
                    pi1Var.d = i2;
                    z3 = true;
                }
                i2++;
            }
            if (!z3 && pi1Var.d == 0) {
                pi1Var.d = strArr.length;
            }
        }
        String[] strArr2 = ipVar.s;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str : strArr2) {
                if (!str.equals(strR)) {
                }
            }
            return;
        }
        if ((ipVar.n & ig2$b.WriteClassName.mask) == 0 || !strR.equals(ipVar.a)) {
            Class<?> returnType = method.getReturnType();
            if (c55.q(returnType) || returnType == Void.TYPE) {
                return;
            }
            method.setAccessible(true);
            Class cls2 = pi1Var.h;
            gm1 gm1VarL = null;
            if (cls2 != null) {
                try {
                    Constructor declaredConstructor = cls2.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    be3Var = (be3) declaredConstructor.newInstance(null);
                } catch (Exception e) {
                    throw new ae2("create writeUsing Writer error, method " + method.getName() + ", serializer " + pi1Var.h.getName(), e);
                }
            } else {
                be3Var = null;
            }
            if (be3Var == null && pi1Var.l) {
                be3Var = te3$a.b;
            }
            be3 be3Var2 = be3Var;
            long j3 = pi1Var.e;
            if ((18014398509481984L & j3) != 0) {
                try {
                    gm1VarL = mf3Var.l(yh3Var, cls, strR, pi1Var.d, j3, pi1Var.b, pi1Var.c, method, be3Var2);
                } catch (Throwable th) {
                    mf3Var.a.incrementAndGet();
                    mf3Var.b = th;
                }
            }
            if (gm1VarL == null) {
                gm1VarL = mf3Var.f(yh3Var, cls, strR, pi1Var.d, pi1Var.e, pi1Var.b, pi1Var.c, method, be3Var2);
            }
            gm1 gm1Var = (gm1) map.putIfAbsent(strR, gm1VarL);
            if (gm1Var == null || gm1Var.compareTo(gm1VarL) <= 0) {
                return;
            }
            map.put(strR, gm1VarL);
        }
    }

    public static String y(int i2) {
        switch (i2) {
            case 0:
                return "fieldWriter0";
            case 1:
                return "fieldWriter1";
            case 2:
                return "fieldWriter2";
            case 3:
                return "fieldWriter3";
            case 4:
                return "fieldWriter4";
            case 5:
                return "fieldWriter5";
            case 6:
                return "fieldWriter6";
            case 7:
                return "fieldWriter7";
            case 8:
                return "fieldWriter8";
            case 9:
                return "fieldWriter9";
            case 10:
                return "fieldWriter10";
            case 11:
                return "fieldWriter11";
            case 12:
                return "fieldWriter12";
            case 13:
                return "fieldWriter13";
            case 14:
                return "fieldWriter14";
            case 15:
                return "fieldWriter15";
            default:
                int iL = h52.l(i2) + 11;
                char[] cArr = new char[iL];
                "fieldWriter".getChars(0, 11, cArr, 0);
                h52.g(i2, iL, cArr);
                return new String(cArr);
        }
    }

    public void A(mf3$a mf3_a, gm1 gm1Var, int i2) {
        String str;
        String str2;
        uy2 uy2Var = mf3_a.e;
        Class cls = mf3_a.b;
        String strC = b0.c(cls);
        Class cls2 = gm1Var.c;
        Member member = gm1Var.i;
        if (member == null) {
            member = gm1Var.j;
        }
        if (member instanceof Method) {
            uy2Var.y(25, i2);
            uy2Var.x(192, strC);
            uy2Var.v(182, strC, member.getName(), "()" + b0.a(cls2), false);
            return;
        }
        if (Modifier.isPublic(cls.getModifiers()) && Modifier.isPublic(member.getModifiers()) && !this.e.d(cls)) {
            uy2Var.y(25, i2);
            uy2Var.x(192, strC);
            uy2Var.h(180, strC, member.getName(), b0.a(cls2));
            return;
        }
        Field field = (Field) member;
        String strC2 = null;
        if (cls2 == Integer.TYPE) {
            str = "getInt";
            str2 = "(Ljava/lang/Object;J)I";
        } else if (cls2 == Long.TYPE) {
            str = "getLong";
            str2 = "(Ljava/lang/Object;J)J";
        } else if (cls2 == Float.TYPE) {
            str = "getFloat";
            str2 = "(Ljava/lang/Object;J)F";
        } else if (cls2 == Double.TYPE) {
            str = "getDouble";
            str2 = "(Ljava/lang/Object;J)D";
        } else if (cls2 == Character.TYPE) {
            str = "getChar";
            str2 = "(Ljava/lang/Object;J)C";
        } else if (cls2 == Byte.TYPE) {
            str = "getByte";
            str2 = "(Ljava/lang/Object;J)B";
        } else if (cls2 == Short.TYPE) {
            str = "getShort";
            str2 = "(Ljava/lang/Object;J)S";
        } else if (cls2 == Boolean.TYPE) {
            str = "getBoolean";
            str2 = "(Ljava/lang/Object;J)Z";
        } else {
            if (cls2.isEnum()) {
                strC2 = "java/lang/Enum";
            } else if (yh3.o(cls2)) {
                strC2 = b0.c(cls2);
            } else if (cls2.isArray() && yh3.o(cls2.getComponentType())) {
                strC2 = b0.c(cls2);
            } else if (Map.class.isAssignableFrom(cls2)) {
                strC2 = "java/util/Map";
            } else if (List.class.isAssignableFrom(cls2)) {
                strC2 = "java/util/List";
            } else if (Collection.class.isAssignableFrom(cls2)) {
                strC2 = "java/util/Collection";
            }
            str = "getObject";
            str2 = "(Ljava/lang/Object;J)Ljava/lang/Object;";
        }
        uy2Var.h(178, nf3.a, "UNSAFE", "Lsun/misc/Unsafe;");
        uy2Var.y(25, i2);
        uy2Var.q(md2.a.objectFieldOffset(field));
        uy2Var.v(182, "sun/misc/Unsafe", str, str2, false);
        if (strC2 != null) {
            uy2Var.x(192, strC2);
        }
    }

    public final void B(List list, ya0 ya0Var, String str, String str2) {
        uy2 uy2VarF = ya0Var.f(1, "<init>", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", 64);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(22, 4);
        uy2VarF.y(25, 6);
        uy2VarF.v(183, str2, "<init>", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", false);
        if (str2 == b0.b) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                uy2VarF.y(25, 0);
                uy2VarF.l(89);
                uy2VarF.h(180, b0.b, "fieldWriterArray", b0.M);
                if (i2 == 0) {
                    uy2VarF.l(3);
                } else if (i2 == 1) {
                    uy2VarF.l(4);
                } else if (i2 == 2) {
                    uy2VarF.l(5);
                } else if (i2 == 3) {
                    uy2VarF.l(6);
                } else if (i2 == 4) {
                    uy2VarF.l(7);
                } else if (i2 == 5) {
                    uy2VarF.l(8);
                } else if (i2 >= 128) {
                    uy2VarF.m(17, i2);
                } else {
                    uy2VarF.m(16, i2);
                }
                uy2VarF.l(50);
                uy2VarF.x(192, b0.K);
                uy2VarF.h(181, str, y(i2), b0.L);
            }
        }
        uy2VarF.l(177);
        uy2VarF.u(7, 7);
    }

    public final void C(yh3 yh3Var, Class cls, List list, ya0 ya0Var, String str, long j2) {
        uy2 uy2VarF = ya0Var.f(1, "write", k, list.size() < 6 ? 512 : DataUtil.SIZE_1K);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        mf3$a mf3_a = new mf3$a(yh3Var, cls, j2, str, uy2VarF, 8, false);
        mf3_a.g();
        mf3_a.d(ig2$b.IgnoreErrorGetter.mask, mi2Var3);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        String str2 = b0.b;
        String str3 = m;
        uy2VarF.v(183, str2, "write", str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var3);
        uy2VarF.y(25, 1);
        String str4 = b0.J;
        uy2VarF.h(180, str4, "jsonb", "Z");
        uy2VarF.n(153, mi2Var);
        ig2$b ig2_b = ig2$b.BeanToArray;
        mf3_a.d(ig2_b.mask, mi2Var2);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(182, str, "writeArrayMappingJSONB", str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var2);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(182, str, "writeJSONB", str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var);
        mi2 mi2Var4 = new mi2();
        mf3_a.d(ig2_b.mask, mi2Var4);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(182, str, "writeArrayMapping", str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var4);
        mi2 mi2Var5 = new mi2();
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        String str5 = b0.I;
        uy2VarF.v(185, str5, "hasFilter", F, true);
        uy2VarF.n(153, mi2Var5);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(182, str, "writeWithFilter", str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var5);
        mi2 mi2Var6 = new mi2();
        if (!Serializable.class.isAssignableFrom(cls)) {
            mi2 mi2Var7 = new mi2();
            mf3_a.d(ig2$b.IgnoreNoneSerializable.mask, mi2Var7);
            uy2VarF.y(25, 1);
            uy2VarF.v(182, str4, "writeNull", "()V", false);
            uy2VarF.n(167, mi2Var6);
            uy2VarF.o(mi2Var7);
            mi2 mi2Var8 = new mi2();
            mf3_a.d(ig2$b.ErrorOnNoneSerializable.mask, mi2Var8);
            uy2VarF.y(25, 0);
            uy2VarF.v(182, mf3_a.d, "errorOnNoneSerializable", "()V", false);
            uy2VarF.n(167, mi2Var6);
            uy2VarF.o(mi2Var8);
        }
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str4, "startObject", "()V", false);
        uy2VarF.l(4);
        uy2VarF.y(54, 7);
        mi2 mi2Var9 = new mi2();
        k0(j2, uy2VarF, 2, 4, mi2Var9);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.v(185, str5, "writeTypeInfo", E, true);
        uy2VarF.l(4);
        uy2VarF.l(130);
        uy2VarF.y(54, 7);
        uy2VarF.o(mi2Var9);
        for (int i2 = 0; i2 < list.size(); i2++) {
            J(mf3_a, (gm1) list.get(i2), 2, i2);
        }
        uy2VarF.y(25, 1);
        uy2VarF.v(182, b0.J, "endObject", "()V", false);
        uy2VarF.o(mi2Var6);
        uy2VarF.l(177);
        int i3 = mf3_a.h;
        uy2VarF.u(i3 + 1, i3 + 1);
    }

    public final void D(yh3 yh3Var, String str, Class cls, long j2, List list, ya0 ya0Var, String str2) {
        String str3 = k;
        uy2 uy2VarF = ya0Var.f(1, str, str3, 512);
        mi2 mi2Var = new mi2();
        uy2VarF.y(25, 1);
        String str4 = b0.J;
        uy2VarF.h(180, str4, "jsonb", "Z");
        uy2VarF.n(153, mi2Var);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(182, str2, "writeArrayMappingJSONB", m, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var);
        mi2 mi2Var2 = new mi2();
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.v(185, b0.I, "hasFilter", F, true);
        uy2VarF.n(153, mi2Var2);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.y(25, 2);
        uy2VarF.y(25, 3);
        uy2VarF.y(25, 4);
        uy2VarF.y(22, 5);
        uy2VarF.v(183, b0.b, str, str3, false);
        uy2VarF.l(177);
        uy2VarF.o(mi2Var2);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str4, "startArray", "()V", false);
        mf3$a mf3_a = new mf3$a(yh3Var, cls, j2, str2, uy2VarF, 7, false);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 != 0) {
                uy2VarF.y(25, 1);
                uy2VarF.v(182, b0.J, "writeComma", "()V", false);
            }
            L((gm1) list.get(i2), mf3_a, 2, i2);
        }
        uy2VarF.y(25, 1);
        uy2VarF.v(182, b0.J, "endArray", "()V", false);
        uy2VarF.l(177);
        int i3 = mf3_a.h;
        uy2VarF.u(i3 + 1, i3 + 1);
    }

    public final void E(yh3 yh3Var, Class cls, long j2, List list, ya0 ya0Var, String str, long j3) {
        uy2 uy2VarF = ya0Var.f(1, "writeArrayMappingJSONB", k, 512);
        mi2 mi2Var = new mi2();
        k0(j2, uy2VarF, 2, 4, mi2Var);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str, "writeClassInfo", H, false);
        uy2VarF.o(mi2Var);
        int size = list.size();
        uy2VarF.y(25, 1);
        if (size >= 128) {
            uy2VarF.m(17, size);
        } else {
            uy2VarF.m(16, size);
        }
        uy2VarF.v(182, b0.J, "startArray", "(I)V", false);
        mf3$a mf3_a = new mf3$a(yh3Var, cls, j2, str, uy2VarF, 7, true);
        mf3_a.g();
        for (int i2 = 0; i2 < size; i2++) {
            j0(mf3_a, (gm1) list.get(i2), 2, i2, false);
        }
        uy2VarF.l(177);
        int i3 = mf3_a.h;
        uy2VarF.u(i3 + 1, i3 + 1);
    }

    public final void F(yh3 yh3Var, Class cls, List list, ya0 ya0Var, String str, long j2) {
        uy2 uy2VarF = ya0Var.f(1, "writeJSONB", k, list.size() < 6 ? 512 : DataUtil.SIZE_1K);
        mf3$a mf3_a = new mf3$a(yh3Var, cls, j2, str, uy2VarF, 7, true);
        mf3_a.g();
        mi2 mi2Var = new mi2();
        boolean zIsAssignableFrom = Serializable.class.isAssignableFrom(cls);
        if (!zIsAssignableFrom) {
            mi2 mi2Var2 = new mi2();
            mf3_a.d(ig2$b.IgnoreNoneSerializable.mask, mi2Var2);
            uy2VarF.y(25, 1);
            uy2VarF.v(182, b0.J, "writeNull", "()V", false);
            uy2VarF.n(167, mi2Var);
            uy2VarF.o(mi2Var2);
            mi2 mi2Var3 = new mi2();
            mf3_a.d(ig2$b.ErrorOnNoneSerializable.mask, mi2Var3);
            uy2VarF.y(25, 0);
            uy2VarF.v(182, mf3_a.d, "errorOnNoneSerializable", "()V", false);
            uy2VarF.n(167, mi2Var);
            uy2VarF.o(mi2Var3);
        }
        mi2 mi2Var4 = new mi2();
        k0(j2, uy2VarF, 2, 4, mi2Var4);
        uy2VarF.y(25, 0);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, str, "writeClassInfo", H, false);
        uy2VarF.o(mi2Var4);
        uy2VarF.y(25, 1);
        uy2VarF.v(182, b0.J, "startObject", "()V", false);
        for (int i2 = 0; i2 < list.size(); i2++) {
            T(mf3_a, (gm1) list.get(i2), 2, i2);
        }
        uy2VarF.y(25, 1);
        uy2VarF.v(182, b0.J, "endObject", "()V", false);
        uy2VarF.o(mi2Var);
        uy2VarF.l(177);
        int i3 = mf3_a.h;
        uy2VarF.u(i3 + 1, i3 + 1);
    }

    public final void G(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        uy2 uy2Var = mf3_a.e;
        uy2Var.y(25, 0);
        uy2Var.h(180, mf3_a.d, y(i3), b0.L);
        uy2Var.y(25, 1);
        uy2Var.l(3);
        A(mf3_a, gm1Var, i2);
        uy2Var.v(182, b0.K, "writeDate", q, false);
    }

    public final void H(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        boolean z2 = mf3_a.g;
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        String str = mf3_a.d;
        int iJ = mf3_a.j(cls);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        mf3_a.e(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask, mi2Var3, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str2 = b0.J;
        uy2Var.v(182, str2, "writeNumberNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        if (z2) {
            I(mf3_a, i3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Double", "doubleValue", "()D", false);
            uy2Var.v(182, str2, "writeDouble", "(D)V", false);
        } else {
            uy2Var.y(25, 0);
            uy2Var.h(180, str, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Double", "doubleValue", "()D", false);
            uy2Var.v(182, b0.K, "writeDouble", o, false);
        }
        uy2Var.o(mi2Var);
    }

    public final void I(mf3$a mf3_a, int i2) {
        uy2 uy2Var = mf3_a.e;
        String str = mf3_a.d;
        uy2Var.y(25, 0);
        uy2Var.h(180, str, y(i2), b0.L);
        uy2Var.y(25, 1);
        uy2Var.v(182, b0.K, mf3_a.g ? "writeFieldNameJSONB" : "writeFieldName", l, false);
    }

    public final void J(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        if (cls == Boolean.TYPE) {
            M(mf3_a, gm1Var, i2, i3, false);
            return;
        }
        if (cls == boolean[].class || cls == byte[].class || cls == char[].class || cls == short[].class || cls == float[].class || cls == double[].class) {
            K(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Character.TYPE || cls == Byte.TYPE || cls == Short.TYPE || cls == Float.TYPE || cls == Double.TYPE) {
            I(mf3_a, i3);
            i0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Integer.TYPE) {
            P(mf3_a, gm1Var, i2, i3, false);
            return;
        }
        if (cls == int[].class) {
            S(mf3_a, gm1Var, i2, i3, false);
            return;
        }
        if (cls == Long.TYPE) {
            Q(mf3_a, gm1Var, i2, i3, false);
            return;
        }
        if (cls == long[].class && mf3_a.a.h(Long.class) == tg3.c) {
            R(mf3_a, gm1Var, i2, i3, false);
            return;
        }
        if (cls == Integer.class) {
            Z(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Long.class) {
            a0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Float.class) {
            Y(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Double.class) {
            H(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == String.class) {
            X(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls.isEnum() && xp.M(cls, mf3_a.a) == null && !(gm1Var instanceof ro1)) {
            O(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Date.class) {
            N(mf3_a, gm1Var, i2, i3);
        } else if (cls == List.class) {
            U(mf3_a, gm1Var, i2, i3);
        } else {
            V(mf3_a, gm1Var, i2, i3);
        }
    }

    public final void K(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        String str;
        String str2;
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        if (cls == char[].class) {
            str = y;
            str2 = "writeString";
        } else if (cls == boolean[].class) {
            str = s;
            str2 = "writeBool";
        } else if (cls == byte[].class) {
            str = x;
            str2 = "writeBinary";
        } else if (cls == short[].class) {
            str = w;
            str2 = "writeInt16";
        } else if (cls == float[].class) {
            str = t;
            str2 = "writeFloat";
        } else if (cls == double[].class) {
            str = u;
            str2 = "writeDouble";
        } else if (!cls.isEnum()) {
            p71.a();
            return;
        } else {
            str = z;
            str2 = "writeEnumJSONB";
        }
        String str3 = str;
        String str4 = str2;
        uy2Var.y(25, 0);
        uy2Var.h(180, mf3_a.d, y(i3), b0.L);
        uy2Var.y(25, 1);
        A(mf3_a, gm1Var, i2);
        uy2Var.v(182, b0.K, str4, str3, false);
    }

    public final void L(gm1 gm1Var, mf3$a mf3_a, int i2, int i3) {
        Class cls = mf3_a.b;
        Class cls2 = gm1Var.c;
        String strC = b0.c(cls);
        boolean z2 = false;
        Class cls3 = Long.TYPE;
        if ((cls2 == cls3 || cls2 == Long.class || cls2 == long[].class) && (mf3_a.a.g & 4) != 0 && mf3_a.a.h(Long.class) != tg3.c) {
            z2 = true;
        }
        if (cls2 == Boolean.TYPE || cls2 == boolean[].class || cls2 == Character.TYPE || cls2 == char[].class || cls2 == Byte.TYPE || cls2 == byte[].class || cls2 == Short.TYPE || cls2 == short[].class || cls2 == Integer.TYPE || cls2 == int[].class || cls2 == cls3 || ((cls2 == long[].class && !z2) || cls2 == Float.TYPE || cls2 == float[].class || cls2 == Double.TYPE || cls2 == double[].class || cls2 == String.class || cls2 == Integer.class || cls2 == Long.class || cls2 == BigDecimal.class || cls2.isEnum())) {
            i0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls2 == Date.class) {
            G(mf3_a, gm1Var, i2, i3);
        } else if (gm1Var instanceof io1) {
            b0(mf3_a, i2, i3, gm1Var);
        } else {
            e0(mf3_a, i2, i3, gm1Var, strC);
        }
    }

    public final void M(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        uy2 uy2Var = mf3_a.e;
        String str = mf3_a.d;
        int iJ = mf3_a.j(Boolean.TYPE);
        int iJ2 = mf3_a.j("WRITE_DEFAULT_VALUE");
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(54, iJ);
        uy2Var.n(154, mi2Var);
        uy2Var.y(21, iJ2);
        uy2Var.n(153, mi2Var);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var);
        uy2Var.y(25, 0);
        uy2Var.h(180, str, y(i3), b0.L);
        uy2Var.y(25, 1);
        uy2Var.y(21, iJ);
        uy2Var.v(182, b0.K, "writeBool", r, false);
        uy2Var.o(mi2Var2);
    }

    public final void N(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        int iJ = mf3_a.j(cls);
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(198, mi2Var);
        uy2Var.y(25, 0);
        uy2Var.h(180, mf3_a.d, y(i3), b0.L);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, "java/util/Date", "getTime", "()J", false);
        uy2Var.v(182, b0.K, "writeDate", n, false);
        uy2Var.n(167, mi2Var3);
        uy2Var.o(mi2Var);
        if ((gm1Var.d & ig2$b.WriteNulls.mask) == 0) {
            uy2Var.y(21, mf3_a.j("WRITE_NULLS"));
            uy2Var.n(154, mi2Var2);
            uy2Var.n(167, mi2Var3);
        }
        uy2Var.o(mi2Var2);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.v(182, b0.J, "writeNull", "()V", false);
        uy2Var.o(mi2Var3);
    }

    public final void O(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        Class cls = gm1Var.c;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(cls);
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        uy2Var.n(198, mi2Var);
        uy2Var.y(25, 0);
        uy2Var.h(180, mf3_a.d, y(i3), b0.L);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, b0.K, "writeEnum", z, false);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var);
        uy2Var.y(21, mf3_a.j("WRITE_NULLS"));
        uy2Var.n(153, mi2Var2);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.v(182, b0.J, "writeNull", "()V", false);
        uy2Var.o(mi2Var2);
    }

    public final void P(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        uy2 uy2Var = mf3_a.e;
        String str = gm1Var.f;
        int iJ = mf3_a.j(Integer.TYPE);
        int iJ2 = mf3_a.j("WRITE_DEFAULT_VALUE");
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(54, iJ);
        uy2Var.n(154, mi2Var);
        uy2Var.y(21, iJ2);
        uy2Var.n(153, mi2Var);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.y(21, iJ);
        if ("string".equals(str)) {
            uy2Var.v(184, "java/lang/Integer", "toString", "(I)Ljava/lang/String;", false);
            uy2Var.v(182, b0.J, "writeString", "(Ljava/lang/String;)V", false);
        } else if (str != null) {
            uy2Var.s(str);
            uy2Var.v(182, b0.J, "writeInt32", "(ILjava/lang/String;)V", false);
        } else if (str != null) {
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
            uy2Var.v(182, b0.J, "writeInt32", "(ILjava/text/DecimalFormat;)V", false);
        } else {
            uy2Var.v(182, b0.J, "writeInt32", "(I)V", false);
        }
        uy2Var.o(mi2Var2);
    }

    public final void Q(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        uy2 uy2Var;
        uy2 uy2Var2 = mf3_a.e;
        String str = gm1Var.f;
        String str2 = mf3_a.d;
        int iJ = mf3_a.j(Long.TYPE);
        int iJ2 = mf3_a.j("WRITE_DEFAULT_VALUE");
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var2.l(92);
        uy2Var2.y(55, iJ);
        uy2Var2.l(9);
        uy2Var2.l(148);
        uy2Var2.n(154, mi2Var);
        uy2Var2.y(21, iJ2);
        uy2Var2.n(153, mi2Var);
        uy2Var2.n(167, mi2Var2);
        uy2Var2.o(mi2Var);
        boolean zEquals = "iso8601".equals(str);
        if (zEquals || (gm1Var.d & (ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask | ig2$b.BrowserCompatible.mask)) != 0) {
            uy2Var = uy2Var2;
            uy2Var.y(25, 0);
            uy2Var.h(180, str2, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(22, iJ);
            uy2Var.v(182, b0.K, zEquals ? "writeDate" : "writeInt64", n, false);
        } else {
            I(mf3_a, i3);
            uy2Var2.y(25, 1);
            uy2Var2.y(22, iJ);
            uy2Var2.v(182, b0.J, "writeInt64", "(J)V", false);
            uy2Var = uy2Var2;
        }
        uy2Var.o(mi2Var2);
    }

    public final void R(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(gm1Var.c);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(21, mf3_a.j("WRITE_NULLS"));
        uy2Var.n(154, mi2Var3);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str = b0.J;
        uy2Var.v(182, str, "writeArrayNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str, "writeInt64", "([J)V", false);
        uy2Var.o(mi2Var);
    }

    public void S(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(gm1Var.c);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(21, mf3_a.j("WRITE_NULLS"));
        uy2Var.n(154, mi2Var3);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str = b0.J;
        uy2Var.v(182, str, "writeArrayNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str, "writeInt32", "([I)V", false);
        uy2Var.o(mi2Var);
    }

    public final void T(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        if (cls == Boolean.TYPE) {
            M(mf3_a, gm1Var, i2, i3, true);
            return;
        }
        if (cls == boolean[].class || cls == byte[].class || cls == char[].class || cls == short[].class || cls == float[].class || cls == double[].class) {
            K(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Character.TYPE || cls == Byte.TYPE || cls == Short.TYPE || cls == Float.TYPE || cls == Double.TYPE) {
            I(mf3_a, i3);
            i0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Integer.TYPE) {
            P(mf3_a, gm1Var, i2, i3, true);
            return;
        }
        if (cls == int[].class) {
            S(mf3_a, gm1Var, i2, i3, true);
            return;
        }
        if (cls == Long.TYPE) {
            Q(mf3_a, gm1Var, i2, i3, true);
            return;
        }
        if (cls == long[].class && mf3_a.a.h(Long.class) == tg3.c) {
            R(mf3_a, gm1Var, i2, i3, true);
            return;
        }
        if (cls == Integer.class) {
            Z(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Long.class) {
            a0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == String.class) {
            X(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls.isEnum()) {
            K(mf3_a, gm1Var, i2, i3);
        } else if (cls == Date.class) {
            N(mf3_a, gm1Var, i2, i3);
        } else {
            W(mf3_a, gm1Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    public final void U(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        Class clsJ;
        boolean z2;
        int i4;
        Type type = gm1Var.b;
        Class cls = gm1Var.c;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(cls);
        int iJ2 = mf3_a.j("REF_PATH");
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                clsJ = c55.j(type2);
                if (type2 == String.class || type2 == Integer.class || type2 == Long.class) {
                    z2 = true;
                }
            } else {
                clsJ = null;
            }
            z2 = false;
        } else {
            clsJ = null;
            z2 = false;
        }
        Class cls2 = clsJ;
        int iJ3 = mf3_a.j(cls);
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ3);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        uy2Var.n(198, mi2Var);
        mi2 mi2Var3 = new mi2();
        mi2 mi2Var4 = new mi2();
        mf3_a.d(ig2$b.ReferenceDetection.mask, mi2Var3);
        uy2Var.y(25, i2);
        uy2Var.y(25, iJ);
        uy2Var.n(166, mi2Var4);
        uy2Var.y(25, 1);
        uy2Var.s("..");
        String str = b0.J;
        boolean z3 = z2;
        uy2Var.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var4);
        uy2Var.y(25, 1);
        uy2Var.y(25, 0);
        String str2 = mf3_a.d;
        String strY = y(i3);
        String str3 = b0.L;
        uy2Var.h(180, str2, strY, str3);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str, "setPath", G, false);
        uy2Var.l(89);
        uy2Var.y(58, iJ2);
        uy2Var.n(198, mi2Var3);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ2);
        uy2Var.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str, "popPath", "(Ljava/lang/Object;)V", false);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var3);
        mi2 mi2Var5 = new mi2();
        mf3_a.d(ig2$b.NotWriteEmptyArray.mask, mi2Var5);
        uy2Var.y(25, iJ);
        uy2Var.v(185, "java/util/Collection", "isEmpty", "()Z", true);
        uy2Var.n(153, mi2Var5);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var5);
        if (z3) {
            I(mf3_a, i3);
            i4 = i3;
            d0(mf3_a, i4, uy2Var, cls, cls2, iJ3);
            uy2Var = uy2Var;
        } else {
            i4 = i3;
            uy2Var.y(25, 0);
            uy2Var.h(180, mf3_a.d, y(i4), str3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ3);
            uy2Var.v(182, b0.K, mf3_a.g ? "writeListJSONB" : "writeList", A, false);
        }
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str, "popPath", "(Ljava/lang/Object;)V", false);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var);
        mf3_a.d(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask, mi2Var2);
        I(mf3_a, i4);
        uy2Var.y(25, 1);
        uy2Var.v(182, str, "writeArrayNull", "()V", false);
        uy2Var.o(mi2Var2);
    }

    public final void V(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        mi2 mi2Var;
        mi2 mi2Var2;
        int i4;
        Object obj;
        int i5;
        String str;
        long j2;
        long j3;
        long j4;
        mi2 mi2Var3;
        int i6;
        mi2 mi2Var4;
        String str2;
        Class cls = gm1Var.c;
        Type type = gm1Var.b;
        String str3 = gm1Var.a;
        boolean zN = yh3.n(cls);
        int iJ = mf3_a.j(cls);
        Integer numValueOf = !zN ? Integer.valueOf(mf3_a.j("REF_PATH")) : null;
        long j5 = gm1Var.d | mf3_a.c;
        uy2 uy2Var = mf3_a.e;
        mi2 mi2Var5 = new mi2();
        mi2 mi2Var6 = new mi2();
        if (gm1Var.k()) {
            uy2Var.y(25, 0);
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, i2);
            mi2Var2 = mi2Var5;
            mi2Var = mi2Var6;
            uy2Var.v(182, b0.K, "write", B, false);
            uy2Var.l(87);
            uy2Var.n(167, mi2Var);
        } else {
            mi2Var = mi2Var6;
            mi2Var2 = mi2Var5;
        }
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(198, mi2Var2);
        if (Serializable.class.isAssignableFrom(cls) || cls == List.class) {
            i4 = 25;
        } else {
            i4 = 25;
            uy2Var.y(25, 1);
            if (gm1Var.j()) {
                uy2Var.y(25, iJ);
                uy2Var.v(182, b0.J, "isIgnoreNoneSerializable", "(Ljava/lang/Object;)Z", false);
            } else {
                uy2Var.v(182, b0.J, "isIgnoreNoneSerializable", "()Z", false);
            }
            uy2Var.n(154, mi2Var);
        }
        if (zN == 0) {
            mi2 mi2Var7 = new mi2();
            mi2 mi2Var8 = new mi2();
            int iJ2 = mf3_a.j("REF_DETECT");
            uy2Var.y(i4, 1);
            if (cls == Object.class) {
                uy2Var.y(i4, iJ);
                str2 = b0.J;
                mi2Var3 = mi2Var7;
                obj = "REF_DETECT";
                i6 = 153;
                mi2Var4 = mi2Var8;
                uy2Var.v(182, str2, "isRefDetect", "(Ljava/lang/Object;)Z", false);
            } else {
                obj = "REF_DETECT";
                mi2Var3 = mi2Var7;
                i6 = 153;
                mi2Var4 = mi2Var8;
                str2 = b0.J;
                uy2Var.v(182, str2, "isRefDetect", "()Z", false);
            }
            uy2Var.l(89);
            uy2Var.y(54, iJ2);
            uy2Var.n(i6, mi2Var3);
            uy2Var.y(25, i2);
            uy2Var.y(25, iJ);
            uy2Var.n(166, mi2Var4);
            I(mf3_a, i3);
            uy2Var.y(25, 1);
            uy2Var.s("..");
            uy2Var.v(182, str2, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var.n(167, mi2Var);
            uy2Var.o(mi2Var4);
            uy2Var.y(25, 1);
            uy2Var.y(25, 0);
            i5 = 180;
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str2, "setPath", G, false);
            uy2Var.l(89);
            uy2Var.y(58, numValueOf.intValue());
            uy2Var.n(198, mi2Var3);
            I(mf3_a, i3);
            uy2Var.y(25, 1);
            uy2Var.y(25, numValueOf.intValue());
            uy2Var.v(182, str2, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str2, "popPath", "(Ljava/lang/Object;)V", false);
            uy2Var.n(167, mi2Var);
            uy2Var.o(mi2Var3);
        } else {
            str3 = str3;
            mi2Var2 = mi2Var2;
            obj = "REF_DETECT";
            i5 = 180;
        }
        if (Object[].class.isAssignableFrom(cls)) {
            mi2 mi2Var9 = new mi2();
            mf3_a.d(ig2$b.NotWriteEmptyArray.mask, mi2Var9);
            uy2Var.y(25, iJ);
            uy2Var.x(192, "[Ljava/lang/Object;");
            uy2Var.l(190);
            uy2Var.n(154, mi2Var9);
            uy2Var.n(167, mi2Var);
            uy2Var.o(mi2Var9);
        }
        I(mf3_a, i3);
        if (cls == BigDecimal.class) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.q(j5);
            if (gm1Var.g != null) {
                uy2Var.y(25, 0);
                uy2Var.h(i5, mf3_a.d, y(i3), b0.L);
                uy2Var.h(i5, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
            } else {
                uy2Var.l(1);
            }
            uy2Var.v(182, b0.J, "writeDecimal", "(Ljava/math/BigDecimal;JLjava/text/DecimalFormat;)V", false);
        } else if (cls == BigInteger.class) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            if (j5 == 0) {
                uy2Var.v(182, b0.J, "writeBigInt", "(Ljava/math/BigInteger;)V", false);
            } else {
                uy2Var.q(j5);
                uy2Var.v(182, b0.J, "writeBigInt", "(Ljava/math/BigInteger;J)V", false);
            }
        } else if (cls == UUID.class) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, b0.J, "writeUUID", "(Ljava/util/UUID;)V", false);
        } else if (cls == LocalDate.class && gm1Var.f == null && mf3_a.a.h(LocalDate.class) == dh3.p) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, b0.J, "writeLocalDate", "(Ljava/time/LocalDate;)V", false);
        } else if (cls == OffsetDateTime.class && gm1Var.f == null && mf3_a.a.h(OffsetDateTime.class) == jh3.p) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, b0.J, "writeOffsetDateTime", "(Ljava/time/OffsetDateTime;)V", false);
        } else if (cls == String[].class) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, b0.J, "writeString", "([Ljava/lang/String;)V", false);
        } else {
            uy2Var.y(25, 0);
            uy2Var.h(i5, mf3_a.d, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
            uy2Var.v(182, b0.K, "getObjectWriter", C, false);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.s(str3);
            mf3$a.a(mf3_a, i3, type);
            uy2Var.q(j5);
            uy2Var.v(185, b0.I, (ig2$b.BeanToArray.mask & j5) != 0 ? "writeArrayMapping" : "write", m, true);
        }
        uy2Var.n(167, mi2Var);
        if (!zN) {
            int iJ3 = mf3_a.j(obj);
            mi2 mi2Var10 = new mi2();
            uy2Var.y(21, iJ3);
            uy2Var.n(153, mi2Var10);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, b0.J, "popPath", "(Ljava/lang/Object;)V", false);
            uy2Var.o(mi2Var10);
        }
        uy2Var.o(mi2Var2);
        long j6 = ig2$b.WriteNulls.mask;
        if ((j5 & j6) == 0) {
            if (cls == AtomicLongArray.class || cls == AtomicIntegerArray.class || Collection.class.isAssignableFrom(cls) || cls.isArray()) {
                j2 = ig2$b.WriteNullListAsEmpty.mask | j6;
                j3 = ig2$b.NullAsDefaultValue.mask;
            } else if (Number.class.isAssignableFrom(cls)) {
                j2 = ig2$b.WriteNullNumberAsZero.mask | j6;
                j3 = ig2$b.NullAsDefaultValue.mask;
            } else if (cls == Boolean.class) {
                j2 = ig2$b.WriteNullBooleanAsFalse.mask | j6;
                j3 = ig2$b.NullAsDefaultValue.mask;
            } else {
                if (cls == String.class) {
                    j2 = ig2$b.WriteNullStringAsEmpty.mask | j6;
                    j3 = ig2$b.NullAsDefaultValue.mask;
                } else {
                    j4 = j6;
                }
                mf3_a.d(j4, mi2Var);
            }
            j4 = j2 | j3;
            mf3_a.d(j4, mi2Var);
        }
        I(mf3_a, i3);
        if (cls == AtomicLongArray.class || cls == AtomicIntegerArray.class || Collection.class.isAssignableFrom(cls) || cls.isArray()) {
            str = "writeArrayNull";
        } else if (Number.class.isAssignableFrom(cls)) {
            str = "writeNumberNull";
        } else if (cls == Boolean.class) {
            str = "writeBooleanNull";
        } else {
            str = (cls == String.class || cls == Appendable.class || cls == StringBuffer.class || cls == StringBuilder.class) ? "writeStringNull" : "writeNull";
        }
        String str4 = str;
        uy2Var.y(25, 1);
        uy2Var.v(182, b0.J, str4, "()V", false);
        uy2Var.o(mi2Var);
    }

    public final void W(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        int i4;
        Class cls;
        Object obj;
        mf3$a mf3_a2;
        int i5;
        uy2 uy2Var;
        mi2 mi2Var;
        int i6;
        int i7;
        String str;
        uy2 uy2Var2 = mf3_a.e;
        Class cls2 = gm1Var.c;
        String str2 = gm1Var.a;
        boolean zN = yh3.n(cls2);
        int iJ = mf3_a.j(cls2);
        Integer numValueOf = !zN ? Integer.valueOf(mf3_a.j("REF_PATH")) : null;
        mi2 mi2Var2 = new mi2();
        new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var2.l(89);
        uy2Var2.y(58, iJ);
        uy2Var2.n(198, mi2Var2);
        if (Serializable.class.isAssignableFrom(cls2) || cls2 == List.class) {
            zN = zN;
            numValueOf = numValueOf;
            i4 = 25;
            cls = List.class;
        } else {
            uy2Var2.y(25, 1);
            if (gm1Var.j()) {
                i4 = 25;
                cls = List.class;
                uy2Var2.y(25, iJ);
                uy2Var2.v(182, b0.J, "isIgnoreNoneSerializable", "(Ljava/lang/Object;)Z", false);
            } else {
                cls = List.class;
                i4 = 25;
                uy2Var2.v(182, b0.J, "isIgnoreNoneSerializable", "()Z", false);
            }
            uy2Var2.n(154, mi2Var2);
        }
        if (zN) {
            obj = "REF_DETECT";
            cls2 = cls2;
            str2 = str2;
        } else {
            mi2 mi2Var3 = new mi2();
            mi2 mi2Var4 = new mi2();
            int iJ2 = mf3_a.j("REF_DETECT");
            uy2Var2.y(i4, 1);
            if (cls2 == Object.class) {
                uy2Var2.y(i4, iJ);
                str = b0.J;
                obj = "REF_DETECT";
                mi2Var = mi2Var3;
                i6 = iJ2;
                i7 = 153;
                uy2Var2.v(182, str, "isRefDetect", "(Ljava/lang/Object;)Z", false);
            } else {
                obj = "REF_DETECT";
                mi2Var = mi2Var3;
                i6 = iJ2;
                i7 = 153;
                str = b0.J;
                uy2Var2.v(182, str, "isRefDetect", "()Z", false);
            }
            uy2Var2.l(89);
            uy2Var2.y(54, i6);
            uy2Var2.n(i7, mi2Var);
            uy2Var2.y(25, i2);
            uy2Var2.y(25, iJ);
            uy2Var2.n(166, r23);
            I(mf3_a, i3);
            uy2Var2.y(25, 1);
            uy2Var2.s("..");
            uy2Var2.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var2.n(167, mi2Var2);
            uy2Var2.o(mi2Var4);
            uy2Var2.y(25, 1);
            uy2Var2.y(25, 0);
            uy2Var2.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var2.y(25, iJ);
            uy2Var2.v(182, str, "setPath", G, false);
            uy2Var2.l(89);
            uy2Var2.y(58, numValueOf.intValue());
            uy2Var2.n(198, mi2Var);
            I(mf3_a, i3);
            uy2Var2.y(25, 1);
            uy2Var2.y(25, numValueOf.intValue());
            uy2Var2.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var2.y(25, 1);
            uy2Var2.y(25, iJ);
            uy2Var2.v(182, str, "popPath", "(Ljava/lang/Object;)V", false);
            uy2Var2.n(167, mi2Var2);
            uy2Var2.o(mi2Var);
        }
        I(mf3_a, i3);
        Class clsC = gm1Var.c();
        Class cls3 = cls2;
        if (cls3 == cls && (clsC == String.class || clsC == Integer.class || clsC == Long.class)) {
            d0(mf3_a, i3, uy2Var2, cls3, clsC, iJ);
            mf3_a2 = mf3_a;
            i5 = iJ;
            uy2Var = uy2Var2;
        } else {
            mf3_a2 = mf3_a;
            i5 = iJ;
            uy2Var2.y(25, 0);
            uy2Var2.h(180, mf3_a2.d, y(i3), b0.L);
            uy2Var2.y(25, 1);
            uy2Var2.y(25, i5);
            uy2Var2.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
            uy2Var2.v(182, b0.K, "getObjectWriter", C, false);
            uy2Var2.y(25, 1);
            uy2Var2.y(25, i5);
            uy2Var2.s(str2);
            mf3$a.a(mf3_a2, i3, gm1Var.b);
            uy2Var2.q(gm1Var.d);
            uy2Var2.v(185, b0.I, "writeJSONB", m, true);
            uy2Var = uy2Var2;
        }
        if (!zN) {
            int iJ3 = mf3_a2.j(obj);
            mi2 mi2Var5 = new mi2();
            uy2Var.y(21, iJ3);
            uy2Var.n(153, mi2Var5);
            uy2Var.y(25, 1);
            uy2Var.y(25, i5);
            uy2 uy2Var3 = uy2Var;
            uy2Var3.v(182, b0.J, "popPath", "(Ljava/lang/Object;)V", false);
            uy2Var = uy2Var3;
            uy2Var.o(mi2Var5);
        }
        uy2Var.o(mi2Var2);
    }

    public final void X(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        long j2;
        mi2 mi2Var;
        mi2 mi2Var2;
        uy2 uy2Var;
        int i4;
        long j3;
        boolean z2 = mf3_a.g;
        long j4 = gm1Var.d | mf3_a.c;
        uy2 uy2Var2 = mf3_a.e;
        Class cls = gm1Var.c;
        String str = gm1Var.f;
        int iJ = mf3_a.j(cls);
        mi2 mi2Var3 = new mi2();
        mi2 mi2Var4 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var2.l(89);
        uy2Var2.y(58, iJ);
        uy2Var2.n(198, mi2Var3);
        I(mf3_a, i3);
        if ("trim".equals(str)) {
            uy2Var2.y(25, iJ);
            mi2Var = mi2Var3;
            mi2Var2 = mi2Var4;
            j2 = j4;
            uy2Var2.v(182, "java/lang/String", "trim", "()Ljava/lang/String;", false);
            uy2Var2.y(58, iJ);
        } else {
            j2 = j4;
            mi2Var = mi2Var3;
            mi2Var2 = mi2Var4;
        }
        h0(mf3_a, z2 && "symbol".equals(str), false, iJ);
        uy2Var2.n(167, mi2Var2);
        uy2Var2.o(mi2Var);
        mi2 mi2Var5 = new mi2();
        mi2 mi2Var6 = new mi2();
        ig2$b ig2_b = ig2$b.NullAsDefaultValue;
        long j5 = ig2_b.mask;
        ig2$b ig2_b2 = ig2$b.WriteNullNumberAsZero;
        long j6 = ig2_b2.mask | j5;
        ig2$b ig2_b3 = ig2$b.WriteNullBooleanAsFalse;
        long j7 = j6 | ig2_b3.mask;
        ig2$b ig2_b4 = ig2$b.WriteNullListAsEmpty;
        long j8 = j7 | ig2_b4.mask;
        ig2$b ig2_b5 = ig2$b.WriteNullStringAsEmpty;
        long j9 = ig2_b5.mask;
        long j10 = j8 | j9;
        long j11 = ig2$b.WriteNulls.mask;
        if ((j2 & (j11 | j10)) == 0) {
            mf3_a.e(j11 | j5 | j9, mi2Var6, mi2Var2);
        }
        uy2Var2.o(mi2Var6);
        mf3_a.c(ig2$b.NotWriteDefaultValue.mask, mi2Var2);
        I(mf3_a, i3);
        if ((j2 & j10) == 0) {
            long j12 = ig2_b.mask;
            if (cls == String.class) {
                j3 = ig2_b5.mask;
            } else if (cls == Boolean.class) {
                j3 = ig2_b3.mask;
            } else if (Number.class.isAssignableFrom(cls)) {
                j3 = ig2_b2.mask;
            } else {
                if (Collection.class.isAssignableFrom(cls)) {
                    j3 = ig2_b4.mask;
                }
                i4 = 1;
                uy2Var2.y(25, 1);
                uy2Var2.q(j12);
                uy2Var = uy2Var2;
                uy2Var.v(182, b0.J, "isEnabled", "(J)Z", false);
                uy2Var.n(153, mi2Var5);
            }
            j12 |= j3;
            i4 = 1;
            uy2Var2.y(25, 1);
            uy2Var2.q(j12);
            uy2Var = uy2Var2;
            uy2Var.v(182, b0.J, "isEnabled", "(J)Z", false);
            uy2Var.n(153, mi2Var5);
        } else {
            uy2Var = uy2Var2;
            i4 = 1;
        }
        uy2Var.y(25, i4);
        uy2Var.s("");
        String str2 = b0.J;
        uy2Var.v(182, str2, "writeString", "(Ljava/lang/String;)V", false);
        uy2Var.n(167, mi2Var2);
        uy2Var.o(mi2Var5);
        uy2Var.y(25, i4);
        uy2Var.v(182, str2, "writeStringNull", "()V", false);
        uy2Var.o(mi2Var2);
    }

    public final void Y(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        boolean z2 = mf3_a.g;
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        String str = mf3_a.d;
        int iJ = mf3_a.j(cls);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        mf3_a.e(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask, mi2Var3, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str2 = b0.J;
        uy2Var.v(182, str2, "writeNumberNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        if (z2) {
            I(mf3_a, i3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Float", "floatValue", "()F", false);
            uy2Var.v(182, str2, "writeFloat", "(D)V", false);
        } else {
            uy2Var.y(25, 0);
            uy2Var.h(180, str, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Float", "floatValue", "()F", false);
            uy2Var.v(182, b0.K, "writeFloat", p, false);
        }
        uy2Var.o(mi2Var);
    }

    public final void Z(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        boolean z2 = mf3_a.g;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(gm1Var.c);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        mf3_a.e(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask, mi2Var3, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str = b0.J;
        uy2Var.v(182, str, "writeNumberNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, "java/lang/Integer", "intValue", "()I", false);
        uy2Var.v(182, str, "writeInt32", "(I)V", false);
        uy2Var.o(mi2Var);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0087  */
    public final void a0(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        boolean z2 = mf3_a.g;
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        String str = mf3_a.d;
        int iJ = mf3_a.j(cls);
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        mi2 mi2Var3 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        mf3_a.e(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask, mi2Var3, mi2Var);
        uy2Var.o(mi2Var3);
        I(mf3_a, i3);
        uy2Var.y(25, 1);
        String str2 = b0.J;
        uy2Var.v(182, str2, "writeNumberNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        if (z2) {
            I(mf3_a, i3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, "java/lang/Long", "longValue", "()J", false);
            uy2Var.v(182, str2, "writeInt64", "(J)V", false);
        } else {
            if ((gm1Var.d & (ig2$b.WriteLongAsString.mask | ig2$b.WriteNonStringValueAsString.mask | ig2$b.BrowserCompatible.mask)) == 0) {
                I(mf3_a, i3);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, "java/lang/Long", "longValue", "()J", false);
                uy2Var.v(182, str2, "writeInt64", "(J)V", false);
            } else {
                uy2Var.y(25, 0);
                uy2Var.h(180, str, y(i3), b0.L);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, "java/lang/Long", "longValue", "()J", false);
                uy2Var.v(182, b0.K, "writeInt64", n, false);
            }
        }
        uy2Var.o(mi2Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    public final void b0(mf3$a mf3_a, int i2, int i3, gm1 gm1Var) {
        Class clsN;
        boolean z2;
        Type type = gm1Var.b;
        Class cls = gm1Var.c;
        int iJ = mf3_a.j(cls);
        uy2 uy2Var = mf3_a.e;
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                clsN = c55.n(type2);
                z2 = type2 == String.class || type2 == Integer.class || type2 == Long.class;
            } else {
                clsN = null;
                z2 = false;
            }
        } else {
            clsN = null;
            z2 = false;
        }
        Class cls2 = clsN;
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(25, 1);
        String str = b0.J;
        mi2 mi2Var3 = mi2Var;
        uy2Var.v(182, str, "writeNull", "()V", false);
        uy2Var.n(167, mi2Var3);
        uy2Var.o(mi2Var2);
        if (z2) {
            A(mf3_a, gm1Var, i2);
            uy2Var.y(58, iJ);
            d0(mf3_a, i3, uy2Var, cls, cls2, iJ);
        } else {
            int iJ2 = mf3_a.j("LIST_SIZE");
            int iJ3 = mf3_a.j("J");
            int iJ4 = mf3_a.j(Class.class);
            int iJ5 = mf3_a.j("PREVIOUS_CLASS");
            int iJ6 = mf3_a.j("ITEM_OBJECT_WRITER");
            uy2Var.l(1);
            uy2Var.l(89);
            uy2Var.y(58, iJ5);
            uy2Var.y(58, iJ6);
            uy2Var.y(25, iJ);
            uy2Var.v(185, "java/util/List", "size", "()I", true);
            uy2Var.y(54, iJ2);
            uy2Var.y(25, 1);
            uy2Var.v(182, str, "startArray", "()V", false);
            mi2 mi2Var4 = new mi2();
            mi2 mi2Var5 = new mi2();
            mi2 mi2Var6 = new mi2();
            mi2 mi2Var7 = new mi2();
            uy2Var.l(3);
            uy2Var.y(54, iJ3);
            uy2Var.o(mi2Var4);
            uy2Var.y(21, iJ3);
            uy2Var.y(21, iJ2);
            uy2Var.n(162, mi2Var5);
            uy2Var.y(21, iJ3);
            uy2Var.n(153, mi2Var7);
            uy2Var.y(25, 1);
            uy2Var.v(182, str, "writeComma", "()V", false);
            uy2Var.o(mi2Var7);
            int iJ7 = mf3_a.j(cls2);
            mi2 mi2Var8 = new mi2();
            mi2 mi2Var9 = new mi2();
            uy2Var.y(25, iJ);
            uy2Var.y(21, iJ3);
            uy2Var.v(185, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
            uy2Var.l(89);
            uy2Var.y(58, iJ7);
            uy2Var.n(199, mi2Var8);
            uy2Var.y(25, 1);
            uy2Var.v(182, str, "writeNull", "()V", false);
            uy2Var.n(167, mi2Var6);
            uy2Var.o(mi2Var8);
            uy2Var.y(25, iJ7);
            uy2Var.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
            uy2Var.l(89);
            uy2Var.y(58, iJ4);
            uy2Var.y(25, iJ5);
            uy2Var.n(165, mi2Var9);
            uy2Var.y(25, 0);
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ4);
            uy2Var.v(182, b0.K, "getItemWriter", D, false);
            uy2Var.y(58, iJ6);
            uy2Var.y(25, iJ4);
            uy2Var.y(58, iJ5);
            uy2Var.o(mi2Var9);
            uy2Var.y(25, iJ6);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ7);
            uy2Var.y(21, iJ3);
            uy2Var.v(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
            mf3$a.a(mf3_a, i3, type);
            uy2Var.q(gm1Var.d);
            uy2Var.v(185, b0.I, "write", m, true);
            uy2Var.o(mi2Var6);
            uy2Var.k(iJ3, 1);
            uy2Var.n(167, mi2Var4);
            uy2Var.o(mi2Var5);
            uy2Var.y(25, 1);
            uy2Var.v(182, str, "endArray", "()V", false);
            mi2Var3 = mi2Var3;
        }
        uy2Var.o(mi2Var3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    public final void c0(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        Class clsJ;
        boolean z2;
        Type type = gm1Var.b;
        Class cls = gm1Var.c;
        String str = mf3_a.d;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(cls);
        int iJ2 = mf3_a.j("REF_PATH");
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                clsJ = c55.j(type2);
                if (type2 == String.class || type2 == Integer.class || type2 == Long.class) {
                    z2 = true;
                }
            } else {
                clsJ = null;
            }
            z2 = false;
        } else {
            clsJ = null;
            z2 = false;
        }
        Class cls2 = clsJ;
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(25, 1);
        String str2 = b0.J;
        uy2Var.v(182, str2, "writeNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        mi2 mi2Var3 = new mi2();
        mi2 mi2Var4 = new mi2();
        mf3_a.d(ig2$b.ReferenceDetection.mask, mi2Var3);
        uy2Var.y(25, i2);
        uy2Var.y(25, iJ);
        uy2Var.n(166, mi2Var4);
        uy2Var.y(25, 1);
        uy2Var.s("..");
        boolean z3 = z2;
        uy2Var.v(182, str2, "writeReference", "(Ljava/lang/String;)V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var4);
        uy2Var.y(25, 1);
        uy2Var.y(25, 0);
        String strY = y(i3);
        String str3 = b0.L;
        uy2Var.h(180, str, strY, str3);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str2, "setPath", G, false);
        uy2Var.l(89);
        uy2Var.y(58, iJ2);
        uy2Var.n(198, mi2Var3);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ2);
        uy2Var.v(182, str2, "writeReference", "(Ljava/lang/String;)V", false);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.v(182, str2, "popPath", "(Ljava/lang/Object;)V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var3);
        if (z3) {
            d0(mf3_a, i3, uy2Var, cls, cls2, iJ);
        } else {
            int iJ3 = mf3_a.j("ITEM_CLASS");
            int iJ4 = mf3_a.j("ITEM_OBJECT_WRITER");
            uy2Var.l(1);
            uy2Var.l(89);
            uy2Var.y(58, iJ3);
            uy2Var.y(58, iJ4);
            uy2Var.y(25, 0);
            uy2Var.h(180, str, y(i3), str3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var = uy2Var;
            uy2Var.v(182, b0.K, "writeListValueJSONB", A, false);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str2, "popPath", "(Ljava/lang/Object;)V", false);
        }
        uy2Var.o(mi2Var);
    }

    public final void e0(mf3$a mf3_a, int i2, int i3, gm1 gm1Var, String str) {
        int i4;
        String str2;
        Class cls = gm1Var.c;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(cls);
        int iJ2 = mf3_a.j("REF_PATH");
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(25, 1);
        String str3 = b0.J;
        uy2Var.v(182, str3, "writeNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        if (cls == Double.class || cls == Float.class || cls == BigDecimal.class) {
            uy2Var.y(25, 1);
            if (gm1Var.g != null) {
                uy2Var.y(25, iJ);
                if (cls == Double.class) {
                    uy2Var.v(182, "java/lang/Double", "doubleValue", "()D", false);
                    uy2Var.y(25, 0);
                    uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                    uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
                    uy2Var.v(182, str3, "writeDouble", "(DLjava/text/DecimalFormat;)V", false);
                } else if (cls == Float.class) {
                    uy2Var.v(182, "java/lang/Float", "floatValue", "()F", false);
                    uy2Var.y(25, 0);
                    uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                    uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
                    uy2Var.v(182, str3, "writeFloat", "(FLjava/text/DecimalFormat;)V", false);
                } else {
                    uy2Var.q(gm1Var.d);
                    uy2Var.y(25, 0);
                    uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                    uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
                    uy2Var.v(182, str3, "writeDecimal", "(Ljava/math/BigDecimal;JLjava/text/DecimalFormat;)V", false);
                }
            } else {
                uy2Var.y(25, iJ);
                if (cls == Double.class) {
                    uy2Var.v(182, "java/lang/Double", "doubleValue", "()D", false);
                    uy2Var.v(182, str3, "writeDouble", "(D)V", false);
                } else if (cls == Float.class) {
                    uy2Var.v(182, "java/lang/Float", "floatValue", "()F", false);
                    uy2Var.v(182, str3, "writeFloat", "(F)V", false);
                } else {
                    uy2Var.q(gm1Var.d);
                    uy2Var.l(1);
                    uy2Var.v(182, str3, "writeDecimal", "(Ljava/math/BigDecimal;JLjava/text/DecimalFormat;)V", false);
                }
            }
        } else {
            boolean zN = yh3.n(cls);
            if (zN) {
                i4 = 180;
            } else {
                mi2 mi2Var3 = new mi2();
                mi2 mi2Var4 = new mi2();
                uy2Var.y(25, 1);
                uy2Var.v(182, str3, "isRefDetect", "()Z", false);
                uy2Var.n(153, mi2Var3);
                uy2Var.y(25, i2);
                uy2Var.y(25, iJ);
                uy2Var.n(166, mi2Var4);
                uy2Var.y(25, 1);
                uy2Var.s("..");
                uy2Var.v(182, str3, "writeReference", "(Ljava/lang/String;)V", false);
                uy2Var.n(167, mi2Var);
                uy2Var.o(mi2Var4);
                uy2Var.y(25, 1);
                uy2Var.y(25, 0);
                i4 = 180;
                uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                uy2Var.y(25, iJ);
                uy2Var.v(182, str3, "setPath", G, false);
                uy2Var.l(89);
                uy2Var.y(58, iJ2);
                uy2Var.n(198, mi2Var3);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ2);
                uy2Var.v(182, str3, "writeReference", "(Ljava/lang/String;)V", false);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, str3, "popPath", "(Ljava/lang/Object;)V", false);
                uy2Var.n(167, mi2Var);
                uy2Var.o(mi2Var3);
            }
            if (cls == String[].class) {
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, str3, "writeString", "([Ljava/lang/String;)V", false);
                str2 = str3;
            } else {
                str2 = str3;
                uy2Var.y(25, 0);
                uy2Var.h(i4, mf3_a.d, y(i3), b0.L);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
                uy2Var.v(182, b0.K, "getObjectWriter", C, false);
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.s(gm1Var.a);
                mf3$a.a(mf3_a, i3, gm1Var.b);
                uy2Var.q(gm1Var.d);
                uy2Var.v(185, b0.I, "write", m, true);
            }
            if (!zN) {
                uy2Var.y(25, 1);
                uy2Var.y(25, iJ);
                uy2Var.v(182, str2, "popPath", "(Ljava/lang/Object;)V", false);
            }
        }
        uy2Var.o(mi2Var);
    }

    public final void f0(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        uy2 uy2Var = mf3_a.e;
        if (gm1Var.c == String[].class) {
            uy2Var.y(25, 1);
            A(mf3_a, gm1Var, i2);
            uy2Var.v(182, b0.J, "writeString", "([Ljava/lang/String;)V", false);
        } else {
            uy2Var.y(25, 0);
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.y(25, 1);
            uy2Var.y(25, i2);
            uy2Var.v(182, b0.K, "writeValue", j, false);
        }
    }

    public final void g0(gm1 gm1Var, int i2, mf3$a mf3_a, int i3, boolean z2) {
        int i4;
        String str;
        int i5;
        Class cls = gm1Var.c;
        String str2 = gm1Var.a;
        String str3 = mf3_a.d;
        uy2 uy2Var = mf3_a.e;
        int iJ = mf3_a.j(cls);
        int iJ2 = mf3_a.j("REF_PATH");
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        A(mf3_a, gm1Var, i2);
        uy2Var.l(89);
        uy2Var.y(58, iJ);
        uy2Var.n(199, mi2Var2);
        uy2Var.y(25, 1);
        String str4 = b0.J;
        uy2Var.v(182, str4, "writeNull", "()V", false);
        uy2Var.n(167, mi2Var);
        uy2Var.o(mi2Var2);
        boolean zN = yh3.n(cls);
        if (zN) {
            i4 = 25;
            str = str4;
            i5 = 0;
        } else {
            mi2 mi2Var3 = new mi2();
            mi2 mi2Var4 = new mi2();
            str = str4;
            mf3_a.d(ig2$b.ReferenceDetection.mask, mi2Var3);
            uy2Var.y(25, i2);
            uy2Var.y(25, iJ);
            uy2Var.n(166, mi2Var4);
            uy2Var.y(25, 1);
            uy2Var.s("..");
            uy2Var.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var.n(167, mi2Var);
            uy2Var.o(mi2Var4);
            i4 = 25;
            uy2Var.y(25, 1);
            uy2Var.y(25, 0);
            uy2Var.h(180, str3, y(i3), b0.L);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str, "setPath", G, false);
            uy2Var.l(89);
            uy2Var.y(58, iJ2);
            uy2Var.n(198, mi2Var3);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ2);
            uy2Var.v(182, str, "writeReference", "(Ljava/lang/String;)V", false);
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str, "popPath", "(Ljava/lang/Object;)V", false);
            uy2Var.n(167, mi2Var);
            uy2Var.o(mi2Var3);
            i5 = 0;
        }
        uy2Var.y(i4, i5);
        uy2Var.h(180, str3, y(i3), b0.L);
        uy2Var.y(i4, 1);
        uy2Var.y(i4, iJ);
        uy2Var.v(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
        uy2Var.v(182, b0.K, "getObjectWriter", C, false);
        uy2Var.y(25, 1);
        uy2Var.y(25, iJ);
        uy2Var.s(str2);
        mf3$a.a(mf3_a, i3, gm1Var.b);
        uy2Var.q(gm1Var.d);
        uy2Var.v(185, b0.I, z2 ? "writeJSONB" : "writeArrayMappingJSONB", m, true);
        if (!zN) {
            uy2Var.y(25, 1);
            uy2Var.y(25, iJ);
            uy2Var.v(182, str, "popPath", "(Ljava/lang/Object;)V", false);
        }
        uy2Var.o(mi2Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.if3
    public gm1 h(yh3 yh3Var, String str, int i2, long j2, String str2, String str3, Field field, be3 be3Var) {
        be3 be3Var2;
        String str4;
        Type type;
        Class cls;
        Type type2;
        ro1 ro1Var;
        Class<?> declaringClass = field.getDeclaringClass();
        if (Throwable.class.isAssignableFrom(declaringClass) || declaringClass.getName().startsWith("java.lang")) {
            return super.h(yh3Var, str, i2, j2, str2, str3, field, be3Var);
        }
        Class<?> type3 = field.getType();
        Type genericType = field.getGenericType();
        Class<?> cls2 = Boolean.TYPE;
        Class<?> cls3 = Double.TYPE;
        Class<?> cls4 = Float.TYPE;
        Class<?> cls5 = Short.TYPE;
        Class<?> cls6 = Byte.TYPE;
        if (be3Var != null) {
            if (type3 == cls6) {
                type2 = Byte.class;
            } else {
                if (type3 != cls5) {
                    if (type3 != cls4) {
                        if (type3 == cls3) {
                            type = Double.class;
                        } else if (type3 == cls2) {
                            type2 = Boolean.class;
                        } else {
                            type = genericType;
                            cls = type3;
                        }
                        ro1Var = new ro1(str, i2, j2, str2, str3, type, cls, field, null);
                        ro1Var.y = cls;
                        if (be3Var != te3$a.b) {
                            ro1Var.w = be3Var;
                        }
                        return ro1Var;
                    }
                    type = Float.class;
                    cls = type;
                    ro1Var = new ro1(str, i2, j2, str2, str3, type, cls, field, null);
                    ro1Var.y = cls;
                    if (be3Var != te3$a.b) {
                        ro1Var.w = be3Var;
                    }
                    return ro1Var;
                }
                type2 = Short.class;
            }
            type = type2;
            cls = type;
            ro1Var = new ro1(str, i2, j2, str2, str3, type, cls, field, null);
            ro1Var.y = cls;
            if (be3Var != te3$a.b) {
                ro1Var.w = be3Var;
            }
            return ro1Var;
        }
        if (type3 == cls2) {
            return new pm1(str, i2, j2, str2, str3, field, type3);
        }
        if (type3 == cls6) {
            return new go1(str, i2, j2, str2, str3, field);
        }
        if (type3 == cls5) {
            return new rn1(str, i2, j2, str2, str3, field);
        }
        if (type3 == Integer.TYPE) {
            return new wn1(str, i2, j2, str2, str3, field);
        }
        if (type3 == Long.TYPE) {
            return (str2 == null || str2.isEmpty()) ? new bo1(str, i2, j2, str2, str3, field) : new oo1(str, i2, j2, str2, str3, field);
        }
        if (type3 == cls4) {
            return new mn1(str, i2, j2, str2, str3, field);
        }
        if (type3 == Float.class) {
            return new jn1(str, i2, j2, str2, str3, field);
        }
        if (type3 == cls3) {
            return new en1(str, i2, str2, str3, field);
        }
        if (type3 == Double.class) {
            return new bn1(str, i2, j2, str2, str3, field);
        }
        if (type3 == Character.TYPE) {
            return new vm1(str, i2, j2, str2, str3, field);
        }
        if (type3 == BigInteger.class) {
            return new lm1(str, i2, j2, str2, str3, field);
        }
        if (type3 == BigDecimal.class) {
            return new im1(str, i2, j2, str2, str3, field);
        }
        if (type3 == Date.class) {
            if (str2 != null) {
                String strTrim = str2.trim();
                str4 = strTrim.isEmpty() ? null : strTrim;
            } else {
                str4 = str2;
            }
            return new ym1(str, i2, j2, str4, str3, field);
        }
        if (type3 == String.class) {
            return new zo1(str, i2, j2, str2, str3, field);
        }
        if (type3.isEnum()) {
            ip ipVar = new ip();
            yh3Var.c(ipVar, type3);
            boolean z2 = ipVar.o;
            if (!z2 && (be3Var2 = (be3) yh3Var.a.get(type3)) != null && !(be3Var2 instanceof kg3)) {
                z2 = true;
            }
            if (xp.M(type3, yh3Var) == null && !z2 && xp.L(type3) == null) {
                return new gn1(str, i2, j2, str2, str3, genericType, type3, field, null);
            }
        }
        if (type3 == List.class || type3 == ArrayList.class) {
            return new jo1(str, genericType instanceof ParameterizedType ? ((ParameterizedType) genericType).getActualTypeArguments()[0] : null, i2, j2, str2, str3, genericType, type3, field);
        }
        if (type3.isArray()) {
            Class<?> componentType = type3.getComponentType();
            if (declaringClass == Throwable.class && "stackTrace".equals(str)) {
                try {
                    try {
                        return new to1(str, componentType, i2, j2, str2, str3, genericType, type3, Throwable.class.getMethod("getStackTrace", null));
                    } catch (NoSuchMethodException unused) {
                        type3 = type3;
                    }
                } catch (NoSuchMethodException unused2) {
                }
            }
        }
        if (type3 == BigDecimal[].class) {
            return new so1(str, BigDecimal.class, i2, j2, str2, str3, BigDecimal[].class, BigDecimal[].class, field);
        }
        if (type3 == Float[].class) {
            return new so1(str, Float.class, i2, j2, str2, str3, Float[].class, Float[].class, field);
        }
        if (type3 == Double[].class) {
            return new so1(str, Float.class, i2, j2, str2, str3, Double[].class, Double[].class, field);
        }
        if (c55.q(type3)) {
            return null;
        }
        return new ro1(str, i2, j2, str2, str3, field.getGenericType(), type3, field, null);
    }

    public final void i0(mf3$a mf3_a, gm1 gm1Var, int i2, int i3) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        uy2 uy2Var = mf3_a.e;
        Class cls = gm1Var.c;
        if (cls == String.class) {
            A(mf3_a, gm1Var, i2);
            uy2Var.x(192, "java/lang/String");
            int iJ = mf3_a.j("FIELD_VALUE_".concat(gm1Var.c.getName()));
            uy2Var.y(58, iJ);
            h0(mf3_a, false, true, iJ);
            return;
        }
        uy2Var.y(25, 1);
        A(mf3_a, gm1Var, i2);
        DecimalFormat decimalFormat = gm1Var.g;
        Class cls2 = Float.TYPE;
        Class cls3 = Double.TYPE;
        if (decimalFormat != null) {
            if (cls == cls3) {
                uy2Var.y(25, 0);
                uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
                uy2Var.v(182, b0.J, "writeDouble", "(DLjava/text/DecimalFormat;)V", false);
                return;
            }
            if (cls == cls2) {
                uy2Var.y(25, 0);
                uy2Var.h(180, mf3_a.d, y(i3), b0.L);
                uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
                uy2Var.v(182, b0.J, "writeFloat", "(FLjava/text/DecimalFormat;)V", false);
                return;
            }
            if (cls != BigDecimal.class) {
                p71.a();
                return;
            }
            uy2Var.q(gm1Var.d);
            uy2Var.y(25, 0);
            uy2Var.h(180, mf3_a.d, y(i3), b0.L);
            uy2Var.h(180, b0.K, "decimalFormat", "Ljava/text/DecimalFormat;");
            uy2Var.v(182, b0.J, "writeDecimal", "(Ljava/math/BigDecimal;JLjava/text/DecimalFormat;)V", false);
            return;
        }
        String str9 = "writeBool";
        if (cls == Boolean.TYPE) {
            str = "(Z)V";
        } else if (cls == Character.TYPE) {
            str9 = "writeChar";
            str = "(C)V";
        } else {
            if (cls != Byte.TYPE) {
                if (cls != Short.TYPE) {
                    if (cls == Integer.TYPE) {
                        str5 = "(I)V";
                    } else {
                        if (cls != Integer.class) {
                            if (cls == Long.TYPE) {
                                str4 = "(J)V";
                            } else {
                                if (cls != Long.class) {
                                    if (cls != cls2) {
                                        if (cls == cls3) {
                                            str2 = "(D)V";
                                        } else if (cls == boolean[].class) {
                                            str = "([Z)V";
                                        } else if (cls == char[].class) {
                                            str9 = "writeString";
                                            str = "([C)V";
                                        } else if (cls == byte[].class) {
                                            str9 = "writeBinary";
                                            str = "([B)V";
                                        } else if (cls == short[].class) {
                                            str6 = "([S)V";
                                        } else if (cls == int[].class) {
                                            str5 = "([I)V";
                                        } else if (cls == long[].class && mf3_a.a.h(Long.class) == tg3.c) {
                                            str4 = "([J)V";
                                        } else if (cls == float[].class) {
                                            str3 = "([F)V";
                                        } else if (cls == double[].class) {
                                            str2 = "([D)V";
                                        } else if (cls == BigDecimal.class) {
                                            uy2Var.q(gm1Var.d);
                                            uy2Var.l(1);
                                            str9 = "writeDecimal";
                                            str = "(Ljava/math/BigDecimal;JLjava/text/DecimalFormat;)V";
                                        } else if (!Enum.class.isAssignableFrom(cls)) {
                                            p71.a();
                                            return;
                                        } else {
                                            str9 = "writeEnum";
                                            str = "(Ljava/lang/Enum;)V";
                                        }
                                        str7 = str2;
                                        str8 = "writeDouble";
                                        uy2Var.v(182, b0.J, str8, str7, false);
                                    }
                                    str3 = "(F)V";
                                    str7 = str3;
                                    str8 = "writeFloat";
                                    uy2Var.v(182, b0.J, str8, str7, false);
                                }
                                str4 = "(Ljava/lang/Long;)V";
                            }
                            str7 = str4;
                            str8 = "writeInt64";
                            uy2Var.v(182, b0.J, str8, str7, false);
                        }
                        str5 = "(Ljava/lang/Integer;)V";
                    }
                    str8 = "writeInt32";
                    str7 = str5;
                    uy2Var.v(182, b0.J, str8, str7, false);
                }
                str6 = "(S)V";
                str7 = str6;
                str8 = "writeInt16";
                uy2Var.v(182, b0.J, str8, str7, false);
            }
            str9 = "writeInt8";
            str = "(B)V";
        }
        str7 = str;
        str8 = str9;
        uy2Var.v(182, b0.J, str8, str7, false);
    }

    public final void j0(mf3$a mf3_a, gm1 gm1Var, int i2, int i3, boolean z2) {
        long j2 = gm1Var.d | mf3_a.c;
        Class cls = gm1Var.c;
        boolean z3 = false;
        if ((j2 & ig2$b.BeanToArray.mask) != 0 || z2) {
            z3 = true;
        }
        Class cls2 = Long.TYPE;
        if ((cls == cls2 || cls == Long.class || cls == long[].class) && (mf3_a.a.g & 4) != 0) {
            z3 = mf3_a.a.h(Long.class) == tg3.c ? z3 : true;
        }
        if (cls == Boolean.TYPE || cls == boolean[].class || cls == Character.TYPE || cls == char[].class || cls == Byte.TYPE || cls == byte[].class || cls == Short.TYPE || cls == short[].class || cls == Integer.TYPE || cls == int[].class || cls == cls2 || ((cls == long[].class && !z3) || cls == Float.TYPE || cls == float[].class || cls == Double.TYPE || cls == double[].class || cls == String.class || cls == Integer.class || cls == Long.class || cls == BigDecimal.class || cls.isEnum())) {
            i0(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (cls == Date.class) {
            G(mf3_a, gm1Var, i2, i3);
            return;
        }
        if (gm1Var instanceof io1) {
            c0(mf3_a, gm1Var, i2, i3);
        } else if (cls.isArray()) {
            f0(mf3_a, gm1Var, i2, i3);
        } else {
            g0(gm1Var, i2, mf3_a, i3, z3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0271  */
    /* JADX WARN: Code duplicated, block: B:103:0x027a  */
    /* JADX WARN: Code duplicated, block: B:105:0x027f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0282  */
    /* JADX WARN: Code duplicated, block: B:107:0x0285  */
    /* JADX WARN: Code duplicated, block: B:108:0x0288  */
    /* JADX WARN: Code duplicated, block: B:109:0x028b  */
    /* JADX WARN: Code duplicated, block: B:110:0x028e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0291  */
    /* JADX WARN: Code duplicated, block: B:112:0x0294  */
    /* JADX WARN: Code duplicated, block: B:113:0x0297  */
    /* JADX WARN: Code duplicated, block: B:114:0x029a  */
    /* JADX WARN: Code duplicated, block: B:115:0x029d  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:125:0x0346 A[Catch: all -> 0x034a, TRY_LEAVE, TryCatch #2 {all -> 0x034a, blocks: (B:123:0x0320, B:125:0x0346), top: B:138:0x0320 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x034c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[LOOP:2: B:67:0x019c->B:150:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:68:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x0260  */
    /* JADX WARN: Code duplicated, block: B:97:0x0264  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01fa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.if3
    public be3 n(Class cls, long j2, yh3 yh3Var) {
        long j3;
        int i2;
        Class cls2;
        ArrayList arrayList;
        int i3;
        int size;
        int i4;
        Object obj;
        int size2;
        int i5;
        long j4;
        String str;
        Package r2;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList2;
        ya0 ya0Var;
        long j5;
        ip ipVar;
        ce3 ce3Var;
        int length;
        char[] cArr;
        int i6;
        String simpleName;
        gm1 gm1Var;
        long j6;
        Object obj2;
        mf3 mf3Var = this;
        Class cls3 = cls;
        yh3 yh3Var2 = yh3Var;
        int modifiers = cls3.getModifiers();
        boolean zD = mf3Var.e.d(cls3);
        boolean zIsPublic = Modifier.isPublic(modifiers);
        ip ipVar2 = new ip();
        yh3Var2.c(ipVar2, cls3);
        Class cls4 = ipVar2.v;
        if (cls4 != null && be3.class.isAssignableFrom(cls4)) {
            try {
                Constructor declaredConstructor = ipVar2.v.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return (be3) declaredConstructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                od2.a("create serializer error", e);
                return null;
            }
        }
        long j7 = ipVar2.n;
        if (ipVar2.f != null) {
            j7 &= ~ig2$b.WriteClassName.mask;
        }
        long j8 = j2 | j7;
        long j9 = 0;
        boolean z2 = ((ig2$b.FieldBased.mask & j8) == 0 || cls3.isInterface()) ? false : true;
        if (Throwable.class.isAssignableFrom(cls3) || xp.f0(cls3)) {
            return super.n(cls, j2, yh3Var);
        }
        boolean zI0 = xp.i0(cls3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!z2 || zI0) {
            Object obj3 = Throwable.class;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = yh3Var2.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    j3 = 0;
                    pi1 pi1Var = new pi1();
                    if (!zI0) {
                        jf3 jf3Var = new jf3(this, pi1Var, cls3, j8, yh3Var2, ipVar2, linkedHashMap);
                        yh3Var2 = yh3Var2;
                        xp.w(cls3, jf3Var);
                    }
                    Class clsA = yh3Var2.a(cls3);
                    i2 = 0;
                    kf3 kf3Var = new kf3(this, pi1Var, j8, ipVar2, yh3Var2, cls3, zI0, linkedHashMap);
                    mf3Var = this;
                    cls3 = cls3;
                    linkedHashMap = linkedHashMap;
                    ipVar2 = ipVar2;
                    xp.a0(cls3, clsA, kf3Var);
                    cls2 = obj3;
                    break;
                }
                if (((wh3) it.next()).createFieldWriters(mf3Var, cls3, arrayList3)) {
                    int size3 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj4 = arrayList3.get(i7);
                        i7++;
                        long j10 = j9;
                        gm1 gm1Var2 = (gm1) obj4;
                        if (gm1Var2.j == null) {
                            return super.n(cls3, j8, yh3Var2);
                        }
                        linkedHashMap.putIfAbsent(gm1Var2.a, gm1Var2);
                        j9 = j10;
                    }
                    j3 = j9;
                    obj2 = obj3;
                }
            }
            arrayList = new ArrayList(linkedHashMap.values());
            mf3Var.t(ipVar2, arrayList);
            if (ipVar2.B) {
                try {
                    Collections.sort(arrayList);
                } catch (Exception e2) {
                    StringBuilder sb = new StringBuilder("fieldWriters sort error, objectClass ");
                    sb.append(cls3.getName());
                    sb.append(", fields ");
                    vd2 vd2Var = new vd2();
                    int size4 = arrayList.size();
                    int i8 = i2;
                    while (i8 < size4) {
                        Object obj5 = arrayList.get(i8);
                        i8++;
                        gm1 gm1Var3 = (gm1) obj5;
                        vd2Var.add(ie2.of("name", (Object) gm1Var3.a, "type", (Object) gm1Var3.c, "ordinal", (Object) Integer.valueOf(gm1Var3.e), "field", (Object) gm1Var3.i, "method", (Object) gm1Var3.j));
                    }
                    sb.append(vd2Var);
                    throw new ae2(sb.toString(), e2);
                }
            }
            if (arrayList.size() < 100 || cls2.isAssignableFrom(cls3)) {
                i3 = i2;
            } else {
                i3 = 1;
            }
            if (!zIsPublic || zD) {
                size = arrayList.size();
                i4 = i2;
                while (i4 < size) {
                    obj = arrayList.get(i4);
                    i4++;
                    if (((gm1) obj).j != null) {
                        i3 = i2;
                        break;
                    }
                }
            }
            size2 = arrayList.size();
            i5 = i2;
            while (i5 < size2) {
                Object obj6 = arrayList.get(i5);
                i5++;
                gm1Var = (gm1) obj6;
                if (gm1Var.b() == null) {
                    j6 = gm1Var.d;
                    if ((281474976710656L & j6) == j3 || (j6 & 1125899906842624L) != j3) {
                    }
                }
                i3 = i2;
                break;
            }
            if (cls3.getSuperclass() == Object.class) {
                simpleName = cls3.getSimpleName();
                if (simpleName.indexOf(36) != -1 && simpleName.contains("$$")) {
                    i3 = i2;
                }
            }
            j4 = j2 | ipVar2.n;
            if (i3 == 0) {
                return super.n(cls, j2, yh3Var);
            }
            ya0 ya0Var2 = new ya0(null);
            str = "OWG_" + h.incrementAndGet() + "_" + arrayList.size() + "_" + cls3.getSimpleName();
            r2 = mf3.class.getPackage();
            if (r2 != null) {
                String name = r2.getName();
                length = name.length();
                int i9 = length + 1;
                cArr = new char[str.length() + i9];
                name.getChars(i2, name.length(), cArr, i2);
                cArr[length] = '.';
                str.getChars(i2, str.length(), cArr, i9);
                String str5 = new String(cArr);
                cArr[length] = '/';
                for (i6 = i2; i6 < length; i6++) {
                    if (cArr[i6] == '.') {
                        cArr[i6] = '/';
                    }
                }
                str3 = str5;
                str2 = new String(cArr);
            } else {
                str2 = str;
                str3 = str2;
            }
            switch (arrayList.size()) {
                case 1:
                    str4 = b0.c;
                    break;
                case 2:
                    str4 = b0.d;
                    break;
                case 3:
                    str4 = b0.e;
                    break;
                case 4:
                    str4 = b0.f;
                    break;
                case 5:
                    str4 = b0.g;
                    break;
                case 6:
                    str4 = b0.h;
                    break;
                case 7:
                    str4 = b0.i;
                    break;
                case 8:
                    str4 = b0.j;
                    break;
                case 9:
                    str4 = b0.k;
                    break;
                case 10:
                    str4 = b0.l;
                    break;
                case 11:
                    str4 = b0.m;
                    break;
                case 12:
                    str4 = b0.n;
                    break;
                default:
                    str4 = b0.b;
                    break;
            }
            String str6 = str4;
            ya0Var2.d(52, 49, str2, str6, i);
            mf3Var.z(arrayList, ya0Var2, str6);
            mf3Var.B(arrayList, ya0Var2, str2, str6);
            Class cls5 = cls3;
            arrayList2 = arrayList;
            mf3Var.F(yh3Var, cls5, arrayList2, ya0Var2, str2, j4);
            ya0Var = ya0Var2;
            j5 = j4;
            if ((ig2$b.BeanToArray.mask & j5) != j3) {
                D(yh3Var, "write", cls, j5, arrayList2, ya0Var, str2);
                arrayList2 = arrayList2;
            } else {
                C(yh3Var, cls, arrayList2, ya0Var, str2, j5);
                ya0Var = ya0Var;
                j5 = j5;
            }
            String str7 = str2;
            ipVar = ipVar2;
            long j11 = j5;
            ArrayList arrayList4 = arrayList2;
            ya0 ya0Var3 = ya0Var;
            E(yh3Var, cls, j11, arrayList4, ya0Var3, str7, j5);
            D(yh3Var, "writeArrayMapping", cls, j11, arrayList4, ya0Var3, str7);
            byte[] bArrC = ya0Var3.c();
            try {
                ce3Var = (ce3) this.e.a(str3, bArrC, i2, bArrC.length).getConstructor(Class.class, String.class, String.class, Long.TYPE, List.class).newInstance(cls, ipVar.a, ipVar.b, Long.valueOf(j11), arrayList4);
                if (ipVar.x != null) {
                    return ce3Var;
                }
                if3.e(ipVar, ce3Var);
                return ce3Var;
            } catch (Throwable th) {
                b55.a("create objectWriter error, objectType ", cls, th);
                return null;
            }
        }
        obj2 = Throwable.class;
        mf3Var = this;
        xp.w(cls3, new lf3(this, new pi1(), cls3, j8, yh3Var2, ipVar2, linkedHashMap));
        j3 = 0;
        i2 = 0;
        cls2 = obj2;
        arrayList = new ArrayList(linkedHashMap.values());
        mf3Var.t(ipVar2, arrayList);
        if (ipVar2.B) {
            Collections.sort(arrayList);
        }
        if (arrayList.size() < 100) {
            i3 = i2;
        } else {
            i3 = i2;
        }
        if (!zIsPublic) {
            size = arrayList.size();
            i4 = i2;
            while (i4 < size) {
                obj = arrayList.get(i4);
                i4++;
                if (((gm1) obj).j != null) {
                    i3 = i2;
                    break;
                }
            }
        } else {
            size = arrayList.size();
            i4 = i2;
            while (i4 < size) {
                obj = arrayList.get(i4);
                i4++;
                if (((gm1) obj).j != null) {
                    i3 = i2;
                    break;
                }
            }
        }
        size2 = arrayList.size();
        i5 = i2;
        while (i5 < size2) {
            Object obj7 = arrayList.get(i5);
            i5++;
            gm1Var = (gm1) obj7;
            if (gm1Var.b() == null) {
                j6 = gm1Var.d;
                if ((281474976710656L & j6) == j3) {
                }
            }
            i3 = i2;
            break;
        }
        if (cls3.getSuperclass() == Object.class) {
            simpleName = cls3.getSimpleName();
            if (simpleName.indexOf(36) != -1) {
                i3 = i2;
            }
        }
        j4 = j2 | ipVar2.n;
        if (i3 == 0) {
            return super.n(cls, j2, yh3Var);
        }
        ya0 ya0Var4 = new ya0(null);
        str = "OWG_" + h.incrementAndGet() + "_" + arrayList.size() + "_" + cls3.getSimpleName();
        r2 = mf3.class.getPackage();
        if (r2 != null) {
            String name2 = r2.getName();
            length = name2.length();
            int i10 = length + 1;
            cArr = new char[str.length() + i10];
            name2.getChars(i2, name2.length(), cArr, i2);
            cArr[length] = '.';
            str.getChars(i2, str.length(), cArr, i10);
            String str8 = new String(cArr);
            cArr[length] = '/';
            while (i6 < length) {
                if (cArr[i6] == '.') {
                    cArr[i6] = '/';
                }
            }
            str3 = str8;
            str2 = new String(cArr);
        } else {
            str2 = str;
            str3 = str2;
        }
        switch (arrayList.size()) {
            case 1:
                str4 = b0.c;
                break;
            case 2:
                str4 = b0.d;
                break;
            case 3:
                str4 = b0.e;
                break;
            case 4:
                str4 = b0.f;
                break;
            case 5:
                str4 = b0.g;
                break;
            case 6:
                str4 = b0.h;
                break;
            case 7:
                str4 = b0.i;
                break;
            case 8:
                str4 = b0.j;
                break;
            case 9:
                str4 = b0.k;
                break;
            case 10:
                str4 = b0.l;
                break;
            case 11:
                str4 = b0.m;
                break;
            case 12:
                str4 = b0.n;
                break;
            default:
                str4 = b0.b;
                break;
        }
        String str9 = str4;
        ya0Var4.d(52, 49, str2, str9, i);
        mf3Var.z(arrayList, ya0Var4, str9);
        mf3Var.B(arrayList, ya0Var4, str2, str9);
        Class cls6 = cls3;
        arrayList2 = arrayList;
        mf3Var.F(yh3Var, cls6, arrayList2, ya0Var4, str2, j4);
        ya0Var = ya0Var4;
        j5 = j4;
        if ((ig2$b.BeanToArray.mask & j5) != j3) {
            D(yh3Var, "write", cls, j5, arrayList2, ya0Var, str2);
            arrayList2 = arrayList2;
        } else {
            C(yh3Var, cls, arrayList2, ya0Var, str2, j5);
            ya0Var = ya0Var;
            j5 = j5;
        }
        String str10 = str2;
        ipVar = ipVar2;
        long j12 = j5;
        ArrayList arrayList5 = arrayList2;
        ya0 ya0Var5 = ya0Var;
        E(yh3Var, cls, j12, arrayList5, ya0Var5, str10, j5);
        D(yh3Var, "writeArrayMapping", cls, j12, arrayList5, ya0Var5, str10);
        byte[] bArrC2 = ya0Var5.c();
        ce3Var = (ce3) this.e.a(str3, bArrC2, i2, bArrC2.length).getConstructor(Class.class, String.class, String.class, Long.TYPE, List.class).newInstance(cls, ipVar.a, ipVar.b, Long.valueOf(j12), arrayList5);
        if (ipVar.x != null) {
            return ce3Var;
        }
        if3.e(ipVar, ce3Var);
        return ce3Var;
    }

    public final void z(List list, ya0 ya0Var, String str) {
        if (str != b0.b) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ya0Var.e(1, y(i2), b0.L);
        }
    }
}
