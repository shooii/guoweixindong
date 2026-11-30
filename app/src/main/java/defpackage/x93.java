package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class x93 implements w63 {
    public final Method b;
    public final Type c;
    public final Member d;
    public final Type e;
    public final Class f;
    public final long g;
    public final Enum[] h;
    public final Enum[] i;
    public final long[] j;
    public String[] k;
    public long[] l;

    public x93(Class cls, Method method, Member member, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        this.f = cls;
        this.b = method;
        this.d = member;
        Class<?> cls2 = null;
        Class<?> type = member instanceof Field ? ((Field) member).getType() : member instanceof Method ? ((Method) member).getReturnType() : null;
        this.e = type;
        if (type != null) {
            if (type == String.class) {
                this.k = new String[enumArr.length];
            } else {
                this.l = new long[enumArr.length];
            }
            for (int i = 0; i < enumArr.length; i++) {
                Enum r5 = enumArr[i];
                try {
                    Object objInvoke = member instanceof Field ? ((Field) member).get(r5) : ((Method) member).invoke(r5, null);
                    if (type == String.class) {
                        this.k[i] = (String) objInvoke;
                    } else if (objInvoke instanceof Number) {
                        this.l[i] = ((Number) objInvoke).longValue();
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (method != null && method.getParameterCount() == 1) {
            cls2 = method.getParameterTypes()[0];
        }
        this.c = cls2;
        this.g = wq1.a(c55.o(cls));
        this.h = enumArr;
        this.i = enumArr2;
        this.j = jArr;
    }

    public Enum a(String str) {
        if (str == null) {
            return null;
        }
        return b(wq1.a(str));
    }

    public Enum b(long j) {
        int iBinarySearch;
        if (this.h != null && (iBinarySearch = Arrays.binarySearch(this.j, j)) >= 0) {
            return this.h[iBinarySearch];
        }
        return null;
    }

    public Enum c(int i) {
        if (i >= 0) {
            Enum[] enumArr = this.i;
            if (i < enumArr.length) {
                return enumArr[i];
            }
        }
        xa0.a("No enum ordinal ", this.f.getCanonicalName(), ".", i);
        return null;
    }

    public Enum d(int i) {
        Enum enumC;
        Enum r0;
        Member member = this.d;
        if (member == null) {
            enumC = c(i);
        } else {
            try {
                int i2 = 0;
                if (!(member instanceof Field)) {
                    Method method = (Method) member;
                    while (true) {
                        Enum[] enumArr = this.h;
                        if (i2 >= enumArr.length) {
                            enumC = null;
                            break;
                        }
                        Enum r2 = enumArr[i2];
                        if (((Number) method.invoke(r2, null)).intValue() == i) {
                            enumC = r2;
                            break;
                        }
                        i2++;
                    }
                } else {
                    while (true) {
                        Enum[] enumArr2 = this.h;
                        if (i2 >= enumArr2.length) {
                            r0 = null;
                            break;
                        }
                        r0 = enumArr2[i2];
                        if (((Field) this.d).getInt(r0) == i) {
                            break;
                        }
                        i2++;
                    }
                    enumC = r0;
                }
            } catch (Exception e) {
                throw new ae2("parse enum error, class " + this.f.getName() + ", value " + i, e);
            }
        }
        if (enumC != null) {
            return enumC;
        }
        cg2.a("None enum ordinal or value ", i);
        return null;
    }

    public final void e(Type type) {
        if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
            he2.a(x93.class.getSimpleName().concat(" parses error, JSONReader not forward when field type belongs to collection to avoid OOM"));
        }
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.f;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Enum enumB;
        int iL0 = xf2Var.l0();
        int iO0 = xf2Var.o0();
        if (iO0 == -110) {
            w63 w63VarT = xf2Var.T(this.f, 0L, j);
            if (w63VarT != null) {
                if (w63VarT != this) {
                    return w63VarT.readJSONBObject(xf2Var, type, obj, j);
                }
            } else if (xf2Var.v0(xf2$d.ErrorOnNotSupportAutoType)) {
                he2.a(xf2Var.s0("not support enumType : " + xf2Var.m0()));
                return null;
            }
        }
        if (iO0 >= -16 && iO0 <= 72) {
            if (iO0 <= 47) {
                xf2Var.N0();
            } else {
                iO0 = xf2Var.T1();
            }
            if (iO0 >= 0) {
                Enum[] enumArr = this.i;
                if (iO0 < enumArr.length) {
                    enumB = enumArr[iO0];
                }
            }
            xa0.a("No enum ordinal ", this.f.getCanonicalName(), ".", iO0);
            return null;
        }
        if (xf2Var.a1()) {
            return null;
        }
        enumB = b(xf2Var.I2());
        if (enumB == null) {
            enumB = b(xf2Var.h0());
        }
        if (enumB == null && xf2Var.l0() == iL0) {
            e(type);
        }
        return enumB;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Enum enumB;
        Enum r1;
        int iL0 = xf2Var.l0();
        Type type2 = this.c;
        Enum r11 = null;
        if (type2 != null) {
            Object objR1 = xf2Var.r1(type2);
            try {
                return this.b.invoke(null, objR1);
            } catch (IllegalAccessException | InvocationTargetException e) {
                od2.a(xf2Var.s0("create enum error, enumClass " + this.f.getName() + ", paramValue " + objR1), e);
                return null;
            }
        }
        int i = 0;
        if (xf2Var.z0()) {
            int iT1 = xf2Var.T1();
            if (this.d == null) {
                if (iT1 >= 0) {
                    Enum[] enumArr = this.i;
                    if (iT1 < enumArr.length) {
                        enumB = enumArr[iT1];
                        r11 = enumB;
                    }
                }
                xa0.a("No enum ordinal ", this.f.getCanonicalName(), ".", iT1);
                return null;
            }
            if (this.l == null) {
                r1 = null;
                break;
            }
            while (true) {
                long[] jArr = this.l;
                if (i >= jArr.length) {
                    r1 = null;
                    break;
                }
                if (jArr[i] == iT1) {
                    r1 = this.h[i];
                    break;
                }
                i++;
            }
            if (r1 == null && xf2Var.v0(xf2$d.ErrorOnEnumNotMatch)) {
                he2.a(xf2Var.s0("parse enum error, class " + this.f.getName() + ", " + this.d.getName() + " " + iT1));
                return null;
            }
            r11 = r1;
        } else if (!xf2Var.a1()) {
            if (this.k != null && xf2Var.F0()) {
                String strE2 = xf2Var.E2();
                while (true) {
                    String[] strArr = this.k;
                    if (i >= strArr.length) {
                        enumB = null;
                        break;
                    }
                    if (strE2.equals(strArr[i])) {
                        enumB = this.h[i];
                        break;
                    }
                    i++;
                }
            } else if (this.l != null && xf2Var.F0()) {
                int iT2 = xf2Var.T1();
                while (true) {
                    long[] jArr2 = this.l;
                    if (i >= jArr2.length) {
                        enumB = null;
                        break;
                    }
                    if (jArr2[i] == iT2) {
                        enumB = this.h[i];
                        break;
                    }
                    i++;
                }
            } else {
                long jI2 = xf2Var.I2();
                if (jI2 == -3750763034362895579L) {
                    return null;
                }
                enumB = b(jI2);
                if (enumB == null) {
                    enumB = b(xf2Var.h0());
                }
            }
            if (enumB == null && xf2Var.v0(xf2$d.ErrorOnEnumNotMatch)) {
                he2.a(xf2Var.s0("parse enum error, class " + this.f.getName() + ", value " + xf2Var.m0()));
                return null;
            }
            r11 = enumB;
        }
        if (r11 == null && xf2Var.l0() == iL0) {
            e(type);
        }
        return r11;
    }
}
