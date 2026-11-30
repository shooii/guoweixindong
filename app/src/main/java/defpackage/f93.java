package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f93 extends x63 {
    public static final long G = wq1.a("@type");
    public static final long H = wq1.a("message");
    public static final long I = wq1.a("detailMessage");
    public static final long J = wq1.a("localizedMessage");
    public static final long K = wq1.a("cause");
    public static final long L = wq1.a("stackTrace");
    public static final long M = wq1.a("suppressedExceptions");
    public final List A;
    public final Constructor B;
    public final Constructor C;
    public final Constructor D;
    public final Constructor E;
    public final List F;
    public final ri1 z;

    public f93(Class cls, List list, ri1... ri1VarArr) {
        int i;
        String[] strArrB;
        super(cls, null, cls.getName(), 0L, null, null, null, ri1VarArr);
        this.A = list;
        Iterator it = list.iterator();
        Constructor constructor = null;
        Constructor constructor2 = null;
        Constructor constructor3 = null;
        Constructor constructor4 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Constructor constructor5 = (Constructor) it.next();
            if (constructor5 != null && constructor3 == null) {
                int parameterCount = constructor5.getParameterCount();
                if (parameterCount == 0) {
                    constructor = constructor5;
                } else {
                    Class<?>[] parameterTypes = constructor5.getParameterTypes();
                    Class<?> cls2 = parameterTypes[0];
                    if (parameterCount == 1) {
                        if (cls2 == String.class) {
                            constructor2 = constructor5;
                        } else if (Throwable.class.isAssignableFrom(cls2)) {
                            constructor4 = constructor5;
                        }
                    }
                    if (parameterCount == 2 && cls2 == String.class && Throwable.class.isAssignableFrom(parameterTypes[1])) {
                        constructor3 = constructor5;
                    }
                }
            }
        }
        this.B = constructor;
        this.C = constructor2;
        this.D = constructor3;
        this.E = constructor4;
        list.sort(new e93());
        this.F = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Constructor constructor6 = (Constructor) it2.next();
            if (constructor6.getParameterCount() > 0) {
                strArrB = b0.b(constructor6);
                Parameter[] parameters = constructor6.getParameters();
                pi1 pi1Var = new pi1();
                for (int i2 = 0; i2 < parameters.length && i2 < strArrB.length; i2++) {
                    pi1Var.b();
                    ce2.i().j(pi1Var, cls, constructor6, i2, parameters[i2]);
                    String str = pi1Var.a;
                    if (str != null) {
                        strArrB[i2] = str;
                    }
                }
            } else {
                strArrB = null;
            }
            this.F.add(strArrB);
        }
        ri1 ri1Var = null;
        for (ri1 ri1Var2 : ri1VarArr) {
            if ("stackTrace".equals(ri1Var2.b) && ri1Var2.c == StackTraceElement[].class) {
                ri1Var = ri1Var2;
            }
        }
        this.z = ri1Var;
    }

    public static /* synthetic */ int i(Constructor constructor, Constructor constructor2) {
        return Integer.compare(constructor2.getParameterCount(), constructor.getParameterCount());
    }

    public final Throwable j(String str, Throwable th) {
        try {
            Constructor constructor = this.D;
            if (constructor != null && th != null && str != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor2 = this.C;
            if (constructor2 != null && str != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            Constructor constructor3 = this.E;
            if (constructor3 != null && th != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            if (constructor != null && (th != null || str != null)) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor4 = this.B;
            if (constructor4 != null) {
                return (Throwable) constructor4.newInstance(null);
            }
            if (constructor != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            if (constructor2 != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            if (constructor3 != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            return null;
        } catch (Throwable th2) {
            throw new ae2("create Exception error, class " + this.b.getName() + ", " + th2.getMessage(), th2);
        }
    }

    @Override // defpackage.x63, defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        w63 w63Var;
        if (xf2Var.o0() == -110) {
            xf2$c xf2_cB0 = xf2Var.b0();
            if (xf2Var.G0(j) || xf2_cB0.d() != null) {
                xf2Var.N0();
                w63 w63VarK = xf2_cB0.k(xf2Var.G2());
                if (w63VarK == null) {
                    String strM0 = xf2Var.m0();
                    w63 w63VarL = xf2_cB0.l(strM0, null);
                    if (w63VarL == null) {
                        xa0.a("auoType not support : ", strM0, ", offset ", xf2Var.l0());
                        return null;
                    }
                    w63Var = w63VarL;
                } else {
                    w63Var = w63VarK;
                }
                return w63Var.readJSONBObject(xf2Var, type, obj, 0L);
            }
        }
        return readObject(xf2Var, type, obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    @Override // defpackage.m83, defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object obj2;
        int i;
        Throwable th;
        Throwable th2;
        String str;
        String str2;
        byte b;
        String str3;
        Object obj3;
        Object obj4 = null;
        if (!xf2Var.c1() && xf2Var.a1()) {
            return null;
        }
        String strE2 = null;
        Throwable th3 = null;
        HashMap map = null;
        HashMap map2 = null;
        StackTraceElement[] stackTraceElementArr = null;
        String strD2 = null;
        int i2 = 0;
        while (!xf2Var.b1()) {
            Object obj5 = obj4;
            String str4 = strE2;
            long jK1 = xf2Var.K1();
            if (i2 == 0 && jK1 == G && xf2Var.G0(j)) {
                long jG2 = xf2Var.G2();
                xf2$c xf2_cB0 = xf2Var.b0();
                w63 w63VarAutoType = autoType(xf2_cB0, jG2);
                if (w63VarAutoType == null) {
                    String strM0 = xf2Var.m0();
                    w63 w63VarM = xf2_cB0.m(strM0, this.b, j);
                    if (w63VarM == null) {
                        he2.a(xf2Var.s0("No suitable ObjectReader found for" + strM0));
                        return obj5;
                    }
                    w63VarAutoType = w63VarM;
                }
                if (w63VarAutoType != this) {
                    return w63VarAutoType.readObject(xf2Var);
                }
            } else {
                if (jK1 == H || jK1 == I) {
                    strE2 = xf2Var.E2();
                } else if (jK1 == J) {
                    xf2Var.E2();
                } else if (jK1 == K) {
                    if (xf2Var.E0()) {
                        xf2Var.D2();
                    } else {
                        th3 = (Throwable) xf2Var.q1(Throwable.class);
                    }
                } else if (jK1 == L) {
                    if (xf2Var.E0()) {
                        strD2 = xf2Var.D2();
                    } else {
                        stackTraceElementArr = (StackTraceElement[]) xf2Var.q1(StackTraceElement[].class);
                    }
                } else if (jK1 != M) {
                    ri1 fieldReader = getFieldReader(jK1);
                    if (map == null) {
                        map = new HashMap();
                    }
                    String strC0 = fieldReader != null ? fieldReader.b : xf2Var.c0();
                    if (xf2Var.E0()) {
                        String strD3 = xf2Var.D2();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(strC0, strD3);
                    } else {
                        map.put(strC0, fieldReader != null ? fieldReader.y(xf2Var) : xf2Var.w1());
                    }
                } else if (xf2Var.E0()) {
                    xf2Var.D2();
                } else if (xf2Var.o0() == -110) {
                } else {
                    xf2Var.y1(Throwable.class);
                }
                i2++;
                obj4 = obj5;
            }
            strE2 = str4;
            i2++;
            obj4 = obj5;
        }
        Throwable thJ = j(strE2, th3);
        if (thJ == null) {
            int i3 = 0;
            while (true) {
                if (i3 < this.A.size()) {
                    String[] strArr = (String[]) this.F.get(i3);
                    if (strArr == null || strArr.length == 0) {
                        th2 = thJ;
                        obj2 = obj4;
                        str = strE2;
                    } else {
                        int length = strArr.length;
                        int i4 = 0;
                        boolean z = true;
                        while (true) {
                            byte b2 = 2;
                            i = 0;
                            str2 = "errorIndex";
                            obj2 = obj4;
                            th2 = thJ;
                            str = strE2;
                            if (i4 < length) {
                                String str5 = strArr[i4];
                                if (str5 == null) {
                                    z = false;
                                } else {
                                    switch (str5.hashCode()) {
                                        case 94434409:
                                            b2 = str5.equals("cause") ? (byte) 0 : (byte) -1;
                                            break;
                                        case 954925063:
                                            b2 = str5.equals("message") ? (byte) 1 : (byte) -1;
                                            break;
                                        case 1615686570:
                                            if (!str5.equals("errorIndex")) {
                                                b2 = -1;
                                            }
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    switch (b2) {
                                        case 0:
                                        case 1:
                                            break;
                                        case 2:
                                            if (this.b != DateTimeParseException.class && !map.containsKey(str5)) {
                                                z = false;
                                            }
                                            break;
                                        default:
                                            if (!map.containsKey(str5)) {
                                                z = false;
                                            }
                                            break;
                                    }
                                    i4++;
                                    obj4 = obj2;
                                    thJ = th2;
                                    strE2 = str;
                                }
                            }
                        }
                        if (z) {
                            Object[] objArr = new Object[strArr.length];
                            int i5 = 0;
                            while (i5 < strArr.length) {
                                String str6 = strArr[i5];
                                str6.getClass();
                                switch (str6.hashCode()) {
                                    case 94434409:
                                        b = str6.equals("cause") ? (byte) 0 : (byte) -1;
                                        break;
                                    case 954925063:
                                        b = str6.equals("message") ? (byte) 1 : (byte) -1;
                                        break;
                                    case 1615686570:
                                        b = str6.equals(str2) ? (byte) 2 : (byte) -1;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                        str3 = str2;
                                        obj3 = th3;
                                        break;
                                    case 1:
                                        str3 = str2;
                                        obj3 = str;
                                        break;
                                    case 2:
                                        obj3 = map.get(str6);
                                        str3 = str2;
                                        if (obj3 == null && this.b == DateTimeParseException.class) {
                                            obj3 = 0;
                                        }
                                        break;
                                    default:
                                        obj3 = map.get(str6);
                                        str3 = str2;
                                        break;
                                }
                                objArr[i5] = obj3;
                                i5++;
                                str2 = str3;
                            }
                            Constructor constructor = (Constructor) this.A.get(i3);
                            try {
                                th = (Throwable) constructor.newInstance(objArr);
                            } catch (Throwable th4) {
                                StringBuilder sb = new StringBuilder("create error, objectClass ");
                                sb.append(constructor);
                                String message = th4.getMessage();
                                sb.append(", ");
                                sb.append(message);
                                throw new ae2(sb.toString(), th4);
                            }
                        }
                    }
                    i3++;
                    obj4 = obj2;
                    thJ = th2;
                    strE2 = str;
                } else {
                    obj2 = obj4;
                    i = 0;
                    th = thJ;
                }
            }
        } else {
            obj2 = obj4;
            i = 0;
            th = thJ;
        }
        if (th == null) {
            he2.a(xf2Var.s0(xf2Var.s0("not support : ".concat(this.b.getName()))));
            return obj2;
        }
        if (stackTraceElementArr != null) {
            int length2 = stackTraceElementArr.length;
            int i6 = i;
            int i7 = i6;
            while (i6 < length2) {
                if (stackTraceElementArr[i6] == null) {
                    i7++;
                }
                i6++;
            }
            if (stackTraceElementArr.length == 0 || i7 != stackTraceElementArr.length) {
                th.setStackTrace(stackTraceElementArr);
            }
        }
        if (strD2 != null) {
            xf2Var.a(this.z, th, oe2.j(strD2));
        }
        if (map != null) {
            for (Map$Entry map$Entry : map.entrySet()) {
                ri1 fieldReader2 = getFieldReader((String) map$Entry.getKey());
                if (fieldReader2 != null) {
                    fieldReader2.c(th, map$Entry.getValue());
                }
            }
        }
        if (map2 != null) {
            for (Map$Entry map$Entry2 : map2.entrySet()) {
                ri1 fieldReader3 = getFieldReader((String) map$Entry2.getKey());
                if (fieldReader3 != null) {
                    fieldReader3.g(xf2Var, th, (String) map$Entry2.getValue());
                }
            }
        }
        return th;
    }

    public f93(Class cls) {
        this(cls, Arrays.asList(xp.I(cls)), jd3.b("stackTrace", StackTraceElement[].class, new w83()));
    }
}
