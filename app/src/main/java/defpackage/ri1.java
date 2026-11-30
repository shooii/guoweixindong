package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ri1 implements Comparable {
    public final int a;
    public final String b;
    public final Class c;
    public final Type d;
    public final long e;
    public final String f;
    public final Method g;
    public final Field h;
    public final long i;
    public final Object j;
    public final Locale k;
    public final eg2 l;
    public final boolean m;
    public final long n;
    public final long o;
    public volatile w63 p;
    public volatile oe2 q;
    public final boolean r;
    public final boolean s;
    public Type t;
    public Class u;
    public volatile w63 v;

    public ri1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field) {
        this.b = str;
        this.d = type;
        this.c = cls;
        boolean z = false;
        this.m = cls != null && (Serializable.class.isAssignableFrom(cls) || Modifier.isInterface(cls.getModifiers()));
        this.e = j;
        this.n = wq1.a(str);
        this.o = wq1.b(str);
        this.a = i;
        this.f = str2;
        this.k = locale;
        this.j = obj;
        this.l = eg2Var;
        this.g = method;
        this.h = field;
        if ((method != null && method.getParameterCount() == 0) || (field != null && Modifier.isFinal(field.getModifiers()))) {
            z = true;
        }
        this.s = z;
        long jObjectFieldOffset = (field == null || (j & 36028797018963968L) != 0) ? -1L : md2.a.objectFieldOffset(field);
        this.i = jObjectFieldOffset;
        if (jObjectFieldOffset == -1 && field != null && method == null) {
            try {
                field.setAccessible(true);
            } catch (Throwable th) {
                md2.d(th);
            }
        }
        this.r = xp.h0(method != null ? method.getDeclaringClass() : field != null ? field.getDeclaringClass() : null, cls);
    }

    public static w63 j(Type type, Class cls, String str, Locale locale) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String typeName = type.getTypeName();
        typeName.getClass();
        switch (typeName) {
            case "byte[]":
            case "[B":
                return new pa3(str);
            case "java.sql.Date":
                return rg2.c((Class) type, str, locale);
            case "java.sql.Time":
                return rg2.f((Class) type, str, locale);
            case "java.sql.Timestamp":
                return rg2.i((Class) type, str, locale);
            default:
                if (Calendar.class.isAssignableFrom(cls)) {
                    return n93.c(str, locale);
                }
                if (cls == ZonedDateTime.class) {
                    return bd3.c(str, locale);
                }
                if (cls == LocalDateTime.class) {
                    return new wb3(str, locale);
                }
                if (cls == LocalDate.class) {
                    return vb3.c(str, locale);
                }
                if (cls == LocalTime.class) {
                    return new xb3(str, locale);
                }
                if (cls == Instant.class) {
                    return ha3.c(str, locale);
                }
                if (cls == Optional.class) {
                    return qc3.a(type, str, locale);
                }
                if (cls == Date.class) {
                    return s93.c(str, locale);
                }
                return null;
        }
    }

    public void A(xf2 xf2Var, Object obj) {
        z(xf2Var, obj);
    }

    public boolean B(Class cls) {
        return this.c == cls;
    }

    public void a(Object obj, int i) {
        c(obj, Integer.valueOf(i));
    }

    public void b(Object obj, long j) {
        c(obj, Long.valueOf(j));
    }

    public abstract void c(Object obj, Object obj2);

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return i((ri1) obj);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    public void d(Object obj, Object obj2, long j) {
        Object object;
        boolean z;
        Class cls;
        Object objValueOf;
        Class<?> cls2;
        Function functionT;
        hd3 hd3VarI = ce2.i();
        if (obj2 != null) {
            Class<?> cls3 = obj2.getClass();
            if (B(cls3)) {
                object = obj2;
                z = true;
            } else {
                if (cls3 == String.class) {
                    if (this.c == Date.class) {
                        objValueOf = obj2;
                        z = false;
                    }
                    cls2 = this.c;
                    if (cls3 == cls2 && z && (functionT = hd3VarI.t(cls3, cls2)) != null) {
                        object = functionT.apply(objValueOf);
                    } else {
                        object = objValueOf;
                    }
                } else {
                    if (cls3 == Integer.class && (((cls = this.c) == Boolean.TYPE || cls == Boolean.class) && (j & xf2$d.NonZeroNumberCastToBooleanAsTrue.mask) != 0)) {
                        objValueOf = Boolean.valueOf(((Integer) obj2).intValue() != 0);
                    }
                    z = true;
                    cls2 = this.c;
                    if (cls3 == cls2) {
                        object = objValueOf;
                    } else {
                        object = objValueOf;
                    }
                }
                objValueOf = obj2;
                z = true;
                cls2 = this.c;
                if (cls3 == cls2) {
                    object = objValueOf;
                } else {
                    object = objValueOf;
                }
            }
        } else {
            object = obj2;
            z = true;
        }
        if (object != null && this.d != object.getClass()) {
            if (object instanceof ie2) {
                xf2$d xf2_d = xf2$d.SupportSmartMatch;
                object = ((ie2) object).to(this.d, (j & xf2_d.mask) != 0 ? new xf2$d[]{xf2_d} : new xf2$d[0]);
            } else if (object instanceof vd2) {
                object = ((vd2) object).to(this.d);
            } else if (j == 0 && !this.c.isInstance(object) && this.f == null) {
                w63 w63VarK = k();
                object = w63VarK != null ? w63VarK.readObject(xf2.g1(td2.s(object)), null, null, j) : c55.b(object, this.c, hd3VarI);
            } else if (z) {
                String strS = td2.s(object);
                xf2$c xf2_cB = ce2.b();
                xf2$d xf2_d2 = xf2$d.SupportSmartMatch;
                if ((j & xf2_d2.mask) != 0) {
                    xf2_cB.c(xf2_d2);
                }
                xf2 xf2VarH1 = xf2.h1(strS, xf2_cB);
                try {
                    object = t(xf2VarH1).readObject(xf2VarH1, null, this.b, j);
                    if (xf2VarH1 != null) {
                        xf2VarH1.close();
                    }
                } catch (Throwable th) {
                    if (xf2VarH1 == null) {
                        throw th;
                    }
                    try {
                        xf2VarH1.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
        }
        c(obj, object);
    }

    public void e(Object obj) {
        Object obj2 = this.j;
        if (obj2 != null) {
            c(obj, obj2);
        }
    }

    public void g(xf2 xf2Var, Object obj, String str) {
        oe2 oe2VarJ;
        if (this.q == null || !this.q.toString().equals(str)) {
            oe2VarJ = oe2.j(str);
            this.q = oe2VarJ;
        } else {
            oe2VarJ = this.q;
        }
        xf2Var.a(this, obj, oe2VarJ);
    }

    public void h(xf2 xf2Var, List list, int i, String str) {
        xf2Var.b(list, i, oe2.j(str));
    }

    public int i(ri1 ri1Var) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> declaringClass;
        Class<?> declaringClass2;
        int iCompareTo = this.b.compareTo(ri1Var.b);
        if (iCompareTo != 0) {
            int i = this.a;
            int i2 = ri1Var.a;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            return iCompareTo;
        }
        int i3 = v() == ri1Var.v() ? 0 : v() ? 1 : -1;
        if (i3 == 0) {
            Member member = this.h;
            if (member == null) {
                member = this.g;
            }
            Member member2 = ri1Var.h;
            if (member2 == null) {
                member2 = ri1Var.g;
            }
            if (member != null && member2 != null && member.getClass() != member2.getClass() && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass())) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    return 1;
                }
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    return -1;
                }
            }
            Field field = this.h;
            if (field != null && ri1Var.h != null) {
                Class<?> declaringClass3 = field.getDeclaringClass();
                Class<?> declaringClass4 = ri1Var.h.getDeclaringClass();
                for (Class<? super Object> superclass = declaringClass3.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    if (superclass == declaringClass4) {
                        return 1;
                    }
                }
                do {
                    declaringClass4 = declaringClass4.getSuperclass();
                    if (declaringClass4 == null || declaringClass4 == Object.class) {
                    }
                } while (declaringClass4 != declaringClass3);
                return -1;
            }
            Method method = this.g;
            if (method != null && ri1Var.g != null) {
                Class<?> declaringClass5 = method.getDeclaringClass();
                Class<?> declaringClass6 = ri1Var.g.getDeclaringClass();
                for (Class<? super Object> superclass2 = declaringClass5.getSuperclass(); superclass2 != null && superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                    if (superclass2 == declaringClass6) {
                        return -1;
                    }
                }
                do {
                    declaringClass6 = declaringClass6.getSuperclass();
                    if (declaringClass6 == null || declaringClass6 == Object.class) {
                        if (this.g.getParameterCount() == 1 && ri1Var.g.getParameterCount() == 1 && (cls = this.g.getParameterTypes()[0]) != (cls2 = ri1Var.g.getParameterTypes()[0])) {
                            if (cls.isAssignableFrom(cls2)) {
                                return 1;
                            }
                            if (cls2.isAssignableFrom(cls)) {
                                return -1;
                            }
                            boolean zIsEnum = cls.isEnum();
                            Class<?> cls3 = Integer.TYPE;
                            if (zIsEnum && (cls2 == Integer.class || cls2 == cls3)) {
                                return 1;
                            }
                            if (cls2.isEnum() && (cls == Integer.class || cls == cls3)) {
                                return -1;
                            }
                            de2 de2Var = (de2) xp.E(this.g, de2.class);
                            de2 de2Var2 = (de2) xp.E(ri1Var.g, de2.class);
                            if (de2Var != null && de2Var2 == null) {
                                return -1;
                            }
                            if (de2Var == null && de2Var2 != null) {
                                return 1;
                            }
                        }
                        String name = this.g.getName();
                        String name2 = ri1Var.g.getName();
                        if (!name.equals(name2)) {
                            String strZ0 = xp.z0(name, null);
                            String strZ1 = xp.z0(name2, null);
                            if (this.b.equals(strZ0) && !ri1Var.b.equals(strZ1)) {
                                return 1;
                            }
                            if (ri1Var.b.equals(strZ1) && !this.b.equals(strZ0)) {
                                return -1;
                            }
                        }
                    }
                } while (declaringClass6 != declaringClass5);
                return 1;
            }
            w63 w63VarK = k();
            w63 w63VarK2 = ri1Var.k();
            if (w63VarK != null && w63VarK2 == null) {
                return -1;
            }
            if (w63VarK == null && w63VarK2 != null) {
                return 1;
            }
            Class cls4 = this.c;
            Class cls5 = ri1Var.c;
            boolean zIsPrimitive = cls4.isPrimitive();
            boolean zIsPrimitive2 = cls5.isPrimitive();
            if (zIsPrimitive && !zIsPrimitive2) {
                return -1;
            }
            if (!zIsPrimitive && zIsPrimitive2) {
                return 1;
            }
            boolean zStartsWith = cls4.getName().startsWith("java.");
            boolean zStartsWith2 = cls5.getName().startsWith("java.");
            if (zStartsWith && !zStartsWith2) {
                return -1;
            }
            if (!zStartsWith && zStartsWith2) {
                return 1;
            }
        }
        return i3;
    }

    public w63 k() {
        return null;
    }

    public w63 l(xf2$c xf2_c) {
        if (this.v != null) {
            return this.v;
        }
        w63 w63VarJ = xf2_c.j(this.t);
        this.v = w63VarJ;
        return w63VarJ;
    }

    public Type m() {
        return this.t;
    }

    public w63 n(xf2$c xf2_c) {
        if (this.p != null) {
            return this.p;
        }
        w63 w63VarJ = xf2_c.j(this.d);
        this.p = w63VarJ;
        return w63VarJ;
    }

    public w63 t(xf2 xf2Var) {
        if (this.p != null) {
            return this.p;
        }
        w63 w63VarJ0 = xf2Var.j0(this.d);
        this.p = w63VarJ0;
        return w63VarJ0;
    }

    public String toString() {
        Member member = this.g;
        if (member == null) {
            member = this.h;
        }
        return member != null ? member.getName() : this.b;
    }

    public w63 u(hd3 hd3Var) {
        if (this.p != null) {
            return this.p;
        }
        w63 w63VarQ = hd3Var.q(this.d, (this.e & xf2$d.FieldBased.mask) != 0);
        this.p = w63VarQ;
        return w63VarQ;
    }

    public boolean v() {
        return this.s;
    }

    public boolean w() {
        return (this.e & 562949953421312L) != 0;
    }

    public void x(xf2 xf2Var, Object obj) {
        xf2Var.P2();
    }

    public abstract Object y(xf2 xf2Var);

    public abstract void z(xf2 xf2Var, Object obj);

    public void f(Object obj, String str, Object obj2) {
    }
}
