package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Currency;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ro1 extends gm1 {
    public static final AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(ro1.class, Class.class, "y");
    public final boolean A;
    public final boolean B;
    public volatile Class y;
    public final boolean z;

    public ro1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.z = (562949953421312L & j) != 0;
        if (cls == Currency.class) {
            this.y = cls;
            this.w = gg3.d;
        }
        this.A = cls.isArray() || Collection.class.isAssignableFrom(cls) || cls == AtomicLongArray.class || cls == AtomicIntegerArray.class;
        this.B = Number.class.isAssignableFrom(cls);
    }

    public static boolean B(Class cls, Class cls2) {
        if (cls == Integer.TYPE && cls2 == Integer.class) {
            return true;
        }
        if (cls == Long.TYPE && cls2 == Long.class) {
            return true;
        }
        if (cls == Boolean.TYPE && cls2 == Boolean.class) {
            return true;
        }
        if (cls == Short.TYPE && cls2 == Short.class) {
            return true;
        }
        if (cls == Byte.TYPE && cls2 == Byte.class) {
            return true;
        }
        if (cls == Float.TYPE && cls2 == Float.class) {
            return true;
        }
        if (cls == Double.TYPE && cls2 == Double.class) {
            return true;
        }
        return cls == Character.TYPE && cls2 == Character.class;
    }

    public final be3 A(ig2 ig2Var, Class cls) {
        be3 jg3Var;
        if (xp.f0(cls) && "$super$".equals(this.a)) {
            ig2$a ig2_a = ig2Var.a;
            be3 be3VarJ = ig2_a.a.j(this.b, this.c, ((this.d | ig2_a.i()) & ig2$b.FieldBased.mask) != 0);
            if (this.w == null && j1.a(C, this, null, cls)) {
                j1.a(gm1.x, this, null, be3VarJ);
            }
            return be3VarJ;
        }
        if (this.f == null) {
            ig2$a ig2_a2 = ig2Var.a;
            jg3Var = ig2_a2.a.k(cls, cls, ((this.d | ig2_a2.i()) & ig2$b.FieldBased.mask) != 0);
        } else {
            jg3Var = null;
        }
        DecimalFormat decimalFormat = this.g;
        if (cls == Float[].class) {
            jg3Var = decimalFormat != null ? new fe3(Float.class, decimalFormat) : fe3.h;
        } else if (cls == Double[].class) {
            jg3Var = decimalFormat != null ? new fe3(Double.class, decimalFormat) : fe3.i;
        } else if (cls == float[].class) {
            jg3Var = decimalFormat != null ? new mg3(decimalFormat) : mg3.d;
        } else if (cls == double[].class) {
            jg3Var = decimalFormat != null ? new jg3(decimalFormat) : jg3.d;
        }
        if (jg3Var == null) {
            jg3Var = gm1.e(this.b, this.c, this.f, null, cls);
        }
        if (jg3Var != null) {
            if (this.w == null && j1.a(C, this, null, cls)) {
                j1.a(gm1.x, this, null, jg3Var);
            }
            return jg3Var;
        }
        boolean zA = j1.a(C, this, null, cls);
        be3 be3VarV = ig2Var.V(cls);
        if (zA) {
            j1.a(gm1.x, this, null, be3VarV);
        }
        return be3VarV;
    }

    @Override // defpackage.gm1
    public be3 b() {
        return this.w;
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        Class cls2 = this.y;
        if (cls2 == null || this.w == te3$a.b) {
            return A(ig2Var, cls);
        }
        boolean zB = cls2 == cls || (cls2 == Map.class && cls2.isAssignableFrom(cls));
        if (!zB && cls2.isPrimitive()) {
            zB = B(cls2, cls);
        }
        if (zB) {
            return this.w == null ? y(ig2Var, cls) : this.w;
        }
        return z(ig2Var, cls);
    }

    @Override // defpackage.gm1
    public boolean k() {
        return this.z;
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Field field;
        Class cls;
        long jT = this.d | ig2Var.T();
        if (!this.q && (ig2$b.IgnoreNoneSerializable.mask & jT) != 0) {
            return false;
        }
        try {
            Object objA = a(obj);
            if (objA == null) {
                if ((ig2$b.WriteNulls.mask & jT) != 0 && (ig2$b.NotWriteDefaultValue.mask & jT) == 0) {
                    u(ig2Var);
                    if (this.A) {
                        ig2Var.K0();
                    } else if (this.B) {
                        ig2Var.H1();
                    } else {
                        Class cls2 = this.c;
                        if (cls2 == Appendable.class || cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                            ig2Var.X1();
                        } else {
                            ig2Var.G1();
                        }
                    }
                    return true;
                }
                long j = ig2$b.WriteNullNumberAsZero.mask;
                long j2 = ig2$b.NullAsDefaultValue.mask;
                if (((j | j2) & jT) != 0 && this.B) {
                    u(ig2Var);
                    ig2Var.m1(0);
                    return true;
                }
                if ((jT & (ig2$b.WriteNullBooleanAsFalse.mask | j2)) == 0 || !((cls = this.c) == Boolean.class || cls == AtomicBoolean.class)) {
                    return false;
                }
                u(ig2Var);
                ig2Var.O0(false);
                return true;
            }
            if (objA == obj && this.c == Throwable.class && (field = this.i) != null && field.getDeclaringClass() == Throwable.class) {
                return false;
            }
            if ((ig2$b.IgnoreNoneSerializable.mask & jT) != 0 && !(objA instanceof Serializable)) {
                return false;
            }
            boolean zE0 = ig2Var.e0(objA);
            if (zE0) {
                if (objA == obj) {
                    u(ig2Var);
                    ig2Var.P1("..");
                    return true;
                }
                String strZ0 = ig2Var.z0(this, objA);
                if (strZ0 != null) {
                    u(ig2Var);
                    ig2Var.P1(strZ0);
                    ig2Var.w0(objA);
                    return true;
                }
            }
            Class<?> cls3 = objA.getClass();
            if (cls3 == byte[].class) {
                m(ig2Var, (byte[]) objA);
                return true;
            }
            be3 be3VarD = d(ig2Var, cls3);
            if (be3VarD == null) {
                me2.a("get objectWriter error : ", cls3);
                return false;
            }
            if (this.z) {
                if (objA instanceof Map) {
                    for (Map$Entry map$Entry : ((Map) objA).entrySet()) {
                        String string = map$Entry.getKey().toString();
                        Object value = map$Entry.getValue();
                        if (value != null || (ig2$b.WriteNulls.mask & jT) != 0) {
                            ig2Var.B1(string);
                            ig2Var.S0();
                            if (value == null) {
                                ig2Var.G1();
                            } else {
                                ig2Var.V(value.getClass()).write(ig2Var, value);
                            }
                        }
                    }
                    if (zE0) {
                        ig2Var.w0(objA);
                    }
                    return true;
                }
                if (be3VarD instanceof ce3) {
                    Iterator it = ((ce3) be3VarD).h.iterator();
                    while (it.hasNext()) {
                        ((gm1) it.next()).l(ig2Var, objA);
                    }
                    return true;
                }
            }
            u(ig2Var);
            boolean z = ig2Var.d;
            long j3 = this.d;
            if ((ig2$b.BeanToArray.mask & j3) != 0) {
                String str = this.a;
                if (z) {
                    be3VarD.writeArrayMappingJSONB(ig2Var, objA, str, this.b, j3);
                } else {
                    be3VarD.writeArrayMapping(ig2Var, objA, str, this.b, j3);
                }
            } else {
                String str2 = this.a;
                if (z) {
                    be3VarD.writeJSONB(ig2Var, objA, str2, this.b, j3);
                } else {
                    be3VarD.write(ig2Var, objA, str2, this.b, j3);
                }
            }
            if (zE0) {
                ig2Var.w0(objA);
            }
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        be3 be3VarV;
        ig2 ig2Var2;
        Object objA = a(obj);
        if (objA == null) {
            ig2Var.G1();
            return;
        }
        Class<?> cls = objA.getClass();
        if (this.y == null) {
            this.y = cls;
            be3VarV = ig2Var.V(cls);
            j1.a(gm1.x, this, null, be3VarV);
        } else {
            be3VarV = this.y == cls ? this.w : ig2Var.V(cls);
        }
        if (be3VarV == null) {
            me2.a("get value writer error, valueType : ", cls);
            return;
        }
        boolean z = ig2Var.d0() && !yh3.n(cls);
        if (z) {
            if (objA == obj) {
                ig2Var.P1("..");
                return;
            }
            String strA0 = ig2Var.A0(this.a, objA);
            if (strA0 != null) {
                ig2Var.P1(strA0);
                ig2Var.w0(objA);
                return;
            }
        }
        if (ig2Var.d) {
            boolean Z = ig2Var.Z();
            String str = this.a;
            if (Z) {
                be3 be3Var = be3VarV;
                ig2Var2 = ig2Var;
                be3Var.writeArrayMappingJSONB(ig2Var2, objA, str, this.c, this.d);
            } else {
                be3 be3Var2 = be3VarV;
                ig2Var2 = ig2Var;
                be3Var2.writeJSONB(ig2Var2, objA, str, this.c, this.d);
            }
        } else {
            be3 be3Var3 = be3VarV;
            ig2Var2 = ig2Var;
            be3Var3.write(ig2Var2, objA, this.a, this.c, this.d);
        }
        if (z) {
            ig2Var2.w0(objA);
        }
    }

    public final be3 y(ig2 ig2Var, Class cls) {
        be3 be3VarV;
        if (Map.class.isAssignableFrom(cls)) {
            be3VarV = this.c.isAssignableFrom(cls) ? hh3.c(this.b, cls) : hh3.b(cls);
        } else {
            be3VarV = ig2Var.V(cls);
        }
        j1.a(gm1.x, this, null, be3VarV);
        return be3VarV;
    }

    public final be3 z(ig2 ig2Var, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return this.c.isAssignableFrom(cls) ? hh3.c(this.b, cls) : hh3.b(cls);
        }
        String str = this.f;
        be3 be3VarE = str != null ? gm1.e(this.b, this.c, str, null, cls) : null;
        return be3VarE == null ? ig2Var.V(cls) : be3VarE;
    }
}
